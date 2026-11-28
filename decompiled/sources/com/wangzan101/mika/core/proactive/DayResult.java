package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeDay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DayResult;", "", "Done", "Failed", "BudgetExhausted", "Lcom/wangzan101/mika/core/proactive/DayResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/DayResult$Done;", "Lcom/wangzan101/mika/core/proactive/DayResult$Failed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DayResult {

    /* JADX INFO: compiled from: NoticeDay.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DayResult$Done;", "Lcom/wangzan101/mika/core/proactive/DayResult;", "lines", "", "Lcom/wangzan101/mika/core/proactive/NoteSignal;", "dropped", "", "Lcom/wangzan101/mika/core/proactive/NoteDrop;", "", TaskService.EXTRA_BRIEF, "", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)V", "getLines", "()Ljava/util/List;", "getDropped", "()Ljava/util/Map;", "getBrief", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Done implements DayResult {
        private final String brief;
        private final Map<NoteDrop, Integer> dropped;
        private final List<NoteSignal> lines;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Done copy$default(Done done, List list, Map map, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = done.lines;
            }
            if ((i & 2) != 0) {
                map = done.dropped;
            }
            if ((i & 4) != 0) {
                str = done.brief;
            }
            return done.copy(list, map, str);
        }

        public final List<NoteSignal> component1() {
            return this.lines;
        }

        public final Map<NoteDrop, Integer> component2() {
            return this.dropped;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBrief() {
            return this.brief;
        }

        public final Done copy(List<NoteSignal> lines, Map<NoteDrop, Integer> dropped, String brief) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            return new Done(lines, dropped, brief);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            Done done = (Done) other;
            return Intrinsics.areEqual(this.lines, done.lines) && Intrinsics.areEqual(this.dropped, done.dropped) && Intrinsics.areEqual(this.brief, done.brief);
        }

        public int hashCode() {
            int iHashCode = ((this.lines.hashCode() * 31) + this.dropped.hashCode()) * 31;
            String str = this.brief;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Done(lines=" + this.lines + ", dropped=" + this.dropped + ", brief=" + this.brief + ")";
        }

        public Done(List<NoteSignal> lines, Map<NoteDrop, Integer> dropped, String str) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            this.lines = lines;
            this.dropped = dropped;
            this.brief = str;
        }

        public /* synthetic */ Done(List list, Map map, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, map, (i & 4) != 0 ? null : str);
        }

        public final String getBrief() {
            return this.brief;
        }

        public final Map<NoteDrop, Integer> getDropped() {
            return this.dropped;
        }

        public final List<NoteSignal> getLines() {
            return this.lines;
        }
    }

    /* JADX INFO: compiled from: NoticeDay.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DayResult$Failed;", "Lcom/wangzan101/mika/core/proactive/DayResult;", "unreachable", "", "<init>", "(Z)V", "getUnreachable", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements DayResult {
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

    /* JADX INFO: compiled from: NoticeDay.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DayResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/DayResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BudgetExhausted implements DayResult {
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
            return 1293602222;
        }

        public String toString() {
            return "BudgetExhausted";
        }

        private BudgetExhausted() {
        }
    }
}
