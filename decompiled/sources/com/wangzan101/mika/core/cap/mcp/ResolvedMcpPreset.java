package com.wangzan101.mika.core.cap.mcp;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpPreset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JY\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/ResolvedMcpPreset;", "", ImagesContract.URL, "", "argv", "", "headers", "", "environment", "auth", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getArgv", "()Ljava/util/List;", "getHeaders", "()Ljava/util/Map;", "getEnvironment", "getAuth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResolvedMcpPreset {
    private final List<String> argv;
    private final String auth;
    private final Map<String, String> environment;
    private final Map<String, String> headers;
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResolvedMcpPreset copy$default(ResolvedMcpPreset resolvedMcpPreset, String str, List list, Map map, Map map2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resolvedMcpPreset.url;
        }
        if ((i & 2) != 0) {
            list = resolvedMcpPreset.argv;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            map = resolvedMcpPreset.headers;
        }
        Map map3 = map;
        if ((i & 8) != 0) {
            map2 = resolvedMcpPreset.environment;
        }
        Map map4 = map2;
        if ((i & 16) != 0) {
            str2 = resolvedMcpPreset.auth;
        }
        return resolvedMcpPreset.copy(str, list2, map3, map4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final List<String> component2() {
        return this.argv;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    public final Map<String, String> component4() {
        return this.environment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuth() {
        return this.auth;
    }

    public final ResolvedMcpPreset copy(String url, List<String> argv, Map<String, String> headers, Map<String, String> environment, String auth) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(argv, "argv");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(auth, "auth");
        return new ResolvedMcpPreset(url, argv, headers, environment, auth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedMcpPreset)) {
            return false;
        }
        ResolvedMcpPreset resolvedMcpPreset = (ResolvedMcpPreset) other;
        return Intrinsics.areEqual(this.url, resolvedMcpPreset.url) && Intrinsics.areEqual(this.argv, resolvedMcpPreset.argv) && Intrinsics.areEqual(this.headers, resolvedMcpPreset.headers) && Intrinsics.areEqual(this.environment, resolvedMcpPreset.environment) && Intrinsics.areEqual(this.auth, resolvedMcpPreset.auth);
    }

    public int hashCode() {
        return (((((((this.url.hashCode() * 31) + this.argv.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.environment.hashCode()) * 31) + this.auth.hashCode();
    }

    public String toString() {
        return "ResolvedMcpPreset(url=" + this.url + ", argv=" + this.argv + ", headers=" + this.headers + ", environment=" + this.environment + ", auth=" + this.auth + ")";
    }

    public ResolvedMcpPreset(String url, List<String> argv, Map<String, String> headers, Map<String, String> environment, String auth) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(argv, "argv");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(auth, "auth");
        this.url = url;
        this.argv = argv;
        this.headers = headers;
        this.environment = environment;
        this.auth = auth;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<String> getArgv() {
        return this.argv;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Map<String, String> getEnvironment() {
        return this.environment;
    }

    public final String getAuth() {
        return this.auth;
    }
}
