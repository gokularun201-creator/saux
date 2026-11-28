package com.wangzan101.mika.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop", f = "AgentLoop.kt", i = {}, l = {322}, m = "runLoop$core", n = {}, s = {})
final class AgentLoop$runLoop$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AgentLoop this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$runLoop$1(AgentLoop agentLoop, Continuation<? super AgentLoop$runLoop$1> continuation) {
        super(continuation);
        this.this$0 = agentLoop;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runLoop$core(null, null, null, this);
    }
}
