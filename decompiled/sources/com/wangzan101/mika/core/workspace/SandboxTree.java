package com.wangzan101.mika.core.workspace;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: SandboxTree.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0082@¢\u0006\u0002\u0010\fJ2\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0017\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\fJ2\u0010\u001d\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/workspace/SandboxTree;", "", "<init>", "()V", "entry", "Lkotlinx/coroutines/sync/Mutex;", "noShared", "count", "holders", "", "heldTrees", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exclusive", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "leases", "Ljava/util/LinkedHashSet;", "Lcom/wangzan101/mika/core/workspace/SandboxTree$Lease;", "Lkotlin/collections/LinkedHashSet;", "lease", "onRevoke", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeLeases", "shared", "Held", "Lease", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxTree {
    private int holders;
    private final Mutex entry = MutexKt.Mutex$default(false, 1, null);
    private final Mutex noShared = MutexKt.Mutex$default(false, 1, null);
    private final Mutex count = MutexKt.Mutex$default(false, 1, null);
    private final LinkedHashSet<Lease> leases = new LinkedHashSet<>();

    /* JADX INFO: renamed from: com.wangzan101.mika.core.workspace.SandboxTree$exclusive$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.workspace.SandboxTree", f = "SandboxTree.kt", i = {0, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5}, l = {MotionEventCompat.AXIS_GENERIC_15, MotionEventCompat.AXIS_GENERIC_16, DrawerStylesKt.MENU_OUT_MS, 49, TarConstants.CHKSUM_OFFSET, 50}, m = "exclusive", n = {"block", "block", "held", "$this$withLock_u24default$iv", "block", "held", "$this$withLock_u24default$iv", "block", "held", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTree.this.exclusive(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.workspace.SandboxTree$lease$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.workspace.SandboxTree", f = "SandboxTree.kt", i = {0, 1, 1, 1}, l = {63, 81}, m = "lease", n = {"onRevoke", "onRevoke", "lease", "holder"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class C15161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15161(Continuation<? super C15161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTree.this.lease(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.workspace.SandboxTree$shared$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.workspace.SandboxTree", f = "SandboxTree.kt", i = {0, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {124, 125, DrawerStylesKt.MENU_OUT_MS, DrawerStylesKt.MENU_OUT_MS, WebSocketProtocol.PAYLOAD_SHORT, 128, 130, 130}, m = "shared", n = {"block", "block", "held", "$this$withLock_u24default$iv", "block", "held", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "block", "held", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C15171<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15171(Continuation<? super C15171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTree.this.shared(null, this);
        }
    }

    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/workspace/SandboxTree$Held;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "trees", "", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "<init>", "(Ljava/util/Set;)V", "getTrees", "()Ljava/util/Set;", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Held extends AbstractCoroutineContextElement {

        /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Set<SandboxTree> trees;

        /* JADX INFO: renamed from: com.wangzan101.mika.core.workspace.SandboxTree$Held$Key, reason: from kotlin metadata */
        /* JADX INFO: compiled from: SandboxTree.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/workspace/SandboxTree$Held$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/workspace/SandboxTree$Held;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion implements CoroutineContext.Key<Held> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Held(Set<SandboxTree> trees) {
            super(INSTANCE);
            Intrinsics.checkNotNullParameter(trees, "trees");
            this.trees = trees;
        }

        public final Set<SandboxTree> getTrees() {
            return this.trees;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[PHI: r8
  0x00a9: PHI (r8v8 java.lang.Object) = (r8v7 java.lang.Object), (r8v1 java.lang.Object) binds: [B:34:0x00a6, B:26:0x0079] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.wangzan101.mika.core.workspace.SandboxTree, java.lang.Object] */
    public final <T> Object exclusive(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Set set;
        Mutex mutex;
        Function1<? super Continuation<? super T>, ? extends Object> function2;
        Mutex mutex2;
        Function1<? super Continuation<? super T>, ? extends Object> function3;
        Set set2;
        Mutex mutex3;
        Mutex mutex4;
        Mutex mutex5;
        Mutex mutex6;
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
        Object objHeldTrees = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = anonymousClass1.label;
        try {
            switch (r2) {
                case 0:
                    ResultKt.throwOnFailure(objHeldTrees);
                    anonymousClass1.L$0 = function1;
                    anonymousClass1.label = 1;
                    objHeldTrees = heldTrees(anonymousClass1);
                    if (objHeldTrees == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    set = (Set) objHeldTrees;
                    if (set.contains(this)) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 2;
                        objHeldTrees = function1.invoke(anonymousClass1);
                        if (objHeldTrees == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objHeldTrees;
                    }
                    mutex = this.entry;
                    anonymousClass1.L$0 = function1;
                    anonymousClass1.L$1 = set;
                    anonymousClass1.L$2 = mutex;
                    anonymousClass1.label = 3;
                    if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function2 = function1;
                    mutex2 = mutex;
                    try {
                        anonymousClass1.L$0 = function2;
                        anonymousClass1.L$1 = set;
                        anonymousClass1.L$2 = mutex2;
                        anonymousClass1.label = 4;
                        if (revokeLeases(anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function3 = function2;
                        set2 = set;
                        mutex3 = mutex2;
                        mutex4 = this.noShared;
                        anonymousClass1.L$0 = function3;
                        anonymousClass1.L$1 = set2;
                        anonymousClass1.L$2 = mutex3;
                        anonymousClass1.L$3 = mutex4;
                        anonymousClass1.label = 5;
                        if (mutex4.lock(null, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        try {
                            Held held = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                            SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$1 = new SandboxTree$exclusive$2$1$1(function3, null);
                            anonymousClass1.L$0 = mutex3;
                            anonymousClass1.L$1 = mutex4;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 6;
                            objHeldTrees = BuildersKt.withContext(held, sandboxTree$exclusive$2$1$1, anonymousClass1);
                            if (objHeldTrees == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutex5 = mutex4;
                            mutex6 = mutex3;
                            mutex5.unlock(null);
                            mutex6.unlock(null);
                            return objHeldTrees;
                        } catch (Throwable th) {
                            th = th;
                            mutex5 = mutex4;
                            mutex5.unlock(null);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = mutex2;
                        r2.unlock(null);
                        throw th;
                    }
                case 1:
                    function1 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objHeldTrees);
                    set = (Set) objHeldTrees;
                    if (set.contains(this)) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 2;
                        objHeldTrees = function1.invoke(anonymousClass1);
                        if (objHeldTrees == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objHeldTrees;
                    }
                    mutex = this.entry;
                    anonymousClass1.L$0 = function1;
                    anonymousClass1.L$1 = set;
                    anonymousClass1.L$2 = mutex;
                    anonymousClass1.label = 3;
                    if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function2 = function1;
                    mutex2 = mutex;
                    anonymousClass1.L$0 = function2;
                    anonymousClass1.L$1 = set;
                    anonymousClass1.L$2 = mutex2;
                    anonymousClass1.label = 4;
                    if (revokeLeases(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function3 = function2;
                    set2 = set;
                    mutex3 = mutex2;
                    mutex4 = this.noShared;
                    anonymousClass1.L$0 = function3;
                    anonymousClass1.L$1 = set2;
                    anonymousClass1.L$2 = mutex3;
                    anonymousClass1.L$3 = mutex4;
                    anonymousClass1.label = 5;
                    if (mutex4.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Held held2 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                    SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$2 = new SandboxTree$exclusive$2$1$1(function3, null);
                    anonymousClass1.L$0 = mutex3;
                    anonymousClass1.L$1 = mutex4;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 6;
                    objHeldTrees = BuildersKt.withContext(held2, sandboxTree$exclusive$2$1$2, anonymousClass1);
                    if (objHeldTrees == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex5 = mutex4;
                    mutex6 = mutex3;
                    mutex5.unlock(null);
                    mutex6.unlock(null);
                    return objHeldTrees;
                case 2:
                    ResultKt.throwOnFailure(objHeldTrees);
                    return objHeldTrees;
                case 3:
                    mutex2 = (Mutex) anonymousClass1.L$2;
                    set = (Set) anonymousClass1.L$1;
                    function2 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objHeldTrees);
                    anonymousClass1.L$0 = function2;
                    anonymousClass1.L$1 = set;
                    anonymousClass1.L$2 = mutex2;
                    anonymousClass1.label = 4;
                    if (revokeLeases(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function3 = function2;
                    set2 = set;
                    mutex3 = mutex2;
                    mutex4 = this.noShared;
                    anonymousClass1.L$0 = function3;
                    anonymousClass1.L$1 = set2;
                    anonymousClass1.L$2 = mutex3;
                    anonymousClass1.L$3 = mutex4;
                    anonymousClass1.label = 5;
                    if (mutex4.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Held held3 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                    SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$3 = new SandboxTree$exclusive$2$1$1(function3, null);
                    anonymousClass1.L$0 = mutex3;
                    anonymousClass1.L$1 = mutex4;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 6;
                    objHeldTrees = BuildersKt.withContext(held3, sandboxTree$exclusive$2$1$3, anonymousClass1);
                    if (objHeldTrees == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex5 = mutex4;
                    mutex6 = mutex3;
                    mutex5.unlock(null);
                    mutex6.unlock(null);
                    return objHeldTrees;
                case 4:
                    mutex3 = (Mutex) anonymousClass1.L$2;
                    Set set3 = (Set) anonymousClass1.L$1;
                    Function1<? super Continuation<? super T>, ? extends Object> function4 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objHeldTrees);
                    function3 = function4;
                    set2 = set3;
                    mutex4 = this.noShared;
                    anonymousClass1.L$0 = function3;
                    anonymousClass1.L$1 = set2;
                    anonymousClass1.L$2 = mutex3;
                    anonymousClass1.L$3 = mutex4;
                    anonymousClass1.label = 5;
                    if (mutex4.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Held held4 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                    SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$4 = new SandboxTree$exclusive$2$1$1(function3, null);
                    anonymousClass1.L$0 = mutex3;
                    anonymousClass1.L$1 = mutex4;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 6;
                    objHeldTrees = BuildersKt.withContext(held4, sandboxTree$exclusive$2$1$4, anonymousClass1);
                    if (objHeldTrees == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex5 = mutex4;
                    mutex6 = mutex3;
                    mutex5.unlock(null);
                    mutex6.unlock(null);
                    return objHeldTrees;
                case 5:
                    mutex4 = (Mutex) anonymousClass1.L$3;
                    mutex3 = (Mutex) anonymousClass1.L$2;
                    set2 = (Set) anonymousClass1.L$1;
                    function3 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objHeldTrees);
                    Held held5 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                    SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$5 = new SandboxTree$exclusive$2$1$1(function3, null);
                    anonymousClass1.L$0 = mutex3;
                    anonymousClass1.L$1 = mutex4;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 6;
                    objHeldTrees = BuildersKt.withContext(held5, sandboxTree$exclusive$2$1$5, anonymousClass1);
                    if (objHeldTrees == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex5 = mutex4;
                    mutex6 = mutex3;
                    mutex5.unlock(null);
                    mutex6.unlock(null);
                    return objHeldTrees;
                case 6:
                    mutex5 = (Mutex) anonymousClass1.L$1;
                    mutex6 = (Mutex) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objHeldTrees);
                        mutex5.unlock(null);
                        mutex6.unlock(null);
                        return objHeldTrees;
                    } catch (Throwable th3) {
                        th = th3;
                        mutex5.unlock(null);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b4 -> B:34:0x00b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object lease(kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.workspace.SandboxTree.Lease> r19) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.workspace.SandboxTree.lease(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object revokeLeases(Continuation<? super Unit> continuation) {
        List list;
        Object objWithContext;
        synchronized (this.leases) {
            list = CollectionsKt.toList(this.leases);
        }
        return (!list.isEmpty() && (objWithContext = BuildersKt.withContext(Dispatchers.getIO().plus(NonCancellable.INSTANCE), new AnonymousClass2(list, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.workspace.SandboxTree$revokeLeases$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.workspace.SandboxTree$revokeLeases$2", f = "SandboxTree.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Lease> $all;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<Lease> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$all = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$all, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator<Lease> it = this.$all.iterator();
            while (it.hasNext()) {
                it.next().revoke$core();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0011\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0012J\r\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/workspace/SandboxTree$Lease;", "Ljava/io/Closeable;", "onRevoke", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "released", "Lkotlinx/coroutines/CompletableDeferred;", "getReleased$core", "()Lkotlinx/coroutines/CompletableDeferred;", "held", "", "value", "revoked", "getRevoked", "()Z", "markHeld", "markHeld$core", "revoke", "revoke$core", AppAfterTask.CLOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Lease implements Closeable {
        private boolean held;
        private final Function0<Unit> onRevoke;
        private final CompletableDeferred<Unit> released;
        private volatile boolean revoked;

        public Lease(Function0<Unit> onRevoke) {
            Intrinsics.checkNotNullParameter(onRevoke, "onRevoke");
            this.onRevoke = onRevoke;
            this.released = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        }

        public final CompletableDeferred<Unit> getReleased$core() {
            return this.released;
        }

        public final boolean getRevoked() {
            return this.revoked;
        }

        public final boolean markHeld$core() {
            boolean z;
            synchronized (this) {
                if (this.revoked) {
                    this.released.complete(Unit.INSTANCE);
                    z = false;
                } else {
                    z = true;
                    this.held = true;
                }
            }
            return z;
        }

        public final void revoke$core() {
            synchronized (this) {
                if (!this.revoked && !this.released.isCompleted()) {
                    this.revoked = true;
                    boolean z = this.held;
                    if (z) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Lease lease = this;
                            this.onRevoke.invoke();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    this.released.complete(Unit.INSTANCE);
                }
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.released.complete(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[PHI: r10
  0x00b5: PHI (r10v9 java.lang.Object) = (r10v8 java.lang.Object), (r10v1 java.lang.Object) binds: [B:37:0x00b2, B:29:0x0086] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea A[Catch: all -> 0x005b, TryCatch #2 {all -> 0x005b, blocks: (B:19:0x0056, B:55:0x0102, B:48:0x00e2, B:50:0x00ea), top: B:77:0x0023, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.wangzan101.mika.core.workspace.SandboxTree, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.wangzan101.mika.core.workspace.SandboxTree] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final <T> Object shared(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C15171 c15171;
        ?? r9;
        Set set;
        Mutex mutex;
        ?? r5;
        Mutex mutex2;
        Mutex mutex3;
        ?? r6;
        Set set2;
        Mutex mutex4;
        Mutex mutex5;
        int i;
        Mutex mutex6;
        Set set3;
        ?? r7;
        ?? r8;
        Mutex mutex7;
        Mutex mutex8;
        if (continuation instanceof C15171) {
            c15171 = (C15171) continuation;
            if ((c15171.label & Integer.MIN_VALUE) != 0) {
                c15171.label -= Integer.MIN_VALUE;
            } else {
                c15171 = new C15171(continuation);
            }
        } else {
            c15171 = new C15171(continuation);
        }
        Object objHeldTrees = c15171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c15171.label;
        try {
            try {
                try {
                    switch (r2) {
                        case 0:
                            ResultKt.throwOnFailure(objHeldTrees);
                            c15171.L$0 = function1;
                            c15171.label = 1;
                            objHeldTrees = heldTrees(c15171);
                            r9 = function1;
                            if (objHeldTrees == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            set = (Set) objHeldTrees;
                            if (set.contains(this)) {
                                c15171.L$0 = null;
                                c15171.label = 2;
                                objHeldTrees = r9.invoke(c15171);
                                if (objHeldTrees == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objHeldTrees;
                            }
                            mutex = this.entry;
                            c15171.L$0 = r9;
                            c15171.L$1 = set;
                            c15171.L$2 = mutex;
                            c15171.label = 3;
                            if (mutex.lock(null, c15171) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r5 = r9;
                            mutex2 = mutex;
                            try {
                                mutex3 = this.count;
                                c15171.L$0 = r5;
                                c15171.L$1 = set;
                                c15171.L$2 = mutex2;
                                c15171.L$3 = mutex3;
                                c15171.label = 4;
                                if (mutex3.lock(null, c15171) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r6 = r5;
                                set2 = set;
                                mutex4 = mutex2;
                                mutex5 = mutex3;
                                i = this.holders;
                                this.holders = i + 1;
                                r2 = mutex4;
                                r8 = r6;
                                function1 = mutex5;
                                if (i == 0) {
                                    mutex6 = this.noShared;
                                    c15171.L$0 = r6;
                                    c15171.L$1 = set2;
                                    c15171.L$2 = mutex4;
                                    c15171.L$3 = mutex5;
                                    c15171.label = 5;
                                    if (Mutex.DefaultImpls.lock$default(mutex6, null, c15171, 1, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    set3 = set2;
                                    r7 = r6;
                                    mutex8 = mutex4;
                                    mutex7 = mutex5;
                                    r8 = r7;
                                    set2 = set3;
                                    r2 = mutex8;
                                    function1 = mutex7;
                                }
                                Unit unit = Unit.INSTANCE;
                                ((Mutex) function1).unlock(null);
                                Unit unit2 = Unit.INSTANCE;
                                r2.unlock(null);
                                Held held = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                                AnonymousClass3 anonymousClass3 = new AnonymousClass3(r8, null);
                                c15171.L$0 = null;
                                c15171.L$1 = null;
                                c15171.L$2 = null;
                                c15171.L$3 = null;
                                c15171.label = 6;
                                objHeldTrees = BuildersKt.withContext(held, anonymousClass3, c15171);
                                if (objHeldTrees == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                NonCancellable nonCancellable = NonCancellable.INSTANCE;
                                AnonymousClass4 anonymousClass4 = new AnonymousClass4(null);
                                c15171.L$0 = objHeldTrees;
                                c15171.label = 7;
                                this = BuildersKt.withContext(nonCancellable, anonymousClass4, c15171);
                                if (this == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objHeldTrees;
                            } catch (Throwable th) {
                                th = th;
                                r2 = mutex2;
                                r2.unlock(null);
                                throw th;
                            }
                        case 1:
                            boolean z = (Function1<? super Continuation<? super T>, ? extends Object>) ((Function1) c15171.L$0);
                            ResultKt.throwOnFailure(objHeldTrees);
                            r9 = z;
                            set = (Set) objHeldTrees;
                            if (set.contains(this)) {
                                c15171.L$0 = null;
                                c15171.label = 2;
                                objHeldTrees = r9.invoke(c15171);
                                if (objHeldTrees == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objHeldTrees;
                            }
                            mutex = this.entry;
                            c15171.L$0 = r9;
                            c15171.L$1 = set;
                            c15171.L$2 = mutex;
                            c15171.label = 3;
                            if (mutex.lock(null, c15171) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r5 = r9;
                            mutex2 = mutex;
                            mutex3 = this.count;
                            c15171.L$0 = r5;
                            c15171.L$1 = set;
                            c15171.L$2 = mutex2;
                            c15171.L$3 = mutex3;
                            c15171.label = 4;
                            if (mutex3.lock(null, c15171) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r6 = r5;
                            set2 = set;
                            mutex4 = mutex2;
                            mutex5 = mutex3;
                            i = this.holders;
                            this.holders = i + 1;
                            r2 = mutex4;
                            r8 = r6;
                            function1 = mutex5;
                            if (i == 0) {
                                mutex6 = this.noShared;
                                c15171.L$0 = r6;
                                c15171.L$1 = set2;
                                c15171.L$2 = mutex4;
                                c15171.L$3 = mutex5;
                                c15171.label = 5;
                                if (Mutex.DefaultImpls.lock$default(mutex6, null, c15171, 1, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                set3 = set2;
                                r7 = r6;
                                mutex8 = mutex4;
                                mutex7 = mutex5;
                                r8 = r7;
                                set2 = set3;
                                r2 = mutex8;
                                function1 = mutex7;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            ((Mutex) function1).unlock(null);
                            Unit unit4 = Unit.INSTANCE;
                            r2.unlock(null);
                            Held held2 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                            AnonymousClass3 anonymousClass5 = new AnonymousClass3(r8, null);
                            c15171.L$0 = null;
                            c15171.L$1 = null;
                            c15171.L$2 = null;
                            c15171.L$3 = null;
                            c15171.label = 6;
                            objHeldTrees = BuildersKt.withContext(held2, anonymousClass5, c15171);
                            if (objHeldTrees == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                            AnonymousClass4 anonymousClass6 = new AnonymousClass4(null);
                            c15171.L$0 = objHeldTrees;
                            c15171.label = 7;
                            this = BuildersKt.withContext(nonCancellable2, anonymousClass6, c15171);
                            if (this == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objHeldTrees;
                        case 2:
                            ResultKt.throwOnFailure(objHeldTrees);
                            return objHeldTrees;
                        case 3:
                            mutex2 = (Mutex) c15171.L$2;
                            set = (Set) c15171.L$1;
                            Function1 function2 = (Function1) c15171.L$0;
                            ResultKt.throwOnFailure(objHeldTrees);
                            r5 = function2;
                            mutex3 = this.count;
                            c15171.L$0 = r5;
                            c15171.L$1 = set;
                            c15171.L$2 = mutex2;
                            c15171.L$3 = mutex3;
                            c15171.label = 4;
                            if (mutex3.lock(null, c15171) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r6 = r5;
                            set2 = set;
                            mutex4 = mutex2;
                            mutex5 = mutex3;
                            i = this.holders;
                            this.holders = i + 1;
                            r2 = mutex4;
                            r8 = r6;
                            function1 = mutex5;
                            if (i == 0) {
                                mutex6 = this.noShared;
                                c15171.L$0 = r6;
                                c15171.L$1 = set2;
                                c15171.L$2 = mutex4;
                                c15171.L$3 = mutex5;
                                c15171.label = 5;
                                if (Mutex.DefaultImpls.lock$default(mutex6, null, c15171, 1, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                set3 = set2;
                                r7 = r6;
                                mutex8 = mutex4;
                                mutex7 = mutex5;
                                r8 = r7;
                                set2 = set3;
                                r2 = mutex8;
                                function1 = mutex7;
                            }
                            Unit unit5 = Unit.INSTANCE;
                            ((Mutex) function1).unlock(null);
                            Unit unit6 = Unit.INSTANCE;
                            r2.unlock(null);
                            Held held3 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                            AnonymousClass3 anonymousClass7 = new AnonymousClass3(r8, null);
                            c15171.L$0 = null;
                            c15171.L$1 = null;
                            c15171.L$2 = null;
                            c15171.L$3 = null;
                            c15171.label = 6;
                            objHeldTrees = BuildersKt.withContext(held3, anonymousClass7, c15171);
                            if (objHeldTrees == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                            AnonymousClass4 anonymousClass8 = new AnonymousClass4(null);
                            c15171.L$0 = objHeldTrees;
                            c15171.label = 7;
                            this = BuildersKt.withContext(nonCancellable3, anonymousClass8, c15171);
                            if (this == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objHeldTrees;
                        case 4:
                            Mutex mutex9 = (Mutex) c15171.L$3;
                            Mutex mutex10 = (Mutex) c15171.L$2;
                            set2 = (Set) c15171.L$1;
                            Function1 function3 = (Function1) c15171.L$0;
                            ResultKt.throwOnFailure(objHeldTrees);
                            mutex4 = mutex10;
                            r6 = function3;
                            mutex5 = mutex9;
                            i = this.holders;
                            this.holders = i + 1;
                            r2 = mutex4;
                            r8 = r6;
                            function1 = mutex5;
                            if (i == 0) {
                                mutex6 = this.noShared;
                                c15171.L$0 = r6;
                                c15171.L$1 = set2;
                                c15171.L$2 = mutex4;
                                c15171.L$3 = mutex5;
                                c15171.label = 5;
                                if (Mutex.DefaultImpls.lock$default(mutex6, null, c15171, 1, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                set3 = set2;
                                r7 = r6;
                                mutex8 = mutex4;
                                mutex7 = mutex5;
                                r8 = r7;
                                set2 = set3;
                                r2 = mutex8;
                                function1 = mutex7;
                            }
                            Unit unit7 = Unit.INSTANCE;
                            ((Mutex) function1).unlock(null);
                            Unit unit8 = Unit.INSTANCE;
                            r2.unlock(null);
                            Held held4 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                            AnonymousClass3 anonymousClass9 = new AnonymousClass3(r8, null);
                            c15171.L$0 = null;
                            c15171.L$1 = null;
                            c15171.L$2 = null;
                            c15171.L$3 = null;
                            c15171.label = 6;
                            objHeldTrees = BuildersKt.withContext(held4, anonymousClass9, c15171);
                            if (objHeldTrees == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            NonCancellable nonCancellable4 = NonCancellable.INSTANCE;
                            AnonymousClass4 anonymousClass10 = new AnonymousClass4(null);
                            c15171.L$0 = objHeldTrees;
                            c15171.label = 7;
                            this = BuildersKt.withContext(nonCancellable4, anonymousClass10, c15171);
                            if (this == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objHeldTrees;
                        case 5:
                            Mutex mutex11 = (Function1<? super Continuation<? super T>, ? extends Object>) ((Mutex) c15171.L$3);
                            Mutex mutex12 = (Mutex) c15171.L$2;
                            set3 = (Set) c15171.L$1;
                            Function1 function4 = (Function1) c15171.L$0;
                            ResultKt.throwOnFailure(objHeldTrees);
                            mutex8 = mutex12;
                            r7 = function4;
                            mutex7 = mutex11;
                            r8 = r7;
                            set2 = set3;
                            r2 = mutex8;
                            function1 = mutex7;
                            Unit unit9 = Unit.INSTANCE;
                            ((Mutex) function1).unlock(null);
                            Unit unit10 = Unit.INSTANCE;
                            r2.unlock(null);
                            Held held5 = new Held(SetsKt.plus((Set<? extends ??>) set2, this));
                            AnonymousClass3 anonymousClass11 = new AnonymousClass3(r8, null);
                            c15171.L$0 = null;
                            c15171.L$1 = null;
                            c15171.L$2 = null;
                            c15171.L$3 = null;
                            c15171.label = 6;
                            objHeldTrees = BuildersKt.withContext(held5, anonymousClass11, c15171);
                            if (objHeldTrees == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            NonCancellable nonCancellable5 = NonCancellable.INSTANCE;
                            AnonymousClass4 anonymousClass12 = new AnonymousClass4(null);
                            c15171.L$0 = objHeldTrees;
                            c15171.label = 7;
                            this = BuildersKt.withContext(nonCancellable5, anonymousClass12, c15171);
                            if (this == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objHeldTrees;
                        case 6:
                            ResultKt.throwOnFailure(objHeldTrees);
                            NonCancellable nonCancellable6 = NonCancellable.INSTANCE;
                            AnonymousClass4 anonymousClass13 = new AnonymousClass4(null);
                            c15171.L$0 = objHeldTrees;
                            c15171.label = 7;
                            this = BuildersKt.withContext(nonCancellable6, anonymousClass13, c15171);
                            if (this == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objHeldTrees;
                        case 7:
                            Object obj = c15171.L$0;
                            ResultKt.throwOnFailure(objHeldTrees);
                            return obj;
                        case 8:
                            Throwable th2 = (Throwable) c15171.L$0;
                            ResultKt.throwOnFailure(objHeldTrees);
                            throw th2;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                NonCancellable nonCancellable7 = NonCancellable.INSTANCE;
                AnonymousClass4 anonymousClass14 = new AnonymousClass4(null);
                c15171.L$0 = th4;
                c15171.L$1 = null;
                c15171.L$2 = null;
                c15171.L$3 = null;
                c15171.label = 8;
                if (BuildersKt.withContext(nonCancellable7, anonymousClass14, c15171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th4;
            }
        } catch (Throwable th5) {
            function1.unlock(null);
            throw th5;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.workspace.SandboxTree$shared$3, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.workspace.SandboxTree$shared$3", f = "SandboxTree.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super T>, Object> function1 = this.$block;
                this.label = 1;
                obj = function1.invoke(this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.workspace.SandboxTree$shared$4, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.workspace.SandboxTree$shared$4", f = "SandboxTree.kt", i = {0}, l = {DrawerStylesKt.MENU_OUT_MS}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SandboxTree.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            SandboxTree sandboxTree;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = SandboxTree.this.count;
                SandboxTree sandboxTree2 = SandboxTree.this;
                this.L$0 = mutex2;
                this.L$1 = sandboxTree2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                sandboxTree = sandboxTree2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sandboxTree = (SandboxTree) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                sandboxTree.holders--;
                if (sandboxTree.holders == 0) {
                    Mutex.DefaultImpls.unlock$default(sandboxTree.noShared, null, 1, null);
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object heldTrees(Continuation<? super Set<SandboxTree>> continuation) {
        Held held = (Held) continuation.getContext().get(Held.INSTANCE);
        Set<SandboxTree> trees = held != null ? held.getTrees() : null;
        return trees == null ? SetsKt.emptySet() : trees;
    }
}
