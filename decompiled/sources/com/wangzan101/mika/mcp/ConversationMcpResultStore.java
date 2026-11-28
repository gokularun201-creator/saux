package com.wangzan101.mika.mcp;

import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.cap.mcp.McpResultStore;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConversationMcpResultStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ \u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/mcp/ConversationMcpResultStore;", "Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", VoiceVendors.F_WORKSPACE, "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;)V", TerminalActivity.EXTRA_CONVERSATION, "", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Ljava/lang/String;)V", "save", "serverId", "toolName", "content", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConversationMcpResultStore implements McpResultStore {
    public static final int $stable = 8;
    private final SandboxDirs dirs;
    private final WorkspaceKey workspace;

    public ConversationMcpResultStore(SandboxDirs dirs, WorkspaceKey workspace) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        this.dirs = dirs;
        this.workspace = workspace;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationMcpResultStore(SandboxDirs dirs, String conversationId) {
        this(dirs, new WorkspaceKey.Conversation(conversationId));
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // com.wangzan101.mika.core.cap.mcp.McpResultStore
    public String save(String serverId, String toolName, String content) throws IOException {
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(content, "content");
        File fileWorkspace = this.dirs.workspace(this.workspace);
        this.dirs.ensureBindSources(fileWorkspace);
        String str = "mcp-results/" + StringsKt.take(new Regex("[^A-Za-z0-9_-]").replace(serverId, "_"), 40) + "-" + StringsKt.take(new Regex("[^A-Za-z0-9_-]").replace(toolName, "_"), 40) + "-" + UUID.randomUUID() + ".txt";
        GatedFile gatedFileCreateNew$default = WorkspaceFileGate.createNew$default(this.dirs.getGate(), fileWorkspace, str, null, 4, null);
        try {
            byte[] bytes = content.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            gatedFileCreateNew$default.write(bytes);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(gatedFileCreateNew$default, null);
            return WebLimitsKt.WORKSPACE_PREFIX + str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(gatedFileCreateNew$default, th);
                throw th2;
            }
        }
    }
}
