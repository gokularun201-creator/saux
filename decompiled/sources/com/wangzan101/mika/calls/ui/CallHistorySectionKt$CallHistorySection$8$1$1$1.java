package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CallHistorySection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$8$1$1$1", f = "CallHistorySection.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
final class CallHistorySectionKt$CallHistorySection$8$1$1$1 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
    final /* synthetic */ Function1<Continuation<? super CallActionResult>, Object> $onClear;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallHistorySectionKt$CallHistorySection$8$1$1$1(Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1, Continuation<? super CallHistorySectionKt$CallHistorySection$8$1$1$1> continuation) {
        super(1, continuation);
        this.$onClear = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CallHistorySectionKt$CallHistorySection$8$1$1$1(this.$onClear, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallActionResult> continuation) {
        return ((CallHistorySectionKt$CallHistorySection$8$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super CallActionResult>, Object> function1 = this.$onClear;
            this.label = 1;
            obj = function1.invoke(this);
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
