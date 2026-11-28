package com.wangzan101.mika.proactive;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.usage.ProactiveBudget;
import com.wangzan101.mika.core.proactive.NoticeInbox;
import com.wangzan101.mika.core.proactive.ProactiveCall;
import com.wangzan101.mika.core.proactive.TargetedModel;
import com.wangzan101.mika.core.proactive.TriageConsent;
import com.wangzan101.mika.core.proactive.TriageGate;
import com.wangzan101.mika.core.proactive.TriageItem;
import com.wangzan101.mika.core.proactive.TriagePlan;
import com.wangzan101.mika.core.proactive.TriagePlanner;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: TriageRunner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010,\u001a\u00020\u0014H\u0002J*\u00102\u001a\u00020\u00142\f\u00103\u001a\b\u0012\u0004\u0012\u00020\b0 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u00104J\u0006\u00105\u001a\u00020\u0014J\u001a\u00106\u001a\u00020\u00142\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0013J\u0006\u00108\u001a\u00020\u0014J\u0006\u00109\u001a\u00020\u0014J\u0006\u0010:\u001a\u00020\u0014J\b\u0010;\u001a\u00020\u0014H\u0002J\b\u0010<\u001a\u00020\u0014H\u0002J\u0018\u0010=\u001a\u00020\u00142\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020\u000eH\u0002J\b\u0010@\u001a\u00020\bH\u0002J\n\u0010A\u001a\u0004\u0018\u00010BH\u0002J\b\u0010C\u001a\u00020DH\u0002J\b\u0010E\u001a\u00020\u0014H\u0002J\u0010\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020DH\u0002J\u0010\u0010H\u001a\u00020\u00142\u0006\u0010G\u001a\u00020DH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/¨\u0006I"}, d2 = {"Lcom/wangzan101/mika/proactive/TriageRunner;", "", "inbox", "Lcom/wangzan101/mika/core/proactive/NoticeInbox;", "hooks", "Lcom/wangzan101/mika/proactive/TriageHooks;", "on", "Lkotlin/Function0;", "", "consent", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "budgetLimit", "", "language", "", "clock", "planner", "Lcom/wangzan101/mika/core/proactive/TriagePlanner;", "log", "Lkotlin/Function1;", "", "surfaceCap", "", "suspended", "slot", "Lcom/wangzan101/mika/proactive/RequestSlot;", "<init>", "(Lcom/wangzan101/mika/core/proactive/NoticeInbox;Lcom/wangzan101/mika/proactive/TriageHooks;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/proactive/TriagePlanner;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/proactive/RequestSlot;)V", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/proactive/TriageState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "host", "Lkotlinx/coroutines/CoroutineScope;", "readLocked", "timer", "Lkotlinx/coroutines/Job;", "inFlight", "unreachable", "unreachableUntilMs", "unreachableTarget", "reachableAgain", "timerActive", "getTimerActive$app_release", "()Z", "requestActive", "getRequestActive$app_release", "watch", "locked", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "poke", "dropApps", "keep", "retryFailed", "budgetChanged", "clear", "evaluate", "evaluateOrThrow", "send", "scope", "packageName", "budgetLeft", "triageExhausted", "Lcom/wangzan101/mika/core/model/usage/ProactiveBudget$Limit;", "budgetStatus", "Lcom/wangzan101/mika/proactive/TriageStatus;", "stopRequest", "stopAndPublish", NotificationCompat.CATEGORY_STATUS, "publish", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TriageRunner {
    public static final int $stable = 8;
    private final Function0<Long> budgetLimit;
    private final Function0<Long> clock;
    private final Function0<TriageConsent> consent;
    private final TriageHooks hooks;
    private CoroutineScope host;
    private Job inFlight;
    private final NoticeInbox inbox;
    private final Function0<String> language;
    private final Function1<String, Unit> log;
    private final MutableStateFlow<TriageState> mutable;
    private final Function0<Boolean> on;
    private final TriagePlanner planner;
    private Function0<Boolean> readLocked;
    private final RequestSlot slot;
    private final StateFlow<TriageState> state;
    private final Function0<Integer> surfaceCap;
    private final Function0<Boolean> suspended;
    private Job timer;
    private int unreachable;
    private TriageConsent unreachableTarget;
    private long unreachableUntilMs;

    /* JADX INFO: compiled from: TriageRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TriageGate.values().length];
            try {
                iArr[TriageGate.NoModel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriageGate.NeedsConsent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TriagePlan.Why.values().length];
            try {
                iArr2[TriagePlan.Why.Locked.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TriagePlan.Why.Nothing.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TriagePlan.Why.BudgetUsedUp.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TriagePlan.Why.Busy.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TriagePlan.Why.InFlight.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$watch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TriageRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner", f = "TriageRunner.kt", i = {0}, l = {139}, m = "watch", n = {"mine"}, s = {"L$0"})
    static final class C15921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15921(Continuation<? super C15921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriageRunner.this.watch(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$1() {
        return 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean readLocked$lambda$3() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TriageRunner(NoticeInbox inbox, TriageHooks hooks, Function0<Boolean> on, Function0<TriageConsent> consent, Function0<Long> budgetLimit, Function0<String> language, Function0<Long> clock, TriagePlanner planner, Function1<? super String, Unit> log, Function0<Integer> surfaceCap, Function0<Boolean> suspended, RequestSlot slot) {
        Intrinsics.checkNotNullParameter(inbox, "inbox");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        Intrinsics.checkNotNullParameter(on, "on");
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(budgetLimit, "budgetLimit");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(planner, "planner");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(surfaceCap, "surfaceCap");
        Intrinsics.checkNotNullParameter(suspended, "suspended");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.inbox = inbox;
        this.hooks = hooks;
        this.on = on;
        this.consent = consent;
        this.budgetLimit = budgetLimit;
        this.language = language;
        this.clock = clock;
        this.planner = planner;
        this.log = log;
        this.surfaceCap = surfaceCap;
        this.suspended = suspended;
        this.slot = slot;
        MutableStateFlow<TriageState> MutableStateFlow = StateFlowKt.MutableStateFlow(new TriageState(null, null, null, 7, null));
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.readLocked = new Function0() { // from class: com.wangzan101.mika.proactive.TriageRunner$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TriageRunner.readLocked$lambda$3());
            }
        };
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: TriageRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ TriageRunner(NoticeInbox noticeInbox, TriageHooks triageHooks, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, TriagePlanner triagePlanner, Function1 function5, Function0 function6, Function0 function7, RequestSlot requestSlot, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(noticeInbox, triageHooks, function0, function1, function2, function3, (i & 64) != 0 ? AnonymousClass1.INSTANCE : function4, (i & 128) != 0 ? new TriagePlanner(null, 0L, 0, 0, 15, null) : triagePlanner, (i & 256) != 0 ? new Function1() { // from class: com.wangzan101.mika.proactive.TriageRunner$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TriageRunner._init_$lambda$0((String) obj);
            }
        } : function5, (i & 512) != 0 ? new Function0() { // from class: com.wangzan101.mika.proactive.TriageRunner$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(TriageRunner._init_$lambda$1());
            }
        } : function6, (i & 1024) != 0 ? new Function0() { // from class: com.wangzan101.mika.proactive.TriageRunner$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TriageRunner._init_$lambda$2());
            }
        } : function7, (i & 2048) != 0 ? new RequestSlot() : requestSlot);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final StateFlow<TriageState> getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reachableAgain() {
        this.unreachable = 0;
        this.unreachableUntilMs = 0L;
        this.unreachableTarget = null;
    }

    public final boolean getTimerActive$app_release() {
        Job job = this.timer;
        return job != null && job.isActive();
    }

    public final boolean getRequestActive$app_release() {
        Job job = this.inFlight;
        return job != null && job.isActive();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object watch(StateFlow<Boolean> stateFlow, Function0<Boolean> function0, Continuation<? super Unit> continuation) throws Throwable {
        C15921 c15921;
        Ref.ObjectRef objectRef;
        TriageStatus triageStatus;
        if (continuation instanceof C15921) {
            c15921 = (C15921) continuation;
            if ((c15921.label & Integer.MIN_VALUE) != 0) {
                c15921.label -= Integer.MIN_VALUE;
            } else {
                c15921 = new C15921(continuation);
            }
        } else {
            c15921 = new C15921(continuation);
        }
        Object obj = c15921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15921.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                C15932 c15932 = new C15932(objectRef2, this, function0, stateFlow, null);
                c15921.L$0 = objectRef2;
                c15921.label = 1;
                if (CoroutineScopeKt.coroutineScope(c15932, c15921) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } catch (Throwable th) {
                th = th;
                objectRef = objectRef2;
                if (this.host == objectRef.element) {
                    this.host = null;
                    this.timer = null;
                    this.inFlight = null;
                    this.planner.abort();
                    if (this.on.invoke().booleanValue()) {
                        triageStatus = TriageStatus.Paused;
                    } else {
                        triageStatus = TriageStatus.Off;
                    }
                    publish(triageStatus);
                    this.slot.unlisten(this);
                    this.slot.release(this);
                    this.slot.wakeOthers(this);
                }
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) c15921.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                if (this.host == objectRef.element) {
                    this.host = null;
                    this.timer = null;
                    this.inFlight = null;
                    this.planner.abort();
                    if (this.on.invoke().booleanValue()) {
                        triageStatus = TriageStatus.Paused;
                    } else {
                        triageStatus = TriageStatus.Off;
                    }
                    publish(triageStatus);
                    this.slot.unlisten(this);
                    this.slot.release(this);
                    this.slot.wakeOthers(this);
                }
                throw th;
            }
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$watch$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TriageRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner$watch$2", f = "TriageRunner.kt", i = {}, l = {TarConstants.LF_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class C15932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
        final /* synthetic */ StateFlow<Boolean> $locked;
        final /* synthetic */ Ref.ObjectRef<CoroutineScope> $mine;
        final /* synthetic */ Function0<Boolean> $readLocked;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TriageRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15932(Ref.ObjectRef<CoroutineScope> objectRef, TriageRunner triageRunner, Function0<Boolean> function0, StateFlow<Boolean> stateFlow, Continuation<? super C15932> continuation) {
            super(2, continuation);
            this.$mine = objectRef;
            this.this$0 = triageRunner;
            this.$readLocked = function0;
            this.$locked = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15932 c15932 = new C15932(this.$mine, this.this$0, this.$readLocked, this.$locked, continuation);
            c15932.L$0 = obj;
            return c15932;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<?> continuation) {
            return ((C15932) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r11v2, types: [T, kotlinx.coroutines.CoroutineScope] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ?? r11 = (CoroutineScope) this.L$0;
                this.$mine.element = r11;
                Job job = this.this$0.timer;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.this$0.timer = null;
                Job job2 = this.this$0.inFlight;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                this.this$0.inFlight = null;
                this.this$0.slot.release(this.this$0);
                this.this$0.planner.abort();
                this.this$0.reachableAgain();
                this.this$0.host = r11;
                RequestSlot requestSlot = this.this$0.slot;
                final TriageRunner triageRunner = this.this$0;
                requestSlot.listen(triageRunner, new Function0() { // from class: com.wangzan101.mika.proactive.TriageRunner$watch$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TriageRunner.C15932.invokeSuspend$lambda$0(triageRunner);
                    }
                });
                this.this$0.readLocked = this.$readLocked;
                BuildersKt__Builders_commonKt.launch$default(r11, null, null, new C02252(this.this$0, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(r11, null, null, new AnonymousClass3(this.$locked, this.this$0, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(r11, null, null, new AnonymousClass4(this.this$0, null), 3, null);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(TriageRunner triageRunner) {
            triageRunner.evaluate();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$watch$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TriageRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner$watch$2$2", f = "TriageRunner.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
        static final class C02252 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TriageRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02252(TriageRunner triageRunner, Continuation<? super C02252> continuation) {
                super(2, continuation);
                this.this$0 = triageRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02252(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02252) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<NoticeInbox.Snapshot> state = this.this$0.inbox.getState();
                    final TriageRunner triageRunner = this.this$0;
                    this.label = 1;
                    if (state.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.TriageRunner.watch.2.2.1
                        public final Object emit(NoticeInbox.Snapshot snapshot, Continuation<? super Unit> continuation) {
                            triageRunner.evaluate();
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((NoticeInbox.Snapshot) obj2, (Continuation<? super Unit>) continuation);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$watch$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: TriageRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner$watch$2$3", f = "TriageRunner.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ StateFlow<Boolean> $locked;
            int label;
            final /* synthetic */ TriageRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(StateFlow<Boolean> stateFlow, TriageRunner triageRunner, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$locked = stateFlow;
                this.this$0 = triageRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$locked, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> stateFlow = this.$locked;
                    final TriageRunner triageRunner = this.this$0;
                    this.label = 1;
                    if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.TriageRunner.watch.2.3.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            triageRunner.evaluate();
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

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$watch$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: TriageRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner$watch$2$4", f = "TriageRunner.kt", i = {}, l = {TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TriageRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(TriageRunner triageRunner, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = triageRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> busy = this.this$0.hooks.getBusy();
                    final TriageRunner triageRunner = this.this$0;
                    this.label = 1;
                    if (busy.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.TriageRunner.watch.2.4.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            triageRunner.evaluate();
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
    }

    public final void poke() {
        if (this.host != null) {
            evaluate();
        } else {
            publish(this.on.invoke().booleanValue() ? TriageStatus.Paused : TriageStatus.Off);
        }
    }

    public final void dropApps(Function1<? super String, Boolean> keep) {
        Intrinsics.checkNotNullParameter(keep, "keep");
        String inFlightPackage = this.planner.getInFlightPackage();
        if (inFlightPackage == null || keep.invoke(inFlightPackage).booleanValue()) {
            return;
        }
        stopRequest();
        poke();
    }

    public final void retryFailed() {
        this.planner.retryFailed(this.clock.invoke().longValue());
        reachableAgain();
        poke();
    }

    public final void budgetChanged() {
        this.planner.clearBudgetLatch();
        poke();
    }

    public final void clear() {
        stopRequest();
        Job job = this.timer;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timer = null;
        this.planner.clear();
        publish(this.on.invoke().booleanValue() ? TriageStatus.Paused : TriageStatus.Off);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void evaluate() {
        boolean z;
        try {
            evaluateOrThrow();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.log.invoke("triage evaluate failed: " + e2.getClass().getSimpleName());
            if (this.inFlight == null && this.planner.getInFlightNow()) {
                this.planner.fail(this.clock.invoke().longValue());
            }
            try {
                z = !this.readLocked.invoke().booleanValue();
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception unused) {
                z = false;
            }
            if (this.inFlight == null || !z) {
                stopAndPublish(TriageStatus.Idle);
            } else {
                publish(TriageStatus.Sending);
            }
        }
    }

    private final void evaluateOrThrow() {
        TriageStatus triageStatusBudgetStatus;
        TriageConsent triageConsent;
        CoroutineScope coroutineScope = this.host;
        if (coroutineScope == null) {
            return;
        }
        Job job = this.timer;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timer = null;
        long jLongValue = this.clock.invoke().longValue();
        this.planner.sync(this.inbox.getState().getValue(), jLongValue);
        if (!this.on.invoke().booleanValue()) {
            stopAndPublish(TriageStatus.Off);
            return;
        }
        if (this.suspended.invoke().booleanValue()) {
            stopAndPublish(TriageStatus.Suspended);
            return;
        }
        if (this.readLocked.invoke().booleanValue()) {
            stopAndPublish(TriageStatus.Locked);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[TriageGate.INSTANCE.of(true, this.consent.invoke(), this.hooks.getTarget().invoke()).ordinal()];
        if (i == 1) {
            stopAndPublish(TriageStatus.NoModel);
            return;
        }
        if (i == 2) {
            stopAndPublish(TriageStatus.NeedsConsent);
            return;
        }
        if (this.unreachable > 0 && ((triageConsent = this.unreachableTarget) == null || !triageConsent.covers(this.hooks.getTarget().invoke()))) {
            reachableAgain();
        }
        long j = this.unreachableUntilMs - jLongValue;
        if (this.unreachable > 0 && j > 0 && j <= ((Number) CollectionsKt.last((List) TriagePlanner.INSTANCE.getBACKOFF_MS())).longValue()) {
            this.timer = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C15911(j, this, null), 3, null);
            publish(TriageStatus.Unreachable);
            return;
        }
        TriagePlan triagePlanPlan = this.planner.plan(true, this.hooks.getBusy().getValue().booleanValue(), budgetLeft(), jLongValue);
        if (triagePlanPlan instanceof TriagePlan.Send) {
            if (this.slot.heldByOther(this)) {
                publish(TriageStatus.Waiting);
                return;
            } else {
                send(coroutineScope, ((TriagePlan.Send) triagePlanPlan).getPackageName());
                return;
            }
        }
        if (triagePlanPlan instanceof TriagePlan.WaitUntil) {
            this.timer = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(triagePlanPlan, jLongValue, this, null), 3, null);
            publish(TriageStatus.Waiting);
            return;
        }
        if (!(triagePlanPlan instanceof TriagePlan.Idle)) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[((TriagePlan.Idle) triagePlanPlan).getWhy().ordinal()];
        if (i2 == 1) {
            triageStatusBudgetStatus = TriageStatus.Locked;
        } else if (i2 == 2) {
            triageStatusBudgetStatus = TriageStatus.Idle;
        } else if (i2 == 3) {
            triageStatusBudgetStatus = budgetStatus();
        } else if (i2 == 4) {
            triageStatusBudgetStatus = TriageStatus.Busy;
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            triageStatusBudgetStatus = TriageStatus.Sending;
        }
        publish(triageStatusBudgetStatus);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$evaluateOrThrow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TriageRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner$evaluateOrThrow$1", f = "TriageRunner.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    static final class C15911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $offlineFor;
        int label;
        final /* synthetic */ TriageRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15911(long j, TriageRunner triageRunner, Continuation<? super C15911> continuation) {
            super(2, continuation);
            this.$offlineFor = j;
            this.this$0 = triageRunner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15911(this.$offlineFor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.$offlineFor, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.timer = null;
            this.this$0.evaluate();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TriageRunner$evaluateOrThrow$2, reason: invalid class name */
    /* JADX INFO: compiled from: TriageRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner$evaluateOrThrow$2", f = "TriageRunner.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $now;
        final /* synthetic */ TriagePlan $plan;
        int label;
        final /* synthetic */ TriageRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(TriagePlan triagePlan, long j, TriageRunner triageRunner, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$plan = triagePlan;
            this.$now = j;
            this.this$0 = triageRunner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$plan, this.$now, this.this$0, continuation);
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
                if (DelayKt.delay(RangesKt.coerceAtLeast(((TriagePlan.WaitUntil) this.$plan).getAtMs() - this.$now, 0L), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.timer = null;
            this.this$0.evaluate();
            return Unit.INSTANCE;
        }
    }

    private final void send(CoroutineScope scope, String packageName) {
        List<TriageItem> listBegin = this.planner.begin(packageName);
        if (listBegin.isEmpty()) {
            publish(TriageStatus.Idle);
            return;
        }
        TriageConsent triageConsentInvoke = this.consent.invoke();
        try {
            TargetedModel targetedModelInvoke = this.hooks.getModel().invoke(ProactiveCall.Triage);
            if (targetedModelInvoke == null || triageConsentInvoke == null) {
                this.planner.abort();
                publish(TriageStatus.NoModel);
                return;
            }
            if (!triageConsentInvoke.covers(targetedModelInvoke.getTarget())) {
                this.planner.abort();
                this.log.invoke("triage not sent: target is not the consented one");
                publish(TriageStatus.NeedsConsent);
                return;
            }
            ChatModel model = targetedModelInvoke.getModel();
            String strInvoke = this.language.invoke();
            publish(TriageStatus.Sending);
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, CoroutineStart.LAZY, new TriageRunner$send$job$1(model, strInvoke, listBegin, this, targetedModelInvoke, triageConsentInvoke, null), 1, null);
            this.slot.take(this);
            this.inFlight = jobLaunch$default;
            jobLaunch$default.start();
        } catch (Exception e) {
            this.planner.fail(this.clock.invoke().longValue());
            this.log.invoke("triage model unavailable: " + e.getClass().getSimpleName());
            publish(TriageStatus.Idle);
        }
    }

    private final boolean budgetLeft() {
        return triageExhausted() == null;
    }

    private final ProactiveBudget.Limit triageExhausted() {
        return ProactiveBudget.INSTANCE.triageExhausted(this.hooks.getTokensToday().invoke().longValue(), this.hooks.getCallsToday().invoke().longValue(), this.budgetLimit.invoke().longValue());
    }

    private final TriageStatus budgetStatus() {
        ProactiveBudget.Limit limitTriageExhausted = triageExhausted();
        if (limitTriageExhausted == null && (limitTriageExhausted = ProactiveBudget.INSTANCE.exhausted(this.hooks.getTokensToday().invoke().longValue(), this.hooks.getCallsToday().invoke().longValue(), this.budgetLimit.invoke().longValue())) == null) {
            limitTriageExhausted = ProactiveBudget.Limit.Tokens;
        }
        return limitTriageExhausted == ProactiveBudget.Limit.Calls ? TriageStatus.CallsUsedUp : TriageStatus.TokensUsedUp;
    }

    private final void stopRequest() {
        Job job = this.inFlight;
        if (job == null) {
            return;
        }
        this.inFlight = null;
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        this.planner.abort();
        this.log.invoke("triage request cancelled");
        this.slot.release(this);
        this.slot.wakeOthers(this);
    }

    private final void stopAndPublish(TriageStatus status) {
        stopRequest();
        publish(status);
    }

    private final void publish(TriageStatus status) {
        this.mutable.setValue(new TriageState(status, this.planner.marks(), this.planner.counts()));
    }
}
