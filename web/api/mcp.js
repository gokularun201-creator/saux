export default async function handler(req, res) {
  if (req.method !== "POST") {
    return res.status(405).json({ error: "Method not allowed; use POST" });
  }

  let body = req.body;
  if (typeof body === "string") {
    try {
      body = JSON.parse(body);
    } catch {
      return res.status(400).json({ error: "Invalid JSON body" });
    }
  }

  const targetUrl = String(body?.url || "").trim();
  if (!targetUrl || !/^https?:\/\//i.test(targetUrl)) {
    return res.status(400).json({ error: "Valid http:// or https:// MCP URL is required" });
  }

  try {
    const rpcPayload = body?.rpc || {
      jsonrpc: "2.0",
      id: 1,
      method: "initialize",
      params: {
        protocolVersion: "2024-11-05",
        capabilities: {},
        clientInfo: { name: "AtlasWeb", version: "1.0" },
      },
    };

    const upstream = await fetch(targetUrl, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Accept: "application/json, text/event-stream",
      },
      body: JSON.stringify(rpcPayload),
    });

    const text = await upstream.text();
    return res.status(200).json({
      status: upstream.status,
      ok: upstream.ok,
      body: text.slice(0, 2000),
    });
  } catch (err) {
    return res.status(502).json({ error: err.message || "MCP probe failed" });
  }
}
