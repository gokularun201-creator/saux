package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvents;", "", "<init>", "()V", "classify", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", "previous", "Lcom/wangzan101/mika/core/agent/TaskState;", HelperHandoff.KEY_NEXT, "progressLine", "before", "after", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskEvents {
    public static final DeskEvents INSTANCE = new DeskEvents();

    private DeskEvents() {
    }

    public final DeskEvent classify(String taskId, TaskState previous, TaskState next) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(next, "next");
        if (Intrinsics.areEqual(previous, next) || Intrinsics.areEqual(next, TaskState.Idle.INSTANCE)) {
            return null;
        }
        if (next instanceof TaskState.Running) {
            if (previous == null || Intrinsics.areEqual(previous, TaskState.Idle.INSTANCE) || ((previous instanceof TaskState.Held) && ((TaskState.Held) previous).getReason().getQueued())) {
                return new DeskEvent.Started(taskId);
            }
            if (!(previous instanceof TaskState.Running)) {
                return null;
            }
            String strProgressLine = progressLine(((TaskState.Running) previous).getNarration(), ((TaskState.Running) next).getNarration());
            return strProgressLine != null ? new DeskEvent.Progress(taskId, strProgressLine) : null;
        }
        if (next instanceof TaskState.WaitingInput) {
            TaskState.WaitingInput waitingInput = (TaskState.WaitingInput) next;
            return new DeskEvent.NeedsAnswer(taskId, waitingInput.getPrompt(), waitingInput.getOptions());
        }
        if (next instanceof TaskState.WaitingConfirmation) {
            return new DeskEvent.NeedsAction(taskId, ActionKind.Confirm);
        }
        if (next instanceof TaskState.WaitingTakeover) {
            return new DeskEvent.NeedsAction(taskId, ActionKind.Takeover);
        }
        if (next instanceof TaskState.Held) {
            return ((TaskState.Held) next).getReason().getNeedsYou() ? new DeskEvent.NeedsAction(taskId, ActionKind.Prerequisite) : null;
        }
        if (next instanceof TaskState.Succeeded) {
            return new DeskEvent.Succeeded(taskId, ((TaskState.Succeeded) next).getAnswer());
        }
        if (next instanceof TaskState.Failed) {
            return new DeskEvent.Failed(taskId, ((TaskState.Failed) next).getReason());
        }
        if (Intrinsics.areEqual(next, TaskState.Cancelled.INSTANCE)) {
            return new DeskEvent.Cancelled(taskId);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String progressLine(String before, String after) {
        String strDeskLine = DeskLinesKt.deskLine(after);
        if (strDeskLine == null || Intrinsics.areEqual(strDeskLine, DeskLinesKt.deskLine(before))) {
            return null;
        }
        return strDeskLine;
    }
}
