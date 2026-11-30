# Security Architecture & Hardening (`Atlas` Web Application)

## 1. Architecture & Trust Boundaries
1. **Browser (`index.html`, `app.js`, `styles.css`)**
   - Renders UI and stores user-supplied BYO AI provider keys (`localStorage`).
   - Communicates directly with Supabase (RLS-enforced with publishable key) and user-selected AI providers (`https://api.openai.com`, `https://api.groq.com`, `https://openrouter.ai`, `https://generativelanguage.googleapis.com`).
2. **Vercel Serverless Functions (`api/search.js`, `api/mcp.js`)**
   - `/api/search`: Proxies public web search (DuckDuckGo + Wikipedia) with query truncation (`200` chars), `8s` timeout, and per-IP rate limiting.
   - `/api/mcp`: Proxies JSON-RPC `initialize` probes to HTTPS MCP endpoints with strict SSRF defenses.
3. **Database (`Supabase Postgres` with RLS)**
   - Tables `public.user_profiles`, `public.conversations`, `public.conversation_turns`, and `public.memories` enforce Row-Level Security (`(select auth.uid()) = user_id`).

## 2. Implemented Protections
- **SSRF Prevention (`api/mcp.js`):**
  - Enforces `https:` only, blocks embedded URL credentials, blocks `localhost`/`.local`/`.internal`, validates all resolved DNS IPs against IPv4/IPv6 loopback, RFC1918 private, link-local (`169.254.169.254`), and reserved ranges, disables HTTP redirects (`redirect: "manual"`), enforces a `10s` timeout, and caps response reads at `64KB`.
- **XSS & Link Injection Prevention (`app.js`):**
  - Escapes all dynamic strings rendered via `innerHTML` with `escapeHtml(...)` and validates external links with `safeHttpUrl(...)` (`http:` / `https:` only).
- **Prompt Injection Defense (`app.js`):**
  - Wraps external search results and uploaded file contents in `[UNTRUSTED_WEB_SEARCH_DATA]` / `[UNTRUSTED_FILE_DATA]` delimiters with explicit system boundary instructions.
  - Enforces prompt length (`16,000` chars), file preview (`4,000` chars), and `max_tokens: 2048`.
- **Security Headers (`vercel.json`):**
  - `Content-Security-Policy`, `Strict-Transport-Security`, `X-Content-Type-Options: nosniff`, `X-Frame-Options: DENY`, `Referrer-Policy`, and `Permissions-Policy`.
- **Rate Limiting & Safe Errors:**
  - Per-IP rate limiting on `/api/mcp` (`30/min`) and `/api/search` (`45/min`), `Cache-Control: no-store`, and sanitized upstream error messages.

## 3. Running Tests
```powershell
node --test web/tests/security.test.mjs
```

## 4. Remaining Architectural Note
- Because this app is a **BYO-key client-side web app** with no custom backend database for user secrets, user-entered AI keys remain in browser `localStorage` (masked in UI status as `••••XXXX`). For multi-tenant server-managed keys, move LLM calls behind an authenticated backend proxy with AES-256-GCM encrypted key storage at rest.
