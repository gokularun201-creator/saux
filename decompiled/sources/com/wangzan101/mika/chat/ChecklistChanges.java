package com.wangzan101.mika.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedChecklists.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ChecklistChanges;", "", "added", "", "", "removed", "reordered", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getAdded", "()Ljava/util/List;", "getRemoved", "getReordered", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChecklistChanges {
    public static final int $stable = 8;
    private final List<String> added;
    private final List<String> removed;
    private final boolean reordered;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChecklistChanges copy$default(ChecklistChanges checklistChanges, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = checklistChanges.added;
        }
        if ((i & 2) != 0) {
            list2 = checklistChanges.removed;
        }
        if ((i & 4) != 0) {
            z = checklistChanges.reordered;
        }
        return checklistChanges.copy(list, list2, z);
    }

    public final List<String> component1() {
        return this.added;
    }

    public final List<String> component2() {
        return this.removed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReordered() {
        return this.reordered;
    }

    public final ChecklistChanges copy(List<String> added, List<String> removed, boolean reordered) {
        Intrinsics.checkNotNullParameter(added, "added");
        Intrinsics.checkNotNullParameter(removed, "removed");
        return new ChecklistChanges(added, removed, reordered);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChecklistChanges)) {
            return false;
        }
        ChecklistChanges checklistChanges = (ChecklistChanges) other;
        return Intrinsics.areEqual(this.added, checklistChanges.added) && Intrinsics.areEqual(this.removed, checklistChanges.removed) && this.reordered == checklistChanges.reordered;
    }

    public int hashCode() {
        return (((this.added.hashCode() * 31) + this.removed.hashCode()) * 31) + Boolean.hashCode(this.reordered);
    }

    public String toString() {
        return "ChecklistChanges(added=" + this.added + ", removed=" + this.removed + ", reordered=" + this.reordered + ")";
    }

    public ChecklistChanges(List<String> added, List<String> removed, boolean z) {
        Intrinsics.checkNotNullParameter(added, "added");
        Intrinsics.checkNotNullParameter(removed, "removed");
        this.added = added;
        this.removed = removed;
        this.reordered = z;
    }

    public final List<String> getAdded() {
        return this.added;
    }

    public final List<String> getRemoved() {
        return this.removed;
    }

    public final boolean getReordered() {
        return this.reordered;
    }
}
