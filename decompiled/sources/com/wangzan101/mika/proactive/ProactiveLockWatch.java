package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ProactiveLockWatch.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0017H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockWatch;", "", "read", "Lkotlin/Function0;", "Lcom/wangzan101/mika/proactive/ProactiveLockWatch$Reading;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;)V", "active", "", "_locked", "Lkotlinx/coroutines/flow/MutableStateFlow;", "locked", "Lkotlinx/coroutines/flow/StateFlow;", "getLocked", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "Lkotlinx/coroutines/Job;", "pollJob", "getPollJob$app_release", "()Lkotlinx/coroutines/Job;", RootControl.KEY_START, "", "stop", "refresh", "poll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPoll", "Reading", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactiveLockWatch {
    public static final long POLL_MS = 500;
    private final MutableStateFlow<Boolean> _locked;
    private boolean active;
    private final StateFlow<Boolean> locked;
    private Job pollJob;
    private final Function0<Reading> read;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLockWatch$poll$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveLockWatch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveLockWatch", f = "ProactiveLockWatch.kt", i = {}, l = {59}, m = "poll", n = {}, s = {})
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
            return ProactiveLockWatch.this.poll(this);
        }
    }

    /* JADX INFO: compiled from: ProactiveLockWatch.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockWatch$Reading;", "", "interactive", "", "keyguardLocked", "<init>", "(ZZ)V", "getInteractive", "()Z", "getKeyguardLocked", "locked", "getLocked", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Reading {
        public static final int $stable = 0;
        private final boolean interactive;
        private final boolean keyguardLocked;

        public static /* synthetic */ Reading copy$default(Reading reading, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = reading.interactive;
            }
            if ((i & 2) != 0) {
                z2 = reading.keyguardLocked;
            }
            return reading.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getInteractive() {
            return this.interactive;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getKeyguardLocked() {
            return this.keyguardLocked;
        }

        public final Reading copy(boolean interactive, boolean keyguardLocked) {
            return new Reading(interactive, keyguardLocked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reading)) {
                return false;
            }
            Reading reading = (Reading) other;
            return this.interactive == reading.interactive && this.keyguardLocked == reading.keyguardLocked;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.interactive) * 31) + Boolean.hashCode(this.keyguardLocked);
        }

        public String toString() {
            return "Reading(interactive=" + this.interactive + ", keyguardLocked=" + this.keyguardLocked + ")";
        }

        public Reading(boolean z, boolean z2) {
            this.interactive = z;
            this.keyguardLocked = z2;
        }

        public final boolean getInteractive() {
            return this.interactive;
        }

        public final boolean getKeyguardLocked() {
            return this.keyguardLocked;
        }

        public final boolean getLocked() {
            return !this.interactive || this.keyguardLocked;
        }
    }

    public ProactiveLockWatch(Function0<Reading> read, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(read, "read");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.read = read;
        this.scope = scope;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(true);
        this._locked = MutableStateFlow;
        this.locked = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<Boolean> getLocked() {
        return this.locked;
    }

    /* JADX INFO: renamed from: getPollJob$app_release, reason: from getter */
    public final Job getPollJob() {
        return this.pollJob;
    }

    public final void start() {
        this.active = true;
        refresh();
    }

    public final void stop() {
        this.active = false;
        cancelPoll();
    }

    public final void refresh() {
        Reading readingInvoke = this.read.invoke();
        this._locked.setValue(Boolean.valueOf(readingInvoke.getLocked()));
        if (!INSTANCE.shouldPoll(this.active, readingInvoke)) {
            cancelPoll();
            return;
        }
        Job job = this.pollJob;
        if (job == null || !job.isActive()) {
            this.pollJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15751(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLockWatch$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveLockWatch.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveLockWatch$refresh$1", f = "ProactiveLockWatch.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    static final class C15751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15751(Continuation<? super C15751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveLockWatch.this.new C15751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (ProactiveLockWatch.this.poll(this) == coroutine_suspended) {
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
    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object poll(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.wangzan101.mika.proactive.ProactiveLockWatch.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.wangzan101.mika.proactive.ProactiveLockWatch$poll$1 r0 = (com.wangzan101.mika.proactive.ProactiveLockWatch.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.wangzan101.mika.proactive.ProactiveLockWatch$poll$1 r0 = new com.wangzan101.mika.proactive.ProactiveLockWatch$poll$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
        L35:
            r0.label = r3
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r0)
            if (r7 != r1) goto L40
            return r1
        L40:
            kotlin.jvm.functions.Function0<com.wangzan101.mika.proactive.ProactiveLockWatch$Reading> r7 = r6.read
            java.lang.Object r7 = r7.invoke()
            com.wangzan101.mika.proactive.ProactiveLockWatch$Reading r7 = (com.wangzan101.mika.proactive.ProactiveLockWatch.Reading) r7
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r2 = r6._locked
            boolean r4 = r7.getLocked()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            r2.setValue(r4)
            com.wangzan101.mika.proactive.ProactiveLockWatch$Companion r2 = com.wangzan101.mika.proactive.ProactiveLockWatch.INSTANCE
            boolean r4 = r6.active
            boolean r7 = r2.shouldPoll(r4, r7)
            if (r7 != 0) goto L35
            r7 = 0
            r6.pollJob = r7
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.proactive.ProactiveLockWatch.poll(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void cancelPoll() {
        Job job = this.pollJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pollJob = null;
    }

    /* JADX INFO: compiled from: ProactiveLockWatch.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockWatch$Companion;", "", "<init>", "()V", "POLL_MS", "", "shouldPoll", "", "active", "r", "Lcom/wangzan101/mika/proactive/ProactiveLockWatch$Reading;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean shouldPoll(boolean active, Reading r) {
            Intrinsics.checkNotNullParameter(r, "r");
            return active && r.getInteractive() && r.getKeyguardLocked();
        }
    }
}
