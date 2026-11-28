package com.wangzan101.mika.core.device.shell;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.adb.AdbConnectionException;
import com.wangzan101.mika.core.device.adb.AdbKeyUnreadableException;
import com.wangzan101.mika.core.device.adb.AdbPairingException;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.plugin.PluginErrors;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: BuiltinShellEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 b2\u00020\u0001:\u0001bBm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010>\u001a\u00020-H\u0002J\b\u0010?\u001a\u00020\u0018H\u0002J\b\u0010@\u001a\u00020\u0018H\u0002J\b\u0010A\u001a\u00020\u0018H\u0002J\u0006\u0010B\u001a\u00020CJ\u0006\u0010D\u001a\u00020CJ\u0006\u0010E\u001a\u00020CJ\u0010\u0010F\u001a\u00020C2\u0006\u00102\u001a\u000203H\u0016J\u0006\u0010G\u001a\u00020CJ\u0006\u0010H\u001a\u00020CJ\u0006\u0010I\u001a\u00020CJ\b\u0010J\u001a\u00020\u0018H\u0002J\u000e\u0010K\u001a\u00020-H\u0082@¢\u0006\u0002\u0010LJ\u0010\u0010M\u001a\u00020C2\u0006\u0010N\u001a\u00020\u000eH\u0002J\u000e\u0010O\u001a\u00020CH\u0082@¢\u0006\u0002\u0010LJ\u0010\u0010P\u001a\u00020C2\u0006\u0010Q\u001a\u00020RH\u0002J\u0010\u0010S\u001a\u0004\u0018\u00010RH\u0082@¢\u0006\u0002\u0010LJ\u0010\u0010T\u001a\u0004\u0018\u00010RH\u0082@¢\u0006\u0002\u0010LJ\u0010\u0010U\u001a\u0004\u0018\u00010RH\u0082@¢\u0006\u0002\u0010LJ\u0014\u0010V\u001a\u00020!2\n\u0010W\u001a\u00060Xj\u0002`YH\u0002J\b\u0010Z\u001a\u00020CH\u0016J\b\u0010[\u001a\u00020CH\u0016J \u0010\\\u001a\u00020C2\u0006\u0010]\u001a\u00020!2\b\u0010^\u001a\u0004\u0018\u00010(H\u0096@¢\u0006\u0002\u0010_J\u000e\u0010`\u001a\u00020CH\u0096@¢\u0006\u0002\u0010LJ\u000e\u0010a\u001a\u00020CH\u0096@¢\u0006\u0002\u0010LR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\"\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00101R\u0014\u00108\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u00101¨\u0006c"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/BuiltinShellEngine;", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "platform", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellPlatform;", "helper", "Lkotlinx/coroutines/flow/StateFlow;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", PluginErrors.IO, "Lkotlinx/coroutines/CoroutineDispatcher;", "backoff", "Lcom/wangzan101/mika/core/device/shell/Backoff;", "graceMs", "", "handoffTimeoutMs", "discoveryTimeoutMs", "pairingPortTimeoutMs", "autoOn", "Lcom/wangzan101/mika/core/device/shell/WirelessDebuggingAutoOn;", "<init>", "(Lcom/wangzan101/mika/core/device/shell/BuiltinShellPlatform;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/wangzan101/mika/core/device/shell/Backoff;JJJJLcom/wangzan101/mika/core/device/shell/WirelessDebuggingAutoOn;)V", "_status", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", NotificationCompat.CATEGORY_STATUS, "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "_discovery", "Lcom/wangzan101/mika/core/device/shell/PairingDiscovery;", "pairingDiscovery", "getPairingDiscovery", "value", "", "lastError", "getLastError", "()Ljava/lang/String;", "launchLock", "Lkotlinx/coroutines/sync/Mutex;", "failures", "", "retryJob", "Lkotlinx/coroutines/Job;", "discoveryJob", "pendingImmediate", "", "started", "paired", "getPaired", "()Z", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "getTransport", "()Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "shizukuStart", "getShizukuStart", "restart", "Lcom/wangzan101/mika/core/device/shell/HelperRestart;", "getRestart", "()Lcom/wangzan101/mika/core/device/shell/HelperRestart;", "rootStart", "getRootStart", "selfStart", "initialStatus", "idleStatus", "wirelessOrRootIdleStatus", RootControl.KEY_START, "", "need", "rootChanged", "selectTransport", "shizukuChanged", "wirelessDebuggingChanged", "wifiAvailable", "offStatus", "turnOnWirelessDebugging", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "schedule", "delayMs", "launchOnce", "failed", "failure", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "attemptShizuku", "attemptRoot", "attempt", "describe", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "startDiscovery", "stopDiscovery", "startPairing", "code", "port", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retry", "unpair", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellEngine implements BuiltinShellControl {
    private static final Companion Companion = new Companion(null);
    private static final Set<BuiltinShellFailure> ROOT_ASKABLE = SetsKt.setOf((Object[]) new BuiltinShellFailure[]{BuiltinShellFailure.RootDenied, BuiltinShellFailure.RootNoAnswer, BuiltinShellFailure.RootNoShellUid});
    private final MutableStateFlow<PairingDiscovery> _discovery;
    private final MutableStateFlow<BuiltinShellStatus> _status;
    private final WirelessDebuggingAutoOn autoOn;
    private final Backoff backoff;
    private Job discoveryJob;
    private final long discoveryTimeoutMs;
    private int failures;
    private final long graceMs;
    private final long handoffTimeoutMs;
    private final StateFlow<Object> helper;
    private final CoroutineDispatcher io;
    private volatile String lastError;
    private final Mutex launchLock;
    private final StateFlow<PairingDiscovery> pairingDiscovery;
    private final long pairingPortTimeoutMs;
    private boolean pendingImmediate;
    private final BuiltinShellPlatform platform;
    private Job retryJob;
    private final CoroutineScope scope;
    private boolean started;
    private final StateFlow<BuiltinShellStatus> status;

    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ShellTransport.values().length];
            try {
                iArr[ShellTransport.Shizuku.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShellTransport.WirelessDebugging.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShellTransport.Auto.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SuAnswer.values().length];
            try {
                iArr2[SuAnswer.Granted.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SuAnswer.Denied.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SuAnswer.NoAnswer.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SuAnswer.WrongUid.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attempt$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {}, l = {465, 466}, m = "attempt", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.attempt(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptRoot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {}, l = {446, 456}, m = "attemptRoot", n = {}, s = {})
    static final class C13401 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13401(Continuation<? super C13401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.attemptRoot(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptShizuku$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {}, l = {426, 437}, m = "attemptShizuku", n = {}, s = {})
    static final class C13421 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13421(Continuation<? super C13421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.attemptShizuku(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$launchOnce$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0, 1, 2, 3, 4, 5}, l = {590, 354, 366, 383, 398, 400}, m = "launchOnce", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
    static final class C13441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13441(Continuation<? super C13441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.launchOnce(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$startPairing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0}, l = {509, 516, 533}, m = "startPairing", n = {"code"}, s = {"L$0"})
    static final class C13471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13471(Continuation<? super C13471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.startPairing(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$turnOnWirelessDebugging$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {}, l = {318}, m = "turnOnWirelessDebugging", n = {}, s = {})
    static final class C13481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13481(Continuation<? super C13481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.turnOnWirelessDebugging(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$unpair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0, 1}, l = {590, 568}, m = "unpair", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C13501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13501(Continuation<? super C13501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.unpair(this);
        }
    }

    public BuiltinShellEngine(BuiltinShellPlatform platform, StateFlow<? extends Object> helper, CoroutineScope scope, CoroutineDispatcher io2, Backoff backoff, long j, long j2, long j3, long j4, WirelessDebuggingAutoOn wirelessDebuggingAutoOn) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(io2, "io");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        this.platform = platform;
        this.helper = helper;
        this.scope = scope;
        this.io = io2;
        this.backoff = backoff;
        this.graceMs = j;
        this.handoffTimeoutMs = j2;
        this.discoveryTimeoutMs = j3;
        this.pairingPortTimeoutMs = j4;
        this.autoOn = wirelessDebuggingAutoOn;
        MutableStateFlow<BuiltinShellStatus> MutableStateFlow = StateFlowKt.MutableStateFlow(initialStatus());
        this._status = MutableStateFlow;
        this.status = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<PairingDiscovery> MutableStateFlow2 = StateFlowKt.MutableStateFlow(PairingDiscovery.Idle.INSTANCE);
        this._discovery = MutableStateFlow2;
        this.pairingDiscovery = FlowKt.asStateFlow(MutableStateFlow2);
        this.launchLock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ BuiltinShellEngine(BuiltinShellPlatform builtinShellPlatform, StateFlow stateFlow, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Backoff backoff, long j, long j2, long j3, long j4, WirelessDebuggingAutoOn wirelessDebuggingAutoOn, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(builtinShellPlatform, stateFlow, coroutineScope, coroutineDispatcher, (i & 16) != 0 ? new Backoff(0L, 0L, 0, 7, null) : backoff, (i & 32) != 0 ? 3000L : j, (i & 64) != 0 ? 15000L : j2, (i & 128) != 0 ? 600000L : j3, (i & 256) != 0 ? 5000L : j4, (i & 512) != 0 ? null : wirelessDebuggingAutoOn);
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public StateFlow<BuiltinShellStatus> getStatus() {
        return this.status;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public StateFlow<PairingDiscovery> getPairingDiscovery() {
        return this.pairingDiscovery;
    }

    public final String getLastError() {
        return this.lastError;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public boolean getPaired() {
        return this.platform.paired();
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public ShellTransport getTransport() {
        return this.platform.transport();
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public boolean getShizukuStart() {
        return this.platform.transport() != ShellTransport.WirelessDebugging && this.platform.shizukuState().getReady();
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public HelperRestart getRestart() {
        if (this.platform.transport() == ShellTransport.Shizuku || (this.platform.transport() == ShellTransport.Auto && (this.platform.shizukuState().getReady() || (!this.platform.paired() && this.platform.shizukuState().getInstalled())))) {
            return HelperRestart.Shizuku;
        }
        if (this.platform.paired()) {
            return HelperRestart.Wireless;
        }
        return this.platform.usbStarted() ? HelperRestart.UsbCommand : HelperRestart.None;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public boolean getRootStart() {
        return this.platform.rootStart() == RootStart.Ready;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean selfStart() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.platform.transport().ordinal()];
        if (i == 1) {
            return this.platform.shizukuState().getReady();
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.platform.shizukuState().getReady() || getRootStart() || this.platform.paired()) {
                return true;
            }
        } else if (getRootStart() || this.platform.paired()) {
            return true;
        }
        return false;
    }

    private final BuiltinShellStatus initialStatus() {
        if (this.helper.getValue() != null) {
            return BuiltinShellStatus.Running.INSTANCE;
        }
        if (selfStart()) {
            return BuiltinShellStatus.Connecting.INSTANCE;
        }
        return (this.platform.transport() == ShellTransport.Shizuku || !this.platform.usbStarted()) ? idleStatus() : BuiltinShellStatus.Connecting.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BuiltinShellStatus idleStatus() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.platform.transport().ordinal()];
        if (i == 1) {
            return new BuiltinShellStatus.Failed(this.platform.shizukuState().failure(), null, 2, null);
        }
        if (i == 2) {
            return wirelessOrRootIdleStatus();
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (!this.platform.paired() && this.platform.rootStart() == RootStart.Off && !this.platform.usbStarted() && this.platform.shizukuState().getInstalled()) {
            return new BuiltinShellStatus.Failed(this.platform.shizukuState().failure(), null, 2, null);
        }
        return wirelessOrRootIdleStatus();
    }

    private final BuiltinShellStatus wirelessOrRootIdleStatus() {
        BuiltinShellFailure failure = this.platform.rootStart().getFailure();
        if (failure != null) {
            return new BuiltinShellStatus.Failed(failure, null, 2, null);
        }
        return this.platform.usbStarted() ? new BuiltinShellStatus.Failed(BuiltinShellFailure.UsbHelperStopped, null, 2, null) : BuiltinShellStatus.NotPaired.INSTANCE;
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C13461(booleanRef, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$start$1", f = "BuiltinShellEngine.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    static final class C13461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $first;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13461(Ref.BooleanRef booleanRef, Continuation<? super C13461> continuation) {
            super(2, continuation);
            this.$first = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new C13461(this.$first, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlow = BuiltinShellEngine.this.helper;
                final BuiltinShellEngine builtinShellEngine = BuiltinShellEngine.this;
                final Ref.BooleanRef booleanRef = this.$first;
                this.label = 1;
                if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.core.device.shell.BuiltinShellEngine.start.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                        boolean z;
                        long baseMs;
                        Job job;
                        if (obj2 == null) {
                            if (!builtinShellEngine.selfStart()) {
                                if (builtinShellEngine.platform.transport() == ShellTransport.Shizuku || !builtinShellEngine.platform.usbStarted()) {
                                    builtinShellEngine._status.setValue(builtinShellEngine.idleStatus());
                                } else {
                                    builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                    BuiltinShellEngine builtinShellEngine2 = builtinShellEngine;
                                    builtinShellEngine2.schedule(builtinShellEngine2.graceMs);
                                }
                            } else {
                                if (Intrinsics.areEqual(builtinShellEngine._status.getValue(), BuiltinShellStatus.Running.INSTANCE)) {
                                    builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                }
                                BuiltinShellEngine builtinShellEngine3 = builtinShellEngine;
                                synchronized (builtinShellEngine3) {
                                    z = builtinShellEngine3.pendingImmediate && (job = builtinShellEngine3.retryJob) != null && job.isActive();
                                }
                                if (!z) {
                                    BuiltinShellEngine builtinShellEngine4 = builtinShellEngine;
                                    if (booleanRef.element) {
                                        baseMs = builtinShellEngine.getShizukuStart() ? 0L : builtinShellEngine.graceMs;
                                    } else {
                                        baseMs = builtinShellEngine.backoff.getBaseMs();
                                    }
                                    builtinShellEngine4.schedule(baseMs);
                                }
                            }
                        } else {
                            BuiltinShellEngine builtinShellEngine5 = builtinShellEngine;
                            synchronized (builtinShellEngine5) {
                                builtinShellEngine5.failures = 0;
                                Job job2 = builtinShellEngine5.retryJob;
                                if (job2 != null) {
                                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                }
                                builtinShellEngine5.pendingImmediate = false;
                                Unit unit = Unit.INSTANCE;
                            }
                            builtinShellEngine.lastError = null;
                            WirelessDebuggingAutoOn wirelessDebuggingAutoOn = builtinShellEngine.autoOn;
                            if (wirelessDebuggingAutoOn != null) {
                                wirelessDebuggingAutoOn.reset();
                            }
                            if (!builtinShellEngine.platform.paired() && builtinShellEngine.platform.rootStart() == RootStart.Off && !builtinShellEngine.getShizukuStart() && builtinShellEngine.platform.transport() != ShellTransport.Shizuku) {
                                builtinShellEngine.platform.setUsbStarted(true);
                            }
                            builtinShellEngine._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                        }
                        booleanRef.element = false;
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

    public final void need() {
        if (this.helper.getValue() == null && selfStart()) {
            synchronized (this) {
                Job job = this.retryJob;
                if (job == null || !job.isActive()) {
                    Unit unit = Unit.INSTANCE;
                    if (this.launchLock.isLocked()) {
                        return;
                    }
                    schedule(0L);
                }
            }
        }
    }

    public final void rootChanged() {
        if (this.platform.transport() != ShellTransport.Shizuku && this.helper.getValue() == null) {
            synchronized (this) {
                this.failures = 0;
                Job job = this.retryJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.retryJob = null;
                this.pendingImmediate = false;
                Unit unit = Unit.INSTANCE;
            }
            if (selfStart()) {
                schedule(0L);
            } else {
                this._status.setValue(idleStatus());
            }
        }
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public void selectTransport(ShellTransport transport) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        if (this.platform.transport() == transport) {
            return;
        }
        this.platform.setTransport(transport);
        try {
            Result.Companion companion = Result.INSTANCE;
            BuiltinShellEngine builtinShellEngine = this;
            this.platform.stopHelper();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        synchronized (this) {
            this.failures = 0;
            Job job = this.retryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.retryJob = null;
            this.pendingImmediate = false;
            Unit unit = Unit.INSTANCE;
        }
        if (selfStart()) {
            this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
            schedule(0L);
        } else {
            this._status.setValue(idleStatus());
        }
    }

    public final void shizukuChanged() {
        if (this.platform.transport() == ShellTransport.WirelessDebugging) {
            return;
        }
        synchronized (this) {
            this.failures = 0;
            Job job = this.retryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.retryJob = null;
            this.pendingImmediate = false;
            Unit unit = Unit.INSTANCE;
        }
        if (this.helper.getValue() != null) {
            return;
        }
        if (selfStart()) {
            schedule(0L);
        } else {
            this._status.setValue(idleStatus());
        }
    }

    public final void wirelessDebuggingChanged() {
        if (this.helper.getValue() != null || !this.platform.paired() || getRootStart() || this.platform.transport() == ShellTransport.Shizuku) {
            return;
        }
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        if (wirelessDebuggingAutoOn == null || !wirelessDebuggingAutoOn.getWriting()) {
            if (Intrinsics.areEqual((Object) this.platform.wirelessDebugging(), (Object) false)) {
                if (getShizukuStart()) {
                    return;
                }
                this._status.setValue(offStatus());
                return;
            }
            WirelessDebuggingAutoOn wirelessDebuggingAutoOn2 = this.autoOn;
            if (wirelessDebuggingAutoOn2 != null) {
                wirelessDebuggingAutoOn2.reset();
            }
            synchronized (this) {
                this.failures = 0;
                Unit unit = Unit.INSTANCE;
            }
            schedule(0L);
        }
    }

    public final void wifiAvailable() {
        if (this.platform.transport() == ShellTransport.Shizuku) {
            return;
        }
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        if (wirelessDebuggingAutoOn != null) {
            wirelessDebuggingAutoOn.reset();
        }
        BuiltinShellStatus value = this._status.getValue();
        boolean z = Intrinsics.areEqual(value, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE) || Intrinsics.areEqual(value, new BuiltinShellStatus.Failed(BuiltinShellFailure.WifiNotAllowed, null, 2, null));
        if (Intrinsics.areEqual(value, new BuiltinShellStatus.Failed(BuiltinShellFailure.NoWifi, null, 2, null)) || (this.autoOn != null && z)) {
            synchronized (this) {
                this.failures = 0;
                Unit unit = Unit.INSTANCE;
            }
            schedule(0L);
        }
    }

    private final BuiltinShellStatus offStatus() {
        StateFlow<AutoOnBlock> blocked;
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        return ((wirelessDebuggingAutoOn == null || (blocked = wirelessDebuggingAutoOn.getBlocked()) == null) ? null : blocked.getValue()) == AutoOnBlock.NotAllowedHere ? new BuiltinShellStatus.Failed(BuiltinShellFailure.WifiNotAllowed, null, 2, null) : BuiltinShellStatus.WirelessDebuggingOff.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object turnOnWirelessDebugging(Continuation<? super Boolean> continuation) {
        C13481 c13481;
        if (continuation instanceof C13481) {
            c13481 = (C13481) continuation;
            if ((c13481.label & Integer.MIN_VALUE) != 0) {
                c13481.label -= Integer.MIN_VALUE;
            } else {
                c13481 = new C13481(continuation);
            }
        } else {
            c13481 = new C13481(continuation);
        }
        Object objWithContext = c13481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13481.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
            if (wirelessDebuggingAutoOn == null) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                boolBoxBoolean.booleanValue();
                this._status.setValue(offStatus());
                return boolBoxBoolean;
            }
            AutoOnGate autoOnGateGate = wirelessDebuggingAutoOn.gate(this.platform.wifiConnected());
            if (Intrinsics.areEqual(autoOnGateGate, AutoOnGate.Act.INSTANCE)) {
                this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                CoroutineDispatcher coroutineDispatcher = this.io;
                C13492 c13492 = new C13492(wirelessDebuggingAutoOn, null);
                c13481.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, c13492, c13481);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (autoOnGateGate instanceof AutoOnGate.Wait) {
                synchronized (this) {
                    this.retryJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new BuiltinShellEngine$turnOnWirelessDebugging$3$1(autoOnGateGate, this, null), 3, null);
                    Unit unit = Unit.INSTANCE;
                }
            } else if (!(autoOnGateGate instanceof AutoOnGate.Skip)) {
                throw new NoWhenBranchMatchedException();
            }
            this._status.setValue(offStatus());
            return Boxing.boxBoolean(false);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWithContext);
        if (((Boolean) objWithContext).booleanValue()) {
            return Boxing.boxBoolean(true);
        }
        this._status.setValue(offStatus());
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$turnOnWirelessDebugging$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$turnOnWirelessDebugging$2", f = "BuiltinShellEngine.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
    static final class C13492 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WirelessDebuggingAutoOn $auto;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13492(WirelessDebuggingAutoOn wirelessDebuggingAutoOn, Continuation<? super C13492> continuation) {
            super(2, continuation);
            this.$auto = wirelessDebuggingAutoOn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13492(this.$auto, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C13492) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$auto.turnOn(this);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void schedule(long delayMs) {
        this.pendingImmediate = delayMs == 0;
        Job job = this.retryJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.retryJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C13451(delayMs, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$schedule$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$schedule$1", f = "BuiltinShellEngine.kt", i = {}, l = {338, 339}, m = "invokeSuspend", n = {}, s = {})
    static final class C13451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ BuiltinShellEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13451(long j, BuiltinShellEngine builtinShellEngine, Continuation<? super C13451> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = builtinShellEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13451(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.$delayMs, this) == coroutine_suspended) {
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
            if (this.this$0.launchOnce(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0195 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x019d A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x01af  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b6 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:13:0x0033, B:94:0x0177, B:96:0x017b, B:111:0x01c5, B:97:0x0185, B:27:0x005b, B:106:0x01b2, B:108:0x01b6, B:109:0x01c0), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01c0 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:13:0x0033, B:94:0x0177, B:96:0x017b, B:111:0x01c5, B:97:0x0185, B:27:0x005b, B:106:0x01b2, B:108:0x01b6, B:109:0x01c0), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x008a A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:16:0x003c, B:86:0x0154, B:19:0x0045, B:69:0x0107, B:71:0x010b, B:72:0x0115, B:74:0x011d, B:22:0x004e, B:51:0x00c1, B:53:0x00c5, B:54:0x00d0, B:56:0x00d6, B:58:0x00de), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:16:0x003c, B:86:0x0154, B:19:0x0045, B:69:0x0107, B:71:0x010b, B:72:0x0115, B:74:0x011d, B:22:0x004e, B:51:0x00c1, B:53:0x00c5, B:54:0x00d0, B:56:0x00d6, B:58:0x00de), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:16:0x003c, B:86:0x0154, B:19:0x0045, B:69:0x0107, B:71:0x010b, B:72:0x0115, B:74:0x011d, B:22:0x004e, B:51:0x00c1, B:53:0x00c5, B:54:0x00d0, B:56:0x00d6, B:58:0x00de), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5 A[Catch: all -> 0x01ce, TRY_ENTER, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1 A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:0x010b A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:16:0x003c, B:86:0x0154, B:19:0x0045, B:69:0x0107, B:71:0x010b, B:72:0x0115, B:74:0x011d, B:22:0x004e, B:51:0x00c1, B:53:0x00c5, B:54:0x00d0, B:56:0x00d6, B:58:0x00de), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0115 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:16:0x003c, B:86:0x0154, B:19:0x0045, B:69:0x0107, B:71:0x010b, B:72:0x0115, B:74:0x011d, B:22:0x004e, B:51:0x00c1, B:53:0x00c5, B:54:0x00d0, B:56:0x00d6, B:58:0x00de), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011d A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:16:0x003c, B:86:0x0154, B:19:0x0045, B:69:0x0107, B:71:0x010b, B:72:0x0115, B:74:0x011d, B:22:0x004e, B:51:0x00c1, B:53:0x00c5, B:54:0x00d0, B:56:0x00d6, B:58:0x00de), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0121  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122 A[Catch: all -> 0x01ce, PHI: r9
  0x0122: PHI (r9v17 ??) = (r9v36 ??), (r9v21 ??) binds: [B:64:0x00ef, B:76:0x0121] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x012a A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:80:0x0135 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0145 A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0150 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0151  */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    /* JADX WARN: Code duplicated, block: B:89:0x015e A[PHI: r2
  0x015e: PHI (r2v39 ??) = (r2v46 ??), (r2v47 ??), (r2v48 ??), (r2v49 ??), (r2v50 ??) binds: [B:58:0x00de, B:53:0x00c5, B:74:0x011d, B:71:0x010b, B:87:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0174  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:13:0x0033, B:94:0x0177, B:96:0x017b, B:111:0x01c5, B:97:0x0185, B:27:0x005b, B:106:0x01b2, B:108:0x01b6, B:109:0x01c0), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0185 A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:13:0x0033, B:94:0x0177, B:96:0x017b, B:111:0x01c5, B:97:0x0185, B:27:0x005b, B:106:0x01b2, B:108:0x01b6, B:109:0x01c0), top: B:121:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0189 A[Catch: all -> 0x01ce, TRY_ENTER, TryCatch #3 {all -> 0x01ce, blocks: (B:90:0x0161, B:77:0x0122, B:79:0x012a, B:80:0x0135, B:82:0x0145, B:63:0x00eb, B:65:0x00f1, B:35:0x007c, B:37:0x0081, B:38:0x0082, B:40:0x008a, B:45:0x00a0, B:47:0x00ac, B:61:0x00e5, B:62:0x00ea, B:99:0x0189, B:101:0x0195, B:102:0x019d, B:115:0x01cc, B:116:0x01cd, B:36:0x007d), top: B:125:0x007c, inners: #2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.wangzan101.mika.core.device.shell.BuiltinShellEngine$launchOnce$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.wangzan101.mika.core.device.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object launchOnce(Continuation<? super Unit> continuation) throws Throwable {
        ?? c13441;
        ?? r9;
        int i;
        ShizukuPlatformState shizukuPlatformStateShizukuState;
        Object objAttemptShizuku;
        ?? r0;
        Object objAttemptShizuku2;
        ?? r2;
        BuiltinShellFailure builtinShellFailure;
        ?? r10;
        Object objAttemptRoot;
        ?? r3;
        BuiltinShellFailure builtinShellFailure2;
        ?? r11;
        ?? r12;
        Object objTurnOnWirelessDebugging;
        ?? r4;
        BuiltinShellFailure builtinShellFailure3;
        ?? r5;
        ?? r13;
        Object objAttempt;
        ?? r1;
        BuiltinShellFailure builtinShellFailure4;
        if (continuation instanceof C13441) {
            C13441 c13442 = (C13441) continuation;
            if ((c13442.label & Integer.MIN_VALUE) != 0) {
                c13442.label -= Integer.MIN_VALUE;
                c13441 = c13442;
            } else {
                c13441 = new C13441(continuation);
            }
        } else {
            c13441 = new C13441(continuation);
        }
        Object obj = c13441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r6 = c13441.label;
        try {
            try {
                switch (r6) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ?? r14 = this.launchLock;
                        c13441.L$0 = r14;
                        c13441.label = 1;
                        Object objLock = r14.lock(null, c13441);
                        r9 = r14;
                        if (objLock == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        try {
                            synchronized (this) {
                                this.pendingImmediate = false;
                                Unit unit = Unit.INSTANCE;
                            }
                            r11 = r9;
                            if (this.helper.getValue() == null) {
                                i = WhenMappings.$EnumSwitchMapping$0[this.platform.transport().ordinal()];
                                r10 = r9;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        r10 = r9;
                                        if (this.platform.shizukuState().getReady()) {
                                            this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                            c13441.L$0 = r9;
                                            c13441.label = 3;
                                            objAttemptShizuku2 = attemptShizuku(c13441);
                                            if (objAttemptShizuku2 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r2 = r9;
                                            obj = objAttemptShizuku2;
                                            builtinShellFailure2 = (BuiltinShellFailure) obj;
                                            if (builtinShellFailure2 == null) {
                                                this.lastError = null;
                                                this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                                r5 = r2;
                                            } else if (!getRootStart() || this.platform.paired()) {
                                                r10 = r2;
                                            } else {
                                                failed(builtinShellFailure2);
                                                r5 = r2;
                                            }
                                            c13441 = r5;
                                            Unit unit2 = Unit.INSTANCE;
                                            c13441.unlock(null);
                                            return unit2;
                                        }
                                        if (!this.platform.paired()) {
                                            r13 = r12;
                                            if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                                c13441.L$0 = r12;
                                                c13441.label = 5;
                                                objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                                if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                r4 = r12;
                                                obj = objTurnOnWirelessDebugging;
                                                r5 = r4;
                                                if (((Boolean) obj).booleanValue()) {
                                                    r13 = r4;
                                                } else {
                                                    c13441 = r5;
                                                }
                                                Unit unit3 = Unit.INSTANCE;
                                                c13441.unlock(null);
                                                return unit3;
                                            }
                                            this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                            c13441.L$0 = r13;
                                            c13441.label = 6;
                                            objAttempt = attempt(c13441);
                                            if (objAttempt == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r1 = r13;
                                            obj = objAttempt;
                                            builtinShellFailure4 = (BuiltinShellFailure) obj;
                                            if (builtinShellFailure4 == null) {
                                                this.lastError = null;
                                                this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                                c13441 = r1;
                                            } else {
                                                failed(builtinShellFailure4);
                                                c13441 = r1;
                                            }
                                            Unit unit4 = Unit.INSTANCE;
                                            c13441.unlock(null);
                                            return unit4;
                                        }
                                        this._status.setValue(idleStatus());
                                        r11 = r12;
                                    }
                                    r12 = r10;
                                    if (getRootStart()) {
                                        this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                        c13441.L$0 = r10;
                                        c13441.label = 4;
                                        objAttemptRoot = attemptRoot(c13441);
                                        if (objAttemptRoot == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r3 = r10;
                                        obj = objAttemptRoot;
                                        builtinShellFailure3 = (BuiltinShellFailure) obj;
                                        if (builtinShellFailure3 == null) {
                                            this.lastError = null;
                                            this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                            r5 = r3;
                                        } else if (!this.platform.paired()) {
                                            r12 = r3;
                                            if (!this.platform.paired()) {
                                                this._status.setValue(idleStatus());
                                                r11 = r12;
                                            } else {
                                                r13 = r12;
                                                if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                                    c13441.L$0 = r12;
                                                    c13441.label = 5;
                                                    objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                                    if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    r4 = r12;
                                                    obj = objTurnOnWirelessDebugging;
                                                    r5 = r4;
                                                    if (((Boolean) obj).booleanValue()) {
                                                        r13 = r4;
                                                    }
                                                    Unit unit5 = Unit.INSTANCE;
                                                    c13441.unlock(null);
                                                    return unit5;
                                                }
                                            }
                                        } else {
                                            failed(builtinShellFailure3);
                                            r5 = r3;
                                        }
                                        c13441 = r5;
                                        Unit unit6 = Unit.INSTANCE;
                                        c13441.unlock(null);
                                        return unit6;
                                    }
                                    if (!this.platform.paired()) {
                                        this._status.setValue(idleStatus());
                                        r11 = r12;
                                    } else {
                                        r13 = r12;
                                        if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                            c13441.L$0 = r12;
                                            c13441.label = 5;
                                            objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                            if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r4 = r12;
                                            obj = objTurnOnWirelessDebugging;
                                            r5 = r4;
                                            if (((Boolean) obj).booleanValue()) {
                                                r13 = r4;
                                            } else {
                                                c13441 = r5;
                                            }
                                            Unit unit7 = Unit.INSTANCE;
                                            c13441.unlock(null);
                                            return unit7;
                                        }
                                    }
                                    this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                    c13441.L$0 = r13;
                                    c13441.label = 6;
                                    objAttempt = attempt(c13441);
                                    if (objAttempt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r1 = r13;
                                    obj = objAttempt;
                                    builtinShellFailure4 = (BuiltinShellFailure) obj;
                                    if (builtinShellFailure4 == null) {
                                        this.lastError = null;
                                        this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                        c13441 = r1;
                                    } else {
                                        failed(builtinShellFailure4);
                                        c13441 = r1;
                                    }
                                    Unit unit8 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit8;
                                }
                                shizukuPlatformStateShizukuState = this.platform.shizukuState();
                                if (!shizukuPlatformStateShizukuState.getReady()) {
                                    this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                    c13441.L$0 = r9;
                                    c13441.label = 2;
                                    objAttemptShizuku = attemptShizuku(c13441);
                                    if (objAttemptShizuku == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r0 = r9;
                                    obj = objAttemptShizuku;
                                    builtinShellFailure = (BuiltinShellFailure) obj;
                                    if (builtinShellFailure == null) {
                                        this.lastError = null;
                                        this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                        c13441 = r0;
                                    } else {
                                        failed(builtinShellFailure);
                                        c13441 = r0;
                                    }
                                    Unit unit9 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit9;
                                }
                                failed(shizukuPlatformStateShizukuState.failure());
                                r11 = r9;
                            }
                            c13441 = r11;
                            Unit unit10 = Unit.INSTANCE;
                            c13441.unlock(null);
                            return unit10;
                        } catch (Throwable th) {
                            th = th;
                            c13441 = r9;
                            c13441.unlock(null);
                            throw th;
                        }
                    case 1:
                        Mutex mutex = (Mutex) c13441.L$0;
                        ResultKt.throwOnFailure(obj);
                        r9 = mutex;
                        synchronized (this) {
                            this.pendingImmediate = false;
                            Unit unit11 = Unit.INSTANCE;
                            r11 = r9;
                            if (this.helper.getValue() == null) {
                                i = WhenMappings.$EnumSwitchMapping$0[this.platform.transport().ordinal()];
                                r10 = r9;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        r10 = r9;
                                        if (this.platform.shizukuState().getReady()) {
                                            this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                            c13441.L$0 = r9;
                                            c13441.label = 3;
                                            objAttemptShizuku2 = attemptShizuku(c13441);
                                            if (objAttemptShizuku2 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r2 = r9;
                                            obj = objAttemptShizuku2;
                                            builtinShellFailure2 = (BuiltinShellFailure) obj;
                                            if (builtinShellFailure2 == null) {
                                                if (getRootStart()) {
                                                }
                                                r10 = r2;
                                                break;
                                            } else {
                                                this.lastError = null;
                                                this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                                r5 = r2;
                                            }
                                            c13441 = r5;
                                            Unit unit12 = Unit.INSTANCE;
                                            c13441.unlock(null);
                                            return unit12;
                                        }
                                        if (!this.platform.paired()) {
                                            r13 = r12;
                                            if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                                c13441.L$0 = r12;
                                                c13441.label = 5;
                                                objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                                if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                r4 = r12;
                                                obj = objTurnOnWirelessDebugging;
                                                r5 = r4;
                                                if (((Boolean) obj).booleanValue()) {
                                                    r13 = r4;
                                                } else {
                                                    c13441 = r5;
                                                }
                                                Unit unit13 = Unit.INSTANCE;
                                                c13441.unlock(null);
                                                return unit13;
                                            }
                                            this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                            c13441.L$0 = r13;
                                            c13441.label = 6;
                                            objAttempt = attempt(c13441);
                                            if (objAttempt == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r1 = r13;
                                            obj = objAttempt;
                                            builtinShellFailure4 = (BuiltinShellFailure) obj;
                                            if (builtinShellFailure4 == null) {
                                                this.lastError = null;
                                                this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                                c13441 = r1;
                                            } else {
                                                failed(builtinShellFailure4);
                                                c13441 = r1;
                                            }
                                            Unit unit14 = Unit.INSTANCE;
                                            c13441.unlock(null);
                                            return unit14;
                                        }
                                        this._status.setValue(idleStatus());
                                        r11 = r12;
                                    }
                                    r12 = r10;
                                    if (getRootStart()) {
                                        this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                        c13441.L$0 = r10;
                                        c13441.label = 4;
                                        objAttemptRoot = attemptRoot(c13441);
                                        if (objAttemptRoot == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r3 = r10;
                                        obj = objAttemptRoot;
                                        builtinShellFailure3 = (BuiltinShellFailure) obj;
                                        if (builtinShellFailure3 == null) {
                                            this.lastError = null;
                                            this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                            r5 = r3;
                                        } else if (!this.platform.paired()) {
                                            failed(builtinShellFailure3);
                                            r5 = r3;
                                        } else {
                                            r12 = r3;
                                            if (!this.platform.paired()) {
                                                this._status.setValue(idleStatus());
                                                r11 = r12;
                                            } else {
                                                r13 = r12;
                                                if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                                    c13441.L$0 = r12;
                                                    c13441.label = 5;
                                                    objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                                    if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    r4 = r12;
                                                    obj = objTurnOnWirelessDebugging;
                                                    r5 = r4;
                                                    if (((Boolean) obj).booleanValue()) {
                                                        r13 = r4;
                                                    }
                                                    Unit unit15 = Unit.INSTANCE;
                                                    c13441.unlock(null);
                                                    return unit15;
                                                }
                                            }
                                        }
                                        c13441 = r5;
                                        Unit unit16 = Unit.INSTANCE;
                                        c13441.unlock(null);
                                        return unit16;
                                    }
                                    if (!this.platform.paired()) {
                                        this._status.setValue(idleStatus());
                                        r11 = r12;
                                    } else {
                                        r13 = r12;
                                        if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                            c13441.L$0 = r12;
                                            c13441.label = 5;
                                            objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                            if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r4 = r12;
                                            obj = objTurnOnWirelessDebugging;
                                            r5 = r4;
                                            if (((Boolean) obj).booleanValue()) {
                                                r13 = r4;
                                            } else {
                                                c13441 = r5;
                                            }
                                            Unit unit17 = Unit.INSTANCE;
                                            c13441.unlock(null);
                                            return unit17;
                                        }
                                    }
                                    this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                    c13441.L$0 = r13;
                                    c13441.label = 6;
                                    objAttempt = attempt(c13441);
                                    if (objAttempt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r1 = r13;
                                    obj = objAttempt;
                                    builtinShellFailure4 = (BuiltinShellFailure) obj;
                                    if (builtinShellFailure4 == null) {
                                        this.lastError = null;
                                        this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                        c13441 = r1;
                                    } else {
                                        failed(builtinShellFailure4);
                                        c13441 = r1;
                                    }
                                    Unit unit18 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit18;
                                }
                                shizukuPlatformStateShizukuState = this.platform.shizukuState();
                                if (!shizukuPlatformStateShizukuState.getReady()) {
                                    this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                    c13441.L$0 = r9;
                                    c13441.label = 2;
                                    objAttemptShizuku = attemptShizuku(c13441);
                                    if (objAttemptShizuku == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r0 = r9;
                                    obj = objAttemptShizuku;
                                    builtinShellFailure = (BuiltinShellFailure) obj;
                                    if (builtinShellFailure == null) {
                                        this.lastError = null;
                                        this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                        c13441 = r0;
                                    } else {
                                        failed(builtinShellFailure);
                                        c13441 = r0;
                                    }
                                    Unit unit19 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit19;
                                }
                                failed(shizukuPlatformStateShizukuState.failure());
                                r11 = r9;
                            }
                            c13441 = r11;
                            Unit unit110 = Unit.INSTANCE;
                            c13441.unlock(null);
                            return unit110;
                        }
                    case 2:
                        Mutex mutex2 = (Mutex) c13441.L$0;
                        ResultKt.throwOnFailure(obj);
                        r0 = mutex2;
                        builtinShellFailure = (BuiltinShellFailure) obj;
                        if (builtinShellFailure == null) {
                            this.lastError = null;
                            this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                            c13441 = r0;
                        } else {
                            failed(builtinShellFailure);
                            c13441 = r0;
                        }
                        Unit unit111 = Unit.INSTANCE;
                        c13441.unlock(null);
                        return unit111;
                    case 3:
                        Mutex mutex3 = (Mutex) c13441.L$0;
                        ResultKt.throwOnFailure(obj);
                        r2 = mutex3;
                        builtinShellFailure2 = (BuiltinShellFailure) obj;
                        if (builtinShellFailure2 == null) {
                            if (getRootStart()) {
                                break;
                            }
                            r10 = r2;
                            r12 = r10;
                            if (getRootStart()) {
                                this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                c13441.L$0 = r10;
                                c13441.label = 4;
                                objAttemptRoot = attemptRoot(c13441);
                                if (objAttemptRoot == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r3 = r10;
                                obj = objAttemptRoot;
                                builtinShellFailure3 = (BuiltinShellFailure) obj;
                                if (builtinShellFailure3 == null) {
                                    this.lastError = null;
                                    this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                    r5 = r3;
                                } else if (!this.platform.paired()) {
                                    failed(builtinShellFailure3);
                                    r5 = r3;
                                } else {
                                    r12 = r3;
                                    if (!this.platform.paired()) {
                                        this._status.setValue(idleStatus());
                                        r11 = r12;
                                        c13441 = r11;
                                        Unit unit112 = Unit.INSTANCE;
                                        c13441.unlock(null);
                                        return unit112;
                                    }
                                    r13 = r12;
                                    if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                        c13441.L$0 = r12;
                                        c13441.label = 5;
                                        objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                        if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r4 = r12;
                                        obj = objTurnOnWirelessDebugging;
                                        r5 = r4;
                                        if (((Boolean) obj).booleanValue()) {
                                            r13 = r4;
                                        }
                                        Unit unit113 = Unit.INSTANCE;
                                        c13441.unlock(null);
                                        return unit113;
                                    }
                                }
                            } else {
                                if (!this.platform.paired()) {
                                    this._status.setValue(idleStatus());
                                    r11 = r12;
                                    c13441 = r11;
                                    Unit unit114 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit114;
                                }
                                r13 = r12;
                                if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                    c13441.L$0 = r12;
                                    c13441.label = 5;
                                    objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                    if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r4 = r12;
                                    obj = objTurnOnWirelessDebugging;
                                    r5 = r4;
                                    if (((Boolean) obj).booleanValue()) {
                                        r13 = r4;
                                    }
                                    Unit unit115 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit115;
                                }
                            }
                            this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                            c13441.L$0 = r13;
                            c13441.label = 6;
                            objAttempt = attempt(c13441);
                            if (objAttempt == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r1 = r13;
                            obj = objAttempt;
                            builtinShellFailure4 = (BuiltinShellFailure) obj;
                            if (builtinShellFailure4 == null) {
                                this.lastError = null;
                                this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                c13441 = r1;
                            } else {
                                failed(builtinShellFailure4);
                                c13441 = r1;
                            }
                            Unit unit116 = Unit.INSTANCE;
                            c13441.unlock(null);
                            return unit116;
                        }
                        this.lastError = null;
                        this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                        r5 = r2;
                        c13441 = r5;
                        Unit unit117 = Unit.INSTANCE;
                        c13441.unlock(null);
                        return unit117;
                    case 4:
                        Mutex mutex4 = (Mutex) c13441.L$0;
                        ResultKt.throwOnFailure(obj);
                        r3 = mutex4;
                        builtinShellFailure3 = (BuiltinShellFailure) obj;
                        if (builtinShellFailure3 == null) {
                            this.lastError = null;
                            this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                            r5 = r3;
                        } else {
                            if (!this.platform.paired()) {
                                r12 = r3;
                                if (!this.platform.paired()) {
                                    this._status.setValue(idleStatus());
                                    r11 = r12;
                                    c13441 = r11;
                                    Unit unit118 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit118;
                                }
                                r13 = r12;
                                if (Intrinsics.areEqual(this.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                    c13441.L$0 = r12;
                                    c13441.label = 5;
                                    objTurnOnWirelessDebugging = turnOnWirelessDebugging(c13441);
                                    if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r4 = r12;
                                    obj = objTurnOnWirelessDebugging;
                                    r5 = r4;
                                    if (((Boolean) obj).booleanValue()) {
                                        r13 = r4;
                                    }
                                    Unit unit119 = Unit.INSTANCE;
                                    c13441.unlock(null);
                                    return unit119;
                                }
                                this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                c13441.L$0 = r13;
                                c13441.label = 6;
                                objAttempt = attempt(c13441);
                                if (objAttempt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r1 = r13;
                                obj = objAttempt;
                                builtinShellFailure4 = (BuiltinShellFailure) obj;
                                if (builtinShellFailure4 == null) {
                                    this.lastError = null;
                                    this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                    c13441 = r1;
                                } else {
                                    failed(builtinShellFailure4);
                                    c13441 = r1;
                                }
                                Unit unit1110 = Unit.INSTANCE;
                                c13441.unlock(null);
                                return unit1110;
                            }
                            failed(builtinShellFailure3);
                            r5 = r3;
                        }
                        c13441 = r5;
                        Unit unit1111 = Unit.INSTANCE;
                        c13441.unlock(null);
                        return unit1111;
                    case 5:
                        Mutex mutex5 = (Mutex) c13441.L$0;
                        ResultKt.throwOnFailure(obj);
                        r4 = mutex5;
                        r5 = r4;
                        if (((Boolean) obj).booleanValue()) {
                            r13 = r4;
                            this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                            c13441.L$0 = r13;
                            c13441.label = 6;
                            objAttempt = attempt(c13441);
                            if (objAttempt == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r1 = r13;
                            obj = objAttempt;
                            builtinShellFailure4 = (BuiltinShellFailure) obj;
                            if (builtinShellFailure4 == null) {
                                this.lastError = null;
                                this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                                c13441 = r1;
                            } else {
                                failed(builtinShellFailure4);
                                c13441 = r1;
                            }
                        } else {
                            c13441 = r5;
                        }
                        Unit unit1112 = Unit.INSTANCE;
                        c13441.unlock(null);
                        return unit1112;
                    case 6:
                        Mutex mutex6 = (Mutex) c13441.L$0;
                        ResultKt.throwOnFailure(obj);
                        r1 = mutex6;
                        builtinShellFailure4 = (BuiltinShellFailure) obj;
                        if (builtinShellFailure4 == null) {
                            this.lastError = null;
                            this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                            c13441 = r1;
                        } else {
                            failed(builtinShellFailure4);
                            c13441 = r1;
                        }
                        Unit unit1113 = Unit.INSTANCE;
                        c13441.unlock(null);
                        return unit1113;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            c13441 = r6;
        }
    }

    private final void failed(BuiltinShellFailure failure) {
        int i;
        Long lDelayAfter;
        this._status.setValue(new BuiltinShellStatus.Failed(failure, null, 2, null));
        synchronized (this) {
            i = this.failures + 1;
            this.failures = i;
        }
        if (!BuiltinShellFailures.INSTANCE.retryable(failure) || (lDelayAfter = this.backoff.delayAfter(i)) == null) {
            return;
        }
        long jLongValue = lDelayAfter.longValue();
        synchronized (this) {
            this.retryJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new BuiltinShellEngine$failed$1$1$1(jLongValue, this, null), 3, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object attemptShizuku(Continuation<? super BuiltinShellFailure> continuation) {
        C13421 c13421;
        if (continuation instanceof C13421) {
            c13421 = (C13421) continuation;
            if ((c13421.label & Integer.MIN_VALUE) != 0) {
                c13421.label -= Integer.MIN_VALUE;
            } else {
                c13421 = new C13421(continuation);
            }
        } else {
            c13421 = new C13421(continuation);
        }
        Object objWithContext = c13421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13421.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objWithContext);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWithContext);
                }
                if (objWithContext != null) {
                    return null;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    BuiltinShellEngine builtinShellEngine = this;
                    this.platform.stopHelper();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                this.lastError = "helper handoff timed out (shizuku)";
                return BuiltinShellFailure.ShizukuBindFailed;
            }
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = this.io;
            BuiltinShellEngine$attemptShizuku$failure$1 builtinShellEngine$attemptShizuku$failure$1 = new BuiltinShellEngine$attemptShizuku$failure$1(this, null);
            c13421.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$attemptShizuku$failure$1, c13421);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            BuiltinShellFailure builtinShellFailure = (BuiltinShellFailure) objWithContext;
            if (builtinShellFailure != null) {
                this.lastError = "shizuku: " + builtinShellFailure.name();
                return builtinShellFailure;
            }
            long j = this.handoffTimeoutMs;
            C13432 c13432 = new C13432(null);
            c13421.label = 2;
            objWithContext = TimeoutKt.withTimeoutOrNull(j, c13432, c13421);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (objWithContext != null) {
                return null;
            }
            Result.Companion companion3 = Result.INSTANCE;
            BuiltinShellEngine builtinShellEngine2 = this;
            this.platform.stopHelper();
            Result.m9749constructorimpl(Unit.INSTANCE);
            this.lastError = "helper handoff timed out (shizuku)";
            return BuiltinShellFailure.ShizukuBindFailed;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.lastError = describe(e2);
            return BuiltinShellFailure.ShizukuBindFailed;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptShizuku$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptShizuku$2", f = "BuiltinShellEngine.kt", i = {}, l = {437}, m = "invokeSuspend", n = {}, s = {})
    static final class C13432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        int label;

        C13432(Continuation<? super C13432> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new C13432(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C13432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptShizuku$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BuiltinShellEngine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptShizuku$2$1", f = "BuiltinShellEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.L$0 != null);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.first(BuiltinShellEngine.this.helper, new AnonymousClass1(null), this);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object attemptRoot(Continuation<? super BuiltinShellFailure> continuation) {
        C13401 c13401;
        if (continuation instanceof C13401) {
            c13401 = (C13401) continuation;
            if ((c13401.label & Integer.MIN_VALUE) != 0) {
                c13401.label -= Integer.MIN_VALUE;
            } else {
                c13401 = new C13401(continuation);
            }
        } else {
            c13401 = new C13401(continuation);
        }
        Object objWithContext = c13401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13401.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objWithContext);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWithContext);
                }
                if (objWithContext != null) {
                    return null;
                }
                BuiltinShellFailure builtinShellFailure = BuiltinShellFailure.HelperStartFailed;
                this.lastError = "helper handoff timed out (root)";
                return builtinShellFailure;
            }
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = this.io;
            BuiltinShellEngine$attemptRoot$answer$1 builtinShellEngine$attemptRoot$answer$1 = new BuiltinShellEngine$attemptRoot$answer$1(this, null);
            c13401.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$attemptRoot$answer$1, c13401);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            SuAnswer suAnswer = (SuAnswer) objWithContext;
            if (suAnswer == null) {
                BuiltinShellFailure builtinShellFailure2 = BuiltinShellFailure.RootUnavailable;
                this.lastError = "su not found";
                return builtinShellFailure2;
            }
            this.platform.setRootAnswer(suAnswer);
            int i2 = WhenMappings.$EnumSwitchMapping$1[suAnswer.ordinal()];
            if (i2 == 1) {
                long j = this.handoffTimeoutMs;
                C13412 c13412 = new C13412(null);
                c13401.label = 2;
                objWithContext = TimeoutKt.withTimeoutOrNull(j, c13412, c13401);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objWithContext != null) {
                    return null;
                }
                BuiltinShellFailure builtinShellFailure3 = BuiltinShellFailure.HelperStartFailed;
                this.lastError = "helper handoff timed out (root)";
                return builtinShellFailure3;
            }
            if (i2 == 2) {
                BuiltinShellFailure builtinShellFailure4 = BuiltinShellFailure.RootDenied;
                this.lastError = "su denied";
                return builtinShellFailure4;
            }
            if (i2 == 3) {
                BuiltinShellFailure builtinShellFailure5 = BuiltinShellFailure.RootNoAnswer;
                this.lastError = "su did not answer";
                return builtinShellFailure5;
            }
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            BuiltinShellFailure builtinShellFailure6 = BuiltinShellFailure.RootNoShellUid;
            this.lastError = "su cannot switch to the shell uid";
            return builtinShellFailure6;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.lastError = describe(e2);
            return BuiltinShellFailure.Unknown;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptRoot$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptRoot$2", f = "BuiltinShellEngine.kt", i = {}, l = {456}, m = "invokeSuspend", n = {}, s = {})
    static final class C13412 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        int label;

        C13412(Continuation<? super C13412> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new C13412(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C13412) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptRoot$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BuiltinShellEngine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attemptRoot$2$1", f = "BuiltinShellEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.L$0 != null);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.first(BuiltinShellEngine.this.helper, new AnonymousClass1(null), this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attempt$2, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attempt$2", f = "BuiltinShellEngine.kt", i = {}, l = {465}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuiltinShellEngine.this.platform.launchHelper(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attempt$3, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attempt$3", f = "BuiltinShellEngine.kt", i = {}, l = {466}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attempt$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: BuiltinShellEngine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.BuiltinShellEngine$attempt$3$1", f = "BuiltinShellEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.L$0 != null);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.first(BuiltinShellEngine.this.helper, new AnonymousClass1(null), this);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[Catch: Exception -> 0x003a, AdbKeyUnreadableException -> 0x003c, AdbConnectionException -> 0x003e, CancellationException -> 0x0040, TRY_LEAVE, TryCatch #2 {AdbConnectionException -> 0x003e, AdbKeyUnreadableException -> 0x003c, CancellationException -> 0x0040, Exception -> 0x003a, blocks: (B:12:0x002a, B:35:0x006f, B:16:0x0036, B:30:0x005a, B:27:0x0046), top: B:47:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object attempt(Continuation<? super BuiltinShellFailure> continuation) {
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
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                }
                if (objWithTimeoutOrNull != null) {
                    return null;
                }
                BuiltinShellFailure builtinShellFailure = BuiltinShellFailure.HelperStartFailed;
                this.lastError = "helper handoff timed out";
                return builtinShellFailure;
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            CoroutineDispatcher coroutineDispatcher = this.io;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            anonymousClass1.label = 1;
            if (BuildersKt.withContext(coroutineDispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            long j = this.handoffTimeoutMs;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
            anonymousClass1.label = 2;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass3, anonymousClass1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (objWithTimeoutOrNull != null) {
                return null;
            }
            BuiltinShellFailure builtinShellFailure2 = BuiltinShellFailure.HelperStartFailed;
            this.lastError = "helper handoff timed out";
            return builtinShellFailure2;
        } catch (AdbConnectionException e) {
            this.lastError = describe(e);
            BuiltinShellFailure builtinShellFailureOfConnection = BuiltinShellFailures.INSTANCE.ofConnection(e.getReason());
            return (builtinShellFailureOfConnection != BuiltinShellFailure.ConnectFailed || this.platform.wifiConnected()) ? builtinShellFailureOfConnection : BuiltinShellFailure.NoWifi;
        } catch (AdbKeyUnreadableException e2) {
            this.lastError = describe(e2);
            return BuiltinShellFailure.KeyUnreadable;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            this.lastError = describe(e4);
            return BuiltinShellFailure.Unknown;
        }
    }

    private final String describe(Exception e) {
        String str;
        AdbPairingException.Reason reason;
        AdbConnectionException.Reason reason2;
        String simpleName = e.getClass().getSimpleName();
        AdbConnectionException adbConnectionException = e instanceof AdbConnectionException ? (AdbConnectionException) e : null;
        String str2 = "";
        if (adbConnectionException == null || (reason2 = adbConnectionException.getReason()) == null || (str = "(" + reason2 + ")") == null) {
            AdbPairingException adbPairingException = e instanceof AdbPairingException ? (AdbPairingException) e : null;
            str = (adbPairingException == null || (reason = adbPairingException.getReason()) == null) ? "" : "(" + reason + ")";
        }
        String message = e.getMessage();
        if (message != null) {
            String str3 = ": " + StringsKt.take(message, 200);
            if (str3 != null) {
                str2 = str3;
            }
        }
        return simpleName + str + str2;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public void startDiscovery() {
        synchronized (this) {
            Job job = this.discoveryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this._discovery.setValue(PairingDiscovery.Searching.INSTANCE);
            this.discoveryJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new BuiltinShellEngine$startDiscovery$1$1(this, null), 3, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public void stopDiscovery() {
        synchronized (this) {
            Job job = this.discoveryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.discoveryJob = null;
            Unit unit = Unit.INSTANCE;
        }
        this._discovery.setValue(PairingDiscovery.Idle.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6 A[Catch: Exception -> 0x003f, AdbPairingException -> 0x0042, CancellationException -> 0x0045, TRY_ENTER, TRY_LEAVE, TryCatch #2 {AdbPairingException -> 0x0042, CancellationException -> 0x0045, Exception -> 0x003f, blocks: (B:16:0x003a, B:42:0x00a6), top: B:57:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public Object startPairing(String str, Integer num, Continuation<? super Unit> continuation) {
        C13471 c13471;
        BuiltinShellFailure builtinShellFailureOfPairing;
        CoroutineDispatcher coroutineDispatcher;
        BuiltinShellEngine$startPairing$failure$1 builtinShellEngine$startPairing$failure$1;
        if (continuation instanceof C13471) {
            c13471 = (C13471) continuation;
            if ((c13471.label & Integer.MIN_VALUE) != 0) {
                c13471.label -= Integer.MIN_VALUE;
            } else {
                c13471 = new C13471(continuation);
            }
        } else {
            c13471 = new C13471(continuation);
        }
        Object objWithContext = c13471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13471.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                if (num == null) {
                    PairingDiscovery value = this._discovery.getValue();
                    PairingDiscovery.Found found = value instanceof PairingDiscovery.Found ? (PairingDiscovery.Found) value : null;
                    num = found != null ? Boxing.boxInt(found.getPort()) : null;
                    if (num == null) {
                        CoroutineDispatcher coroutineDispatcher2 = this.io;
                        BuiltinShellEngine$startPairing$target$1 builtinShellEngine$startPairing$target$1 = new BuiltinShellEngine$startPairing$target$1(this, null);
                        c13471.L$0 = str;
                        c13471.label = 1;
                        objWithContext = BuildersKt.withContext(coroutineDispatcher2, builtinShellEngine$startPairing$target$1, c13471);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                if (num == null) {
                    this.lastError = "pairing port not found";
                    this._status.setValue(new BuiltinShellStatus.Failed(BuiltinShellFailure.PairingWindowClosed, null, 2, null));
                    return Unit.INSTANCE;
                }
                coroutineDispatcher = this.io;
                builtinShellEngine$startPairing$failure$1 = new BuiltinShellEngine$startPairing$failure$1(this, num, str, null);
                c13471.L$0 = null;
                c13471.label = 2;
                if (BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$startPairing$failure$1, c13471) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                builtinShellFailureOfPairing = null;
                if (builtinShellFailureOfPairing != null) {
                    this._status.setValue(new BuiltinShellStatus.Failed(builtinShellFailureOfPairing, null, 2, null));
                    return Unit.INSTANCE;
                }
                this.platform.setPaired(true);
                stopDiscovery();
                c13471.L$0 = null;
                c13471.label = 3;
                if (retry(c13471) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                str = (String) c13471.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else if (i == 2) {
                ResultKt.throwOnFailure(objWithContext);
                builtinShellFailureOfPairing = null;
                if (builtinShellFailureOfPairing != null) {
                    this._status.setValue(new BuiltinShellStatus.Failed(builtinShellFailureOfPairing, null, 2, null));
                    return Unit.INSTANCE;
                }
                this.platform.setPaired(true);
                stopDiscovery();
                c13471.L$0 = null;
                c13471.label = 3;
                if (retry(c13471) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            return Unit.INSTANCE;
            num = (Integer) objWithContext;
            if (num == null) {
                this.lastError = "pairing port not found";
                this._status.setValue(new BuiltinShellStatus.Failed(BuiltinShellFailure.PairingWindowClosed, null, 2, null));
                return Unit.INSTANCE;
            }
            coroutineDispatcher = this.io;
            builtinShellEngine$startPairing$failure$1 = new BuiltinShellEngine$startPairing$failure$1(this, num, str, null);
            c13471.L$0 = null;
            c13471.label = 2;
            if (BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$startPairing$failure$1, c13471) == coroutine_suspended) {
                return coroutine_suspended;
            }
            builtinShellFailureOfPairing = null;
            if (builtinShellFailureOfPairing != null) {
                this._status.setValue(new BuiltinShellStatus.Failed(builtinShellFailureOfPairing, null, 2, null));
                return Unit.INSTANCE;
            }
            this.platform.setPaired(true);
            stopDiscovery();
            c13471.L$0 = null;
            c13471.label = 3;
            if (retry(c13471) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        } catch (AdbPairingException e) {
            this.lastError = describe(e);
            builtinShellFailureOfPairing = BuiltinShellFailures.INSTANCE.ofPairing(e.getReason());
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            this.lastError = describe(e3);
            builtinShellFailureOfPairing = BuiltinShellFailure.Unknown;
        }
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public Object retry(Continuation<? super Unit> continuation) {
        synchronized (this) {
            this.failures = 0;
            Job job = this.retryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.retryJob = null;
            this.pendingImmediate = false;
            Unit unit = Unit.INSTANCE;
        }
        BuiltinShellStatus value = this._status.getValue();
        if (this.platform.transport() != ShellTransport.Shizuku && (value instanceof BuiltinShellStatus.Failed) && ROOT_ASKABLE.contains(((BuiltinShellStatus.Failed) value).getReason())) {
            if (this.platform.requestRootStart()) {
                this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                return Unit.INSTANCE;
            }
            this.platform.setRootAnswer(null);
        }
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        if (wirelessDebuggingAutoOn != null) {
            wirelessDebuggingAutoOn.reset();
        }
        if (this.helper.getValue() != null) {
            this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
            return Unit.INSTANCE;
        }
        Object objLaunchOnce = launchOnce(continuation);
        return objLaunchOnce == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLaunchOnce : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public Object unpair(Continuation<? super Unit> continuation) throws Throwable {
        C13501 c13501;
        Mutex mutex;
        Mutex mutex2;
        if (continuation instanceof C13501) {
            c13501 = (C13501) continuation;
            if ((c13501.label & Integer.MIN_VALUE) != 0) {
                c13501.label -= Integer.MIN_VALUE;
            } else {
                c13501 = new C13501(continuation);
            }
        } else {
            c13501 = new C13501(continuation);
        }
        Object obj = c13501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13501.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                synchronized (this) {
                    Job job = this.retryJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.retryJob = null;
                    this.pendingImmediate = false;
                    Unit unit = Unit.INSTANCE;
                }
                mutex = this.launchLock;
                c13501.L$0 = mutex;
                c13501.label = 1;
                if (mutex.lock(null, c13501) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c13501.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        this.platform.setPaired(false);
                        this._status.setValue(BuiltinShellStatus.NotPaired.INSTANCE);
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) c13501.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            CoroutineDispatcher coroutineDispatcher = this.io;
            BuiltinShellEngine$unpair$3$1 builtinShellEngine$unpair$3$1 = new BuiltinShellEngine$unpair$3$1(this, null);
            c13501.L$0 = mutex;
            c13501.label = 2;
            if (BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$unpair$3$1, c13501) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex;
            this.platform.setPaired(false);
            this._status.setValue(BuiltinShellStatus.NotPaired.INSTANCE);
            Unit unit3 = Unit.INSTANCE;
            mutex2.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/BuiltinShellEngine$Companion;", "", "<init>", "()V", "ROOT_ASKABLE", "", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "getROOT_ASKABLE", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<BuiltinShellFailure> getROOT_ASKABLE() {
            return BuiltinShellEngine.ROOT_ASKABLE;
        }
    }
}
