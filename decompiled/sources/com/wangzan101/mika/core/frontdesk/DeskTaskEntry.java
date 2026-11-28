package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskLedger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskTaskEntry;", "", "taskId", "", TerminalActivity.EXTRA_TITLE, "words", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getTaskId", "()Ljava/lang/String;", "getTitle", "getWords", "getAt", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeskTaskEntry {
    private final long at;
    private final String taskId;
    private final String title;
    private final String words;

    public static /* synthetic */ DeskTaskEntry copy$default(DeskTaskEntry deskTaskEntry, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deskTaskEntry.taskId;
        }
        if ((i & 2) != 0) {
            str2 = deskTaskEntry.title;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = deskTaskEntry.words;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = deskTaskEntry.at;
        }
        return deskTaskEntry.copy(str, str4, str5, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWords() {
        return this.words;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    public final DeskTaskEntry copy(String taskId, String title, String words, long at) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(words, "words");
        return new DeskTaskEntry(taskId, title, words, at);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeskTaskEntry)) {
            return false;
        }
        DeskTaskEntry deskTaskEntry = (DeskTaskEntry) other;
        return Intrinsics.areEqual(this.taskId, deskTaskEntry.taskId) && Intrinsics.areEqual(this.title, deskTaskEntry.title) && Intrinsics.areEqual(this.words, deskTaskEntry.words) && this.at == deskTaskEntry.at;
    }

    public int hashCode() {
        return (((((this.taskId.hashCode() * 31) + this.title.hashCode()) * 31) + this.words.hashCode()) * 31) + Long.hashCode(this.at);
    }

    public String toString() {
        return "DeskTaskEntry(taskId=" + this.taskId + ", title=" + this.title + ", words=" + this.words + ", at=" + this.at + ")";
    }

    public DeskTaskEntry(String taskId, String title, String words, long j) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(words, "words");
        this.taskId = taskId;
        this.title = title;
        this.words = words;
        this.at = j;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWords() {
        return this.words;
    }
}
