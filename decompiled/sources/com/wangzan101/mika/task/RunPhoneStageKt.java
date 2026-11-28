package com.wangzan101.mika.task;

import android.app.Application;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.cap.phone.a11y.PhoneUnavailable;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.display.LazyDisplay;
import com.wangzan101.mika.cap.phone.shell.ShellBinding;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.cap.phone.AppPacePlan;
import com.wangzan101.mika.core.cap.phone.OperatingPace;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.phone.TypingPacing;
import com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen;
import com.wangzan101.mika.core.device.shell.AccessibilityRepair;
import com.wangzan101.mika.core.device.shell.HelperRestart;
import com.wangzan101.mika.core.device.shell.RepairPhase;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.ResourceScope;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.proactive.LearnRunner;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.takeover.Takeover;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0005\u001aH\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0080@¢\u0006\u0002\u0010\u0013\u001a\"\u0010\u0014\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0080@¢\u0006\u0002\u0010\u0018\u001a\u001a\u0010\u0019\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0080@¢\u0006\u0002\u0010\u001a\u001a\u001a\u0010\u001b\u001a\u00020\u001c*\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010\u001e¨\u0006\u001f"}, d2 = {"assemblePhone", "Lcom/wangzan101/mika/task/RunPhone;", "Lcom/wangzan101/mika/task/TaskRun;", "a", "Lcom/wangzan101/mika/task/RunAssembly;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectPhone", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "appAccess", "Lcom/wangzan101/mika/settings/AppAccessStore;", "metrics", "Landroid/util/DisplayMetrics;", "pace", "Lcom/wangzan101/mika/core/cap/phone/AppPacePlan;", "shellUp", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "states", "Lcom/wangzan101/mika/task/DeviceStateWatcher;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lcom/wangzan101/mika/settings/AppAccessStore;Landroid/util/DisplayMetrics;Lcom/wangzan101/mika/core/cap/phone/AppPacePlan;Lkotlinx/coroutines/flow/MutableStateFlow;Lcom/wangzan101/mika/task/DeviceStateWatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveTask", "taskId", "", "to", "(Lcom/wangzan101/mika/task/TaskRun;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveBackToAgent", "(Lcom/wangzan101/mika/task/TaskRun;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assembleGate", "Lcom/wangzan101/mika/task/TaskGate;", "ph", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunPhone;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunPhoneStageKt {

    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HelperRestart.values().length];
            try {
                iArr[HelperRestart.UsbCommand.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HelperRestart.Shizuku.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HelperRestart.Wireless.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HelperRestart.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt", f = "RunPhoneStage.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {106, 119, 121}, m = "connectPhone", n = {"$this$connectPhone", "a", "appAccess", "metrics", "pace", "shellUp", "states", "mute$delegate", "shellDeath$delegate", "shellBinder$delegate", "dispatcher$delegate", "resources", "side", "conn", "$this$connectPhone", "a", "appAccess", "metrics", "pace", "shellUp", "states", "mute$delegate", "shellDeath$delegate", "shellBinder$delegate", "dispatcher$delegate", "resources", "side", "conn", "shell", "$this$connectPhone", "a", "appAccess", "metrics", "pace", "shellUp", "states", "mute$delegate", "shellDeath$delegate", "shellBinder$delegate", "dispatcher$delegate", "resources", "side", "conn", "shell", "a11y"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunPhoneStageKt.connectPhone(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$moveTask$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt", f = "RunPhoneStage.kt", i = {0, 0, 1}, l = {204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "moveTask", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "to", "moved"}, s = {"L$0", "I$0", "Z$0"})
    static final class C17131 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C17131(Continuation<? super C17131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunPhoneStageKt.moveTask(null, 0, 0, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean assembleGate$lambda$43(Function0 function0) {
        return function0 != null;
    }

    public static final Object assemblePhone(final TaskRun taskRun, RunAssembly runAssembly, Continuation<? super RunPhone> continuation) {
        Application application = taskRun.getService().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        final AppAccessStore appAccess = ((MikaApp) application).getAppAccess();
        DisplayMetrics displayMetricsMainScreenMetrics = taskRun.getPhoneRuntime().mainScreenMetrics();
        OperatingPace operatingPace = taskRun.getEnv().getEvalHooks().getOperatingPace();
        AppPacePlan appPacePlan = new AppPacePlan(operatingPace == null ? FeatureFlags.INSTANCE.get(taskRun.getService()).operatingPace() : operatingPace, operatingPace == null ? FeatureFlags.INSTANCE.get(taskRun.getService()).appPaceOverrides() : MapsKt.emptyMap());
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boxing.boxBoolean(true));
        DeviceStateWatcher deviceStateWatcher = new DeviceStateWatcher(taskRun.getService(), new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(RunPhoneStageKt.assemblePhone$lambda$8(taskRun, ((Integer) obj).intValue()));
            }
        });
        runAssembly.setWatcher(deviceStateWatcher);
        LazyPhoneScreen lazyPhoneScreen = new LazyPhoneScreen(displayMetricsMainScreenMetrics.widthPixels, displayMetricsMainScreenMetrics.heightPixels, new RunPhoneStageKt$assemblePhone$phoneScreen$1(taskRun, null), new RunPhoneStageKt$assemblePhone$phoneScreen$2(taskRun, null), true, new RunPhoneStageKt$assemblePhone$phoneScreen$3(taskRun, null), new RunPhoneStageKt$assemblePhone$phoneScreen$4(taskRun, runAssembly, appAccess, displayMetricsMainScreenMetrics, appPacePlan, MutableStateFlow, deviceStateWatcher, null));
        AppAccessScreenPort appAccessScreenPort = new AppAccessScreenPort(lazyPhoneScreen, appAccess, new RunPhoneStageKt$assemblePhone$accessedPhone$1(taskRun, null), new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(appAccess.getSensitiveUi());
            }
        }, taskRun.getService().getPackageName(), new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(RunPhoneStageKt.assemblePhone$lambda$11());
            }
        }, null, 64, null);
        runAssembly.setAccessGuard(appAccessScreenPort);
        SmsPrivateScreen smsPrivateScreen = new SmsPrivateScreen(appAccessScreenPort);
        runAssembly.setSmsPrivacy(smsPrivateScreen);
        runAssembly.setAfterTask(lazyPhoneScreen.getAfterTask());
        return new RunPhone(appAccess, displayMetricsMainScreenMetrics, appPacePlan, MutableStateFlow, deviceStateWatcher, lazyPhoneScreen, appAccessScreenPort, smsPrivateScreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int assemblePhone$lambda$8(TaskRun taskRun, int i) {
        IMikaShell shell;
        PhoneSide phone = taskRun.getPhone();
        if (phone == null || (shell = phone.getShell()) == null) {
            return -1;
        }
        return shell.topTaskId(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long assemblePhone$lambda$11() {
        return ScreenAccessibility.INSTANCE.windowGeneration();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0291  */
    /* JADX WARN: Code duplicated, block: B:53:0x02d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x0402  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object connectPhone(TaskRun taskRun, RunAssembly runAssembly, AppAccessStore appAccessStore, DisplayMetrics displayMetrics, AppPacePlan appPacePlan, MutableStateFlow<Boolean> mutableStateFlow, DeviceStateWatcher deviceStateWatcher, Continuation<? super AndroidScreen> continuation) throws PhoneUnavailable, RemoteException {
        AnonymousClass1 anonymousClass1;
        CoroutineScope side;
        DisplayMetrics displayMetrics2;
        AppPacePlan appPacePlan2;
        Object objWithTimeoutOrNull;
        RunAssembly runAssembly2;
        RunAssembly runAssembly3;
        RunAssembly runAssembly4;
        TaskRun taskRun2;
        ResourceScope resourceScope;
        MutableStateFlow<Boolean> mutableStateFlow2;
        ShellBinding shellBinding;
        AppAccessStore appAccessStore2;
        DeviceStateWatcher deviceStateWatcher2;
        RunAssembly runAssembly5;
        RunAssembly runAssembly6;
        RunAssembly runAssembly7;
        RunAssembly runAssembly8;
        Object obj;
        RunAssembly runAssembly9;
        IMikaShell iMikaShell;
        ShellBinding shellBinding2;
        MutableStateFlow<Boolean> mutableStateFlow3;
        DisplayMetrics displayMetrics3;
        AppPacePlan appPacePlan3;
        AppAccessStore appAccessStore3;
        RunAssembly runAssembly10;
        CoroutineScope coroutineScope;
        DeviceStateWatcher deviceStateWatcher3;
        TaskRun taskRun3;
        String no_phone_helper_usb;
        ScreenAccessibility screenAccessibility;
        RunAssembly runAssembly11;
        IMikaShell iMikaShell2;
        DisplayMetrics displayMetrics4;
        Object objBeginRun;
        Object obj2;
        ScreenAccessibility screenAccessibility2;
        ShellBinding shellBinding3;
        CoroutineScope coroutineScope2;
        RunAssembly runAssembly12;
        RunAssembly runAssembly13;
        ResourceScope resourceScope2;
        final AppPacePlan appPacePlan4;
        RunAssembly runAssembly14;
        DisplayMetrics displayMetrics5;
        RunAssembly runAssembly15;
        final IMikaShell iMikaShell3;
        AppAccessStore appAccessStore4;
        final TaskRun taskRun4;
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
        Object obj3 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj3);
            ResourceScope resources = runAssembly.getResources();
            side = runAssembly.getSide();
            if (Build.VERSION.SDK_INT >= 31) {
                ShellBinding connection = runAssembly.getConnection();
                if (connection == null) {
                    connection = taskRun.getPhoneServices().getSharedShell().acquire();
                    runAssembly.setConnection(connection);
                }
                RunPhoneStageKt$connectPhone$shell$1 runPhoneStageKt$connectPhone$shell$1 = new RunPhoneStageKt$connectPhone$shell$1(connection, null);
                anonymousClass1.L$0 = taskRun;
                anonymousClass1.L$1 = runAssembly;
                anonymousClass1.L$2 = appAccessStore;
                displayMetrics2 = displayMetrics;
                anonymousClass1.L$3 = displayMetrics2;
                appPacePlan2 = appPacePlan;
                anonymousClass1.L$4 = appPacePlan2;
                anonymousClass1.L$5 = mutableStateFlow;
                anonymousClass1.L$6 = deviceStateWatcher;
                anonymousClass1.L$7 = runAssembly;
                anonymousClass1.L$8 = runAssembly;
                anonymousClass1.L$9 = runAssembly;
                anonymousClass1.L$10 = runAssembly;
                anonymousClass1.L$11 = resources;
                anonymousClass1.L$12 = side;
                anonymousClass1.L$13 = connection;
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, runPhoneStageKt$connectPhone$shell$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                runAssembly2 = runAssembly;
                runAssembly3 = runAssembly2;
                runAssembly4 = runAssembly3;
                taskRun2 = taskRun;
                resourceScope = resources;
                mutableStateFlow2 = mutableStateFlow;
                shellBinding = connection;
                appAccessStore2 = appAccessStore;
                deviceStateWatcher2 = deviceStateWatcher;
                runAssembly5 = runAssembly4;
                runAssembly6 = runAssembly5;
            } else {
                throw new PhoneUnavailable(TaskService.INSTANCE.getTOO_OLD());
            }
        } else {
            if (i == 1) {
                ShellBinding shellBinding4 = (ShellBinding) anonymousClass1.L$13;
                side = (CoroutineScope) anonymousClass1.L$12;
                ResourceScope resourceScope3 = (ResourceScope) anonymousClass1.L$11;
                RunAssembly runAssembly16 = (RunAssembly) anonymousClass1.L$10;
                RunAssembly runAssembly17 = (RunAssembly) anonymousClass1.L$9;
                RunAssembly runAssembly18 = (RunAssembly) anonymousClass1.L$8;
                RunAssembly runAssembly19 = (RunAssembly) anonymousClass1.L$7;
                DeviceStateWatcher deviceStateWatcher4 = (DeviceStateWatcher) anonymousClass1.L$6;
                MutableStateFlow<Boolean> mutableStateFlow4 = (MutableStateFlow) anonymousClass1.L$5;
                AppPacePlan appPacePlan5 = (AppPacePlan) anonymousClass1.L$4;
                DisplayMetrics displayMetrics6 = (DisplayMetrics) anonymousClass1.L$3;
                AppAccessStore appAccessStore5 = (AppAccessStore) anonymousClass1.L$2;
                RunAssembly runAssembly20 = (RunAssembly) anonymousClass1.L$1;
                taskRun2 = (TaskRun) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                resourceScope = resourceScope3;
                mutableStateFlow2 = mutableStateFlow4;
                runAssembly2 = runAssembly17;
                displayMetrics2 = displayMetrics6;
                runAssembly4 = runAssembly18;
                appPacePlan2 = appPacePlan5;
                runAssembly3 = runAssembly19;
                appAccessStore2 = appAccessStore5;
                objWithTimeoutOrNull = obj3;
                runAssembly5 = runAssembly20;
                shellBinding = shellBinding4;
                runAssembly6 = runAssembly16;
                deviceStateWatcher2 = deviceStateWatcher4;
            } else if (i == 2) {
                IMikaShell iMikaShell4 = (IMikaShell) anonymousClass1.L$14;
                ShellBinding shellBinding5 = (ShellBinding) anonymousClass1.L$13;
                CoroutineScope coroutineScope3 = (CoroutineScope) anonymousClass1.L$12;
                ResourceScope resourceScope4 = (ResourceScope) anonymousClass1.L$11;
                RunAssembly runAssembly21 = (RunAssembly) anonymousClass1.L$10;
                RunAssembly runAssembly22 = (RunAssembly) anonymousClass1.L$9;
                RunAssembly runAssembly23 = (RunAssembly) anonymousClass1.L$8;
                RunAssembly runAssembly24 = (RunAssembly) anonymousClass1.L$7;
                DeviceStateWatcher deviceStateWatcher5 = (DeviceStateWatcher) anonymousClass1.L$6;
                MutableStateFlow<Boolean> mutableStateFlow5 = (MutableStateFlow) anonymousClass1.L$5;
                AppPacePlan appPacePlan6 = (AppPacePlan) anonymousClass1.L$4;
                DisplayMetrics displayMetrics7 = (DisplayMetrics) anonymousClass1.L$3;
                AppAccessStore appAccessStore6 = (AppAccessStore) anonymousClass1.L$2;
                RunAssembly runAssembly25 = (RunAssembly) anonymousClass1.L$1;
                TaskRun taskRun5 = (TaskRun) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                iMikaShell = iMikaShell4;
                obj = coroutine_suspended;
                resourceScope = resourceScope4;
                appAccessStore3 = appAccessStore6;
                appPacePlan3 = appPacePlan6;
                mutableStateFlow3 = mutableStateFlow5;
                deviceStateWatcher3 = deviceStateWatcher5;
                runAssembly9 = runAssembly24;
                runAssembly7 = runAssembly22;
                coroutineScope = coroutineScope3;
                displayMetrics3 = displayMetrics7;
                runAssembly4 = runAssembly23;
                runAssembly10 = runAssembly21;
                shellBinding2 = shellBinding5;
                taskRun3 = taskRun5;
                runAssembly8 = runAssembly25;
                screenAccessibility = (ScreenAccessibility) obj3;
                if (screenAccessibility != null) {
                    throw new PhoneUnavailable(StatusCopy.INSTANCE.accessibilityUnavailable(taskRun3.getPhoneServices().getRecovery().getAccessibility().getValue().getEnabled()));
                }
                TaskRecovery recovery = taskRun3.getRecovery();
                String key = taskRun3.getKey();
                anonymousClass1.L$0 = taskRun3;
                anonymousClass1.L$1 = runAssembly8;
                anonymousClass1.L$2 = appAccessStore3;
                anonymousClass1.L$3 = displayMetrics3;
                anonymousClass1.L$4 = appPacePlan3;
                anonymousClass1.L$5 = mutableStateFlow3;
                anonymousClass1.L$6 = deviceStateWatcher3;
                anonymousClass1.L$7 = runAssembly9;
                anonymousClass1.L$8 = runAssembly4;
                anonymousClass1.L$9 = runAssembly7;
                anonymousClass1.L$10 = runAssembly10;
                anonymousClass1.L$11 = resourceScope;
                anonymousClass1.L$12 = coroutineScope;
                anonymousClass1.L$13 = shellBinding2;
                runAssembly11 = runAssembly8;
                iMikaShell2 = iMikaShell;
                anonymousClass1.L$14 = iMikaShell2;
                displayMetrics4 = displayMetrics3;
                anonymousClass1.L$15 = screenAccessibility;
                anonymousClass1.label = 3;
                objBeginRun = recovery.beginRun(iMikaShell2, key, anonymousClass1);
                obj2 = obj;
                if (objBeginRun == obj2) {
                    return obj2;
                }
                screenAccessibility2 = screenAccessibility;
                shellBinding3 = shellBinding2;
                coroutineScope2 = coroutineScope;
                runAssembly12 = runAssembly10;
                runAssembly13 = runAssembly7;
                resourceScope2 = resourceScope;
                appPacePlan4 = appPacePlan3;
                runAssembly14 = runAssembly4;
                displayMetrics5 = displayMetrics4;
                runAssembly15 = runAssembly11;
                iMikaShell3 = iMikaShell2;
                appAccessStore4 = appAccessStore3;
                taskRun4 = taskRun3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ScreenAccessibility screenAccessibility3 = (ScreenAccessibility) anonymousClass1.L$15;
                IMikaShell iMikaShell5 = (IMikaShell) anonymousClass1.L$14;
                shellBinding3 = (ShellBinding) anonymousClass1.L$13;
                CoroutineScope coroutineScope4 = (CoroutineScope) anonymousClass1.L$12;
                ResourceScope resourceScope5 = (ResourceScope) anonymousClass1.L$11;
                RunAssembly runAssembly26 = (RunAssembly) anonymousClass1.L$10;
                runAssembly13 = (RunAssembly) anonymousClass1.L$9;
                runAssembly14 = (RunAssembly) anonymousClass1.L$8;
                runAssembly9 = (RunAssembly) anonymousClass1.L$7;
                deviceStateWatcher3 = (DeviceStateWatcher) anonymousClass1.L$6;
                mutableStateFlow3 = (MutableStateFlow) anonymousClass1.L$5;
                appPacePlan4 = (AppPacePlan) anonymousClass1.L$4;
                displayMetrics5 = (DisplayMetrics) anonymousClass1.L$3;
                appAccessStore4 = (AppAccessStore) anonymousClass1.L$2;
                RunAssembly runAssembly27 = (RunAssembly) anonymousClass1.L$1;
                TaskRun taskRun6 = (TaskRun) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                screenAccessibility2 = screenAccessibility3;
                runAssembly15 = runAssembly27;
                coroutineScope2 = coroutineScope4;
                resourceScope2 = resourceScope5;
                runAssembly12 = runAssembly26;
                taskRun4 = taskRun6;
                iMikaShell3 = iMikaShell5;
            }
            DeviceStateWatcher deviceStateWatcher6 = deviceStateWatcher3;
            IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda14
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    RunPhoneStageKt.connectPhone$lambda$26(taskRun4);
                }
            };
            iMikaShell3.asBinder().linkToDeath(deathRecipient, 0);
            runAssembly14.setShellDeath(deathRecipient);
            runAssembly13.setShellBinder(iMikaShell3.asBinder());
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new AnonymousClass4(shellBinding3, mutableStateFlow3, null), 3, null);
            LazyDisplay lazyDisplay = new LazyDisplay(displayMetrics5.widthPixels, displayMetrics5.heightPixels, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return RunPhoneStageKt.connectPhone$lambda$28((AgentDisplay) obj4);
                }
            }, new RunPhoneStageKt$connectPhone$agentDisplay$2(taskRun4, resourceScope2, iMikaShell3, displayMetrics5, coroutineScope2, runAssembly12, runAssembly15, appAccessStore4, null));
            AudioMute audioMute = taskRun4.getRecovery().audioMute(iMikaShell3, taskRun4.getKey());
            runAssembly9.setMute(audioMute);
            AppMuter appMuter = taskRun4.getPhoneRuntime().appMuter(iMikaShell3, audioMute);
            ReentrantLock clipLock$app_release = taskRun4.getService().getClipLock$app_release();
            boolean parallel = taskRun4.getParallel();
            RunPhoneStageKt$connectPhone$screen$1 runPhoneStageKt$connectPhone$screen$1 = new RunPhoneStageKt$connectPhone$screen$1(appMuter);
            RunPhoneStageKt$connectPhone$screen$2 runPhoneStageKt$connectPhone$screen$2 = new RunPhoneStageKt$connectPhone$screen$2(appMuter);
            TaskRun taskRun7 = taskRun4;
            AndroidScreen androidScreen = new AndroidScreen(screenAccessibility2, iMikaShell3, lazyDisplay, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return RunPhoneStageKt.connectPhone$lambda$32(taskRun4, ((Boolean) obj4).booleanValue());
                }
            }, clipLock$app_release, parallel, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$33(taskRun4, iMikaShell3, (String) obj4));
                }
            }, new Function2() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$34(taskRun4, iMikaShell3, (String) obj4, ((Integer) obj5).intValue()));
                }
            }, new Function2() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return RunPhoneStageKt.connectPhone$lambda$35(taskRun4, (String) obj4, (String) obj5);
                }
            }, new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$36(taskRun4));
                }
            }, null, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return RunPhoneStageKt.connectPhone$lambda$37(appPacePlan4, (String) obj4);
                }
            }, runPhoneStageKt$connectPhone$screen$1, runPhoneStageKt$connectPhone$screen$2, appAccessStore4, new RunPhoneStageKt$connectPhone$screen$9(taskRun4, null), new RunPhoneStageKt$connectPhone$screen$10(taskRun4, null), new Function2() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$38(taskRun4, iMikaShell3, (String) obj4, (Integer) obj5));
                }
            }, new RunPhoneStageKt$connectPhone$screen$12(taskRun4, null), 1024, null);
            PhoneSide phoneSide = new PhoneSide(iMikaShell3, screenAccessibility2, androidScreen, lazyDisplay, appMuter);
            taskRun7.setPhone$app_release(phoneSide);
            taskRun7.getPhoneRuntime().watchTarget(phoneSide, deviceStateWatcher6);
            return androidScreen;
        }
        IMikaShell iMikaShell6 = (IMikaShell) objWithTimeoutOrNull;
        if (iMikaShell6 == null) {
            taskRun2.getPhoneServices().getSetupPrompt().request(taskRun2.getConversationId(), taskRun2.getRunState().getRunId().getValue());
            int i2 = WhenMappings.$EnumSwitchMapping$0[taskRun2.getPhoneServices().getShellControl().getRestart().ordinal()];
            if (i2 == 1) {
                no_phone_helper_usb = TaskRun.INSTANCE.getNO_PHONE_HELPER_USB();
            } else if (i2 == 2) {
                no_phone_helper_usb = TaskRun.INSTANCE.getNO_PHONE_HELPER_SHIZUKU();
            } else {
                if (i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                no_phone_helper_usb = TaskRun.INSTANCE.getNO_PHONE_HELPER();
            }
            throw new PhoneUnavailable(no_phone_helper_usb);
        }
        AccessibilityRepair.Companion companion = AccessibilityRepair.INSTANCE;
        StateFlow<ScreenAccessibility> companion2 = ScreenAccessibility.INSTANCE.getInstance();
        StateFlow<RepairPhase> phase = taskRun2.getPhoneServices().getRecovery().getAccessibilityRepair().getPhase();
        anonymousClass1.L$0 = taskRun2;
        anonymousClass1.L$1 = runAssembly5;
        anonymousClass1.L$2 = appAccessStore2;
        anonymousClass1.L$3 = displayMetrics2;
        anonymousClass1.L$4 = appPacePlan2;
        anonymousClass1.L$5 = mutableStateFlow2;
        anonymousClass1.L$6 = deviceStateWatcher2;
        anonymousClass1.L$7 = runAssembly3;
        anonymousClass1.L$8 = runAssembly4;
        anonymousClass1.L$9 = runAssembly2;
        anonymousClass1.L$10 = runAssembly6;
        anonymousClass1.L$11 = resourceScope;
        anonymousClass1.L$12 = side;
        anonymousClass1.L$13 = shellBinding;
        anonymousClass1.L$14 = iMikaShell6;
        TaskRun taskRun8 = taskRun2;
        anonymousClass1.label = 2;
        CoroutineScope coroutineScope5 = side;
        ShellBinding shellBinding6 = shellBinding;
        MutableStateFlow<Boolean> mutableStateFlow6 = mutableStateFlow2;
        DeviceStateWatcher deviceStateWatcher7 = deviceStateWatcher2;
        DisplayMetrics displayMetrics8 = displayMetrics2;
        AppPacePlan appPacePlan7 = appPacePlan2;
        AppAccessStore appAccessStore7 = appAccessStore2;
        RunAssembly runAssembly28 = runAssembly6;
        RunAssembly runAssembly29 = runAssembly2;
        Object objAwaitService = companion.awaitService(companion2, phase, 5000L, (8 & 8) != 0 ? 29000L : 0L, anonymousClass1);
        if (objAwaitService == coroutine_suspended) {
            return coroutine_suspended;
        }
        runAssembly7 = runAssembly29;
        runAssembly8 = runAssembly5;
        obj3 = objAwaitService;
        obj = coroutine_suspended;
        runAssembly9 = runAssembly3;
        iMikaShell = iMikaShell6;
        shellBinding2 = shellBinding6;
        mutableStateFlow3 = mutableStateFlow6;
        displayMetrics3 = displayMetrics8;
        appPacePlan3 = appPacePlan7;
        appAccessStore3 = appAccessStore7;
        runAssembly10 = runAssembly28;
        coroutineScope = coroutineScope5;
        deviceStateWatcher3 = deviceStateWatcher7;
        taskRun3 = taskRun8;
        screenAccessibility = (ScreenAccessibility) obj3;
        if (screenAccessibility != null) {
            throw new PhoneUnavailable(StatusCopy.INSTANCE.accessibilityUnavailable(taskRun3.getPhoneServices().getRecovery().getAccessibility().getValue().getEnabled()));
        }
        TaskRecovery recovery2 = taskRun3.getRecovery();
        String key2 = taskRun3.getKey();
        anonymousClass1.L$0 = taskRun3;
        anonymousClass1.L$1 = runAssembly8;
        anonymousClass1.L$2 = appAccessStore3;
        anonymousClass1.L$3 = displayMetrics3;
        anonymousClass1.L$4 = appPacePlan3;
        anonymousClass1.L$5 = mutableStateFlow3;
        anonymousClass1.L$6 = deviceStateWatcher3;
        anonymousClass1.L$7 = runAssembly9;
        anonymousClass1.L$8 = runAssembly4;
        anonymousClass1.L$9 = runAssembly7;
        anonymousClass1.L$10 = runAssembly10;
        anonymousClass1.L$11 = resourceScope;
        anonymousClass1.L$12 = coroutineScope;
        anonymousClass1.L$13 = shellBinding2;
        runAssembly11 = runAssembly8;
        iMikaShell2 = iMikaShell;
        anonymousClass1.L$14 = iMikaShell2;
        displayMetrics4 = displayMetrics3;
        anonymousClass1.L$15 = screenAccessibility;
        anonymousClass1.label = 3;
        objBeginRun = recovery2.beginRun(iMikaShell2, key2, anonymousClass1);
        obj2 = obj;
        if (objBeginRun == obj2) {
            return obj2;
        }
        screenAccessibility2 = screenAccessibility;
        shellBinding3 = shellBinding2;
        coroutineScope2 = coroutineScope;
        runAssembly12 = runAssembly10;
        runAssembly13 = runAssembly7;
        resourceScope2 = resourceScope;
        appPacePlan4 = appPacePlan3;
        runAssembly14 = runAssembly4;
        displayMetrics5 = displayMetrics4;
        runAssembly15 = runAssembly11;
        iMikaShell3 = iMikaShell2;
        appAccessStore4 = appAccessStore3;
        taskRun4 = taskRun3;
        DeviceStateWatcher deviceStateWatcher8 = deviceStateWatcher3;
        IBinder.DeathRecipient deathRecipient2 = new IBinder.DeathRecipient() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda14
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                RunPhoneStageKt.connectPhone$lambda$26(taskRun4);
            }
        };
        iMikaShell3.asBinder().linkToDeath(deathRecipient2, 0);
        runAssembly14.setShellDeath(deathRecipient2);
        runAssembly13.setShellBinder(iMikaShell3.asBinder());
        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new AnonymousClass4(shellBinding3, mutableStateFlow3, null), 3, null);
        LazyDisplay lazyDisplay2 = new LazyDisplay(displayMetrics5.widthPixels, displayMetrics5.heightPixels, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return RunPhoneStageKt.connectPhone$lambda$28((AgentDisplay) obj4);
            }
        }, new RunPhoneStageKt$connectPhone$agentDisplay$2(taskRun4, resourceScope2, iMikaShell3, displayMetrics5, coroutineScope2, runAssembly12, runAssembly15, appAccessStore4, null));
        AudioMute audioMute2 = taskRun4.getRecovery().audioMute(iMikaShell3, taskRun4.getKey());
        runAssembly9.setMute(audioMute2);
        AppMuter appMuter2 = taskRun4.getPhoneRuntime().appMuter(iMikaShell3, audioMute2);
        ReentrantLock clipLock$app_release2 = taskRun4.getService().getClipLock$app_release();
        boolean parallel2 = taskRun4.getParallel();
        RunPhoneStageKt$connectPhone$screen$1 runPhoneStageKt$connectPhone$screen$3 = new RunPhoneStageKt$connectPhone$screen$1(appMuter2);
        RunPhoneStageKt$connectPhone$screen$2 runPhoneStageKt$connectPhone$screen$4 = new RunPhoneStageKt$connectPhone$screen$2(appMuter2);
        TaskRun taskRun9 = taskRun4;
        AndroidScreen androidScreen2 = new AndroidScreen(screenAccessibility2, iMikaShell3, lazyDisplay2, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return RunPhoneStageKt.connectPhone$lambda$32(taskRun4, ((Boolean) obj4).booleanValue());
            }
        }, clipLock$app_release2, parallel2, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$33(taskRun4, iMikaShell3, (String) obj4));
            }
        }, new Function2() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj4, Object obj5) {
                return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$34(taskRun4, iMikaShell3, (String) obj4, ((Integer) obj5).intValue()));
            }
        }, new Function2() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj4, Object obj5) {
                return RunPhoneStageKt.connectPhone$lambda$35(taskRun4, (String) obj4, (String) obj5);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$36(taskRun4));
            }
        }, null, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return RunPhoneStageKt.connectPhone$lambda$37(appPacePlan4, (String) obj4);
            }
        }, runPhoneStageKt$connectPhone$screen$3, runPhoneStageKt$connectPhone$screen$4, appAccessStore4, new RunPhoneStageKt$connectPhone$screen$9(taskRun4, null), new RunPhoneStageKt$connectPhone$screen$10(taskRun4, null), new Function2() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj4, Object obj5) {
                return Boolean.valueOf(RunPhoneStageKt.connectPhone$lambda$38(taskRun4, iMikaShell3, (String) obj4, (Integer) obj5));
            }
        }, new RunPhoneStageKt$connectPhone$screen$12(taskRun4, null), 1024, null);
        PhoneSide phoneSide2 = new PhoneSide(iMikaShell3, screenAccessibility2, androidScreen2, lazyDisplay2, appMuter2);
        taskRun9.setPhone$app_release(phoneSide2);
        taskRun9.getPhoneRuntime().watchTarget(phoneSide2, deviceStateWatcher8);
        return androidScreen2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectPhone$lambda$26(TaskRun taskRun) {
        taskRun.setShellDied$app_release(true);
        AgentLoop loop = taskRun.getLoop();
        if (loop != null) {
            loop.cancel();
            return;
        }
        Job job = taskRun.getJob();
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$4, reason: invalid class name */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$4", f = "RunPhoneStage.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShellBinding $conn;
        final /* synthetic */ MutableStateFlow<Boolean> $shellUp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ShellBinding shellBinding, MutableStateFlow<Boolean> mutableStateFlow, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$conn = shellBinding;
            this.$shellUp = mutableStateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$conn, this.$shellUp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final StateFlow<IMikaShell> shell = this.$conn.getShell();
                Flow<Boolean> flow = new Flow<Boolean>() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$4$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = shell.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$4$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$4$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$4$invokeSuspend$$inlined$map$1$2", f = "RunPhoneStage.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                                Boolean boolBoxBoolean = Boxing.boxBoolean(((IMikaShell) obj) != null);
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
                };
                final MutableStateFlow<Boolean> mutableStateFlow = this.$shellUp;
                this.label = 1;
                if (flow.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.RunPhoneStageKt.connectPhone.4.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        mutableStateFlow.setValue(Boxing.boxBoolean(z));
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair connectPhone$lambda$28(AgentDisplay it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(Integer.valueOf(it.getWidth()), Integer.valueOf(it.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String connectPhone$claimKey(String str, Integer num) {
        return num == null ? str : str + LearnRunner.KEY_SINCE + num;
    }

    private static final Function0<Boolean> connectPhone$stillUsed(final TaskRun taskRun, final IMikaShell iMikaShell, final String str, final Integer num) {
        return new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RunPhoneStageKt.connectPhone$stillUsed$lambda$31(taskRun, num, iMikaShell, str));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean connectPhone$stillUsed$lambda$31(TaskRun taskRun, Integer num, IMikaShell iMikaShell, String str) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(num == null ? iMikaShell.displayOfPackage(str) : iMikaShell.displayOfPackageInUser(str, num.intValue())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        return ((Number) objM9749constructorimpl).intValue() >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit connectPhone$lambda$32(TaskRun taskRun, boolean z) {
        taskRun.getRecovery().markClipHeld(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean connectPhone$lambda$33(TaskRun taskRun, IMikaShell iMikaShell, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return taskRun.getService().reservePackage$app_release(pkg, taskRun.getKey(), connectPhone$stillUsed(taskRun, iMikaShell, pkg, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean connectPhone$lambda$34(TaskRun taskRun, IMikaShell iMikaShell, String pkg, int i) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return taskRun.getService().reservePackage$app_release(connectPhone$claimKey(pkg, Integer.valueOf(i)), taskRun.getKey(), connectPhone$stillUsed(taskRun, iMikaShell, pkg, Integer.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean connectPhone$lambda$38(TaskRun taskRun, IMikaShell iMikaShell, String pkg, Integer num) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return taskRun.getService().packageFree$app_release(connectPhone$claimKey(pkg, num), taskRun.getKey(), connectPhone$stillUsed(taskRun, iMikaShell, pkg, num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit connectPhone$lambda$35(TaskRun taskRun, String original, String ours) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(ours, "ours");
        taskRun.getRecovery().saveClip(original, ours);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean connectPhone$lambda$36(TaskRun taskRun) {
        Takeover handoverRef = taskRun.getHandoverRef();
        return handoverRef != null && handoverRef.getHandedOver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TypingPacing connectPhone$lambda$37(AppPacePlan appPacePlan, String str) {
        return OperatingPace.typing$default(appPacePlan.of(str), null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object moveTask(TaskRun taskRun, int i, int i2, Continuation<? super Boolean> continuation) {
        C17131 c17131;
        PhoneSide phone;
        boolean zBooleanValue;
        AgentDisplay current;
        boolean z;
        if (continuation instanceof C17131) {
            c17131 = (C17131) continuation;
            if ((c17131.label & Integer.MIN_VALUE) != 0) {
                c17131.label -= Integer.MIN_VALUE;
            } else {
                c17131 = new C17131(continuation);
            }
        } else {
            c17131 = new C17131(continuation);
        }
        Object objWithContext = c17131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c17131.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            phone = taskRun.getPhone();
            if (phone == null) {
                return Boxing.boxBoolean(false);
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RunPhoneStageKt$moveTask$moved$1 runPhoneStageKt$moveTask$moved$1 = new RunPhoneStageKt$moveTask$moved$1(phone, i, i2, null);
            c17131.L$0 = phone;
            c17131.I$0 = i2;
            c17131.label = 1;
            objWithContext = BuildersKt.withContext(io2, runPhoneStageKt$moveTask$moved$1, c17131);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 == 1) {
                i2 = c17131.I$0;
                phone = (PhoneSide) c17131.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c17131.Z$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            zBooleanValue = z;
            return Boxing.boxBoolean(zBooleanValue);
        }
        zBooleanValue = ((Boolean) objWithContext).booleanValue();
        if (zBooleanValue && (current = phone.getDisplay().getCurrent()) != null && i2 == current.getDisplayId()) {
            AndroidScreen screen = phone.getScreen();
            c17131.L$0 = null;
            c17131.Z$0 = zBooleanValue;
            c17131.label = 2;
            if (screen.awaitContent(c17131) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z = zBooleanValue;
            zBooleanValue = z;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    public static final Object moveBackToAgent(TaskRun taskRun, int i, Continuation<? super Boolean> continuation) {
        LazyDisplay<AgentDisplay> display;
        AgentDisplay current;
        PhoneSide phone = taskRun.getPhone();
        if (phone == null || (display = phone.getDisplay()) == null || (current = display.getCurrent()) == null) {
            return Boxing.boxBoolean(false);
        }
        return moveTask(taskRun, i, current.getDisplayId(), continuation);
    }

    public static final Object assembleGate(final TaskRun taskRun, RunPhone runPhone, Continuation<? super TaskGate> continuation) {
        MutableStateFlow<Boolean> shellUp = runPhone.getShellUp();
        DeviceStateWatcher states = runPhone.getStates();
        Application application = taskRun.getService().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        final MikaApp mikaApp = (MikaApp) application;
        final Function0<Boolean> function0TaskUnlockAuthorization = TaskUnlockPolicyKt.taskUnlockAuthorization(taskRun.getProvenance().getOrigin(), taskRun.getChannelPeer(), new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RunPhoneStageKt.assembleGate$lambda$39(mikaApp));
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RunPhoneStageKt.assembleGate$lambda$40(mikaApp, (ChannelPeer) obj));
            }
        });
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        TaskGate taskGate = new TaskGate(states.getLocked(), shellUp, new RunPhoneStageKt$assembleGate$taskGate$1(states), function0TaskUnlockAuthorization != null ? new RunPhoneStageKt$assembleGate$taskGate$2$1(states, taskRun, booleanRef, mikaApp, function0TaskUnlockAuthorization, null) : null, new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunPhoneStageKt.assembleGate$lambda$42(taskRun, booleanRef);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RunPhoneStageKt.assembleGate$lambda$43(function0TaskUnlockAuthorization));
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunPhoneStageKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunPhoneStageKt.assembleGate$lambda$44(taskRun, (String) obj);
            }
        }, new RunPhoneStageKt$assembleGate$taskGate$6(taskRun, null));
        taskRun.setGate$app_release(taskGate);
        return taskGate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean assembleGate$lambda$39(MikaApp mikaApp) {
        return mikaApp.getDeviceAccess().getSettings().getLocalEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean assembleGate$lambda$40(MikaApp mikaApp, ChannelPeer channelPeer) {
        return mikaApp.getWechat().getStore().canUnlock(channelPeer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean assembleGate$useLocalUnlock(TaskRun taskRun, MikaApp mikaApp) {
        return (taskRun.getProvenance().getOrigin() == RunOrigin.Ui || taskRun.getProvenance().getOrigin() == RunOrigin.Trigger) && mikaApp.getDeviceAccess().getSettings().getLocalEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleGate$lambda$44(TaskRun taskRun, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        TaskRelockOpsKt.notifyUnlockRecoveryNeeded(taskRun.getService(), taskRun.getConversationId(), status);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String assembleGate$lambda$42(TaskRun taskRun, Ref.BooleanRef booleanRef) {
        int i;
        if (taskRun.getProvenance().getOrigin() == RunOrigin.Channel) {
            i = R.string.wechat_unlock_failed;
        } else if (taskRun.getProvenance().getOrigin() == RunOrigin.Ui || booleanRef.element) {
            i = R.string.device_local_unlock_failed;
        } else {
            i = R.string.trigger_unlock_failed;
        }
        return UiTextKt.tr(i, new Object[0]);
    }
}
