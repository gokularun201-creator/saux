package com.wangzan101.mika.task.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTimelineViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J0\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/task/ui/StepTiming;", "", "modelMs", "", "toolMs", "retryMs", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;J)V", "getModelMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getToolMs", "getRetryMs", "()J", "totalMs", "getTotalMs", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Long;J)Lcom/wangzan101/mika/task/ui/StepTiming;", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepTiming {
    public static final int $stable = 0;
    private final Long modelMs;
    private final long retryMs;
    private final Long toolMs;

    public StepTiming() {
        this(null, null, 0L, 7, null);
    }

    public static /* synthetic */ StepTiming copy$default(StepTiming stepTiming, Long l, Long l2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            l = stepTiming.modelMs;
        }
        if ((i & 2) != 0) {
            l2 = stepTiming.toolMs;
        }
        if ((i & 4) != 0) {
            j = stepTiming.retryMs;
        }
        return stepTiming.copy(l, l2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getModelMs() {
        return this.modelMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getToolMs() {
        return this.toolMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getRetryMs() {
        return this.retryMs;
    }

    public final StepTiming copy(Long modelMs, Long toolMs, long retryMs) {
        return new StepTiming(modelMs, toolMs, retryMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepTiming)) {
            return false;
        }
        StepTiming stepTiming = (StepTiming) other;
        return Intrinsics.areEqual(this.modelMs, stepTiming.modelMs) && Intrinsics.areEqual(this.toolMs, stepTiming.toolMs) && this.retryMs == stepTiming.retryMs;
    }

    public int hashCode() {
        Long l = this.modelMs;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.toolMs;
        return ((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31) + Long.hashCode(this.retryMs);
    }

    public String toString() {
        return "StepTiming(modelMs=" + this.modelMs + ", toolMs=" + this.toolMs + ", retryMs=" + this.retryMs + ")";
    }

    public StepTiming(Long l, Long l2, long j) {
        this.modelMs = l;
        this.toolMs = l2;
        this.retryMs = j;
    }

    public /* synthetic */ StepTiming(Long l, Long l2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? 0L : j);
    }

    public final Long getModelMs() {
        return this.modelMs;
    }

    public final Long getToolMs() {
        return this.toolMs;
    }

    public final long getRetryMs() {
        return this.retryMs;
    }

    public final Long getTotalMs() {
        Long l = this.modelMs;
        if (l == null || this.toolMs == null) {
            return null;
        }
        return Long.valueOf(l.longValue() + this.toolMs.longValue());
    }
}
