package com.wangzan101.mika.calls.ui;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.calls.briefing.VoiceBriefingController;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CallVoiceBriefingHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1", f = "CallVoiceBriefingHost.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
final class CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $attempt$delegate;
    final /* synthetic */ CallVoiceProfile $capturedProfile;
    final /* synthetic */ Context $context;
    final /* synthetic */ VoiceBriefingController $controller;
    final /* synthetic */ State<Function1<CallTaskSubmission, Unit>> $currentAuthorized$delegate;
    final /* synthetic */ MutableState<String> $detail$delegate;
    final /* synthetic */ CallTaskDraft $draft;
    final /* synthetic */ Object $initial;
    final /* synthetic */ String $key;
    final /* synthetic */ String $number;
    final /* synthetic */ MutableState<Boolean> $open$delegate;
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ String $simId;
    final /* synthetic */ String $simLabel;
    final /* synthetic */ MutableState<Boolean> $starting$delegate;
    final /* synthetic */ int $token;
    final /* synthetic */ Function0<Boolean> $valid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1(int i, Function0<Boolean> function0, Context context, VoiceBriefingController voiceBriefingController, String str, CallVoiceProfile callVoiceProfile, Object obj, CallRuntime callRuntime, MutableIntState mutableIntState, MutableState<Boolean> mutableState, MutableState<String> mutableState2, CallTaskDraft callTaskDraft, String str2, String str3, String str4, MutableState<Boolean> mutableState3, State<? extends Function1<? super CallTaskSubmission, Unit>> state, Continuation<? super CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1> continuation) {
        super(2, continuation);
        this.$token = i;
        this.$valid = function0;
        this.$context = context;
        this.$controller = voiceBriefingController;
        this.$key = str;
        this.$capturedProfile = callVoiceProfile;
        this.$initial = obj;
        this.$runtime = callRuntime;
        this.$attempt$delegate = mutableIntState;
        this.$starting$delegate = mutableState;
        this.$detail$delegate = mutableState2;
        this.$draft = callTaskDraft;
        this.$number = str2;
        this.$simId = str3;
        this.$simLabel = str4;
        this.$open$delegate = mutableState3;
        this.$currentAuthorized$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1(this.$token, this.$valid, this.$context, this.$controller, this.$key, this.$capturedProfile, this.$initial, this.$runtime, this.$attempt$delegate, this.$starting$delegate, this.$detail$delegate, this.$draft, this.$number, this.$simId, this.$simLabel, this.$open$delegate, this.$currentAuthorized$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolcRealtimeCredentials volcRealtimeCredentials;
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$credentials$1(this.$runtime, this.$capturedProfile, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            }
            volcRealtimeCredentials = (VolcRealtimeCredentials) objWithContext;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            volcRealtimeCredentials = null;
        }
        if (this.$token == CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$17(this.$attempt$delegate)) {
            CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$9(this.$starting$delegate, false);
        }
        if (this.$valid.invoke().booleanValue()) {
            if (volcRealtimeCredentials != null) {
                VoiceBriefingController voiceBriefingController = this.$controller;
                String str = this.$key;
                VolcRealtimeConfig volcRealtimeConfig = new VolcRealtimeConfig(null, this.$capturedProfile.getSpeaker(), this.$capturedProfile.getModel(), false, false, this.$capturedProfile.getProtocol(), null, 89, null);
                Object obj2 = this.$initial;
                CallTaskBrief callTaskBrief = (CallTaskBrief) (Result.m9755isFailureimpl(obj2) ? null : obj2);
                final Function0<Boolean> function0 = this.$valid;
                final CallTaskDraft callTaskDraft = this.$draft;
                final String str2 = this.$number;
                final String str3 = this.$simId;
                final String str4 = this.$simLabel;
                final CallVoiceProfile callVoiceProfile = this.$capturedProfile;
                final MutableState<Boolean> mutableState = this.$open$delegate;
                final State<Function1<CallTaskSubmission, Unit>> state = this.$currentAuthorized$delegate;
                Boxing.boxBoolean(voiceBriefingController.start(str, volcRealtimeCredentials, volcRealtimeConfig, callTaskBrief, function0, new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1.invokeSuspend$lambda$0(function0, callTaskDraft, str2, str3, str4, callVoiceProfile, mutableState, state, (CallTaskBrief) obj3);
                    }
                }));
            } else {
                this.$detail$delegate.setValue(this.$context.getString(R.string.calls_voice_briefing_configure));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function0 function0, CallTaskDraft callTaskDraft, String str, String str2, String str3, CallVoiceProfile callVoiceProfile, MutableState mutableState, State state, CallTaskBrief callTaskBrief) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            callTaskDraft.fill(str, callTaskBrief);
            callTaskDraft.setSimOverride(str2);
            CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$6(mutableState, false);
            CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$3(state).invoke(new CallTaskSubmission(str, str2, str3, callVoiceProfile.getName(), callTaskBrief));
        }
        return Unit.INSTANCE;
    }
}
