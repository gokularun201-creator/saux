package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunMetrics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J~\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0003HÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0011\u0010\"\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001b¨\u00068"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunStats;", "", "runs", "", "succeeded", "medianTotalMs", "", "medianFirstFeedbackMs", "avgModelCalls", "", "avgTokens", "totalMs", "modelMs", "observeMs", "actMs", "otherMs", "<init>", "(IIJLjava/lang/Long;DDJJJJJ)V", "getRuns", "()I", "getSucceeded", "getMedianTotalMs", "()J", "getMedianFirstFeedbackMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAvgModelCalls", "()D", "getAvgTokens", "getTotalMs", "getModelMs", "getObserveMs", "getActMs", "getOtherMs", "successRate", "getSuccessRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IIJLjava/lang/Long;DDJJJJJ)Lcom/wangzan101/mika/core/run/record/RunStats;", "equals", "", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RunStats {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long actMs;
    private final double avgModelCalls;
    private final double avgTokens;
    private final Long medianFirstFeedbackMs;
    private final long medianTotalMs;
    private final long modelMs;
    private final long observeMs;
    private final long otherMs;
    private final int runs;
    private final int succeeded;
    private final long totalMs;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRuns() {
        return this.runs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getActMs() {
        return this.actMs;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getOtherMs() {
        return this.otherMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSucceeded() {
        return this.succeeded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMedianTotalMs() {
        return this.medianTotalMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getMedianFirstFeedbackMs() {
        return this.medianFirstFeedbackMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getAvgModelCalls() {
        return this.avgModelCalls;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getAvgTokens() {
        return this.avgTokens;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTotalMs() {
        return this.totalMs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getModelMs() {
        return this.modelMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getObserveMs() {
        return this.observeMs;
    }

    public final RunStats copy(int runs, int succeeded, long medianTotalMs, Long medianFirstFeedbackMs, double avgModelCalls, double avgTokens, long totalMs, long modelMs, long observeMs, long actMs, long otherMs) {
        return new RunStats(runs, succeeded, medianTotalMs, medianFirstFeedbackMs, avgModelCalls, avgTokens, totalMs, modelMs, observeMs, actMs, otherMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunStats)) {
            return false;
        }
        RunStats runStats = (RunStats) other;
        return this.runs == runStats.runs && this.succeeded == runStats.succeeded && this.medianTotalMs == runStats.medianTotalMs && Intrinsics.areEqual(this.medianFirstFeedbackMs, runStats.medianFirstFeedbackMs) && Double.compare(this.avgModelCalls, runStats.avgModelCalls) == 0 && Double.compare(this.avgTokens, runStats.avgTokens) == 0 && this.totalMs == runStats.totalMs && this.modelMs == runStats.modelMs && this.observeMs == runStats.observeMs && this.actMs == runStats.actMs && this.otherMs == runStats.otherMs;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.runs) * 31) + Integer.hashCode(this.succeeded)) * 31) + Long.hashCode(this.medianTotalMs)) * 31;
        Long l = this.medianFirstFeedbackMs;
        return ((((((((((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Double.hashCode(this.avgModelCalls)) * 31) + Double.hashCode(this.avgTokens)) * 31) + Long.hashCode(this.totalMs)) * 31) + Long.hashCode(this.modelMs)) * 31) + Long.hashCode(this.observeMs)) * 31) + Long.hashCode(this.actMs)) * 31) + Long.hashCode(this.otherMs);
    }

    public String toString() {
        return "RunStats(runs=" + this.runs + ", succeeded=" + this.succeeded + ", medianTotalMs=" + this.medianTotalMs + ", medianFirstFeedbackMs=" + this.medianFirstFeedbackMs + ", avgModelCalls=" + this.avgModelCalls + ", avgTokens=" + this.avgTokens + ", totalMs=" + this.totalMs + ", modelMs=" + this.modelMs + ", observeMs=" + this.observeMs + ", actMs=" + this.actMs + ", otherMs=" + this.otherMs + ")";
    }

    public RunStats(int i, int i2, long j, Long l, double d, double d2, long j2, long j3, long j4, long j5, long j6) {
        this.runs = i;
        this.succeeded = i2;
        this.medianTotalMs = j;
        this.medianFirstFeedbackMs = l;
        this.avgModelCalls = d;
        this.avgTokens = d2;
        this.totalMs = j2;
        this.modelMs = j3;
        this.observeMs = j4;
        this.actMs = j5;
        this.otherMs = j6;
    }

    public final int getRuns() {
        return this.runs;
    }

    public final int getSucceeded() {
        return this.succeeded;
    }

    public final long getMedianTotalMs() {
        return this.medianTotalMs;
    }

    public final Long getMedianFirstFeedbackMs() {
        return this.medianFirstFeedbackMs;
    }

    public final double getAvgModelCalls() {
        return this.avgModelCalls;
    }

    public final double getAvgTokens() {
        return this.avgTokens;
    }

    public final long getTotalMs() {
        return this.totalMs;
    }

    public final long getModelMs() {
        return this.modelMs;
    }

    public final long getObserveMs() {
        return this.observeMs;
    }

    public final long getActMs() {
        return this.actMs;
    }

    public final long getOtherMs() {
        return this.otherMs;
    }

    public final double getSuccessRate() {
        int i = this.runs;
        if (i == 0) {
            return 0.0d;
        }
        return ((double) this.succeeded) / ((double) i);
    }

    /* JADX INFO: compiled from: RunMetrics.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunStats$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/run/record/RunStats;", "runs", "", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "median", "", "xs", "(Ljava/util/List;)Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RunStats of(List<RunMetrics> runs) {
            int i;
            double size;
            Intrinsics.checkNotNullParameter(runs, "runs");
            int size2 = runs.size();
            List<RunMetrics> list = runs;
            int modelCalls = 0;
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((RunMetrics) it.next()).getSucceeded() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Long.valueOf(((RunMetrics) it2.next()).getTotalMs()));
            }
            Long lMedian = median(arrayList);
            long jLongValue = lMedian != null ? lMedian.longValue() : 0L;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                Long firstFeedbackMs = ((RunMetrics) it3.next()).getFirstFeedbackMs();
                if (firstFeedbackMs != null) {
                    arrayList2.add(firstFeedbackMs);
                }
            }
            Long lMedian2 = median(arrayList2);
            double size3 = 0.0d;
            if (runs.isEmpty()) {
                size = 0.0d;
            } else {
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    modelCalls += ((RunMetrics) it4.next()).getModelCalls();
                }
                size = ((double) modelCalls) / ((double) runs.size());
            }
            if (!runs.isEmpty()) {
                Iterator<T> it5 = list.iterator();
                long tokens = 0;
                while (it5.hasNext()) {
                    tokens += ((RunMetrics) it5.next()).getTokens();
                }
                size3 = tokens / ((double) runs.size());
            }
            Iterator<T> it6 = list.iterator();
            long totalMs = 0;
            while (it6.hasNext()) {
                totalMs += ((RunMetrics) it6.next()).getTotalMs();
            }
            Iterator<T> it7 = list.iterator();
            long modelMs = 0;
            while (it7.hasNext()) {
                modelMs += ((RunMetrics) it7.next()).getModelMs();
            }
            Iterator<T> it8 = list.iterator();
            long observeMs = 0;
            while (it8.hasNext()) {
                observeMs += ((RunMetrics) it8.next()).getObserveMs();
            }
            Iterator<T> it9 = list.iterator();
            long actMs = 0;
            while (it9.hasNext()) {
                actMs += ((RunMetrics) it9.next()).getActMs();
            }
            Iterator<T> it10 = list.iterator();
            long otherMs = 0;
            while (it10.hasNext()) {
                otherMs += ((RunMetrics) it10.next()).getOtherMs();
            }
            return new RunStats(size2, i, jLongValue, lMedian2, size, size3, totalMs, modelMs, observeMs, actMs, otherMs);
        }

        public final Long median(List<Long> xs) {
            Intrinsics.checkNotNullParameter(xs, "xs");
            if (xs.isEmpty()) {
                return null;
            }
            List listSorted = CollectionsKt.sorted(xs);
            int size = listSorted.size() / 2;
            return listSorted.size() % 2 == 1 ? (Long) listSorted.get(size) : Long.valueOf((((Number) listSorted.get(size - 1)).longValue() + ((Number) listSorted.get(size)).longValue()) / ((long) 2));
        }
    }
}
