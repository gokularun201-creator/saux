package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.ObservedContact;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/proactive/ContactsView;", "", "contacts", "", "Lcom/wangzan101/mika/core/proactive/ObservedContact;", "blocked", "", "<init>", "(Ljava/util/List;I)V", "getContacts", "()Ljava/util/List;", "getBlocked", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContactsView {
    public static final int $stable = 8;
    private final int blocked;
    private final List<ObservedContact> contacts;

    /* JADX WARN: Multi-variable type inference failed */
    public ContactsView() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactsView copy$default(ContactsView contactsView, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = contactsView.contacts;
        }
        if ((i2 & 2) != 0) {
            i = contactsView.blocked;
        }
        return contactsView.copy(list, i);
    }

    public final List<ObservedContact> component1() {
        return this.contacts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBlocked() {
        return this.blocked;
    }

    public final ContactsView copy(List<ObservedContact> contacts, int blocked) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        return new ContactsView(contacts, blocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactsView)) {
            return false;
        }
        ContactsView contactsView = (ContactsView) other;
        return Intrinsics.areEqual(this.contacts, contactsView.contacts) && this.blocked == contactsView.blocked;
    }

    public int hashCode() {
        return (this.contacts.hashCode() * 31) + Integer.hashCode(this.blocked);
    }

    public String toString() {
        return "ContactsView(contacts=" + this.contacts + ", blocked=" + this.blocked + ")";
    }

    public ContactsView(List<ObservedContact> contacts, int i) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        this.contacts = contacts;
        this.blocked = i;
    }

    public /* synthetic */ ContactsView(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? 0 : i);
    }

    public final int getBlocked() {
        return this.blocked;
    }

    public final List<ObservedContact> getContacts() {
        return this.contacts;
    }
}
