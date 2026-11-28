package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TriagePlanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageMark;", "", "postedAtMs", "", "getPostedAtMs", "()J", "Done", "Failed", "Lcom/wangzan101/mika/core/proactive/TriageMark$Done;", "Lcom/wangzan101/mika/core/proactive/TriageMark$Failed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TriageMark {
    long getPostedAtMs();

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageMark$Done;", "Lcom/wangzan101/mika/core/proactive/TriageMark;", "postedAtMs", "", "verdict", "Lcom/wangzan101/mika/core/proactive/TriageVerdict;", "<init>", "(JLcom/wangzan101/mika/core/proactive/TriageVerdict;)V", "getPostedAtMs", "()J", "getVerdict", "()Lcom/wangzan101/mika/core/proactive/TriageVerdict;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Done implements TriageMark {
        private final long postedAtMs;
        private final TriageVerdict verdict;

        public static /* synthetic */ Done copy$default(Done done, long j, TriageVerdict triageVerdict, int i, Object obj) {
            if ((i & 1) != 0) {
                j = done.postedAtMs;
            }
            if ((i & 2) != 0) {
                triageVerdict = done.verdict;
            }
            return done.copy(j, triageVerdict);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getPostedAtMs() {
            return this.postedAtMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TriageVerdict getVerdict() {
            return this.verdict;
        }

        public final Done copy(long postedAtMs, TriageVerdict verdict) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            return new Done(postedAtMs, verdict);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            Done done = (Done) other;
            return this.postedAtMs == done.postedAtMs && Intrinsics.areEqual(this.verdict, done.verdict);
        }

        public int hashCode() {
            return (Long.hashCode(this.postedAtMs) * 31) + this.verdict.hashCode();
        }

        public String toString() {
            return "Done(postedAtMs=" + this.postedAtMs + ", verdict=" + this.verdict + ")";
        }

        public Done(long j, TriageVerdict verdict) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            this.postedAtMs = j;
            this.verdict = verdict;
        }

        @Override // com.wangzan101.mika.core.proactive.TriageMark
        public long getPostedAtMs() {
            return this.postedAtMs;
        }

        public final TriageVerdict getVerdict() {
            return this.verdict;
        }
    }

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageMark$Failed;", "Lcom/wangzan101/mika/core/proactive/TriageMark;", "postedAtMs", "", "<init>", "(J)V", "getPostedAtMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements TriageMark {
        private final long postedAtMs;

        public static /* synthetic */ Failed copy$default(Failed failed, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = failed.postedAtMs;
            }
            return failed.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getPostedAtMs() {
            return this.postedAtMs;
        }

        public final Failed copy(long postedAtMs) {
            return new Failed(postedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.postedAtMs == ((Failed) other).postedAtMs;
        }

        public int hashCode() {
            return Long.hashCode(this.postedAtMs);
        }

        public String toString() {
            return "Failed(postedAtMs=" + this.postedAtMs + ")";
        }

        public Failed(long j) {
            this.postedAtMs = j;
        }

        @Override // com.wangzan101.mika.core.proactive.TriageMark
        public long getPostedAtMs() {
            return this.postedAtMs;
        }
    }
}
