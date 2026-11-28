package com.wangzan101.mika.cap.phone.setup;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.core.device.shell.BuiltinShellControl;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.PairingCode;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.settings.ui.PhoneSetupCopy;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PairingCoordinator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ \u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0086@¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\u001dJ\u0016\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0013H\u0002J\b\u0010*\u001a\u00020\u001dH\u0002J\u0006\u0010+\u001a\u00020\u001dJ\u001f\u0010,\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010.R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PairingCoordinator;", "", "context", "Landroid/content/Context;", "control", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "watch", "Lkotlinx/coroutines/Job;", "deadline", "Lcom/wangzan101/mika/cap/phone/setup/SlidingDeadline;", "shown", "Lcom/wangzan101/mika/cap/phone/setup/PairingNotice;", "_repairing", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "repairing", "Lkotlinx/coroutines/flow/StateFlow;", "getRepairing", "()Lkotlinx/coroutines/flow/StateFlow;", "submitted", "startRepair", "", "cancelRepair", "pair", "code", "", "port", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "begin", "post", HistoryRead.NOTICE, "(Lcom/wangzan101/mika/cap/phone/setup/PairingNotice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "cancelNotice", "end", "submit", "raw", "(Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/Job;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingCoordinator {

    @Deprecated
    public static final String TAG = "MikaPairing";

    @Deprecated
    public static final long WINDOW_MS = 600000;
    private final MutableStateFlow<Boolean> _repairing;
    private final Context app;
    private final BuiltinShellControl control;
    private final SlidingDeadline deadline;
    private final StateFlow<Boolean> repairing;
    private final CoroutineScope scope;
    private volatile PairingNotice shown;
    private volatile boolean submitted;
    private Job watch;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$post$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator", f = "PairingCoordinator.kt", i = {0, 1, 1}, l = {107, 111}, m = "post", n = {HistoryRead.NOTICE, HistoryRead.NOTICE, "sent"}, s = {"L$0", "L$0", "I$0"})
    static final class C09811 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09811(Continuation<? super C09811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PairingCoordinator.this.post(null, this);
        }
    }

    public PairingCoordinator(Context context, BuiltinShellControl control) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(control, "control");
        this.control = control;
        this.app = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.deadline = new SlidingDeadline(600000L, new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(SystemClock.elapsedRealtime());
            }
        });
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._repairing = MutableStateFlow;
        this.repairing = MutableStateFlow;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final StateFlow<Boolean> getRepairing() {
        return this.repairing;
    }

    public final void startRepair() {
        this._repairing.setValue(true);
    }

    public final void cancelRepair() {
        this._repairing.setValue(false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$pair$2, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$pair$2", f = "PairingCoordinator.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ Integer $port;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PairingCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Integer num, PairingCoordinator pairingCoordinator, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$port = num;
            this.this$0 = pairingCoordinator;
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$port, this.this$0, this.$code, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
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
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Integer num = this.$port;
                Log.i(PairingCoordinator.TAG, "pairing with " + (num != null ? "port " + num : "the found port"));
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new PairingCoordinator$pair$2$job$1(this.this$0, this.$code, this.$port, null), 1, null);
                this.this$0._repairing.setValue(Boxing.boxBoolean(false));
                this.this$0.submitted = false;
                this.label = 1;
                if (jobLaunch$default.join(this) == coroutine_suspended) {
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

    public final Object pair(String str, Integer num, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(num, this, str, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final synchronized void begin() {
        this.deadline.extend();
        this.control.startDiscovery();
        Job job = this.watch;
        boolean z = true;
        if (job != null && job.isActive()) {
            Log.i(TAG, "already watching; deadline extended");
            return;
        }
        BuiltinShellStatus value = this.control.getStatus().getValue();
        if (ScreenAccessibility.INSTANCE.getInstance().getValue() == null) {
            z = false;
        }
        Log.i(TAG, "watching for pairing (status " + value + ", accessibility " + z + ")");
        this.watch = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1", f = "PairingCoordinator.kt", i = {0, 0}, l = {95}, m = "invokeSuspend", n = {"reader", "notices"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PairingCoordinator.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job jobLaunch$default;
            Job job;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PairingCoordinator$begin$1$reader$1(PairingCoordinator.this, null), 3, null);
                Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PairingCoordinator$begin$1$notices$1(PairingCoordinator.this, null), 3, null);
                this.L$0 = jobLaunch$default;
                this.L$1 = jobLaunch$default2;
                this.label = 1;
                Object objAwait = PairingCoordinator.this.deadline.await(jobLaunch$default2, this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                job = jobLaunch$default2;
                obj = objAwait;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                job = (Job) this.L$1;
                jobLaunch$default = (Job) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                Log.i(PairingCoordinator.TAG, "stopped watching: no pairing within 10 min");
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                PairingCoordinator.this.cancelNotice();
            }
            Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
            PairingCoordinator.this.control.stopDiscovery();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0084 -> B:30:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object post(com.wangzan101.mika.cap.phone.setup.PairingNotice r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.wangzan101.mika.cap.phone.setup.PairingCoordinator.C09811
            if (r0 == 0) goto L14
            r0 = r10
            com.wangzan101.mika.cap.phone.setup.PairingCoordinator$post$1 r0 = (com.wangzan101.mika.cap.phone.setup.PairingCoordinator.C09811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.wangzan101.mika.cap.phone.setup.PairingCoordinator$post$1 r0 = new com.wangzan101.mika.cap.phone.setup.PairingCoordinator$post$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$0
            com.wangzan101.mika.cap.phone.setup.PairingNotice r2 = (com.wangzan101.mika.cap.phone.setup.PairingNotice) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L85
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            java.lang.Object r9 = r0.L$0
            com.wangzan101.mika.cap.phone.setup.PairingNotice r9 = (com.wangzan101.mika.cap.phone.setup.PairingNotice) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L67
        L44:
            kotlin.ResultKt.throwOnFailure(r10)
            com.wangzan101.mika.cap.phone.setup.PairingNotice$Companion r10 = com.wangzan101.mika.cap.phone.setup.PairingNotice.INSTANCE
            com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$Companion r2 = com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility.INSTANCE
            kotlinx.coroutines.flow.StateFlow r2 = r2.getInstance()
            java.lang.Object r2 = r2.getValue()
            if (r2 == 0) goto L57
            r2 = r5
            goto L58
        L57:
            r2 = r3
        L58:
            long r6 = r10.delayBefore(r9, r2)
            r0.L$0 = r9
            r0.label = r5
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r6, r0)
            if (r10 != r1) goto L67
            return r1
        L67:
            r8.show(r9)
            r2 = r9
        L6b:
            com.wangzan101.mika.cap.phone.setup.PairingNotice$Companion r9 = com.wangzan101.mika.cap.phone.setup.PairingNotice.INSTANCE
            java.lang.Long r9 = r9.realertAfter(r2, r3)
            if (r9 == 0) goto L96
            long r9 = r9.longValue()
            r0.L$0 = r2
            r0.I$0 = r3
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r9, r0)
            if (r9 != r1) goto L84
            return r1
        L84:
            r9 = r3
        L85:
            com.wangzan101.mika.cap.phone.setup.PairingNotice r10 = r8.shown
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r2)
            if (r10 != 0) goto L90
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L90:
            r8.show(r2)
            int r3 = r9 + 1
            goto L6b
        L96:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.setup.PairingCoordinator.post(com.wangzan101.mika.cap.phone.setup.PairingNotice, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void show(PairingNotice notice) {
        Log.i(TAG, "show notification " + Reflection.getOrCreateKotlinClass(notice.getClass()).getSimpleName());
        this.shown = notice;
        PairingNotifier pairingNotifier = PairingNotifier.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        pairingNotifier.show(app, notice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelNotice() {
        this.shown = null;
        PairingNotifier pairingNotifier = PairingNotifier.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        pairingNotifier.cancel(app);
    }

    public final synchronized void end() {
        Job job = this.watch;
        if (job != null && job.isActive()) {
            Log.i(TAG, "stopped watching");
        }
        Job job2 = this.watch;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.watch = null;
        this._repairing.setValue(false);
        this.control.stopDiscovery();
        cancelNotice();
    }

    public final Job submit(String raw, Integer port) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strNormalize = PairingCode.INSTANCE.normalize(raw);
        if (strNormalize == null) {
            Log.i(TAG, "entered code is not 6 digits");
            show(new PairingNotice.EnterCode(port, PhoneSetupCopy.INSTANCE.getNOTIFY_CODE_INVALID(), false, 4, null));
            return null;
        }
        this.submitted = true;
        begin();
        show(PairingNotice.Working.INSTANCE);
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09821(strNormalize, port, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$submit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$submit$1", f = "PairingCoordinator.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    static final class C09821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ Integer $port;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09821(String str, Integer num, Continuation<? super C09821> continuation) {
            super(2, continuation);
            this.$code = str;
            this.$port = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PairingCoordinator.this.new C09821(this.$code, this.$port, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PairingCoordinator.this.pair(this.$code, this.$port, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PairingCoordinator$Companion;", "", "<init>", "()V", "TAG", "", "WINDOW_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
