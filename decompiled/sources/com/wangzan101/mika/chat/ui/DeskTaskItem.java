package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMoreMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/DeskTaskItem;", "", "taskId", "", TaskService.EXTRA_GOAL, "view", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;)V", "getTaskId", "()Ljava/lang/String;", "getGoal", "getView", "()Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeskTaskItem {
    public static final int $stable = 8;
    private final String goal;
    private final String taskId;
    private final DeskTaskView view;

    public static /* synthetic */ DeskTaskItem copy$default(DeskTaskItem deskTaskItem, String str, String str2, DeskTaskView deskTaskView, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deskTaskItem.taskId;
        }
        if ((i & 2) != 0) {
            str2 = deskTaskItem.goal;
        }
        if ((i & 4) != 0) {
            deskTaskView = deskTaskItem.view;
        }
        return deskTaskItem.copy(str, str2, deskTaskView);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeskTaskView getView() {
        return this.view;
    }

    public final DeskTaskItem copy(String taskId, String goal, DeskTaskView view) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        return new DeskTaskItem(taskId, goal, view);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeskTaskItem)) {
            return false;
        }
        DeskTaskItem deskTaskItem = (DeskTaskItem) other;
        return Intrinsics.areEqual(this.taskId, deskTaskItem.taskId) && Intrinsics.areEqual(this.goal, deskTaskItem.goal) && Intrinsics.areEqual(this.view, deskTaskItem.view);
    }

    public int hashCode() {
        int iHashCode = ((this.taskId.hashCode() * 31) + this.goal.hashCode()) * 31;
        DeskTaskView deskTaskView = this.view;
        return iHashCode + (deskTaskView == null ? 0 : deskTaskView.hashCode());
    }

    public String toString() {
        return "DeskTaskItem(taskId=" + this.taskId + ", goal=" + this.goal + ", view=" + this.view + ")";
    }

    public DeskTaskItem(String taskId, String goal, DeskTaskView deskTaskView) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        this.taskId = taskId;
        this.goal = goal;
        this.view = deskTaskView;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final DeskTaskView getView() {
        return this.view;
    }
}
