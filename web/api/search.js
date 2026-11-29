export default async function handler(req, res) {
  const query = String(req.query?.q || "").trim();
  if (!query) {
    return res.status(400).json({ error: "Missing query parameter 'q'" });
  }

  try {
    const url = `https://api.duckduckgo.com/?q=${encodeURIComponent(query)}&format=json&no_html=1&skip_disambig=1`;
    const upstream = await fetch(url, {
      headers: { "User-Agent": "SauxWeb/1.0 (+https://astro-si.vercel.app)" },
    });
    if (!upstream.ok) {
      return res.status(502).json({ error: `DuckDuckGo HTTP ${upstream.status}` });
    }

    const data = await upstream.json();
    const results = [];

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

    return res.status(200).json({ query, results });
  } catch (err) {
    return res.status(500).json({ error: err.message || "Search failed" });
  }
}
