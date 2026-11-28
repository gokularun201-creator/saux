package com.wangzan101.mika.task;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.FailureCode;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskFailureCopy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"localizeTaskFailure", "Lcom/wangzan101/mika/core/agent/TaskState;", "state", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskFailureCopyKt {

    /* JADX INFO: compiled from: TaskFailureCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FailureCode.values().length];
            try {
                iArr[FailureCode.ModelRateLimited.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final TaskState localizeTaskFailure(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof TaskState.Failed)) {
            return state;
        }
        TaskState.Failed failed = (TaskState.Failed) state;
        FailureCode code = failed.getCode();
        int i = code == null ? -1 : WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
        if (i == -1) {
            return state;
        }
        if (i != 1) {
            throw new NoWhenBranchMatchedException();
        }
        return TaskState.Failed.copy$default(failed, UiTextKt.tr(R.string.task_model_rate_limited, new Object[0]), null, null, 6, null);
    }
}
