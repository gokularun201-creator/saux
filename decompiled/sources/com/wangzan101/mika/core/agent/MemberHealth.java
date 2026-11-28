package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\tJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/agent/MemberHealth;", "", "consecutiveFailures", "", "calls", "", "failures", "cooldownUntilMs", "ewmaLatencyMs", "", "latencySamples", "lastError", "", "<init>", "(IJJJDILjava/lang/String;)V", "getConsecutiveFailures", "()I", "getCalls", "()J", "getFailures", "getCooldownUntilMs", "getEwmaLatencyMs", "()D", "getLatencySamples", "getLastError", "()Ljava/lang/String;", "score", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemberHealth {
    private final long calls;
    private final int consecutiveFailures;
    private final long cooldownUntilMs;
    private final double ewmaLatencyMs;
    private final long failures;
    private final String lastError;
    private final int latencySamples;

    public MemberHealth() {
        this(0, 0L, 0L, 0L, 0.0d, 0, null, 127, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getConsecutiveFailures() {
        return this.consecutiveFailures;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCalls() {
        return this.calls;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getFailures() {
        return this.failures;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCooldownUntilMs() {
        return this.cooldownUntilMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getEwmaLatencyMs() {
        return this.ewmaLatencyMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLatencySamples() {
        return this.latencySamples;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastError() {
        return this.lastError;
    }

    public final MemberHealth copy(int consecutiveFailures, long calls, long failures, long cooldownUntilMs, double ewmaLatencyMs, int latencySamples, String lastError) {
        return new MemberHealth(consecutiveFailures, calls, failures, cooldownUntilMs, ewmaLatencyMs, latencySamples, lastError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberHealth)) {
            return false;
        }
        MemberHealth memberHealth = (MemberHealth) other;
        return this.consecutiveFailures == memberHealth.consecutiveFailures && this.calls == memberHealth.calls && this.failures == memberHealth.failures && this.cooldownUntilMs == memberHealth.cooldownUntilMs && Double.compare(this.ewmaLatencyMs, memberHealth.ewmaLatencyMs) == 0 && this.latencySamples == memberHealth.latencySamples && Intrinsics.areEqual(this.lastError, memberHealth.lastError);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.consecutiveFailures) * 31) + Long.hashCode(this.calls)) * 31) + Long.hashCode(this.failures)) * 31) + Long.hashCode(this.cooldownUntilMs)) * 31) + Double.hashCode(this.ewmaLatencyMs)) * 31) + Integer.hashCode(this.latencySamples)) * 31;
        String str = this.lastError;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "MemberHealth(consecutiveFailures=" + this.consecutiveFailures + ", calls=" + this.calls + ", failures=" + this.failures + ", cooldownUntilMs=" + this.cooldownUntilMs + ", ewmaLatencyMs=" + this.ewmaLatencyMs + ", latencySamples=" + this.latencySamples + ", lastError=" + this.lastError + ")";
    }

    public MemberHealth(int i, long j, long j2, long j3, double d, int i2, String str) {
        this.consecutiveFailures = i;
        this.calls = j;
        this.failures = j2;
        this.cooldownUntilMs = j3;
        this.ewmaLatencyMs = d;
        this.latencySamples = i2;
        this.lastError = str;
    }

    public /* synthetic */ MemberHealth(int i, long j, long j2, long j3, double d, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? 0L : j2, (i3 & 8) == 0 ? j3 : 0L, (i3 & 16) != 0 ? 0.0d : d, (i3 & 32) == 0 ? i2 : 0, (i3 & 64) != 0 ? null : str);
    }

    public final int getConsecutiveFailures() {
        return this.consecutiveFailures;
    }

    public final long getCalls() {
        return this.calls;
    }

    public final long getFailures() {
        return this.failures;
    }

    public final long getCooldownUntilMs() {
        return this.cooldownUntilMs;
    }

    public final double getEwmaLatencyMs() {
        return this.ewmaLatencyMs;
    }

    public final int getLatencySamples() {
        return this.latencySamples;
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final double score() {
        if (this.latencySamples == 0) {
            return Double.MAX_VALUE;
        }
        return this.ewmaLatencyMs * (((double) 1) + (((double) this.consecutiveFailures) * 2.0d));
    }
}
