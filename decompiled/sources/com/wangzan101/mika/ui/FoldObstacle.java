package com.wangzan101.mika.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdaptiveLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/ui/FoldObstacle;", "", "bounds", "Lcom/wangzan101/mika/ui/PaneBounds;", "vertical", "", "<init>", "(Lcom/wangzan101/mika/ui/PaneBounds;Z)V", "getBounds", "()Lcom/wangzan101/mika/ui/PaneBounds;", "getVertical", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FoldObstacle {
    public static final int $stable = 0;
    private final PaneBounds bounds;
    private final boolean vertical;

    public static /* synthetic */ FoldObstacle copy$default(FoldObstacle foldObstacle, PaneBounds paneBounds, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            paneBounds = foldObstacle.bounds;
        }
        if ((i & 2) != 0) {
            z = foldObstacle.vertical;
        }
        return foldObstacle.copy(paneBounds, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaneBounds getBounds() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVertical() {
        return this.vertical;
    }

    public final FoldObstacle copy(PaneBounds bounds, boolean vertical) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return new FoldObstacle(bounds, vertical);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FoldObstacle)) {
            return false;
        }
        FoldObstacle foldObstacle = (FoldObstacle) other;
        return Intrinsics.areEqual(this.bounds, foldObstacle.bounds) && this.vertical == foldObstacle.vertical;
    }

    public int hashCode() {
        return (this.bounds.hashCode() * 31) + Boolean.hashCode(this.vertical);
    }

    public String toString() {
        return "FoldObstacle(bounds=" + this.bounds + ", vertical=" + this.vertical + ")";
    }

    public FoldObstacle(PaneBounds bounds, boolean z) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.bounds = bounds;
        this.vertical = z;
    }

    public final PaneBounds getBounds() {
        return this.bounds;
    }

    public final boolean getVertical() {
        return this.vertical;
    }
}
