package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallHistorySection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$change$1", f = "CallHistorySection.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
final class CallHistorySectionKt$CallHistorySection$change$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super CallActionResult>, Object> $action;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ String $errorMessage;
    final /* synthetic */ String $failure;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ String $success;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallHistorySectionKt$CallHistorySection$change$1(Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1, String str, String str2, String str3, MutableState<CallActionResult> mutableState, MutableState<Boolean> mutableState2, Continuation<? super CallHistorySectionKt$CallHistorySection$change$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$success = str;
        this.$errorMessage = str2;
        this.$failure = str3;
        this.$feedback$delegate = mutableState;
        this.$busy$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallHistorySectionKt$CallHistorySection$change$1(this.$action, this.$success, this.$errorMessage, this.$failure, this.$feedback$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallHistorySectionKt$CallHistorySection$change$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function1<Continuation<? super CallActionResult>, Object> function1 = this.$action;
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
                    CallActionResult callActionResult = (CallActionResult) obj;
                    MutableState<CallActionResult> mutableState = this.$feedback$delegate;
                    if (callActionResult.getOk()) {
                        callActionResult = new CallActionResult(true, this.$success);
                    } else if (this.$errorMessage != null) {
                        callActionResult = new CallActionResult(false, this.$errorMessage);
                    }
                    mutableState.setValue(callActionResult);
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                MutableState<CallActionResult> mutableState2 = this.$feedback$delegate;
                String str = this.$errorMessage;
                if (str == null) {
                    str = this.$failure;
                }
                mutableState2.setValue(new CallActionResult(false, str));
            }
            CallHistorySectionKt.CallHistorySection$lambda$26(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CallHistorySectionKt.CallHistorySection$lambda$26(this.$busy$delegate, false);
            throw th;
        }
    }
}
