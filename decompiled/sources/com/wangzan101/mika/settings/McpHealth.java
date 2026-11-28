package com.wangzan101.mika.settings;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/settings/McpHealth;", "", "ok", "", "message", "", "tools", "", "atMs", "", "<init>", "(ZLjava/lang/String;Ljava/util/List;J)V", "getOk", "()Z", "getMessage", "()Ljava/lang/String;", "getTools", "()Ljava/util/List;", "getAtMs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpHealth {
    public static final int $stable = 8;
    private final long atMs;
    private final String message;
    private final boolean ok;
    private final List<String> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ McpHealth copy$default(McpHealth mcpHealth, boolean z, String str, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mcpHealth.ok;
        }
        if ((i & 2) != 0) {
            str = mcpHealth.message;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            list = mcpHealth.tools;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            j = mcpHealth.atMs;
        }
        return mcpHealth.copy(z, str2, list2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<String> component3() {
        return this.tools;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    public final McpHealth copy(boolean ok, String message, List<String> tools, long atMs) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        return new McpHealth(ok, message, tools, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpHealth)) {
            return false;
        }
        McpHealth mcpHealth = (McpHealth) other;
        return this.ok == mcpHealth.ok && Intrinsics.areEqual(this.message, mcpHealth.message) && Intrinsics.areEqual(this.tools, mcpHealth.tools) && this.atMs == mcpHealth.atMs;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.ok) * 31;
        String str = this.message;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tools.hashCode()) * 31) + Long.hashCode(this.atMs);
    }

    public String toString() {
        return "McpHealth(ok=" + this.ok + ", message=" + this.message + ", tools=" + this.tools + ", atMs=" + this.atMs + ")";
    }

    public McpHealth(boolean z, String str, List<String> tools, long j) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.ok = z;
        this.message = str;
        this.tools = tools;
        this.atMs = j;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final List<String> getTools() {
        return this.tools;
    }
}
