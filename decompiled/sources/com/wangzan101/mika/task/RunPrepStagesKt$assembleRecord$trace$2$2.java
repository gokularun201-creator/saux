package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.trace.RunTrace;
import com.wangzan101.mika.record.DetailedTraces;
import com.wangzan101.mika.record.RunHandle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/run/trace/RunTrace;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleRecord$trace$2$2", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPrepStagesKt$assembleRecord$trace$2$2 extends SuspendLambda implements Function1<Continuation<? super RunTrace>, Object> {
    final /* synthetic */ RunHandle $run;
    final /* synthetic */ Long $traceTicket;
    final /* synthetic */ DetailedTraces $traces;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPrepStagesKt$assembleRecord$trace$2$2(DetailedTraces detailedTraces, Long l, RunHandle runHandle, Continuation<? super RunPrepStagesKt$assembleRecord$trace$2$2> continuation) {
        super(1, continuation);
        this.$traces = detailedTraces;
        this.$traceTicket = l;
        this.$run = runHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPrepStagesKt$assembleRecord$trace$2$2(this.$traces, this.$traceTicket, this.$run, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super RunTrace> continuation) {
        return ((RunPrepStagesKt$assembleRecord$trace$2$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$traces.start(this.$traceTicket, this.$run.getRunId());
    }
}
