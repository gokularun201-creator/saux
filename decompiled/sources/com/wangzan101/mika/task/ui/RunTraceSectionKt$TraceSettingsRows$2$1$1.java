package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.record.DetailedTraces;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTraceSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunTraceSectionKt$TraceSettingsRows$2$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    final /* synthetic */ MutableState<Boolean> $traceEnabled$delegate;
    final /* synthetic */ DetailedTraces $traces;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTraceSectionKt$TraceSettingsRows$2$1$1(DetailedTraces detailedTraces, MutableState<Boolean> mutableState) {
        super(1, Intrinsics.Kotlin.class, "onTrace", "TraceSettingsRows$onTrace(Lcom/wangzan101/mika/record/DetailedTraces;Landroidx/compose/runtime/MutableState;Z)V", 0);
        this.$traces = detailedTraces;
        this.$traceEnabled$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        RunTraceSectionKt.TraceSettingsRows$onTrace(this.$traces, this.$traceEnabled$delegate, z);
    }
}
