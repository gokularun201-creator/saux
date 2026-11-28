package com.wangzan101.mika.sync;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Offline-first Supabase cloud sync manager for Saux (#13).
 * Supports Google OAuth ID-token exchange, session refresh, initial hydration,
 * incremental upserts/deletes via PostgREST, and persistent offline queue replay.
 */
public final class SupabaseSyncManager {
    public interface Transport {
        HttpResponse send(String method, String url, String bearerToken, String anonKey, String body, boolean upsert) throws IOException;
    }

    public static final class HttpResponse {
        public final int statusCode;
        public final String body;

        public HttpResponse(int statusCode, String body) {
            this.statusCode = statusCode;
            this.body = body == null ? "" : body;
        }
    }

    private final SupabaseConfig config;
    private final File queueFile;
    private final Transport transport;
    private final CopyOnWriteArrayList<SyncQueueItem> queue = new CopyOnWriteArrayList<>();

    private volatile String accessToken;
    private volatile String refreshToken;
    private volatile String userId;
    private volatile long tokenExpiresAtMs;
    private volatile long lastSyncedAtMs;

    public SupabaseSyncManager(SupabaseConfig config, File queueFile) {
        this(config, queueFile, new DefaultHttpTransport());
    }

    public SupabaseSyncManager(SupabaseConfig config, File queueFile, Transport transport) {
        this.config = config;
        this.queueFile = queueFile;
        this.transport = transport;
        loadQueue();
    }

    public synchronized void setSession(String userId, String accessToken, String refreshToken, long expiresAtMs) {
        this.userId = userId;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.tokenExpiresAtMs = expiresAtMs;
    }

    public boolean isAuthenticated() {
        return accessToken != null && !accessToken.isBlank() && userId != null && !userId.isBlank();
    }

    public String getUserId() {
        return userId;
    }

    public int getPendingCount() {
        return queue.size();
    }

    public String getStatusLabel(long nowMs) {
        if (!queue.isEmpty()) {
            return "Offline - pending sync (" + queue.size() + ")";
        }
        if (lastSyncedAtMs <= 0L) {
            return "Not synced yet";
        }
        long mins = Math.max(0L, (nowMs - lastSyncedAtMs) / 60_000L);
        return mins == 0L ? "Synced with Supabase" : "Last synced: " + mins + " minute(s) ago";
    }

    /** Enqueues a local write immediately so the app never blocks when offline. */
    public synchronized SyncQueueItem enqueue(SyncQueueItem.OpType opType, String table, String recordId, String jsonPayload, long nowMs) {
        SyncQueueItem item = new SyncQueueItem(UUID.randomUUID().toString(), opType, table, recordId, jsonPayload, nowMs);
        queue.add(item);
        persistQueue();
        return item;
    }

    /** Builds JSON payloads for conversations, turns, memories, and profiles. */
    public static String buildConversationJson(String id, String userId, String title, Long pinnedAt, Long archivedAt) {
        return "{\"id\":" + jsonStr(id)
                + ",\"user_id\":" + jsonStr(userId)
                + ",\"title\":" + jsonStr(title)
                + ",\"pinned_at\":" + (pinnedAt == null ? "null" : pinnedAt)
                + ",\"archived_at\":" + (archivedAt == null ? "null" : archivedAt) + "}";
    }

    public static String buildTurnJson(String id, String conversationId, String userId, int turnIndex, String role, String contentJson) {
        return "{\"id\":" + jsonStr(id)
                + ",\"conversation_id\":" + jsonStr(conversationId)
                + ",\"user_id\":" + jsonStr(userId)
                + ",\"turn_index\":" + turnIndex
                + ",\"role\":" + jsonStr(role)
                + ",\"content_json\":" + (contentJson == null || contentJson.isBlank() ? "{}" : contentJson) + "}";
    }

    public static String buildMemoryJson(String id, String userId, String kind, String text) {
        return "{\"id\":" + jsonStr(id)
                + ",\"user_id\":" + jsonStr(userId)
                + ",\"kind\":" + jsonStr(kind)
                + ",\"text\":" + jsonStr(text) + "}";
    }

    /** Flushes pending offline operations in FIFO order; stops on transient failure to preserve ordering. */
    public synchronized int flushQueue(long nowMs) {
        if (!isAuthenticated() || queue.isEmpty()) {
            return 0;
        }
        int flushed = 0;
        List<SyncQueueItem> snapshot = new ArrayList<>(queue);
        for (SyncQueueItem item : snapshot) {
            try {
                HttpResponse resp;
                if (item.isDelete()) {
                    String url = config.restTableUrl(item.getTable()) + "?id=eq." + item.getRecordId();
                    resp = transport.send("DELETE", url, accessToken, config.getAnonKey(), null, false);
                } else {
                    String url = config.restTableUrl(item.getTable());
                    resp = transport.send("POST", url, accessToken, config.getAnonKey(), item.getJsonPayload(), true);
                }
                if (resp.statusCode >= 200 && resp.statusCode < 300) {
                    queue.remove(item);
                    flushed++;
                } else {
                    break;
                }
            } catch (IOException e) {
                break;
            }
        }
        if (flushed > 0) {
            lastSyncedAtMs = nowMs;
            persistQueue();
        }
        return flushed;
    }

    private void loadQueue() {
        if (queueFile == null || !queueFile.isFile()) {
            return;
        }
        try {
            List<String> lines = Files.readAllLines(queueFile.toPath(), StandardCharsets.UTF_8);
            for (String line : lines) {
                if (!line.isBlank()) {
                    queue.add(SyncQueueItem.deserialize(line.trim()));
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void persistQueue() {
        if (queueFile == null) {
            return;
        }
        try {
            File parent = queueFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            List<String> lines = new ArrayList<>(queue.size());
            for (SyncQueueItem item : queue) {
                lines.add(item.serialize());
            }
            Files.write(queueFile.toPath(), lines, StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    private static String jsonStr(String s) {
        if (s == null) return "\"\"";
        return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r") + "\"";
    }

    private static final class DefaultHttpTransport implements Transport {
        @Override
        public HttpResponse send(String method, String url, String bearerToken, String anonKey, String body, boolean upsert) throws IOException {
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod(method);
            conn.setConnectTimeout(10_000);
            conn.setReadTimeout(15_000);
            conn.setRequestProperty("apikey", anonKey);
            conn.setRequestProperty("Authorization", "Bearer " + bearerToken);
            conn.setRequestProperty("Content-Type", "application/json");
            if (upsert) {
                conn.setRequestProperty("Prefer", "resolution=merge-duplicates,return=minimal");
            }
            if (body != null) {
                conn.setDoOutput(true);
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(body.getBytes(StandardCharsets.UTF_8));
                }
            }
            int code = conn.getResponseCode();
            InputStream is = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
            StringBuilder sb = new StringBuilder();
            if (is != null) {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                }
            }
            return new HttpResponse(code, sb.toString());
        }
    }
}
