package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "", "taskId", "", "getTaskId", "()Ljava/lang/String;", "Started", "Queued", "Progress", "NeedsAnswer", "NeedsAction", "Succeeded", "Failed", "Cancelled", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Cancelled;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Failed;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$NeedsAction;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$NeedsAnswer;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Progress;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Queued;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Started;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Succeeded;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeskEvent {
    String getTaskId();

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Started;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", "<init>", "(Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Started implements DeskEvent {
        private final String taskId;

        public static /* synthetic */ Started copy$default(Started started, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = started.taskId;
            }
            return started.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        public final Started copy(String taskId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            return new Started(taskId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Started) && Intrinsics.areEqual(this.taskId, ((Started) other).taskId);
        }

        public int hashCode() {
            return this.taskId.hashCode();
        }

        public String toString() {
            return "Started(taskId=" + this.taskId + ")";
        }

        public Started(String taskId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            this.taskId = taskId;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Queued;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", "position", "", "<init>", "(Ljava/lang/String;I)V", "getTaskId", "()Ljava/lang/String;", "getPosition", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Queued implements DeskEvent {
        private final int position;
        private final String taskId;

        public static /* synthetic */ Queued copy$default(Queued queued, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = queued.taskId;
            }
            if ((i2 & 2) != 0) {
                i = queued.position;
            }
            return queued.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public final Queued copy(String taskId, int position) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            return new Queued(taskId, position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Queued)) {
                return false;
            }
            Queued queued = (Queued) other;
            return Intrinsics.areEqual(this.taskId, queued.taskId) && this.position == queued.position;
        }

        public int hashCode() {
            return (this.taskId.hashCode() * 31) + Integer.hashCode(this.position);
        }

        public String toString() {
            return "Queued(taskId=" + this.taskId + ", position=" + this.position + ")";
        }

        public Queued(String taskId, int i) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            this.taskId = taskId;
            this.position = i;
        }

        public final int getPosition() {
            return this.position;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Progress;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", "line", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getLine", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Progress implements DeskEvent {
        private final String line;
        private final String taskId;

        public static /* synthetic */ Progress copy$default(Progress progress, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = progress.taskId;
            }
            if ((i & 2) != 0) {
                str2 = progress.line;
            }
            return progress.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLine() {
            return this.line;
        }

        public final Progress copy(String taskId, String line) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(line, "line");
            return new Progress(taskId, line);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) other;
            return Intrinsics.areEqual(this.taskId, progress.taskId) && Intrinsics.areEqual(this.line, progress.line);
        }

        public int hashCode() {
            return (this.taskId.hashCode() * 31) + this.line.hashCode();
        }

        public String toString() {
            return "Progress(taskId=" + this.taskId + ", line=" + this.line + ")";
        }

        public Progress(String taskId, String line) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(line, "line");
            this.taskId = taskId;
            this.line = line;
        }

        public final String getLine() {
            return this.line;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$NeedsAnswer;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", PageDialog.PROMPT, "options", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTaskId", "()Ljava/lang/String;", "getPrompt", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NeedsAnswer implements DeskEvent {
        private final List<String> options;
        private final String prompt;
        private final String taskId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NeedsAnswer copy$default(NeedsAnswer needsAnswer, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = needsAnswer.taskId;
            }
            if ((i & 2) != 0) {
                str2 = needsAnswer.prompt;
            }
            if ((i & 4) != 0) {
                list = needsAnswer.options;
            }
            return needsAnswer.copy(str, str2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        public final List<String> component3() {
            return this.options;
        }

        public final NeedsAnswer copy(String taskId, String prompt, List<String> options) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            return new NeedsAnswer(taskId, prompt, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NeedsAnswer)) {
                return false;
            }
            NeedsAnswer needsAnswer = (NeedsAnswer) other;
            return Intrinsics.areEqual(this.taskId, needsAnswer.taskId) && Intrinsics.areEqual(this.prompt, needsAnswer.prompt) && Intrinsics.areEqual(this.options, needsAnswer.options);
        }

        public int hashCode() {
            int iHashCode = ((this.taskId.hashCode() * 31) + this.prompt.hashCode()) * 31;
            List<String> list = this.options;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "NeedsAnswer(taskId=" + this.taskId + ", prompt=" + this.prompt + ", options=" + this.options + ")";
        }

        public NeedsAnswer(String taskId, String prompt, List<String> list) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            this.taskId = taskId;
            this.prompt = prompt;
            this.options = list;
        }

        public final List<String> getOptions() {
            return this.options;
        }

        public final String getPrompt() {
            return this.prompt;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$NeedsAction;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", "kind", "Lcom/wangzan101/mika/core/frontdesk/ActionKind;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/ActionKind;)V", "getTaskId", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/core/frontdesk/ActionKind;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NeedsAction implements DeskEvent {
        private final ActionKind kind;
        private final String taskId;

        public static /* synthetic */ NeedsAction copy$default(NeedsAction needsAction, String str, ActionKind actionKind, int i, Object obj) {
            if ((i & 1) != 0) {
                str = needsAction.taskId;
            }
            if ((i & 2) != 0) {
                actionKind = needsAction.kind;
            }
            return needsAction.copy(str, actionKind);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ActionKind getKind() {
            return this.kind;
        }

        public final NeedsAction copy(String taskId, ActionKind kind) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new NeedsAction(taskId, kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NeedsAction)) {
                return false;
            }
            NeedsAction needsAction = (NeedsAction) other;
            return Intrinsics.areEqual(this.taskId, needsAction.taskId) && this.kind == needsAction.kind;
        }

        public int hashCode() {
            return (this.taskId.hashCode() * 31) + this.kind.hashCode();
        }

        public String toString() {
            return "NeedsAction(taskId=" + this.taskId + ", kind=" + this.kind + ")";
        }

        public NeedsAction(String taskId, ActionKind kind) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.taskId = taskId;
            this.kind = kind;
        }

        public final ActionKind getKind() {
            return this.kind;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Succeeded;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", TaskService.EXTRA_ANSWER, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getAnswer", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Succeeded implements DeskEvent {
        private final String answer;
        private final String taskId;

        public static /* synthetic */ Succeeded copy$default(Succeeded succeeded, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = succeeded.taskId;
            }
            if ((i & 2) != 0) {
                str2 = succeeded.answer;
            }
            return succeeded.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        public final Succeeded copy(String taskId, String answer) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(answer, "answer");
            return new Succeeded(taskId, answer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Succeeded)) {
                return false;
            }
            Succeeded succeeded = (Succeeded) other;
            return Intrinsics.areEqual(this.taskId, succeeded.taskId) && Intrinsics.areEqual(this.answer, succeeded.answer);
        }

        public int hashCode() {
            return (this.taskId.hashCode() * 31) + this.answer.hashCode();
        }

        public String toString() {
            return "Succeeded(taskId=" + this.taskId + ", answer=" + this.answer + ")";
        }

        public Succeeded(String taskId, String answer) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(answer, "answer");
            this.taskId = taskId;
            this.answer = answer;
        }

        public final String getAnswer() {
            return this.answer;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Failed;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements DeskEvent {
        private final String reason;
        private final String taskId;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.taskId;
            }
            if ((i & 2) != 0) {
                str2 = failed.reason;
            }
            return failed.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Failed copy(String taskId, String reason) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(taskId, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.taskId, failed.taskId) && Intrinsics.areEqual(this.reason, failed.reason);
        }

        public int hashCode() {
            return (this.taskId.hashCode() * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Failed(taskId=" + this.taskId + ", reason=" + this.reason + ")";
        }

        public Failed(String taskId, String reason) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.taskId = taskId;
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: DeskEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskEvent$Cancelled;", "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "taskId", "", "<init>", "(Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancelled implements DeskEvent {
        private final String taskId;

        public static /* synthetic */ Cancelled copy$default(Cancelled cancelled, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelled.taskId;
            }
            return cancelled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        public final Cancelled copy(String taskId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            return new Cancelled(taskId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cancelled) && Intrinsics.areEqual(this.taskId, ((Cancelled) other).taskId);
        }

        public int hashCode() {
            return this.taskId.hashCode();
        }

        public String toString() {
            return "Cancelled(taskId=" + this.taskId + ")";
        }

        public Cancelled(String taskId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            this.taskId = taskId;
        }

        @Override // com.wangzan101.mika.core.frontdesk.DeskEvent
        public String getTaskId() {
            return this.taskId;
        }
    }
}
