package com.wangzan101.mika.task;

import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.plugin.PluginPromptHook;
import com.wangzan101.mika.settings.RunApproval;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAssembly.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/task/RunTools;", "", "runApproval", "Lcom/wangzan101/mika/settings/RunApproval;", "promptHook", "Lcom/wangzan101/mika/plugin/PluginPromptHook;", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "<init>", "(Lcom/wangzan101/mika/settings/RunApproval;Lcom/wangzan101/mika/plugin/PluginPromptHook;Lcom/wangzan101/mika/core/tool/ToolDispatcher;)V", "getRunApproval", "()Lcom/wangzan101/mika/settings/RunApproval;", "getPromptHook", "()Lcom/wangzan101/mika/plugin/PluginPromptHook;", "getTools", "()Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunTools {
    public static final int $stable = 8;
    private final PluginPromptHook promptHook;
    private final RunApproval runApproval;
    private final ToolDispatcher tools;

    public RunTools(RunApproval runApproval, PluginPromptHook promptHook, ToolDispatcher tools) {
        Intrinsics.checkNotNullParameter(runApproval, "runApproval");
        Intrinsics.checkNotNullParameter(promptHook, "promptHook");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.runApproval = runApproval;
        this.promptHook = promptHook;
        this.tools = tools;
    }

    public final PluginPromptHook getPromptHook() {
        return this.promptHook;
    }

    public final RunApproval getRunApproval() {
        return this.runApproval;
    }

    public final ToolDispatcher getTools() {
        return this.tools;
    }
}
