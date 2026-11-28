package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallProfileDialog$2$1$1$1", f = "CallSettingsScreen.kt", i = {}, l = {858}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallProfileDialog$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ CallConfig $config;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ MutableState<String> $greeting$delegate;
    final /* synthetic */ int $maxSeconds;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ Function2<CallConfig, Continuation<? super Boolean>, Object> $onSave;
    final /* synthetic */ MutableState<String> $prompt$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallSettingsScreenKt$CallProfileDialog$2$1$1$1(Function2<? super CallConfig, ? super Continuation<? super Boolean>, ? extends Object> function2, CallConfig callConfig, int i, Function0<Unit> function0, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super CallSettingsScreenKt$CallProfileDialog$2$1$1$1> continuation) {
        super(2, continuation);
        this.$onSave = function2;
        this.$config = callConfig;
        this.$maxSeconds = i;
        this.$onDismiss = function0;
        this.$greeting$delegate = mutableState;
        this.$prompt$delegate = mutableState2;
        this.$error$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallSettingsScreenKt$CallProfileDialog$2$1$1$1(this.$onSave, this.$config, this.$maxSeconds, this.$onDismiss, this.$greeting$delegate, this.$prompt$delegate, this.$error$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallSettingsScreenKt$CallProfileDialog$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<CallConfig, Continuation<? super Boolean>, Object> function2 = this.$onSave;
                String strCallProfileDialog$lambda$175 = CallSettingsScreenKt.CallProfileDialog$lambda$175(this.$greeting$delegate);
                String strCallProfileDialog$lambda$179 = CallSettingsScreenKt.CallProfileDialog$lambda$179(this.$prompt$delegate);
                CallConfig callConfig = this.$config;
                CallConfig callConfigCopy = callConfig.copy((393215 & 1) != 0 ? callConfig.enabled : false, (393215 & 2) != 0 ? callConfig.autoAnswer : false, (393215 & 4) != 0 ? callConfig.incomingScope : null, (393215 & 8) != 0 ? callConfig.allowedIncomingNumbers : null, (393215 & 16) != 0 ? callConfig.maxCallSeconds : this.$maxSeconds, (393215 & 32) != 0 ? callConfig.audioMode : null, (393215 & 64) != 0 ? callConfig.audioVerified : false, (393215 & 128) != 0 ? callConfig.credentialsConfigured : false, (393215 & 256) != 0 ? callConfig.summaryEnabled : false, (393215 & 512) != 0 ? callConfig.greeting : strCallProfileDialog$lambda$175, (393215 & 1024) != 0 ? callConfig.systemPrompt : strCallProfileDialog$lambda$179, (393215 & 2048) != 0 ? callConfig.speaker : null, (393215 & 4096) != 0 ? callConfig.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? callConfig.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? callConfig.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? callConfig.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? callConfig.activeVoiceProfileId : null, (393215 & 131072) != 0 ? callConfig.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? callConfig.allowedCallTypes : null);
                this.label = 1;
                objInvoke = function2.invoke(callConfigCopy, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
            }
            if (((Boolean) objInvoke).booleanValue()) {
                this.$onDismiss.invoke();
            } else {
                CallSettingsScreenKt.CallProfileDialog$lambda$190(this.$error$delegate, true);
            }
            CallSettingsScreenKt.CallProfileDialog$lambda$187(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CallSettingsScreenKt.CallProfileDialog$lambda$187(this.$busy$delegate, false);
            throw th;
        }
    }
}
