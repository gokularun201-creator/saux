package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrontDesk.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010#J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\u0092\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\tHÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "", "taskId", "", TerminalActivity.EXTRA_TITLE, "state", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "line", "position", "", "recent", "", TaskService.EXTRA_GOAL, "startedAt", "", "steps", "Lcom/wangzan101/mika/core/frontdesk/DeskStep;", "need", "Lcom/wangzan101/mika/core/frontdesk/DeskNeed;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/frontdesk/DeskNeed;J)V", "getTaskId", "()Ljava/lang/String;", "getTitle", "getState", "()Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "getLine", "getPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRecent", "()Ljava/util/List;", "getGoal", "getStartedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSteps", "getNeed", "()Lcom/wangzan101/mika/core/frontdesk/DeskNeed;", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/frontdesk/DeskNeed;J)Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeskTaskView {
    private final String goal;
    private final String line;
    private final DeskNeed need;
    private final Integer position;
    private final List<String> recent;
    private final Long startedAt;
    private final DeskTaskPhase state;
    private final List<DeskStep> steps;
    private final String taskId;
    private final String title;
    private final long updatedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DeskNeed getNeed() {
        return this.need;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeskTaskPhase getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    public final List<String> component6() {
        return this.recent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getStartedAt() {
        return this.startedAt;
    }

    public final List<DeskStep> component9() {
        return this.steps;
    }

    public final DeskTaskView copy(String taskId, String title, DeskTaskPhase state, String line, Integer position, List<String> recent, String goal, Long startedAt, List<DeskStep> steps, DeskNeed need, long updatedAt) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(steps, "steps");
        return new DeskTaskView(taskId, title, state, line, position, recent, goal, startedAt, steps, need, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeskTaskView)) {
            return false;
        }
        DeskTaskView deskTaskView = (DeskTaskView) other;
        return Intrinsics.areEqual(this.taskId, deskTaskView.taskId) && Intrinsics.areEqual(this.title, deskTaskView.title) && this.state == deskTaskView.state && Intrinsics.areEqual(this.line, deskTaskView.line) && Intrinsics.areEqual(this.position, deskTaskView.position) && Intrinsics.areEqual(this.recent, deskTaskView.recent) && Intrinsics.areEqual(this.goal, deskTaskView.goal) && Intrinsics.areEqual(this.startedAt, deskTaskView.startedAt) && Intrinsics.areEqual(this.steps, deskTaskView.steps) && Intrinsics.areEqual(this.need, deskTaskView.need) && this.updatedAt == deskTaskView.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((((this.taskId.hashCode() * 31) + this.title.hashCode()) * 31) + this.state.hashCode()) * 31;
        String str = this.line;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.position;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.recent.hashCode()) * 31;
        String str2 = this.goal;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.startedAt;
        int iHashCode5 = (((iHashCode4 + (l == null ? 0 : l.hashCode())) * 31) + this.steps.hashCode()) * 31;
        DeskNeed deskNeed = this.need;
        return ((iHashCode5 + (deskNeed != null ? deskNeed.hashCode() : 0)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "DeskTaskView(taskId=" + this.taskId + ", title=" + this.title + ", state=" + this.state + ", line=" + this.line + ", position=" + this.position + ", recent=" + this.recent + ", goal=" + this.goal + ", startedAt=" + this.startedAt + ", steps=" + this.steps + ", need=" + this.need + ", updatedAt=" + this.updatedAt + ")";
    }

    public DeskTaskView(String taskId, String title, DeskTaskPhase state, String str, Integer num, List<String> recent, String str2, Long l, List<DeskStep> steps, DeskNeed deskNeed, long j) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(steps, "steps");
        this.taskId = taskId;
        this.title = title;
        this.state = state;
        this.line = str;
        this.position = num;
        this.recent = recent;
        this.goal = str2;
        this.startedAt = l;
        this.steps = steps;
        this.need = deskNeed;
        this.updatedAt = j;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final DeskTaskPhase getState() {
        return this.state;
    }

    public final String getLine() {
        return this.line;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public /* synthetic */ DeskTaskView(String str, String str2, DeskTaskPhase deskTaskPhase, String str3, Integer num, List list, String str4, Long l, List list2, DeskNeed deskNeed, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, deskTaskPhase, str3, num, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : l, (i & 256) != 0 ? CollectionsKt.emptyList() : list2, (i & 512) != 0 ? null : deskNeed, (i & 1024) != 0 ? 0L : j);
    }

    public final List<String> getRecent() {
        return this.recent;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final Long getStartedAt() {
        return this.startedAt;
    }

    public final List<DeskStep> getSteps() {
        return this.steps;
    }

    public final DeskNeed getNeed() {
        return this.need;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }
}
