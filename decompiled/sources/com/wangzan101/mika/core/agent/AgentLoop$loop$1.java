package com.wangzan101.mika.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 1, 1, 1, 1, 1, 1, 1}, l = {424, 441, 442}, m = "loop$core", n = {"inbox", "inbox", "opening", "offer", "allToolNames", "guards", "recorder", "executor"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
final class AgentLoop$loop$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AgentLoop this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$loop$1(AgentLoop agentLoop, Continuation<? super AgentLoop$loop$1> continuation) {
        super(continuation);
        this.this$0 = agentLoop;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loop$core(null, null, null, this);
    }
}
