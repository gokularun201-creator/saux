export default function handler(req, res) {
  res.setHeader("Cache-Control", "no-store");
  if (req.method !== "GET") {
    return res.status(405).json({ error: "Method not allowed; use GET" });
  }
  return res.status(200).json({
    ok: true,
    service: "atlas-backend",
    endpoints: ["/api/health", "/api/chat", "/api/mcp", "/api/search", "/api/fetch"],
    timestamp: new Date().toISOString(),
  });
}
