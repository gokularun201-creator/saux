const TIMEOUT_MS = 8_000;
const RATE_WINDOW_MS = 60_000;
const RATE_MAX_REQ = 45;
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

function decodeHtml(str) {
  return String(str || "")
    .replace(/<[^>]+>/g, " ")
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
    .replace(/&amp;/g, "&")
    .replace(/&quot;/g, '"')
    .replace(/&#39;|&apos;/g, "'")
    .replace(/&lt;/g, "<")
    .replace(/&gt;/g, ">")
    .replace(/\s+/g, " ")
    .trim();
}

function unwrapDdgUrl(rawHref) {
  if (!rawHref) return "";
  let href = rawHref.replace(/&amp;/g, "&");
  if (href.startsWith("//")) href = `https:${href}`;
  try {
    const u = new URL(href, "https://duckduckgo.com");
    const uddg = u.searchParams.get("uddg");
    const target = uddg || u.toString();
    const parsed = new URL(target);
    return parsed.protocol === "https:" || parsed.protocol === "http:" ? parsed.toString() : "";
  } catch {
    return "";
  }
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

  const query = String(req.query?.q || "").trim().slice(0, 200);
  if (!query) {
    return res.status(400).json({ error: "Missing query parameter 'q'" });
  }
  const limit = Math.min(8, Math.max(1, Number.parseInt(String(req.query?.limit || "5"), 10) || 5));

  try {
    const results = [];
    const seenUrls = new Set();
    const pushResult = (item) => {
      if (results.length >= limit || !item?.url || !item?.title) return;
      const normUrl = item.url.replace(/\/+$/, "");
      if (seenUrls.has(normUrl)) return;
      seenUrls.add(normUrl);
      results.push(item);
    };

    // 1. DuckDuckGo HTML web search
    try {
      const htmlUrl = `https://html.duckduckgo.com/html/?q=${encodeURIComponent(query)}`;
      const htmlResp = await fetch(htmlUrl, {
        headers: {
          "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36",
          "Accept-Language": "en-US,en;q=0.9",
        },
        signal: AbortSignal.timeout(TIMEOUT_MS),
      });
      if (htmlResp.ok) {
        const html = (await htmlResp.text()).slice(0, 250_000);
        const linkRe = /<a[^>]*class="result__a"[^>]*href="([^"]+)"[^>]*>([\s\S]*?)<\/a>/gi;
        const snipRe = /<(?:a|div)[^>]*class="result__snippet"[^>]*>([\s\S]*?)<\/(?:a|div)>/i;
        const links = [...html.matchAll(linkRe)];
        for (let i = 0; i < links.length && results.length < limit; i += 1) {
          const url = unwrapDdgUrl(links[i][1]);
          const title = decodeHtml(links[i][2]);
          const block = html.slice(links[i].index, links[i + 1]?.index ?? html.length);
          const snipMatch = block.match(snipRe);
          const snippet = decodeHtml(snipMatch?.[1] || "");
          if (title && url) {
            pushResult({ source: "Web", title, snippet: snippet || title, url });
          }
        }
      }
    } catch {
      // fall through
    }

    // 2. DuckDuckGo Instant Answer fallback
    if (!results.length) {
      try {
        const ddgUrl = `https://api.duckduckgo.com/?q=${encodeURIComponent(query)}&format=json&no_html=1&skip_disambig=1`;
        const ddgResp = await fetch(ddgUrl, {
          headers: { "User-Agent": "Mozilla/5.0 (compatible; AtlasWeb/1.0)" },
          signal: AbortSignal.timeout(TIMEOUT_MS),
        });
        const ddgRaw = await ddgResp.text();
        if (ddgResp.ok && ddgRaw.trim()) {
          const data = JSON.parse(ddgRaw);
          if (data.AbstractText && data.AbstractURL && /^https?:\/\//i.test(data.AbstractURL)) {
            pushResult({
              source: data.AbstractSource || "DuckDuckGo",
              title: data.Heading || query,
              snippet: data.AbstractText.slice(0, 280),
              url: data.AbstractURL,
            });
          }
          for (const topic of data.RelatedTopics || []) {
            if (results.length >= limit) break;
            if (topic.Text && topic.FirstURL && /^https?:\/\//i.test(topic.FirstURL)) {
              pushResult({
                source: "DuckDuckGo",
                title: topic.Text.split(" - ")[0].slice(0, 80),
                snippet: topic.Text.slice(0, 240),
                url: topic.FirstURL,
              });
            }
          }
        }
      } catch {
        // fall through
      }
    }

    // 3. Wikipedia full-text search fallback
    if (!results.length) {
      const wikiUrl = `https://en.wikipedia.org/w/api.php?action=query&list=search&srsearch=${encodeURIComponent(query)}&srlimit=${limit}&format=json`;
      const wikiResp = await fetch(wikiUrl, {
        headers: { "User-Agent": "AtlasWeb/1.0 (https://atlas-si.vercel.app)" },
        signal: AbortSignal.timeout(TIMEOUT_MS),
      });
      if (wikiResp.ok) {
        const data = await wikiResp.json();
        for (const item of data?.query?.search || []) {
          const title = String(item.title || "");
          if (title) {
            pushResult({
              source: "Wikipedia",
              title,
              snippet: decodeHtml(item.snippet) || `Wikipedia article for ${title}`,
              url: `https://en.wikipedia.org/wiki/${encodeURIComponent(title.replace(/ /g, "_"))}`,
            });
          }
        }
      }
    }

    return res.status(200).json({ query, results });
  } catch {
    return res.status(502).json({ error: "Web search upstream failed" });
  }
}
