package com.wangzan101.mika.proactive;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.proactive.TriageCounts;
import com.wangzan101.mika.core.proactive.TriageMark;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TriageRunner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/proactive/TriageState;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/proactive/TriageStatus;", "marks", "", "", "Lcom/wangzan101/mika/core/proactive/TriageMark;", "counts", "Lcom/wangzan101/mika/core/proactive/TriageCounts;", "<init>", "(Lcom/wangzan101/mika/proactive/TriageStatus;Ljava/util/Map;Lcom/wangzan101/mika/core/proactive/TriageCounts;)V", "getStatus", "()Lcom/wangzan101/mika/proactive/TriageStatus;", "getMarks", "()Ljava/util/Map;", "getCounts", "()Lcom/wangzan101/mika/core/proactive/TriageCounts;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TriageState {
    public static final int $stable = 8;
    private final TriageCounts counts;
    private final Map<String, TriageMark> marks;
    private final TriageStatus status;

    public TriageState() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TriageState copy$default(TriageState triageState, TriageStatus triageStatus, Map map, TriageCounts triageCounts, int i, Object obj) {
        if ((i & 1) != 0) {
            triageStatus = triageState.status;
        }
        if ((i & 2) != 0) {
            map = triageState.marks;
        }
        if ((i & 4) != 0) {
            triageCounts = triageState.counts;
        }
        return triageState.copy(triageStatus, map, triageCounts);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TriageStatus getStatus() {
        return this.status;
    }

    public final Map<String, TriageMark> component2() {
        return this.marks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TriageCounts getCounts() {
        return this.counts;
    }

    public final TriageState copy(TriageStatus status, Map<String, ? extends TriageMark> marks, TriageCounts counts) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(marks, "marks");
        Intrinsics.checkNotNullParameter(counts, "counts");
        return new TriageState(status, marks, counts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriageState)) {
            return false;
        }
        TriageState triageState = (TriageState) other;
        return this.status == triageState.status && Intrinsics.areEqual(this.marks, triageState.marks) && Intrinsics.areEqual(this.counts, triageState.counts);
    }

    public int hashCode() {
        return (((this.status.hashCode() * 31) + this.marks.hashCode()) * 31) + this.counts.hashCode();
    }

    public String toString() {
        return "TriageState(status=" + this.status + ", marks=" + this.marks + ", counts=" + this.counts + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TriageState(TriageStatus status, Map<String, ? extends TriageMark> marks, TriageCounts counts) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(marks, "marks");
        Intrinsics.checkNotNullParameter(counts, "counts");
        this.status = status;
        this.marks = marks;
        this.counts = counts;
    }

    public /* synthetic */ TriageState(TriageStatus triageStatus, Map map, TriageCounts triageCounts, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TriageStatus.Off : triageStatus, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? new TriageCounts(0, 0, 0, 0, 0, 31, null) : triageCounts);
    }

    public final TriageStatus getStatus() {
        return this.status;
    }

    public final Map<String, TriageMark> getMarks() {
        return this.marks;
    }

    public final TriageCounts getCounts() {
        return this.counts;
    }
}
