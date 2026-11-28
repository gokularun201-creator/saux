package com.wangzan101.mika.core.agent;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoopFinish.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoopFinishKt$finalTurn$3$calls$1 extends FunctionReferenceImpl implements Function1<CompletionPlanBlock.Extracted, Boolean> {
    final /* synthetic */ TaskProgressTracker $progress;
    final /* synthetic */ int $step;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoopFinishKt$finalTurn$3$calls$1(TaskProgressTracker taskProgressTracker, int i) {
        super(1, Intrinsics.Kotlin.class, "acceptProgress", "finalTurn$acceptProgress(Lcom/wangzan101/mika/core/agent/TaskProgressTracker;ILcom/wangzan101/mika/core/agent/CompletionPlanBlock$Extracted;)Z", 0);
        this.$progress = taskProgressTracker;
        this.$step = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(CompletionPlanBlock.Extracted p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(AgentLoopFinishKt.finalTurn$acceptProgress(this.$progress, this.$step, p0));
    }
}
