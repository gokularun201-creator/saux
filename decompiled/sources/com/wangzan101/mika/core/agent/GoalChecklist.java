package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/agent/GoalChecklist;", "", "items", "", "", "confirmed", "", "", "stale", "", "<init>", "(Ljava/util/List;Ljava/util/Set;Z)V", "getItems", "()Ljava/util/List;", "getConfirmed", "()Ljava/util/Set;", "getStale", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GoalChecklist {
    private final Set<Integer> confirmed;
    private final List<String> items;
    private final boolean stale;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoalChecklist copy$default(GoalChecklist goalChecklist, List list, Set set, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = goalChecklist.items;
        }
        if ((i & 2) != 0) {
            set = goalChecklist.confirmed;
        }
        if ((i & 4) != 0) {
            z = goalChecklist.stale;
        }
        return goalChecklist.copy(list, set, z);
    }

    public final List<String> component1() {
        return this.items;
    }

    public final Set<Integer> component2() {
        return this.confirmed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getStale() {
        return this.stale;
    }

    public final GoalChecklist copy(List<String> items, Set<Integer> confirmed, boolean stale) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(confirmed, "confirmed");
        return new GoalChecklist(items, confirmed, stale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoalChecklist)) {
            return false;
        }
        GoalChecklist goalChecklist = (GoalChecklist) other;
        return Intrinsics.areEqual(this.items, goalChecklist.items) && Intrinsics.areEqual(this.confirmed, goalChecklist.confirmed) && this.stale == goalChecklist.stale;
    }

    public int hashCode() {
        return (((this.items.hashCode() * 31) + this.confirmed.hashCode()) * 31) + Boolean.hashCode(this.stale);
    }

    public String toString() {
        return "GoalChecklist(items=" + this.items + ", confirmed=" + this.confirmed + ", stale=" + this.stale + ")";
    }

    public GoalChecklist(List<String> items, Set<Integer> confirmed, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(confirmed, "confirmed");
        this.items = items;
        this.confirmed = confirmed;
        this.stale = z;
    }

    public final Set<Integer> getConfirmed() {
        return this.confirmed;
    }

    public final List<String> getItems() {
        return this.items;
    }

    public final boolean getStale() {
        return this.stale;
    }
}
