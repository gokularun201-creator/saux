package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$LoopSession", f = "AgentLoop.kt", i = {0, 0, 0, 0, 0, 0, 1, 3, 3, 3, 3, 3, 3, 3, 5, 5, 6, 6}, l = {693, 710, 718, 728, 815, 827, 829, 831, 832}, m = "handleTool", n = {"calls", "first", HelperHandoff.KEY_REASON, "narration", "recordReply", "step", "step", "first", "recordReply", "args", "verb", "advice", "step", "offScreen", "step", "noNewData", "step", "noNewData"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "I$0", "Z$0", "I$0", "Z$0"})
final class AgentLoop$LoopSession$handleTool$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AgentLoop.LoopSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$LoopSession$handleTool$1(AgentLoop.LoopSession loopSession, Continuation<? super AgentLoop$LoopSession$handleTool$1> continuation) {
        super(continuation);
        this.this$0 = loopSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleTool(0, null, null, null, null, null, this);
    }
}
