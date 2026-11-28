package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.general.NoticesReadKt;
import com.wangzan101.mika.core.learn.memory.TaskMemory;
import com.wangzan101.mika.core.learn.memory.TaskMemoryRecorder;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeRuns.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0005J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeRuns;", "", "<init>", "()V", "readNotices", "", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "noticeTurnInContext", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", "task", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeRuns {
    public static final NoticeRuns INSTANCE = new NoticeRuns();

    private NoticeRuns() {
    }

    public final boolean readNotices(List<? extends RunEvent> events, boolean noticeTurnInContext) {
        Intrinsics.checkNotNullParameter(events, "events");
        if (!noticeTurnInContext) {
            List<? extends RunEvent> list = events;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (RunEvent runEvent : list) {
                    if (!(runEvent instanceof RunEvent.Activity) || !Intrinsics.areEqual(((RunEvent.Activity) runEvent).getLabel(), NoticesReadKt.NOTICES_READ)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final TaskMemory summary(TaskMemory task, List<? extends RunEvent> events, boolean noticeTurnInContext) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(events, "events");
        return readNotices(events, noticeTurnInContext) ? task.copy((123 & 1) != 0 ? task.id : null, (123 & 2) != 0 ? task.goal : null, (123 & 4) != 0 ? task.conclusion : TaskMemoryRecorder.INSTANCE.outcome(events), (123 & 8) != 0 ? task.apps : null, (123 & 16) != 0 ? task.sites : null, (123 & 32) != 0 ? task.createdAt : 0L, (123 & 64) != 0 ? task.steps : null) : task;
    }
}
