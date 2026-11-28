package com.wangzan101.mika.cap.phone.setup;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.cap.phone.shell.ShizukuShellUserService;
import com.wangzan101.mika.core.device.shell.BuiltinShellFailure;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.device.shell.ShizukuPlatformState;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import rikka.shizuku.Shizuku;

/* JADX INFO: compiled from: ShizukuController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 @2\u00020\u0001:\u0003>?@B]\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011B/\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u0010\u0010\u0016J\u0010\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u0019J\u0006\u00101\u001a\u00020 J\u0010\u00102\u001a\u0004\u0018\u000103H\u0086@¢\u0006\u0002\u00104J\u0006\u00105\u001a\u00020\u0019J\u0006\u00106\u001a\u00020\u000bJ\u0006\u00107\u001a\u00020\u000bJ\u0006\u00108\u001a\u00020\u000bJ\u000e\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u0013J\u0017\u0010;\u001a\u00020\u00192\b\u0010:\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0002\b<J\u000e\u0010=\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\u00020,X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/ShizukuController;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "bridge", "Lcom/wangzan101/mika/cap/phone/setup/ShizukuController$Bridge;", HelperHandoff.METHOD_ATTACH, "Lkotlin/Function1;", "Landroid/os/IBinder;", "Lcom/wangzan101/mika/shell/IMikaShell;", "detach", "", "onChanged", "Lkotlin/Function0;", PluginErrors.IO, "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/wangzan101/mika/cap/phone/setup/ShizukuController$Bridge;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineDispatcher;)V", "context", "Landroid/content/Context;", "hub", "Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/phone/shell/HelperHub;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)V", "lock", "started", "", "bindRequested", "bindGeneration", "", "boundShell", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "binderReceivedListener", "Lrikka/shizuku/Shizuku$OnBinderReceivedListener;", "binderDeadListener", "Lrikka/shizuku/Shizuku$OnBinderDeadListener;", "permissionResultListener", "Lrikka/shizuku/Shizuku$OnRequestPermissionResultListener;", "connection", "Landroid/content/ServiceConnection;", "getConnection$app_release", "()Landroid/content/ServiceConnection;", RootControl.KEY_START, "refreshNow", "refresh", "launchHelper", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareStop", "unbindService", "stopHelper", "stopHelperAsync", "openGrantPermissionOrApp", "activityOrContext", "openGrantOrApp", "openGrantOrApp$app_release", "openShizukuApp", "Bridge", "AndroidBridge", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShizukuController {
    public static final int REQUEST_CODE = 1001;
    public static final String SHIZUKU_PACKAGE = "moe.shizuku.privileged.api";
    private static final String TAG = "MikaShizuku";
    private final MutableStateFlow<ShizukuPlatformState> _state;
    private final Function1<IBinder, IMikaShell> attach;
    private long bindGeneration;
    private boolean bindRequested;
    private final Shizuku.OnBinderDeadListener binderDeadListener;
    private final Shizuku.OnBinderReceivedListener binderReceivedListener;
    private IMikaShell boundShell;
    private final Bridge bridge;
    private final ServiceConnection connection;
    private final Function1<IMikaShell, Unit> detach;
    private final CoroutineDispatcher io;
    private final Object lock;
    private final Function0<Unit> onChanged;
    private final Shizuku.OnRequestPermissionResultListener permissionResultListener;
    private final CoroutineScope scope;
    private boolean started;
    private final StateFlow<ShizukuPlatformState> state;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ShizukuController.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H&J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0017H&J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/ShizukuController$Bridge;", "", "isPackageInstalled", "", "pingBinder", "isPreV11", "checkSelfPermission", "", "shouldShowRequestPermissionRationale", "requestPermission", "", "requestCode", "bindUserService", "connection", "Landroid/content/ServiceConnection;", "unbindUserService", "remove", "addBinderReceivedListenerSticky", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lrikka/shizuku/Shizuku$OnBinderReceivedListener;", "addBinderDeadListener", "Lrikka/shizuku/Shizuku$OnBinderDeadListener;", "addRequestPermissionResultListener", "Lrikka/shizuku/Shizuku$OnRequestPermissionResultListener;", "openShizukuApp", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Bridge {
        void addBinderDeadListener(Shizuku.OnBinderDeadListener listener);

        void addBinderReceivedListenerSticky(Shizuku.OnBinderReceivedListener listener);

        void addRequestPermissionResultListener(Shizuku.OnRequestPermissionResultListener listener);

        void bindUserService(ServiceConnection connection);

        int checkSelfPermission();

        boolean isPackageInstalled();

        boolean isPreV11();

        boolean openShizukuApp(Context context);

        boolean pingBinder();

        void requestPermission(int requestCode);

        boolean shouldShowRequestPermissionRationale();

        void unbindUserService(ServiceConnection connection, boolean remove);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShizukuController(CoroutineScope scope, Bridge bridge, Function1<? super IBinder, ? extends IMikaShell> attach, Function1<? super IMikaShell, Unit> detach, Function0<Unit> onChanged, CoroutineDispatcher io2) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(attach, "attach");
        Intrinsics.checkNotNullParameter(detach, "detach");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        Intrinsics.checkNotNullParameter(io2, "io");
        this.scope = scope;
        this.bridge = bridge;
        this.attach = attach;
        this.detach = detach;
        this.onChanged = onChanged;
        this.io = io2;
        this.lock = new Object();
        MutableStateFlow<ShizukuPlatformState> MutableStateFlow = StateFlowKt.MutableStateFlow(ShizukuPlatformState.INSTANCE.getUnavailable());
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.binderReceivedListener = new Shizuku.OnBinderReceivedListener() { // from class: com.wangzan101.mika.cap.phone.setup.ShizukuController$$ExternalSyntheticLambda0
            @Override // rikka.shizuku.Shizuku.OnBinderReceivedListener
            public final void onBinderReceived() {
                ShizukuController.binderReceivedListener$lambda$0(this.f$0);
            }
        };
        this.binderDeadListener = new Shizuku.OnBinderDeadListener() { // from class: com.wangzan101.mika.cap.phone.setup.ShizukuController$$ExternalSyntheticLambda1
            @Override // rikka.shizuku.Shizuku.OnBinderDeadListener
            public final void onBinderDead() {
                ShizukuController.binderDeadListener$lambda$1(this.f$0);
            }
        };
        this.permissionResultListener = new Shizuku.OnRequestPermissionResultListener() { // from class: com.wangzan101.mika.cap.phone.setup.ShizukuController$$ExternalSyntheticLambda2
            @Override // rikka.shizuku.Shizuku.OnRequestPermissionResultListener
            public final void onRequestPermissionResult(int i, int i2) {
                ShizukuController.permissionResultListener$lambda$2(this.f$0, i, i2);
            }
        };
        this.connection = new ServiceConnection() { // from class: com.wangzan101.mika.cap.phone.setup.ShizukuController$connection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder binder) {
                Long lValueOf;
                boolean z = false;
                if (binder == null) {
                    Object obj = this.this$0.lock;
                    ShizukuController shizukuController = this.this$0;
                    synchronized (obj) {
                        shizukuController.bindRequested = false;
                        Unit unit = Unit.INSTANCE;
                    }
                    this.this$0.onChanged.invoke();
                    return;
                }
                Object obj2 = this.this$0.lock;
                ShizukuController shizukuController2 = this.this$0;
                synchronized (obj2) {
                    lValueOf = shizukuController2.bindRequested ? Long.valueOf(shizukuController2.bindGeneration) : null;
                }
                if (lValueOf != null) {
                    IMikaShell iMikaShell = (IMikaShell) this.this$0.attach.invoke(binder);
                    Object obj3 = this.this$0.lock;
                    ShizukuController shizukuController3 = this.this$0;
                    synchronized (obj3) {
                        if (!shizukuController3.bindRequested || shizukuController3.bindGeneration != lValueOf.longValue()) {
                            z = true;
                        } else if (iMikaShell != null) {
                            shizukuController3.boundShell = iMikaShell;
                        } else {
                            shizukuController3.bindRequested = false;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    if (z) {
                        if (iMikaShell != null) {
                            this.this$0.detach.invoke(iMikaShell);
                            return;
                        }
                        return;
                    } else {
                        if (iMikaShell == null) {
                            ShizukuController shizukuController4 = this.this$0;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                ShizukuController$connection$1 shizukuController$connection$1 = this;
                                shizukuController4.bridge.unbindUserService(this, true);
                                Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            this.this$0.onChanged.invoke();
                            return;
                        }
                        return;
                    }
                }
                ShizukuController shizukuController5 = this.this$0;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ShizukuController$connection$1 shizukuController$connection$2 = this;
                    shizukuController5.bridge.unbindUserService(this, true);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                IMikaShell iMikaShell;
                Object obj = this.this$0.lock;
                ShizukuController shizukuController = this.this$0;
                synchronized (obj) {
                    iMikaShell = shizukuController.boundShell;
                    shizukuController.boundShell = null;
                }
                if (iMikaShell != null) {
                    this.this$0.detach.invoke(iMikaShell);
                }
                this.this$0.refresh();
                this.this$0.onChanged.invoke();
            }
        };
    }

    public /* synthetic */ ShizukuController(CoroutineScope coroutineScope, Bridge bridge, Function1 function1, Function1 function2, Function0 function0, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, bridge, function1, function2, function0, (i & 32) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.ShizukuController$1, reason: invalid class name */
    /* JADX INFO: compiled from: ShizukuController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<IBinder, IMikaShell> {
        AnonymousClass1(Object obj) {
            super(1, obj, HelperHub.class, "attachShizuku", "attachShizuku(Landroid/os/IBinder;)Lcom/wangzan101/mika/shell/IMikaShell;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final IMikaShell invoke(IBinder p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((HelperHub) this.receiver).attachShizuku(p0);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShizukuController(Context context, HelperHub hub, CoroutineScope scope, Function0<Unit> onChanged) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(scope, new AndroidBridge(applicationContext), new AnonymousClass1(hub), new AnonymousClass2(hub), onChanged, null, 32, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.ShizukuController$2, reason: invalid class name */
    /* JADX INFO: compiled from: ShizukuController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<IMikaShell, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, HelperHub.class, "detachShizuku", "detachShizuku(Lcom/wangzan101/mika/shell/IMikaShell;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IMikaShell iMikaShell) {
            invoke2(iMikaShell);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(IMikaShell iMikaShell) {
            ((HelperHub) this.receiver).detachShizuku(iMikaShell);
        }
    }

    public final StateFlow<ShizukuPlatformState> getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void binderReceivedListener$lambda$0(ShizukuController shizukuController) {
        shizukuController.refresh();
        shizukuController.onChanged.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void binderDeadListener$lambda$1(ShizukuController shizukuController) {
        shizukuController.refresh();
        shizukuController.onChanged.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void permissionResultListener$lambda$2(ShizukuController shizukuController, int i, int i2) {
        if (i == 1001) {
            shizukuController.refresh();
            shizukuController.onChanged.invoke();
        }
    }

    /* JADX INFO: renamed from: getConnection$app_release, reason: from getter */
    public final ServiceConnection getConnection() {
        return this.connection;
    }

    public static /* synthetic */ void start$default(ShizukuController shizukuController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        shizukuController.start(z);
    }

    public final synchronized void start(boolean refreshNow) {
        Object objM9749constructorimpl;
        if (this.started) {
            return;
        }
        this.started = true;
        if (refreshNow) {
            refresh();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuController shizukuController = this;
            this.bridge.addBinderReceivedListenerSticky(this.binderReceivedListener);
            this.bridge.addBinderDeadListener(this.binderDeadListener);
            this.bridge.addRequestPermissionResultListener(this.permissionResultListener);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ShizukuController shizukuController2 = this;
                Result.m9749constructorimpl(Integer.valueOf(Log.w(TAG, "failed to register Shizuku listeners", thM9752exceptionOrNullimpl)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final ShizukuPlatformState refresh() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        boolean z;
        Object objM9749constructorimpl3;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuController shizukuController = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.bridge.pingBinder()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        boolean z2 = false;
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
        if (zBooleanValue) {
            z = true;
        } else {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ShizukuController shizukuController2 = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boolean.valueOf(this.bridge.isPackageInstalled()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = false;
            }
            if (((Boolean) objM9749constructorimpl2).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        }
        if (zBooleanValue) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                ShizukuController shizukuController3 = this;
                objM9749constructorimpl3 = Result.m9749constructorimpl(Boolean.valueOf(!this.bridge.isPreV11() && this.bridge.checkSelfPermission() == 0));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                objM9749constructorimpl3 = false;
            }
            if (((Boolean) objM9749constructorimpl3).booleanValue()) {
                z2 = true;
            }
        }
        ShizukuPlatformState shizukuPlatformState = new ShizukuPlatformState(z, zBooleanValue, z2);
        this._state.setValue(shizukuPlatformState);
        return shizukuPlatformState;
    }

    public final Object launchHelper(Continuation<? super BuiltinShellFailure> continuation) {
        long j;
        ShizukuPlatformState shizukuPlatformStateRefresh = refresh();
        if (!shizukuPlatformStateRefresh.getReady()) {
            return shizukuPlatformStateRefresh.failure();
        }
        synchronized (this.lock) {
            this.bindRequested = true;
            j = this.bindGeneration + 1;
            this.bindGeneration = j;
        }
        try {
            this.bridge.bindUserService(this.connection);
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Boxing.boxInt(Log.w(TAG, "Shizuku bindUserService failed", e2)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            synchronized (this.lock) {
                if (this.bindGeneration == j) {
                    this.bindRequested = false;
                }
                Unit unit = Unit.INSTANCE;
                ShizukuPlatformState shizukuPlatformStateRefresh2 = refresh();
                if (shizukuPlatformStateRefresh2.getRunning()) {
                    return !shizukuPlatformStateRefresh2.getPermissionGranted() ? BuiltinShellFailure.ShizukuPermissionNeeded : BuiltinShellFailure.ShizukuBindFailed;
                }
                return BuiltinShellFailure.ShizukuNotRunning;
            }
        }
    }

    public final boolean prepareStop() {
        Pair pair;
        synchronized (this.lock) {
            boolean z = this.bindRequested || this.boundShell != null;
            this.bindRequested = false;
            if (z) {
                this.bindGeneration++;
            }
            IMikaShell iMikaShell = this.boundShell;
            this.boundShell = null;
            pair = TuplesKt.to(iMikaShell, Boolean.valueOf(z));
        }
        IMikaShell iMikaShell2 = (IMikaShell) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        if (iMikaShell2 != null) {
            this.detach.invoke(iMikaShell2);
        }
        return zBooleanValue;
    }

    public final void unbindService() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuController shizukuController = this;
            this.bridge.unbindUserService(this.connection, true);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void stopHelper() {
        if (prepareStop()) {
            unbindService();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.ShizukuController$stopHelperAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ShizukuController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.ShizukuController$stopHelperAsync$1", f = "ShizukuController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09831(Continuation<? super C09831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShizukuController.this.new C09831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ShizukuController.this.unbindService();
            return Unit.INSTANCE;
        }
    }

    public final void stopHelperAsync() {
        if (prepareStop()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, this.io, null, new C09831(null), 2, null);
        }
    }

    public final boolean openGrantPermissionOrApp(Context activityOrContext) {
        Intrinsics.checkNotNullParameter(activityOrContext, "activityOrContext");
        return openGrantOrApp$app_release(activityOrContext);
    }

    public final boolean openGrantOrApp$app_release(Context activityOrContext) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        ShizukuPlatformState shizukuPlatformStateRefresh = refresh();
        if (shizukuPlatformStateRefresh.getRunning() && !shizukuPlatformStateRefresh.getPermissionGranted()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ShizukuController shizukuController = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.bridge.shouldShowRequestPermissionRationale()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            if (!((Boolean) objM9749constructorimpl).booleanValue()) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ShizukuController shizukuController2 = this;
                    this.bridge.requestPermission(1001);
                    objM9749constructorimpl2 = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m9756isSuccessimpl(objM9749constructorimpl2)) {
                    return true;
                }
            }
        }
        return this.bridge.openShizukuApp(activityOrContext);
    }

    public final boolean openShizukuApp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.bridge.openShizukuApp(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ShizukuController.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\rH\u0016J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/ShizukuController$AndroidBridge;", "Lcom/wangzan101/mika/cap/phone/setup/ShizukuController$Bridge;", KnowledgeIndex.APP, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "userServiceArgs", "Lrikka/shizuku/Shizuku$UserServiceArgs;", "getUserServiceArgs", "()Lrikka/shizuku/Shizuku$UserServiceArgs;", "userServiceArgs$delegate", "Lkotlin/Lazy;", "isPackageInstalled", "", "pingBinder", "isPreV11", "checkSelfPermission", "", "shouldShowRequestPermissionRationale", "requestPermission", "", "requestCode", "bindUserService", "connection", "Landroid/content/ServiceConnection;", "unbindUserService", "remove", "addBinderReceivedListenerSticky", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lrikka/shizuku/Shizuku$OnBinderReceivedListener;", "addBinderDeadListener", "Lrikka/shizuku/Shizuku$OnBinderDeadListener;", "addRequestPermissionResultListener", "Lrikka/shizuku/Shizuku$OnRequestPermissionResultListener;", "openShizukuApp", "context", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class AndroidBridge implements Bridge {
        private final Context app;

        /* JADX INFO: renamed from: userServiceArgs$delegate, reason: from kotlin metadata */
        private final Lazy userServiceArgs;

        public AndroidBridge(Context app) {
            Intrinsics.checkNotNullParameter(app, "app");
            this.app = app;
            this.userServiceArgs = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.ShizukuController$AndroidBridge$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShizukuController.AndroidBridge.userServiceArgs_delegate$lambda$0(this.f$0);
                }
            });
        }

        private final Shizuku.UserServiceArgs getUserServiceArgs() {
            Object value = this.userServiceArgs.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Shizuku.UserServiceArgs) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Shizuku.UserServiceArgs userServiceArgs_delegate$lambda$0(AndroidBridge androidBridge) {
            return new Shizuku.UserServiceArgs(new ComponentName(androidBridge.app.getPackageName(), ShizukuShellUserService.class.getName())).daemon(false).processNameSuffix("shizuku").version(52);
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public boolean isPackageInstalled() {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidBridge androidBridge = this;
                if (Build.VERSION.SDK_INT >= 33) {
                    this.app.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", PackageManager.PackageInfoFlags.of(0L));
                } else {
                    this.app.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", 0);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public boolean pingBinder() {
            return Shizuku.pingBinder();
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public boolean isPreV11() {
            return Shizuku.isPreV11();
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public int checkSelfPermission() {
            return Shizuku.checkSelfPermission();
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public boolean shouldShowRequestPermissionRationale() {
            return Shizuku.shouldShowRequestPermissionRationale();
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public void requestPermission(int requestCode) {
            Shizuku.requestPermission(requestCode);
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public void bindUserService(ServiceConnection connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Shizuku.bindUserService(getUserServiceArgs(), connection);
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public void unbindUserService(ServiceConnection connection, boolean remove) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Shizuku.unbindUserService(getUserServiceArgs(), connection, remove);
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public void addBinderReceivedListenerSticky(Shizuku.OnBinderReceivedListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Shizuku.addBinderReceivedListenerSticky(listener);
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public void addBinderDeadListener(Shizuku.OnBinderDeadListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Shizuku.addBinderDeadListener(listener);
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public void addRequestPermissionResultListener(Shizuku.OnRequestPermissionResultListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Shizuku.addRequestPermissionResultListener(listener);
        }

        @Override // com.wangzan101.mika.cap.phone.setup.ShizukuController.Bridge
        public boolean openShizukuApp(Context context) {
            Intent launchIntentForPackage;
            Object objM9749constructorimpl;
            if (context == null || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("moe.shizuku.privileged.api")) == null) {
                return false;
            }
            launchIntentForPackage.addFlags(268435456);
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidBridge androidBridge = this;
                context.startActivity(launchIntentForPackage);
                objM9749constructorimpl = Result.m9749constructorimpl(true);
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
}
