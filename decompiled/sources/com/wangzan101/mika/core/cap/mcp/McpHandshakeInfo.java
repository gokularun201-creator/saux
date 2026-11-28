package com.wangzan101.mika.core.cap.mcp;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpHandshake.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpHandshakeInfo;", "", "protocolVersion", "", "serverName", "instructions", "tools", "", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "resources", "Lcom/wangzan101/mika/core/cap/mcp/McpResourceDescriptor;", "prompts", "Lcom/wangzan101/mika/core/cap/mcp/McpPromptDescriptor;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getProtocolVersion", "()Ljava/lang/String;", "getServerName", "getInstructions", "getTools", "()Ljava/util/List;", "getResources", "getPrompts", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpHandshakeInfo {
    private final String instructions;
    private final List<McpPromptDescriptor> prompts;
    private final String protocolVersion;
    private final List<McpResourceDescriptor> resources;
    private final String serverName;
    private final List<McpToolDescriptor> tools;

    public McpHandshakeInfo(String protocolVersion, String str, String str2, List<McpToolDescriptor> tools, List<McpResourceDescriptor> resources, List<McpPromptDescriptor> prompts) {
        Intrinsics.checkNotNullParameter(protocolVersion, "protocolVersion");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        this.protocolVersion = protocolVersion;
        this.serverName = str;
        this.instructions = str2;
        this.tools = tools;
        this.resources = resources;
        this.prompts = prompts;
    }

    public final String getProtocolVersion() {
        return this.protocolVersion;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final List<McpToolDescriptor> getTools() {
        return this.tools;
    }

    public final List<McpResourceDescriptor> getResources() {
        return this.resources;
    }

    public final List<McpPromptDescriptor> getPrompts() {
        return this.prompts;
    }
}
