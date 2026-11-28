package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallRuntimeState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$4$1", f = "CallSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CurrentCallCard$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $canUseKeypad;
    final /* synthetic */ MutableState<String> $keypadCallId$delegate;
    final /* synthetic */ CallRuntimeState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CurrentCallCard$4$1(boolean z, CallRuntimeState callRuntimeState, MutableState<String> mutableState, Continuation<? super CallSettingsScreenKt$CurrentCallCard$4$1> continuation) {
        super(2, continuation);
        this.$canUseKeypad = z;
        this.$state = callRuntimeState;
        this.$keypadCallId$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallSettingsScreenKt$CurrentCallCard$4$1(this.$canUseKeypad, this.$state, this.$keypadCallId$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallSettingsScreenKt$CurrentCallCard$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$canUseKeypad || !Intrinsics.areEqual(CallSettingsScreenKt.CurrentCallCard$lambda$136(this.$keypadCallId$delegate), this.$state.getCallId())) {
            CallSettingsScreenKt.CurrentCallCard$lambda$137(this.$keypadCallId$delegate, null);
        }
        return Unit.INSTANCE;
    }
}
