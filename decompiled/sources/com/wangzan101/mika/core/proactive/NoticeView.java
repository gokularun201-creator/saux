package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeView;", "", "sinceMs", "", "entries", "", "Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "notes", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "withheldApps", "", "notesUnavailable", "", "<init>", "(JLjava/util/List;Ljava/util/List;IZ)V", "getSinceMs", "()J", "getEntries", "()Ljava/util/List;", "getNotes", "getWithheldApps", "()I", "getNotesUnavailable", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeView {
    private final List<NoticeEntry> entries;
    private final List<DigestNote> notes;
    private final boolean notesUnavailable;
    private final long sinceMs;
    private final int withheldApps;

    public NoticeView(long j, List<NoticeEntry> entries, List<DigestNote> notes, int i, boolean z) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(notes, "notes");
        this.sinceMs = j;
        this.entries = entries;
        this.notes = notes;
        this.withheldApps = i;
        this.notesUnavailable = z;
    }

    public /* synthetic */ NoticeView(long j, List list, List list2, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, list, list2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? false : z);
    }

    public final List<NoticeEntry> getEntries() {
        return this.entries;
    }

    public final List<DigestNote> getNotes() {
        return this.notes;
    }

    public final long getSinceMs() {
        return this.sinceMs;
    }

    public final int getWithheldApps() {
        return this.withheldApps;
    }

    public final boolean getNotesUnavailable() {
        return this.notesUnavailable;
    }
}
