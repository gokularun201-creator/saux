package com.wangzan101.mika.voicecall.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.CallVoiceProtocol;
import com.wangzan101.mika.calls.VolcRealtimeClient;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.calls.VolcRealtimeException;
import com.wangzan101.mika.calls.VolcRealtimeSession;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.frontdesk.DeskBackgroundKt;
import com.wangzan101.mika.core.frontdesk.DeskPrompt;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.core.frontdesk.DeskToolSet;
import com.wangzan101.mika.core.frontdesk.DeskTools;
import com.wangzan101.mika.core.frontdesk.FrontDesk;
import com.wangzan101.mika.core.frontdesk.LlmBrain;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.voice.cascade.CallUse;
import com.wangzan101.mika.voice.cascade.CascadeEngine;
import com.wangzan101.mika.voice.cascade.CascadeVoiceSession;
import com.wangzan101.mika.voice.model.CallEngine;
import com.wangzan101.mika.voice.model.RealtimeSelectionController;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voicecall.AndroidVoiceCallAudio;
import com.wangzan101.mika.voicecall.EndReason;
import com.wangzan101.mika.voicecall.RingBuffer;
import com.wangzan101.mika.voicecall.VoiceCallAudioRoute;
import com.wangzan101.mika.voicecall.VoiceCallConversation;
import com.wangzan101.mika.voicecall.VoiceCallCopyKt;
import com.wangzan101.mika.voicecall.VoiceCallFeed;
import com.wangzan101.mika.voicecall.VoiceCallRequest;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import com.wangzan101.mika.voicecall.VoiceCallState;
import com.wangzan101.mika.voicecall.VoiceCallTaskLink;
import com.wangzan101.mika.voicecall.VoiceCallTranscript;
import com.wangzan101.mika.voicecall.VoiceDeskBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010+\u001a\u00020\u0006H\u0002J\n\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020-H\u0002J\b\u00101\u001a\u00020\tH\u0002J\u0006\u00102\u001a\u00020\tJ\u000e\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0006J\u0006\u00105\u001a\u00020\tJ\u0006\u00106\u001a\u00020\tJ\u0016\u00107\u001a\u00020\t2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020\tJ\b\u0010=\u001a\u00020\tH\u0002J\u0012\u0010>\u001a\u0004\u0018\u0001092\u0006\u0010?\u001a\u00020@H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/VoiceCallController;", "", "deps", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallDeps;", "micGranted", "Lkotlin/Function0;", "", "micPermanentlyDenied", "markMicDenied", "", "<init>", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallDeps;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDeps$app_release", "()Lcom/wangzan101/mika/voicecall/ui/VoiceCallDeps;", "<set-?>", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage;", "stage", "getStage", "()Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage;", "setStage", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage;)V", "stage$delegate", "Landroidx/compose/runtime/MutableState;", "showPage", "getShowPage", "()Lkotlin/jvm/functions/Function0;", "setShowPage", "(Lkotlin/jvm/functions/Function0;)V", "hidePage", "getHidePage", "setHidePage", "live", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "getLive", "()Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "currentRealtime", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "callScope", "Lkotlinx/coroutines/CoroutineScope;", "realtime", "Lcom/wangzan101/mika/voice/model/RealtimeSelectionController;", "cascade", "Lcom/wangzan101/mika/voice/cascade/CascadeEngine;", "standard", "activeProfile", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "activeCredentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", Scopes.PROFILE, "cancelCallScope", RootControl.KEY_START, "onPermissionResult", "granted", "onResume", "collapse", "openTask", "taskId", "", "phase", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "teardown", "openCall", "startedTask", "result", "Lkotlinx/serialization/json/JsonObject;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallController {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_OPENING_BOARD_CHARS = 4000;
    private CoroutineScope callScope;
    private final CascadeEngine cascade;
    private volatile CallRealtimeSession currentRealtime;
    private final VoiceCallDeps deps;
    private Function0<Unit> hidePage;
    private final Function0<Unit> markMicDenied;
    private final Function0<Boolean> micGranted;
    private final Function0<Boolean> micPermanentlyDenied;
    private final RealtimeSelectionController realtime;
    private Function0<Unit> showPage;

    /* JADX INFO: renamed from: stage$delegate, reason: from kotlin metadata */
    private final MutableState stage;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String openCall$lambda$6(String str) {
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCallController(VoiceCallDeps deps, Function0<Boolean> micGranted, Function0<Boolean> micPermanentlyDenied, Function0<Unit> markMicDenied) {
        Intrinsics.checkNotNullParameter(deps, "deps");
        Intrinsics.checkNotNullParameter(micGranted, "micGranted");
        Intrinsics.checkNotNullParameter(micPermanentlyDenied, "micPermanentlyDenied");
        Intrinsics.checkNotNullParameter(markMicDenied, "markMicDenied");
        this.deps = deps;
        this.micGranted = micGranted;
        this.micPermanentlyDenied = micPermanentlyDenied;
        this.markMicDenied = markMicDenied;
        this.stage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.showPage = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.hidePage = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.realtime = VoiceModelEnvironment.INSTANCE.get(deps.getContext()).getRealtime();
        this.cascade = new CascadeEngine(deps.getContext(), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: getDeps$app_release, reason: from getter */
    public final VoiceCallDeps getDeps() {
        return this.deps;
    }

    private final void setStage(VoiceCallStage voiceCallStage) {
        this.stage.setValue(voiceCallStage);
    }

    public final VoiceCallStage getStage() {
        return (VoiceCallStage) this.stage.getValue();
    }

    public final Function0<Unit> getShowPage() {
        return this.showPage;
    }

    public final void setShowPage(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.showPage = function0;
    }

    public final Function0<Unit> getHidePage() {
        return this.hidePage;
    }

    public final void setHidePage(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.hidePage = function0;
    }

    public final VoiceCallHolder getLive() {
        VoiceCallHolder call;
        VoiceCallStage stage = getStage();
        VoiceCallStage.InCall inCall = stage instanceof VoiceCallStage.InCall ? (VoiceCallStage.InCall) stage : null;
        if (inCall == null || (call = inCall.getCall()) == null || (call.getSession().getState().getValue() instanceof VoiceCallState.Ended)) {
            return null;
        }
        return call;
    }

    private final boolean standard() {
        return this.realtime.getMigrated() && this.cascade.engine(CallUse.InApp) == CallEngine.Standard;
    }

    private final CallVoiceProfile activeProfile() {
        Object objM9749constructorimpl;
        if (!this.realtime.getMigrated()) {
            return this.deps.getProfile().invoke();
        }
        VoiceModelRef voiceModelRefCurrent = this.realtime.current();
        if (voiceModelRefCurrent == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCallController voiceCallController = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.realtime.profile(voiceModelRefCurrent));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (CallVoiceProfile) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VolcRealtimeCredentials activeCredentials(CallVoiceProfile profile) {
        Object objM9749constructorimpl;
        if (!this.realtime.getMigrated()) {
            return this.deps.getCredentials().invoke(profile.getId());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCallController voiceCallController = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.realtime.credentials());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (VolcRealtimeCredentials) objM9749constructorimpl;
    }

    private final void cancelCallScope() {
        CoroutineScope coroutineScope = this.callScope;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.callScope = null;
        this.currentRealtime = null;
    }

    public final void start() {
        VoiceCallStage stage = getStage();
        if ((stage instanceof VoiceCallStage.InCall) && !(((VoiceCallStage.InCall) stage).getCall().getSession().getState().getValue() instanceof VoiceCallState.Ended)) {
            this.showPage.invoke();
            return;
        }
        if (standard()) {
            if (this.cascade.blocker(CallUse.InApp) != null) {
                setStage(new VoiceCallStage.Gate(VoiceCallGateStage.NeedListenSpeak));
                return;
            }
            if (this.micGranted.invoke().booleanValue()) {
                openCall();
                return;
            } else if (this.micPermanentlyDenied.invoke().booleanValue()) {
                setStage(new VoiceCallStage.Gate(VoiceCallGateStage.PermissionDenied));
                return;
            } else {
                setStage(new VoiceCallStage.Gate(VoiceCallGateStage.NeedPermission));
                return;
            }
        }
        CallVoiceProfile callVoiceProfileActiveProfile = activeProfile();
        if (callVoiceProfileActiveProfile == null) {
            setStage(new VoiceCallStage.Gate(VoiceCallGateStage.NeedCredentials));
            return;
        }
        if (callVoiceProfileActiveProfile.getProtocol() != CallVoiceProtocol.VOLC_DUPLEX) {
            setStage(new VoiceCallStage.Gate(VoiceCallGateStage.UnsupportedProtocol));
            return;
        }
        if (!callVoiceProfileActiveProfile.getCredentialsConfigured() || activeCredentials(callVoiceProfileActiveProfile) == null) {
            setStage(new VoiceCallStage.Gate(VoiceCallGateStage.NeedCredentials));
            return;
        }
        if (this.micGranted.invoke().booleanValue()) {
            openCall();
        } else if (this.micPermanentlyDenied.invoke().booleanValue()) {
            setStage(new VoiceCallStage.Gate(VoiceCallGateStage.PermissionDenied));
        } else {
            setStage(new VoiceCallStage.Gate(VoiceCallGateStage.NeedPermission));
        }
    }

    public final void onPermissionResult(boolean granted) {
        if (granted) {
            openCall();
        } else {
            this.markMicDenied.invoke();
            setStage(new VoiceCallStage.Gate(this.micPermanentlyDenied.invoke().booleanValue() ? VoiceCallGateStage.PermissionDenied : VoiceCallGateStage.NeedPermission));
        }
    }

    public final void onResume() {
        VoiceCallStage stage = getStage();
        if (stage instanceof VoiceCallStage.Gate) {
            VoiceCallStage.Gate gate = (VoiceCallStage.Gate) stage;
            if ((gate.getStage() == VoiceCallGateStage.NeedPermission || gate.getStage() == VoiceCallGateStage.PermissionDenied) && this.micGranted.invoke().booleanValue()) {
                openCall();
            }
        }
    }

    public final void collapse() {
        VoiceCallStage stage = getStage();
        if (stage instanceof VoiceCallStage.Gate) {
            setStage(null);
            return;
        }
        if (!(stage instanceof VoiceCallStage.InCall)) {
            if (stage != null) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        this.hidePage.invoke();
        VoiceCallStage.InCall inCall = (VoiceCallStage.InCall) stage;
        VoiceCallState value = inCall.getCall().getSession().getState().getValue();
        if (value instanceof VoiceCallState.Ended) {
            setStage(null);
            cancelCallScope();
        } else if (value instanceof VoiceCallState.Failed) {
            inCall.getCall().getSession().end(EndReason.Hangup);
            setStage(null);
            cancelCallScope();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List openTask$lambda$5(VoiceCallController voiceCallController, String str) {
        return voiceCallController.deps.getTurns().invoke(str);
    }

    public final void openTask(final String taskId, DeskTaskPhase phase) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        String strRunFor = VoiceCallTaskLink.INSTANCE.runFor(phase, this.deps.getLiveRun().invoke(taskId), new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceCallController.openTask$lambda$5(this.f$0, taskId);
            }
        });
        VoiceCallDeps voiceCallDeps = this.deps;
        if (strRunFor == null) {
            voiceCallDeps.getOpenConversation().invoke(taskId);
        } else {
            voiceCallDeps.getOpenRun().invoke(strRunFor);
        }
    }

    public final void teardown() {
        VoiceCallStage stage = getStage();
        VoiceCallStage.InCall inCall = stage instanceof VoiceCallStage.InCall ? (VoiceCallStage.InCall) stage : null;
        if (inCall == null) {
            return;
        }
        if (!(inCall.getCall().getSession().getState().getValue() instanceof VoiceCallState.Ended)) {
            inCall.getCall().getSession().end(EndReason.Hangup);
        }
        setStage(null);
        cancelCallScope();
        BuildersKt__Builders_commonKt.launch$default(this.deps.getAppScope(), null, null, new AnonymousClass1(inCall.getCall().getSession(), inCall.getCall().getTranscript(), null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallController$teardown$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallController$teardown$1", f = "VoiceCallController.kt", i = {}, l = {264, 265}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoiceCallSession $session;
        final /* synthetic */ VoiceCallTranscript $transcript;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VoiceCallSession voiceCallSession, VoiceCallTranscript voiceCallTranscript, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$session = voiceCallSession;
            this.$transcript = voiceCallTranscript;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$session, this.$transcript, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$session.awaitFinished(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            this.label = 2;
            if (VoiceCallTranscript.close$default(this.$transcript, null, this, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [T, com.wangzan101.mika.voicecall.VoiceCallSession] */
    private final void openCall() {
        Object objM9749constructorimpl;
        VoiceCallSession voiceCallSession;
        VoiceCallSession voiceCallSession2;
        VoiceCallSession voiceCallSession3;
        VoiceCallSession voiceCallSession4;
        cancelCallScope();
        boolean zStandard = standard();
        DefaultConstructorMarker defaultConstructorMarker = null;
        CallVoiceProfile callVoiceProfileActiveProfile = zStandard ? null : activeProfile();
        if (!zStandard && (callVoiceProfileActiveProfile == null || callVoiceProfileActiveProfile.getProtocol() != CallVoiceProtocol.VOLC_DUPLEX)) {
            setStage(new VoiceCallStage.Gate(VoiceCallGateStage.UnsupportedProtocol));
            return;
        }
        final String strPick = VoiceCallConversation.INSTANCE.pick(this.deps.getConversationId().invoke(), this.deps.getDeskParent(), this.deps.getNewConversation());
        final VoiceCallTranscript voiceCallTranscript = new VoiceCallTranscript(new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceCallController.openCall$lambda$6(strPick);
            }
        }, this.deps.getAppendTurn(), null, this.deps.getAppScope(), null, this.deps.getRecordCall(), 20, null);
        FrontDesk frontDeskDesk = this.deps.getDesks().desk(strPick);
        final VoiceCallFeed voiceCallFeed = new VoiceCallFeed(0, 1, defaultConstructorMarker);
        RingBuffer ringBuffer = new RingBuffer(500);
        VoiceCallRequest voiceCallRequest = new VoiceCallRequest(ringBuffer);
        final VoiceDeskBridge voiceDeskBridge = new VoiceDeskBridge(frontDeskDesk, this.deps.getDesks().executor(strPick, voiceCallRequest), new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.currentRealtime;
            }
        }, VoiceCallController$openCall$bridge$2.INSTANCE, new VoiceCallController$openCall$bridge$3(ringBuffer));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        int idleMinutes = VoiceModelEnvironment.INSTANCE.get(this.deps.getContext()).getCatalog().getState().getValue().getSelections().getIdleMinutes();
        final CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob((Job) this.deps.getScope().getCoroutineContext().get(Job.INSTANCE)).plus(Dispatchers.getDefault()));
        this.callScope = CoroutineScope;
        AndroidVoiceCallAudio androidVoiceCallAudio = new AndroidVoiceCallAudio(this.deps.getContext());
        StateFlow<Boolean> foregroundResumed = this.deps.getForegroundResumed();
        String strTr = UiTextKt.tr(R.string.voicecall_greeting, new Object[0]);
        Integer numValueOf = Integer.valueOf(idleMinutes);
        if (!Boolean.valueOf(numValueOf.intValue() > 0).booleanValue()) {
            numValueOf = null;
        }
        objectRef.element = new VoiceCallSession(CoroutineScope, androidVoiceCallAudio, foregroundResumed, new AnonymousClass4(zStandard, this, strPick, callVoiceProfileActiveProfile, null), strTr, ringBuffer, voiceCallRequest, new Function3() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return VoiceCallController.openCall$lambda$10(CoroutineScope, voiceDeskBridge, this, voiceCallTranscript, (String) obj, (String) obj2, (JsonObject) obj3);
            }
        }, new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCallController.openCall$lambda$11(CoroutineScope, voiceDeskBridge, this, voiceCallTranscript, objectRef, voiceCallFeed, (String) obj);
            }
        }, new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VoiceCallController.openCall$lambda$12(voiceCallFeed, voiceCallTranscript, (String) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VoiceCallController.openCall$lambda$13(voiceCallFeed, voiceCallTranscript, (String) obj, ((Boolean) obj2).booleanValue());
            }
        }, new AnonymousClass3(voiceCallFeed), numValueOf != null ? Long.valueOf(((long) numValueOf.intValue()) * 60000) : null, VoiceCallCopyKt.VOICECALL_IDLE_CUE, UiTextKt.tr(R.string.voicecall_idle_line, new Object[0]), 0L, 0L, null, null, 491520, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCallController voiceCallController = this;
            Function1<VoiceCallSession, Boolean> attachService = this.deps.getAttachService();
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("session");
                voiceCallSession4 = null;
            } else {
                voiceCallSession4 = (VoiceCallSession) objectRef.element;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(attachService.invoke(voiceCallSession4).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("session");
                voiceCallSession = null;
            } else {
                voiceCallSession = (VoiceCallSession) objectRef.element;
            }
            voiceCallSession.end(EndReason.Hangup);
            return;
        }
        if (((Boolean) objM9749constructorimpl).booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass9(voiceDeskBridge, objectRef, this, CoroutineScope, null), 1, null);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass10(frontDeskDesk, voiceCallFeed, objectRef, null), 3, null);
            final StateFlow<List<DeskTaskView>> active = frontDeskDesk.getActive();
            StateFlow stateFlowStateIn = FlowKt.stateIn(new Flow<Boolean>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                    Object objCollect = active.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$$inlined$map$1$2", f = "VoiceCallController.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = anonymousClass1.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            List<DeskTaskView> list = (List) obj;
                            boolean z = false;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                for (DeskTaskView deskTaskView : list) {
                                    if (deskTaskView.getState() == DeskTaskPhase.Running || deskTaskView.getState() == DeskTaskPhase.Queued) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, CoroutineScope, SharingStarted.INSTANCE.getEagerly(), false);
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("session");
                voiceCallSession2 = null;
            } else {
                voiceCallSession2 = (VoiceCallSession) objectRef.element;
            }
            setStage(new VoiceCallStage.InCall(new VoiceCallHolder(voiceCallSession2, stateFlowStateIn, new VoiceCallAudioRoute(this.deps.getContext()), voiceCallTranscript, voiceCallFeed, this.deps.getScreens(), this.deps.getFrames(), strPick)));
            this.showPage.invoke();
            return;
        }
        if (objectRef.element == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("session");
            voiceCallSession3 = null;
        } else {
            voiceCallSession3 = (VoiceCallSession) objectRef.element;
        }
        voiceCallSession3.end(EndReason.Hangup);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$4, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$4", f = "VoiceCallController.kt", i = {0, 0}, l = {322, 323}, m = "invokeSuspend", n = {Scopes.PROFILE, "credentials"}, s = {"L$0", "L$1"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Integer, Continuation<? super CallRealtimeSession>, Object> {
        final /* synthetic */ String $conversation;
        final /* synthetic */ CallVoiceProfile $profile;
        final /* synthetic */ boolean $standard;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VoiceCallController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(boolean z, VoiceCallController voiceCallController, String str, CallVoiceProfile callVoiceProfile, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$standard = z;
            this.this$0 = voiceCallController;
            this.$conversation = str;
            this.$profile = callVoiceProfile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$standard, this.this$0, this.$conversation, this.$profile, continuation);
        }

        public final Object invoke(int i, Continuation<? super CallRealtimeSession> continuation) {
            return ((AnonymousClass4) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super CallRealtimeSession> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VolcRealtimeException {
            Object objOpening;
            CallVoiceProfile callVoiceProfile;
            VolcRealtimeCredentials volcRealtimeCredentials;
            Object objConnect;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    volcRealtimeCredentials = (VolcRealtimeCredentials) this.L$1;
                    CallVoiceProfile callVoiceProfile2 = (CallVoiceProfile) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    callVoiceProfile = callVoiceProfile2;
                    objOpening = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objConnect = obj;
                }
                this.this$0.currentRealtime = (VolcRealtimeSession) objConnect;
                return objConnect;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$standard) {
                try {
                    CascadeEngine cascadeEngine = this.this$0.cascade;
                    CallUse callUse = CallUse.InApp;
                    String strUser = DeskPrompt.INSTANCE.user(true, this.this$0.getDeps().getPersona().invoke());
                    List<JsonObject> listSpecs = DeskTools.INSTANCE.specs(DeskToolSet.User);
                    LlmBrain.Companion companion = LlmBrain.INSTANCE;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSpecs, 10));
                    Iterator<T> it = listSpecs.iterator();
                    while (it.hasNext()) {
                        arrayList.add(companion.toolSpec((JsonObject) it.next()));
                    }
                    CascadeVoiceSession cascadeVoiceSessionOpen = cascadeEngine.open(callUse, strUser, arrayList, null, this.this$0.getDeps().getTurns().invoke(this.$conversation), this.this$0.getDeps().getDesks().background(this.$conversation));
                    this.this$0.currentRealtime = cascadeVoiceSessionOpen;
                    return cascadeVoiceSessionOpen;
                } catch (VoiceModelError unused) {
                    throw new VolcRealtimeException(VolcRealtimeException.Kind.AUTH, null, 2, null);
                }
            }
            CallVoiceProfile callVoiceProfile3 = this.$profile;
            Intrinsics.checkNotNull(callVoiceProfile3);
            VolcRealtimeCredentials volcRealtimeCredentialsActiveCredentials = this.this$0.activeCredentials(callVoiceProfile3);
            if (volcRealtimeCredentialsActiveCredentials == null) {
                throw new VolcRealtimeException(VolcRealtimeException.Kind.AUTH, null, 2, null);
            }
            this.L$0 = callVoiceProfile3;
            this.L$1 = volcRealtimeCredentialsActiveCredentials;
            this.label = 1;
            objOpening = DeskBackgroundKt.opening(this.this$0.getDeps().getDesks().background(this.$conversation), this.this$0.getDeps().getTurns().invoke(this.$conversation), this);
            if (objOpening == coroutine_suspended) {
                return coroutine_suspended;
            }
            callVoiceProfile = callVoiceProfile3;
            volcRealtimeCredentials = volcRealtimeCredentialsActiveCredentials;
            String str = (String) objOpening;
            if (str == null) {
                str = "";
            }
            String strTake = StringsKt.take(str, 4000);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            objConnect = new VolcRealtimeClient(callVoiceProfile.getEndpoint()).connect(volcRealtimeCredentials, new VolcRealtimeConfig(strTake, callVoiceProfile.getSpeaker(), callVoiceProfile.getModel(), false, true, callVoiceProfile.getProtocol(), this.this$0.getDeps().getPersona().invoke(), 8, null), this);
            if (objConnect == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.this$0.currentRealtime = (VolcRealtimeSession) objConnect;
            return objConnect;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCall$lambda$10(CoroutineScope coroutineScope, VoiceDeskBridge voiceDeskBridge, VoiceCallController voiceCallController, VoiceCallTranscript voiceCallTranscript, String callId, String name, JsonObject args) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceCallController$openCall$5$1(voiceDeskBridge, callId, name, args, voiceCallController, voiceCallTranscript, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCall$lambda$11(CoroutineScope coroutineScope, VoiceDeskBridge voiceDeskBridge, VoiceCallController voiceCallController, VoiceCallTranscript voiceCallTranscript, Ref.ObjectRef objectRef, VoiceCallFeed voiceCallFeed, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceCallController$openCall$6$1(voiceDeskBridge, text, voiceCallController, voiceCallTranscript, objectRef, voiceCallFeed, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCall$lambda$12(VoiceCallFeed voiceCallFeed, VoiceCallTranscript voiceCallTranscript, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        voiceCallFeed.onUser(text, z);
        if (z) {
            voiceCallTranscript.onUser(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCall$lambda$13(VoiceCallFeed voiceCallFeed, VoiceCallTranscript voiceCallTranscript, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        voiceCallFeed.onAssistant(text, z);
        if (z) {
            voiceCallTranscript.onAssistant(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$3, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<String, Unit> {
        AnonymousClass3(Object obj) {
            super(1, obj, VoiceCallFeed.class, "onAssistantDraft", "onAssistantDraft(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((VoiceCallFeed) this.receiver).onAssistantDraft(p0);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$9, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$9", f = "VoiceCallController.kt", i = {}, l = {381}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoiceDeskBridge $bridge;
        final /* synthetic */ CoroutineScope $callScope;
        final /* synthetic */ Ref.ObjectRef<VoiceCallSession> $session;
        int label;
        final /* synthetic */ VoiceCallController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(VoiceDeskBridge voiceDeskBridge, Ref.ObjectRef<VoiceCallSession> objectRef, VoiceCallController voiceCallController, CoroutineScope coroutineScope, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$bridge = voiceDeskBridge;
            this.$session = objectRef;
            this.this$0 = voiceCallController;
            this.$callScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass9(this.$bridge, this.$session, this.this$0, this.$callScope, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VoiceCallSession voiceCallSession;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VoiceDeskBridge voiceDeskBridge = this.$bridge;
                if (this.$session.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("session");
                    voiceCallSession = null;
                } else {
                    voiceCallSession = this.$session.element;
                }
                this.label = 1;
                if (voiceDeskBridge.attachWhileLive(voiceCallSession.getState(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.this$0.callScope == this.$callScope) {
                this.this$0.currentRealtime = null;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$10, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$10", f = "VoiceCallController.kt", i = {}, l = {387}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FrontDesk $desk;
        final /* synthetic */ VoiceCallFeed $feed;
        final /* synthetic */ Ref.ObjectRef<VoiceCallSession> $session;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass10(FrontDesk frontDesk, VoiceCallFeed voiceCallFeed, Ref.ObjectRef<VoiceCallSession> objectRef, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$desk = frontDesk;
            this.$feed = voiceCallFeed;
            this.$session = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass10(this.$desk, this.$feed, this.$session, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<DeskTaskView>> active = this.$desk.getActive();
                final VoiceCallFeed voiceCallFeed = this.$feed;
                final Ref.ObjectRef<VoiceCallSession> objectRef = this.$session;
                this.label = 1;
                if (active.collect(new FlowCollector() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallController.openCall.10.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<DeskTaskView>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<DeskTaskView> list, Continuation<? super Unit> continuation) {
                        VoiceCallSession voiceCallSession;
                        voiceCallFeed.onTasks(list);
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("session");
                            voiceCallSession = null;
                        } else {
                            voiceCallSession = objectRef.element;
                        }
                        voiceCallSession.onActivity();
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String startedTask(JsonObject result) {
        Object obj = result.get(NotificationCompat.CATEGORY_STATUS);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        if (!Intrinsics.areEqual(content, "started") && !Intrinsics.areEqual(content, "queued")) {
            return null;
        }
        Object obj2 = result.get("task_id");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive2 != null) {
            return jsonPrimitive2.getContent();
        }
        return null;
    }

    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/VoiceCallController$Companion;", "", "<init>", "()V", "MAX_OPENING_BOARD_CHARS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
