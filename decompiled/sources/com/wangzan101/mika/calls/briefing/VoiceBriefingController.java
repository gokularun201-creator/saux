package com.wangzan101.mika.calls.briefing;

import android.content.Context;
import android.telecom.TelecomManager;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.calls.VolcRealtimeClient;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.calls.VolcRealtimeException;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.calls.VolcRealtimeSession;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoiceBriefingController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002Ba\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012(\u0010\u0005\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0013\u0010\u0019JL\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\b2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u0002000/J\u0012\u00101\u001a\u0002002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0018J\b\u00103\u001a\u000200H\u0016J\u0016\u00104\u001a\u00020\u00102\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0005\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/VoiceBriefingController;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "connect", "Lkotlin/Function3;", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "Lcom/wangzan101/mika/calls/VolcRealtimeConfig;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingConnection;", "", "newAudio", "Lkotlin/Function0;", "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingAudio;", "localGate", "", "maxSessionMillis", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;J)V", "context", "Landroid/content/Context;", "endpoint", "", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function3;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "generation", "operation", "Lkotlinx/coroutines/Job;", AudioCapabilityKt.AUDIO, AppsAfterTask.KEY_CLOSED, RootControl.KEY_START, "targetKey", "credentials", "config", "initialBrief", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "canContinue", "onAuthorized", "Lkotlin/Function1;", "", "cancel", "message", AppAfterTask.CLOSE, "safeGate", "caller", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceBriefingController implements AutoCloseable {
    public static final int $stable = 8;
    private VoiceBriefingAudio audio;
    private boolean closed;
    private final Function3<VolcRealtimeCredentials, VolcRealtimeConfig, Continuation<? super VoiceBriefingConnection>, Object> connect;
    private long generation;
    private final Function0<Boolean> localGate;
    private final long maxSessionMillis;
    private final MutableStateFlow<VoiceBriefingState> mutable;
    private final Function0<VoiceBriefingAudio> newAudio;
    private Job operation;
    private final CoroutineScope scope;
    private final StateFlow<VoiceBriefingState> state;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceBriefingController(CoroutineScope scope, Function3<? super VolcRealtimeCredentials, ? super VolcRealtimeConfig, ? super Continuation<? super VoiceBriefingConnection>, ? extends Object> connect, Function0<? extends VoiceBriefingAudio> newAudio, Function0<Boolean> localGate, long j) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(connect, "connect");
        Intrinsics.checkNotNullParameter(newAudio, "newAudio");
        Intrinsics.checkNotNullParameter(localGate, "localGate");
        this.scope = scope;
        this.connect = connect;
        this.newAudio = newAudio;
        this.localGate = localGate;
        this.maxSessionMillis = j;
        MutableStateFlow<VoiceBriefingState> MutableStateFlow = StateFlowKt.MutableStateFlow(new VoiceBriefingState(null, null, null, null, null, null, 63, null));
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ VoiceBriefingController(CoroutineScope coroutineScope, Function3 function3, Function0 function0, Function0 function1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (Function3<? super VolcRealtimeCredentials, ? super VolcRealtimeConfig, ? super Continuation<? super VoiceBriefingConnection>, ? extends Object>) function3, (Function0<? extends VoiceBriefingAudio>) function0, (Function0<Boolean>) function1, (i & 16) != 0 ? 180000L : j);
    }

    public /* synthetic */ VoiceBriefingController(Context context, CoroutineScope coroutineScope, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, coroutineScope, (i & 4) != 0 ? VolcRealtimeProtocol.ENDPOINT : str);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.VoiceBriefingController$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceBriefingController.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingConnection;", "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "config", "Lcom/wangzan101/mika/calls/VolcRealtimeConfig;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.VoiceBriefingController$1", f = "VoiceBriefingController.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<VolcRealtimeCredentials, VolcRealtimeConfig, Continuation<? super VoiceBriefingConnection>, Object> {
        final /* synthetic */ String $endpoint;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$endpoint = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(VolcRealtimeCredentials volcRealtimeCredentials, VolcRealtimeConfig volcRealtimeConfig, Continuation<? super VoiceBriefingConnection> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$endpoint, continuation);
            anonymousClass1.L$0 = volcRealtimeCredentials;
            anonymousClass1.L$1 = volcRealtimeConfig;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VolcRealtimeException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VolcRealtimeCredentials volcRealtimeCredentials = (VolcRealtimeCredentials) this.L$0;
                VolcRealtimeConfig volcRealtimeConfig = (VolcRealtimeConfig) this.L$1;
                this.L$0 = null;
                this.label = 1;
                obj = new VolcRealtimeClient(this.$endpoint).connect(volcRealtimeCredentials, volcRealtimeConfig, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new ProviderConnection((VolcRealtimeSession) obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceBriefingController(final Context context, CoroutineScope scope, String endpoint) {
        this(scope, new AnonymousClass1(endpoint, null), new Function0() { // from class: com.wangzan101.mika.calls.briefing.VoiceBriefingController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceBriefingController._init_$lambda$0(context);
            }
        }, new Function0() { // from class: com.wangzan101.mika.calls.briefing.VoiceBriefingController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VoiceBriefingController._init_$lambda$2(context));
            }
        }, 0L, 16, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceBriefingAudio _init_$lambda$0(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new AndroidVoiceBriefingAudio(applicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2(Context context) {
        Object objM9749constructorimpl;
        if (context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TelecomManager telecomManager = (TelecomManager) context.getSystemService(TelecomManager.class);
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf((telecomManager == null || telecomManager.isInCall()) ? false : true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final StateFlow<VoiceBriefingState> getState() {
        return this.state;
    }

    public static /* synthetic */ boolean start$default(VoiceBriefingController voiceBriefingController, String str, VolcRealtimeCredentials volcRealtimeCredentials, VolcRealtimeConfig volcRealtimeConfig, CallTaskBrief callTaskBrief, Function0 function0, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            callTaskBrief = null;
        }
        return voiceBriefingController.start(str, volcRealtimeCredentials, volcRealtimeConfig, callTaskBrief, function0, function1);
    }

    public final boolean start(String targetKey, VolcRealtimeCredentials credentials, VolcRealtimeConfig config, CallTaskBrief initialBrief, Function0<Boolean> canContinue, Function1<? super CallTaskBrief, Unit> onAuthorized) {
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        Intrinsics.checkNotNullParameter(onAuthorized, "onAuthorized");
        if (!this.closed && this.operation == null) {
            if (StringsKt.isBlank(targetKey) || !credentials.getValid() || !safeGate(canContinue)) {
                this.mutable.setValue(new VoiceBriefingState(null, null, null, null, null, "请确认号码、麦克风权限及电话空闲状态后重试", 31, null));
            } else {
                try {
                    VoiceBriefingConversation voiceBriefingConversation = new VoiceBriefingConversation(initialBrief);
                    long j = this.generation + 1;
                    this.generation = j;
                    this.mutable.setValue(new VoiceBriefingState(VoiceBriefingActivity.CONNECTING, targetKey, null, null, null, null, 60, null));
                    final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.LAZY, new VoiceBriefingController$start$job$1(this, j, voiceBriefingConversation, onAuthorized, canContinue, initialBrief, credentials, config, null), 1, null);
                    this.operation = jobLaunch$default;
                    jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.wangzan101.mika.calls.briefing.VoiceBriefingController$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceBriefingController.start$lambda$3(this.f$0, jobLaunch$default, (Throwable) obj);
                        }
                    });
                    jobLaunch$default.start();
                    return true;
                } catch (IllegalArgumentException unused) {
                    this.mutable.setValue(new VoiceBriefingState(null, null, null, null, null, "原有交代无法完整保存，请先修改", 31, null));
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$3(VoiceBriefingController voiceBriefingController, Job job, Throwable th) {
        if (voiceBriefingController.operation == job) {
            voiceBriefingController.operation = null;
            if (job.isCancelled()) {
                MutableStateFlow<VoiceBriefingState> mutableStateFlow = voiceBriefingController.mutable;
                VoiceBriefingState value = mutableStateFlow.getValue();
                VoiceBriefingActivity voiceBriefingActivity = VoiceBriefingActivity.IDLE;
                String message = voiceBriefingController.mutable.getValue().getMessage();
                if (message == null) {
                    message = "语音交代已取消，未拨号";
                }
                mutableStateFlow.setValue(VoiceBriefingState.copy$default(value, voiceBriefingActivity, null, null, null, null, message, 30, null));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void cancel$default(VoiceBriefingController voiceBriefingController, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        voiceBriefingController.cancel(str);
    }

    public final void cancel(String message) {
        this.generation++;
        VoiceBriefingAudio voiceBriefingAudio = this.audio;
        if (voiceBriefingAudio != null) {
            voiceBriefingAudio.stopImmediately();
        }
        Job job = this.operation;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<VoiceBriefingState> mutableStateFlow = this.mutable;
        mutableStateFlow.setValue(VoiceBriefingState.copy$default(mutableStateFlow.getValue(), this.operation != null ? VoiceBriefingActivity.CLOSING : VoiceBriefingActivity.IDLE, null, null, "", null, message, 22, null));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        cancel$default(this, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean safeGate(Function0<Boolean> caller) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceBriefingController voiceBriefingController = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.localGate.invoke().booleanValue() && caller.invoke().booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }
}
