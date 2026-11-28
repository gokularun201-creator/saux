package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallDtmfKeypad.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$send$2", f = "CallDtmfKeypad.kt", i = {}, l = {VoiceCallTone.TONE_MS}, m = "invokeSuspend", n = {}, s = {})
final class CallDtmfKeypadKt$CallDtmfKeypadDialog$send$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $batch$delegate;
    final /* synthetic */ String $callId;
    final /* synthetic */ String $digits;
    final /* synthetic */ String $failed;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ MutableState<String> $input$delegate;
    final /* synthetic */ State<Function3<String, String, Continuation<? super CallActionResult>, Object>> $sendCallback$delegate;
    final /* synthetic */ MutableState<Boolean> $sending$delegate;
    final /* synthetic */ String $sent;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallDtmfKeypadKt$CallDtmfKeypadDialog$send$2(String str, String str2, String str3, String str4, State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> state, MutableState<CallActionResult> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super CallDtmfKeypadKt$CallDtmfKeypadDialog$send$2> continuation) {
        super(2, continuation);
        this.$callId = str;
        this.$digits = str2;
        this.$sent = str3;
        this.$failed = str4;
        this.$sendCallback$delegate = state;
        this.$feedback$delegate = mutableState;
        this.$batch$delegate = mutableState2;
        this.$input$delegate = mutableState3;
        this.$sending$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallDtmfKeypadKt$CallDtmfKeypadDialog$send$2(this.$callId, this.$digits, this.$sent, this.$failed, this.$sendCallback$delegate, this.$feedback$delegate, this.$batch$delegate, this.$input$delegate, this.$sending$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallDtmfKeypadKt$CallDtmfKeypadDialog$send$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                        Function3 function3CallDtmfKeypadDialog$lambda$12 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$12(this.$sendCallback$delegate);
                        String str = this.$callId;
                        String str2 = this.$digits;
                        this.label = 1;
                        obj = function3CallDtmfKeypadDialog$lambda$12.invoke(str, str2, this);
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
                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(this.$feedback$delegate, callActionResult.getOk() ? new CallActionResult(true, this.$sent) : callActionResult);
                    if (callActionResult.getOk() && CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(this.$batch$delegate)) {
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(this.$input$delegate, "");
                    }
                } catch (Exception unused) {
                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(this.$feedback$delegate, new CallActionResult(false, this.$failed));
                }
                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$8(this.$sending$delegate, false);
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$8(this.$sending$delegate, false);
            throw th;
        }
    }
}
