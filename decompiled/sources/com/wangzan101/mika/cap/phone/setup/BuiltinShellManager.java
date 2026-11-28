package com.wangzan101.mika.cap.phone.setup;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.cap.phone.shell.adb.AndroidAdb;
import com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder;
import com.wangzan101.mika.core.device.adb.AdbConnectPort;
import com.wangzan101.mika.core.device.adb.AdbConnection;
import com.wangzan101.mika.core.device.adb.AdbPairing;
import com.wangzan101.mika.core.device.adb.AdbServiceTypes;
import com.wangzan101.mika.core.device.adb.AdbTls;
import com.wangzan101.mika.core.device.adb.ConnectCandidates;
import com.wangzan101.mika.core.device.adb.LocalPortScan;
import com.wangzan101.mika.core.device.adb.NioPortScanner;
import com.wangzan101.mika.core.device.adb.PortCache;
import com.wangzan101.mika.core.device.shell.BuiltinShellEngine;
import com.wangzan101.mika.core.device.shell.BuiltinShellFailure;
import com.wangzan101.mika.core.device.shell.BuiltinShellPlatform;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.device.shell.PermissionCommands;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.RootStart;
import com.wangzan101.mika.core.device.shell.ShellCommandRunner;
import com.wangzan101.mika.core.device.shell.ShellTransport;
import com.wangzan101.mika.core.device.shell.ShizukuPlatformState;
import com.wangzan101.mika.core.device.shell.SuAnswer;
import com.wangzan101.mika.core.device.shell.SuProbe;
import com.wangzan101.mika.core.device.shell.WirelessDebuggingAutoOn;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.TaskService;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 O2\u00020\u0001:\u0002NOB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010D\u001a\u00020EJ\u0006\u0010F\u001a\u00020GJ\u0006\u0010H\u001a\u00020EJ\u0016\u0010I\u001a\u00020E2\u0006\u0010J\u001a\u00020KH\u0086@¢\u0006\u0002\u0010LJ\u0006\u0010M\u001a\u00020ER\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \f*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\"\u0010+\u001a\u0004\u0018\u00010*2\b\u0010)\u001a\u0004\u0018\u00010*@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\"\u0010/\u001a\u0004\u0018\u00010.2\b\u0010)\u001a\u0004\u0018\u00010.@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001b\u00102\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b4\u00105R\u001b\u00107\u001a\u0002088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b9\u0010:R\u0011\u0010<\u001a\u00020=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010@\u001a\u00020A¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C¨\u0006P"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellManager;", "", "context", "Landroid/content/Context;", "hub", "Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "consent", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/phone/shell/HelperHub;Lkotlin/jvm/functions/Function0;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "started", "", "_scanningPorts", "Lkotlinx/coroutines/flow/MutableStateFlow;", "scanningPorts", "Lkotlinx/coroutines/flow/StateFlow;", "getScanningPorts", "()Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "root", "Lcom/wangzan101/mika/cap/phone/setup/RootControl;", "getRoot", "()Lcom/wangzan101/mika/cap/phone/setup/RootControl;", "shizuku", "Lcom/wangzan101/mika/cap/phone/setup/ShizukuController;", "getShizuku", "()Lcom/wangzan101/mika/cap/phone/setup/ShizukuController;", "_transport", "Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "transport", "getTransport", "platform", "Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellManager$AndroidPlatform;", "getPlatform", "()Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellManager$AndroidPlatform;", "platform$delegate", "Lkotlin/Lazy;", "value", "Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;", "lastConnectCandidates", "getLastConnectCandidates", "()Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;", "", "lastHelperLaunchStage", "getLastHelperLaunchStage", "()Ljava/lang/String;", "wirelessAutoOn", "Lcom/wangzan101/mika/core/device/shell/WirelessDebuggingAutoOn;", "getWirelessAutoOn", "()Lcom/wangzan101/mika/core/device/shell/WirelessDebuggingAutoOn;", "wirelessAutoOn$delegate", "engine", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellEngine;", "getEngine", "()Lcom/wangzan101/mika/core/device/shell/BuiltinShellEngine;", "engine$delegate", "commandRunner", "Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;", "getCommandRunner", "()Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;", "usbScript", "Lcom/wangzan101/mika/cap/phone/setup/UsbStartScript;", "getUsbScript", "()Lcom/wangzan101/mika/cap/phone/setup/UsbStartScript;", "need", "", "refreshShizuku", "Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", "refreshShizukuAsync", "connectWithPort", "port", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_START, "AndroidPlatform", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellManager {
    private static final long HANDOFF_WAIT_MS = 15000;
    private static final String KEY_TRANSPORT = "transport";
    private static final String LOCALHOST = "127.0.0.1";
    public static final int MIN_SDK = 31;
    private static final String PAIRING_TAG = "MikaPairing";
    private static final String PORT_RANGE_FILE = "/proc/sys/net/ipv4/ip_local_port_range";
    private static final String PREFS = "builtin_shell";
    private static final long ROOT_ASK_MS = 45000;
    private static final long SHIZUKU_COMMAND_WAIT_MS = 5000;
    private static final String TLS_PORT_PROPERTY = "service.adb.tls.port";
    private final MutableStateFlow<Boolean> _scanningPorts;
    private final MutableStateFlow<ShellTransport> _transport;
    private final Context app;
    private final ShellCommandRunner commandRunner;
    private final Function0<RecoveryConsent> consent;

    /* JADX INFO: renamed from: engine$delegate, reason: from kotlin metadata */
    private final Lazy engine;
    private final HelperHub hub;
    private volatile ConnectCandidates lastConnectCandidates;
    private volatile String lastHelperLaunchStage;

    /* JADX INFO: renamed from: platform$delegate, reason: from kotlin metadata */
    private final Lazy platform;
    private final RootControl root;
    private final StateFlow<Boolean> scanningPorts;
    private final CoroutineScope scope;
    private final ShizukuController shizuku;
    private boolean started;
    private final StateFlow<ShellTransport> transport;
    private final UsbStartScript usbScript;

    /* JADX INFO: renamed from: wirelessAutoOn$delegate, reason: from kotlin metadata */
    private final Lazy wirelessAutoOn;
    public static final int $stable = 8;

    public BuiltinShellManager(Context context, HelperHub hub, Function0<RecoveryConsent> consent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(consent, "consent");
        this.hub = hub;
        this.consent = consent;
        Context app = context.getApplicationContext();
        this.app = app;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._scanningPorts = MutableStateFlow;
        this.scanningPorts = FlowKt.asStateFlow(MutableStateFlow);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.scope = CoroutineScope;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.root = new RootControl(app, CoroutineScope, new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.root$lambda$0(this.f$0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.shizuku = new ShizukuController(app, hub, CoroutineScope, new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.shizuku$lambda$1(this.f$0);
            }
        });
        MutableStateFlow<ShellTransport> MutableStateFlow2 = StateFlowKt.MutableStateFlow(ShellTransport.INSTANCE.parse(app.getSharedPreferences(PREFS, 0).getString("transport", null)));
        this._transport = MutableStateFlow2;
        this.transport = FlowKt.asStateFlow(MutableStateFlow2);
        this.platform = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.platform_delegate$lambda$6(this.f$0);
            }
        });
        this.wirelessAutoOn = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.wirelessAutoOn_delegate$lambda$10(this.f$0);
            }
        });
        this.engine = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.engine_delegate$lambda$11(this.f$0);
            }
        });
        this.commandRunner = new ShellCommandRunner() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$commandRunner$1

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$commandRunner$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: BuiltinShellManager.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$commandRunner$1$1", f = "BuiltinShellManager.kt", i = {}, l = {129, 137}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
                final /* synthetic */ String $command;
                int label;
                final /* synthetic */ BuiltinShellManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(BuiltinShellManager builtinShellManager, String str, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = builtinShellManager;
                    this.$command = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$command, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws IOException, RemoteException {
                    Closeable closeable;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.this$0.hub.getShell().getValue() == null && this.this$0.getEngine().getShizukuStart()) {
                            this.this$0.getEngine().need();
                            this.label = 1;
                            if (TimeoutKt.withTimeoutOrNull(5000L, new C01651(this.this$0, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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
                        closeable = (Closeable) obj;
                        try {
                            String text = ((AdbConnection) closeable).exec(this.$command).readText();
                            CloseableKt.closeFinally(closeable, null);
                            return text;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(closeable, th);
                                throw th2;
                            }
                        }
                    }
                    IMikaShell value = this.this$0.hub.getShell().getValue();
                    if (value != null) {
                        Bundle bundleRunCommand = value.runCommand(this.$command);
                        String string = bundleRunCommand != null ? bundleRunCommand.getString("output") : null;
                        return string == null ? "" : string;
                    }
                    if (this.this$0.getEngine().getTransport() != ShellTransport.Shizuku) {
                        this.label = 2;
                        obj = BuiltinShellManager.AndroidPlatform.connect$default(this.this$0.getPlatform(), null, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        closeable = (Closeable) obj;
                        String text2 = ((AdbConnection) closeable).exec(this.$command).readText();
                        CloseableKt.closeFinally(closeable, null);
                        return text2;
                    }
                    throw new IOException("Shizuku helper is not running");
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$commandRunner$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: BuiltinShellManager.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/shell/IMikaShell;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$commandRunner$1$1$1", f = "BuiltinShellManager.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
                static final class C01651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMikaShell>, Object> {
                    int label;
                    final /* synthetic */ BuiltinShellManager this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C01651(BuiltinShellManager builtinShellManager, Continuation<? super C01651> continuation) {
                        super(2, continuation);
                        this.this$0 = builtinShellManager;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C01651(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMikaShell> continuation) {
                        return ((C01651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$commandRunner$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: BuiltinShellManager.kt */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/shell/IMikaShell;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$commandRunner$1$1$1$1", f = "BuiltinShellManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C01661 extends SuspendLambda implements Function2<IMikaShell, Continuation<? super Boolean>, Object> {
                        /* synthetic */ Object L$0;
                        int label;

                        C01661(Continuation<? super C01661> continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C01661 c01661 = new C01661(continuation);
                            c01661.L$0 = obj;
                            return c01661;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(IMikaShell iMikaShell, Continuation<? super Boolean> continuation) {
                            return ((C01661) create(iMikaShell, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Boxing.boxBoolean(((IMikaShell) this.L$0) != null);
                        }
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            obj = FlowKt.first(this.this$0.hub.getShell(), new C01661(null), this);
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
                }
            }

            @Override // com.wangzan101.mika.core.device.shell.ShellCommandRunner
            public final Object exec(String str, Continuation<? super String> continuation) {
                return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, str, null), continuation);
            }
        };
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.usbScript = new UsbStartScript(app, hub);
    }

    public final StateFlow<Boolean> getScanningPorts() {
        return this.scanningPorts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit root$lambda$0(BuiltinShellManager builtinShellManager) {
        builtinShellManager.getEngine().rootChanged();
        return Unit.INSTANCE;
    }

    public final RootControl getRoot() {
        return this.root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shizuku$lambda$1(BuiltinShellManager builtinShellManager) {
        builtinShellManager.getEngine().shizukuChanged();
        return Unit.INSTANCE;
    }

    public final ShizukuController getShizuku() {
        return this.shizuku;
    }

    public final StateFlow<ShellTransport> getTransport() {
        return this.transport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AndroidPlatform getPlatform() {
        return (AndroidPlatform) this.platform.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidPlatform platform_delegate$lambda$6(final BuiltinShellManager builtinShellManager) {
        Context app = builtinShellManager.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new AndroidPlatform(app, builtinShellManager.hub, builtinShellManager.root, builtinShellManager.shizuku, builtinShellManager.scope, new Function1() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellManager.platform_delegate$lambda$6$lambda$2(this.f$0, (ShellTransport) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellManager.platform_delegate$lambda$6$lambda$3(this.f$0, (ConnectCandidates) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellManager.platform_delegate$lambda$6$lambda$4(this.f$0, ((Boolean) obj).booleanValue());
            }
        }, new Function1() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellManager.platform_delegate$lambda$6$lambda$5(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platform_delegate$lambda$6$lambda$2(BuiltinShellManager builtinShellManager, ShellTransport it) {
        Intrinsics.checkNotNullParameter(it, "it");
        builtinShellManager._transport.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platform_delegate$lambda$6$lambda$3(BuiltinShellManager builtinShellManager, ConnectCandidates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        builtinShellManager.lastConnectCandidates = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platform_delegate$lambda$6$lambda$4(BuiltinShellManager builtinShellManager, boolean z) {
        builtinShellManager._scanningPorts.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platform_delegate$lambda$6$lambda$5(BuiltinShellManager builtinShellManager, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        builtinShellManager.lastHelperLaunchStage = it;
        return Unit.INSTANCE;
    }

    public final ConnectCandidates getLastConnectCandidates() {
        return this.lastConnectCandidates;
    }

    public final String getLastHelperLaunchStage() {
        return this.lastHelperLaunchStage;
    }

    public final WirelessDebuggingAutoOn getWirelessAutoOn() {
        return (WirelessDebuggingAutoOn) this.wirelessAutoOn.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WirelessDebuggingAutoOn wirelessAutoOn_delegate$lambda$10(final BuiltinShellManager builtinShellManager) {
        return new WirelessDebuggingAutoOn(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellManager.wirelessAutoOn_delegate$lambda$10$lambda$7(this.f$0));
            }
        }, new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellManager.wirelessAutoOn_delegate$lambda$10$lambda$8(this.f$0));
            }
        }, new BuiltinShellManager$wirelessAutoOn$2$3(builtinShellManager.getPlatform()), new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellManager.wirelessAutoOn_delegate$lambda$10$lambda$9(this.f$0));
            }
        }, null, 0L, 0L, 112, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wirelessAutoOn_delegate$lambda$10$lambda$7(BuiltinShellManager builtinShellManager) {
        return builtinShellManager.consent.invoke().wants(RecoveryCapability.AutoWirelessDebugging);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wirelessAutoOn_delegate$lambda$10$lambda$8(BuiltinShellManager builtinShellManager) {
        return builtinShellManager.app.checkSelfPermission(PermissionCommands.WRITE_SECURE_SETTINGS) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wirelessAutoOn_delegate$lambda$10$lambda$9(BuiltinShellManager builtinShellManager) {
        DeveloperSettings developerSettings = DeveloperSettings.INSTANCE;
        ContentResolver contentResolver = builtinShellManager.app.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return developerSettings.turnOnWirelessDebugging(contentResolver);
    }

    public final BuiltinShellEngine getEngine() {
        return (BuiltinShellEngine) this.engine.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BuiltinShellEngine engine_delegate$lambda$11(BuiltinShellManager builtinShellManager) {
        return new BuiltinShellEngine(builtinShellManager.getPlatform(), builtinShellManager.hub.getShell(), builtinShellManager.scope, Dispatchers.getIO(), null, 0L, 0L, 0L, 0L, builtinShellManager.getWirelessAutoOn(), 496, null);
    }

    public final ShellCommandRunner getCommandRunner() {
        return this.commandRunner;
    }

    public final UsbStartScript getUsbScript() {
        return this.usbScript;
    }

    public final void need() {
        getEngine().need();
        this.usbScript.refresh();
    }

    public final ShizukuPlatformState refreshShizuku() {
        ShizukuPlatformState value = this.shizuku.getState().getValue();
        ShizukuPlatformState shizukuPlatformStateRefresh = this.shizuku.refresh();
        if (!Intrinsics.areEqual(shizukuPlatformStateRefresh, value)) {
            getEngine().shizukuChanged();
        }
        return shizukuPlatformStateRefresh;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$refreshShizukuAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$refreshShizukuAsync$1", f = "BuiltinShellManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuiltinShellManager.this.refreshShizuku();
            return Unit.INSTANCE;
        }
    }

    public final void refreshShizukuAsync() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final Object connectWithPort(int i, Continuation<? super Unit> continuation) {
        getPlatform().getManualPort().set(Boxing.boxInt(i));
        Object objRetry = getEngine().retry(continuation);
        return objRetry == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRetry : Unit.INSTANCE;
    }

    public final synchronized void start() {
        if (!this.started && Build.VERSION.SDK_INT >= 31) {
            this.started = true;
            this.usbScript.start();
            this.root.refresh();
            refreshShizukuAsync();
            final BuiltinShellEngine engine = getEngine();
            this.app.getContentResolver().registerContentObserver(DeveloperSettings.INSTANCE.getWirelessDebuggingUri(), false, new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager.start.1
                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange) {
                    engine.wirelessDebuggingChanged();
                }
            });
            try {
                Result.Companion companion = Result.INSTANCE;
                BuiltinShellManager builtinShellManager = this;
                ((ConnectivityManager) this.app.getSystemService(ConnectivityManager.class)).registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).removeCapability(12).build(), new ConnectivityManager.NetworkCallback() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$start$2$1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        engine.wifiAvailable();
                    }
                });
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            engine.start();
            this.shizuku.start(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BuiltinShellManager.kt */
    @Metadata(d1 = {"\u0000\u00ad\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006*\u0001%\b\u0002\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010'\u001a\u00020\u0013H\u0016J\u0010\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020*H\u0016J\u0012\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020\u0013H\u0016J\b\u0010/\u001a\u00020\u000eH\u0016J\u0010\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000eH\u0016J\b\u00101\u001a\u000202H\u0016J\u0010\u00103\u001a\u0004\u0018\u000104H\u0096@¢\u0006\u0002\u00105J\u0010\u00106\u001a\u0004\u0018\u00010-H\u0096@¢\u0006\u0002\u00105J\b\u00107\u001a\u00020\u0013H\u0016J\u0010\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u0013H\u0016J\u000f\u0010:\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020\u0013H\u0016J\u0018\u0010=\u001a\u0004\u0018\u00010\u001a2\u0006\u0010>\u001a\u00020?H\u0096@¢\u0006\u0002\u0010@J\u0018\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u0015H\u0016J\u000e\u0010D\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u00105J\u0018\u0010E\u001a\u00020F2\b\b\u0002\u0010G\u001a\u00020HH\u0086@¢\u0006\u0002\u0010IJ\u000e\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00150KH\u0002J\n\u0010L\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010M\u001a\u00020\u000fH\u0016J\b\u0010N\u001a\u00020\u000fH\u0016J\u000f\u0010O\u001a\u0004\u0018\u00010\u001aH\u0003¢\u0006\u0002\u0010PR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n !*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&¨\u0006Q"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellManager$AndroidPlatform;", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellPlatform;", KnowledgeIndex.APP, "Landroid/content/Context;", "hub", "Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "root", "Lcom/wangzan101/mika/cap/phone/setup/RootControl;", "shizuku", "Lcom/wangzan101/mika/cap/phone/setup/ShizukuController;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onTransportChanged", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "", "candidates", "Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;", "scanning", "", "launchStage", "", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/phone/shell/HelperHub;Lcom/wangzan101/mika/cap/phone/setup/RootControl;Lcom/wangzan101/mika/cap/phone/setup/ShizukuController;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "manualPort", "Ljava/util/concurrent/atomic/AtomicReference;", "", "getManualPort", "()Ljava/util/concurrent/atomic/AtomicReference;", "scan", "Lcom/wangzan101/mika/core/device/adb/LocalPortScan;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "finder", "Lcom/wangzan101/mika/cap/phone/shell/adb/NsdAdbServiceFinder;", "portCache", "com/wangzan101/mika/cap/phone/setup/BuiltinShellManager$AndroidPlatform$portCache$1", "Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellManager$AndroidPlatform$portCache$1;", "paired", "setPaired", "rootStart", "Lcom/wangzan101/mika/core/device/shell/RootStart;", "setRootAnswer", TaskService.EXTRA_ANSWER, "Lcom/wangzan101/mika/core/device/shell/SuAnswer;", "requestRootStart", "transport", "setTransport", "shizukuState", "Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", "launchHelperViaShizuku", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchHelperAsRoot", "usbStarted", "setUsbStarted", "on", "wirelessDebugging", "()Ljava/lang/Boolean;", "wifiConnected", "findPairingPort", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pair", "port", "code", "launchHelper", "connect", "Lcom/wangzan101/mika/core/device/adb/AdbConnection;", "tls", "Lcom/wangzan101/mika/core/device/adb/AdbTls;", "(Lcom/wangzan101/mika/core/device/adb/AdbTls;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localHosts", "", "portRangeText", "stopHelper", "forget", "tlsPort", "()Ljava/lang/Integer;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class AndroidPlatform implements BuiltinShellPlatform {
        private final Context app;
        private final Function1<ConnectCandidates, Unit> candidates;
        private final NsdAdbServiceFinder finder;
        private final HelperHub hub;
        private final Function1<String, Unit> launchStage;
        private final AtomicReference<Integer> manualPort;
        private final Function1<ShellTransport, Unit> onTransportChanged;
        private final BuiltinShellManager$AndroidPlatform$portCache$1 portCache;
        private final SharedPreferences prefs;
        private final RootControl root;
        private final LocalPortScan scan;
        private final Function1<Boolean, Unit> scanning;
        private final CoroutineScope scope;
        private final ShizukuController shizuku;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$portCache$1] */
        public AndroidPlatform(Context app, HelperHub hub, RootControl root, ShizukuController shizuku, CoroutineScope scope, Function1<? super ShellTransport, Unit> onTransportChanged, Function1<? super ConnectCandidates, Unit> candidates, Function1<? super Boolean, Unit> scanning, Function1<? super String, Unit> launchStage) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(hub, "hub");
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(shizuku, "shizuku");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(onTransportChanged, "onTransportChanged");
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            Intrinsics.checkNotNullParameter(scanning, "scanning");
            Intrinsics.checkNotNullParameter(launchStage, "launchStage");
            this.app = app;
            this.hub = hub;
            this.root = root;
            this.shizuku = shizuku;
            this.scope = scope;
            this.onTransportChanged = onTransportChanged;
            this.candidates = candidates;
            this.scanning = scanning;
            this.launchStage = launchStage;
            this.manualPort = new AtomicReference<>(null);
            Function0 function0 = null;
            long j = 0;
            int i = 0;
            Function0 function1 = null;
            this.scan = new LocalPortScan(new NioPortScanner(0, 0L, 3, null), new BuiltinShellManager$AndroidPlatform$scan$1(this), new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BuiltinShellManager.AndroidPlatform.scan$lambda$0(this.f$0);
                }
            }, function0, j, i, function1, 120, null);
            this.prefs = app.getSharedPreferences(BuiltinShellManager.PREFS, 0);
            this.finder = new NsdAdbServiceFinder(app);
            this.portCache = new PortCache() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$portCache$1
                @Override // com.wangzan101.mika.core.device.adb.PortCache
                public Integer load() {
                    Integer numValueOf = Integer.valueOf(this.this$0.prefs.getInt("port", 0));
                    if (numValueOf.intValue() > 0) {
                        return numValueOf;
                    }
                    return null;
                }

                @Override // com.wangzan101.mika.core.device.adb.PortCache
                public void save(int port) {
                    this.this$0.prefs.edit().putInt("port", port).apply();
                }
            };
        }

        public final AtomicReference<Integer> getManualPort() {
            return this.manualPort;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final IntRange scan$lambda$0(AndroidPlatform androidPlatform) {
            return LocalPortScan.INSTANCE.parseRange(androidPlatform.portRangeText());
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public boolean paired() {
            return Build.VERSION.SDK_INT >= 31 && this.prefs.getBoolean("paired", false);
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public void setPaired(boolean paired) {
            this.prefs.edit().putBoolean("paired", paired).apply();
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public RootStart rootStart() {
            return this.root.rootStart();
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public void setRootAnswer(SuAnswer answer) {
            this.root.setStartAnswer(answer);
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public boolean requestRootStart() {
            this.root.requestStart();
            return true;
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public ShellTransport transport() {
            return ShellTransport.INSTANCE.parse(this.prefs.getString("transport", null));
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public void setTransport(ShellTransport transport) {
            Intrinsics.checkNotNullParameter(transport, "transport");
            this.prefs.edit().putString("transport", transport.name()).apply();
            this.onTransportChanged.invoke(transport);
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public ShizukuPlatformState shizukuState() {
            return this.shizuku.getState().getValue();
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public Object launchHelperViaShizuku(Continuation<? super BuiltinShellFailure> continuation) {
            return this.shizuku.launchHelper(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:117:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x00c1 A[Catch: all -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x004d, blocks: (B:20:0x0048, B:35:0x00bd, B:37:0x00c1, B:46:0x00ea, B:48:0x00f2, B:57:0x011b), top: B:111:0x0048 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ea A[Catch: all -> 0x004d, TRY_ENTER, TryCatch #10 {all -> 0x004d, blocks: (B:20:0x0048, B:35:0x00bd, B:37:0x00c1, B:46:0x00ea, B:48:0x00f2, B:57:0x011b), top: B:111:0x0048 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00f2 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #10 {all -> 0x004d, blocks: (B:20:0x0048, B:35:0x00bd, B:37:0x00c1, B:46:0x00ea, B:48:0x00f2, B:57:0x011b), top: B:111:0x0048 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0117  */
        /* JADX WARN: Code duplicated, block: B:57:0x011b A[Catch: all -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x004d, blocks: (B:20:0x0048, B:35:0x00bd, B:37:0x00c1, B:46:0x00ea, B:48:0x00f2, B:57:0x011b), top: B:111:0x0048 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0146 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:60:0x0147  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Code duplicated, block: B:80:0x0198  */
        /* JADX WARN: Code duplicated, block: B:90:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:98:0x01e5  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v17 */
        /* JADX WARN: Type inference failed for: r0v2, types: [com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v23 */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Process] */
        /* JADX WARN: Type inference failed for: r0v4 */
        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public Object launchHelperAsRoot(Continuation<? super SuAnswer> continuation) throws Throwable {
            ?? builtinShellManager$AndroidPlatform$launchHelperAsRoot$1;
            IMikaShell value;
            Process process;
            Process process2;
            Process process3;
            Integer num;
            BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$3 builtinShellManager$AndroidPlatform$launchHelperAsRoot$3;
            Process process4;
            if (continuation instanceof BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1) {
                BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1 builtinShellManager$AndroidPlatform$launchHelperAsRoot$2 = (BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1) continuation;
                if ((builtinShellManager$AndroidPlatform$launchHelperAsRoot$2.label & Integer.MIN_VALUE) != 0) {
                    builtinShellManager$AndroidPlatform$launchHelperAsRoot$2.label -= Integer.MIN_VALUE;
                    builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = builtinShellManager$AndroidPlatform$launchHelperAsRoot$2;
                } else {
                    builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1(this, continuation);
                }
            } else {
                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1(this, continuation);
            }
            Object obj = builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String strSu = RootShell.INSTANCE.su();
                    if (strSu == null) {
                        this.root.suGone();
                        return null;
                    }
                    HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
                    String sourceDir = this.app.getApplicationInfo().sourceDir;
                    Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
                    String packageName = this.app.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    final Process processStart = RootShell.INSTANCE.start(SuProbe.INSTANCE.shellArgs(strSu, helperHandoff.rootCommand(sourceDir, packageName, Process.myUid(), UsbStartScriptKt.ownCertPin(this.app))));
                    value = this.hub.getShell().getValue();
                    try {
                        Function0 function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BuiltinShellManager.AndroidPlatform.launchHelperAsRoot$lambda$2(processStart);
                            }
                        };
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0 = processStart;
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1 = value;
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label = 1;
                        Object objRunInterruptible$default = InterruptibleKt.runInterruptible$default(null, function0, builtinShellManager$AndroidPlatform$launchHelperAsRoot$1, 1, null);
                        if (objRunInterruptible$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        process3 = processStart;
                        obj = objRunInterruptible$default;
                        num = (Integer) obj;
                        if (num == null) {
                            SuAnswer suAnswer = SuAnswer.Denied;
                            Result.Companion companion = Result.INSTANCE;
                            AndroidPlatform androidPlatform = this;
                            process3.getOutputStream().close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            if (!process3.waitFor(2L, TimeUnit.SECONDS)) {
                                process3.destroy();
                            }
                            return suAnswer;
                        }
                        if (num.intValue() != 2000) {
                            SuAnswer suAnswer2 = SuAnswer.WrongUid;
                            Result.Companion companion2 = Result.INSTANCE;
                            AndroidPlatform androidPlatform2 = this;
                            process3.getOutputStream().close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            if (!process3.waitFor(2L, TimeUnit.SECONDS)) {
                                process3.destroy();
                            }
                            return suAnswer2;
                        }
                        OutputStream outputStream = process3.getOutputStream();
                        outputStream.write(HelperHandoff.INSTANCE.stdinLine(this.hub.issueLaunchNonce()));
                        outputStream.flush();
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$3 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$3(this, value, null);
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0 = process3;
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1 = null;
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label = 2;
                        if (TimeoutKt.withTimeoutOrNull(15000L, builtinShellManager$AndroidPlatform$launchHelperAsRoot$3, builtinShellManager$AndroidPlatform$launchHelperAsRoot$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        process4 = process3;
                    } catch (ExecutionException unused) {
                        process2 = processStart;
                        SuAnswer suAnswer3 = SuAnswer.Denied;
                        Result.Companion companion3 = Result.INSTANCE;
                        process2.getOutputStream().close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                        if (!process2.waitFor(2L, TimeUnit.SECONDS)) {
                            process2.destroy();
                        }
                        return suAnswer3;
                    } catch (TimeoutException unused2) {
                        process = processStart;
                        SuAnswer suAnswer4 = SuAnswer.NoAnswer;
                        Result.Companion companion4 = Result.INSTANCE;
                        process.getOutputStream().close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                        if (!process.waitFor(2L, TimeUnit.SECONDS)) {
                            process.destroy();
                        }
                        return suAnswer4;
                    } catch (Throwable th) {
                        th = th;
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = processStart;
                        Result.Companion companion5 = Result.INSTANCE;
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.getOutputStream().close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                        if (!builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.waitFor(2L, TimeUnit.SECONDS)) {
                            throw th;
                        }
                        builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.destroy();
                        throw th;
                    }
                } else if (i == 1) {
                    value = (IMikaShell) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1;
                    process3 = (Process) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj);
                            num = (Integer) obj;
                            if (num == null) {
                                SuAnswer suAnswer5 = SuAnswer.Denied;
                                try {
                                    Result.Companion companion6 = Result.INSTANCE;
                                    AndroidPlatform androidPlatform3 = this;
                                    process3.getOutputStream().close();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th2) {
                                    Result.Companion companion7 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th2));
                                }
                                if (!process3.waitFor(2L, TimeUnit.SECONDS)) {
                                    process3.destroy();
                                }
                                return suAnswer5;
                            }
                            if (num.intValue() != 2000) {
                                SuAnswer suAnswer6 = SuAnswer.WrongUid;
                                try {
                                    Result.Companion companion8 = Result.INSTANCE;
                                    AndroidPlatform androidPlatform4 = this;
                                    process3.getOutputStream().close();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th3) {
                                    Result.Companion companion9 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th3));
                                }
                                if (!process3.waitFor(2L, TimeUnit.SECONDS)) {
                                    process3.destroy();
                                }
                                return suAnswer6;
                            }
                            OutputStream outputStream2 = process3.getOutputStream();
                            outputStream2.write(HelperHandoff.INSTANCE.stdinLine(this.hub.issueLaunchNonce()));
                            outputStream2.flush();
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$3 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$3(this, value, null);
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0 = process3;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1 = null;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label = 2;
                            if (TimeoutKt.withTimeoutOrNull(15000L, builtinShellManager$AndroidPlatform$launchHelperAsRoot$3, builtinShellManager$AndroidPlatform$launchHelperAsRoot$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            process4 = process3;
                        } catch (Throwable th4) {
                            th = th4;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = process3;
                            try {
                                Result.Companion companion10 = Result.INSTANCE;
                                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.getOutputStream().close();
                                Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th5) {
                                Result.Companion companion11 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th5));
                            }
                            if (!builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.waitFor(2L, TimeUnit.SECONDS)) {
                                throw th;
                            }
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.destroy();
                            throw th;
                        }
                    } catch (ExecutionException unused3) {
                        process2 = process3;
                        SuAnswer suAnswer7 = SuAnswer.Denied;
                        try {
                            Result.Companion companion12 = Result.INSTANCE;
                            process2.getOutputStream().close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th6) {
                            Result.Companion companion13 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th6));
                        }
                        if (!process2.waitFor(2L, TimeUnit.SECONDS)) {
                            process2.destroy();
                        }
                        return suAnswer7;
                    } catch (TimeoutException unused4) {
                        process = process3;
                        SuAnswer suAnswer8 = SuAnswer.NoAnswer;
                        try {
                            Result.Companion companion14 = Result.INSTANCE;
                            process.getOutputStream().close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th7) {
                            Result.Companion companion15 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th7));
                        }
                        if (!process.waitFor(2L, TimeUnit.SECONDS)) {
                            process.destroy();
                        }
                        return suAnswer8;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    process4 = (Process) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                SuAnswer suAnswer9 = SuAnswer.Granted;
                try {
                    Result.Companion companion16 = Result.INSTANCE;
                    AndroidPlatform androidPlatform5 = this;
                    process4.getOutputStream().close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th8) {
                    Result.Companion companion17 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th8));
                }
                if (!process4.waitFor(2L, TimeUnit.SECONDS)) {
                    process4.destroy();
                }
                return suAnswer9;
            } catch (Throwable th9) {
                th = th9;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer launchHelperAsRoot$lambda$2(Process process) {
            return RootShell.INSTANCE.readUid(process, 45000L);
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public boolean usbStarted() {
            return this.prefs.getBoolean("usbStarted", false);
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public void setUsbStarted(boolean on) {
            this.prefs.edit().putBoolean("usbStarted", on).apply();
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public Boolean wirelessDebugging() {
            String string = Settings.Global.getString(this.app.getContentResolver(), DeveloperSettings.ADB_WIFI_ENABLED);
            if (string != null) {
                return Boolean.valueOf(Intrinsics.areEqual(string, "1"));
            }
            return null;
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public boolean wifiConnected() {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform androidPlatform = this;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.app.getSystemService(ConnectivityManager.class);
                Network[] allNetworks = connectivityManager.getAllNetworks();
                Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
                boolean z = false;
                for (Network network : allNetworks) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                        z = true;
                        break;
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = true;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public Object findPairingPort(long j, Continuation<? super Integer> continuation) {
            BuiltinShellManager$AndroidPlatform$findPairingPort$1 builtinShellManager$AndroidPlatform$findPairingPort$1;
            if (continuation instanceof BuiltinShellManager$AndroidPlatform$findPairingPort$1) {
                builtinShellManager$AndroidPlatform$findPairingPort$1 = (BuiltinShellManager$AndroidPlatform$findPairingPort$1) continuation;
                if ((builtinShellManager$AndroidPlatform$findPairingPort$1.label & Integer.MIN_VALUE) != 0) {
                    builtinShellManager$AndroidPlatform$findPairingPort$1.label -= Integer.MIN_VALUE;
                } else {
                    builtinShellManager$AndroidPlatform$findPairingPort$1 = new BuiltinShellManager$AndroidPlatform$findPairingPort$1(this, continuation);
                }
            } else {
                builtinShellManager$AndroidPlatform$findPairingPort$1 = new BuiltinShellManager$AndroidPlatform$findPairingPort$1(this, continuation);
            }
            Object objFindPorts = builtinShellManager$AndroidPlatform$findPairingPort$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = builtinShellManager$AndroidPlatform$findPairingPort$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objFindPorts);
                NsdAdbServiceFinder nsdAdbServiceFinder = this.finder;
                builtinShellManager$AndroidPlatform$findPairingPort$1.J$0 = j;
                builtinShellManager$AndroidPlatform$findPairingPort$1.label = 1;
                objFindPorts = nsdAdbServiceFinder.findPorts(AdbServiceTypes.PAIRING, j, builtinShellManager$AndroidPlatform$findPairingPort$1);
                if (objFindPorts == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = builtinShellManager$AndroidPlatform$findPairingPort$1.J$0;
                ResultKt.throwOnFailure(objFindPorts);
            }
            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) objFindPorts);
            Integer num = (Integer) objFirstOrNull;
            Log.i("MikaPairing", (num != null ? new StringBuilder("found the pairing window on port ").append(num) : new StringBuilder("no pairing window within ").append(j).append(" ms")).toString());
            return objFirstOrNull;
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public void pair(int port, String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            AdbPairing.pair$default(new AdbPairing(AndroidAdb.INSTANCE.tls(AndroidAdb.INSTANCE.pairingIdentity(this.app))), "127.0.0.1", port, code, 0, 8, null);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:31:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public Object launchHelper(Continuation<? super Unit> continuation) throws IOException {
            BuiltinShellManager$AndroidPlatform$launchHelper$1 builtinShellManager$AndroidPlatform$launchHelper$1;
            String strCommand;
            IMikaShell value;
            AdbConnection adbConnection;
            Closeable closeable;
            IMikaShell iMikaShell;
            String str;
            if (continuation instanceof BuiltinShellManager$AndroidPlatform$launchHelper$1) {
                builtinShellManager$AndroidPlatform$launchHelper$1 = (BuiltinShellManager$AndroidPlatform$launchHelper$1) continuation;
                if ((builtinShellManager$AndroidPlatform$launchHelper$1.label & Integer.MIN_VALUE) != 0) {
                    builtinShellManager$AndroidPlatform$launchHelper$1.label -= Integer.MIN_VALUE;
                } else {
                    builtinShellManager$AndroidPlatform$launchHelper$1 = new BuiltinShellManager$AndroidPlatform$launchHelper$1(this, continuation);
                }
            } else {
                builtinShellManager$AndroidPlatform$launchHelper$1 = new BuiltinShellManager$AndroidPlatform$launchHelper$1(this, continuation);
            }
            Object objConnect = builtinShellManager$AndroidPlatform$launchHelper$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = builtinShellManager$AndroidPlatform$launchHelper$1.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objConnect);
                    this.launchStage.invoke("preparing");
                    AdbTls adbTlsTls = AndroidAdb.INSTANCE.tls(AndroidAdb.INSTANCE.identity(this.app));
                    HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
                    String sourceDir = this.app.getApplicationInfo().sourceDir;
                    Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
                    String packageName = this.app.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    strCommand = helperHandoff.command(sourceDir, packageName, Process.myUid(), UsbStartScriptKt.ownCertPin(this.app));
                    this.launchStage.invoke("adb_connecting");
                    builtinShellManager$AndroidPlatform$launchHelper$1.L$0 = strCommand;
                    builtinShellManager$AndroidPlatform$launchHelper$1.label = 1;
                    objConnect = connect(adbTlsTls, builtinShellManager$AndroidPlatform$launchHelper$1);
                    if (objConnect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        closeable = (Closeable) builtinShellManager$AndroidPlatform$launchHelper$1.L$0;
                        try {
                            ResultKt.throwOnFailure(objConnect);
                            iMikaShell = (IMikaShell) objConnect;
                            Function1<String, Unit> function1 = this.launchStage;
                            if (iMikaShell != null) {
                                str = "handoff_received";
                            } else {
                                str = "handoff_timeout";
                            }
                            function1.invoke(str);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(closeable, null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(closeable, th);
                                throw th2;
                            }
                        }
                    }
                    strCommand = (String) builtinShellManager$AndroidPlatform$launchHelper$1.L$0;
                    ResultKt.throwOnFailure(objConnect);
                }
                AdbConnection.AdbStream adbStreamExec = adbConnection.exec(strCommand);
                this.launchStage.invoke("exec_opened");
                adbStreamExec.write(HelperHandoff.INSTANCE.stdinLine(this.hub.issueLaunchNonce()));
                this.launchStage.invoke("launch_nonce_written");
                BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1 builtinShellManager$AndroidPlatform$launchHelper$2$handedOff$1 = new BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1(this, value, null);
                builtinShellManager$AndroidPlatform$launchHelper$1.L$0 = adbConnection;
                builtinShellManager$AndroidPlatform$launchHelper$1.label = 2;
                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, builtinShellManager$AndroidPlatform$launchHelper$2$handedOff$1, builtinShellManager$AndroidPlatform$launchHelper$1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                closeable = adbConnection;
                objConnect = objWithTimeoutOrNull;
                iMikaShell = (IMikaShell) objConnect;
                Function1<String, Unit> function2 = this.launchStage;
                if (iMikaShell != null) {
                    str = "handoff_received";
                } else {
                    str = "handoff_timeout";
                }
                function2.invoke(str);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(closeable, null);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                closeable = adbConnection;
                throw th;
            }
            this.launchStage.invoke("adb_connected");
            value = this.hub.getShell().getValue();
            adbConnection = (AdbConnection) objConnect;
        }

        public static /* synthetic */ Object connect$default(AndroidPlatform androidPlatform, AdbTls adbTls, Continuation continuation, int i, Object obj) {
            if ((i & 1) != 0) {
                adbTls = AndroidAdb.INSTANCE.tls(AndroidAdb.INSTANCE.identity(androidPlatform.app));
            }
            return androidPlatform.connect(adbTls, continuation);
        }

        public final Object connect(final AdbTls adbTls, Continuation<? super AdbConnection> continuation) {
            return new AdbConnectPort(new BuiltinShellManager$AndroidPlatform$connect$2(this), this.finder, this.portCache, 0L, this.candidates, this.scan, new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BuiltinShellManager.AndroidPlatform.connect$lambda$10(this.f$0);
                }
            }, this.scanning, null, 0L, 776, null).connect(new Function2() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BuiltinShellManager.AndroidPlatform.connect$lambda$11(adbTls, (String) obj, ((Integer) obj2).intValue());
                }
            }, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer connect$lambda$10(AndroidPlatform androidPlatform) {
            return androidPlatform.manualPort.getAndSet(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AdbConnection connect$lambda$11(AdbTls adbTls, String host, int i) {
            Intrinsics.checkNotNullParameter(host, "host");
            return AdbConnection.Companion.open$default(AdbConnection.INSTANCE, host, i, adbTls, 0, 8, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> localHosts() {
            Object objM9749constructorimpl;
            List listListOf = CollectionsKt.listOf("127.0.0.1");
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform androidPlatform = this;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.app.getSystemService(ConnectivityManager.class);
                Network[] allNetworks = connectivityManager.getAllNetworks();
                Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
                ArrayList arrayList = new ArrayList();
                for (Network network : allNetworks) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                        arrayList.add(network);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    LinkProperties linkProperties = connectivityManager.getLinkProperties((Network) it.next());
                    List<LinkAddress> linkAddresses = linkProperties != null ? linkProperties.getLinkAddresses() : null;
                    if (linkAddresses == null) {
                        linkAddresses = CollectionsKt.emptyList();
                    }
                    CollectionsKt.addAll(arrayList2, linkAddresses);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    InetAddress address = ((LinkAddress) it2.next()).getAddress();
                    Inet4Address inet4Address = address instanceof Inet4Address ? (Inet4Address) address : null;
                    String hostAddress = inet4Address != null ? inet4Address.getHostAddress() : null;
                    if (hostAddress != null) {
                        arrayList3.add(hostAddress);
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(arrayList3);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = listEmptyList;
            }
            return CollectionsKt.plus((Collection) listListOf, (Iterable) objM9749constructorimpl);
        }

        private final String portRangeText() {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform androidPlatform = this;
                objM9749constructorimpl = Result.m9749constructorimpl(FilesKt.readText$default(new File(BuiltinShellManager.PORT_RANGE_FILE), null, 1, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public void stopHelper() {
            IMikaShell value = this.hub.getShell().getValue();
            this.hub.detachShizuku(value);
            boolean zPrepareStop = this.shizuku.prepareStop();
            if (zPrepareStop || value != null) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new BuiltinShellManager$AndroidPlatform$stopHelper$1(zPrepareStop, this, value, null), 2, null);
            }
        }

        @Override // com.wangzan101.mika.core.device.shell.BuiltinShellPlatform
        public void forget() {
            this.root.turnOffStart();
            this.hub.forget();
            AndroidAdb.INSTANCE.forget(this.app);
            this.prefs.edit().remove("port").apply();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Integer tlsPort() {
            Object objM9749constructorimpl;
            String string;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform androidPlatform = this;
                objM9749constructorimpl = Result.m9749constructorimpl((String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, BuiltinShellManager.TLS_PORT_PROPERTY));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            String str = (String) objM9749constructorimpl;
            if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
                return null;
            }
            return StringsKt.toIntOrNull(string);
        }
    }
}
