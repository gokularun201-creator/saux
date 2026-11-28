package com.wangzan101.mika.task;

import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.run.trace.RunTrace;
import com.wangzan101.mika.core.run.trace.TraceStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunPrepStagesKt$assembleRecord$trace$2$1 extends FunctionReferenceImpl implements Function1<RunTrace, Unit> {
    RunPrepStagesKt$assembleRecord$trace$2$1(Object obj) {
        super(1, obj, TraceStore.class, RunFacts.LEGACY_FINISH, "finish(Lcom/wangzan101/mika/core/run/trace/RunTrace;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RunTrace runTrace) {
        invoke2(runTrace);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RunTrace runTrace) {
        ((TraceStore) this.receiver).finish(runTrace);
    }
}
