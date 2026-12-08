import dns from "node:dns/promises";
import net from "node:net";

const MAX_RESPONSE_BYTES = 64 * 1024;
const TIMEOUT_MS = 10_000;
const RATE_WINDOW_MS = 60_000;
const RATE_MAX_REQ = 30;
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

export function isPrivateOrReservedIp(ip) {
  const clean = String(ip || "").replace(/^\[|\]$/g, "").split("%")[0].toLowerCase();
  if (!net.isIP(clean)) return true;

  if (clean.startsWith("::ffff:")) {
    return isPrivateOrReservedIp(clean.slice(7));
  }

  if (net.isIPv4(clean)) {
    const parts = clean.split(".").map(Number);
    const [a, b] = parts;
    if (a === 0 || a === 10 || a === 127) return true;
    if (a === 169 && b === 254) return true;
    if (a === 172 && b >= 16 && b <= 31) return true;
    if (a === 192 && b === 168) return true;
    if (a === 100 && b >= 64 && b <= 127) return true;
    if (a >= 224) return true;
    return false;
  }

  if (clean === "::1" || clean === "::") return true;
  if (clean.startsWith("fe80:") || clean.startsWith("fc") || clean.startsWith("fd")) return true;
  return false;
}

export async function validateSafeExternalUrl(rawUrl, lookupFn = dns.lookup) {
  let parsed;
  try {
    parsed = new URL(String(rawUrl || "").trim());
  } catch {
    throw new Error("Invalid URL");
  }

  if (parsed.protocol !== "https:") {
    throw new Error("Only https:// endpoints are allowed");
  }
  if (parsed.username || parsed.password) {
    throw new Error("URL credentials are not allowed");
  }

  const host = parsed.hostname.toLowerCase();
  if (!host || host === "localhost" || host.endsWith(".localhost") || host.endsWith(".local") || host.endsWith(".internal")) {
    throw new Error("Local or internal hostnames are blocked");
  }

  if (net.isIP(host)) {
    if (isPrivateOrReservedIp(host)) {
      throw new Error("Private or reserved IP addresses are blocked");
    }
    return parsed.toString();
  }

  const resolved = await lookupFn(host, { all: true });
  if (!resolved || !resolved.length) {
    throw new Error("Could not resolve host");
  }
  for (const addr of resolved) {
    if (isPrivateOrReservedIp(addr.address)) {
      throw new Error("Resolved to private or reserved IP address");
    }
  }
  return parsed.toString();
}

function buildRpcPayload(action, body) {
  if (action === "list_tools") {
    return { jsonrpc: "2.0", id: 2, method: "tools/list", params: {} };
  }
  if (action === "call_tool") {
    const toolName = String(body?.toolName || "").trim().slice(0, 120);
    if (!toolName) {
      throw new Error("toolName is required for call_tool");
    }
    const args = body?.arguments && typeof body.arguments === "object" && !Array.isArray(body.arguments) ? body.arguments : {};
    return { jsonrpc: "2.0", id: 3, method: "tools/call", params: { name: toolName, arguments: args } };
  }
  return {
    jsonrpc: "2.0",
    id: 1,
    method: "initialize",
    params: {
      protocolVersion: "2024-11-05",
      capabilities: {},
      clientInfo: { name: "AtlasWeb", version: "1.0" },
    },
  };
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

  let body = req.body;
  if (typeof body === "string") {
    if (body.length > 16 * 1024) {
      return res.status(413).json({ error: "Request body too large" });
    }
    try {
      body = JSON.parse(body);
    } catch {
      return res.status(400).json({ error: "Invalid JSON body" });
    }
  }

  let safeUrl;
  let rpcPayload;
  try {
    safeUrl = await validateSafeExternalUrl(body?.url);
    const action = ["initialize", "list_tools", "call_tool"].includes(body?.action) ? body.action : "initialize";
    rpcPayload = buildRpcPayload(action, body);
  } catch (err) {
    return res.status(400).json({ error: err.message || "Invalid MCP request" });
  }

  try {
    const customHeaders = body?.headers && typeof body.headers === "object" ? body.headers : {};
    const headers = {
      "Content-Type": "application/json",
      Accept: "application/json, text/event-stream",
    };
    if (typeof customHeaders.Authorization === "string" && customHeaders.Authorization.trim()) {
      headers.Authorization = customHeaders.Authorization.trim().slice(0, 2048);
    }
    if (typeof body?.sessionId === "string" && body.sessionId.trim()) {
      headers["mcp-session-id"] = body.sessionId.trim().slice(0, 256);
    }

    const upstream = await fetch(safeUrl, {
      method: "POST",
      headers,
      body: JSON.stringify(rpcPayload),
      redirect: "manual",
      signal: AbortSignal.timeout(TIMEOUT_MS),
    });

    if (upstream.status >= 300 && upstream.status < 400) {
      return res.status(502).json({ error: "Upstream redirects are blocked for security" });
    }

    const rawText = await upstream.text();
    const bounded = rawText.slice(0, MAX_RESPONSE_BYTES);
    const sessionId = upstream.headers.get("mcp-session-id") || "";
    const upstreamCt = upstream.headers.get("content-type") || "";
    let parsedJson = null;
    if (upstreamCt.includes("text/event-stream")) {
      const dataLines = bounded
        .split(/\r?\n/)
        .map((l) => l.trim())
        .filter((l) => l.startsWith("data:") && l !== "data: [DONE]");
      const lastPayload = dataLines[dataLines.length - 1]?.slice(5).trim();
      if (lastPayload) {
        try { parsedJson = JSON.parse(lastPayload); } catch { /* ignore */ }
      }
    } else {
      try { parsedJson = JSON.parse(bounded); } catch { /* ignore */ }
    }
    return res.status(200).json({
      status: upstream.status,
      ok: upstream.ok,
      sessionId,
      parsed: parsedJson,
      body: bounded.slice(0, 12_000),
    });
  } catch {
    return res.status(502).json({ error: "MCP upstream request failed or timed out" });
  }
}
