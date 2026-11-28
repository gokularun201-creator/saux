package com.wangzan101.mika.core.frontdesk;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\nH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/ReportPolicy;", "", "clock", "Lkotlin/Function0;", "", "progressQuietMs", "<init>", "(Lkotlin/jvm/functions/Function0;J)V", "lastReportAt", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "shouldReport", "", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "quietPassed", "taskId", "forget", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportPolicy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function0<Long> clock;
    private final HashMap<String, Long> lastReportAt;
    private final long progressQuietMs;

    public ReportPolicy(Function0<Long> clock, long j) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.progressQuietMs = j;
        this.lastReportAt = new HashMap<>();
    }

    public /* synthetic */ ReportPolicy(Function0 function0, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? 90000L : j);
    }

    public final synchronized boolean shouldReport(DeskEvent event) {
        boolean zQuietPassed;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof DeskEvent.Cancelled) {
            zQuietPassed = false;
        } else {
            zQuietPassed = event instanceof DeskEvent.Progress ? quietPassed(((DeskEvent.Progress) event).getTaskId()) : true;
        }
        if ((event instanceof DeskEvent.Succeeded) || (event instanceof DeskEvent.Failed) || (event instanceof DeskEvent.Cancelled)) {
            forget(event.getTaskId());
        } else if (zQuietPassed) {
            this.lastReportAt.put(event.getTaskId(), this.clock.invoke());
        }
        return zQuietPassed;
    }

    private final boolean quietPassed(String taskId) {
        Long l = this.lastReportAt.get(taskId);
        if (l != null) {
            return this.clock.invoke().longValue() - l.longValue() >= this.progressQuietMs;
        }
        return true;
    }

    private final void forget(String taskId) {
        this.lastReportAt.remove(taskId);
    }

    /* JADX INFO: compiled from: ReportPolicy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/ReportPolicy$Companion;", "", "<init>", "()V", "notifies", "", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "saysEnding", "end", "Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean notifies(DeskEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if ((event instanceof DeskEvent.Started) || (event instanceof DeskEvent.Queued) || (event instanceof DeskEvent.Progress) || (event instanceof DeskEvent.NeedsAnswer)) {
                return false;
            }
            if (event instanceof DeskEvent.NeedsAction) {
                if (((DeskEvent.NeedsAction) event).getKind() != ActionKind.Prerequisite) {
                    return false;
                }
            } else if (!(event instanceof DeskEvent.Succeeded) && !(event instanceof DeskEvent.Failed) && !(event instanceof DeskEvent.Cancelled)) {
                throw new NoWhenBranchMatchedException();
            }
            return true;
        }

        public final boolean saysEnding(TaskState.Terminal end) {
            Intrinsics.checkNotNullParameter(end, "end");
            return !Intrinsics.areEqual(end, TaskState.Cancelled.INSTANCE);
        }
    }
}
