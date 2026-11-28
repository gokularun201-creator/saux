package com.wangzan101.mika.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$LoopSession", f = "AgentLoop.kt", i = {0, 0, 0, 1, 1}, l = {619, 645, 666, 669}, m = "handleAnswer", n = {"text", "stopReason", "step", "text", "step"}, s = {"L$0", "L$1", "I$0", "L$0", "I$0"})
final class AgentLoop$LoopSession$handleAnswer$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AgentLoop.LoopSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$LoopSession$handleAnswer$1(AgentLoop.LoopSession loopSession, Continuation<? super AgentLoop$LoopSession$handleAnswer$1> continuation) {
        super(continuation);
        this.this$0 = loopSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleAnswer(0, null, null, null, null, this);
    }
}
