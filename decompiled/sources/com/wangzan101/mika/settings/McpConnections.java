package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.cap.mcp.McpConnection;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u001b\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R#\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/settings/McpConnections;", "", "connections", "", "Lcom/wangzan101/mika/core/cap/mcp/McpConnection;", AppAfterTask.CLOSE, "Lkotlin/Function0;", "", "failures", "Lkotlin/Pair;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/util/List;)V", "getConnections", "()Ljava/util/List;", "getClose", "()Lkotlin/jvm/functions/Function0;", "getFailures", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpConnections {
    public static final int $stable = 8;
    private final Function0<Unit> close;
    private final List<McpConnection> connections;
    private final List<Pair<String, String>> failures;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ McpConnections copy$default(McpConnections mcpConnections, List list, Function0 function0, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mcpConnections.connections;
        }
        if ((i & 2) != 0) {
            function0 = mcpConnections.close;
        }
        if ((i & 4) != 0) {
            list2 = mcpConnections.failures;
        }
        return mcpConnections.copy(list, function0, list2);
    }

    public final List<McpConnection> component1() {
        return this.connections;
    }

    public final Function0<Unit> component2() {
        return this.close;
    }

    public final List<Pair<String, String>> component3() {
        return this.failures;
    }

    public final McpConnections copy(List<McpConnection> connections, Function0<Unit> close, List<Pair<String, String>> failures) {
        Intrinsics.checkNotNullParameter(connections, "connections");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(failures, "failures");
        return new McpConnections(connections, close, failures);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpConnections)) {
            return false;
        }
        McpConnections mcpConnections = (McpConnections) other;
        return Intrinsics.areEqual(this.connections, mcpConnections.connections) && Intrinsics.areEqual(this.close, mcpConnections.close) && Intrinsics.areEqual(this.failures, mcpConnections.failures);
    }

    public int hashCode() {
        return (((this.connections.hashCode() * 31) + this.close.hashCode()) * 31) + this.failures.hashCode();
    }

    public String toString() {
        return "McpConnections(connections=" + this.connections + ", close=" + this.close + ", failures=" + this.failures + ")";
    }

    public McpConnections(List<McpConnection> connections, Function0<Unit> close, List<Pair<String, String>> failures) {
        Intrinsics.checkNotNullParameter(connections, "connections");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(failures, "failures");
        this.connections = connections;
        this.close = close;
        this.failures = failures;
    }

    public final List<McpConnection> getConnections() {
        return this.connections;
    }

    public final Function0<Unit> getClose() {
        return this.close;
    }

    public /* synthetic */ McpConnections(List list, Function0 function0, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, function0, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<Pair<String, String>> getFailures() {
        return this.failures;
    }
}
