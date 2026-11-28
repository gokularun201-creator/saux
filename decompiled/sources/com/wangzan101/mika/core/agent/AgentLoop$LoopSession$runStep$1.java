package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$LoopSession", f = "AgentLoop.kt", i = {0, 1, 2, 2, 3, 3, 3, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7}, l = {527, 529, 533, 536, 543, 546, 555, 560, 596, 598}, m = "runStep", n = {"step", "step", "asked", "step", "asked", "controlVersion", "step", "asked", "controlVersion", "routed", "step", "asked", TaskService.KEY_REPLY, "used", "step", "asked", TaskService.KEY_REPLY, "used", "step"}, s = {"I$0", "I$0", "L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
final class AgentLoop$LoopSession$runStep$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AgentLoop.LoopSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$LoopSession$runStep$1(AgentLoop.LoopSession loopSession, Continuation<? super AgentLoop$LoopSession$runStep$1> continuation) {
        super(continuation);
        this.this$0 = loopSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runStep(0, this);
    }
}
