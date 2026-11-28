package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J?\u0010&\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/agent/CompletionPlan;", "", "criteria", "", "", "metric", "Lcom/wangzan101/mika/core/agent/ProgressMetric;", "allCriteriaMet", "", "confirmedIds", "", "", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/core/agent/ProgressMetric;ZLjava/util/Set;)V", "getCriteria", "()Ljava/util/List;", "getMetric", "()Lcom/wangzan101/mika/core/agent/ProgressMetric;", "getAllCriteriaMet", "()Z", "getConfirmedIds", "()Ljava/util/Set;", "complete", "getComplete", "state", "Lcom/wangzan101/mika/core/agent/RunProgress$Task;", "stale", "apply", "u", "Lcom/wangzan101/mika/core/agent/CompletionUpdate;", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/run/record/RunEvent$Criteria;", "atMs", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompletionPlan {
    private final boolean allCriteriaMet;
    private final Set<Integer> confirmedIds;
    private final List<String> criteria;
    private final ProgressMetric metric;

    public CompletionPlan() {
        this(null, null, false, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompletionPlan copy$default(CompletionPlan completionPlan, List list, ProgressMetric progressMetric, boolean z, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            list = completionPlan.criteria;
        }
        if ((i & 2) != 0) {
            progressMetric = completionPlan.metric;
        }
        if ((i & 4) != 0) {
            z = completionPlan.allCriteriaMet;
        }
        if ((i & 8) != 0) {
            set = completionPlan.confirmedIds;
        }
        return completionPlan.copy(list, progressMetric, z, set);
    }

    public final List<String> component1() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProgressMetric getMetric() {
        return this.metric;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }

    public final Set<Integer> component4() {
        return this.confirmedIds;
    }

    public final CompletionPlan copy(List<String> criteria, ProgressMetric metric, boolean allCriteriaMet, Set<Integer> confirmedIds) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(confirmedIds, "confirmedIds");
        return new CompletionPlan(criteria, metric, allCriteriaMet, confirmedIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletionPlan)) {
            return false;
        }
        CompletionPlan completionPlan = (CompletionPlan) other;
        return Intrinsics.areEqual(this.criteria, completionPlan.criteria) && Intrinsics.areEqual(this.metric, completionPlan.metric) && this.allCriteriaMet == completionPlan.allCriteriaMet && Intrinsics.areEqual(this.confirmedIds, completionPlan.confirmedIds);
    }

    public int hashCode() {
        int iHashCode = this.criteria.hashCode() * 31;
        ProgressMetric progressMetric = this.metric;
        return ((((iHashCode + (progressMetric == null ? 0 : progressMetric.hashCode())) * 31) + Boolean.hashCode(this.allCriteriaMet)) * 31) + this.confirmedIds.hashCode();
    }

    public String toString() {
        return "CompletionPlan(criteria=" + this.criteria + ", metric=" + this.metric + ", allCriteriaMet=" + this.allCriteriaMet + ", confirmedIds=" + this.confirmedIds + ")";
    }

    public CompletionPlan(List<String> criteria, ProgressMetric progressMetric, boolean z, Set<Integer> confirmedIds) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(confirmedIds, "confirmedIds");
        this.criteria = criteria;
        this.metric = progressMetric;
        this.allCriteriaMet = z;
        this.confirmedIds = confirmedIds;
    }

    public /* synthetic */ CompletionPlan(List list, ProgressMetric progressMetric, boolean z, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : progressMetric, (i & 4) != 0 ? false : z, (i & 8) != 0 ? SetsKt.emptySet() : set);
    }

    public final List<String> getCriteria() {
        return this.criteria;
    }

    public final ProgressMetric getMetric() {
        return this.metric;
    }

    public final boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }

    public final Set<Integer> getConfirmedIds() {
        return this.confirmedIds;
    }

    public final boolean getComplete() {
        ProgressMetric progressMetric;
        if (this.criteria.size() > 1) {
            if (this.confirmedIds.size() != this.criteria.size()) {
                return false;
            }
        } else if (!this.allCriteriaMet && this.confirmedIds.isEmpty() && ((progressMetric = this.metric) == null || !progressMetric.getReached() || this.metric.getPart())) {
            return false;
        }
        return true;
    }

    public final RunProgress.Task state(boolean stale) {
        if (this.criteria.size() > 1) {
            return new RunProgress.Task("", Integer.valueOf(this.confirmedIds.size()), Integer.valueOf(this.criteria.size()), null, new GoalChecklist(this.criteria, this.confirmedIds, stale && !getComplete()));
        }
        ProgressMetric progressMetric = this.metric;
        if (progressMetric != null) {
            return progressMetric.state();
        }
        return null;
    }

    public final CompletionPlan apply(CompletionUpdate u) {
        ProgressMetric progressMetric;
        Integer num;
        Integer num2;
        String str;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(u, "u");
        List<String> criteria = u.getCriteria();
        if (criteria == null) {
            criteria = this.criteria;
        }
        if (!Intrinsics.areEqual(CollectionsKt.take(criteria, this.criteria.size()), this.criteria)) {
            throw new IllegalArgumentException("criteria IDs cannot be removed or reassigned".toString());
        }
        Set<Integer> confirmed = u.getConfirmed();
        if (!(confirmed instanceof Collection) || !confirmed.isEmpty()) {
            Iterator<T> it = confirmed.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (1 > iIntValue || iIntValue > criteria.size()) {
                    throw new IllegalArgumentException("unknown criterion ID".toString());
                }
            }
        }
        MetricUpdate metric = u.getMetric();
        if (metric != null) {
            ProgressMetric progressMetric2 = this.metric;
            if (progressMetric2 == null || (metric.getName() != null && !Intrinsics.areEqual(metric.getName(), progressMetric2.getName()))) {
                progressMetric2 = null;
            }
            String name = metric.getName();
            if (name == null) {
                name = progressMetric2 != null ? progressMetric2.getName() : null;
                if (name == null) {
                    throw new IllegalArgumentException("metric.name is required");
                }
            }
            String str2 = name;
            Integer done = metric.getDone();
            if (done != null) {
                num = done;
            } else if (progressMetric2 != null) {
                done = progressMetric2.getDone();
                num = done;
            } else {
                num = null;
            }
            Integer total = metric.getTotal();
            if (total != null) {
                num2 = total;
            } else if (progressMetric2 != null) {
                total = progressMetric2.getTotal();
                num2 = total;
            } else {
                num2 = null;
            }
            String boundary = metric.getBoundary();
            if (boundary != null) {
                str = boundary;
            } else if (progressMetric2 != null) {
                boundary = progressMetric2.getBoundary();
                str = boundary;
            } else {
                str = null;
            }
            Boolean part = metric.getPart();
            if (part != null) {
                zBooleanValue = part.booleanValue();
            } else {
                Boolean boolValueOf = progressMetric2 != null ? Boolean.valueOf(progressMetric2.getPart()) : null;
                zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
            }
            progressMetric = new ProgressMetric(str2, num, num2, str, zBooleanValue);
        } else {
            progressMetric = this.metric;
        }
        Boolean allCriteriaMet = u.getAllCriteriaMet();
        return new CompletionPlan(criteria, progressMetric, allCriteriaMet != null ? allCriteriaMet.booleanValue() : this.allCriteriaMet, SetsKt.plus((Set) this.confirmedIds, (Iterable) u.getConfirmed()));
    }

    public final RunEvent.Criteria event(long atMs) {
        List<String> list = this.criteria;
        List listEmptyList = CollectionsKt.emptyList();
        ProgressMetric progressMetric = this.metric;
        return new RunEvent.Criteria(atMs, (List) list, listEmptyList, (String) null, false, progressMetric != null ? progressMetric.event() : null, getComplete(), (Set) (this.criteria.size() > 1 ? this.confirmedIds : null), 24, (DefaultConstructorMarker) null);
    }
}
