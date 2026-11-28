package com.wangzan101.mika.core.general;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"MEMORY_SEARCH_LIMIT", "", "refused", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "error", "", "message", "memoryOn", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MemoryToolsKt {
    private static final int MEMORY_SEARCH_LIMIT = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution refused(ToolContext toolContext, Args args, String str, String str2) {
        ToolExecution toolExecutionFail = ToolResultsKt.fail(str, str2, false);
        return toolContext.noteMemoryRefusal(new StringBuilder().append(args.getTool().getName()).append("|").append(str).append("|").append(args.getO()).toString()) ? new ToolExecution(new JsonObject(MapsKt.plus(toolExecutionFail.getContent(), TuplesKt.to("counts_as_failure", JsonElementKt.JsonPrimitive((Boolean) false)))), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null) : toolExecutionFail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean memoryOn(ToolContext toolContext) {
        return (toolContext.getConfig().getMemory() == null || toolContext.getConfig().getUtterances() == null) ? false : true;
    }
}
