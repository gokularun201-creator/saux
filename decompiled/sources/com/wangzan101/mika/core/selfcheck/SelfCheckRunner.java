package com.wangzan101.mika.core.selfcheck;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SelfCheckRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/selfcheck/SelfCheckRunner;", "", "port", "Lcom/wangzan101/mika/core/selfcheck/SelfCheckPort;", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "budgetMs", "<init>", "(Lcom/wangzan101/mika/core/selfcheck/SelfCheckPort;Lkotlin/jvm/functions/Function0;J)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/selfcheck/SelfCheckState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "run", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "step", "", "c", "Lcom/wangzan101/mika/core/selfcheck/SelfCheck;", RootControl.KEY_START, "(Lcom/wangzan101/mika/core/selfcheck/SelfCheck;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;", "set", "r", "Lcom/wangzan101/mika/core/selfcheck/CheckResult;", RunFacts.LEGACY_FINISH, "phase", "Lcom/wangzan101/mika/core/selfcheck/SelfCheckState$Phase;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfCheckRunner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long TOTAL_BUDGET_MS = 90000;
    private final MutableStateFlow<SelfCheckState> _state;
    private final long budgetMs;
    private final Function0<Long> now;
    private final SelfCheckPort port;
    private final StateFlow<SelfCheckState> state;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.selfcheck.SelfCheckRunner$device$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.selfcheck.SelfCheckRunner", f = "SelfCheckRunner.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "device", n = {}, s = {})
    static final class C15071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15071(Continuation<? super C15071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelfCheckRunner.this.device(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.selfcheck.SelfCheckRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.selfcheck.SelfCheckRunner", f = "SelfCheckRunner.kt", i = {0}, l = {44, 50, 50}, m = "run", n = {RootControl.KEY_START}, s = {"J$0"})
    static final class C15081 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15081(Continuation<? super C15081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelfCheckRunner.this.run(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.selfcheck.SelfCheckRunner$step$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.selfcheck.SelfCheckRunner", f = "SelfCheckRunner.kt", i = {0, 0, 0, 0}, l = {70}, m = "step", n = {"c", RootControl.KEY_START, "t0", "limit"}, s = {"L$0", "J$0", "J$1", "J$2"})
    static final class C15091 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15091(Continuation<? super C15091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelfCheckRunner.this.step(null, 0L, this);
        }
    }

    public SelfCheckRunner(SelfCheckPort port, Function0<Long> now, long j) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(now, "now");
        this.port = port;
        this.now = now;
        this.budgetMs = j;
        MutableStateFlow<SelfCheckState> MutableStateFlow = StateFlowKt.MutableStateFlow(new SelfCheckState(null, null, null, 0L, 15, null));
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.selfcheck.SelfCheckRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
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

    public /* synthetic */ SelfCheckRunner(SelfCheckPort selfCheckPort, AnonymousClass1 anonymousClass1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(selfCheckPort, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 4) != 0 ? 90000L : j);
    }

    public final StateFlow<SelfCheckState> getState() {
        return this.state;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(Continuation<? super SelfCheckState> continuation) throws Throwable {
        C15081 c15081;
        long jLongValue;
        Iterator<SelfCheck> it;
        if (continuation instanceof C15081) {
            c15081 = (C15081) continuation;
            if ((c15081.label & Integer.MIN_VALUE) != 0) {
                c15081.label -= Integer.MIN_VALUE;
            } else {
                c15081 = new C15081(continuation);
            }
        } else {
            c15081 = new C15081(continuation);
        }
        Object obj = c15081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15081.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    jLongValue = this.now.invoke().longValue();
                    this._state.setValue(new SelfCheckState(SelfCheckState.Phase.Running, null, null, 0L, 14, null));
                    it = SelfCheck.getEntries().iterator();
                } else {
                    if (i == 1) {
                        jLongValue = c15081.J$0;
                        it = (Iterator) c15081.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th = (Throwable) c15081.L$0;
                            ResultKt.throwOnFailure(obj);
                            throw th;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return this._state.getValue();
                }
                while (it.hasNext()) {
                    SelfCheck next = it.next();
                    c15081.L$0 = it;
                    c15081.J$0 = jLongValue;
                    c15081.label = 1;
                    if (step(next, jLongValue, c15081) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                finish(SelfCheckState.Phase.Done, jLongValue);
                NonCancellable nonCancellable = NonCancellable.INSTANCE;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c15081.L$0 = null;
                c15081.label = 2;
                if (BuildersKt.withContext(nonCancellable, anonymousClass2, c15081) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return this._state.getValue();
            } catch (CancellationException e) {
                finish(SelfCheckState.Phase.Cancelled, jLongValue);
                throw e;
            }
        } catch (Throwable th2) {
            NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
            AnonymousClass2 anonymousClass3 = new AnonymousClass2(null);
            c15081.L$0 = th2;
            c15081.label = 3;
            if (BuildersKt.withContext(nonCancellable2, anonymousClass3, c15081) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.selfcheck.SelfCheckRunner$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.selfcheck.SelfCheckRunner$run$2", f = "SelfCheckRunner.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SelfCheckRunner.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SelfCheckRunner selfCheckRunner = SelfCheckRunner.this;
                    Result.Companion companion = Result.INSTANCE;
                    SelfCheckPort selfCheckPort = selfCheckRunner.port;
                    this.label = 1;
                    if (selfCheckPort.release(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object step(SelfCheck selfCheck, long j, Continuation<? super Unit> continuation) {
        C15091 c15091;
        Object next;
        long jLongValue;
        long jMin;
        CheckOutcome checkOutcomeFail;
        Exception e;
        SelfCheck selfCheck2 = selfCheck;
        long j2 = j;
        if (continuation instanceof C15091) {
            c15091 = (C15091) continuation;
            if ((c15091.label & Integer.MIN_VALUE) != 0) {
                c15091.label -= Integer.MIN_VALUE;
            } else {
                c15091 = new C15091(continuation);
            }
        } else {
            c15091 = new C15091(continuation);
        }
        C15091 c15092 = c15091;
        Object objWithTimeoutOrNull = c15092.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15092.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                List<CheckResult> results = this._state.getValue().getResults();
                Iterator<T> it = selfCheck.getNeeds().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (results.get(((SelfCheck) next).ordinal()).getStatus().getPassed());
                SelfCheck selfCheck3 = (SelfCheck) next;
                if (selfCheck3 != null) {
                    CheckStatus checkStatus = CheckStatus.Skipped;
                    String key = selfCheck3.getKey();
                    String lowerCase = results.get(selfCheck3.ordinal()).getStatus().name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    set(new CheckResult(selfCheck, checkStatus, "needs " + key + " (" + lowerCase + ")", null, selfCheck3, 0L, 40, null));
                    return Unit.INSTANCE;
                }
                long jLongValue2 = this.budgetMs - (this.now.invoke().longValue() - j2);
                if (jLongValue2 <= 0) {
                    set(new CheckResult(selfCheck, CheckStatus.Skipped, "out of time", Advice.OutOfTime, null, 0L, 48, null));
                    return Unit.INSTANCE;
                }
                set(new CheckResult(selfCheck, CheckStatus.Running, null, null, null, 0L, 60, null));
                jLongValue = this.now.invoke().longValue();
                jMin = Math.min(selfCheck.getTimeoutMs(), jLongValue2);
                try {
                    SelfCheckRunner$step$outcome$1 selfCheckRunner$step$outcome$1 = new SelfCheckRunner$step$outcome$1(selfCheck2, this, null);
                    c15092.L$0 = selfCheck2;
                    c15092.J$0 = j2;
                    c15092.J$1 = jLongValue;
                    c15092.J$2 = jMin;
                    c15092.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jMin, selfCheckRunner$step$outcome$1, c15092);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (TimeoutCancellationException unused) {
                    checkOutcomeFail = CheckOutcome.INSTANCE.fail("timed out inside the check", Advice.TimedOut);
                } catch (Exception e2) {
                    e = e2;
                    checkOutcomeFail = CheckOutcome.INSTANCE.fail("error: " + e.getClass().getSimpleName(), Advice.Error);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jMin = c15092.J$2;
                jLongValue = c15092.J$1;
                long j3 = c15092.J$0;
                SelfCheck selfCheck4 = (SelfCheck) c15092.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    j2 = j3;
                    selfCheck2 = selfCheck4;
                } catch (TimeoutCancellationException unused2) {
                    j2 = j3;
                    selfCheck2 = selfCheck4;
                    checkOutcomeFail = CheckOutcome.INSTANCE.fail("timed out inside the check", Advice.TimedOut);
                } catch (Exception e3) {
                    e = e3;
                    j2 = j3;
                    selfCheck2 = selfCheck4;
                    checkOutcomeFail = CheckOutcome.INSTANCE.fail("error: " + e.getClass().getSimpleName(), Advice.Error);
                }
            }
            checkOutcomeFail = (CheckOutcome) objWithTimeoutOrNull;
            if (checkOutcomeFail == null) {
                checkOutcomeFail = CheckOutcome.INSTANCE.fail("timed out after " + INSTANCE.seconds(jMin) + " s", Advice.TimedOut);
            }
            set(new CheckResult(selfCheck2, checkOutcomeFail.getStatus(), checkOutcomeFail.getDetail(), checkOutcomeFail.getAdvice(), null, this.now.invoke().longValue() - jLongValue, 16, null));
            MutableStateFlow<SelfCheckState> mutableStateFlow = this._state;
            mutableStateFlow.setValue(SelfCheckState.copy$default(mutableStateFlow.getValue(), null, null, null, this.now.invoke().longValue() - j2, 7, null));
            return Unit.INSTANCE;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object device(Continuation<? super CheckOutcome> continuation) {
        C15071 c15071;
        if (continuation instanceof C15071) {
            c15071 = (C15071) continuation;
            if ((c15071.label & Integer.MIN_VALUE) != 0) {
                c15071.label -= Integer.MIN_VALUE;
            } else {
                c15071 = new C15071(continuation);
            }
        } else {
            c15071 = new C15071(continuation);
        }
        Object objFacts = c15071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15071.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFacts);
            SelfCheckPort selfCheckPort = this.port;
            c15071.label = 1;
            objFacts = selfCheckPort.facts(c15071);
            if (objFacts == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFacts);
        }
        DeviceFacts deviceFacts = (DeviceFacts) objFacts;
        MutableStateFlow<SelfCheckState> mutableStateFlow = this._state;
        mutableStateFlow.setValue(SelfCheckState.copy$default(mutableStateFlow.getValue(), null, null, deviceFacts, 0L, 11, null));
        return INSTANCE.judgeDevice(deviceFacts);
    }

    private final void set(CheckResult r) {
        SelfCheckState value = this._state.getValue();
        MutableStateFlow<SelfCheckState> mutableStateFlow = this._state;
        List<CheckResult> results = value.getResults();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(results, 10));
        for (CheckResult checkResult : results) {
            if (checkResult.getCheck() == r.getCheck()) {
                checkResult = r;
            }
            arrayList.add(checkResult);
        }
        mutableStateFlow.setValue(SelfCheckState.copy$default(value, null, arrayList, null, 0L, 13, null));
    }

    private final void finish(SelfCheckState.Phase phase, long start) {
        SelfCheckState value = this._state.getValue();
        MutableStateFlow<SelfCheckState> mutableStateFlow = this._state;
        long jLongValue = this.now.invoke().longValue() - start;
        List<CheckResult> results = value.getResults();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(results, 10));
        for (CheckResult checkResult : results) {
            if (!checkResult.getStatus().getFinal()) {
                checkResult = new CheckResult(checkResult.getCheck(), CheckStatus.Skipped, RemoteStatus.CANCELLED, Advice.Cancelled, null, 0L, 48, null);
            }
            arrayList.add(checkResult);
        }
        mutableStateFlow.setValue(SelfCheckState.copy$default(value, phase, arrayList, null, jLongValue, 4, null));
    }

    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/selfcheck/SelfCheckRunner$Companion;", "", "<init>", "()V", "TOTAL_BUDGET_MS", "", "seconds", "ms", "judgeDevice", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;", "f", "Lcom/wangzan101/mika/core/selfcheck/DeviceFacts;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long seconds(long ms) {
            return (ms + ((long) 999)) / ((long) 1000);
        }

        public final CheckOutcome judgeDevice(DeviceFacts f) {
            String str;
            Intrinsics.checkNotNullParameter(f, "f");
            String androidRelease = f.getAndroidRelease();
            int sdk = f.getSdk();
            String str2 = (String) CollectionsKt.firstOrNull((List) f.getAbis());
            if (str2 == null) {
                str2 = "unknown ABI";
            }
            Boolean wirelessDebugging = f.getWirelessDebugging();
            if (Intrinsics.areEqual((Object) wirelessDebugging, (Object) true)) {
                str = "present";
            } else if (Intrinsics.areEqual((Object) wirelessDebugging, (Object) false)) {
                str = "missing";
            } else {
                if (wirelessDebugging != null) {
                    throw new NoWhenBranchMatchedException();
                }
                str = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            String str3 = "Android " + androidRelease + " (SDK " + sdk + "), " + str2 + ", wireless debugging " + str;
            if (f.getSdk() < 31) {
                return CheckOutcome.INSTANCE.fail(str3 + "; phone control needs Android 12+", Advice.PhoneTooOld);
            }
            if (f.getPhoneControlUnavailable()) {
                return CheckOutcome.INSTANCE.fail(str3 + ", developer options page missing; phone control unavailable in this environment", Advice.PhoneControlUnavailable);
            }
            return Intrinsics.areEqual((Object) f.getWirelessDebugging(), (Object) false) ? CheckOutcome.INSTANCE.partial(str3, Advice.NoWirelessDebugging) : CheckOutcome.INSTANCE.pass(str3);
        }
    }
}
