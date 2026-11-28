package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConversationMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/MenuPlacement;", "", "rowTop", "", "menuTop", "above", "", "<init>", "(FFZ)V", "getRowTop", "()F", "getMenuTop", "getAbove", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MenuPlacement {
    public static final int $stable = 0;
    private final boolean above;
    private final float menuTop;
    private final float rowTop;

    public static /* synthetic */ MenuPlacement copy$default(MenuPlacement menuPlacement, float f, float f2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            f = menuPlacement.rowTop;
        }
        if ((i & 2) != 0) {
            f2 = menuPlacement.menuTop;
        }
        if ((i & 4) != 0) {
            z = menuPlacement.above;
        }
        return menuPlacement.copy(f, f2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getRowTop() {
        return this.rowTop;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getMenuTop() {
        return this.menuTop;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAbove() {
        return this.above;
    }

    public final MenuPlacement copy(float rowTop, float menuTop, boolean above) {
        return new MenuPlacement(rowTop, menuTop, above);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuPlacement)) {
            return false;
        }
        MenuPlacement menuPlacement = (MenuPlacement) other;
        return Float.compare(this.rowTop, menuPlacement.rowTop) == 0 && Float.compare(this.menuTop, menuPlacement.menuTop) == 0 && this.above == menuPlacement.above;
    }

    public int hashCode() {
        return (((Float.hashCode(this.rowTop) * 31) + Float.hashCode(this.menuTop)) * 31) + Boolean.hashCode(this.above);
    }

    public String toString() {
        return "MenuPlacement(rowTop=" + this.rowTop + ", menuTop=" + this.menuTop + ", above=" + this.above + ")";
    }

    public MenuPlacement(float f, float f2, boolean z) {
        this.rowTop = f;
        this.menuTop = f2;
        this.above = z;
    }

    public final boolean getAbove() {
        return this.above;
    }

    public final float getMenuTop() {
        return this.menuTop;
    }

    public final float getRowTop() {
        return this.rowTop;
    }
}
