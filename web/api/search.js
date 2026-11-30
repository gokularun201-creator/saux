function decodeHtml(str) {
  return String(str || "")
    .replace(/<[^>]+>/g, " ")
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
    if (uddg) return uddg;
    return u.toString();
  } catch {
    return href;
  }
}

export default async function handler(req, res) {
  const query = String(req.query?.q || "").trim();
  if (!query) {
    return res.status(400).json({ error: "Missing query parameter 'q'" });
  }

  try {
    const results = [];

    // 1. DuckDuckGo HTML web search
    try {
      const htmlUrl = `https://html.duckduckgo.com/html/?q=${encodeURIComponent(query)}`;
      const htmlResp = await fetch(htmlUrl, {
        headers: {
          "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36",
          "Accept-Language": "en-US,en;q=0.9",
        },
      });
      if (htmlResp.ok) {
        const html = await htmlResp.text();
        const linkRe = /<a[^>]*class="result__a"[^>]*href="([^"]+)"[^>]*>([\s\S]*?)<\/a>/gi;
        const snipRe = /<a[^>]*class="result__snippet"[^>]*>([\s\S]*?)<\/a>|<div[^>]*class="result__snippet"[^>]*>([\s\S]*?)<\/div>/gi;
        const links = [...html.matchAll(linkRe)];
        const snips = [...html.matchAll(snipRe)];
        for (let i = 0; i < links.length && results.length < 5; i += 1) {
          const url = unwrapDdgUrl(links[i][1]);
          const title = decodeHtml(links[i][2]);
          const snippet = decodeHtml(snips[i]?.[1] || snips[i]?.[2] || "");
          if (title && url.startsWith("http")) {
            results.push({ source: "Web", title, snippet: snippet || title, url });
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
        });
        const ddgRaw = await ddgResp.text();
        if (ddgResp.ok && ddgRaw.trim()) {
          const data = JSON.parse(ddgRaw);
          if (data.AbstractText && data.AbstractURL) {
            results.push({
              source: data.AbstractSource || "DuckDuckGo",
              title: data.Heading || query,
              snippet: data.AbstractText.slice(0, 280),
              url: data.AbstractURL,
            });
          }
          for (const topic of data.RelatedTopics || []) {
            if (results.length >= 5) break;
            if (topic.Text && topic.FirstURL) {
              results.push({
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
      const wikiUrl = `https://en.wikipedia.org/w/api.php?action=query&list=search&srsearch=${encodeURIComponent(query)}&srlimit=5&format=json`;
      const wikiResp = await fetch(wikiUrl, {
        headers: { "User-Agent": "AtlasWeb/1.0 (https://atlas-si.vercel.app)" },
      });
      if (wikiResp.ok) {
        const data = await wikiResp.json();
        for (const item of data?.query?.search || []) {
          const title = item.title;
          results.push({
            source: "Wikipedia",
            title,
            snippet: decodeHtml(item.snippet) || `Wikipedia article for ${title}`,
            url: `https://en.wikipedia.org/wiki/${encodeURIComponent(title.replace(/ /g, "_"))}`,
          });
        }
      }
    }

    return res.status(200).json({ query, results });
  } catch (err) {
    return res.status(500).json({ error: err.message || "Search failed" });
  }
}
