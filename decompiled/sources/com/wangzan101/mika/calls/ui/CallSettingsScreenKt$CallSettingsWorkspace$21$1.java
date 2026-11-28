package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallRuntime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "edits", "Lcom/wangzan101/mika/calls/CallConfig;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$21$1", f = "CallSettingsScreen.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$21$1 extends SuspendLambda implements Function2<CallConfig, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ MutableState<Boolean> $settingsBusy$delegate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$21$1(String str, MutableState<Boolean> mutableState, CallRuntime callRuntime, MutableState<CallActionResult> mutableState2, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$21$1> continuation) {
        super(2, continuation);
        this.$failureText = str;
        this.$settingsBusy$delegate = mutableState;
        this.$runtime = callRuntime;
        this.$feedback$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallSettingsScreenKt$CallSettingsWorkspace$21$1 callSettingsScreenKt$CallSettingsWorkspace$21$1 = new CallSettingsScreenKt$CallSettingsWorkspace$21$1(this.$failureText, this.$settingsBusy$delegate, this.$runtime, this.$feedback$delegate, continuation);
        callSettingsScreenKt$CallSettingsWorkspace$21$1.L$0 = obj;
        return callSettingsScreenKt$CallSettingsWorkspace$21$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CallConfig callConfig, Continuation<? super Boolean> continuation) {
        return ((CallSettingsScreenKt$CallSettingsWorkspace$21$1) create(callConfig, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final CallConfig callConfig = (CallConfig) this.L$0;
            this.label = 1;
            obj = CallSettingsScreenKt.CallSettingsWorkspace$save(this.$failureText, this.$settingsBusy$delegate, this.$runtime, this.$feedback$delegate, new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$21$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CallSettingsScreenKt$CallSettingsWorkspace$21$1.invokeSuspend$lambda$0(callConfig, (CallConfig) obj2);
                }
            }, this);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallConfig invokeSuspend$lambda$0(CallConfig callConfig, CallConfig callConfig2) {
        return callConfig2.copy((393215 & 1) != 0 ? callConfig2.enabled : false, (393215 & 2) != 0 ? callConfig2.autoAnswer : false, (393215 & 4) != 0 ? callConfig2.incomingScope : null, (393215 & 8) != 0 ? callConfig2.allowedIncomingNumbers : null, (393215 & 16) != 0 ? callConfig2.maxCallSeconds : callConfig.getMaxCallSeconds(), (393215 & 32) != 0 ? callConfig2.audioMode : null, (393215 & 64) != 0 ? callConfig2.audioVerified : false, (393215 & 128) != 0 ? callConfig2.credentialsConfigured : false, (393215 & 256) != 0 ? callConfig2.summaryEnabled : false, (393215 & 512) != 0 ? callConfig2.greeting : callConfig.getGreeting(), (393215 & 1024) != 0 ? callConfig2.systemPrompt : callConfig.getSystemPrompt(), (393215 & 2048) != 0 ? callConfig2.speaker : null, (393215 & 4096) != 0 ? callConfig2.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? callConfig2.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? callConfig2.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? callConfig2.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? callConfig2.activeVoiceProfileId : null, (393215 & 131072) != 0 ? callConfig2.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? callConfig2.allowedCallTypes : null);
    }
}
