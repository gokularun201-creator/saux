package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduleAdmin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/trigger/EditedSchedule;", "", "plan", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "scheduled", "Lcom/wangzan101/mika/core/trigger/Scheduled;", "<init>", "(Lcom/wangzan101/mika/core/trigger/TriggerDefinition;Lcom/wangzan101/mika/core/trigger/Scheduled;)V", "getPlan", "()Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "getScheduled", "()Lcom/wangzan101/mika/core/trigger/Scheduled;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EditedSchedule {
    private final TriggerDefinition plan;
    private final Scheduled scheduled;

    public static /* synthetic */ EditedSchedule copy$default(EditedSchedule editedSchedule, TriggerDefinition triggerDefinition, Scheduled scheduled, int i, Object obj) {
        if ((i & 1) != 0) {
            triggerDefinition = editedSchedule.plan;
        }
        if ((i & 2) != 0) {
            scheduled = editedSchedule.scheduled;
        }
        return editedSchedule.copy(triggerDefinition, scheduled);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TriggerDefinition getPlan() {
        return this.plan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Scheduled getScheduled() {
        return this.scheduled;
    }

    public final EditedSchedule copy(TriggerDefinition plan, Scheduled scheduled) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(scheduled, "scheduled");
        return new EditedSchedule(plan, scheduled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditedSchedule)) {
            return false;
        }
        EditedSchedule editedSchedule = (EditedSchedule) other;
        return Intrinsics.areEqual(this.plan, editedSchedule.plan) && Intrinsics.areEqual(this.scheduled, editedSchedule.scheduled);
    }

    public int hashCode() {
        return (this.plan.hashCode() * 31) + this.scheduled.hashCode();
    }

    public String toString() {
        return "EditedSchedule(plan=" + this.plan + ", scheduled=" + this.scheduled + ")";
    }

    public EditedSchedule(TriggerDefinition plan, Scheduled scheduled) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(scheduled, "scheduled");
        this.plan = plan;
        this.scheduled = scheduled;
    }

    public final TriggerDefinition getPlan() {
        return this.plan;
    }

    public final Scheduled getScheduled() {
        return this.scheduled;
    }
}
