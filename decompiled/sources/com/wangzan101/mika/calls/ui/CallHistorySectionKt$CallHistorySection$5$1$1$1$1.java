package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallRecord;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: CallHistorySection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;", "text", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$5$1$1$1$1", f = "CallHistorySection.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
final class CallHistorySectionKt$CallHistorySection$5$1$1$1$1 extends SuspendLambda implements Function2<String, Continuation<? super CallActionResult>, Object> {
    final /* synthetic */ CallRecord $record;
    final /* synthetic */ Function3<String, String, Continuation<? super CallActionResult>, Object> $save;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallHistorySectionKt$CallHistorySection$5$1$1$1$1(Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function3, CallRecord callRecord, Continuation<? super CallHistorySectionKt$CallHistorySection$5$1$1$1$1> continuation) {
        super(2, continuation);
        this.$save = function3;
        this.$record = callRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallHistorySectionKt$CallHistorySection$5$1$1$1$1 callHistorySectionKt$CallHistorySection$5$1$1$1$1 = new CallHistorySectionKt$CallHistorySection$5$1$1$1$1(this.$save, this.$record, continuation);
        callHistorySectionKt$CallHistorySection$5$1$1$1$1.L$0 = obj;
        return callHistorySectionKt$CallHistorySection$5$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super CallActionResult> continuation) {
        return ((CallHistorySectionKt$CallHistorySection$5$1$1$1$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            Function3<String, String, Continuation<? super CallActionResult>, Object> function3 = this.$save;
            String id = this.$record.getId();
            this.label = 1;
            obj = function3.invoke(id, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
