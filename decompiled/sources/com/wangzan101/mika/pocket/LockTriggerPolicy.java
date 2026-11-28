package com.wangzan101.mika.pocket;

import com.wangzan101.mika.core.agent.TaskState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockTriggerPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/pocket/LockTriggerPolicy;", "", "<init>", "()V", "isWaiting", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "shouldCheck", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LockTriggerPolicy {
    public static final int $stable = 0;
    public static final LockTriggerPolicy INSTANCE = new LockTriggerPolicy();

    private LockTriggerPolicy() {
    }

    public final boolean isWaiting(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) state;
            if (held.getReason().getQueued() || Intrinsics.areEqual(held.getReason().getCode(), "waiting_unlock")) {
                return false;
            }
        } else if (!(state instanceof TaskState.WaitingTakeover) && !(state instanceof TaskState.WaitingInput) && !(state instanceof TaskState.WaitingConfirmation)) {
            return false;
        }
        return true;
    }

    public final boolean shouldCheck(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return (state instanceof TaskState.Terminal) || isWaiting(state);
    }
}
