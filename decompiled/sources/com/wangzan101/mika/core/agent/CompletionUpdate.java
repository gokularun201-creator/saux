package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0016\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/agent/CompletionUpdate;", "", "criteria", "", "", "metric", "Lcom/wangzan101/mika/core/agent/MetricUpdate;", "allCriteriaMet", "", "confirmed", "", "", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/core/agent/MetricUpdate;Ljava/lang/Boolean;Ljava/util/Set;)V", "getCriteria", "()Ljava/util/List;", "getMetric", "()Lcom/wangzan101/mika/core/agent/MetricUpdate;", "getAllCriteriaMet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConfirmed", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Lcom/wangzan101/mika/core/agent/MetricUpdate;Ljava/lang/Boolean;Ljava/util/Set;)Lcom/wangzan101/mika/core/agent/CompletionUpdate;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompletionUpdate {
    private final Boolean allCriteriaMet;
    private final Set<Integer> confirmed;
    private final List<String> criteria;
    private final MetricUpdate metric;

    public CompletionUpdate() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompletionUpdate copy$default(CompletionUpdate completionUpdate, List list, MetricUpdate metricUpdate, Boolean bool, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            list = completionUpdate.criteria;
        }
        if ((i & 2) != 0) {
            metricUpdate = completionUpdate.metric;
        }
        if ((i & 4) != 0) {
            bool = completionUpdate.allCriteriaMet;
        }
        if ((i & 8) != 0) {
            set = completionUpdate.confirmed;
        }
        return completionUpdate.copy(list, metricUpdate, bool, set);
    }

    public final List<String> component1() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MetricUpdate getMetric() {
        return this.metric;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }

    public final Set<Integer> component4() {
        return this.confirmed;
    }

    public final CompletionUpdate copy(List<String> criteria, MetricUpdate metric, Boolean allCriteriaMet, Set<Integer> confirmed) {
        Intrinsics.checkNotNullParameter(confirmed, "confirmed");
        return new CompletionUpdate(criteria, metric, allCriteriaMet, confirmed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletionUpdate)) {
            return false;
        }
        CompletionUpdate completionUpdate = (CompletionUpdate) other;
        return Intrinsics.areEqual(this.criteria, completionUpdate.criteria) && Intrinsics.areEqual(this.metric, completionUpdate.metric) && Intrinsics.areEqual(this.allCriteriaMet, completionUpdate.allCriteriaMet) && Intrinsics.areEqual(this.confirmed, completionUpdate.confirmed);
    }

    public int hashCode() {
        List<String> list = this.criteria;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        MetricUpdate metricUpdate = this.metric;
        int iHashCode2 = (iHashCode + (metricUpdate == null ? 0 : metricUpdate.hashCode())) * 31;
        Boolean bool = this.allCriteriaMet;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + this.confirmed.hashCode();
    }

    public String toString() {
        return "CompletionUpdate(criteria=" + this.criteria + ", metric=" + this.metric + ", allCriteriaMet=" + this.allCriteriaMet + ", confirmed=" + this.confirmed + ")";
    }

    public CompletionUpdate(List<String> list, MetricUpdate metricUpdate, Boolean bool, Set<Integer> confirmed) {
        Intrinsics.checkNotNullParameter(confirmed, "confirmed");
        this.criteria = list;
        this.metric = metricUpdate;
        this.allCriteriaMet = bool;
        this.confirmed = confirmed;
    }

    public final List<String> getCriteria() {
        return this.criteria;
    }

    public final MetricUpdate getMetric() {
        return this.metric;
    }

    public final Boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }

    public /* synthetic */ CompletionUpdate(List list, MetricUpdate metricUpdate, Boolean bool, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : metricUpdate, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? SetsKt.emptySet() : set);
    }

    public final Set<Integer> getConfirmed() {
        return this.confirmed;
    }
}
