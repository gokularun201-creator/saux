import { validateSafeExternalUrl } from "./mcp.js";

const TIMEOUT_MS = 8_000;
const MAX_BYTES = 128 * 1024;
const MAX_TEXT_CHARS = 6_000;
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

function htmlToReadableText(html, baseUrl = "") {
  const source = String(html || "");
  const titleMatch = source.match(/<title[^>]*>([\s\S]*?)<\/title>/i);
  const title = titleMatch ? titleMatch[1].replace(/\s+/g, " ").trim() : "";
  const descMatch =
    source.match(/<meta[^>]+name=["']description["'][^>]*content=["']([^"']*)["'][^>]*>/i) ||
    source.match(/<meta[^>]+content=["']([^"']*)["'][^>]*name=["']description["'][^>]*>/i);
  const description = descMatch ? descMatch[1].replace(/\s+/g, " ").trim() : "";
  const links = [];
  const seenLinks = new Set();
  for (const m of source.matchAll(/<a[^>]+href=["']([^"'#]+)["'][^>]*>([\s\S]*?)<\/a>/gi)) {
    if (links.length >= 15) break;
    try {
      const resolved = new URL(m[1].trim(), baseUrl || undefined);
      if (resolved.protocol !== "http:" && resolved.protocol !== "https:") continue;
      const href = resolved.toString().slice(0, 200);
      if (seenLinks.has(href)) continue;
      seenLinks.add(href);
      const label = m[2].replace(/<[^>]+>/g, " ").replace(/\s+/g, " ").trim().slice(0, 60);
      links.push({ text: label || href, url: href });
    } catch {
      // ignore invalid hrefs
    }
  }
  const cleaned = source
    .replace(/<script[\s\S]*?<\/script>/gi, " ")
    .replace(/<style[\s\S]*?<\/style>/gi, " ")
    .replace(/<noscript[\s\S]*?<\/noscript>/gi, " ")
    .replace(/<[^>]+>/g, " ")
    .replace(/&amp;/g, "&")
    .replace(/&quot;/g, '"')
    .replace(/&#39;|&apos;/g, "'")
    .replace(/&lt;/g, "<")
    .replace(/&gt;/g, ">")
    .replace(/&nbsp;/g, " ")
    .replace(/\s+/g, " ")
    .trim();
  return { title, description, links, text: cleaned.slice(0, MAX_TEXT_CHARS) };
}

export default async function handler(req, res) {
  res.setHeader("Cache-Control", "no-store");
  if (req.method !== "GET") {
    return res.status(405).json({ error: "Method not allowed; use GET" });
  }

  const clientIp = String(req.headers?.["x-forwarded-for"] || req.socket?.remoteAddress || "unknown").split(",")[0].trim();
  if (!checkRateLimit(clientIp)) {
    return res.status(429).json({ error: "Rate limit exceeded. Try again shortly." });
  }

  const rawUrl = String(req.query?.url || "").trim();
  if (!rawUrl) {
    return res.status(400).json({ error: "Missing query parameter 'url'" });
  }

  let safeUrl;
  try {
    safeUrl = await validateSafeExternalUrl(rawUrl);
  } catch (err) {
    return res.status(400).json({ error: err?.message || "Invalid or blocked URL" });
  }

  try {
    const upstream = await fetch(safeUrl, {
      method: "GET",
      headers: {
        "User-Agent": "Atlas-Agent/1.0 (+https://atlas-si.vercel.app)",
        Accept: "text/html,application/json,text/plain;q=0.9,*/*;q=0.5",
      },
      redirect: "error",
      signal: AbortSignal.timeout(TIMEOUT_MS),
    });

    if (!upstream.ok) {
      return res.status(502).json({ error: `Upstream HTTP ${upstream.status}` });
    }

    const contentType = String(upstream.headers.get("content-type") || "text/plain").toLowerCase();
    const rawText = (await upstream.text()).slice(0, MAX_BYTES);

    if (contentType.includes("text/html")) {
      const { title, description, links, text } = htmlToReadableText(rawText, safeUrl);
      return res.status(200).json({ url: safeUrl, contentType, title, description, links, text });
    }

    let text = rawText;
    if (contentType.includes("application/json")) {
      try {
        text = JSON.stringify(JSON.parse(rawText), null, 2);
      } catch {
        text = rawText;
      }
    }

    return res.status(200).json({
      url: safeUrl,
      contentType,
      title: "",
      description: "",
      text: text.slice(0, MAX_TEXT_CHARS),
    });
  } catch (err) {
    return res.status(502).json({ error: `Fetch failed: ${err?.message || String(err)}` });
  }
}
