package com.wangzan101.mika.core.device;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0011\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@¢\u0006\u0002\u0010\u0015J$\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082@¢\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082@¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u0010\u000fJ$\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u001fH\u0082@¢\u0006\u0002\u0010 JN\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020#0)2\b\b\u0002\u0010*\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/device/DeviceAccess;", "", "port", "Lcom/wangzan101/mika/core/device/DeviceAccessPort;", "store", "Lcom/wangzan101/mika/core/device/DeviceAccessStore;", "pollMs", "", "waitMs", "<init>", "(Lcom/wangzan101/mika/core/device/DeviceAccessPort;Lcom/wangzan101/mika/core/device/DeviceAccessStore;JJ)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "state", "Lcom/wangzan101/mika/core/device/DeviceAccessResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wake", "unlock", "authorized", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unlockLocal", "unlockUsing", "local", "(ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepare", "read", "Lcom/wangzan101/mika/core/device/DeviceState;", "await", "done", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", NotificationCompat.CATEGORY_STATUS, "", "s", "storedKind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "detectedKind", "keyguardDiagnostics", "", "performedUnlock", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceAccess {
    private final Mutex mutex;
    private final long pollMs;
    private final DeviceAccessPort port;
    private final DeviceAccessStore store;
    private final long waitMs;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.DeviceAccess$await$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {0, 0, 1, 1, 2, 2}, l = {184, 185, 185}, m = "await", n = {"done", "waited", "done", "waited", "done", "waited"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.await(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.DeviceAccess$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {}, l = {174, 175}, m = "prepare", n = {}, s = {})
    static final class C13351 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13351(Continuation<? super C13351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.prepare(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.DeviceAccess$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {}, l = {181}, m = "read", n = {}, s = {})
    static final class C13361 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13361(Continuation<? super C13361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.read(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.DeviceAccess$state$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {}, l = {72}, m = "state", n = {}, s = {})
    static final class C13371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13371(Continuation<? super C13371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.state(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 16, 16, 16, 16, 17, 18, 19, 20, 20, 20, 21, 21, 22, 22, 22}, l = {199, 94, 95, 100, 100, 102, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 124, 128, 134, 139, 141, 145, 149, 150, TarConstants.LF_OFFSET, 158, 160, 161, 162, 166}, m = "unlockUsing", n = {"authorized", "$this$withLock_u24default$iv", "local", "authorized", "$this$withLock_u24default$iv", "local", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "local", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "local", "$this$withLock_u24default$iv", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "local", "woke", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "local", "woke", "wasSecure", "$this$withLock_u24default$iv", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "local", "woke", "wasSecure", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "local", "revealed", "fallbackTried", "waited", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "current", "local", "revealed", "fallbackTried", "waited", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "local", "targetReady", "revealed", "fallbackTried", "waited", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "local", "targetReady", "revealed", "fallbackTried", "waited", "authorized", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "local", "targetReady", "revealed", "fallbackTried", "waited", "authorized", "$this$withLock_u24default$iv", "it", "local", "$this$withLock_u24default$iv", "it", "current", "$this$withLock_u24default$iv", "it", "detected", "current", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "$this$withLock_u24default$iv", "it", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "Z$1", "L$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "Z$1", "L$0", "L$1", "L$2", "L$4", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$4", "L$5", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$4", "Z$0", "Z$1", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$4", "Z$0", "Z$1", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$4", "Z$0", "Z$1", "I$0", "I$1", "J$0", "L$0", "L$1", "L$3", "Z$0", "L$0", "L$2", "L$3", "L$0", "L$2", "L$3", "L$4", "L$0", "L$0", "L$0", "L$0", "L$1", "L$3", "L$0", "L$2", "L$0", "L$1", "L$3"})
    static final class C13381 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C13381(Continuation<? super C13381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.unlockUsing(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.DeviceAccess$wake$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {0, 1, 2, 3, 4, 5}, l = {199, 77, 78, 80, 80, 81}, m = "wake", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
    static final class C13391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13391(Continuation<? super C13391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.wake(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlock$lambda$4() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlockLocal$lambda$5() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wake$lambda$3$lambda$0() {
        return true;
    }

    public DeviceAccess(DeviceAccessPort port, DeviceAccessStore store, long j, long j2) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(store, "store");
        this.port = port;
        this.store = store;
        this.pollMs = j;
        this.waitMs = j2;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ DeviceAccess(DeviceAccessPort deviceAccessPort, DeviceAccessStore deviceAccessStore, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(deviceAccessPort, deviceAccessStore, (i & 4) != 0 ? 150L : j, (i & 8) != 0 ? 5000L : j2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object state(Continuation<? super DeviceAccessResult> continuation) {
        C13371 c13371;
        if (continuation instanceof C13371) {
            c13371 = (C13371) continuation;
            if ((c13371.label & Integer.MIN_VALUE) != 0) {
                c13371.label -= Integer.MIN_VALUE;
            } else {
                c13371 = new C13371(continuation);
            }
        } else {
            c13371 = new C13371(continuation);
        }
        Object obj = c13371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13371.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c13371.label = 1;
            obj = read(c13371);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        DeviceState deviceState = (DeviceState) obj;
        return result$default(this, deviceState == null ? "device_unavailable" : "state", deviceState, null, null, null, false, 60, null);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9 A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #3 {all -> 0x006f, blocks: (B:22:0x0059, B:57:0x00f7, B:59:0x00ff, B:65:0x0126, B:25:0x0062, B:28:0x006b, B:40:0x00a3, B:43:0x00a9), top: B:85:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba A[Catch: all -> 0x015b, TryCatch #1 {all -> 0x015b, blocks: (B:69:0x0138, B:71:0x013d, B:75:0x0148, B:46:0x00b5, B:48:0x00ba, B:50:0x00cd, B:52:0x00d3, B:53:0x00e8), top: B:86:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd A[Catch: all -> 0x015b, TryCatch #1 {all -> 0x015b, blocks: (B:69:0x0138, B:71:0x013d, B:75:0x0148, B:46:0x00b5, B:48:0x00ba, B:50:0x00cd, B:52:0x00d3, B:53:0x00e8), top: B:86:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3 A[Catch: all -> 0x015b, TryCatch #1 {all -> 0x015b, blocks: (B:69:0x0138, B:71:0x013d, B:75:0x0148, B:46:0x00b5, B:48:0x00ba, B:50:0x00cd, B:52:0x00d3, B:53:0x00e8), top: B:86:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #1 {all -> 0x015b, blocks: (B:69:0x0138, B:71:0x013d, B:75:0x0148, B:46:0x00b5, B:48:0x00ba, B:50:0x00cd, B:52:0x00d3, B:53:0x00e8), top: B:86:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #3 {all -> 0x006f, blocks: (B:22:0x0059, B:57:0x00f7, B:59:0x00ff, B:65:0x0126, B:25:0x0062, B:28:0x006b, B:40:0x00a3, B:43:0x00a9), top: B:85:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x010f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0126 A[Catch: all -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x006f, blocks: (B:22:0x0059, B:57:0x00f7, B:59:0x00ff, B:65:0x0126, B:25:0x0062, B:28:0x006b, B:40:0x00a3, B:43:0x00a9), top: B:85:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0136 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0137  */
    /* JADX WARN: Code duplicated, block: B:71:0x013d A[Catch: all -> 0x015b, TryCatch #1 {all -> 0x015b, blocks: (B:69:0x0138, B:71:0x013d, B:75:0x0148, B:46:0x00b5, B:48:0x00ba, B:50:0x00cd, B:52:0x00d3, B:53:0x00e8), top: B:86:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.wangzan101.mika.core.device.DeviceAccess] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.wangzan101.mika.core.device.DeviceAccess, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.wangzan101.mika.core.device.DeviceAccess$wake$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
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
    public final Object wake(Continuation<? super DeviceAccessResult> continuation) throws Throwable {
        ?? c13391;
        ?? r1;
        Object objPrepare;
        ?? r4;
        DeviceAccessResult deviceAccessResultResult$default;
        ?? r5;
        ?? r11;
        DeviceState deviceState;
        ?? r6;
        ?? r12;
        ?? r13;
        ?? r2;
        ?? r7;
        ?? r14;
        DeviceState deviceState2;
        String str;
        if (continuation instanceof C13391) {
            C13391 c13392 = (C13391) continuation;
            if ((c13392.label & Integer.MIN_VALUE) != 0) {
                c13392.label -= Integer.MIN_VALUE;
                c13391 = c13392;
            } else {
                c13391 = new C13391(continuation);
            }
        } else {
            c13391 = new C13391(continuation);
        }
        Object objWake = c13391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r8 = c13391.label;
        String str2 = "wake_failed";
        try {
            try {
                switch (r8) {
                    case 0:
                        ResultKt.throwOnFailure(objWake);
                        ?? r3 = this.mutex;
                        c13391.L$0 = r3;
                        c13391.label = 1;
                        Object objLock = r3.lock(null, c13391);
                        r1 = r3;
                        if (objLock == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        try {
                            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(DeviceAccess.wake$lambda$3$lambda$0());
                                }
                            };
                            c13391.L$0 = r1;
                            c13391.label = 2;
                            objPrepare = prepare(false, function0, c13391);
                            if (objPrepare == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r4 = r1;
                            objWake = objPrepare;
                            deviceAccessResultResult$default = (DeviceAccessResult) objWake;
                            if (deviceAccessResultResult$default != null) {
                                r7 = r4;
                            } else {
                                c13391.L$0 = r4;
                                c13391.label = 3;
                                objWake = read(c13391);
                                r5 = r4;
                                if (objWake == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r11 = r5;
                                try {
                                    deviceState = (DeviceState) objWake;
                                    if (deviceState == null) {
                                        deviceAccessResultResult$default = result$default(this, "device_unavailable", null, null, null, null, false, 62, null);
                                        r14 = r11;
                                    } else if (deviceState.getInteractive()) {
                                        deviceAccessResultResult$default = result$default(this, "awake", deviceState, null, null, null, false, 60, null);
                                        r14 = r11;
                                    } else {
                                        ?? r9 = this.port;
                                        c13391.L$0 = r11;
                                        c13391.label = 4;
                                        objWake = r9.wake(c13391);
                                        if (objWake == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r6 = r11;
                                        if (((Boolean) objWake).booleanValue()) {
                                            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda6
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(DeviceAccess.wake$lambda$3$lambda$2((DeviceState) obj));
                                                }
                                            };
                                            c13391.L$0 = r6;
                                            c13391.label = 6;
                                            objWake = await(function1, c13391);
                                            if (objWake == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r12 = r6;
                                            deviceState2 = (DeviceState) objWake;
                                            if (deviceState2 == null && deviceState2.getInteractive()) {
                                                str = "awake";
                                            } else {
                                                str = "wake_failed";
                                            }
                                            deviceAccessResultResult$default = result$default(this, str, deviceState2, null, null, null, false, 60, null);
                                            r14 = r12;
                                        } else {
                                            c13391.L$0 = r6;
                                            c13391.L$1 = "wake_failed";
                                            c13391.L$2 = this;
                                            c13391.label = 5;
                                            objWake = read(c13391);
                                            if (objWake == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r13 = this;
                                            r2 = r6;
                                            deviceAccessResultResult$default = result$default(r13, str2, (DeviceState) objWake, null, null, null, false, 60, null);
                                            r7 = r2;
                                        }
                                    }
                                    r7 = r14;
                                } catch (Throwable th) {
                                    th = th;
                                    c13391 = r11;
                                    c13391.unlock(null);
                                    throw th;
                                }
                            }
                            r7.unlock(null);
                            return deviceAccessResultResult$default;
                        } catch (Throwable th2) {
                            th = th2;
                            c13391 = r1;
                            c13391.unlock(null);
                            throw th;
                        }
                    case 1:
                        Mutex mutex = (Mutex) c13391.L$0;
                        ResultKt.throwOnFailure(objWake);
                        r1 = mutex;
                        Function0 function2 = new Function0() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(DeviceAccess.wake$lambda$3$lambda$0());
                            }
                        };
                        c13391.L$0 = r1;
                        c13391.label = 2;
                        objPrepare = prepare(false, function2, c13391);
                        if (objPrepare == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r4 = r1;
                        objWake = objPrepare;
                        deviceAccessResultResult$default = (DeviceAccessResult) objWake;
                        if (deviceAccessResultResult$default != null) {
                            r7 = r4;
                        } else {
                            c13391.L$0 = r4;
                            c13391.label = 3;
                            objWake = read(c13391);
                            r5 = r4;
                            if (objWake == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r11 = r5;
                            deviceState = (DeviceState) objWake;
                            if (deviceState == null) {
                                deviceAccessResultResult$default = result$default(this, "device_unavailable", null, null, null, null, false, 62, null);
                                r14 = r11;
                            } else if (deviceState.getInteractive()) {
                                deviceAccessResultResult$default = result$default(this, "awake", deviceState, null, null, null, false, 60, null);
                                r14 = r11;
                            } else {
                                ?? r10 = this.port;
                                c13391.L$0 = r11;
                                c13391.label = 4;
                                objWake = r10.wake(c13391);
                                if (objWake == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r6 = r11;
                                if (((Boolean) objWake).booleanValue()) {
                                    c13391.L$0 = r6;
                                    c13391.L$1 = "wake_failed";
                                    c13391.L$2 = this;
                                    c13391.label = 5;
                                    objWake = read(c13391);
                                    if (objWake == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r13 = this;
                                    r2 = r6;
                                    deviceAccessResultResult$default = result$default(r13, str2, (DeviceState) objWake, null, null, null, false, 60, null);
                                    r7 = r2;
                                } else {
                                    Function1 function3 = new Function1() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(DeviceAccess.wake$lambda$3$lambda$2((DeviceState) obj));
                                        }
                                    };
                                    c13391.L$0 = r6;
                                    c13391.label = 6;
                                    objWake = await(function3, c13391);
                                    if (objWake == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r12 = r6;
                                    deviceState2 = (DeviceState) objWake;
                                    if (deviceState2 == null) {
                                        str = "wake_failed";
                                    } else {
                                        str = "wake_failed";
                                    }
                                    deviceAccessResultResult$default = result$default(this, str, deviceState2, null, null, null, false, 60, null);
                                    r14 = r12;
                                }
                            }
                            r7 = r14;
                        }
                        r7.unlock(null);
                        return deviceAccessResultResult$default;
                    case 2:
                        Mutex mutex2 = (Mutex) c13391.L$0;
                        ResultKt.throwOnFailure(objWake);
                        r4 = mutex2;
                        deviceAccessResultResult$default = (DeviceAccessResult) objWake;
                        if (deviceAccessResultResult$default != null) {
                            r7 = r4;
                        } else {
                            c13391.L$0 = r4;
                            c13391.label = 3;
                            objWake = read(c13391);
                            r5 = r4;
                            if (objWake == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r11 = r5;
                            deviceState = (DeviceState) objWake;
                            if (deviceState == null) {
                                deviceAccessResultResult$default = result$default(this, "device_unavailable", null, null, null, null, false, 62, null);
                                r14 = r11;
                            } else if (deviceState.getInteractive()) {
                                deviceAccessResultResult$default = result$default(this, "awake", deviceState, null, null, null, false, 60, null);
                                r14 = r11;
                            } else {
                                ?? r15 = this.port;
                                c13391.L$0 = r11;
                                c13391.label = 4;
                                objWake = r15.wake(c13391);
                                if (objWake == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r6 = r11;
                                if (((Boolean) objWake).booleanValue()) {
                                    c13391.L$0 = r6;
                                    c13391.L$1 = "wake_failed";
                                    c13391.L$2 = this;
                                    c13391.label = 5;
                                    objWake = read(c13391);
                                    if (objWake == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r13 = this;
                                    r2 = r6;
                                    deviceAccessResultResult$default = result$default(r13, str2, (DeviceState) objWake, null, null, null, false, 60, null);
                                    r7 = r2;
                                } else {
                                    Function1 function4 = new Function1() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(DeviceAccess.wake$lambda$3$lambda$2((DeviceState) obj));
                                        }
                                    };
                                    c13391.L$0 = r6;
                                    c13391.label = 6;
                                    objWake = await(function4, c13391);
                                    if (objWake == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r12 = r6;
                                    deviceState2 = (DeviceState) objWake;
                                    if (deviceState2 == null) {
                                        str = "wake_failed";
                                    } else {
                                        str = "wake_failed";
                                    }
                                    deviceAccessResultResult$default = result$default(this, str, deviceState2, null, null, null, false, 60, null);
                                    r14 = r12;
                                }
                            }
                            r7 = r14;
                        }
                        r7.unlock(null);
                        return deviceAccessResultResult$default;
                    case 3:
                        Mutex mutex3 = (Mutex) c13391.L$0;
                        ResultKt.throwOnFailure(objWake);
                        r5 = mutex3;
                        r11 = r5;
                        deviceState = (DeviceState) objWake;
                        if (deviceState == null) {
                            deviceAccessResultResult$default = result$default(this, "device_unavailable", null, null, null, null, false, 62, null);
                            r14 = r11;
                        } else if (deviceState.getInteractive()) {
                            deviceAccessResultResult$default = result$default(this, "awake", deviceState, null, null, null, false, 60, null);
                            r14 = r11;
                        } else {
                            ?? r16 = this.port;
                            c13391.L$0 = r11;
                            c13391.label = 4;
                            objWake = r16.wake(c13391);
                            if (objWake == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r6 = r11;
                            if (((Boolean) objWake).booleanValue()) {
                                c13391.L$0 = r6;
                                c13391.L$1 = "wake_failed";
                                c13391.L$2 = this;
                                c13391.label = 5;
                                objWake = read(c13391);
                                if (objWake == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r13 = this;
                                r2 = r6;
                                deviceAccessResultResult$default = result$default(r13, str2, (DeviceState) objWake, null, null, null, false, 60, null);
                                r7 = r2;
                                r7.unlock(null);
                                return deviceAccessResultResult$default;
                            }
                            Function1 function5 = new Function1() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(DeviceAccess.wake$lambda$3$lambda$2((DeviceState) obj));
                                }
                            };
                            c13391.L$0 = r6;
                            c13391.label = 6;
                            objWake = await(function5, c13391);
                            if (objWake == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r12 = r6;
                            deviceState2 = (DeviceState) objWake;
                            if (deviceState2 == null) {
                                str = "wake_failed";
                            } else {
                                str = "wake_failed";
                            }
                            deviceAccessResultResult$default = result$default(this, str, deviceState2, null, null, null, false, 60, null);
                            r14 = r12;
                        }
                        r7 = r14;
                        r7.unlock(null);
                        return deviceAccessResultResult$default;
                    case 4:
                        Mutex mutex4 = (Mutex) c13391.L$0;
                        ResultKt.throwOnFailure(objWake);
                        r6 = mutex4;
                        if (((Boolean) objWake).booleanValue()) {
                            c13391.L$0 = r6;
                            c13391.L$1 = "wake_failed";
                            c13391.L$2 = this;
                            c13391.label = 5;
                            objWake = read(c13391);
                            if (objWake == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r13 = this;
                            r2 = r6;
                            deviceAccessResultResult$default = result$default(r13, str2, (DeviceState) objWake, null, null, null, false, 60, null);
                            r7 = r2;
                            r7.unlock(null);
                            return deviceAccessResultResult$default;
                        }
                        Function1 function6 = new Function1() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(DeviceAccess.wake$lambda$3$lambda$2((DeviceState) obj));
                            }
                        };
                        c13391.L$0 = r6;
                        c13391.label = 6;
                        objWake = await(function6, c13391);
                        if (objWake == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r12 = r6;
                        deviceState2 = (DeviceState) objWake;
                        if (deviceState2 == null) {
                            str = "wake_failed";
                        } else {
                            str = "wake_failed";
                        }
                        deviceAccessResultResult$default = result$default(this, str, deviceState2, null, null, null, false, 60, null);
                        r14 = r12;
                        r7 = r14;
                        r7.unlock(null);
                        return deviceAccessResultResult$default;
                    case 5:
                        DeviceAccess deviceAccess = (DeviceAccess) c13391.L$2;
                        str2 = (String) c13391.L$1;
                        Mutex mutex5 = (Mutex) c13391.L$0;
                        ResultKt.throwOnFailure(objWake);
                        r13 = deviceAccess;
                        r2 = mutex5;
                        deviceAccessResultResult$default = result$default(r13, str2, (DeviceState) objWake, null, null, null, false, 60, null);
                        r7 = r2;
                        r7.unlock(null);
                        return deviceAccessResultResult$default;
                    case 6:
                        Mutex mutex6 = (Mutex) c13391.L$0;
                        ResultKt.throwOnFailure(objWake);
                        r12 = mutex6;
                        deviceState2 = (DeviceState) objWake;
                        if (deviceState2 == null) {
                            str = "wake_failed";
                        } else {
                            str = "wake_failed";
                        }
                        deviceAccessResultResult$default = result$default(this, str, deviceState2, null, null, null, false, 60, null);
                        r14 = r12;
                        r7 = r14;
                        r7.unlock(null);
                        return deviceAccessResultResult$default;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            c13391 = r8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wake$lambda$3$lambda$2(DeviceState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInteractive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object unlock$default(DeviceAccess deviceAccess, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(DeviceAccess.unlock$lambda$4());
                }
            };
        }
        return deviceAccess.unlock(function0, continuation);
    }

    public final Object unlock(Function0<Boolean> function0, Continuation<? super DeviceAccessResult> continuation) {
        return unlockUsing(false, function0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object unlockLocal$default(DeviceAccess deviceAccess, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.core.device.DeviceAccess$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(DeviceAccess.unlockLocal$lambda$5());
                }
            };
        }
        return deviceAccess.unlockLocal(function0, continuation);
    }

    public final Object unlockLocal(Function0<Boolean> function0, Continuation<? super DeviceAccessResult> continuation) {
        return unlockUsing(true, function0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:214:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:217:0x05fc A[Catch: all -> 0x0869, TRY_LEAVE, TryCatch #3 {all -> 0x0869, blocks: (B:215:0x05f6, B:217:0x05fc, B:307:0x0875, B:360:0x0999, B:363:0x09a1, B:375:0x09e7, B:378:0x09f6, B:385:0x0a2f, B:387:0x0a35, B:394:0x0a6d, B:376:0x09ee), top: B:455:0x05f6 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x061b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:220:0x061c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0650 A[Catch: all -> 0x0861, TRY_ENTER, TryCatch #1 {all -> 0x0861, blocks: (B:221:0x062d, B:223:0x0632, B:228:0x0650, B:230:0x0656, B:233:0x066b, B:235:0x0671, B:238:0x0686, B:240:0x068c, B:243:0x06a1), top: B:452:0x062d }] */
    /* JADX WARN: Code duplicated, block: B:233:0x066b A[Catch: all -> 0x0861, TRY_ENTER, TryCatch #1 {all -> 0x0861, blocks: (B:221:0x062d, B:223:0x0632, B:228:0x0650, B:230:0x0656, B:233:0x066b, B:235:0x0671, B:238:0x0686, B:240:0x068c, B:243:0x06a1), top: B:452:0x062d }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0686 A[Catch: all -> 0x0861, TRY_ENTER, TryCatch #1 {all -> 0x0861, blocks: (B:221:0x062d, B:223:0x0632, B:228:0x0650, B:230:0x0656, B:233:0x066b, B:235:0x0671, B:238:0x0686, B:240:0x068c, B:243:0x06a1), top: B:452:0x062d }] */
    /* JADX WARN: Code duplicated, block: B:240:0x068c A[Catch: all -> 0x0861, TRY_LEAVE, TryCatch #1 {all -> 0x0861, blocks: (B:221:0x062d, B:223:0x0632, B:228:0x0650, B:230:0x0656, B:233:0x066b, B:235:0x0671, B:238:0x0686, B:240:0x068c, B:243:0x06a1), top: B:452:0x062d }] */
    /* JADX WARN: Code duplicated, block: B:243:0x06a1 A[Catch: all -> 0x0861, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0861, blocks: (B:221:0x062d, B:223:0x0632, B:228:0x0650, B:230:0x0656, B:233:0x066b, B:235:0x0671, B:238:0x0686, B:240:0x068c, B:243:0x06a1), top: B:452:0x062d }] */
    /* JADX WARN: Code duplicated, block: B:245:0x06c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:246:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:297:0x0845  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0987: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:354:0x0986 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0988: MOVE (r5 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:354:0x0986 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x01f6: MOVE (r5 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:62:0x01f5 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0989: MOVE (r10 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:354:0x0986 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01f7: MOVE (r2 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:62:0x01f5 */
    /* JADX WARN: Type inference failed for: r10v101 */
    /* JADX WARN: Type inference failed for: r10v102 */
    /* JADX WARN: Type inference failed for: r10v104 */
    /* JADX WARN: Type inference failed for: r10v105 */
    /* JADX WARN: Type inference failed for: r10v106, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v107 */
    /* JADX WARN: Type inference failed for: r10v109 */
    /* JADX WARN: Type inference failed for: r10v110 */
    /* JADX WARN: Type inference failed for: r10v111 */
    /* JADX WARN: Type inference failed for: r10v112 */
    /* JADX WARN: Type inference failed for: r10v113 */
    /* JADX WARN: Type inference failed for: r10v114 */
    /* JADX WARN: Type inference failed for: r10v115 */
    /* JADX WARN: Type inference failed for: r10v116 */
    /* JADX WARN: Type inference failed for: r10v117 */
    /* JADX WARN: Type inference failed for: r10v118 */
    /* JADX WARN: Type inference failed for: r10v14, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r10v70 */
    /* JADX WARN: Type inference failed for: r10v79, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v81 */
    /* JADX WARN: Type inference failed for: r10v84 */
    /* JADX WARN: Type inference failed for: r10v85 */
    /* JADX WARN: Type inference failed for: r10v88 */
    /* JADX WARN: Type inference failed for: r10v90 */
    /* JADX WARN: Type inference failed for: r10v91 */
    /* JADX WARN: Type inference failed for: r10v96 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v100 */
    /* JADX WARN: Type inference failed for: r11v101 */
    /* JADX WARN: Type inference failed for: r11v102 */
    /* JADX WARN: Type inference failed for: r11v103 */
    /* JADX WARN: Type inference failed for: r11v104 */
    /* JADX WARN: Type inference failed for: r11v105 */
    /* JADX WARN: Type inference failed for: r11v106 */
    /* JADX WARN: Type inference failed for: r11v107 */
    /* JADX WARN: Type inference failed for: r11v108 */
    /* JADX WARN: Type inference failed for: r11v109 */
    /* JADX WARN: Type inference failed for: r11v110 */
    /* JADX WARN: Type inference failed for: r11v111 */
    /* JADX WARN: Type inference failed for: r11v112 */
    /* JADX WARN: Type inference failed for: r11v113 */
    /* JADX WARN: Type inference failed for: r11v114 */
    /* JADX WARN: Type inference failed for: r11v115 */
    /* JADX WARN: Type inference failed for: r11v116 */
    /* JADX WARN: Type inference failed for: r11v117 */
    /* JADX WARN: Type inference failed for: r11v118 */
    /* JADX WARN: Type inference failed for: r11v119 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v120 */
    /* JADX WARN: Type inference failed for: r11v121 */
    /* JADX WARN: Type inference failed for: r11v122 */
    /* JADX WARN: Type inference failed for: r11v123 */
    /* JADX WARN: Type inference failed for: r11v124 */
    /* JADX WARN: Type inference failed for: r11v125 */
    /* JADX WARN: Type inference failed for: r11v126 */
    /* JADX WARN: Type inference failed for: r11v127 */
    /* JADX WARN: Type inference failed for: r11v128 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v75 */
    /* JADX WARN: Type inference failed for: r11v76 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v81 */
    /* JADX WARN: Type inference failed for: r11v86, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v87 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r11v91 */
    /* JADX WARN: Type inference failed for: r11v92 */
    /* JADX WARN: Type inference failed for: r11v93 */
    /* JADX WARN: Type inference failed for: r11v94 */
    /* JADX WARN: Type inference failed for: r11v95 */
    /* JADX WARN: Type inference failed for: r11v96 */
    /* JADX WARN: Type inference failed for: r11v97 */
    /* JADX WARN: Type inference failed for: r11v98 */
    /* JADX WARN: Type inference failed for: r11v99 */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v52 */
    /* JADX WARN: Type inference failed for: r13v53 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v37, types: [com.wangzan101.mika.core.device.DeviceAccess] */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39, types: [com.wangzan101.mika.core.device.DeviceAccess] */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41, types: [com.wangzan101.mika.core.device.DeviceAccess] */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.wangzan101.mika.core.device.DeviceAccess] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [com.wangzan101.mika.core.device.DeviceAccess] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r1v134 */
    /* JADX WARN: Type inference failed for: r1v139, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r1v153, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r1v163, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, com.wangzan101.mika.core.device.DeviceState] */
    /* JADX WARN: Type inference failed for: r1v174 */
    /* JADX WARN: Type inference failed for: r1v182, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r1v231, types: [T, com.wangzan101.mika.core.device.DeviceState] */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r1v52, types: [T, com.wangzan101.mika.core.device.DeviceState] */
    /* JADX WARN: Type inference failed for: r1v79, types: [T, com.wangzan101.mika.core.device.DeviceState] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.wangzan101.mika.core.device.DeviceAccess, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v111 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v115 */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v117 */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v119 */
    /* JADX WARN: Type inference failed for: r2v120 */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v123 */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v125 */
    /* JADX WARN: Type inference failed for: r2v126 */
    /* JADX WARN: Type inference failed for: r2v127 */
    /* JADX WARN: Type inference failed for: r2v128 */
    /* JADX WARN: Type inference failed for: r2v129 */
    /* JADX WARN: Type inference failed for: r2v130 */
    /* JADX WARN: Type inference failed for: r2v131 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v47, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v67, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v84, types: [com.wangzan101.mika.core.device.DeviceAccess$unlockUsing$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r30v8 */
    /* JADX WARN: Type inference failed for: r4v62, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r7v34, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r8v61 */
    /* JADX WARN: Type inference failed for: r8v74, types: [com.wangzan101.mika.core.device.DeviceAccessPort] */
    /* JADX WARN: Type inference failed for: r8v77, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v80 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:288:0x080e -> B:456:0x081c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:297:0x0845 -> B:213:0x05f0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object unlockUsing(boolean r29, kotlin.jvm.functions.Function0<java.lang.Boolean> r30, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.device.DeviceAccessResult> r31) {
        /*
            Method dump skipped, instruction units count: 3012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.DeviceAccess.unlockUsing(boolean, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final boolean unlockUsing$lambda$11$allowed(boolean z, DeviceAccess deviceAccess, Function0<Boolean> function0) {
        return (z ? deviceAccess.store.getLocalEnabled() : deviceAccess.store.getEnabled()) && function0.invoke().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlockUsing$lambda$11$lambda$7(boolean z, DeviceAccess deviceAccess, Function0 function0, DeviceState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !unlockUsing$lambda$11$allowed(z, deviceAccess, function0) || it.getInteractive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlockUsing$lambda$11$lambda$8(boolean z, DeviceAccess deviceAccess, Function0 function0, DeviceState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !unlockUsing$lambda$11$allowed(z, deviceAccess, function0) || it.getReady() || (it.getSecure() && it.getKeyguardShowing());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlockUsing$lambda$11$lambda$10$lambda$9(DeviceState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepare(boolean z, Function0<Boolean> function0, Continuation<? super DeviceAccessResult> continuation) {
        C13351 c13351;
        DeviceAccess deviceAccess;
        String str;
        DeviceState deviceState;
        if (continuation instanceof C13351) {
            c13351 = (C13351) continuation;
            if ((c13351.label & Integer.MIN_VALUE) != 0) {
                c13351.label -= Integer.MIN_VALUE;
            } else {
                c13351 = new C13351(continuation);
            }
        } else {
            c13351 = new C13351(continuation);
        }
        Object obj = c13351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13351.label;
        if (i != 0) {
            if (i == 1) {
                String str2 = (String) c13351.L$1;
                DeviceAccess deviceAccess2 = (DeviceAccess) c13351.L$0;
                ResultKt.throwOnFailure(obj);
                str = str2;
                deviceAccess = deviceAccess2;
                return result$default(deviceAccess, str, (DeviceState) obj, null, null, null, false, 60, null);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            deviceState = (DeviceState) obj;
            if (deviceState == null) {
                return result$default(this, "device_unavailable", null, null, null, null, false, 62, null);
            }
            if (!deviceState.getUserUnlocked()) {
                return result$default(this, "first_unlock_required", deviceState, null, null, null, false, 60, null);
            }
            if (deviceState.getHelperAvailable()) {
                return null;
            }
            return result$default(this, "helper_unavailable", deviceState, null, null, null, false, 60, null);
        }
        ResultKt.throwOnFailure(obj);
        if (!(z ? this.store.getLocalEnabled() : this.store.getEnabled()) || !function0.invoke().booleanValue()) {
            c13351.L$0 = this;
            c13351.L$1 = UiStates.DISABLED;
            c13351.label = 1;
            obj = read(c13351);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            deviceAccess = this;
            str = UiStates.DISABLED;
            return result$default(deviceAccess, str, (DeviceState) obj, null, null, null, false, 60, null);
        }
        c13351.label = 2;
        obj = read(c13351);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        deviceState = (DeviceState) obj;
        if (deviceState == null) {
            return result$default(this, "device_unavailable", null, null, null, null, false, 62, null);
        }
        if (!deviceState.getUserUnlocked()) {
            return result$default(this, "first_unlock_required", deviceState, null, null, null, false, 60, null);
        }
        if (deviceState.getHelperAvailable()) {
            return result$default(this, "helper_unavailable", deviceState, null, null, null, false, 60, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object read(Continuation<? super DeviceState> continuation) {
        C13361 c13361;
        if (continuation instanceof C13361) {
            c13361 = (C13361) continuation;
            if ((c13361.label & Integer.MIN_VALUE) != 0) {
                c13361.label -= Integer.MIN_VALUE;
            } else {
                c13361 = new C13361(continuation);
            }
        } else {
            c13361 = new C13361(continuation);
        }
        Object objState = c13361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13361.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objState);
                DeviceAccessPort deviceAccessPort = this.port;
                c13361.label = 1;
                objState = deviceAccessPort.state(c13361);
                if (objState == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objState);
            }
            return (DeviceState) objState;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0097 -> B:34:0x009a). Please report as a decompilation issue!!! */
    public final Object await(Function1<? super DeviceState, Boolean> function1, Continuation<? super DeviceState> continuation) {
        AnonymousClass1 anonymousClass1;
        long j;
        DeviceState deviceState;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = function1;
            anonymousClass1.J$0 = 0L;
            anonymousClass1.label = 1;
            obj = read(anonymousClass1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = 0;
        } else {
            if (i == 1) {
                j = anonymousClass1.J$0;
                function1 = (Function1) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                j = anonymousClass1.J$0;
                function1 = (Function1) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                j += this.pollMs;
                anonymousClass1.L$0 = function1;
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 3;
                obj = read(anonymousClass1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = anonymousClass1.J$0;
                function1 = (Function1) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            deviceState = (DeviceState) obj;
            if (deviceState != null || function1.invoke(deviceState).booleanValue() || j >= this.waitMs) {
                return deviceState;
            }
            long j2 = this.pollMs;
            anonymousClass1.L$0 = function1;
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 2;
            if (DelayKt.delay(j2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j += this.pollMs;
            anonymousClass1.L$0 = function1;
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 3;
            obj = read(anonymousClass1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            deviceState = (DeviceState) obj;
            if (deviceState != null) {
            }
            return deviceState;
        }
        deviceState = (DeviceState) obj;
        if (deviceState != null) {
        }
        return deviceState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ DeviceAccessResult result$default(DeviceAccess deviceAccess, String str, DeviceState deviceState, CredentialKind credentialKind, CredentialKind credentialKind2, List list, boolean z, int i, Object obj) {
        return deviceAccess.result(str, (i & 2) != 0 ? null : deviceState, (i & 4) != 0 ? null : credentialKind, (i & 8) == 0 ? credentialKind2 : null, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? false : z);
    }

    private final DeviceAccessResult result(String status, DeviceState s, CredentialKind storedKind, CredentialKind detectedKind, List<String> keyguardDiagnostics, boolean performedUnlock) {
        return new DeviceAccessResult(status, s, this.store.getEnabled(), this.store.getCredentialConfigured(), this.store.getAttemptBlocked(), storedKind, detectedKind, keyguardDiagnostics, performedUnlock);
    }
}
