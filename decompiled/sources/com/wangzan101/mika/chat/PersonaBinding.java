package com.wangzan101.mika.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/PersonaBinding;", "", "personaId", "", "history", "", "Lcom/wangzan101/mika/chat/PersonaSwitch;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPersonaId", "()Ljava/lang/String;", "getHistory", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PersonaBinding {
    public static final int $stable = 8;
    private final List<PersonaSwitch> history;
    private final String personaId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonaBinding copy$default(PersonaBinding personaBinding, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personaBinding.personaId;
        }
        if ((i & 2) != 0) {
            list = personaBinding.history;
        }
        return personaBinding.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPersonaId() {
        return this.personaId;
    }

    public final List<PersonaSwitch> component2() {
        return this.history;
    }

    public final PersonaBinding copy(String personaId, List<PersonaSwitch> history) {
        Intrinsics.checkNotNullParameter(personaId, "personaId");
        Intrinsics.checkNotNullParameter(history, "history");
        return new PersonaBinding(personaId, history);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonaBinding)) {
            return false;
        }
        PersonaBinding personaBinding = (PersonaBinding) other;
        return Intrinsics.areEqual(this.personaId, personaBinding.personaId) && Intrinsics.areEqual(this.history, personaBinding.history);
    }

    public int hashCode() {
        return (this.personaId.hashCode() * 31) + this.history.hashCode();
    }

    public String toString() {
        return "PersonaBinding(personaId=" + this.personaId + ", history=" + this.history + ")";
    }

    public PersonaBinding(String personaId, List<PersonaSwitch> history) {
        Intrinsics.checkNotNullParameter(personaId, "personaId");
        Intrinsics.checkNotNullParameter(history, "history");
        this.personaId = personaId;
        this.history = history;
    }

    public /* synthetic */ PersonaBinding(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<PersonaSwitch> getHistory() {
        return this.history;
    }

    public final String getPersonaId() {
        return this.personaId;
    }
}
