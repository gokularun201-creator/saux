package com.wangzan101.mika.browser;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.task.TaskGate;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: PageAskModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J!\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/browser/PageAskModel;", "", "<init>", "()V", "mode", "Lcom/wangzan101/mika/browser/PageAskMode;", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", AbstractCircuitBreaker.PROPERTY_NAME, "", "pausedForUser", "glow", "needsYou", "follow", "before", "after", "(Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/core/agent/TaskState;)Ljava/lang/Boolean;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageAskModel {
    public static final int $stable = 0;
    public static final PageAskModel INSTANCE = new PageAskModel();

    private PageAskModel() {
    }

    public final PageAskMode mode(TaskState state, boolean open) {
        if (open) {
            return PageAskMode.Panel;
        }
        return (state == null || !TaskService.INSTANCE.isActive$app_release(state)) ? PageAskMode.Bar : PageAskMode.Card;
    }

    public final boolean pausedForUser(TaskState state) {
        if (state instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) state;
            if (Intrinsics.areEqual(held.getReason().getCode(), RemoteStatus.PAUSED) && Intrinsics.areEqual(held.getReason().getWhy(), TaskGate.INSTANCE.getUSER_ON_PAGE())) {
                return true;
            }
        }
        return false;
    }

    public final boolean glow(TaskState state) {
        return state instanceof TaskState.Running;
    }

    public final boolean needsYou(TaskState state) {
        if ((state instanceof TaskState.WaitingInput) || (state instanceof TaskState.WaitingConfirmation) || (state instanceof TaskState.WaitingTakeover)) {
            return true;
        }
        if (state instanceof TaskState.Held) {
            return ((TaskState.Held) state).getReason().getNeedsYou();
        }
        return false;
    }

    public final Boolean follow(TaskState before, TaskState after) {
        if (!pausedForUser(after) || pausedForUser(before)) {
            return (!needsYou(after) || needsYou(before)) ? null : true;
        }
        return false;
    }
}
