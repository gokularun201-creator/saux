package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleNote;", "", "text", "", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "opensMika", "", "id", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/capsule/CapsuleKind;ZI)V", "getText", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/capsule/CapsuleKind;", "getOpensMika", "()Z", "getId", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CapsuleNote {
    public static final int $stable = 0;
    private final int id;
    private final CapsuleKind kind;
    private final boolean opensMika;
    private final String text;

    public static /* synthetic */ CapsuleNote copy$default(CapsuleNote capsuleNote, String str, CapsuleKind capsuleKind, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = capsuleNote.text;
        }
        if ((i2 & 2) != 0) {
            capsuleKind = capsuleNote.kind;
        }
        if ((i2 & 4) != 0) {
            z = capsuleNote.opensMika;
        }
        if ((i2 & 8) != 0) {
            i = capsuleNote.id;
        }
        return capsuleNote.copy(str, capsuleKind, z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CapsuleKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOpensMika() {
        return this.opensMika;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final CapsuleNote copy(String text, CapsuleKind kind, boolean opensMika, int id) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new CapsuleNote(text, kind, opensMika, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapsuleNote)) {
            return false;
        }
        CapsuleNote capsuleNote = (CapsuleNote) other;
        return Intrinsics.areEqual(this.text, capsuleNote.text) && this.kind == capsuleNote.kind && this.opensMika == capsuleNote.opensMika && this.id == capsuleNote.id;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + this.kind.hashCode()) * 31) + Boolean.hashCode(this.opensMika)) * 31) + Integer.hashCode(this.id);
    }

    public String toString() {
        return "CapsuleNote(text=" + this.text + ", kind=" + this.kind + ", opensMika=" + this.opensMika + ", id=" + this.id + ")";
    }

    public CapsuleNote(String text, CapsuleKind kind, boolean z, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.text = text;
        this.kind = kind;
        this.opensMika = z;
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    public final CapsuleKind getKind() {
        return this.kind;
    }

    public final boolean getOpensMika() {
        return this.opensMika;
    }

    public final String getText() {
        return this.text;
    }
}
