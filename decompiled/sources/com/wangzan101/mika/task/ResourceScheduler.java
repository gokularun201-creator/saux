package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.web.TabBudget;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.takeover.TakeoverQueue;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: ResourceScheduler.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ8\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001fJ8\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001fJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\u0012Jb\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00190\u001d2\u001c\u0010'\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190(\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d2\b\b\u0002\u0010)\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010*J,\u0010+\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00190\u001dH\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J,\u0010-\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00190\u001dH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/task/ResourceScheduler;", "", "tabBudget", "Lcom/wangzan101/mika/cap/web/TabBudget;", "takeoverQueue", "Lcom/wangzan101/mika/takeover/TakeoverQueue;", "clipboard", "Ljava/util/concurrent/locks/ReentrantLock;", "<init>", "(Lcom/wangzan101/mika/cap/web/TabBudget;Lcom/wangzan101/mika/takeover/TakeoverQueue;Ljava/util/concurrent/locks/ReentrantLock;)V", "getTabBudget", "()Lcom/wangzan101/mika/cap/web/TabBudget;", "getTakeoverQueue", "()Lcom/wangzan101/mika/takeover/TakeoverQueue;", "getClipboard", "()Ljava/util/concurrent/locks/ReentrantLock;", "apps", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "waiting", "released", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "reserveApp", "", "packageName", "owner", "holderActive", "Lkotlin/Function1;", "stillUsed", "Lkotlin/Function0;", "appFree", "releaseOwner", "", "appHolder", "awaitApp", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "timeoutMs", "free", "Lkotlin/coroutines/Continuation;", "pollMs", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWaiting", "stopWaiting", "wouldDeadlock", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourceScheduler {

    @Deprecated
    public static final long POLL_MS = 1000;
    private final HashMap<String, String> apps;
    private final ReentrantLock clipboard;
    private final MutableStateFlow<Long> released;
    private final TabBudget tabBudget;
    private final TakeoverQueue takeoverQueue;
    private final HashMap<String, String> waiting;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ResourceScheduler$awaitApp$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceScheduler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ResourceScheduler", f = "ResourceScheduler.kt", i = {0}, l = {60}, m = "awaitApp", n = {"owner"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return ResourceScheduler.this.awaitApp(null, null, 0L, null, null, 0L, this);
        }
    }

    public ResourceScheduler() {
        this(null, null, null, 7, null);
    }

    public ResourceScheduler(TabBudget tabBudget, TakeoverQueue takeoverQueue, ReentrantLock clipboard) {
        Intrinsics.checkNotNullParameter(tabBudget, "tabBudget");
        Intrinsics.checkNotNullParameter(takeoverQueue, "takeoverQueue");
        Intrinsics.checkNotNullParameter(clipboard, "clipboard");
        this.tabBudget = tabBudget;
        this.takeoverQueue = takeoverQueue;
        this.clipboard = clipboard;
        this.apps = new HashMap<>();
        this.waiting = new HashMap<>();
        this.released = StateFlowKt.MutableStateFlow(0L);
    }

    public /* synthetic */ ResourceScheduler(TabBudget tabBudget, TakeoverQueue takeoverQueue, ReentrantLock reentrantLock, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TabBudget(0, 1, null) : tabBudget, (i & 2) != 0 ? new TakeoverQueue() : takeoverQueue, (i & 4) != 0 ? new ReentrantLock(true) : reentrantLock);
    }

    public final TabBudget getTabBudget() {
        return this.tabBudget;
    }

    public final TakeoverQueue getTakeoverQueue() {
        return this.takeoverQueue;
    }

    public final ReentrantLock getClipboard() {
        return this.clipboard;
    }

    public final synchronized boolean reserveApp(String packageName, String owner, Function1<? super String, Boolean> holderActive, Function0<Boolean> stillUsed) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(holderActive, "holderActive");
        Intrinsics.checkNotNullParameter(stillUsed, "stillUsed");
        if (!appFree(packageName, owner, holderActive, stillUsed)) {
            return false;
        }
        this.apps.put(packageName, owner);
        return true;
    }

    public final synchronized boolean appFree(String packageName, String owner, Function1<? super String, Boolean> holderActive, Function0<Boolean> stillUsed) {
        String str;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(holderActive, "holderActive");
        Intrinsics.checkNotNullParameter(stillUsed, "stillUsed");
        str = this.apps.get(packageName);
        return str == null || Intrinsics.areEqual(str, owner) || !holderActive.invoke(str).booleanValue() || !stillUsed.invoke().booleanValue();
    }

    public final synchronized void releaseOwner(final String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.waiting.remove(owner);
        Collection<String> collectionValues = this.apps.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (CollectionsKt.removeAll(collectionValues, new Function1() { // from class: com.wangzan101.mika.task.ResourceScheduler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ResourceScheduler.releaseOwner$lambda$0(owner, (String) obj));
            }
        })) {
            MutableStateFlow<Long> mutableStateFlow = this.released;
            mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean releaseOwner$lambda$0(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, str);
    }

    public final synchronized String appHolder(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.apps.get(packageName);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object awaitApp(String str, String str2, long j, Function1<? super String, Boolean> function1, Function1<? super Continuation<? super Boolean>, ? extends Object> function2, long j2, Continuation<? super AppWait> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        String str3 = str2;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            if (!startWaiting(str2, str, function1)) {
                return AppWait.WouldDeadlock;
            }
            try {
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(function2, this, j2, null);
                anonymousClass2.L$0 = str3;
                anonymousClass2.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass3, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                stopWaiting(str3);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                str3 = str4;
            } catch (Throwable th3) {
                th = th3;
                str3 = str4;
                stopWaiting(str3);
                throw th;
            }
        }
        AppWait appWait = (AppWait) objWithTimeoutOrNull;
        if (appWait == null) {
            appWait = AppWait.TimedOut;
        }
        stopWaiting(str3);
        return appWait;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ResourceScheduler$awaitApp$2, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceScheduler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ResourceScheduler$awaitApp$2", f = "ResourceScheduler.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT, 63}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AppWait>, Object> {
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $free;
        final /* synthetic */ long $pollMs;
        int label;
        final /* synthetic */ ResourceScheduler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, ResourceScheduler resourceScheduler, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$free = function1;
            this.this$0 = resourceScheduler;
            this.$pollMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$free, this.this$0, this.$pollMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AppWait> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031  */
        /* JADX WARN: Code duplicated, block: B:18:0x0058 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0056 -> B:11:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0031
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L1b
            Lf:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L17:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L29
            L1b:
                kotlin.ResultKt.throwOnFailure(r10)
            L1e:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r10 = r9.$free
                r9.label = r3
                java.lang.Object r10 = r10.invoke(r9)
                if (r10 != r0) goto L29
                return r0
            L29:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 != 0) goto L59
                com.wangzan101.mika.task.ResourceScheduler r10 = r9.this$0
                kotlinx.coroutines.flow.MutableStateFlow r10 = com.wangzan101.mika.task.ResourceScheduler.access$getReleased$p(r10)
                java.lang.Object r10 = r10.getValue()
                java.lang.Number r10 = (java.lang.Number) r10
                long r4 = r10.longValue()
                long r6 = r9.$pollMs
                com.wangzan101.mika.task.ResourceScheduler$awaitApp$2$1 r10 = new com.wangzan101.mika.task.ResourceScheduler$awaitApp$2$1
                com.wangzan101.mika.task.ResourceScheduler r1 = r9.this$0
                r8 = 0
                r10.<init>(r1, r4, r8)
                kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
                r1 = r9
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r9.label = r2
                java.lang.Object r10 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r6, r10, r1)
                if (r10 != r0) goto L1e
                return r0
            L59:
                com.wangzan101.mika.core.screen.uistate.AppWait r9 = com.wangzan101.mika.core.screen.uistate.AppWait.Free
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.ResourceScheduler.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.ResourceScheduler$awaitApp$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ResourceScheduler.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.ResourceScheduler$awaitApp$2$1", f = "ResourceScheduler.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
            final /* synthetic */ long $seen;
            int label;
            final /* synthetic */ ResourceScheduler this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ResourceScheduler resourceScheduler, long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = resourceScheduler;
                this.$seen = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$seen, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.task.ResourceScheduler$awaitApp$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ResourceScheduler.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.task.ResourceScheduler$awaitApp$2$1$1", f = "ResourceScheduler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C02711 extends SuspendLambda implements Function2<Long, Continuation<? super Boolean>, Object> {
                final /* synthetic */ long $seen;
                /* synthetic */ long J$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C02711(long j, Continuation<? super C02711> continuation) {
                    super(2, continuation);
                    this.$seen = j;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C02711 c02711 = new C02711(this.$seen, continuation);
                    c02711.J$0 = ((Number) obj).longValue();
                    return c02711;
                }

                public final Object invoke(long j, Continuation<? super Boolean> continuation) {
                    return ((C02711) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Boolean> continuation) {
                    return invoke(l.longValue(), continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.J$0 != this.$seen);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = FlowKt.first(this.this$0.released, new C02711(this.$seen, null), this);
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

    private final synchronized boolean startWaiting(String owner, String packageName, Function1<? super String, Boolean> holderActive) {
        if (wouldDeadlock(owner, packageName, holderActive)) {
            return false;
        }
        this.waiting.put(owner, packageName);
        return true;
    }

    private final synchronized void stopWaiting(String owner) {
        this.waiting.remove(owner);
    }

    private static final String wouldDeadlock$holderOf(ResourceScheduler resourceScheduler, Function1<? super String, Boolean> function1, String str) {
        String str2 = resourceScheduler.apps.get(str);
        if (str2 == null || !function1.invoke(str2).booleanValue()) {
            return null;
        }
        return str2;
    }

    private final boolean wouldDeadlock(String owner, String packageName, Function1<? super String, Boolean> holderActive) {
        String str;
        String strWouldDeadlock$holderOf = wouldDeadlock$holderOf(this, holderActive, packageName);
        if (strWouldDeadlock$holderOf != null) {
            if (Intrinsics.areEqual(strWouldDeadlock$holderOf, owner)) {
                strWouldDeadlock$holderOf = null;
            }
            if (strWouldDeadlock$holderOf != null) {
                HashSet hashSet = new HashSet();
                while (hashSet.add(strWouldDeadlock$holderOf) && (str = this.waiting.get(strWouldDeadlock$holderOf)) != null && (strWouldDeadlock$holderOf = wouldDeadlock$holderOf(this, holderActive, str)) != null) {
                    if (Intrinsics.areEqual(strWouldDeadlock$holderOf, owner)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: ResourceScheduler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/task/ResourceScheduler$Companion;", "", "<init>", "()V", "POLL_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
