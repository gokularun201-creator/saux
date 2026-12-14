import test from "node:test";
import assert from "node:assert/strict";
import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

import mcpHandler, { isPrivateOrReservedIp, validateSafeExternalUrl } from "../api/mcp.js";
import searchHandler from "../api/search.js";
import chatHandler from "../api/chat.js";
import healthHandler from "../api/health.js";
import fetchHandler from "../api/fetch.js";

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const webDir = path.resolve(__dirname, "..");

function makeRes() {
  const headers = {};
  return {
    statusCode: 200,
    headers,
    body: null,
    setHeader(k, v) {
      headers[k.toLowerCase()] = v;
    },
    status(code) {
      this.statusCode = code;
      return this;
    },
    json(payload) {
      this.body = payload;
      return this;
    },
  };
}

test("SSRF: blocks loopback, private, link-local metadata, and IPv6 local IPs", () => {
  const blocked = [
    "127.0.0.1",
    "10.0.0.1",
    "172.16.0.1",
    "172.31.255.254",
    "192.168.1.1",
    "169.254.169.254",
    "0.0.0.0",
    "::1",
    "fe80::1",
    "fc00::1",
    "::ffff:127.0.0.1",
  ];
  for (const ip of blocked) {
    assert.equal(isPrivateOrReservedIp(ip), true, `Expected ${ip} to be blocked`);
  }
  assert.equal(isPrivateOrReservedIp("8.8.8.8"), false);
});

test("SSRF: validateSafeExternalUrl rejects dangerous URLs and DNS rebinding to private IPs", async () => {
  const badUrls = [
    "http://169.254.169.254/latest/meta-data/",
    "https://127.0.0.1:8080/mcp",
    "https://localhost/mcp",
    "https://10.0.0.5/mcp",
    "https://192.168.0.1/mcp",
    "https://[::1]/mcp",
    "http://example.com/mcp",
    "https://user:pass@example.com/mcp",
    "javascript:alert(1)",
  ];
  for (const u of badUrls) {
    await assert.rejects(() => validateSafeExternalUrl(u), /Invalid|Only https|credentials|blocked|private or reserved/i);
  }

  // Simulated DNS rebinding to metadata IP
  await assert.rejects(
    () => validateSafeExternalUrl("https://rebind.attacker.test/mcp", async () => [{ address: "169.254.169.254", family: 4 }]),
    /private or reserved/i
  );

  // Public IP resolution passes
  const ok = await validateSafeExternalUrl("https://mcp.exa.ai/mcp", async () => [{ address: "93.184.216.34", family: 4 }]);
  assert.equal(ok, "https://mcp.exa.ai/mcp");
});

test("API /api/mcp enforces POST, size limits, and SSRF protection", async () => {
  const resGet = makeRes();
  await mcpHandler({ method: "GET", headers: {} }, resGet);
  assert.equal(resGet.statusCode, 405);

  const resBig = makeRes();
  await mcpHandler({ method: "POST", headers: {}, body: "x".repeat(20 * 1024) }, resBig);
  assert.equal(resBig.statusCode, 413);

  const resSsrf = makeRes();
  await mcpHandler({ method: "POST", headers: {}, body: { url: "https://169.254.169.254/latest/meta-data/" } }, resSsrf);
  assert.equal(resSsrf.statusCode, 400);

  const resCallToolMissing = makeRes();
  await mcpHandler({ method: "POST", headers: {}, body: { url: "https://mcp.exa.ai/mcp", action: "call_tool" } }, resCallToolMissing);
  assert.equal(resCallToolMissing.statusCode, 400);
});

test("API /api/chat enforces auth, SSRF protection on baseUrl, and payload limits", async () => {
  const resGet = makeRes();
  await chatHandler({ method: "GET", headers: {} }, resGet);
  assert.equal(resGet.statusCode, 405);

  const resNoAuth = makeRes();
  await chatHandler({ method: "POST", headers: {}, body: {} }, resNoAuth);
  assert.equal(resNoAuth.statusCode, 401);

  const resSsrf = makeRes();
  await chatHandler(
    {
      method: "POST",
      headers: { authorization: "Bearer test_key_123456" },
      body: { baseUrl: "http://169.254.169.254/latest", model: "gpt-4o-mini", messages: [{ role: "user", content: "hi" }] },
    },
    resSsrf
  );
  assert.equal(resSsrf.statusCode, 400);
});

test("API /api/health returns backend online status", () => {
  const resHealth = makeRes();
  healthHandler({ method: "GET", headers: {} }, resHealth);
  assert.equal(resHealth.statusCode, 200);
  assert.equal(resHealth.body.ok, true);
  assert.ok(resHealth.body.endpoints.includes("/api/chat"));
});

test("API /api/search enforces GET and query validation", async () => {
  const resPost = makeRes();
  await searchHandler({ method: "POST", headers: {} }, resPost);
  assert.equal(resPost.statusCode, 405);

  const resEmpty = makeRes();
  await searchHandler({ method: "GET", headers: {}, query: { q: "   " } }, resEmpty);
  assert.equal(resEmpty.statusCode, 400);
});

test("Security headers and CSP are configured in vercel.json", () => {
  const vercelCfg = JSON.parse(fs.readFileSync(path.join(webDir, "vercel.json"), "utf8"));
  const hdrs = Object.fromEntries(vercelCfg.headers[0].headers.map((h) => [h.key, h.value]));
  assert.ok(hdrs["Content-Security-Policy"].includes("frame-ancestors 'none'"));
  assert.equal(hdrs["X-Frame-Options"], "DENY");
  assert.equal(hdrs["X-Content-Type-Options"], "nosniff");
  assert.ok(hdrs["Strict-Transport-Security"].includes("max-age="));
});

test("Static scan: no leaked provider secrets and no raw innerHTML interpolation in app.js", () => {
  const appJs = fs.readFileSync(path.join(webDir, "app.js"), "utf8");
  assert.equal(/service_role|gsk_[A-Za-z0-9]{10,}|AIza[A-Za-z0-9_-]{10,}|sk-proj-/.test(appJs), false);
  assert.ok(appJs.includes("function escapeHtml("));
  assert.ok(appJs.includes("function safeHttpUrl("));
  assert.ok(appJs.includes("[UNTRUSTED_WEB_SEARCH_DATA]"));
  assert.ok(appJs.includes("[UNTRUSTED_FILE_DATA"));
});

test("API /api/fetch enforces GET, url validation, and SSRF protection", async () => {
  const resPost = makeRes();
  await fetchHandler({ method: "POST", headers: {}, query: {} }, resPost);
  assert.equal(resPost.statusCode, 405);

  const resMissing = makeRes();
  await fetchHandler({ method: "GET", headers: {}, query: {} }, resMissing);
  assert.equal(resMissing.statusCode, 400);

  const resSsrf = makeRes();
  await fetchHandler({ method: "GET", headers: {}, query: { url: "http://169.254.169.254/latest/meta-data/" } }, resSsrf);
  assert.equal(resSsrf.statusCode, 400);
});

test("PWA manifest.json is valid standalone config", () => {
  const manifest = JSON.parse(fs.readFileSync(path.join(webDir, "manifest.json"), "utf8"));
  assert.ok(manifest.name);
  assert.equal(manifest.start_url, "/");
  assert.equal(manifest.display, "standalone");
  assert.ok(Array.isArray(manifest.icons) && manifest.icons.length > 0);
});

test("Conditional PDF/HTML/Edit chat buttons and [UNTRUSTED_TOOL_OUTPUT] boundary are preserved", () => {
  const appJs = fs.readFileSync(path.join(webDir, "app.js"), "utf8");
  assert.ok(appJs.includes("if (msg.offerPdf || msg.offerHtml)"));
  assert.ok(appJs.includes("if (msg.offerPdf)"));
  assert.ok(appJs.includes("if (msg.offerHtml)"));
  assert.ok(appJs.includes("[UNTRUSTED_TOOL_OUTPUT]"));
});

test("API /api/chat validates model & messages and exports maxDuration", async () => {
  const chatSrc = fs.readFileSync(path.join(webDir, "api", "chat.js"), "utf8");
  assert.ok(chatSrc.includes("export const maxDuration = 60"));
  const resBad = makeRes();
  await chatHandler(
    {
      method: "POST",
      headers: { authorization: "Bearer test-key-123" },
      body: { baseUrl: "https://api.openai.com/v1", model: "", messages: [] },
    },
    resBad
  );
  assert.equal(resBad.statusCode, 400);
});

test("Agent workspace, regex, and balanced JSON tool parser capabilities are intact", () => {
  const appJs = fs.readFileSync(path.join(webDir, "app.js"), "utf8");
  assert.ok(appJs.includes('name === "edit_workspace_file"'));
  assert.ok(appJs.includes('name === "search_workspace_files"'));
  assert.ok(appJs.includes('name === "regex_extract"'));
  assert.ok(appJs.includes('name === "json_query"'));
  assert.ok(appJs.includes('name === "csv_parse"'));
  assert.ok(appJs.includes('name === "url_parse"'));
  assert.ok(appJs.includes('name === "date_calc"'));
  assert.ok(appJs.includes('name === "diff_texts"'));
  assert.ok(appJs.includes('name === "sort_dedupe"'));
  assert.ok(appJs.includes('name === "unit_convert"'));
  assert.ok(appJs.includes('name === "random_choice"'));
  assert.ok(appJs.includes('name === "url_encode"'));
  assert.ok(appJs.includes('name === "jwt_decode"'));
  assert.ok(appJs.includes('name === "rename_workspace_file"'));
  assert.ok(appJs.includes("Malformed JSON arguments in tool call"));
  assert.ok(appJs.includes("maxAgentSteps = 7"));
});

test("API /api/mcp parses SSE and JSON-RPC responses", () => {
  const mcpSrc = fs.readFileSync(path.join(webDir, "api", "mcp.js"), "utf8");
  assert.ok(mcpSrc.includes("text/event-stream"));
  assert.ok(mcpSrc.includes("parsed: parsedJson"));
});

test("API /api/fetch extracts meta description, links, XML/RSS feeds, and pretty-prints JSON", () => {
  const fetchSrc = fs.readFileSync(path.join(webDir, "api", "fetch.js"), "utf8");
  assert.ok(fetchSrc.includes("description"));
  assert.ok(fetchSrc.includes("links"));
  assert.ok(fetchSrc.includes("xmlFeedToReadableText"));
  assert.ok(fetchSrc.includes("JSON.stringify(JSON.parse(rawText), null, 2)"));
});

test("API /api/chat forwards Retry-After and /api/search supports limit & entity decoding", () => {
  const chatSrc = fs.readFileSync(path.join(webDir, "api", "chat.js"), "utf8");
  const searchSrc = fs.readFileSync(path.join(webDir, "api", "search.js"), "utf8");
  assert.ok(chatSrc.includes('"Retry-After"'));
  assert.ok(searchSrc.includes("req.query?.limit"));
  assert.ok(searchSrc.includes("fromCodePoint"));
});

test("API /api/chat rejects non-POST and invalid JSON payloads", async () => {
  const resGet = makeRes();
  await chatHandler({ method: "GET", headers: {} }, resGet);
  assert.equal(resGet.statusCode, 405);

  const resBadJson = makeRes();
  await chatHandler({ method: "POST", headers: { authorization: "Bearer test-key-123" }, body: "{bad-json" }, resBadJson);
  assert.equal(resBadJson.statusCode, 400);

  const chatSrc = fs.readFileSync(path.join(webDir, "api", "chat.js"), "utf8");
  assert.ok(chatSrc.includes("res.headersSent"));
  assert.ok(chatSrc.includes("504"));
  assert.ok(chatSrc.includes("reader.cancel()"));
});
