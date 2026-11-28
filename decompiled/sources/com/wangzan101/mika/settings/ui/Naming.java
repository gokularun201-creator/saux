package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.settings.Persona;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonaScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/settings/ui/Naming;", "", "New", "Rename", "Lcom/wangzan101/mika/settings/ui/Naming$New;", "Lcom/wangzan101/mika/settings/ui/Naming$Rename;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
interface Naming {

    /* JADX INFO: compiled from: PersonaScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ui/Naming$New;", "Lcom/wangzan101/mika/settings/ui/Naming;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class New implements Naming {
        public static final int $stable = 0;
        public static final New INSTANCE = new New();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof New)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1351923950;
        }

        public String toString() {
            return "New";
        }

        private New() {
        }
    }

    /* JADX INFO: compiled from: PersonaScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/ui/Naming$Rename;", "Lcom/wangzan101/mika/settings/ui/Naming;", "persona", "Lcom/wangzan101/mika/settings/Persona;", "<init>", "(Lcom/wangzan101/mika/settings/Persona;)V", "getPersona", "()Lcom/wangzan101/mika/settings/Persona;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rename implements Naming {
        public static final int $stable = 8;
        private final Persona persona;

        public static /* synthetic */ Rename copy$default(Rename rename, Persona persona, int i, Object obj) {
            if ((i & 1) != 0) {
                persona = rename.persona;
            }
            return rename.copy(persona);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Persona getPersona() {
            return this.persona;
        }

        public final Rename copy(Persona persona) {
            Intrinsics.checkNotNullParameter(persona, "persona");
            return new Rename(persona);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Rename) && Intrinsics.areEqual(this.persona, ((Rename) other).persona);
        }

        public int hashCode() {
            return this.persona.hashCode();
        }

        public String toString() {
            return "Rename(persona=" + this.persona + ")";
        }

        public Rename(Persona persona) {
            Intrinsics.checkNotNullParameter(persona, "persona");
            this.persona = persona;
        }

        public final Persona getPersona() {
            return this.persona;
        }
    }
}
