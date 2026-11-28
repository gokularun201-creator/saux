package com.wangzan101.mika.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConversationDeleter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/chat/DeleteImpact;", "", "runningTask", "", "schedules", "", "<init>", "(ZI)V", "getRunningTask", "()Z", "getSchedules", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeleteImpact {
    public static final int $stable = 0;
    private final boolean runningTask;
    private final int schedules;

    public static /* synthetic */ DeleteImpact copy$default(DeleteImpact deleteImpact, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = deleteImpact.runningTask;
        }
        if ((i2 & 2) != 0) {
            i = deleteImpact.schedules;
        }
        return deleteImpact.copy(z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRunningTask() {
        return this.runningTask;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSchedules() {
        return this.schedules;
    }

    public final DeleteImpact copy(boolean runningTask, int schedules) {
        return new DeleteImpact(runningTask, schedules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteImpact)) {
            return false;
        }
        DeleteImpact deleteImpact = (DeleteImpact) other;
        return this.runningTask == deleteImpact.runningTask && this.schedules == deleteImpact.schedules;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.runningTask) * 31) + Integer.hashCode(this.schedules);
    }

    public String toString() {
        return "DeleteImpact(runningTask=" + this.runningTask + ", schedules=" + this.schedules + ")";
    }

    public DeleteImpact(boolean z, int i) {
        this.runningTask = z;
        this.schedules = i;
    }

    public final boolean getRunningTask() {
        return this.runningTask;
    }

    public final int getSchedules() {
        return this.schedules;
    }
}
