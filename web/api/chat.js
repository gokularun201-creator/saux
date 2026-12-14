import { validateSafeExternalUrl } from "./mcp.js";

export const maxDuration = 60;
const TIMEOUT_MS = 45_000;
const RATE_WINDOW_MS = 60_000;
const RATE_MAX_REQ = 40;
const rateBuckets = new Map();

function checkRateLimit(ip) {
  const now = Date.now();
  const entry = rateBuckets.get(ip) || { count: 0, resetAt: now + RATE_WINDOW_MS };
  if (now > entry.resetAt) {
    entry.count = 0;
    entry.resetAt = now + RATE_WINDOW_MS;
  }
  entry.count += 1;
  rateBuckets.set(ip, entry);
  return entry.count <= RATE_MAX_REQ;
}

export default async function handler(req, res) {
  res.setHeader("Cache-Control", "no-store");
  if (req.method !== "POST") {
    return res.status(405).json({ error: "Method not allowed; use POST" });
  }

  const clientIp = String(req.headers?.["x-forwarded-for"] || req.socket?.remoteAddress || "unknown").split(",")[0].trim();
  if (!checkRateLimit(clientIp)) {
    return res.status(429).json({ error: "Rate limit exceeded. Try again shortly." });
  }

  const authHeader = String(req.headers?.authorization || "").trim();
  if (!authHeader.startsWith("Bearer ") || authHeader.length < 12) {
    return res.status(401).json({ error: "Missing or invalid Bearer API key" });
  }

  let body = req.body;
  if (typeof body === "string") {
    if (body.length > 64 * 1024) {
      return res.status(413).json({ error: "Request payload too large" });
    }
    try {
      body = JSON.parse(body);
    } catch {
      return res.status(400).json({ error: "Invalid JSON body" });
    }
  }

  const rawBaseUrl = String(body?.baseUrl || "").trim().replace(/\/+$/, "");
  let safeEndpoint;
  try {
    safeEndpoint = await validateSafeExternalUrl(`${rawBaseUrl}/chat/completions`);
  } catch (err) {
    return res.status(400).json({ error: err.message || "Invalid provider Base URL" });
  }

  const model = String(body?.model || "").trim().slice(0, 120);
  const messages = Array.isArray(body?.messages) ? body.messages.slice(-24) : [];
  if (!model || !messages.length) {
    return res.status(400).json({ error: "Model and non-empty messages are required" });
  }

  const sanitizedMessages = messages.map((m) => ({
    role: ["system", "user", "assistant"].includes(m?.role) ? m.role : "user",
    content: String(m?.content || "").slice(0, 18_000),
  }));

  const maxTokens = Math.min(8192, Math.max(64, Number(body?.max_tokens) || 4096));
  const stream = body?.stream !== false;

  try {
    const upstreamHeaders = {
      "Content-Type": "application/json",
      Authorization: authHeader,
    };
    if (body?.provider === "openrouter") {
      upstreamHeaders["HTTP-Referer"] = "https://atlas-si.vercel.app";
      upstreamHeaders["X-Title"] = "Atlas";
    }

    const payload = { model, messages: sanitizedMessages, max_tokens: maxTokens, stream };
    if (body?.provider === "groq" && /gpt-oss/i.test(model)) {
      payload.reasoning_effort = "low";
    }

    const upstream = await fetch(safeEndpoint, {
      method: "POST",
      headers: upstreamHeaders,
      body: JSON.stringify(payload),
      redirect: "manual",
      signal: AbortSignal.timeout(TIMEOUT_MS),
    });

    if (!upstream.ok) {
      const retryAfter = upstream.headers.get("retry-after");
      if (retryAfter) res.setHeader("Retry-After", retryAfter);
      const rawErr = await upstream.text();
      let errMsg = rawErr.slice(0, 400);
      try {
        const parsed = JSON.parse(rawErr);
        errMsg = parsed?.error?.message || errMsg;
      } catch {
        // keep plain text
      }
      return res.status(upstream.status).json({ error: errMsg });
    }

    const ct = upstream.headers.get("content-type") || "";
    if (ct.includes("text/event-stream") && upstream.body) {
      res.setHeader("Content-Type", "text/event-stream; charset=utf-8");
      res.setHeader("X-Accel-Buffering", "no");
      const reader = upstream.body.getReader();
      const onClose = () => { reader.cancel().catch(() => {}); };
      req.on?.("close", onClose);
      try {
        while (true) {
          const { done, value } = await reader.read();
          if (done) break;
          res.write(Buffer.from(value));
        }
      } finally {
        req.off?.("close", onClose);
      }
      return res.end();
    }

    const data = await upstream.json();
    return res.status(200).json(data);
  } catch (err) {
    if (res.headersSent) {
      return res.end();
    }
    if (err?.name === "TimeoutError" || err?.name === "AbortError") {
      return res.status(504).json({ error: "AI provider request timed out" });
    }
    return res.status(502).json({ error: "AI provider request failed or timed out" });
  }
}
