package com.wangzan101.mika.task;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.TaskStage;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.ToolLabels;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskChip.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0000\u001a\u001c\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00142\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0000\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "getTools", "()Lcom/wangzan101/mika/core/tool/ToolIndex;", "tools$delegate", "Lkotlin/Lazy;", "labels", "Lcom/wangzan101/mika/ui/ToolLabels;", "getLabels", "()Lcom/wangzan101/mika/ui/ToolLabels;", "labels$delegate", "taskChip", "", "origin", "Lcom/wangzan101/mika/core/run/RunOrigin;", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "stage", "Lcom/wangzan101/mika/core/agent/TaskStage;", "chipDetail", "Lcom/wangzan101/mika/core/agent/TaskState$Running;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskChipKt {
    private static final Lazy tools$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskChipKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskToolsKt.knownTools();
        }
    });
    private static final Lazy labels$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskChipKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskChipKt.labels_delegate$lambda$1();
        }
    });

    private static final ToolIndex getTools() {
        return (ToolIndex) tools$delegate.getValue();
    }

    private static final ToolLabels getLabels() {
        return (ToolLabels) labels$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolLabels labels_delegate$lambda$1() {
        return new ToolLabels(getTools(), null, 2, null);
    }

    public static /* synthetic */ String taskChip$default(RunOrigin runOrigin, TaskState taskState, TaskStage taskStage, int i, Object obj) {
        if ((i & 4) != 0) {
            taskStage = null;
        }
        return taskChip(runOrigin, taskState, taskStage);
    }

    public static final String taskChip(RunOrigin origin, TaskState state, TaskStage taskStage) {
        String compact;
        int i;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(state, "state");
        if (origin != RunOrigin.Ui) {
            return null;
        }
        if (state instanceof TaskState.WaitingConfirmation) {
            i = R.string.chat_wait_approval;
        } else if (state instanceof TaskState.WaitingInput) {
            i = R.string.chat_wait_answer;
        } else if (state instanceof TaskState.WaitingTakeover) {
            i = R.string.chip_take_over;
        } else if (state instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) state;
            if (held.getReason().getQueued()) {
                return null;
            }
            if (Intrinsics.areEqual(held.getReason(), TaskGate.INSTANCE.getLOCKED())) {
                i = R.string.task_wait_unlock;
            } else {
                i = held.getReason().getNeedsYou() ? R.string.screens_needs_you : R.string.chat_paused;
            }
        } else {
            if (Intrinsics.areEqual(state, TaskState.Idle.INSTANCE) || (state instanceof TaskState.Terminal)) {
                return null;
            }
            if (!(state instanceof TaskState.Running)) {
                throw new NoWhenBranchMatchedException();
            }
            if (taskStage == null || (compact = taskStage.getCompact()) == null) {
                return UiTextKt.tr(((TaskState.Running) state).getStep() <= 1 ? R.string.runtime_preparing : R.string.task_running, new Object[0]);
            }
            return compact;
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public static /* synthetic */ String chipDetail$default(TaskState.Running running, TaskStage taskStage, int i, Object obj) {
        if ((i & 2) != 0) {
            taskStage = null;
        }
        return chipDetail(running, taskStage);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0097  */
    public static final String chipDetail(TaskState.Running state, TaskStage taskStage) {
        String reason;
        String strLabel;
        Intrinsics.checkNotNullParameter(state, "state");
        if (taskStage != null) {
            return taskStage.getOrdinal() + " · " + taskStage.getDetail();
        }
        String tool = state.getTool();
        if (state.getProgress() != null || state.getStep() == 0) {
            return (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, state, null, 2, null).getSecond();
        }
        if (tool == null) {
            return UiTextKt.tr(R.string.chip_thinking, new Object[0]);
        }
        int i = R.string.task_step_note;
        Integer numValueOf = Integer.valueOf(state.getStep());
        String narration = state.getNarration();
        if (narration == null) {
            reason = state.getReason();
            if (reason != null) {
                if (StringsKt.isBlank(reason)) {
                    reason = null;
                }
                narration = reason;
            } else {
                narration = null;
            }
            if (narration == null) {
                strLabel = getTools().get(tool) != null ? getLabels().label(tool) : null;
                if (strLabel == null) {
                    narration = UiTextKt.tr(R.string.task_running, new Object[0]);
                } else {
                    narration = strLabel;
                }
            }
        } else {
            if (StringsKt.isBlank(narration)) {
                narration = null;
            }
            if (narration == null) {
                reason = state.getReason();
                if (reason != null) {
                    if (StringsKt.isBlank(reason)) {
                        reason = null;
                    }
                    narration = reason;
                } else {
                    narration = null;
                }
                if (narration == null) {
                    if (getTools().get(tool) != null) {
                    }
                    if (strLabel == null) {
                        narration = UiTextKt.tr(R.string.task_running, new Object[0]);
                    } else {
                        narration = strLabel;
                    }
                }
            }
        }
        return UiTextKt.tr(i, numValueOf, narration);
    }
}
