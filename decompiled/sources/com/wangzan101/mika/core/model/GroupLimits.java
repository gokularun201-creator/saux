package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/model/GroupLimits;", "", "requestsPerMinute", "", "maxConcurrent", "dailyTokens", "", "dailyCostMicros", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)V", "getRequestsPerMinute", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxConcurrent", "getDailyTokens", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDailyCostMicros", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)Lcom/wangzan101/mika/core/model/GroupLimits;", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupLimits {
    private final Long dailyCostMicros;
    private final Long dailyTokens;
    private final Integer maxConcurrent;
    private final Integer requestsPerMinute;

    public GroupLimits() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ GroupLimits copy$default(GroupLimits groupLimits, Integer num, Integer num2, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = groupLimits.requestsPerMinute;
        }
        if ((i & 2) != 0) {
            num2 = groupLimits.maxConcurrent;
        }
        if ((i & 4) != 0) {
            l = groupLimits.dailyTokens;
        }
        if ((i & 8) != 0) {
            l2 = groupLimits.dailyCostMicros;
        }
        return groupLimits.copy(num, num2, l, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRequestsPerMinute() {
        return this.requestsPerMinute;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxConcurrent() {
        return this.maxConcurrent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDailyTokens() {
        return this.dailyTokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getDailyCostMicros() {
        return this.dailyCostMicros;
    }

    public final GroupLimits copy(Integer requestsPerMinute, Integer maxConcurrent, Long dailyTokens, Long dailyCostMicros) {
        return new GroupLimits(requestsPerMinute, maxConcurrent, dailyTokens, dailyCostMicros);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupLimits)) {
            return false;
        }
        GroupLimits groupLimits = (GroupLimits) other;
        return Intrinsics.areEqual(this.requestsPerMinute, groupLimits.requestsPerMinute) && Intrinsics.areEqual(this.maxConcurrent, groupLimits.maxConcurrent) && Intrinsics.areEqual(this.dailyTokens, groupLimits.dailyTokens) && Intrinsics.areEqual(this.dailyCostMicros, groupLimits.dailyCostMicros);
    }

    public int hashCode() {
        Integer num = this.requestsPerMinute;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.maxConcurrent;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.dailyTokens;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.dailyCostMicros;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "GroupLimits(requestsPerMinute=" + this.requestsPerMinute + ", maxConcurrent=" + this.maxConcurrent + ", dailyTokens=" + this.dailyTokens + ", dailyCostMicros=" + this.dailyCostMicros + ")";
    }

    public GroupLimits(Integer num, Integer num2, Long l, Long l2) {
        this.requestsPerMinute = num;
        this.maxConcurrent = num2;
        this.dailyTokens = l;
        this.dailyCostMicros = l2;
    }

    public /* synthetic */ GroupLimits(Integer num, Integer num2, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2);
    }

    public final Integer getRequestsPerMinute() {
        return this.requestsPerMinute;
    }

    public final Integer getMaxConcurrent() {
        return this.maxConcurrent;
    }

    public final Long getDailyTokens() {
        return this.dailyTokens;
    }

    public final Long getDailyCostMicros() {
        return this.dailyCostMicros;
    }
}
