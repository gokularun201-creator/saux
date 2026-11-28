package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TriagePlanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlan;", "", "Send", "WaitUntil", "Idle", "Why", "Lcom/wangzan101/mika/core/proactive/TriagePlan$Idle;", "Lcom/wangzan101/mika/core/proactive/TriagePlan$Send;", "Lcom/wangzan101/mika/core/proactive/TriagePlan$WaitUntil;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TriagePlan {

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlan$Why;", "", "<init>", "(Ljava/lang/String;I)V", "Locked", "Nothing", "BudgetUsedUp", "Busy", "InFlight", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Why {
        Locked,
        Nothing,
        BudgetUsedUp,
        Busy,
        InFlight;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Why> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlan$Send;", "Lcom/wangzan101/mika/core/proactive/TriagePlan;", "packageName", "", "<init>", "(Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Send implements TriagePlan {
        private final String packageName;

        public static /* synthetic */ Send copy$default(Send send, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = send.packageName;
            }
            return send.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public final Send copy(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new Send(packageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Send) && Intrinsics.areEqual(this.packageName, ((Send) other).packageName);
        }

        public int hashCode() {
            return this.packageName.hashCode();
        }

        public String toString() {
            return "Send(packageName=" + this.packageName + ")";
        }

        public Send(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.packageName = packageName;
        }

        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlan$WaitUntil;", "Lcom/wangzan101/mika/core/proactive/TriagePlan;", "atMs", "", "<init>", "(J)V", "getAtMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WaitUntil implements TriagePlan {
        private final long atMs;

        public static /* synthetic */ WaitUntil copy$default(WaitUntil waitUntil, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = waitUntil.atMs;
            }
            return waitUntil.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        public final WaitUntil copy(long atMs) {
            return new WaitUntil(atMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WaitUntil) && this.atMs == ((WaitUntil) other).atMs;
        }

        public int hashCode() {
            return Long.hashCode(this.atMs);
        }

        public String toString() {
            return "WaitUntil(atMs=" + this.atMs + ")";
        }

        public WaitUntil(long j) {
            this.atMs = j;
        }

        public final long getAtMs() {
            return this.atMs;
        }
    }

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlan$Idle;", "Lcom/wangzan101/mika/core/proactive/TriagePlan;", "why", "Lcom/wangzan101/mika/core/proactive/TriagePlan$Why;", "<init>", "(Lcom/wangzan101/mika/core/proactive/TriagePlan$Why;)V", "getWhy", "()Lcom/wangzan101/mika/core/proactive/TriagePlan$Why;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Idle implements TriagePlan {
        private final Why why;

        public static /* synthetic */ Idle copy$default(Idle idle, Why why, int i, Object obj) {
            if ((i & 1) != 0) {
                why = idle.why;
            }
            return idle.copy(why);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Why getWhy() {
            return this.why;
        }

        public final Idle copy(Why why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new Idle(why);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Idle) && this.why == ((Idle) other).why;
        }

        public int hashCode() {
            return this.why.hashCode();
        }

        public String toString() {
            return "Idle(why=" + this.why + ")";
        }

        public Idle(Why why) {
            Intrinsics.checkNotNullParameter(why, "why");
            this.why = why;
        }

        public final Why getWhy() {
            return this.why;
        }
    }
}
