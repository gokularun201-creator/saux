package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeNotes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NotesResult;", "", "Noted", "Failed", "BudgetExhausted", "Lcom/wangzan101/mika/core/proactive/NotesResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/NotesResult$Failed;", "Lcom/wangzan101/mika/core/proactive/NotesResult$Noted;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NotesResult {

    /* JADX INFO: compiled from: NoticeNotes.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\bHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NotesResult$Noted;", "Lcom/wangzan101/mika/core/proactive/NotesResult;", "notes", "", "Lcom/wangzan101/mika/core/proactive/NoteSignal;", "dropped", "", "Lcom/wangzan101/mika/core/proactive/NoteDrop;", "", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getNotes", "()Ljava/util/List;", "getDropped", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Noted implements NotesResult {
        private final Map<NoteDrop, Integer> dropped;
        private final List<NoteSignal> notes;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Noted copy$default(Noted noted, List list, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                list = noted.notes;
            }
            if ((i & 2) != 0) {
                map = noted.dropped;
            }
            return noted.copy(list, map);
        }

        public final List<NoteSignal> component1() {
            return this.notes;
        }

        public final Map<NoteDrop, Integer> component2() {
            return this.dropped;
        }

        public final Noted copy(List<NoteSignal> notes, Map<NoteDrop, Integer> dropped) {
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            return new Noted(notes, dropped);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Noted)) {
                return false;
            }
            Noted noted = (Noted) other;
            return Intrinsics.areEqual(this.notes, noted.notes) && Intrinsics.areEqual(this.dropped, noted.dropped);
        }

        public int hashCode() {
            return (this.notes.hashCode() * 31) + this.dropped.hashCode();
        }

        public String toString() {
            return "Noted(notes=" + this.notes + ", dropped=" + this.dropped + ")";
        }

        public Noted(List<NoteSignal> notes, Map<NoteDrop, Integer> dropped) {
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            this.notes = notes;
            this.dropped = dropped;
        }

        public final Map<NoteDrop, Integer> getDropped() {
            return this.dropped;
        }

        public final List<NoteSignal> getNotes() {
            return this.notes;
        }
    }

    /* JADX INFO: compiled from: NoticeNotes.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NotesResult$Failed;", "Lcom/wangzan101/mika/core/proactive/NotesResult;", "unreachable", "", "<init>", "(Z)V", "getUnreachable", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements NotesResult {
        private final boolean unreachable;

        public Failed() {
            this(false, 1, null);
        }

        public static /* synthetic */ Failed copy$default(Failed failed, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = failed.unreachable;
            }
            return failed.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getUnreachable() {
            return this.unreachable;
        }

        public final Failed copy(boolean unreachable) {
            return new Failed(unreachable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.unreachable == ((Failed) other).unreachable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.unreachable);
        }

        public String toString() {
            return "Failed(unreachable=" + this.unreachable + ")";
        }

        public Failed(boolean z) {
            this.unreachable = z;
        }

        public /* synthetic */ Failed(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getUnreachable() {
            return this.unreachable;
        }
    }

    /* JADX INFO: compiled from: NoticeNotes.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NotesResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/NotesResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BudgetExhausted implements NotesResult {
        public static final BudgetExhausted INSTANCE = new BudgetExhausted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BudgetExhausted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -346578093;
        }

        public String toString() {
            return "BudgetExhausted";
        }

        private BudgetExhausted() {
        }
    }
}
