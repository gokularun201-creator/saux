package com.wangzan101.mika.task;

import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.AppCopyReader;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.shell.AppAudioKey;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.agent.RunProgress;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.media.ShareableFile;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: compiled from: PhoneRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 I2\u00020\u0001:\u0001IB¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000f\u0012\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f\u0012\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f\u0012\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\r0\u000b\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020 J\u001a\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u0015\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020-¢\u0006\u0002\u0010/J4\u00100\u001a\u00020\r2\u0006\u00101\u001a\u0002022\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u00103\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u000bH\u0086@¢\u0006\u0002\u00104J\u0016\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u000208J\u0006\u00109\u001a\u00020\rJ\u0018\u0010:\u001a\u0004\u0018\u00010\u00052\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0005J\u000e\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u0005J\u0006\u0010@\u001a\u00020 J:\u0010A\u001a\u0002HB\"\u0004\b\u0000\u0010B2\u0006\u0010C\u001a\u00020\u00052\u001c\u0010D\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HB0E\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0086@¢\u0006\u0002\u0010FJ\u0006\u0010G\u001a\u00020HR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/wangzan101/mika/task/PhoneRuntime;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/task/TaskService;", TerminalActivity.EXTRA_CONVERSATION, "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "state", "Lcom/wangzan101/mika/task/TaskRunState;", "publish", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/TaskState;", "", "phone", "Lkotlin/Function0;", "Lcom/wangzan101/mika/task/PhoneSide;", "takeover", "Lcom/wangzan101/mika/takeover/Takeover;", "gate", "Lcom/wangzan101/mika/task/TaskGate;", "handoverRef", "sideScope", SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;", "setMuteFailedFor", TerminalActivity.EXTRA_WORKSPACE, "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "<init>", "(Lcom/wangzan101/mika/task/TaskService;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lcom/wangzan101/mika/task/TaskRunState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "togglePipSound", "pipSoundRestored", "", "shareWorkspaceAudio", "Lcom/wangzan101/mika/media/ShareableFile;", "path", "shareWorkspaceAudio$app_release", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appMuter", "Lcom/wangzan101/mika/task/AppMuter;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", AudioCapabilityKt.AUDIO, "Lcom/wangzan101/mika/task/AudioMute;", "copyUser", "", "userId", "(I)Ljava/lang/Integer;", "awaitUserPick", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "setWaiting", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;Lcom/wangzan101/mika/task/TaskGate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchTarget", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "states", "Lcom/wangzan101/mika/task/DeviceStateWatcher;", "userOnPage", "mainWindowTitle", "a11y", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "packageName", "sandboxNote", "text", "sandboxOnline", "waitingForApp", ExifInterface.GPS_DIRECTION_TRUE, KnowledgeIndex.APP, "wait", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mainScreenMetrics", "Landroid/util/DisplayMetrics;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneRuntime {

    @Deprecated
    public static final long FOREGROUND_GAP_MS = 300;

    @Deprecated
    public static final String TAG = "MikaTask";
    private final String conversationId;
    private final Function0<TaskGate> gate;
    private final Function0<Takeover> handoverRef;
    private final Function0<PhoneSide> phone;
    private final Function1<TaskState, Unit> publish;
    private final Function0<AndroidSandbox> sandbox;
    private final CoroutineScope scope;
    private final TaskService service;
    private final Function1<String, Unit> setMuteFailedFor;
    private final Function0<CoroutineScope> sideScope;
    private final TaskRunState state;
    private final Function0<Takeover> takeover;
    private final Function0<WorkspaceKey> workspaceKey;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$awaitUserPick$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime", f = "PhoneRuntime.kt", i = {0, 0, 0, 1, 1}, l = {185, 186, 187}, m = "awaitUserPick", n = {"screen", "gate", "setWaiting", "screen", "r"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRuntime.this.awaitUserPick(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$waitingForApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime", f = "PhoneRuntime.kt", i = {1, 1}, l = {254, BZip2Constants.MAX_ALPHA_SIZE}, m = "waitingForApp", n = {"before", "waiting"}, s = {"L$0", "L$1"})
    static final class C17031<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17031(Continuation<? super C17031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRuntime.this.waitingForApp(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhoneRuntime(TaskService service, String conversationId, CoroutineScope scope, TaskRunState state, Function1<? super TaskState, Unit> publish, Function0<PhoneSide> phone, Function0<Takeover> takeover, Function0<TaskGate> gate, Function0<Takeover> handoverRef, Function0<? extends CoroutineScope> sideScope, Function0<AndroidSandbox> sandbox, Function1<? super String, Unit> setMuteFailedFor, Function0<? extends WorkspaceKey> workspaceKey) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(publish, "publish");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(takeover, "takeover");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(handoverRef, "handoverRef");
        Intrinsics.checkNotNullParameter(sideScope, "sideScope");
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(setMuteFailedFor, "setMuteFailedFor");
        Intrinsics.checkNotNullParameter(workspaceKey, "workspaceKey");
        this.service = service;
        this.conversationId = conversationId;
        this.scope = scope;
        this.state = state;
        this.publish = publish;
        this.phone = phone;
        this.takeover = takeover;
        this.gate = gate;
        this.handoverRef = handoverRef;
        this.sideScope = sideScope;
        this.sandbox = sandbox;
        this.setMuteFailedFor = setMuteFailedFor;
        this.workspaceKey = workspaceKey;
    }

    public /* synthetic */ PhoneRuntime(TaskService taskService, final String str, CoroutineScope coroutineScope, TaskRunState taskRunState, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function1 function7, Function0 function8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(taskService, str, coroutineScope, taskRunState, function1, function0, function2, function3, function4, function5, function6, function7, (i & 4096) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.PhoneRuntime$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneRuntime._init_$lambda$0(str);
            }
        } : function8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceKey.Conversation _init_$lambda$0(String str) {
        return new WorkspaceKey.Conversation(str);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$togglePipSound$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$togglePipSound$1", f = "PhoneRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17021(Continuation<? super C17021> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneRuntime.this.new C17021(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AppMuter audio;
            StateFlow<Set<String>> userUnmuted;
            AndroidScreen screen;
            StateFlow<AndroidScreen.TargetApp> target;
            AndroidScreen.TargetApp value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zPipSoundRestored = PhoneRuntime.this.pipSoundRestored();
            PhoneSide phoneSide = (PhoneSide) PhoneRuntime.this.phone.invoke();
            Set<String> value2 = null;
            String packageName = (phoneSide == null || (screen = phoneSide.getScreen()) == null || (target = screen.getTarget()) == null || (value = target.getValue()) == null) ? null : value.getPackageName();
            Takeover takeover = (Takeover) PhoneRuntime.this.takeover.invoke();
            String handedOverPackage = takeover != null ? takeover.getHandedOverPackage() : null;
            PhoneSide phoneSide2 = (PhoneSide) PhoneRuntime.this.phone.invoke();
            if (phoneSide2 != null && (audio = phoneSide2.getAudio()) != null && (userUnmuted = audio.getUserUnmuted()) != null) {
                value2 = userUnmuted.getValue();
            }
            Log.i("MikaTask", "togglePipSound restored=" + zPipSoundRestored + " target=" + packageName + " handed=" + handedOverPackage + " unmuted=" + value2);
            if (zPipSoundRestored) {
                Takeover takeover2 = (Takeover) PhoneRuntime.this.takeover.invoke();
                final PhoneRuntime phoneRuntime = PhoneRuntime.this;
                TaskRunKt.mutePipSound(takeover2, new Function0() { // from class: com.wangzan101.mika.task.PhoneRuntime$togglePipSound$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneRuntime.C17021.invokeSuspend$lambda$0(phoneRuntime);
                    }
                });
            } else {
                Takeover takeover3 = (Takeover) PhoneRuntime.this.takeover.invoke();
                final PhoneRuntime phoneRuntime2 = PhoneRuntime.this;
                TaskRunKt.restorePipSound(takeover3, new Function0() { // from class: com.wangzan101.mika.task.PhoneRuntime$togglePipSound$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneRuntime.C17021.invokeSuspend$lambda$1(phoneRuntime2);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(PhoneRuntime phoneRuntime) {
            AndroidScreen.TargetApp value;
            PhoneSide phoneSide = (PhoneSide) phoneRuntime.phone.invoke();
            if (phoneSide != null && (value = phoneSide.getScreen().getTarget().getValue()) != null) {
                if (!phoneSide.getAudio().muteAgain(value.getPackageName(), phoneRuntime.copyUser(value.getUserId()))) {
                    Log.w("MikaTask", "could not mute again " + value.getPackageName() + " from pip");
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(PhoneRuntime phoneRuntime) {
            AndroidScreen.TargetApp value;
            PhoneSide phoneSide = (PhoneSide) phoneRuntime.phone.invoke();
            if (phoneSide != null && (value = phoneSide.getScreen().getTarget().getValue()) != null) {
                if (!phoneSide.getAudio().unmute(value.getPackageName(), phoneRuntime.copyUser(value.getUserId()))) {
                    Log.w("MikaTask", "could not restore sound of " + value.getPackageName() + " from pip");
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    public final void togglePipSound() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new C17021(null), 2, null);
    }

    public final boolean pipSoundRestored() {
        String packageName;
        PhoneSide phoneSideInvoke = this.phone.invoke();
        if (phoneSideInvoke == null) {
            return false;
        }
        AndroidScreen.TargetApp value = phoneSideInvoke.getScreen().getTarget().getValue();
        Takeover takeoverInvoke = this.takeover.invoke();
        if (takeoverInvoke == null || (packageName = takeoverInvoke.getHandedOverPackage()) == null) {
            if (value == null) {
                return false;
            }
            packageName = value.getPackageName();
        }
        Integer numCopyUser = null;
        if (value != null) {
            if (!Intrinsics.areEqual(value.getPackageName(), packageName)) {
                value = null;
            }
            if (value != null) {
                numCopyUser = copyUser(value.getUserId());
            }
        }
        return phoneSideInvoke.getAudio().getUserUnmuted().getValue().contains(AppAudioKey.INSTANCE.of(packageName, numCopyUser));
    }

    public final Object shareWorkspaceAudio$app_release(String str, Continuation<? super ShareableFile> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new PhoneRuntime$shareWorkspaceAudio$2(str, this, null), continuation);
    }

    public final AppMuter appMuter(final IMikaShell shell, AudioMute audio) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(audio, "audio");
        final PackageManager packageManager = this.service.getPackageManager();
        final String packageName = this.service.getPackageName();
        return new AppMuter(audio, new Function0() { // from class: com.wangzan101.mika.task.PhoneRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PhoneRuntime.appMuter$lambda$6(this.f$0));
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.PhoneRuntime$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PhoneRuntime.appMuter$lambda$8(packageName, this, packageManager, shell, (String) obj));
            }
        }, new Function2() { // from class: com.wangzan101.mika.task.PhoneRuntime$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhoneRuntime.appMuter$lambda$10(this.f$0, shell, (String) obj, (Integer) obj2));
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.PhoneRuntime$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneRuntime.appMuter$lambda$11(this.f$0, (String) obj);
            }
        });
    }

    private static final boolean appMuter$system(PhoneRuntime phoneRuntime, PackageManager packageManager, IMikaShell iMikaShell, String str) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf((packageManager.getApplicationInfo(str, 0).flags & 129) != 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boolean.valueOf(iMikaShell.isSystemPackage(str)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = false;
            }
            objM9749constructorimpl = Boolean.valueOf(((Boolean) objM9749constructorimpl2).booleanValue());
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean appMuter$lambda$6(PhoneRuntime phoneRuntime) {
        return FeatureFlags.INSTANCE.get(phoneRuntime.service).muteTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean appMuter$lambda$8(String str, PhoneRuntime phoneRuntime, PackageManager packageManager, IMikaShell iMikaShell, String pkg) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (!Intrinsics.areEqual(pkg, str)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(packageManager.getLaunchIntentForPackage(pkg));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            if (objM9749constructorimpl != null || !appMuter$system(phoneRuntime, packageManager, iMikaShell, pkg)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean appMuter$lambda$10(PhoneRuntime phoneRuntime, IMikaShell iMikaShell, String pkg, Integer num) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(iMikaShell.visibleOnMainScreen(pkg, num != null ? num.intValue() : AppCopyReader.INSTANCE.getMyUser())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = true;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit appMuter$lambda$11(PhoneRuntime phoneRuntime, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        phoneRuntime.setMuteFailedFor.invoke(pkg);
        phoneRuntime.publish.invoke(phoneRuntime.state.get_state$app_release().getValue());
        return Unit.INSTANCE;
    }

    public final Integer copyUser(int userId) {
        Integer numValueOf = Integer.valueOf(userId);
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue == AppCopyReader.INSTANCE.getMyUser()) {
            return null;
        }
        return numValueOf;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitUserPick(AndroidScreen androidScreen, TaskGate taskGate, Function1<? super TaskState, Unit> function1, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        AndroidScreen androidScreen2;
        AndroidScreen.PickResult.NeedsUser needsUser;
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
        Object objAwaitUserPick = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitUserPick);
            AndroidScreen.UserPick value = androidScreen.getUserPick().getValue();
            if (value == null) {
                return Unit.INSTANCE;
            }
            function1.invoke(new TaskState.Held(TaskGate.INSTANCE.userStep(TaskGate.INSTANCE.pickCopy(value.getApp()))));
            anonymousClass1.L$0 = androidScreen;
            anonymousClass1.L$1 = taskGate;
            anonymousClass1.L$2 = function1;
            anonymousClass1.label = 1;
            objAwaitUserPick = androidScreen.awaitUserPick(anonymousClass1);
            if (objAwaitUserPick == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                function1 = (Function1) anonymousClass1.L$2;
                taskGate = (TaskGate) anonymousClass1.L$1;
                androidScreen = (AndroidScreen) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwaitUserPick);
            } else if (i == 2) {
                needsUser = (AndroidScreen.PickResult.NeedsUser) anonymousClass1.L$1;
                androidScreen2 = (AndroidScreen) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwaitUserPick);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                if (androidScreen2.afterUserStep(needsUser, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwaitUserPick);
            }
            return Unit.INSTANCE;
        }
        AndroidScreen.PickResult.NeedsUser needsUser2 = objAwaitUserPick instanceof AndroidScreen.PickResult.NeedsUser ? (AndroidScreen.PickResult.NeedsUser) objAwaitUserPick : null;
        if (needsUser2 == null) {
            return Unit.INSTANCE;
        }
        String strFinishCopy = TaskGate.INSTANCE.finishCopy(needsUser2.getApp());
        anonymousClass1.L$0 = androidScreen;
        anonymousClass1.L$1 = needsUser2;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        if (taskGate.pauseForUser(strFinishCopy, function1, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        androidScreen2 = androidScreen;
        needsUser = needsUser2;
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 3;
        if (androidScreen2.afterUserStep(needsUser, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$watchTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$watchTarget$1", f = "PhoneRuntime.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    static final class C17041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhoneSide $p;
        int label;
        final /* synthetic */ PhoneRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17041(PhoneSide phoneSide, PhoneRuntime phoneRuntime, Continuation<? super C17041> continuation) {
            super(2, continuation);
            this.$p = phoneSide;
            this.this$0 = phoneRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17041(this.$p, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<AndroidScreen.TargetApp> flowForegroundApps = this.$p.getScreen().foregroundApps();
                final PhoneRuntime phoneRuntime = this.this$0;
                final PhoneSide phoneSide = this.$p;
                this.label = 1;
                if (flowForegroundApps.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.PhoneRuntime.watchTarget.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AndroidScreen.TargetApp) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AndroidScreen.TargetApp targetApp, Continuation<? super Unit> continuation) {
                        Takeover takeover = (Takeover) phoneRuntime.handoverRef.invoke();
                        if (takeover == null || !takeover.getHandedOver()) {
                            phoneSide.getAudio().opened(targetApp.getPackageName(), phoneRuntime.copyUser(targetApp.getUserId()));
                        }
                        Object objDelay = DelayKt.delay(300L, continuation);
                        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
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
            return Unit.INSTANCE;
        }
    }

    public final void watchTarget(PhoneSide p, DeviceStateWatcher states) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(states, "states");
        CoroutineScope coroutineScopeInvoke = this.sideScope.invoke();
        if (coroutineScopeInvoke == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeInvoke, Dispatchers.getIO(), null, new C17041(p, this, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeInvoke, Dispatchers.getIO(), null, new AnonymousClass2(p, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeInvoke, Dispatchers.getIO(), null, new AnonymousClass3(p, this, states, null), 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$watchTarget$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$watchTarget$2", f = "PhoneRuntime.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhoneSide $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PhoneSide phoneSide, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$p = phoneSide;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneRuntime.this.new AnonymousClass2(this.$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow MutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Takeover takeover = (Takeover) PhoneRuntime.this.takeover.invoke();
                if (takeover == null || (MutableStateFlow = takeover.getStage()) == null) {
                    MutableStateFlow = StateFlowKt.MutableStateFlow(Takeover.Stage.None);
                }
                Flow flowCombine = FlowKt.combine(this.$p.getScreen().getTarget(), this.$p.getAudio().getUserUnmuted(), MutableStateFlow, new AnonymousClass1(null));
                final PhoneRuntime phoneRuntime = PhoneRuntime.this;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.PhoneRuntime.watchTarget.2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        phoneRuntime.state.get_pipSoundOn$app_release().setValue(Boxing.boxBoolean(phoneRuntime.pipSoundRestored()));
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
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$watchTarget$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PhoneRuntime.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0002\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$TargetApp;", "", "", "Lcom/wangzan101/mika/takeover/Takeover$Stage;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$watchTarget$2$1", f = "PhoneRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function4<AndroidScreen.TargetApp, Set<? extends String>, Takeover.Stage, Continuation<? super Unit>, Object> {
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(4, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AndroidScreen.TargetApp targetApp, Set<String> set, Takeover.Stage stage, Continuation<? super Unit> continuation) {
                return new AnonymousClass1(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(AndroidScreen.TargetApp targetApp, Set<? extends String> set, Takeover.Stage stage, Continuation<? super Unit> continuation) {
                return invoke2(targetApp, (Set<String>) set, stage, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$watchTarget$3, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$watchTarget$3", f = "PhoneRuntime.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhoneSide $p;
        final /* synthetic */ DeviceStateWatcher $states;
        int label;
        final /* synthetic */ PhoneRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(PhoneSide phoneSide, PhoneRuntime phoneRuntime, DeviceStateWatcher deviceStateWatcher, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$p = phoneSide;
            this.this$0 = phoneRuntime;
            this.$states = deviceStateWatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$p, this.this$0, this.$states, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneRuntime$watchTarget$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: PhoneRuntime.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "t", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$TargetApp;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$watchTarget$3$1", f = "PhoneRuntime.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<AndroidScreen.TargetApp, Continuation<? super Unit>, Object> {
            final /* synthetic */ PhoneSide $p;
            final /* synthetic */ DeviceStateWatcher $states;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PhoneRuntime this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PhoneRuntime phoneRuntime, PhoneSide phoneSide, DeviceStateWatcher deviceStateWatcher, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = phoneRuntime;
                this.$p = phoneSide;
                this.$states = deviceStateWatcher;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$p, this.$states, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AndroidScreen.TargetApp targetApp, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(targetApp, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AndroidScreen.TargetApp targetApp = (AndroidScreen.TargetApp) this.L$0;
                    this.this$0.state.get_appShown$app_release().setValue(Boxing.boxBoolean(true));
                    Takeover takeover = (Takeover) this.this$0.handoverRef.invoke();
                    if (takeover == null || !takeover.getHandedOver()) {
                        this.$p.getAudio().opened(targetApp.getPackageName(), this.this$0.copyUser(targetApp.getUserId()));
                    }
                    AgentDisplay current = this.$p.getDisplay().getCurrent();
                    Integer numBoxInt = current != null ? Boxing.boxInt(current.getDisplayId()) : null;
                    if (targetApp.getTaskId() >= 0 && numBoxInt != null) {
                        Flow<Unit> flowTaskMovedAway = this.$states.taskMovedAway(numBoxInt.intValue(), targetApp.getTaskId());
                        final PhoneRuntime phoneRuntime = this.this$0;
                        this.label = 1;
                        if (flowTaskMovedAway.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.PhoneRuntime.watchTarget.3.1.1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                                Takeover takeover2 = (Takeover) phoneRuntime.handoverRef.invoke();
                                if (takeover2 != null && takeover2.getHandedOver()) {
                                    return Unit.INSTANCE;
                                }
                                TaskGate taskGate = (TaskGate) phoneRuntime.gate.invoke();
                                if (taskGate != null) {
                                    taskGate.onTaskMovedAway();
                                }
                                phoneRuntime.publish.invoke(phoneRuntime.state.get_state$app_release().getValue());
                                return Unit.INSTANCE;
                            }
                        }, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(FlowKt.filterNotNull(this.$p.getScreen().getTarget()), new AnonymousClass1(this.this$0, this.$p, this.$states, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void userOnPage() {
        TaskGate taskGateInvoke;
        if ((this.state.get_state$app_release().getValue() instanceof TaskState.Running) && (taskGateInvoke = this.gate.invoke()) != null) {
            taskGateInvoke.onUserOnPage();
            this.publish.invoke(this.state.get_state$app_release().getValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    public final String mainWindowTitle(ScreenAccessibility a11y, String packageName) {
        Object objM9749constructorimpl;
        String string;
        CharSequence packageName2;
        Intrinsics.checkNotNullParameter(a11y, "a11y");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            PhoneRuntime phoneRuntime = this;
            Iterator<T> it = a11y.windowsOn(0).iterator();
            do {
                if (!it.hasNext()) {
                    string = null;
                    break;
                }
                AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) it.next();
                CharSequence title = accessibilityWindowInfo.getTitle();
                if (title == null || (string = title.toString()) == null || StringsKt.isBlank(string)) {
                    string = null;
                } else {
                    AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
                    if (!Intrinsics.areEqual((root == null || (packageName2 = root.getPackageName()) == null) ? null : packageName2.toString(), packageName)) {
                        string = null;
                    }
                }
            } while (string == null);
            objM9749constructorimpl = Result.m9749constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final void sandboxNote(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TaskState value = this.state.get_state$app_release().getValue();
        TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        if (running == null) {
            return;
        }
        this.publish.invoke(running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : text, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : null, (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null));
    }

    public final boolean sandboxOnline() {
        SandboxStatus sandboxStatusStatus = this.sandbox.invoke().status();
        SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
        return ready != null && ready.getNetwork();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final <T> Object waitingForApp(String str, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        C17031 c17031;
        TaskState.Running running;
        TaskState.Running running2;
        if (continuation instanceof C17031) {
            c17031 = (C17031) continuation;
            if ((c17031.label & Integer.MIN_VALUE) != 0) {
                c17031.label -= Integer.MIN_VALUE;
            } else {
                c17031 = new C17031(continuation);
            }
        } else {
            c17031 = new C17031(continuation);
        }
        Object objInvoke = c17031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17031.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objInvoke);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            running2 = (TaskState.Running) c17031.L$1;
            running = (TaskState.Running) c17031.L$0;
            try {
                ResultKt.throwOnFailure(objInvoke);
                if (Intrinsics.areEqual(this.state.get_state$app_release().getValue(), running2)) {
                    this.publish.invoke(running);
                }
                return objInvoke;
            } catch (Throwable th) {
                th = th;
                if (Intrinsics.areEqual(this.state.get_state$app_release().getValue(), running2)) {
                    this.publish.invoke(running);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(objInvoke);
        TaskState value = this.state.get_state$app_release().getValue();
        TaskState.Running running3 = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        if (running3 == null) {
            c17031.label = 1;
            objInvoke = function1.invoke(c17031);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
        TaskState.Running running4 = running3;
        TaskState.Running runningCopy = running4.copy((253 & 1) != 0 ? running4.step : 0, (253 & 2) != 0 ? running4.note : null, (253 & 4) != 0 ? running4.tool : null, (253 & 8) != 0 ? running4.progress : new RunProgress.WaitingForApp(str), (253 & 16) != 0 ? running4.reason : null, (253 & 32) != 0 ? running4.narration : null, (253 & 64) != 0 ? running4.preview : null, (253 & 128) != 0 ? running4.mcpConnector : null);
        this.publish.invoke(runningCopy);
        try {
            c17031.L$0 = running3;
            c17031.L$1 = runningCopy;
            c17031.label = 2;
            Object objInvoke2 = function1.invoke(c17031);
            if (objInvoke2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            running = running3;
            running2 = runningCopy;
            objInvoke = objInvoke2;
            if (Intrinsics.areEqual(this.state.get_state$app_release().getValue(), running2)) {
                this.publish.invoke(running);
            }
            return objInvoke;
        } catch (Throwable th2) {
            th = th2;
            running = running3;
            running2 = runningCopy;
            if (Intrinsics.areEqual(this.state.get_state$app_release().getValue(), running2)) {
                this.publish.invoke(running);
            }
            throw th;
        }
    }

    public final DisplayMetrics mainScreenMetrics() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((DisplayManager) this.service.getSystemService(DisplayManager.class)).getDisplay(0).getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: compiled from: PhoneRuntime.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/task/PhoneRuntime$Companion;", "", "<init>", "()V", "TAG", "", "FOREGROUND_GAP_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
