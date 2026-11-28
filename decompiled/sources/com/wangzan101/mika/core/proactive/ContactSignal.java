package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ContactSignal;", "", "events", "", "", "type", "Lcom/wangzan101/mika/core/proactive/ContactType;", "relation", "Lcom/wangzan101/mika/core/proactive/ContactRelation;", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/core/proactive/ContactType;Lcom/wangzan101/mika/core/proactive/ContactRelation;)V", "getEvents", "()Ljava/util/List;", "getType", "()Lcom/wangzan101/mika/core/proactive/ContactType;", "getRelation", "()Lcom/wangzan101/mika/core/proactive/ContactRelation;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContactSignal {
    private final List<Integer> events;
    private final ContactRelation relation;
    private final ContactType type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactSignal copy$default(ContactSignal contactSignal, List list, ContactType contactType, ContactRelation contactRelation, int i, Object obj) {
        if ((i & 1) != 0) {
            list = contactSignal.events;
        }
        if ((i & 2) != 0) {
            contactType = contactSignal.type;
        }
        if ((i & 4) != 0) {
            contactRelation = contactSignal.relation;
        }
        return contactSignal.copy(list, contactType, contactRelation);
    }

    public final List<Integer> component1() {
        return this.events;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContactType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContactRelation getRelation() {
        return this.relation;
    }

    public final ContactSignal copy(List<Integer> events, ContactType type, ContactRelation relation) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(relation, "relation");
        return new ContactSignal(events, type, relation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactSignal)) {
            return false;
        }
        ContactSignal contactSignal = (ContactSignal) other;
        return Intrinsics.areEqual(this.events, contactSignal.events) && this.type == contactSignal.type && this.relation == contactSignal.relation;
    }

    public int hashCode() {
        return (((this.events.hashCode() * 31) + this.type.hashCode()) * 31) + this.relation.hashCode();
    }

    public String toString() {
        return "ContactSignal(events=" + this.events + ", type=" + this.type + ", relation=" + this.relation + ")";
    }

    public ContactSignal(List<Integer> events, ContactType type, ContactRelation relation) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(relation, "relation");
        this.events = events;
        this.type = type;
        this.relation = relation;
    }

    public final List<Integer> getEvents() {
        return this.events;
    }

    public final ContactRelation getRelation() {
        return this.relation;
    }

    public final ContactType getType() {
        return this.type;
    }
}
