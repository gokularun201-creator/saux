package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonElementKt;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0011J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u0011J\u0016\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/agent/TaskProgressTracker;", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "emit", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "value", "Lcom/wangzan101/mika/core/agent/CompletionPlan;", "plan", "getPlan", "()Lcom/wangzan101/mika/core/agent/CompletionPlan;", "lastChange", "", "state", "Lcom/wangzan101/mika/core/agent/RunProgress$Task;", "step", "pending", "", "afterFirstTool", "", "accept", "raw", "acceptParsed", "parsed", "Lcom/wangzan101/mika/core/agent/CompletionPlanBlock$Extracted;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskProgressTracker {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int REMINDER_INTERVAL = 3;
    private final Function1<RunEvent, Unit> emit;
    private int lastChange;
    private final Function0<Long> now;
    private CompletionPlan plan;

    /* JADX WARN: Multi-variable type inference failed */
    public TaskProgressTracker(Function0<Long> now, Function1<? super RunEvent, Unit> emit) {
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(emit, "emit");
        this.now = now;
        this.emit = emit;
        this.plan = new CompletionPlan(null, null, false, null, 15, null);
    }

    public final CompletionPlan getPlan() {
        return this.plan;
    }

    public final RunProgress.Task state(int step) {
        return this.plan.state(step - this.lastChange >= 3);
    }

    public static /* synthetic */ String pending$default(TaskProgressTracker taskProgressTracker, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return taskProgressTracker.pending(i, z);
    }

    public final String pending(int step, boolean afterFirstTool) {
        if (afterFirstTool && this.plan.getCriteria().isEmpty() && !this.plan.getComplete()) {
            this.emit.invoke(new RunEvent.State(this.now.invoke().longValue(), "task_progress_plan_reminder", String.valueOf(step)));
            return "No goal checklist: <task_progress>";
        }
        if (this.plan.getCriteria().size() <= 1 || this.plan.getComplete()) {
            return null;
        }
        List<String> criteria = this.plan.getCriteria();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : criteria) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = this.plan.getConfirmedIds().contains(Integer.valueOf(i2)) ? null : i2 + ": " + JsonElementKt.JsonPrimitive((String) obj);
            if (str != null) {
                arrayList.add(str);
            }
            i = i2;
        }
        ArrayList arrayList2 = arrayList;
        int i3 = step - this.lastChange;
        return "Pending goal IDs: " + CollectionsKt.joinToString$default(arrayList2, "; ", null, null, 0, null, null, 62, null) + "." + ((i3 < 3 || i3 % 3 != 0) ? "" : " If any is now verified, report its ID and evidence with this reply.");
    }

    public final String accept(String raw, int step) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        CompletionPlanBlock.Extracted extractedExtract = CompletionPlanBlock.INSTANCE.extract(raw);
        acceptParsed(extractedExtract, step);
        return extractedExtract.getText();
    }

    public final boolean acceptParsed(CompletionPlanBlock.Extracted parsed, int step) {
        Intrinsics.checkNotNullParameter(parsed, "parsed");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = parsed.getErrors().isEmpty();
        Iterator<T> it = parsed.getErrors().iterator();
        while (it.hasNext()) {
            acceptParsed$invalid(booleanRef, this, (String) it.next());
        }
        Iterator<CompletionUpdate> it2 = parsed.getUpdates().iterator();
        while (it2.hasNext()) {
            try {
                CompletionPlan completionPlanApply = this.plan.apply(it2.next());
                if (!Intrinsics.areEqual(completionPlanApply, this.plan)) {
                    if (!Intrinsics.areEqual(completionPlanApply.getConfirmedIds(), this.plan.getConfirmedIds()) || !Intrinsics.areEqual(completionPlanApply.getCriteria(), this.plan.getCriteria())) {
                        this.lastChange = step;
                    }
                    this.plan = completionPlanApply;
                    this.emit.invoke(completionPlanApply.event(this.now.invoke().longValue()));
                }
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "invalid progress";
                }
                acceptParsed$invalid(booleanRef, this, message);
            }
        }
        return booleanRef.element;
    }

    private static final void acceptParsed$invalid(Ref.BooleanRef booleanRef, TaskProgressTracker taskProgressTracker, String str) {
        booleanRef.element = false;
        taskProgressTracker.emit.invoke(new RunEvent.State(taskProgressTracker.now.invoke().longValue(), "task_progress_invalid", RunEvent.INSTANCE.clip(str)));
    }

    /* JADX INFO: compiled from: TaskProgress.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/agent/TaskProgressTracker$Companion;", "", "<init>", "()V", "REMINDER_INTERVAL", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
