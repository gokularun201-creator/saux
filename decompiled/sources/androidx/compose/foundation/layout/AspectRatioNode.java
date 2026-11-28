package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010\u001b\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J&\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\u0006\u0010\u0018\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010%\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J \u0010&\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J \u0010*\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010)J \u0010,\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010)J \u0010.\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u0010)R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "aspectRatio", "", "matchHeightConstraintsFirst", "", "(FZ)V", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "getMatchHeightConstraintsFirst", "()Z", "setMatchHeightConstraintsFirst", "(Z)V", "findSize", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/Constraints;", "findSize-ToXhtMw", "(J)J", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "tryMaxHeight", "enforceConstraints", "tryMaxHeight-JN-0ABg", "(JZ)J", "tryMaxWidth", "tryMaxWidth-JN-0ABg", "tryMinHeight", "tryMinHeight-JN-0ABg", "tryMinWidth", "tryMinWidth-JN-0ABg", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    private float aspectRatio;
    private boolean matchHeightConstraintsFirst;

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }

    public AspectRatioNode(float f, boolean z) {
        this.aspectRatio = f;
        this.matchHeightConstraintsFirst = z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo93measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long jM580findSizeToXhtMw = m580findSizeToXhtMw(j);
        if (!IntSize.m6470equalsimpl0(jM580findSizeToXhtMw, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
            j = Constraints.INSTANCE.m6265fixedJhjzzOo(IntSize.m6472getWidthimpl(jM580findSizeToXhtMw), IntSize.m6471getHeightimpl(jM580findSizeToXhtMw));
        }
        final Placeable placeableMo5178measureBRTryo0 = measurable.mo5178measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo5178measureBRTryo0.getWidth(), placeableMo5178measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo5178measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.minIntrinsicWidth(i);
        }
        return Math.round(i * this.aspectRatio);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.maxIntrinsicWidth(i);
        }
        return Math.round(i * this.aspectRatio);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.minIntrinsicHeight(i);
        }
        return Math.round(i / this.aspectRatio);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.maxIntrinsicHeight(i);
        }
        return Math.round(i / this.aspectRatio);
    }

    /* JADX INFO: renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m580findSizeToXhtMw(long j) {
        if (!this.matchHeightConstraintsFirst) {
            long jM584tryMaxWidthJN0ABg$default = m584tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM584tryMaxWidthJN0ABg$default, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM584tryMaxWidthJN0ABg$default;
            }
            long jM582tryMaxHeightJN0ABg$default = m582tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM582tryMaxHeightJN0ABg$default, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM582tryMaxHeightJN0ABg$default;
            }
            long jM588tryMinWidthJN0ABg$default = m588tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM588tryMinWidthJN0ABg$default, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM588tryMinWidthJN0ABg$default;
            }
            long jM586tryMinHeightJN0ABg$default = m586tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM586tryMinHeightJN0ABg$default, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM586tryMinHeightJN0ABg$default;
            }
            long jM583tryMaxWidthJN0ABg = m583tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM583tryMaxWidthJN0ABg, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM583tryMaxWidthJN0ABg;
            }
            long jM581tryMaxHeightJN0ABg = m581tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM581tryMaxHeightJN0ABg, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM581tryMaxHeightJN0ABg;
            }
            long jM587tryMinWidthJN0ABg = m587tryMinWidthJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM587tryMinWidthJN0ABg, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM587tryMinWidthJN0ABg;
            }
            long jM585tryMinHeightJN0ABg = m585tryMinHeightJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM585tryMinHeightJN0ABg, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM585tryMinHeightJN0ABg;
            }
        } else {
            long jM582tryMaxHeightJN0ABg$default2 = m582tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM582tryMaxHeightJN0ABg$default2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM582tryMaxHeightJN0ABg$default2;
            }
            long jM584tryMaxWidthJN0ABg$default2 = m584tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM584tryMaxWidthJN0ABg$default2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM584tryMaxWidthJN0ABg$default2;
            }
            long jM586tryMinHeightJN0ABg$default2 = m586tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM586tryMinHeightJN0ABg$default2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM586tryMinHeightJN0ABg$default2;
            }
            long jM588tryMinWidthJN0ABg$default2 = m588tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m6470equalsimpl0(jM588tryMinWidthJN0ABg$default2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM588tryMinWidthJN0ABg$default2;
            }
            long jM581tryMaxHeightJN0ABg2 = m581tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM581tryMaxHeightJN0ABg2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM581tryMaxHeightJN0ABg2;
            }
            long jM583tryMaxWidthJN0ABg2 = m583tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM583tryMaxWidthJN0ABg2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM583tryMaxWidthJN0ABg2;
            }
            long jM585tryMinHeightJN0ABg2 = m585tryMinHeightJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM585tryMinHeightJN0ABg2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM585tryMinHeightJN0ABg2;
            }
            long jM587tryMinWidthJN0ABg2 = m587tryMinWidthJN0ABg(j, false);
            if (!IntSize.m6470equalsimpl0(jM587tryMinWidthJN0ABg2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                return jM587tryMinWidthJN0ABg2;
            }
        }
        return IntSize.INSTANCE.m6477getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m584tryMaxWidthJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m583tryMaxWidthJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m583tryMaxWidthJN0ABg(long j, boolean z) {
        int iRound;
        int iM6255getMaxWidthimpl = Constraints.m6255getMaxWidthimpl(j);
        if (iM6255getMaxWidthimpl != Integer.MAX_VALUE && (iRound = Math.round(iM6255getMaxWidthimpl / this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iM6255getMaxWidthimpl, iRound);
            if (!z || ConstraintsKt.m6273isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m6477getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m582tryMaxHeightJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m581tryMaxHeightJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m581tryMaxHeightJN0ABg(long j, boolean z) {
        int iRound;
        int iM6254getMaxHeightimpl = Constraints.m6254getMaxHeightimpl(j);
        if (iM6254getMaxHeightimpl != Integer.MAX_VALUE && (iRound = Math.round(iM6254getMaxHeightimpl * this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iRound, iM6254getMaxHeightimpl);
            if (!z || ConstraintsKt.m6273isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m6477getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m588tryMinWidthJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m587tryMinWidthJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m587tryMinWidthJN0ABg(long j, boolean z) {
        int iM6257getMinWidthimpl = Constraints.m6257getMinWidthimpl(j);
        int iRound = Math.round(iM6257getMinWidthimpl / this.aspectRatio);
        if (iRound > 0) {
            long jIntSize = IntSizeKt.IntSize(iM6257getMinWidthimpl, iRound);
            if (!z || ConstraintsKt.m6273isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m6477getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m586tryMinHeightJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m585tryMinHeightJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m585tryMinHeightJN0ABg(long j, boolean z) {
        int iM6256getMinHeightimpl = Constraints.m6256getMinHeightimpl(j);
        int iRound = Math.round(iM6256getMinHeightimpl * this.aspectRatio);
        if (iRound > 0) {
            long jIntSize = IntSizeKt.IntSize(iRound, iM6256getMinHeightimpl);
            if (!z || ConstraintsKt.m6273isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m6477getZeroYbymL2g();
    }
}
