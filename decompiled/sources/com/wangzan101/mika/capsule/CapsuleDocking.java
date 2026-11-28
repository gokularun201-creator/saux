package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleDock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J)\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0005J\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\tJ8\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\tJ\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0002¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleDocking;", "", "<init>", "()V", "y", "", "fraction", "", "area", "Lcom/wangzan101/mika/capsule/DockArea;", "h", "tallestImeTop", "seen", "top", "jump", "(Ljava/lang/Integer;Ljava/lang/Integer;I)Ljava/lang/Integer;", "fitY", "dragX", "x", "w", "dockedX", "side", "Lcom/wangzan101/mika/capsule/DockSide;", "edgeOffset", "release", "Lcom/wangzan101/mika/capsule/CapsuleDock;", "fractionArea", "range", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleDocking {
    public static final int $stable = 0;
    public static final CapsuleDocking INSTANCE = new CapsuleDocking();

    private CapsuleDocking() {
    }

    public final int y(float fraction, DockArea area, int h) {
        Intrinsics.checkNotNullParameter(area, "area");
        return area.getTop() + MathKt.roundToInt(RangesKt.coerceIn(fraction, 0.0f, 1.0f) * range(area, h));
    }

    public final Integer tallestImeTop(Integer seen, Integer top, int jump) {
        if (top == null) {
            return null;
        }
        return (seen != null && top.intValue() > seen.intValue() && top.intValue() - seen.intValue() <= jump) ? seen : top;
    }

    public final float fraction(int y, DockArea area, int h) {
        Intrinsics.checkNotNullParameter(area, "area");
        int iRange = range(area, h);
        if (iRange == 0) {
            return 0.0f;
        }
        return RangesKt.coerceIn((y - area.getTop()) / iRange, 0.0f, 1.0f);
    }

    public final int fitY(int y, DockArea area, int h) {
        Intrinsics.checkNotNullParameter(area, "area");
        return RangesKt.coerceIn(y, area.getTop(), Math.max(area.getTop(), area.getBottom() - h));
    }

    public final int dragX(int x, DockArea area, int w) {
        Intrinsics.checkNotNullParameter(area, "area");
        return RangesKt.coerceIn(x, area.getEdgeLeft(), Math.max(area.getEdgeLeft(), area.getEdgeRight() - w));
    }

    public final int dockedX(DockSide side, DockArea area, int w) {
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(area, "area");
        return side == DockSide.Left ? area.getLeft() : area.getRight() - w;
    }

    public final int edgeOffset(DockSide side, DockArea area) {
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(area, "area");
        return side == DockSide.Left ? area.getLeft() : area.getWidth() - area.getRight();
    }

    public final CapsuleDock release(int x, int y, int w, int h, DockArea area, DockArea fractionArea) {
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(fractionArea, "fractionArea");
        return new CapsuleDock(x + (w / 2) < area.getWidth() / 2 ? DockSide.Left : DockSide.Right, fraction(fitY(y, area, h), fractionArea, h));
    }

    private final int range(DockArea area, int h) {
        return Math.max(0, (area.getBottom() - area.getTop()) - h);
    }
}
