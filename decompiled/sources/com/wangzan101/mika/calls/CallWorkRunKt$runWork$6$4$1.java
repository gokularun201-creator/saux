package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallWorkRun.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$runWork$6$4$1", f = "CallWorkRun.kt", i = {}, l = {289, 292}, m = "invokeSuspend", n = {}, s = {})
final class CallWorkRunKt$runWork$6$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $answeredByAi;
    final /* synthetic */ CallRecord $record;
    final /* synthetic */ boolean $summaryRequested;
    final /* synthetic */ CallRuntime $this_runWork;
    final /* synthetic */ CallRuntime.Work $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallWorkRunKt$runWork$6$4$1(CallRuntime callRuntime, CallRecord callRecord, boolean z, CallRuntime.Work work, boolean z2, Continuation<? super CallWorkRunKt$runWork$6$4$1> continuation) {
        super(2, continuation);
        this.$this_runWork = callRuntime;
        this.$record = callRecord;
        this.$answeredByAi = z;
        this.$w = work;
        this.$summaryRequested = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallWorkRunKt$runWork$6$4$1(this.$this_runWork, this.$record, this.$answeredByAi, this.$w, this.$summaryRequested, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallWorkRunKt$runWork$6$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$this_runWork.getRecords().append(this.$record, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        if (this.$answeredByAi) {
            CallNotifications.completed$default(this.$this_runWork.getNotifications(), this.$w.getId(), this.$record.getNumber(), this.$w.getDirection(), null, this.$summaryRequested, false, 40, null);
        }
        if (this.$summaryRequested) {
            this.label = 2;
            if (CallHistoryOpsKt.summarizeCall(this.$this_runWork, this.$w.getId(), this.$record.getTranscript(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
