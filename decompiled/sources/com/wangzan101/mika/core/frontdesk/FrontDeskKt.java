package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrontDesk.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"DESK_RECENT_LINES", "", "DESK_STEPS_MAX", "deskPhaseOf", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FrontDeskKt {
    public static final int DESK_RECENT_LINES = 3;
    public static final int DESK_STEPS_MAX = 60;

    public static final DeskTaskPhase deskPhaseOf(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, TaskState.Idle.INSTANCE)) {
            return DeskTaskPhase.Queued;
        }
        if (state instanceof TaskState.Running) {
            return DeskTaskPhase.Running;
        }
        if (state instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) state;
            if (held.getReason().getQueued()) {
                return DeskTaskPhase.Queued;
            }
            return held.getReason().getNeedsYou() ? DeskTaskPhase.NeedsYou : DeskTaskPhase.Running;
        }
        if ((state instanceof TaskState.WaitingInput) || (state instanceof TaskState.WaitingConfirmation) || (state instanceof TaskState.WaitingTakeover)) {
            return DeskTaskPhase.NeedsYou;
        }
        if (state instanceof TaskState.Succeeded) {
            return DeskTaskPhase.Done;
        }
        if (state instanceof TaskState.Failed) {
            return DeskTaskPhase.Failed;
        }
        if (Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
            return DeskTaskPhase.Cancelled;
        }
        throw new NoWhenBranchMatchedException();
    }
}
