package com.wangzan101.mika.settings;

import android.app.AppOpsManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.UserManager;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.a11y.MikaAccessibilityService;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.setup.BuiltinShellManager;
import com.wangzan101.mika.cap.phone.setup.DeveloperSettings;
import com.wangzan101.mika.cap.phone.setup.PairingNotifier;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.setup.ShizukuController;
import com.wangzan101.mika.core.device.shell.BuiltinShellControl;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.PairingChannelHealth;
import com.wangzan101.mika.core.device.shell.ShellTransport;
import com.wangzan101.mika.core.device.shell.ShizukuPlatformState;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SystemStatusMonitor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\b\u0010\u001c\u001a\u00020\u000eH\u0002J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006("}, d2 = {"Lcom/wangzan101/mika/settings/SystemStatusMonitor;", "", "context", "Landroid/content/Context;", "shell", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "_status", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/SystemStatus;", NotificationCompat.CATEGORY_STATUS, "Lkotlinx/coroutines/flow/StateFlow;", "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "a11ySetting", "com/wangzan101/mika/settings/SystemStatusMonitor$a11ySetting$1", "Lcom/wangzan101/mika/settings/SystemStatusMonitor$a11ySetting$1;", RootControl.KEY_START, "", "stop", "refresh", "read", "channelImportance", "", "id", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "channelLowered", "", "restrictedSettings", "accessibilityState", "Lcom/wangzan101/mika/settings/AccessibilityState;", "userLocked", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemStatusMonitor {
    public static final int $stable = 8;
    private final MutableStateFlow<SystemStatus> _status;
    private final SystemStatusMonitor$a11ySetting$1 a11ySetting;
    private final Context app;
    private final Handler main;
    private CoroutineScope scope;
    private final BuiltinShellControl shell;
    private final StateFlow<SystemStatus> status;

    /* JADX WARN: Type inference failed for: r3v5, types: [com.wangzan101.mika.settings.SystemStatusMonitor$a11ySetting$1] */
    public SystemStatusMonitor(Context context, BuiltinShellControl shell) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shell, "shell");
        this.shell = shell;
        this.app = context.getApplicationContext();
        final Handler handler = new Handler(Looper.getMainLooper());
        this.main = handler;
        MutableStateFlow<SystemStatus> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this._status = MutableStateFlow;
        this.status = FlowKt.asStateFlow(MutableStateFlow);
        this.a11ySetting = new ContentObserver(handler) { // from class: com.wangzan101.mika.settings.SystemStatusMonitor$a11ySetting$1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                this.this$0.refresh();
            }
        };
    }

    public final StateFlow<SystemStatus> getStatus() {
        return this.status;
    }

    public final void start() {
        if (this.scope != null) {
            return;
        }
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.scope = CoroutineScope;
        this.app.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("enabled_accessibility_services"), false, this.a11ySetting);
        FlowKt.launchIn(FlowKt.onEach(ScreenAccessibility.INSTANCE.getInstance(), new AnonymousClass1(null)), CoroutineScope);
        this.app.getContentResolver().registerContentObserver(DeveloperSettings.INSTANCE.getDeveloperOptionsUri(), false, this.a11ySetting);
        this.app.getContentResolver().registerContentObserver(DeveloperSettings.INSTANCE.getWirelessDebuggingUri(), false, this.a11ySetting);
        this.app.getContentResolver().registerContentObserver(DeveloperSettings.INSTANCE.getUsbDebuggingUri(), false, this.a11ySetting);
        FlowKt.launchIn(FlowKt.onEach(this.shell.getStatus(), new AnonymousClass2(null)), CoroutineScope);
        PhoneServices.Companion companion = PhoneServices.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        BuiltinShellManager shellManager = companion.of(app).getShellManager();
        FlowKt.launchIn(FlowKt.onEach(shellManager.getShizuku().getState(), new AnonymousClass3(null)), CoroutineScope);
        FlowKt.launchIn(FlowKt.onEach(shellManager.getTransport(), new AnonymousClass4(null)), CoroutineScope);
        refresh();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.SystemStatusMonitor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemStatusMonitor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.SystemStatusMonitor$start$1", f = "SystemStatusMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ScreenAccessibility, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SystemStatusMonitor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ScreenAccessibility screenAccessibility, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(screenAccessibility, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusMonitor.this.refresh();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.SystemStatusMonitor$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: SystemStatusMonitor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.SystemStatusMonitor$start$2", f = "SystemStatusMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<BuiltinShellStatus, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SystemStatusMonitor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BuiltinShellStatus builtinShellStatus, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(builtinShellStatus, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusMonitor.this._status.setValue(SystemStatusMonitor.this.read());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.SystemStatusMonitor$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: SystemStatusMonitor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.SystemStatusMonitor$start$3", f = "SystemStatusMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<ShizukuPlatformState, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SystemStatusMonitor.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ShizukuPlatformState shizukuPlatformState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(shizukuPlatformState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusMonitor.this._status.setValue(SystemStatusMonitor.this.read());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.SystemStatusMonitor$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: SystemStatusMonitor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/device/shell/ShellTransport;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.SystemStatusMonitor$start$4", f = "SystemStatusMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<ShellTransport, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SystemStatusMonitor.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ShellTransport shellTransport, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(shellTransport, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusMonitor.this._status.setValue(SystemStatusMonitor.this.read());
            return Unit.INSTANCE;
        }
    }

    public final void stop() {
        CoroutineScope coroutineScope = this.scope;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.scope = null;
        this.app.getContentResolver().unregisterContentObserver(this.a11ySetting);
    }

    public final void refresh() {
        PhoneServices phone;
        BuiltinShellManager shellManager;
        Object obj = this.app;
        PhoneServices.Owner owner = obj instanceof PhoneServices.Owner ? (PhoneServices.Owner) obj : null;
        if (owner != null && (phone = owner.getPhone()) != null && (shellManager = phone.getShellManager()) != null) {
            shellManager.refreshShizukuAsync();
        }
        this._status.setValue(read());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SystemStatus read() {
        ShizukuPlatformState unavailable;
        PhoneServices phone;
        BuiltinShellManager shellManager;
        ShizukuController shizuku;
        StateFlow<ShizukuPlatformState> state;
        Object obj = this.app;
        PhoneServices.Owner owner = obj instanceof PhoneServices.Owner ? (PhoneServices.Owner) obj : null;
        if (owner == null || (phone = owner.getPhone()) == null || (shellManager = phone.getShellManager()) == null || (shizuku = shellManager.getShizuku()) == null || (state = shizuku.getState()) == null || (unavailable = state.getValue()) == null) {
            unavailable = ShizukuPlatformState.INSTANCE.getUnavailable();
        }
        ShizukuPlatformState shizukuPlatformState = unavailable;
        int i = Build.VERSION.SDK_INT;
        BuiltinShellStatus value = this.shell.getStatus().getValue();
        AccessibilityState accessibilityState = accessibilityState();
        boolean zUserLocked = userLocked();
        boolean zAreNotificationsEnabled = ((NotificationManager) this.app.getSystemService(NotificationManager.class)).areNotificationsEnabled();
        boolean zChannelLowered = channelLowered(TaskService.CHANNEL_ATTENTION);
        boolean zChannelLowered2 = channelLowered(TaskService.CHANNEL_RESULT);
        PairingNotifier pairingNotifier = PairingNotifier.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        PairingChannelHealth health = pairingNotifier.ensureChannel(app).getHealth();
        Integer numChannelImportance = channelImportance(TaskService.CHANNEL_ATTENTION);
        Integer numChannelImportance2 = channelImportance(TaskService.CHANNEL_RESULT);
        Integer numChannelImportance3 = channelImportance(TaskService.CHANNEL_PROGRESS);
        DeveloperSettings developerSettings = DeveloperSettings.INSTANCE;
        ContentResolver contentResolver = this.app.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        boolean zDeveloperOptions = developerSettings.developerOptions(contentResolver);
        DeveloperSettings developerSettings2 = DeveloperSettings.INSTANCE;
        ContentResolver contentResolver2 = this.app.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver2, "getContentResolver(...)");
        boolean zWirelessDebugging = developerSettings2.wirelessDebugging(contentResolver2);
        DeveloperSettings developerSettings3 = DeveloperSettings.INSTANCE;
        ContentResolver contentResolver3 = this.app.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver3, "getContentResolver(...)");
        boolean zWirelessDebuggingMissing = developerSettings3.wirelessDebuggingMissing(contentResolver3);
        DeveloperSettings developerSettings4 = DeveloperSettings.INSTANCE;
        PackageManager packageManager = this.app.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        boolean zDeveloperOptionsPageMissing = developerSettings4.developerOptionsPageMissing(packageManager);
        DeveloperSettings developerSettings5 = DeveloperSettings.INSTANCE;
        ContentResolver contentResolver4 = this.app.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver4, "getContentResolver(...)");
        return new SystemStatus(i, value, accessibilityState, zAreNotificationsEnabled, zChannelLowered, zChannelLowered2, health, numChannelImportance, numChannelImportance2, numChannelImportance3, zDeveloperOptions, zWirelessDebugging, zWirelessDebuggingMissing, zDeveloperOptionsPageMissing, developerSettings5.usbDebugging(contentResolver4), this.shell.getRootStart(), restrictedSettings(), this.shell.getRestart(), zUserLocked, this.shell.getTransport(), shizukuPlatformState, Boolean.valueOf(this.shell.getPaired()), this.shell.getShizukuStart());
    }

    private final Integer channelImportance(String id) {
        NotificationChannel notificationChannel = ((NotificationManager) this.app.getSystemService(NotificationManager.class)).getNotificationChannel(id);
        if (notificationChannel != null) {
            return Integer.valueOf(notificationChannel.getImportance());
        }
        return null;
    }

    private final boolean channelLowered(String id) {
        NotificationChannel notificationChannel = ((NotificationManager) this.app.getSystemService(NotificationManager.class)).getNotificationChannel(id);
        return notificationChannel != null && notificationChannel.getImportance() < 4;
    }

    private final boolean restrictedSettings() {
        Object objM9749constructorimpl;
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SystemStatusMonitor systemStatusMonitor = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(((AppOpsManager) this.app.getSystemService(AppOpsManager.class)).unsafeCheckOpNoThrow("android:access_restricted_settings", Process.myUid(), this.app.getPackageName())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Integer num = (Integer) objM9749constructorimpl;
        return num == null || num.intValue() != 0;
    }

    private final AccessibilityState accessibilityState() {
        if (ScreenAccessibility.INSTANCE.getInstance().getValue() != null) {
            return AccessibilityState.On;
        }
        String string = Settings.Secure.getString(this.app.getContentResolver(), "enabled_accessibility_services");
        if (string == null) {
            string = "";
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(StringsKt.trim((CharSequence) it.next()).toString());
            if (componentNameUnflattenFromString != null) {
                arrayList.add(componentNameUnflattenFromString);
            }
        }
        return arrayList.contains(new ComponentName(this.app, (Class<?>) MikaAccessibilityService.class)) ? AccessibilityState.EnabledNotRunning : AccessibilityState.Off;
    }

    private final boolean userLocked() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            SystemStatusMonitor systemStatusMonitor = this;
            UserManager userManager = (UserManager) this.app.getSystemService(UserManager.class);
            objM9749constructorimpl = Result.m9749constructorimpl(userManager != null ? Boolean.valueOf(userManager.isUserUnlocked()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Intrinsics.areEqual(Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl, (Object) false);
    }
}
