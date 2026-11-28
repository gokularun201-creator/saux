package com.wangzan101.mika.settings;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/settings/McpTestResult;", "", "serverName", "", "instructions", "tools", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getServerName", "()Ljava/lang/String;", "getInstructions", "getTools", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpTestResult {
    public static final int $stable = 8;
    private final String instructions;
    private final String serverName;
    private final List<String> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ McpTestResult copy$default(McpTestResult mcpTestResult, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpTestResult.serverName;
        }
        if ((i & 2) != 0) {
            str2 = mcpTestResult.instructions;
        }
        if ((i & 4) != 0) {
            list = mcpTestResult.tools;
        }
        return mcpTestResult.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServerName() {
        return this.serverName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    public final List<String> component3() {
        return this.tools;
    }

    public final McpTestResult copy(String serverName, String instructions, List<String> tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        return new McpTestResult(serverName, instructions, tools);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpTestResult)) {
            return false;
        }
        McpTestResult mcpTestResult = (McpTestResult) other;
        return Intrinsics.areEqual(this.serverName, mcpTestResult.serverName) && Intrinsics.areEqual(this.instructions, mcpTestResult.instructions) && Intrinsics.areEqual(this.tools, mcpTestResult.tools);
    }

    public int hashCode() {
        String str = this.serverName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.instructions;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.tools.hashCode();
    }

    public String toString() {
        return "McpTestResult(serverName=" + this.serverName + ", instructions=" + this.instructions + ", tools=" + this.tools + ")";
    }

    public McpTestResult(String str, String str2, List<String> tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.serverName = str;
        this.instructions = str2;
        this.tools = tools;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final List<String> getTools() {
        return this.tools;
    }
}
