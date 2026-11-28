package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeNotes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoteSignal;", "", "entries", "", "", "text", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getEntries", "()Ljava/util/List;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NoteSignal {
    private final List<Integer> entries;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoteSignal copy$default(NoteSignal noteSignal, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = noteSignal.entries;
        }
        if ((i & 2) != 0) {
            str = noteSignal.text;
        }
        return noteSignal.copy(list, str);
    }

    public final List<Integer> component1() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final NoteSignal copy(List<Integer> entries, String text) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(text, "text");
        return new NoteSignal(entries, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteSignal)) {
            return false;
        }
        NoteSignal noteSignal = (NoteSignal) other;
        return Intrinsics.areEqual(this.entries, noteSignal.entries) && Intrinsics.areEqual(this.text, noteSignal.text);
    }

    public int hashCode() {
        return (this.entries.hashCode() * 31) + this.text.hashCode();
    }

    public String toString() {
        return "NoteSignal(entries=" + this.entries + ", text=" + this.text + ")";
    }

    public NoteSignal(List<Integer> entries, String text) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(text, "text");
        this.entries = entries;
        this.text = text;
    }

    public final List<Integer> getEntries() {
        return this.entries;
    }

    public final String getText() {
        return this.text;
    }
}
