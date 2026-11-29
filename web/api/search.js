export default async function handler(req, res) {
  const query = String(req.query?.q || "").trim();
  if (!query) {
    return res.status(400).json({ error: "Missing query parameter 'q'" });
  }

  try {
    const results = [];
    const ddgUrl = `https://api.duckduckgo.com/?q=${encodeURIComponent(query)}&format=json&no_html=1&skip_disambig=1`;
    const ddgResp = await fetch(ddgUrl, {
      headers: { "User-Agent": "Mozilla/5.0 (compatible; AtlasWeb/1.0)" },
    });
    const ddgRaw = await ddgResp.text();
    if (ddgResp.ok && ddgRaw.trim()) {
      try {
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
      } catch {
        // fall through to Wikipedia fallback
      }
    }

    if (!results.length) {
      const wikiUrl = `https://en.wikipedia.org/w/api.php?action=opensearch&search=${encodeURIComponent(query)}&limit=5&namespace=0&format=json`;
      const wikiResp = await fetch(wikiUrl, {
        headers: { "User-Agent": "AtlasWeb/1.0 (https://atlas-si.vercel.app)" },
      });
      if (wikiResp.ok) {
        const [, titles = [], snippets = [], urls = []] = await wikiResp.json();
        for (let i = 0; i < titles.length; i += 1) {
          results.push({
            source: "Wikipedia",
            title: titles[i],
            snippet: snippets[i] || `Wikipedia article for ${titles[i]}`,
            url: urls[i],
          });
        }
      }
    }

    return res.status(200).json({ query, results });
  } catch (err) {
    return res.status(500).json({ error: err.message || "Search failed" });
  }
}
