package com.wangzan101.mika.sync;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;

/**
 * Offline-first sync queue operation for Supabase PostgREST (#13).
 */
public final class SyncQueueItem {
    public enum OpType {
        UPSERT_PROFILE,
        UPSERT_CONVERSATION,
        DELETE_CONVERSATION,
        UPSERT_TURN,
        UPSERT_MEMORY,
        DELETE_MEMORY
    }

    private final String id;
    private final OpType opType;
    private final String table;
    private final String recordId;
    private final String jsonPayload;
    private final long enqueuedAtMs;

    public SyncQueueItem(String id, OpType opType, String table, String recordId, String jsonPayload, long enqueuedAtMs) {
        this.id = Objects.requireNonNull(id, "id");
        this.opType = Objects.requireNonNull(opType, "opType");
        this.table = Objects.requireNonNull(table, "table");
        this.recordId = Objects.requireNonNull(recordId, "recordId");
        this.jsonPayload = jsonPayload == null ? "{}" : jsonPayload;
        this.enqueuedAtMs = enqueuedAtMs;
    }

    public String getId() { return id; }
    public OpType getOpType() { return opType; }
    public String getTable() { return table; }
    public String getRecordId() { return recordId; }
    public String getJsonPayload() { return jsonPayload; }
    public long getEnqueuedAtMs() { return enqueuedAtMs; }

    public boolean isDelete() {
        return opType == OpType.DELETE_CONVERSATION || opType == OpType.DELETE_MEMORY;
    }

    public String serialize() {
        return b64(id) + "|" + opType.name() + "|" + b64(table) + "|" + b64(recordId) + "|" + b64(jsonPayload) + "|" + enqueuedAtMs;
    }

    public static SyncQueueItem deserialize(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid SyncQueueItem line");
        }
        return new SyncQueueItem(
                unb64(parts[0]),
                OpType.valueOf(parts[1]),
                unb64(parts[2]),
                unb64(parts[3]),
                unb64(parts[4]),
                Long.parseLong(parts[5])
        );
    }

    private static String b64(String s) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(s.getBytes(StandardCharsets.UTF_8));
    }

    private static String unb64(String s) {
        return new String(Base64.getUrlDecoder().decode(s), StandardCharsets.UTF_8);
    }
}
