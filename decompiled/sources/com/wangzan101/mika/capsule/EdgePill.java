package com.wangzan101.mika.capsule;

import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/capsule/EdgePill;", "Landroidx/compose/ui/graphics/Shape;", "width", "", "end", "", "inset", "<init>", "(FZF)V", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class EdgePill implements Shape {
    private final boolean end;
    private final float inset;
    private final float width;

    public EdgePill(float f, boolean z, float f2) {
        this.width = f;
        this.end = z;
        this.inset = f2;
    }

    public /* synthetic */ EdgePill(float f, boolean z, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, z, (i & 4) != 0 ? 0.0f : f2);
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public Outline mo286createOutlinePq9zytI(long size, LayoutDirection layoutDirection, Density density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        float f = this.width;
        float fCoerceAtMost = f > 0.0f ? RangesKt.coerceAtMost(f, Size.m3670getWidthimpl(size)) : Size.m3670getWidthimpl(size);
        float fM3670getWidthimpl = this.end != (layoutDirection == LayoutDirection.Rtl) ? Size.m3670getWidthimpl(size) - fCoerceAtMost : 0.0f;
        float fM3667getHeightimpl = (Size.m3667getHeightimpl(size) / 2) - this.inset;
        float f2 = this.inset;
        return new Outline.Rounded(RoundRectKt.m3655RoundRectgG7oq9Y(fM3670getWidthimpl + f2, f2, (fM3670getWidthimpl + fCoerceAtMost) - f2, Size.m3667getHeightimpl(size) - this.inset, CornerRadiusKt.CornerRadius(fM3667getHeightimpl, fM3667getHeightimpl)));
    }
}
