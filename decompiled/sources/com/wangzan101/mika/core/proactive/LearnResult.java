package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeLearn.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnResult;", "", "Learned", "Failed", "BudgetExhausted", "Lcom/wangzan101/mika/core/proactive/LearnResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/LearnResult$Failed;", "Lcom/wangzan101/mika/core/proactive/LearnResult$Learned;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LearnResult {

    /* JADX INFO: compiled from: NoticeLearn.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003JU\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnResult$Learned;", "Lcom/wangzan101/mika/core/proactive/LearnResult;", "signals", "", "Lcom/wangzan101/mika/core/proactive/LearnSignal;", "dropped", "", "Lcom/wangzan101/mika/core/proactive/LearnDrop;", "", "contacts", "Lcom/wangzan101/mika/core/proactive/ContactSignal;", "contactDropped", "Lcom/wangzan101/mika/core/proactive/ContactDrop;", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;)V", "getSignals", "()Ljava/util/List;", "getDropped", "()Ljava/util/Map;", "getContacts", "getContactDropped", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Learned implements LearnResult {
        private final Map<ContactDrop, Integer> contactDropped;
        private final List<ContactSignal> contacts;
        private final Map<LearnDrop, Integer> dropped;
        private final List<LearnSignal> signals;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Learned copy$default(Learned learned, List list, Map map, List list2, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = learned.signals;
            }
            if ((i & 2) != 0) {
                map = learned.dropped;
            }
            if ((i & 4) != 0) {
                list2 = learned.contacts;
            }
            if ((i & 8) != 0) {
                map2 = learned.contactDropped;
            }
            return learned.copy(list, map, list2, map2);
        }

        public final List<LearnSignal> component1() {
            return this.signals;
        }

        public final Map<LearnDrop, Integer> component2() {
            return this.dropped;
        }

        public final List<ContactSignal> component3() {
            return this.contacts;
        }

        public final Map<ContactDrop, Integer> component4() {
            return this.contactDropped;
        }

        public final Learned copy(List<LearnSignal> signals, Map<LearnDrop, Integer> dropped, List<ContactSignal> contacts, Map<ContactDrop, Integer> contactDropped) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            Intrinsics.checkNotNullParameter(contactDropped, "contactDropped");
            return new Learned(signals, dropped, contacts, contactDropped);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Learned)) {
                return false;
            }
            Learned learned = (Learned) other;
            return Intrinsics.areEqual(this.signals, learned.signals) && Intrinsics.areEqual(this.dropped, learned.dropped) && Intrinsics.areEqual(this.contacts, learned.contacts) && Intrinsics.areEqual(this.contactDropped, learned.contactDropped);
        }

        public int hashCode() {
            return (((((this.signals.hashCode() * 31) + this.dropped.hashCode()) * 31) + this.contacts.hashCode()) * 31) + this.contactDropped.hashCode();
        }

        public String toString() {
            return "Learned(signals=" + this.signals + ", dropped=" + this.dropped + ", contacts=" + this.contacts + ", contactDropped=" + this.contactDropped + ")";
        }

        public Learned(List<LearnSignal> signals, Map<LearnDrop, Integer> dropped, List<ContactSignal> contacts, Map<ContactDrop, Integer> contactDropped) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            Intrinsics.checkNotNullParameter(contactDropped, "contactDropped");
            this.signals = signals;
            this.dropped = dropped;
            this.contacts = contacts;
            this.contactDropped = contactDropped;
        }

        public final List<LearnSignal> getSignals() {
            return this.signals;
        }

        public final Map<LearnDrop, Integer> getDropped() {
            return this.dropped;
        }

        public /* synthetic */ Learned(List list, Map map, List list2, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, map, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? MapsKt.emptyMap() : map2);
        }

        public final List<ContactSignal> getContacts() {
            return this.contacts;
        }

        public final Map<ContactDrop, Integer> getContactDropped() {
            return this.contactDropped;
        }
    }

    /* JADX INFO: compiled from: NoticeLearn.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnResult$Failed;", "Lcom/wangzan101/mika/core/proactive/LearnResult;", "unreachable", "", BlobChunks.UNREADABLE, "<init>", "(ZZ)V", "getUnreachable", "()Z", "getUnreadable", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements LearnResult {
        private final boolean unreachable;
        private final boolean unreadable;

        /* JADX WARN: Illegal instructions before constructor call */
        public Failed() {
            boolean z = false;
            this(z, z, 3, null);
        }

        public static /* synthetic */ Failed copy$default(Failed failed, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = failed.unreachable;
            }
            if ((i & 2) != 0) {
                z2 = failed.unreadable;
            }
            return failed.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getUnreachable() {
            return this.unreachable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getUnreadable() {
            return this.unreadable;
        }

        public final Failed copy(boolean unreachable, boolean unreadable) {
            return new Failed(unreachable, unreadable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.unreachable == failed.unreachable && this.unreadable == failed.unreadable;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.unreachable) * 31) + Boolean.hashCode(this.unreadable);
        }

        public String toString() {
            return "Failed(unreachable=" + this.unreachable + ", unreadable=" + this.unreadable + ")";
        }

        public Failed(boolean z, boolean z2) {
            this.unreachable = z;
            this.unreadable = z2;
        }

        public /* synthetic */ Failed(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
        }

        public final boolean getUnreachable() {
            return this.unreachable;
        }

        public final boolean getUnreadable() {
            return this.unreadable;
        }
    }

    /* JADX INFO: compiled from: NoticeLearn.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnResult$BudgetExhausted;", "Lcom/wangzan101/mika/core/proactive/LearnResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BudgetExhausted implements LearnResult {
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
            return -272707946;
        }

        public String toString() {
            return "BudgetExhausted";
        }

        private BudgetExhausted() {
        }
    }
}
