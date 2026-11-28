package com.wangzan101.mika.core.net;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RateLimitGovernor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006J\u001d\u0010\u0014\u001a\u00020\r2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/net/RateLimitGovernor;", "", "<init>", "()V", "states", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/wangzan101/mika/core/net/RateLimitGovernor$State;", "systemMonotonicMs", "Lkotlin/Function0;", "", "nowMs", "awaitClear", "", "providerKey", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportRateLimited", "retryAfterMs", "(Ljava/lang/String;Ljava/lang/Long;)J", "reportSuccess", "reset", "clock", "reset$core", "backoff", "n", "", "MIN_RETRY_AFTER_MS", "RETRY_AFTER_CAP", "BASE_BACKOFF_MS", "MAX_BACKOFF_MS", "State", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RateLimitGovernor {
    private static final long BASE_BACKOFF_MS = 1000;
    private static final long MAX_BACKOFF_MS = 60000;
    private static final long MIN_RETRY_AFTER_MS = 1000;
    private static final long RETRY_AFTER_CAP = 30000;
    private static volatile Function0<Long> nowMs;
    private static final Function0<Long> systemMonotonicMs;
    public static final RateLimitGovernor INSTANCE = new RateLimitGovernor();
    private static final ConcurrentHashMap<String, State> states = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.wangzan101.mika.core.net.RateLimitGovernor$awaitClear$1, reason: invalid class name */
    /* JADX INFO: compiled from: RateLimitGovernor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.net.RateLimitGovernor", f = "RateLimitGovernor.kt", i = {0, 0}, l = {36}, m = "awaitClear", n = {"s", "until"}, s = {"L$0", "J$0"})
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
            return RateLimitGovernor.this.awaitClear(null, this);
        }
    }

    private RateLimitGovernor() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RateLimitGovernor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/net/RateLimitGovernor$State;", "", "<init>", "()V", "cooldownUntilMs", "", "getCooldownUntilMs", "()J", "setCooldownUntilMs", "(J)V", "consecutive429", "", "getConsecutive429", "()I", "setConsecutive429", "(I)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class State {
        private volatile int consecutive429;
        private volatile long cooldownUntilMs;

        public final long getCooldownUntilMs() {
            return this.cooldownUntilMs;
        }

        public final void setCooldownUntilMs(long j) {
            this.cooldownUntilMs = j;
        }

        public final int getConsecutive429() {
            return this.consecutive429;
        }

        public final void setConsecutive429(int i) {
            this.consecutive429 = i;
        }
    }

    static {
        Function0<Long> function0 = new Function0() { // from class: com.wangzan101.mika.core.net.RateLimitGovernor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(RateLimitGovernor.systemMonotonicMs$lambda$0());
            }
        };
        systemMonotonicMs = function0;
        nowMs = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long systemMonotonicMs$lambda$0() {
        return System.nanoTime() / 1000000;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0071 -> B:26:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x0073
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitClear(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.wangzan101.mika.core.net.RateLimitGovernor.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r11
            com.wangzan101.mika.core.net.RateLimitGovernor$awaitClear$1 r0 = (com.wangzan101.mika.core.net.RateLimitGovernor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.wangzan101.mika.core.net.RateLimitGovernor$awaitClear$1 r0 = new com.wangzan101.mika.core.net.RateLimitGovernor$awaitClear$1
            r0.<init>(r11)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            long r5 = r0.J$0
            java.lang.Object r10 = r0.L$0
            com.wangzan101.mika.core.net.RateLimitGovernor$State r10 = (com.wangzan101.mika.core.net.RateLimitGovernor.State) r10
            kotlin.ResultKt.throwOnFailure(r9)
            goto L74
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.wangzan101.mika.core.net.RateLimitGovernor$State> r9 = com.wangzan101.mika.core.net.RateLimitGovernor.states
            java.lang.Object r9 = r9.get(r10)
            com.wangzan101.mika.core.net.RateLimitGovernor$State r9 = (com.wangzan101.mika.core.net.RateLimitGovernor.State) r9
            if (r9 != 0) goto L4a
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L4a:
            r10 = r9
        L4b:
            long r5 = r10.getCooldownUntilMs()
            kotlin.jvm.functions.Function0<java.lang.Long> r9 = com.wangzan101.mika.core.net.RateLimitGovernor.nowMs
            java.lang.Object r9 = r9.invoke()
            java.lang.Number r9 = (java.lang.Number) r9
            long r7 = r9.longValue()
            long r7 = r5 - r7
            int r9 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r9 > 0) goto L67
            r10.setCooldownUntilMs(r3)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L67:
            r0.L$0 = r10
            r0.J$0 = r5
            r0.label = r2
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r9 != r11) goto L74
            return r11
        L74:
            long r7 = r10.getCooldownUntilMs()
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 != 0) goto L4b
            r10.setCooldownUntilMs(r3)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.net.RateLimitGovernor.awaitClear(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final State reportRateLimited$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new State();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final State reportRateLimited$lambda$2(Function1 function1, Object obj) {
        return (State) function1.invoke(obj);
    }

    public final long reportRateLimited(String providerKey, Long retryAfterMs) {
        long jBackoff;
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        ConcurrentHashMap<String, State> concurrentHashMap = states;
        final Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.net.RateLimitGovernor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RateLimitGovernor.reportRateLimited$lambda$1((String) obj);
            }
        };
        State stateComputeIfAbsent = concurrentHashMap.computeIfAbsent(providerKey, new Function() { // from class: com.wangzan101.mika.core.net.RateLimitGovernor$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return RateLimitGovernor.reportRateLimited$lambda$2(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(stateComputeIfAbsent, "computeIfAbsent(...)");
        State state = stateComputeIfAbsent;
        if (retryAfterMs != null) {
            state.setConsecutive429(0);
            jBackoff = RangesKt.coerceIn(retryAfterMs.longValue(), 1000L, 30000L);
        } else {
            int consecutive429 = state.getConsecutive429() + 1;
            state.setConsecutive429(consecutive429);
            jBackoff = backoff(consecutive429);
        }
        state.setCooldownUntilMs(nowMs.invoke().longValue() + jBackoff);
        return jBackoff;
    }

    public final void reportSuccess(String providerKey) {
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        State state = states.get(providerKey);
        if (state != null) {
            state.setCooldownUntilMs(0L);
            state.setConsecutive429(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void reset$core$default(RateLimitGovernor rateLimitGovernor, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = systemMonotonicMs;
        }
        rateLimitGovernor.reset$core(function0);
    }

    public final void reset$core(Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        states.clear();
        nowMs = clock;
    }

    private final long backoff(int n) {
        int iMin = Math.min(n - 1, 6);
        long j = 1000;
        for (int i = 0; i < iMin; i++) {
            j *= (long) 2;
        }
        return Math.min(j, 60000L);
    }
}
