package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/agent/RunProgress;", "", "Replay", "Batch", "Task", "WaitingForApp", "Lcom/wangzan101/mika/core/agent/RunProgress$Batch;", "Lcom/wangzan101/mika/core/agent/RunProgress$Replay;", "Lcom/wangzan101/mika/core/agent/RunProgress$Task;", "Lcom/wangzan101/mika/core/agent/RunProgress$WaitingForApp;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunProgress {

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/agent/RunProgress$Replay;", "Lcom/wangzan101/mika/core/agent/RunProgress;", "step", "", "total", "<init>", "(II)V", "getStep", "()I", "getTotal", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Replay implements RunProgress {
        private final int step;
        private final int total;

        public static /* synthetic */ Replay copy$default(Replay replay, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = replay.step;
            }
            if ((i3 & 2) != 0) {
                i2 = replay.total;
            }
            return replay.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        public final Replay copy(int step, int total) {
            return new Replay(step, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Replay)) {
                return false;
            }
            Replay replay = (Replay) other;
            return this.step == replay.step && this.total == replay.total;
        }

        public int hashCode() {
            return (Integer.hashCode(this.step) * 31) + Integer.hashCode(this.total);
        }

        public String toString() {
            return "Replay(step=" + this.step + ", total=" + this.total + ")";
        }

        public Replay(int i, int i2) {
            this.step = i;
            this.total = i2;
        }

        public final int getStep() {
            return this.step;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/agent/RunProgress$Batch;", "Lcom/wangzan101/mika/core/agent/RunProgress;", "steps", "", "<init>", "(I)V", "getSteps", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Batch implements RunProgress {
        private final int steps;

        public static /* synthetic */ Batch copy$default(Batch batch, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = batch.steps;
            }
            return batch.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSteps() {
            return this.steps;
        }

        public final Batch copy(int steps) {
            return new Batch(steps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Batch) && this.steps == ((Batch) other).steps;
        }

        public int hashCode() {
            return Integer.hashCode(this.steps);
        }

        public String toString() {
            return "Batch(steps=" + this.steps + ")";
        }

        public Batch(int i) {
            this.steps = i;
        }

        public final int getSteps() {
            return this.steps;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JH\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\r¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/agent/RunProgress$Task;", "Lcom/wangzan101/mika/core/agent/RunProgress;", "name", "", "done", "", "total", "boundary", "goals", "Lcom/wangzan101/mika/core/agent/GoalChecklist;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/GoalChecklist;)V", "getName", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getBoundary", "getGoals", "()Lcom/wangzan101/mika/core/agent/GoalChecklist;", "display", "getDisplay", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/GoalChecklist;)Lcom/wangzan101/mika/core/agent/RunProgress$Task;", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Task implements RunProgress {
        private final String boundary;
        private final Integer done;
        private final GoalChecklist goals;
        private final String name;
        private final Integer total;

        public static /* synthetic */ Task copy$default(Task task, String str, Integer num, Integer num2, String str2, GoalChecklist goalChecklist, int i, Object obj) {
            if ((i & 1) != 0) {
                str = task.name;
            }
            if ((i & 2) != 0) {
                num = task.done;
            }
            Integer num3 = num;
            if ((i & 4) != 0) {
                num2 = task.total;
            }
            Integer num4 = num2;
            if ((i & 8) != 0) {
                str2 = task.boundary;
            }
            String str3 = str2;
            if ((i & 16) != 0) {
                goalChecklist = task.goals;
            }
            return task.copy(str, num3, num4, str3, goalChecklist);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBoundary() {
            return this.boundary;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final GoalChecklist getGoals() {
            return this.goals;
        }

        public final Task copy(String name, Integer done, Integer total, String boundary, GoalChecklist goals) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Task(name, done, total, boundary, goals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return Intrinsics.areEqual(this.name, task.name) && Intrinsics.areEqual(this.done, task.done) && Intrinsics.areEqual(this.total, task.total) && Intrinsics.areEqual(this.boundary, task.boundary) && Intrinsics.areEqual(this.goals, task.goals);
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Integer num = this.done;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.total;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str = this.boundary;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            GoalChecklist goalChecklist = this.goals;
            return iHashCode4 + (goalChecklist != null ? goalChecklist.hashCode() : 0);
        }

        public String toString() {
            return "Task(name=" + this.name + ", done=" + this.done + ", total=" + this.total + ", boundary=" + this.boundary + ", goals=" + this.goals + ")";
        }

        public Task(String name, Integer num, Integer num2, String str, GoalChecklist goalChecklist) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.done = num;
            this.total = num2;
            this.boundary = str;
            this.goals = goalChecklist;
        }

        public /* synthetic */ Task(String str, Integer num, Integer num2, String str2, GoalChecklist goalChecklist, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, num, num2, str2, (i & 16) != 0 ? null : goalChecklist);
        }

        public final String getBoundary() {
            return this.boundary;
        }

        public final Integer getDone() {
            return this.done;
        }

        public final GoalChecklist getGoals() {
            return this.goals;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getTotal() {
            return this.total;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003f  */
        public final String getDisplay() {
            String strValueOf;
            String[] strArr = new String[3];
            String str = this.name;
            String str2 = null;
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            strArr[0] = str;
            Integer num = this.done;
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = this.total;
                if (num2 != null) {
                    strValueOf = iIntValue + "/" + num2.intValue();
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(iIntValue);
                    }
                } else {
                    strValueOf = String.valueOf(iIntValue);
                }
            } else {
                strValueOf = null;
            }
            strArr[1] = strValueOf;
            String str3 = this.boundary;
            if (str3 != null) {
                String str4 = str3;
                str2 = StringsKt.isBlank(str4) ? null : str4;
            }
            strArr[2] = str2;
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/agent/RunProgress$WaitingForApp;", "Lcom/wangzan101/mika/core/agent/RunProgress;", KnowledgeIndex.APP, "", "<init>", "(Ljava/lang/String;)V", "getApp", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WaitingForApp implements RunProgress {
        private final String app;

        public static /* synthetic */ WaitingForApp copy$default(WaitingForApp waitingForApp, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = waitingForApp.app;
            }
            return waitingForApp.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getApp() {
            return this.app;
        }

        public final WaitingForApp copy(String app) {
            Intrinsics.checkNotNullParameter(app, "app");
            return new WaitingForApp(app);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WaitingForApp) && Intrinsics.areEqual(this.app, ((WaitingForApp) other).app);
        }

        public int hashCode() {
            return this.app.hashCode();
        }

        public String toString() {
            return "WaitingForApp(app=" + this.app + ")";
        }

        public WaitingForApp(String app) {
            Intrinsics.checkNotNullParameter(app, "app");
            this.app = app;
        }

        public final String getApp() {
            return this.app;
        }
    }
}
