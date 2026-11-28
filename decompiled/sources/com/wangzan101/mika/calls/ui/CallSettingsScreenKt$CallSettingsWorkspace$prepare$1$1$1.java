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

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1", f = "CallSettingsScreen.kt", i = {}, l = {180, 182}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ MutableState<Boolean> $settingsBusy$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1(CallRuntime callRuntime, String str, MutableState<Boolean> mutableState, MutableState<CallActionResult> mutableState2, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1> continuation) {
        super(1, continuation);
        this.$runtime = callRuntime;
        this.$failureText = str;
        this.$settingsBusy$delegate = mutableState;
        this.$feedback$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1(this.$runtime, this.$failureText, this.$settingsBusy$delegate, this.$feedback$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallActionResult> continuation) {
        return ((CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (CallActionResult) obj;
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$runtime.getSettings().getState().getValue().getEnabled()) {
            this.label = 1;
            obj = CallSettingsScreenKt.CallSettingsWorkspace$save(this.$failureText, this.$settingsBusy$delegate, this.$runtime, this.$feedback$delegate, new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1.invokeSuspend$lambda$0((CallConfig) obj2);
                }
            }, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.label = 2;
        obj = this.$runtime.prepare(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (CallActionResult) obj;
        if (!((Boolean) obj).booleanValue()) {
            return new CallActionResult(false, this.$failureText);
        }
        this.label = 2;
        obj = this.$runtime.prepare(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (CallActionResult) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallConfig invokeSuspend$lambda$0(CallConfig callConfig) {
        return callConfig.copy((393215 & 1) != 0 ? callConfig.enabled : true, (393215 & 2) != 0 ? callConfig.autoAnswer : false, (393215 & 4) != 0 ? callConfig.incomingScope : null, (393215 & 8) != 0 ? callConfig.allowedIncomingNumbers : null, (393215 & 16) != 0 ? callConfig.maxCallSeconds : 0, (393215 & 32) != 0 ? callConfig.audioMode : null, (393215 & 64) != 0 ? callConfig.audioVerified : false, (393215 & 128) != 0 ? callConfig.credentialsConfigured : false, (393215 & 256) != 0 ? callConfig.summaryEnabled : false, (393215 & 512) != 0 ? callConfig.greeting : null, (393215 & 1024) != 0 ? callConfig.systemPrompt : null, (393215 & 2048) != 0 ? callConfig.speaker : null, (393215 & 4096) != 0 ? callConfig.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? callConfig.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? callConfig.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? callConfig.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? callConfig.activeVoiceProfileId : null, (393215 & 131072) != 0 ? callConfig.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? callConfig.allowedCallTypes : null);
    }
}
