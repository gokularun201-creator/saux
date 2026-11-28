package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeTriage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageResult;", "", "Judged", "Failed", "BudgetExhausted", "Lcom/wangzan101/mika/core/proactive/TriageResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/TriageResult$Failed;", "Lcom/wangzan101/mika/core/proactive/TriageResult$Judged;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TriageResult {

    /* JADX INFO: compiled from: NoticeTriage.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageResult$Judged;", "Lcom/wangzan101/mika/core/proactive/TriageResult;", "verdicts", "", "", "Lcom/wangzan101/mika/core/proactive/TriageVerdict;", "<init>", "(Ljava/util/Map;)V", "getVerdicts", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Judged implements TriageResult {
        private final Map<String, TriageVerdict> verdicts;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Judged copy$default(Judged judged, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = judged.verdicts;
            }
            return judged.copy(map);
        }

        public final Map<String, TriageVerdict> component1() {
            return this.verdicts;
        }

        public final Judged copy(Map<String, TriageVerdict> verdicts) {
            Intrinsics.checkNotNullParameter(verdicts, "verdicts");
            return new Judged(verdicts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Judged) && Intrinsics.areEqual(this.verdicts, ((Judged) other).verdicts);
        }

        public int hashCode() {
            return this.verdicts.hashCode();
        }

        public String toString() {
            return "Judged(verdicts=" + this.verdicts + ")";
        }

        public Judged(Map<String, TriageVerdict> verdicts) {
            Intrinsics.checkNotNullParameter(verdicts, "verdicts");
            this.verdicts = verdicts;
        }

        public final Map<String, TriageVerdict> getVerdicts() {
            return this.verdicts;
        }
    }

    /* JADX INFO: compiled from: NoticeTriage.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageResult$Failed;", "Lcom/wangzan101/mika/core/proactive/TriageResult;", "unreachable", "", BlobChunks.UNREADABLE, "unanswered", "<init>", "(ZZZ)V", "getUnreachable", "()Z", "getUnreadable", "getUnanswered", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements TriageResult {
        private final boolean unanswered;
        private final boolean unreachable;
        private final boolean unreadable;

        public Failed() {
            this(false, false, false, 7, null);
        }

        public static /* synthetic */ Failed copy$default(Failed failed, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = failed.unreachable;
            }
            if ((i & 2) != 0) {
                z2 = failed.unreadable;
            }
            if ((i & 4) != 0) {
                z3 = failed.unanswered;
            }
            return failed.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getUnreachable() {
            return this.unreachable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getUnreadable() {
            return this.unreadable;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getUnanswered() {
            return this.unanswered;
        }

        public final Failed copy(boolean unreachable, boolean unreadable, boolean unanswered) {
            return new Failed(unreachable, unreadable, unanswered);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.unreachable == failed.unreachable && this.unreadable == failed.unreadable && this.unanswered == failed.unanswered;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.unreachable) * 31) + Boolean.hashCode(this.unreadable)) * 31) + Boolean.hashCode(this.unanswered);
        }

        public String toString() {
            return "Failed(unreachable=" + this.unreachable + ", unreadable=" + this.unreadable + ", unanswered=" + this.unanswered + ")";
        }

        public Failed(boolean z, boolean z2, boolean z3) {
            this.unreachable = z;
            this.unreadable = z2;
            this.unanswered = z3;
        }

        public /* synthetic */ Failed(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
        }

        public final boolean getUnanswered() {
            return this.unanswered;
        }

        public final boolean getUnreachable() {
            return this.unreachable;
        }

        public final boolean getUnreadable() {
            return this.unreadable;
        }
    }

    /* JADX INFO: compiled from: NoticeTriage.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/TriageResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BudgetExhausted implements TriageResult {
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
            return 680716392;
        }

        public String toString() {
            return "BudgetExhausted";
        }

        private BudgetExhausted() {
        }
    }
}
