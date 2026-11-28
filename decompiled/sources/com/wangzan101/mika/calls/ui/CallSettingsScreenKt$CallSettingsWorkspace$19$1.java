package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.IncomingCallType;
import com.wangzan101.mika.calls.IncomingScope;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\nH\n"}, d2 = {"<anonymous>", "", "mode", "Lcom/wangzan101/mika/calls/IncomingScope;", "numbers", "", "", "types", "Lcom/wangzan101/mika/calls/IncomingCallType;", "delay", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$19$1", f = "CallSettingsScreen.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$19$1 extends SuspendLambda implements Function5<IncomingScope, Set<? extends String>, Set<? extends IncomingCallType>, Integer, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ boolean $personal;
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ MutableState<Boolean> $settingsBusy$delegate;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$19$1(boolean z, String str, MutableState<Boolean> mutableState, CallRuntime callRuntime, MutableState<CallActionResult> mutableState2, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$19$1> continuation) {
        super(5, continuation);
        this.$personal = z;
        this.$failureText = str;
        this.$settingsBusy$delegate = mutableState;
        this.$runtime = callRuntime;
        this.$feedback$delegate = mutableState2;
    }

    public final Object invoke(IncomingScope incomingScope, Set<String> set, Set<? extends IncomingCallType> set2, int i, Continuation<? super Boolean> continuation) {
        CallSettingsScreenKt$CallSettingsWorkspace$19$1 callSettingsScreenKt$CallSettingsWorkspace$19$1 = new CallSettingsScreenKt$CallSettingsWorkspace$19$1(this.$personal, this.$failureText, this.$settingsBusy$delegate, this.$runtime, this.$feedback$delegate, continuation);
        callSettingsScreenKt$CallSettingsWorkspace$19$1.L$0 = incomingScope;
        callSettingsScreenKt$CallSettingsWorkspace$19$1.L$1 = set;
        callSettingsScreenKt$CallSettingsWorkspace$19$1.L$2 = set2;
        callSettingsScreenKt$CallSettingsWorkspace$19$1.I$0 = i;
        return callSettingsScreenKt$CallSettingsWorkspace$19$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(IncomingScope incomingScope, Set<? extends String> set, Set<? extends IncomingCallType> set2, Integer num, Continuation<? super Boolean> continuation) {
        return invoke(incomingScope, (Set<String>) set, set2, num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        final IncomingScope incomingScope = (IncomingScope) this.L$0;
        final Set set = (Set) this.L$1;
        final Set set2 = (Set) this.L$2;
        final int i2 = this.I$0;
        String str = this.$failureText;
        MutableState<Boolean> mutableState = this.$settingsBusy$delegate;
        CallRuntime callRuntime = this.$runtime;
        MutableState<CallActionResult> mutableState2 = this.$feedback$delegate;
        final boolean z = this.$personal;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        Object objCallSettingsWorkspace$save = CallSettingsScreenKt.CallSettingsWorkspace$save(str, mutableState, callRuntime, mutableState2, new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$19$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return CallSettingsScreenKt$CallSettingsWorkspace$19$1.invokeSuspend$lambda$0(z, set, incomingScope, i2, set2, (CallConfig) obj2);
            }
        }, this);
        return objCallSettingsWorkspace$save == coroutine_suspended ? coroutine_suspended : objCallSettingsWorkspace$save;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallConfig invokeSuspend$lambda$0(boolean z, Set set, IncomingScope incomingScope, int i, Set set2, CallConfig callConfig) {
        if (z) {
            return callConfig.copy((393215 & 1) != 0 ? callConfig.enabled : false, (393215 & 2) != 0 ? callConfig.autoAnswer : false, (393215 & 4) != 0 ? callConfig.incomingScope : null, (393215 & 8) != 0 ? callConfig.allowedIncomingNumbers : null, (393215 & 16) != 0 ? callConfig.maxCallSeconds : 0, (393215 & 32) != 0 ? callConfig.audioMode : null, (393215 & 64) != 0 ? callConfig.audioVerified : false, (393215 & 128) != 0 ? callConfig.credentialsConfigured : false, (393215 & 256) != 0 ? callConfig.summaryEnabled : false, (393215 & 512) != 0 ? callConfig.greeting : null, (393215 & 1024) != 0 ? callConfig.systemPrompt : null, (393215 & 2048) != 0 ? callConfig.speaker : null, (393215 & 4096) != 0 ? callConfig.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? callConfig.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? callConfig.bypassIncomingNumbers : set, (393215 & 32768) != 0 ? callConfig.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? callConfig.activeVoiceProfileId : null, (393215 & 131072) != 0 ? callConfig.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? callConfig.allowedCallTypes : null);
        }
        return callConfig.copy((393215 & 1) != 0 ? callConfig.enabled : false, (393215 & 2) != 0 ? callConfig.autoAnswer : false, (393215 & 4) != 0 ? callConfig.incomingScope : incomingScope, (393215 & 8) != 0 ? callConfig.allowedIncomingNumbers : set, (393215 & 16) != 0 ? callConfig.maxCallSeconds : 0, (393215 & 32) != 0 ? callConfig.audioMode : null, (393215 & 64) != 0 ? callConfig.audioVerified : false, (393215 & 128) != 0 ? callConfig.credentialsConfigured : false, (393215 & 256) != 0 ? callConfig.summaryEnabled : false, (393215 & 512) != 0 ? callConfig.greeting : null, (393215 & 1024) != 0 ? callConfig.systemPrompt : null, (393215 & 2048) != 0 ? callConfig.speaker : null, (393215 & 4096) != 0 ? callConfig.autoAnswerDelaySeconds : i, (393215 & 8192) != 0 ? callConfig.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? callConfig.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? callConfig.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? callConfig.activeVoiceProfileId : null, (393215 & 131072) != 0 ? callConfig.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? callConfig.allowedCallTypes : set2);
    }
}
