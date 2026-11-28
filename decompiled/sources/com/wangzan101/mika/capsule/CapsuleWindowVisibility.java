package com.wangzan101.mika.capsule;

import com.wangzan101.mika.settings.SelfConfigImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleWindowVisibility;", "", SelfConfigImpl.KEY_CAPSULE, "", "card", "<init>", "(ZZ)V", "getCapsule", "()Z", "getCard", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CapsuleWindowVisibility {
    public static final int $stable = 0;
    private final boolean capsule;
    private final boolean card;

    public static /* synthetic */ CapsuleWindowVisibility copy$default(CapsuleWindowVisibility capsuleWindowVisibility, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = capsuleWindowVisibility.capsule;
        }
        if ((i & 2) != 0) {
            z2 = capsuleWindowVisibility.card;
        }
        return capsuleWindowVisibility.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCapsule() {
        return this.capsule;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCard() {
        return this.card;
    }

    public final CapsuleWindowVisibility copy(boolean capsule, boolean card) {
        return new CapsuleWindowVisibility(capsule, card);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapsuleWindowVisibility)) {
            return false;
        }
        CapsuleWindowVisibility capsuleWindowVisibility = (CapsuleWindowVisibility) other;
        return this.capsule == capsuleWindowVisibility.capsule && this.card == capsuleWindowVisibility.card;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.capsule) * 31) + Boolean.hashCode(this.card);
    }

    public String toString() {
        return "CapsuleWindowVisibility(capsule=" + this.capsule + ", card=" + this.card + ")";
    }

    public CapsuleWindowVisibility(boolean z, boolean z2) {
        this.capsule = z;
        this.card = z2;
    }

    public final boolean getCapsule() {
        return this.capsule;
    }

    public final boolean getCard() {
        return this.card;
    }
}
