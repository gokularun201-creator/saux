package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RunAgentStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1", f = "RunAgentStage.kt", i = {}, l = {162}, m = "agentTopTask", n = {}, s = {})
final class RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RunAgentStageKt$assembleTakeover$handover$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1(RunAgentStageKt$assembleTakeover$handover$1 runAgentStageKt$assembleTakeover$handover$1, Continuation<? super RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1> continuation) {
        super(continuation);
        this.this$0 = runAgentStageKt$assembleTakeover$handover$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.agentTopTask(this);
    }
}
