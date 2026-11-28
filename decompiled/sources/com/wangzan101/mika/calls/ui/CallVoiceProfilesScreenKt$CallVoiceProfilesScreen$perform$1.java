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

/* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$perform$1", f = "CallVoiceProfilesScreen.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
final class CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$perform$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super CallActionResult>, Object> $action;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$perform$1(Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1, String str, MutableState<CallActionResult> mutableState, MutableState<Boolean> mutableState2, Continuation<? super CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$perform$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$failureText = str;
        this.$feedback$delegate = mutableState;
        this.$busy$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$perform$1(this.$action, this.$failureText, this.$feedback$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$perform$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<CallActionResult> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableState<CallActionResult> mutableState2 = this.$feedback$delegate;
                    Function1<Continuation<? super CallActionResult>, Object> function1 = this.$action;
                    this.L$0 = mutableState2;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                    obj = objInvoke;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState = (MutableState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                mutableState.setValue((CallActionResult) obj);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableState<CallActionResult> mutableState3 = this.$feedback$delegate;
                String message = e2.getMessage();
                if (message == null) {
                    message = this.$failureText;
                }
                mutableState3.setValue(new CallActionResult(false, message));
            }
            CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$4(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$4(this.$busy$delegate, false);
            throw th;
        }
    }
}
