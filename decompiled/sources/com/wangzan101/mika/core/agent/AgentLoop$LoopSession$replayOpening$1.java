package com.wangzan101.mika.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$LoopSession", f = "AgentLoop.kt", i = {0}, l = {519, 521}, m = "replayOpening", n = {"reviewRoute"}, s = {"I$0"})
final class AgentLoop$LoopSession$replayOpening$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AgentLoop.LoopSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$LoopSession$replayOpening$1(AgentLoop.LoopSession loopSession, Continuation<? super AgentLoop$LoopSession$replayOpening$1> continuation) {
        super(continuation);
        this.this$0 = loopSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.replayOpening(this);
    }
}
