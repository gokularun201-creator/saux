package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitBreaker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001a\u001b\u001cB+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\fJ\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\fJ\u0012\u0010\u0018\u001a\u00020\u00122\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/CircuitBreaker;", "", "failureThreshold", "", "resetTimeoutMs", "", "clock", "Lkotlin/Function0;", "<init>", "(IJLkotlin/jvm/functions/Function0;)V", "targets", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/wangzan101/mika/core/model/CircuitBreaker$TargetEntry;", "allowRequest", "", "target", "recordSuccess", "", "recordFailure", "error", "Lcom/wangzan101/mika/core/model/ModelError;", "getState", "Lcom/wangzan101/mika/core/model/CircuitBreaker$State;", "reset", "isTrippableError", "State", "TargetEntry", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CircuitBreaker {
    public static final int DEFAULT_FAILURE_THRESHOLD = 3;
    public static final long DEFAULT_RESET_TIMEOUT_MS = 30000;
    private final Function0<Long> clock;
    private final int failureThreshold;
    private final long resetTimeoutMs;
    private final ConcurrentHashMap<String, TargetEntry> targets;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<CircuitBreaker> shared$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.model.CircuitBreaker$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CircuitBreaker.shared_delegate$lambda$2();
        }
    });

    /* JADX INFO: compiled from: CircuitBreaker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/CircuitBreaker$State;", "", "<init>", "(Ljava/lang/String;I)V", "Closed", "Open", "HalfOpen", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        Closed,
        Open,
        HalfOpen;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CircuitBreaker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.Closed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.Open.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.HalfOpen.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CircuitBreaker() {
        this(0, 0L, null, 7, null);
    }

    public CircuitBreaker(int i, long j, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.failureThreshold = i;
        this.resetTimeoutMs = j;
        this.clock = clock;
        this.targets = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.CircuitBreaker$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitBreaker.kt */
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

    public /* synthetic */ CircuitBreaker(int i, long j, AnonymousClass1 anonymousClass1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i, (i2 & 2) != 0 ? 30000L : j, (i2 & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: compiled from: CircuitBreaker.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/model/CircuitBreaker$TargetEntry;", "", "state", "Lcom/wangzan101/mika/core/model/CircuitBreaker$State;", "consecutiveFailures", "", "lastFailureTime", "", "probeInFlight", "", "<init>", "(Lcom/wangzan101/mika/core/model/CircuitBreaker$State;IJZ)V", "getState", "()Lcom/wangzan101/mika/core/model/CircuitBreaker$State;", "setState", "(Lcom/wangzan101/mika/core/model/CircuitBreaker$State;)V", "getConsecutiveFailures", "()I", "setConsecutiveFailures", "(I)V", "getLastFailureTime", "()J", "setLastFailureTime", "(J)V", "getProbeInFlight", "()Z", "setProbeInFlight", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class TargetEntry {
        private volatile int consecutiveFailures;
        private volatile long lastFailureTime;
        private volatile boolean probeInFlight;
        private volatile State state;

        public TargetEntry() {
            this(null, 0, 0L, false, 15, null);
        }

        public static /* synthetic */ TargetEntry copy$default(TargetEntry targetEntry, State state, int i, long j, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                state = targetEntry.state;
            }
            if ((i2 & 2) != 0) {
                i = targetEntry.consecutiveFailures;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                j = targetEntry.lastFailureTime;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                z = targetEntry.probeInFlight;
            }
            return targetEntry.copy(state, i3, j2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final State getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getConsecutiveFailures() {
            return this.consecutiveFailures;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getLastFailureTime() {
            return this.lastFailureTime;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getProbeInFlight() {
            return this.probeInFlight;
        }

        public final TargetEntry copy(State state, int consecutiveFailures, long lastFailureTime, boolean probeInFlight) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new TargetEntry(state, consecutiveFailures, lastFailureTime, probeInFlight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TargetEntry)) {
                return false;
            }
            TargetEntry targetEntry = (TargetEntry) other;
            return this.state == targetEntry.state && this.consecutiveFailures == targetEntry.consecutiveFailures && this.lastFailureTime == targetEntry.lastFailureTime && this.probeInFlight == targetEntry.probeInFlight;
        }

        public int hashCode() {
            return (((((this.state.hashCode() * 31) + Integer.hashCode(this.consecutiveFailures)) * 31) + Long.hashCode(this.lastFailureTime)) * 31) + Boolean.hashCode(this.probeInFlight);
        }

        public String toString() {
            return "TargetEntry(state=" + this.state + ", consecutiveFailures=" + this.consecutiveFailures + ", lastFailureTime=" + this.lastFailureTime + ", probeInFlight=" + this.probeInFlight + ")";
        }

        public TargetEntry(State state, int i, long j, boolean z) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.consecutiveFailures = i;
            this.lastFailureTime = j;
            this.probeInFlight = z;
        }

        public /* synthetic */ TargetEntry(State state, int i, long j, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? State.Closed : state, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 0L : j, (i2 & 8) == 0 ? z : false);
        }

        public final State getState() {
            return this.state;
        }

        public final void setState(State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.state = state;
        }

        public final int getConsecutiveFailures() {
            return this.consecutiveFailures;
        }

        public final void setConsecutiveFailures(int i) {
            this.consecutiveFailures = i;
        }

        public final long getLastFailureTime() {
            return this.lastFailureTime;
        }

        public final void setLastFailureTime(long j) {
            this.lastFailureTime = j;
        }

        public final boolean getProbeInFlight() {
            return this.probeInFlight;
        }

        public final void setProbeInFlight(boolean z) {
            this.probeInFlight = z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    public final synchronized boolean allowRequest(String target) {
        boolean z;
        Intrinsics.checkNotNullParameter(target, "target");
        ConcurrentHashMap<String, TargetEntry> concurrentHashMap = this.targets;
        TargetEntry targetEntry = concurrentHashMap.get(target);
        if (targetEntry == null) {
            targetEntry = new TargetEntry(null, 0, 0L, false, 15, null);
            TargetEntry targetEntryPutIfAbsent = concurrentHashMap.putIfAbsent(target, targetEntry);
            if (targetEntryPutIfAbsent != null) {
                targetEntry = targetEntryPutIfAbsent;
            }
        }
        TargetEntry targetEntry2 = targetEntry;
        long jLongValue = this.clock.invoke().longValue();
        int i = WhenMappings.$EnumSwitchMapping$0[targetEntry2.getState().ordinal()];
        z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (targetEntry2.getProbeInFlight()) {
                    z = false;
                } else {
                    targetEntry2.setProbeInFlight(true);
                }
            } else if (jLongValue - targetEntry2.getLastFailureTime() >= this.resetTimeoutMs) {
                targetEntry2.setState(State.HalfOpen);
                targetEntry2.setProbeInFlight(true);
            } else {
                z = false;
            }
        }
        return z;
    }

    public final synchronized void recordSuccess(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        TargetEntry targetEntry = this.targets.get(target);
        if (targetEntry == null) {
            return;
        }
        targetEntry.setState(State.Closed);
        targetEntry.setConsecutiveFailures(0);
        targetEntry.setProbeInFlight(false);
    }

    public static /* synthetic */ void recordFailure$default(CircuitBreaker circuitBreaker, String str, ModelError modelError, int i, Object obj) {
        if ((i & 2) != 0) {
            modelError = null;
        }
        circuitBreaker.recordFailure(str, modelError);
    }

    public final synchronized void recordFailure(String target, ModelError error) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (isTrippableError(error)) {
            ConcurrentHashMap<String, TargetEntry> concurrentHashMap = this.targets;
            TargetEntry targetEntry = concurrentHashMap.get(target);
            if (targetEntry == null) {
                targetEntry = new TargetEntry(null, 0, 0L, false, 15, null);
                TargetEntry targetEntryPutIfAbsent = concurrentHashMap.putIfAbsent(target, targetEntry);
                if (targetEntryPutIfAbsent != null) {
                    targetEntry = targetEntryPutIfAbsent;
                }
            }
            TargetEntry targetEntry2 = targetEntry;
            targetEntry2.setConsecutiveFailures(targetEntry2.getConsecutiveFailures() + 1);
            targetEntry2.setLastFailureTime(this.clock.invoke().longValue());
            targetEntry2.setProbeInFlight(false);
            if (targetEntry2.getState() == State.HalfOpen || targetEntry2.getConsecutiveFailures() >= this.failureThreshold) {
                targetEntry2.setState(State.Open);
            }
        }
    }

    public final synchronized State getState(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        TargetEntry targetEntry = this.targets.get(target);
        if (targetEntry == null) {
            return State.Closed;
        }
        if (targetEntry.getState() == State.Open && this.clock.invoke().longValue() - targetEntry.getLastFailureTime() >= this.resetTimeoutMs) {
            return State.HalfOpen;
        }
        return targetEntry.getState();
    }

    public static /* synthetic */ void reset$default(CircuitBreaker circuitBreaker, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        circuitBreaker.reset(str);
    }

    public final synchronized void reset(String target) {
        try {
            if (target != null) {
                this.targets.remove(target);
            } else {
                this.targets.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean isTrippableError(ModelError error) {
        if (error == null) {
            return true;
        }
        if (error instanceof ModelError.Server) {
            int status = ((ModelError.Server) error).getStatus();
            if (500 <= status && status < 600) {
                return true;
            }
        } else if ((error instanceof ModelError.Network) || (error instanceof ModelError.Proxy) || (error instanceof ModelError.StreamCut)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: compiled from: CircuitBreaker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/model/CircuitBreaker$Companion;", "", "<init>", "()V", "DEFAULT_FAILURE_THRESHOLD", "", "DEFAULT_RESET_TIMEOUT_MS", "", "shared", "Lcom/wangzan101/mika/core/model/CircuitBreaker;", "getShared", "()Lcom/wangzan101/mika/core/model/CircuitBreaker;", "shared$delegate", "Lkotlin/Lazy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CircuitBreaker getShared() {
            return (CircuitBreaker) CircuitBreaker.shared$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CircuitBreaker shared_delegate$lambda$2() {
        return new CircuitBreaker(0, 0L, null, 7, null);
    }
}
