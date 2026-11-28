package com.wangzan101.mika.core.device.shell;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190 H\u0086@¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J,\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100,2\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010-J,\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0,2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u00100J$\u00101\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00042\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0,H\u0082@¢\u0006\u0002\u00102R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/RecoveryPermissions;", "", "runner", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;", "store", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsentStore;", "packageName", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/device/shell/RecoveryConsentStore;Ljava/lang/String;)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "_autoFailed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;", "autoFailed", "Lkotlinx/coroutines/flow/StateFlow;", "getAutoFailed", "()Lkotlinx/coroutines/flow/StateFlow;", "set", "Lcom/wangzan101/mika/core/device/shell/PermissionResult;", PluginManifest.KIND_CAPABILITY, "on", "", "(Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyPending", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyWhenRunning", "", NotificationCompat.CATEGORY_STATUS, "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "active", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeAll", "restartAccessibility", "gapMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "shell", "capabilities", "", "(Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_COMMANDS, "c", "(Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAll", "(Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoveryPermissions {
    private final MutableStateFlow<Set<RecoveryCapability>> _autoFailed;
    private final StateFlow<Set<RecoveryCapability>> autoFailed;
    private final Mutex lock;
    private final String packageName;
    private final Function0<ShellCommandRunner> runner;
    private final RecoveryConsentStore store;

    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecoveryCapability.values().length];
            try {
                iArr[RecoveryCapability.RestoreAfterReboot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecoveryCapability.AutoWirelessDebugging.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecoveryCapability.BatteryWhitelist.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecoveryCapability.Accessibility.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$applyPending$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 1, 1, 1, 1}, l = {279, 172}, m = "applyPending", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "failure", "shell", "c"}, s = {"L$0", "L$0", "L$1", "L$2", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.applyPending(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$commands$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0}, l = {259}, m = RootControl.KEY_COMMANDS, n = {"on"}, s = {"Z$0"})
    static final class C13521 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C13521(Continuation<? super C13521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.commands(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$restartAccessibility$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 1, 1, 1, 1, 2, 3, 3, 3, 3, 3, 4}, l = {279, 211, 213, 214, 216}, m = "restartAccessibility", n = {"$this$withLock_u24default$iv", "gapMs", "$this$withLock_u24default$iv", "me", "shell", "gapMs", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "me", "shell", "current", "gapMs", "$this$withLock_u24default$iv"}, s = {"L$0", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0"})
    static final class C13531 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13531(Continuation<? super C13531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.restartAccessibility(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$revokeAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 1}, l = {279, 199}, m = "revokeAll", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C13541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13541(Continuation<? super C13541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.revokeAll(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 0, 1, 1, 1}, l = {238, 238}, m = "run", n = {"shell", "failure", "on", "shell", "failure", "on"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    static final class C13551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C13551(Continuation<? super C13551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.run(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$runAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0}, l = {267}, m = "runAll", n = {"shell", "cmd"}, s = {"L$0", "L$2"})
    static final class C13561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13561(Continuation<? super C13561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.runAll(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$set$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 0, 1, 1, 1}, l = {279, TarConstants.LF_OFFSET}, m = "set", n = {PluginManifest.KIND_CAPABILITY, "$this$withLock_u24default$iv", "on", PluginManifest.KIND_CAPABILITY, "$this$withLock_u24default$iv", "on"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    static final class C13571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C13571(Continuation<? super C13571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.set(null, false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecoveryPermissions(Function0<? extends ShellCommandRunner> runner, RecoveryConsentStore store, String packageName) {
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.runner = runner;
        this.store = store;
        this.packageName = packageName;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        MutableStateFlow<Set<RecoveryCapability>> MutableStateFlow = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this._autoFailed = MutableStateFlow;
        this.autoFailed = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<Set<RecoveryCapability>> getAutoFailed() {
        return this.autoFailed;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cc A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:35:0x00c2, B:37:0x00cc, B:38:0x00e5), top: B:47:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object set(RecoveryCapability recoveryCapability, boolean z, Continuation<? super PermissionResult> continuation) throws Throwable {
        C13571 c13571;
        Mutex mutex;
        Mutex mutex2;
        RecoveryCapability recoveryCapability2;
        boolean z2;
        PermissionResult.NoRunner noRunner;
        PermissionResult permissionResult;
        MutableStateFlow<Set<RecoveryCapability>> mutableStateFlow;
        Set<RecoveryCapability> value;
        if (continuation instanceof C13571) {
            c13571 = (C13571) continuation;
            if ((c13571.label & Integer.MIN_VALUE) != 0) {
                c13571.label -= Integer.MIN_VALUE;
            } else {
                c13571 = new C13571(continuation);
            }
        } else {
            c13571 = new C13571(continuation);
        }
        Object obj = c13571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13571.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.lock;
                c13571.L$0 = recoveryCapability;
                c13571.L$1 = mutex;
                c13571.Z$0 = z;
                c13571.label = 1;
                if (mutex.lock(null, c13571) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = c13571.Z$0;
                    mutex2 = (Mutex) c13571.L$1;
                    recoveryCapability2 = (RecoveryCapability) c13571.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        permissionResult = (PermissionResult) obj;
                        if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
                            RecoveryConsentStore recoveryConsentStore = this.store;
                            recoveryConsentStore.save(recoveryConsentStore.getConsent().getValue().chose(recoveryCapability2, z2).withApplied(recoveryCapability2, z2));
                            mutableStateFlow = this._autoFailed;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus(value, recoveryCapability2)));
                        }
                        mutex = mutex2;
                        noRunner = permissionResult;
                        mutex.unlock(null);
                        return noRunner;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                z = c13571.Z$0;
                Mutex mutex3 = (Mutex) c13571.L$1;
                RecoveryCapability recoveryCapability3 = (RecoveryCapability) c13571.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                recoveryCapability = recoveryCapability3;
            }
            RecoveryConsent value2 = this.store.getConsent().getValue();
            ShellCommandRunner shellCommandRunnerInvoke = this.runner.invoke();
            if (shellCommandRunnerInvoke != null) {
                List<? extends RecoveryCapability> listListOf = CollectionsKt.listOf(recoveryCapability);
                c13571.L$0 = recoveryCapability;
                c13571.L$1 = mutex;
                c13571.Z$0 = z;
                c13571.label = 2;
                Object objRun = run(shellCommandRunnerInvoke, listListOf, z, c13571);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                recoveryCapability2 = recoveryCapability;
                z2 = z;
                mutex2 = mutex;
                obj = objRun;
                permissionResult = (PermissionResult) obj;
                if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
                    RecoveryConsentStore recoveryConsentStore2 = this.store;
                    recoveryConsentStore2.save(recoveryConsentStore2.getConsent().getValue().chose(recoveryCapability2, z2).withApplied(recoveryCapability2, z2));
                    mutableStateFlow = this._autoFailed;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus(value, recoveryCapability2)));
                }
                mutex = mutex2;
                noRunner = permissionResult;
            } else if (z) {
                PermissionResult.NoRunner noRunner2 = PermissionResult.NoRunner.INSTANCE;
                this.store.save(value2.chose(recoveryCapability, true));
                noRunner = noRunner2;
            } else if (value2.isApplied(recoveryCapability)) {
                noRunner = PermissionResult.NoRunner.INSTANCE;
            } else {
                PermissionResult.Done done = PermissionResult.Done.INSTANCE;
                this.store.save(value2.chose(recoveryCapability, false));
                noRunner = done;
            }
            mutex.unlock(null);
            return noRunner;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x010d, TRY_LEAVE, TryCatch #1 {all -> 0x010d, blocks: (B:29:0x0093, B:31:0x0099, B:49:0x0102), top: B:60:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:13:0x0042, B:35:0x00bc, B:37:0x00c6, B:40:0x00dd, B:41:0x00df, B:43:0x00ee, B:45:0x00f7, B:44:0x00f3, B:24:0x006c, B:26:0x0076, B:27:0x007c), top: B:59:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:13:0x0042, B:35:0x00bc, B:37:0x00c6, B:40:0x00dd, B:41:0x00df, B:43:0x00ee, B:45:0x00f7, B:44:0x00f3, B:24:0x006c, B:26:0x0076, B:27:0x007c), top: B:59:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:13:0x0042, B:35:0x00bc, B:37:0x00c6, B:40:0x00dd, B:41:0x00df, B:43:0x00ee, B:45:0x00f7, B:44:0x00f3, B:24:0x006c, B:26:0x0076, B:27:0x007c), top: B:59:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b6 -> B:35:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object applyPending(kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.device.shell.PermissionResult> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.shell.RecoveryPermissions.applyPending(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPermissions$applyWhenRunning$4, reason: invalid class name */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3<BuiltinShellStatus, Boolean, Continuation<? super Pair<? extends BuiltinShellStatus, ? extends Boolean>>, Object>, SuspendFunction {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        public final Object invoke(BuiltinShellStatus builtinShellStatus, boolean z, Continuation<? super Pair<? extends BuiltinShellStatus, Boolean>> continuation) {
            return RecoveryPermissions.applyWhenRunning$lambda$6(builtinShellStatus, z, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(BuiltinShellStatus builtinShellStatus, Boolean bool, Continuation<? super Pair<? extends BuiltinShellStatus, ? extends Boolean>> continuation) {
            return invoke(builtinShellStatus, bool.booleanValue(), (Continuation<? super Pair<? extends BuiltinShellStatus, Boolean>>) continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object applyWhenRunning$default(RecoveryPermissions recoveryPermissions, Flow flow, Flow flow2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            flow2 = FlowKt.flowOf(true);
        }
        return recoveryPermissions.applyWhenRunning(flow, flow2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object applyWhenRunning$lambda$6(BuiltinShellStatus builtinShellStatus, boolean z, Continuation continuation) {
        return new Pair(builtinShellStatus, Boxing.boxBoolean(z));
    }

    public final Object applyWhenRunning(Flow<? extends BuiltinShellStatus> flow, Flow<Boolean> flow2, Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.combine(flow, flow2, AnonymousClass4.INSTANCE).collect(new FlowCollector() { // from class: com.wangzan101.mika.core.device.shell.RecoveryPermissions.applyWhenRunning.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Pair<? extends BuiltinShellStatus, Boolean>) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(Pair<? extends BuiltinShellStatus, Boolean> pair, Continuation<? super Unit> continuation2) throws Throwable {
                BuiltinShellStatus builtinShellStatusComponent1 = pair.component1();
                if (!pair.component2().booleanValue() || !Intrinsics.areEqual(builtinShellStatusComponent1, BuiltinShellStatus.Running.INSTANCE)) {
                    return Unit.INSTANCE;
                }
                Object objApplyPending = RecoveryPermissions.this.applyPending(continuation2);
                return objApplyPending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objApplyPending : Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object revokeAll(Continuation<? super PermissionResult> continuation) throws Throwable {
        C13541 c13541;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        PermissionResult.NoRunner noRunner;
        if (continuation instanceof C13541) {
            c13541 = (C13541) continuation;
            if ((c13541.label & Integer.MIN_VALUE) != 0) {
                c13541.label -= Integer.MIN_VALUE;
            } else {
                c13541 = new C13541(continuation);
            }
        } else {
            c13541 = new C13541(continuation);
        }
        Object obj = c13541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13541.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.lock;
                c13541.L$0 = mutex;
                c13541.label = 1;
                if (mutex.lock(null, c13541) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c13541.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        PermissionResult permissionResult = (PermissionResult) obj;
                        mutex = mutex2;
                        noRunner = permissionResult;
                        mutex.unlock(null);
                        return noRunner;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) c13541.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            RecoveryConsent value = this.store.getConsent().getValue();
            Set<RecoveryCapability> applied = value.getApplied();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : applied) {
                if (!((RecoveryCapability) obj2).getWritesSecureSettings()) {
                    arrayList.add(obj2);
                }
            }
            Set setPlus = SetsKt.plus((Set<? extends RecoveryCapability>) CollectionsKt.toSet(arrayList), RecoveryCapability.RestoreAfterReboot);
            this.store.save(RecoveryConsent.copy$default(value, SetsKt.emptySet(), null, 2, null));
            this._autoFailed.setValue(SetsKt.emptySet());
            ShellCommandRunner shellCommandRunnerInvoke = this.runner.invoke();
            if (shellCommandRunnerInvoke == null) {
                noRunner = PermissionResult.NoRunner.INSTANCE;
            } else {
                List<? extends RecoveryCapability> list = CollectionsKt.toList(setPlus);
                c13541.L$0 = mutex;
                c13541.label = 2;
                Object objRun = run(shellCommandRunnerInvoke, list, false, c13541);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Mutex mutex4 = mutex;
                obj = objRun;
                mutex2 = mutex4;
                PermissionResult permissionResult2 = (PermissionResult) obj;
                mutex = mutex2;
                noRunner = permissionResult2;
            }
            mutex.unlock(null);
            return noRunner;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00ff A[Catch: all -> 0x0096, Exception -> 0x009a, CancellationException -> 0x009e, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x009e, Exception -> 0x009a, all -> 0x0096, blocks: (B:39:0x0091, B:60:0x00f5, B:62:0x00ff, B:68:0x0120), top: B:98:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x011a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0120 A[Catch: all -> 0x0096, Exception -> 0x009a, CancellationException -> 0x009e, TRY_ENTER, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x009e, Exception -> 0x009a, all -> 0x0096, blocks: (B:39:0x0091, B:60:0x00f5, B:62:0x00ff, B:68:0x0120), top: B:98:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x013e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:75:0x0155 A[Catch: all -> 0x017b, Exception -> 0x017e, CancellationException -> 0x0181, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x0181, Exception -> 0x017e, all -> 0x017b, blocks: (B:72:0x0148, B:75:0x0155), top: B:101:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:89:0x018c A[Catch: all -> 0x007a, TryCatch #10 {all -> 0x007a, blocks: (B:16:0x003d, B:79:0x0177, B:87:0x0184, B:89:0x018c, B:90:0x0194, B:94:0x01a1, B:30:0x0075, B:66:0x011b, B:52:0x00c2, B:54:0x00cc, B:55:0x00d2, B:56:0x00da), top: B:97:0x002c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.wangzan101.mika.core.device.shell.RecoveryPermissions] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final Object restartAccessibility(long j, Continuation<? super PermissionResult> continuation) throws Throwable {
        C13531 c13531;
        String message;
        PermissionResult.Failed failed;
        ?? r2;
        PermissionResult.NoRunner noRunner;
        ?? r3;
        Mutex mutex;
        long j2;
        ShellCommandRunner shellCommandRunner;
        long j3;
        String str;
        Mutex mutex2;
        String str2;
        Object objRunAll;
        ShellCommandRunner shellCommandRunner2;
        Mutex mutex3;
        String str3;
        long j4;
        String str4;
        Mutex mutex4;
        PermissionResult permissionResult;
        Mutex mutex5;
        if (continuation instanceof C13531) {
            c13531 = (C13531) continuation;
            if ((c13531.label & Integer.MIN_VALUE) != 0) {
                c13531.label -= Integer.MIN_VALUE;
            } else {
                c13531 = new C13531(continuation);
            }
        } else {
            c13531 = new C13531(continuation);
        }
        C13531 c13532 = c13531;
        Object objRunAll2 = c13532.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = c13532.label;
        try {
            try {
                if (r4 == 0) {
                    ResultKt.throwOnFailure(objRunAll2);
                    Mutex mutex6 = this.lock;
                    c13532.L$0 = mutex6;
                    c13532.J$0 = j;
                    c13532.label = 1;
                    if (mutex6.lock(null, c13532) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = mutex6;
                    j2 = j;
                } else {
                    if (r4 != 1) {
                        if (r4 == 2) {
                            j3 = c13532.J$0;
                            shellCommandRunner = (ShellCommandRunner) c13532.L$2;
                            str = (String) c13532.L$1;
                            Mutex mutex7 = (Mutex) c13532.L$0;
                            try {
                                ResultKt.throwOnFailure(objRunAll2);
                                mutex2 = mutex7;
                                str2 = (String) objRunAll2;
                                if (!AccessibilityList.INSTANCE.contains(str2, str)) {
                                    List<String> listWriteAccessibility = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str2, str));
                                    c13532.L$0 = mutex2;
                                    c13532.L$1 = null;
                                    c13532.L$2 = null;
                                    c13532.label = 3;
                                    objRunAll2 = runAll(shellCommandRunner, listWriteAccessibility, c13532);
                                    if (objRunAll2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutex4 = mutex2;
                                    noRunner = (PermissionResult) objRunAll2;
                                    r2 = mutex4;
                                    r2.unlock(null);
                                    return noRunner;
                                }
                                List<String> listWriteAccessibility2 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.without(str2, str));
                                c13532.L$0 = mutex2;
                                c13532.L$1 = str;
                                c13532.L$2 = shellCommandRunner;
                                c13532.L$3 = str2;
                                c13532.J$0 = j3;
                                c13532.label = 4;
                                objRunAll = runAll(shellCommandRunner, listWriteAccessibility2, c13532);
                                if (objRunAll == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                shellCommandRunner2 = shellCommandRunner;
                                mutex3 = mutex2;
                                String str5 = str;
                                str3 = str2;
                                objRunAll2 = objRunAll;
                                j4 = j3;
                                str4 = str5;
                                permissionResult = (PermissionResult) objRunAll2;
                                if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
                                    NonCancellable nonCancellable = NonCancellable.INSTANCE;
                                    RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$1 = new RecoveryPermissions$restartAccessibility$2$1(j4, shellCommandRunner2, this, str4, str3, null);
                                    c13532.L$0 = mutex3;
                                    c13532.L$1 = null;
                                    c13532.L$2 = null;
                                    c13532.L$3 = null;
                                    c13532.label = 5;
                                    objRunAll2 = BuildersKt.withContext(nonCancellable, recoveryPermissions$restartAccessibility$2$1, c13532);
                                    if (objRunAll2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutex5 = mutex3;
                                    failed = (PermissionResult) objRunAll2;
                                    r3 = mutex5;
                                } else {
                                    noRunner = permissionResult;
                                    r2 = mutex3;
                                }
                                r2.unlock(null);
                                return noRunner;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                e = e2;
                                r4 = mutex7;
                                message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                failed = new PermissionResult.Failed(message);
                                r3 = r4;
                                noRunner = failed;
                                r2 = r3;
                                r2.unlock(null);
                                return noRunner;
                            } catch (Throwable th) {
                                th = th;
                                r4 = mutex7;
                                r4.unlock(null);
                                throw th;
                            }
                        }
                        if (r4 == 3) {
                            Mutex mutex8 = (Mutex) c13532.L$0;
                            ResultKt.throwOnFailure(objRunAll2);
                            mutex4 = mutex8;
                            noRunner = (PermissionResult) objRunAll2;
                            r2 = mutex4;
                            r2.unlock(null);
                            return noRunner;
                        }
                        if (r4 == 4) {
                            j4 = c13532.J$0;
                            String str6 = (String) c13532.L$3;
                            ShellCommandRunner shellCommandRunner3 = (ShellCommandRunner) c13532.L$2;
                            str4 = (String) c13532.L$1;
                            Mutex mutex9 = (Mutex) c13532.L$0;
                            try {
                                ResultKt.throwOnFailure(objRunAll2);
                                mutex3 = mutex9;
                                str3 = str6;
                                shellCommandRunner2 = shellCommandRunner3;
                                try {
                                    permissionResult = (PermissionResult) objRunAll2;
                                    if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
                                        noRunner = permissionResult;
                                        r2 = mutex3;
                                    } else {
                                        NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                                        RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$2 = new RecoveryPermissions$restartAccessibility$2$1(j4, shellCommandRunner2, this, str4, str3, null);
                                        c13532.L$0 = mutex3;
                                        c13532.L$1 = null;
                                        c13532.L$2 = null;
                                        c13532.L$3 = null;
                                        c13532.label = 5;
                                        objRunAll2 = BuildersKt.withContext(nonCancellable2, recoveryPermissions$restartAccessibility$2$2, c13532);
                                        if (objRunAll2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutex5 = mutex3;
                                    }
                                } catch (CancellationException e3) {
                                    throw e3;
                                } catch (Exception e4) {
                                    e = e4;
                                    r4 = mutex3;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = e.getClass().getSimpleName();
                                    }
                                    Intrinsics.checkNotNull(message);
                                    failed = new PermissionResult.Failed(message);
                                    r3 = r4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r4 = mutex3;
                                    r4.unlock(null);
                                    throw th;
                                }
                            } catch (CancellationException e5) {
                                throw e5;
                            } catch (Exception e6) {
                                e = e6;
                                r4 = mutex9;
                                message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                failed = new PermissionResult.Failed(message);
                                r3 = r4;
                                noRunner = failed;
                                r2 = r3;
                                r2.unlock(null);
                                return noRunner;
                            } catch (Throwable th3) {
                                th = th3;
                                r4 = mutex9;
                                r4.unlock(null);
                                throw th;
                            }
                            r2.unlock(null);
                            return noRunner;
                        }
                        if (r4 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Mutex mutex10 = (Mutex) c13532.L$0;
                        ResultKt.throwOnFailure(objRunAll2);
                        mutex5 = mutex10;
                        failed = (PermissionResult) objRunAll2;
                        r3 = mutex5;
                        noRunner = failed;
                        r2 = r3;
                        r2.unlock(null);
                        return noRunner;
                    }
                    j2 = c13532.J$0;
                    Mutex mutex11 = (Mutex) c13532.L$0;
                    ResultKt.throwOnFailure(objRunAll2);
                    mutex = mutex11;
                }
                ShellCommandRunner shellCommandRunnerInvoke = this.runner.invoke();
                if (shellCommandRunnerInvoke == null) {
                    noRunner = PermissionResult.NoRunner.INSTANCE;
                    r2 = mutex;
                } else {
                    String strAccessibilityService = PermissionCommands.INSTANCE.accessibilityService(this.packageName);
                    c13532.L$0 = mutex;
                    c13532.L$1 = strAccessibilityService;
                    c13532.L$2 = shellCommandRunnerInvoke;
                    c13532.J$0 = j2;
                    c13532.label = 2;
                    Object objExec = shellCommandRunnerInvoke.exec(PermissionCommands.READ_ACCESSIBILITY, c13532);
                    if (objExec == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Mutex mutex12 = mutex;
                    shellCommandRunner = shellCommandRunnerInvoke;
                    objRunAll2 = objExec;
                    j3 = j2;
                    str = strAccessibilityService;
                    mutex2 = mutex12;
                    str2 = (String) objRunAll2;
                    if (!AccessibilityList.INSTANCE.contains(str2, str)) {
                        List<String> listWriteAccessibility3 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str2, str));
                        c13532.L$0 = mutex2;
                        c13532.L$1 = null;
                        c13532.L$2 = null;
                        c13532.label = 3;
                        objRunAll2 = runAll(shellCommandRunner, listWriteAccessibility3, c13532);
                        if (objRunAll2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex4 = mutex2;
                        noRunner = (PermissionResult) objRunAll2;
                        r2 = mutex4;
                    } else {
                        List<String> listWriteAccessibility4 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.without(str2, str));
                        c13532.L$0 = mutex2;
                        c13532.L$1 = str;
                        c13532.L$2 = shellCommandRunner;
                        c13532.L$3 = str2;
                        c13532.J$0 = j3;
                        c13532.label = 4;
                        objRunAll = runAll(shellCommandRunner, listWriteAccessibility4, c13532);
                        if (objRunAll == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        shellCommandRunner2 = shellCommandRunner;
                        mutex3 = mutex2;
                        String str7 = str;
                        str3 = str2;
                        objRunAll2 = objRunAll;
                        j4 = j3;
                        str4 = str7;
                        permissionResult = (PermissionResult) objRunAll2;
                        if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
                            noRunner = permissionResult;
                            r2 = mutex3;
                        } else {
                            NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                            RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$3 = new RecoveryPermissions$restartAccessibility$2$1(j4, shellCommandRunner2, this, str4, str3, null);
                            c13532.L$0 = mutex3;
                            c13532.L$1 = null;
                            c13532.L$2 = null;
                            c13532.L$3 = null;
                            c13532.label = 5;
                            objRunAll2 = BuildersKt.withContext(nonCancellable3, recoveryPermissions$restartAccessibility$2$3, c13532);
                            if (objRunAll2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutex5 = mutex3;
                            failed = (PermissionResult) objRunAll2;
                            r3 = mutex5;
                            noRunner = failed;
                            r2 = r3;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (CancellationException e7) {
            throw e7;
        } catch (Exception e8) {
            e = e8;
        }
        r2.unlock(null);
        return noRunner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b3 -> B:38:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(com.wangzan101.mika.core.device.shell.ShellCommandRunner r11, java.util.List<? extends com.wangzan101.mika.core.device.shell.RecoveryCapability> r12, boolean r13, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.device.shell.PermissionResult> r14) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.shell.RecoveryPermissions.run(com.wangzan101.mika.core.device.shell.ShellCommandRunner, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object commands(ShellCommandRunner shellCommandRunner, RecoveryCapability recoveryCapability, boolean z, Continuation<? super List<String>> continuation) {
        C13521 c13521;
        if (continuation instanceof C13521) {
            c13521 = (C13521) continuation;
            if ((c13521.label & Integer.MIN_VALUE) != 0) {
                c13521.label -= Integer.MIN_VALUE;
            } else {
                c13521 = new C13521(continuation);
            }
        } else {
            c13521 = new C13521(continuation);
        }
        Object objExec = c13521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13521.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExec);
            int i2 = WhenMappings.$EnumSwitchMapping$0[recoveryCapability.ordinal()];
            if (i2 == 1 || i2 == 2) {
                if (z) {
                    return CollectionsKt.listOf(PermissionCommands.INSTANCE.grantWriteSecureSettings(this.packageName));
                }
                EnumEntries<RecoveryCapability> entries = RecoveryCapability.getEntries();
                if (!(entries instanceof Collection) || !entries.isEmpty()) {
                    for (RecoveryCapability recoveryCapability2 : entries) {
                        if (recoveryCapability2 != recoveryCapability && recoveryCapability2.getWritesSecureSettings() && this.store.getConsent().getValue().isApplied(recoveryCapability2)) {
                            return CollectionsKt.emptyList();
                        }
                    }
                }
                return CollectionsKt.listOf(PermissionCommands.INSTANCE.revokeWriteSecureSettings(this.packageName));
            }
            if (i2 == 3) {
                PermissionCommands permissionCommands = PermissionCommands.INSTANCE;
                String str = this.packageName;
                return CollectionsKt.listOf(z ? permissionCommands.whitelistAdd(str) : permissionCommands.whitelistRemove(str));
            }
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            c13521.Z$0 = z;
            c13521.label = 1;
            objExec = shellCommandRunner.exec(PermissionCommands.READ_ACCESSIBILITY, c13521);
            if (objExec == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c13521.Z$0;
            ResultKt.throwOnFailure(objExec);
        }
        String str2 = (String) objExec;
        String strAccessibilityService = PermissionCommands.INSTANCE.accessibilityService(this.packageName);
        PermissionCommands permissionCommands2 = PermissionCommands.INSTANCE;
        AccessibilityList accessibilityList = AccessibilityList.INSTANCE;
        return permissionCommands2.writeAccessibility(z ? accessibilityList.with(str2, strAccessibilityService) : accessibilityList.without(str2, strAccessibilityService));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006c -> B:12:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runAll(com.wangzan101.mika.core.device.shell.ShellCommandRunner r6, java.util.List<java.lang.String> r7, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.device.shell.PermissionResult> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.wangzan101.mika.core.device.shell.RecoveryPermissions.C13561
            if (r0 == 0) goto L14
            r0 = r8
            com.wangzan101.mika.core.device.shell.RecoveryPermissions$runAll$1 r0 = (com.wangzan101.mika.core.device.shell.RecoveryPermissions.C13561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.wangzan101.mika.core.device.shell.RecoveryPermissions$runAll$1 r0 = new com.wangzan101.mika.core.device.shell.RecoveryPermissions$runAll$1
            r0.<init>(r8)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L43
            if (r1 != r2) goto L3b
            java.lang.Object r6 = r0.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.L$1
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r1 = r0.L$0
            com.wangzan101.mika.core.device.shell.ShellCommandRunner r1 = (com.wangzan101.mika.core.device.shell.ShellCommandRunner) r1
            kotlin.ResultKt.throwOnFailure(r5)
            r4 = r7
            r7 = r6
            r6 = r1
        L38:
            r1 = r0
            r0 = r4
            goto L70
        L3b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L43:
            kotlin.ResultKt.throwOnFailure(r5)
            java.util.Iterator r5 = r7.iterator()
            r7 = r5
        L4b:
            boolean r5 = r7.hasNext()
            if (r5 == 0) goto Lab
            java.lang.Object r5 = r7.next()
            java.lang.String r5 = (java.lang.String) r5
            com.wangzan101.mika.core.device.shell.PermissionCommands r1 = com.wangzan101.mika.core.device.shell.PermissionCommands.INSTANCE
            java.lang.String r1 = r1.checked(r5)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r5
            r0.label = r2
            java.lang.Object r1 = r6.exec(r1, r0)
            if (r1 != r8) goto L6c
            return r8
        L6c:
            r4 = r7
            r7 = r5
            r5 = r1
            goto L38
        L70:
            java.lang.String r5 = (java.lang.String) r5
            com.wangzan101.mika.core.device.shell.PermissionCommands r3 = com.wangzan101.mika.core.device.shell.PermissionCommands.INSTANCE
            java.lang.Integer r3 = r3.exitCode(r5)
            if (r3 != 0) goto L7b
            goto L81
        L7b:
            int r3 = r3.intValue()
            if (r3 == 0) goto La8
        L81:
            com.wangzan101.mika.core.device.shell.PermissionResult$Failed r6 = new com.wangzan101.mika.core.device.shell.PermissionResult$Failed
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.CharSequence r5 = kotlin.text.StringsKt.trim(r5)
            java.lang.String r5 = r5.toString()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r8 = ": "
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r5 = r7.append(r5)
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            return r6
        La8:
            r7 = r0
            r0 = r1
            goto L4b
        Lab:
            com.wangzan101.mika.core.device.shell.PermissionResult$Done r5 = com.wangzan101.mika.core.device.shell.PermissionResult.Done.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.shell.RecoveryPermissions.runAll(com.wangzan101.mika.core.device.shell.ShellCommandRunner, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
