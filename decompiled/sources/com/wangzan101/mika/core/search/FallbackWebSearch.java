package com.wangzan101.mika.core.search;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Keyless fallback web search provider using DuckDuckGo HTML endpoint (#15).
 * Used automatically when the active LLM provider is non-Gemini (e.g., DeepSeek,
 * OpenAI, Anthropic) or when GoogleGroundingSearch fails with HTTP 400/401.
 */
public final class FallbackWebSearch {
    private static final String DDG_HTML_URL = "https://html.duckduckgo.com/html/?q=";
    private static final Pattern LINK_PATTERN = Pattern.compile(
            "<a[^>]*class=\"[^\"]*result__a[^\"]*\"[^>]*href=\"([^\"]+)\"[^>]*>(.*?)</a>",
            Pattern.DOTALL | Pattern.CASE_INSENSITIVE);
    private static final Pattern SNIPPET_PATTERN = Pattern.compile(
            "<a[^>]*class=\"[^\"]*result__snippet[^\"]*\"[^>]*>(.*?)</a>|<div[^>]*class=\"[^\"]*result__snippet[^\"]*\"[^>]*>(.*?)</div>",
            Pattern.DOTALL | Pattern.CASE_INSENSITIVE);

    public interface HttpFetcher {
        String get(String url) throws IOException;
    }

    private FallbackWebSearch() {
    }

    public static WebSearchResult search(String query, int count) {
        return search(query, count, new DefaultFetcher());
    }

    public static WebSearchResult search(String query, int count, HttpFetcher fetcher) {
        if (query == null || query.isBlank()) {
            return new WebSearchResult.Failure("invalid_query", "Search query must not be blank.", null);
        }
        int limit = Math.max(1, Math.min(count, 3));
        try {
            String url = DDG_HTML_URL + URLEncoder.encode(query.trim(), StandardCharsets.UTF_8);
            String html = fetcher.get(url);
            List<WebSearchHit> hits = parseDuckDuckGoHtml(html, limit);
            return new WebSearchResult.Success(hits);
        } catch (IOException e) {
            return new WebSearchResult.Failure("fallback_network_error",
                    "Fallback web search failed: " + e.getMessage(), null);
        }
    }

    public static List<WebSearchHit> parseDuckDuckGoHtml(String html, int limit) {
        List<WebSearchHit> hits = new ArrayList<>();
        if (html == null || html.isEmpty()) {
            return hits;
        }
        Matcher linkMatcher = LINK_PATTERN.matcher(html);
        Matcher snippetMatcher = SNIPPET_PATTERN.matcher(html);
        while (hits.size() < limit && linkMatcher.find()) {
            String rawHref = linkMatcher.group(1);
            String title = stripTags(linkMatcher.group(2));
            String snippet = "";
            if (snippetMatcher.find()) {
                String g1 = snippetMatcher.group(1);
                String g2 = snippetMatcher.group(2);
                snippet = stripTags(g1 != null ? g1 : (g2 != null ? g2 : ""));
            }
            String cleanUrl = unwrapDdgRedirect(rawHref);
            if (!title.isEmpty() && !cleanUrl.isEmpty()) {
                if (title.length() > 80) {
                    title = title.substring(0, 80);
                }
                if (snippet.length() > 140) {
                    snippet = snippet.substring(0, 140);
                }
                hits.add(new WebSearchHit(title, cleanUrl, snippet));
            }
        }
        return hits;
    }

    private static String unwrapDdgRedirect(String href) {
        if (href == null) return "";
        int idx = href.indexOf("uddg=");
        if (idx >= 0) {
            String encoded = href.substring(idx + 5);
            int amp = encoded.indexOf('&');
            if (amp >= 0) {
                encoded = encoded.substring(0, amp);
            }
            return URLDecoder.decode(encoded, StandardCharsets.UTF_8);
        }
        if (href.startsWith("//")) {
            return "https:" + href;
        }
        return href;
    }

    private static String stripTags(String s) {
        if (s == null) return "";
        return s.replaceAll("<[^>]+>", "")
                .replace("&amp;", "&")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&quot;", "\"")
                .replace("&#39;", "'")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private static final class DefaultFetcher implements HttpFetcher {
        @Override
        public String get(String url) throws IOException {
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(10_000);
            conn.setReadTimeout(15_000);
            conn.setRequestProperty("User-Agent", "Saux (+https://github.com/Arvindvincentz/mika-phone)");
            int code = conn.getResponseCode();
            InputStream is = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
            if (is == null) {
                throw new IOException("Empty response HTTP " + code);
            }
            StringBuilder sb = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line).append('\n');
                }
            }
            if (code >= 400) {
                throw new IOException("HTTP " + code);
            }
            return sb.toString();
        }
    }
}
