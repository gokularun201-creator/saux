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

function decodeEntities(str) {
  return String(str || "")
    .replace(/&nbsp;/gi, " ")
    .replace(/&#(\d+);/g, (_m, n) => {
      const code = Number(n);
      return code > 0 && code <= 0x10ffff ? String.fromCodePoint(code) : "";
    })
    .replace(/&#x([0-9a-f]+);/gi, (_m, h) => {
      const code = parseInt(h, 16);
      return code > 0 && code <= 0x10ffff ? String.fromCodePoint(code) : "";
    })
    .replace(/&rsquo;|&lsquo;/gi, "'")
    .replace(/&rdquo;|&ldquo;/gi, '"')
    .replace(/&mdash;/gi, "—")
    .replace(/&ndash;/gi, "–")
    .replace(/&hellip;/gi, "...")
    .replace(/&amp;/gi, "&")
    .replace(/&quot;/gi, '"')
    .replace(/&#39;|&apos;/gi, "'")
    .replace(/&lt;/gi, "<")
    .replace(/&gt;/gi, ">");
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
  const cleaned = decodeEntities(
    source
      .replace(/<script[\s\S]*?<\/script>/gi, " ")
      .replace(/<style[\s\S]*?<\/style>/gi, " ")
      .replace(/<noscript[\s\S]*?<\/noscript>/gi, " ")
      .replace(/<[^>]+>/g, " ")
  )
    .replace(/\s+/g, " ")
    .trim();
  return { title: decodeEntities(title), description: decodeEntities(description), links, text: cleaned.slice(0, MAX_TEXT_CHARS) };
}

function xmlFeedToReadableText(xml, baseUrl = "") {
  const stripCdata = (s) => decodeEntities(String(s || "").replace(/<!\[CDATA\[([\s\S]*?)\]\]>/g, "$1").replace(/<[^>]+>/g, " ")).replace(/\s+/g, " ").trim();
  const source = String(xml || "");
  const feedTitle = stripCdata((source.match(/<title[^>]*>([\s\S]*?)<\/title>/i) || [])[1] || "");
  const feedDesc = stripCdata((source.match(/<(?:description|subtitle)[^>]*>([\s\S]*?)<\/(?:description|subtitle)>/i) || [])[1] || "");
  const items = [...source.matchAll(/<(item|entry)\b[^>]*>([\s\S]*?)<\/\1>/gi)].slice(0, 15);
  if (!items.length) {
    return { title: feedTitle, description: feedDesc, links: [], text: stripCdata(source).slice(0, MAX_TEXT_CHARS) };
  }
  const links = [];
  const lines = [];
  for (const it of items) {
    const body = it[2] || "";
    const title = stripCdata((body.match(/<title[^>]*>([\s\S]*?)<\/title>/i) || [])[1] || "");
    const rawLink = ((body.match(/<link[^>]+href=["']([^"']+)["'][^>]*\/?>/i) || [])[1] || stripCdata((body.match(/<link[^>]*>([\s\S]*?)<\/link>/i) || [])[1] || "")).trim();
    const date = stripCdata((body.match(/<(?:pubDate|updated|published)[^>]*>([\s\S]*?)<\/(?:pubDate|updated|published)>/i) || [])[1] || "");
    const summary = stripCdata((body.match(/<(?:description|summary|content)[^>]*>([\s\S]*?)<\/(?:description|summary|content)>/i) || [])[1] || "").slice(0, 200);
    let href = "";
    if (rawLink) {
      try {
        const u = new URL(rawLink, baseUrl || undefined);
        if (u.protocol === "http:" || u.protocol === "https:") href = u.toString().slice(0, 200);
      } catch {
        // ignore invalid link
      }
    }
    if (href) links.push({ text: (title || href).slice(0, 60), url: href });
    lines.push(`- ${title || "(Untitled)"}${date ? ` (${date})` : ""}${href ? ` — ${href}` : ""}${summary ? `: ${summary}` : ""}`);
  }
  return { title: feedTitle, description: feedDesc, links, text: lines.join("\n").slice(0, MAX_TEXT_CHARS) };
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

    if (contentType.includes("xml") || contentType.includes("rss") || contentType.includes("atom")) {
      const { title, description, links, text } = xmlFeedToReadableText(rawText, safeUrl);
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
