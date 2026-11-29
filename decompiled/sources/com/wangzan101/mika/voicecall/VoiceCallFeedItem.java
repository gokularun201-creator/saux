package com.wangzan101.mika.voicecall;

import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallFeed.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem;", "", "id", "", "getId", "()J", "Said", "Task", "Speaker", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Said;", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Task;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceCallFeedItem {

    /* JADX INFO: compiled from: VoiceCallFeed.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Speaker;", "", "<init>", "(Ljava/lang/String;I)V", "User", "Saux", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Speaker {
        User,
        Mika;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Speaker> getEntries() {
            return $ENTRIES;
        }
    }

    long getId();

    /* JADX INFO: compiled from: VoiceCallFeed.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Said;", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem;", "id", "", "speaker", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Speaker;", "text", "", "partial", "", "<init>", "(JLcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Speaker;Ljava/lang/String;Z)V", "getId", "()J", "getSpeaker", "()Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Speaker;", "getText", "()Ljava/lang/String;", "getPartial", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Said implements VoiceCallFeedItem {
        public static final int $stable = 0;
        private final long id;
        private final boolean partial;
        private final Speaker speaker;
        private final String text;

        public static /* synthetic */ Said copy$default(Said said, long j, Speaker speaker, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = said.id;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                speaker = said.speaker;
            }
            Speaker speaker2 = speaker;
            if ((i & 4) != 0) {
                str = said.text;
            }
            String str2 = str;
            if ((i & 8) != 0) {
                z = said.partial;
            }
            return said.copy(j2, speaker2, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Speaker getSpeaker() {
            return this.speaker;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getPartial() {
            return this.partial;
        }

        public final Said copy(long id, Speaker speaker, String text, boolean partial) {
            Intrinsics.checkNotNullParameter(speaker, "speaker");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Said(id, speaker, text, partial);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Said)) {
                return false;
            }
            Said said = (Said) other;
            return this.id == said.id && this.speaker == said.speaker && Intrinsics.areEqual(this.text, said.text) && this.partial == said.partial;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.id) * 31) + this.speaker.hashCode()) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.partial);
        }

        public String toString() {
            return "Said(id=" + this.id + ", speaker=" + this.speaker + ", text=" + this.text + ", partial=" + this.partial + ")";
        }

        public Said(long j, Speaker speaker, String text, boolean z) {
            Intrinsics.checkNotNullParameter(speaker, "speaker");
            Intrinsics.checkNotNullParameter(text, "text");
            this.id = j;
            this.speaker = speaker;
            this.text = text;
            this.partial = z;
        }

        @Override // com.wangzan101.mika.voicecall.VoiceCallFeedItem
        public long getId() {
            return this.id;
        }

        public final Speaker getSpeaker() {
            return this.speaker;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getPartial() {
            return this.partial;
        }
    }

    /* JADX INFO: compiled from: VoiceCallFeed.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JA\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Task;", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem;", "id", "", "taskId", "", TerminalActivity.EXTRA_TITLE, "steps", "", "phase", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;)V", "getId", "()J", "getTaskId", "()Ljava/lang/String;", "getTitle", "getSteps", "()Ljava/util/List;", "getPhase", "()Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "running", "", "getRunning", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Task implements VoiceCallFeedItem {
        public static final int $stable = 8;
        private final long id;
        private final DeskTaskPhase phase;
        private final List<String> steps;
        private final String taskId;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Task copy$default(Task task, long j, String str, String str2, List list, DeskTaskPhase deskTaskPhase, int i, Object obj) {
            if ((i & 1) != 0) {
                j = task.id;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = task.taskId;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = task.title;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                list = task.steps;
            }
            List list2 = list;
            if ((i & 16) != 0) {
                deskTaskPhase = task.phase;
            }
            return task.copy(j2, str3, str4, list2, deskTaskPhase);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<String> component4() {
            return this.steps;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final DeskTaskPhase getPhase() {
            return this.phase;
        }

        public final Task copy(long id, String taskId, String title, List<String> steps, DeskTaskPhase phase) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(steps, "steps");
            Intrinsics.checkNotNullParameter(phase, "phase");
            return new Task(id, taskId, title, steps, phase);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return this.id == task.id && Intrinsics.areEqual(this.taskId, task.taskId) && Intrinsics.areEqual(this.title, task.title) && Intrinsics.areEqual(this.steps, task.steps) && this.phase == task.phase;
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.id) * 31) + this.taskId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.steps.hashCode()) * 31) + this.phase.hashCode();
        }

        public String toString() {
            return "Task(id=" + this.id + ", taskId=" + this.taskId + ", title=" + this.title + ", steps=" + this.steps + ", phase=" + this.phase + ")";
        }

        public Task(long j, String taskId, String title, List<String> steps, DeskTaskPhase phase) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(steps, "steps");
            Intrinsics.checkNotNullParameter(phase, "phase");
            this.id = j;
            this.taskId = taskId;
            this.title = title;
            this.steps = steps;
            this.phase = phase;
        }

        @Override // com.wangzan101.mika.voicecall.VoiceCallFeedItem
        public long getId() {
            return this.id;
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final List<String> getSteps() {
            return this.steps;
        }

        public final DeskTaskPhase getPhase() {
            return this.phase;
        }

        public final boolean getRunning() {
            return this.phase == DeskTaskPhase.Running || this.phase == DeskTaskPhase.Queued || this.phase == DeskTaskPhase.NeedsYou;
        }
    }
}
