package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreensScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ScreensCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "EMPTY", "getEMPTY", "NOTE", "getNOTE", "PREVIEW", "getPREVIEW", "HIDE_PREVIEW", "getHIDE_PREVIEW", "place", "row", "Lcom/wangzan101/mika/chat/ui/ScreenRow;", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreensCopy {
    public static final int $stable = 0;
    public static final ScreensCopy INSTANCE = new ScreensCopy();

    private ScreensCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.screens_title, new Object[0]);
    }

    public final String getEMPTY() {
        return UiTextKt.tr(R.string.screens_empty, new Object[0]);
    }

    public final String getNOTE() {
        return UiTextKt.tr(R.string.screens_note, new Object[0]);
    }

    public final String getPREVIEW() {
        return UiTextKt.tr(R.string.screens_preview, new Object[0]);
    }

    public final String getHIDE_PREVIEW() {
        return UiTextKt.tr(R.string.screens_hide_preview, new Object[0]);
    }

    public final String place(ScreenRow row) {
        Intrinsics.checkNotNullParameter(row, "row");
        if (row.getWeb()) {
            return UiTextKt.tr(R.string.screens_using_browser, new Object[0]);
        }
        if (row.getDisplayId() < 0) {
            return UiTextKt.tr(R.string.screens_no_app, new Object[0]);
        }
        return row.getForeground() != null ? UiTextKt.tr(R.string.screens_using_app, row.getForeground()) : UiTextKt.tr(R.string.screens_app_unknown, new Object[0]);
    }

    public final String state(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, TaskState.Idle.INSTANCE)) {
            return UiTextKt.tr(R.string.screens_waiting, new Object[0]);
        }
        if (state instanceof TaskState.Running) {
            return UiTextKt.tr(R.string.task_running, new Object[0]);
        }
        if (state instanceof TaskState.Held) {
            return ((TaskState.Held) state).getReason().getNeedsYou() ? UiTextKt.tr(R.string.screens_needs_you, new Object[0]) : UiTextKt.tr(R.string.screens_waiting, new Object[0]);
        }
        if ((state instanceof TaskState.WaitingTakeover) || (state instanceof TaskState.WaitingInput) || (state instanceof TaskState.WaitingConfirmation)) {
            return UiTextKt.tr(R.string.screens_needs_you, new Object[0]);
        }
        if (state instanceof TaskState.Succeeded) {
            return UiTextKt.tr(R.string.task_done, new Object[0]);
        }
        if (state instanceof TaskState.Failed) {
            return UiTextKt.tr(R.string.task_not_done, new Object[0]);
        }
        if (Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
            return UiTextKt.tr(R.string.task_stopped, new Object[0]);
        }
        throw new NoWhenBranchMatchedException();
    }
}
