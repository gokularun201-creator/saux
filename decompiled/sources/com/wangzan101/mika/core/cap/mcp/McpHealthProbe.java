package com.wangzan101.mika.core.cap.mcp;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * Streamable HTTP MCP health-check probe (#15).
 * Uses JSON-RPC POST initialize (instead of GET/HEAD which return HTTP 405 on
 * Exa/Tavily/HuggingFace streamable-http servers) and treats 200 and 401 as alive.
 */
public final class McpHealthProbe {
    public static final String INITIALIZE_JSON =
            "{\"jsonrpc\":\"2.0\",\"id\":1,\"method\":\"initialize\","
            + "\"params\":{\"protocolVersion\":\"2025-03-26\",\"capabilities\":{},"
            + "\"clientInfo\":{\"name\":\"Saux\",\"version\":\"0.1.51\"}}}";

    public interface Transport {
        int post(String url, Map<String, String> headers, String jsonBody) throws IOException;
    }

    public static final class ProbeResult {
        public final boolean alive;
        public final boolean authRequired;
        public final int statusCode;

        public ProbeResult(boolean alive, boolean authRequired, int statusCode) {
            this.alive = alive;
            this.authRequired = authRequired;
            this.statusCode = statusCode;
        }
    }

    private McpHealthProbe() {
    }

    public static ProbeResult probe(String url, Map<String, String> headers) throws IOException {
        return probe(url, headers, new DefaultTransport());
    }

    public static ProbeResult probe(String url, Map<String, String> headers, Transport transport) throws IOException {
        int code = transport.post(url, headers, INITIALIZE_JSON);
        if (code >= 200 && code < 300) {
            return new ProbeResult(true, false, code);
        }
        if (code == 401) {
            return new ProbeResult(true, true, code);
        }
        return new ProbeResult(false, false, code);
    }

    private static final class DefaultTransport implements Transport {
        @Override
        public int post(String url, Map<String, String> headers, String jsonBody) throws IOException {
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(10_000);
            conn.setReadTimeout(10_000);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Accept", "application/json, text/event-stream");
            if (headers != null) {
                for (Map.Entry<String, String> e : headers.entrySet()) {
                    conn.setRequestProperty(e.getKey(), e.getValue());
                }
            }
            conn.setDoOutput(true);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
            }
            return conn.getResponseCode();
        }
    }
}
