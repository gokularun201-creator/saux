package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.core.agent.HistoryPruner;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTimelineViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/task/ui/TimelineActivity;", "", "kind", "", "label", "target", "effect", "count", "", HistoryPruner.OBS_IDS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getKind", "()Ljava/lang/String;", "getLabel", "getTarget", "getEffect", "getCount", "()I", "getObsIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TimelineActivity {
    public static final int $stable = 8;
    private final int count;
    private final String effect;
    private final String kind;
    private final String label;
    private final List<Integer> obsIds;
    private final String target;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimelineActivity copy$default(TimelineActivity timelineActivity, String str, String str2, String str3, String str4, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = timelineActivity.kind;
        }
        if ((i2 & 2) != 0) {
            str2 = timelineActivity.label;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = timelineActivity.target;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = timelineActivity.effect;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            i = timelineActivity.count;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            list = timelineActivity.obsIds;
        }
        return timelineActivity.copy(str, str5, str6, str7, i3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEffect() {
        return this.effect;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final List<Integer> component6() {
        return this.obsIds;
    }

    public final TimelineActivity copy(String kind, String label, String target, String effect, int count, List<Integer> obsIds) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(obsIds, "obsIds");
        return new TimelineActivity(kind, label, target, effect, count, obsIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimelineActivity)) {
            return false;
        }
        TimelineActivity timelineActivity = (TimelineActivity) other;
        return Intrinsics.areEqual(this.kind, timelineActivity.kind) && Intrinsics.areEqual(this.label, timelineActivity.label) && Intrinsics.areEqual(this.target, timelineActivity.target) && Intrinsics.areEqual(this.effect, timelineActivity.effect) && this.count == timelineActivity.count && Intrinsics.areEqual(this.obsIds, timelineActivity.obsIds);
    }

    public int hashCode() {
        int iHashCode = ((this.kind.hashCode() * 31) + this.label.hashCode()) * 31;
        String str = this.target;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.effect;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.count)) * 31) + this.obsIds.hashCode();
    }

    public String toString() {
        return "TimelineActivity(kind=" + this.kind + ", label=" + this.label + ", target=" + this.target + ", effect=" + this.effect + ", count=" + this.count + ", obsIds=" + this.obsIds + ")";
    }

    public TimelineActivity(String kind, String label, String str, String str2, int i, List<Integer> obsIds) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(obsIds, "obsIds");
        this.kind = kind;
        this.label = label;
        this.target = str;
        this.effect = str2;
        this.count = i;
        this.obsIds = obsIds;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getEffect() {
        return this.effect;
    }

    public final int getCount() {
        return this.count;
    }

    public /* synthetic */ TimelineActivity(String str, String str2, String str3, String str4, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? 1 : i, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<Integer> getObsIds() {
        return this.obsIds;
    }
}
