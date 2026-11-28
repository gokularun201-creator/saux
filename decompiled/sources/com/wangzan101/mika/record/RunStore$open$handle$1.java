package com.wangzan101.mika.record;

import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunMetricsStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunStore$open$handle$1 extends FunctionReferenceImpl implements Function1<RunMetrics, Unit> {
    RunStore$open$handle$1(Object obj) {
        super(1, obj, RunMetricsStore.class, "append", "append(Lcom/wangzan101/mika/core/run/record/RunMetrics;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RunMetrics runMetrics) {
        invoke2(runMetrics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RunMetrics p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((RunMetricsStore) this.receiver).append(p0);
    }
}
