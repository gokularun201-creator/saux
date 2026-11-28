package com.wangzan101.mika.chat.ui;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ConversationMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ConversationMenuKt$LongPressMenu$5$1 implements MeasurePolicy {
    final /* synthetic */ boolean $alignEnd;
    final /* synthetic */ Rect $bounds;
    final /* synthetic */ WindowInsets $insets;
    final /* synthetic */ Function0<Float> $progress;
    final /* synthetic */ View $view;

    ConversationMenuKt$LongPressMenu$5$1(Rect rect, WindowInsets windowInsets, View view, boolean z, Function0<Float> function0) {
        this.$bounds = rect;
        this.$insets = windowInsets;
        this.$view = view;
        this.$alignEnd = z;
        this.$progress = function0;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo40measure3p2s80s(final MeasureScope Layout, List<? extends Measurable> measurables, long j) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        final int iM6255getMaxWidthimpl = Constraints.m6255getMaxWidthimpl(j);
        final int iM6254getMaxHeightimpl = Constraints.m6254getMaxHeightimpl(j);
        final int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(this.$bounds.getWidth()), 0, iM6255getMaxWidthimpl);
        final Placeable placeableMo5178measureBRTryo0 = measurables.get(0).mo5178measureBRTryo0(ConstraintsKt.Constraints$default(iCoerceIn, iCoerceIn, 0, RangesKt.coerceAtLeast(iM6254getMaxHeightimpl / 2, 0), 4, null));
        final int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(Layout.mo369roundToPx0680j_4(ConversationMenuKt.MenuWidth), iM6255getMaxWidthimpl), 0);
        final Placeable placeableMo5178measureBRTryo1 = measurables.get(1).mo5178measureBRTryo0(ConstraintsKt.Constraints$default(iCoerceAtLeast, iCoerceAtLeast, 0, iM6254getMaxHeightimpl, 4, null));
        final WindowInsets windowInsets = this.$insets;
        final View view = this.$view;
        final Rect rect = this.$bounds;
        final boolean z = this.$alignEnd;
        final Function0<Float> function0 = this.$progress;
        return MeasureScope.layout$default(Layout, iM6255getMaxWidthimpl, iM6254getMaxHeightimpl, null, new Function1() { // from class: com.wangzan101.mika.chat.ui.ConversationMenuKt$LongPressMenu$5$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationMenuKt$LongPressMenu$5$1.measure_3p2s80s$lambda$2(windowInsets, Layout, iM6254getMaxHeightimpl, view, rect, placeableMo5178measureBRTryo0, placeableMo5178measureBRTryo1, z, iCoerceIn, iCoerceAtLeast, iM6255getMaxWidthimpl, function0, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$2(WindowInsets windowInsets, MeasureScope measureScope, int i, View view, Rect rect, Placeable placeable, Placeable placeable2, final boolean z, int i2, int i3, int i4, final Function0 function0, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        LayoutCoordinates coordinates = layout.getCoordinates();
        long jPositionInWindow = coordinates != null ? LayoutCoordinatesKt.positionInWindow(coordinates) : Offset.INSTANCE.m3617getZeroF1C5BW0();
        MeasureScope measureScope2 = measureScope;
        final MenuPlacement menuPlacementPlaceMenu = ConversationMenuKt.placeMenu(rect.getTop() - Offset.m3602getYimpl(jPositionInWindow), placeable.getHeight(), placeable2.getHeight(), measureScope.mo375toPx0680j_4(ConversationMenuKt.MenuGap), Math.max(0.0f, windowInsets.getTop(measureScope2) - Offset.m3602getYimpl(jPositionInWindow)), Math.min(i, (view.getRootView().getHeight() - windowInsets.getBottom(measureScope2)) - Offset.m3602getYimpl(jPositionInWindow)));
        int iRoundToInt = MathKt.roundToInt(rect.getLeft() - Offset.m3601getXimpl(jPositionInWindow));
        int iCoerceIn = RangesKt.coerceIn(z ? (iRoundToInt + i2) - i3 : iRoundToInt, 0, Math.max(0, i4 - i3));
        Placeable.PlacementScope.placeWithLayer$default(layout, placeable, iRoundToInt, MathKt.roundToInt(menuPlacementPlaceMenu.getRowTop()), 0.0f, new Function1() { // from class: com.wangzan101.mika.chat.ui.ConversationMenuKt$LongPressMenu$5$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationMenuKt$LongPressMenu$5$1.measure_3p2s80s$lambda$2$lambda$0(function0, (GraphicsLayerScope) obj);
            }
        }, 4, (Object) null);
        Placeable.PlacementScope.placeWithLayer$default(layout, placeable2, iCoerceIn, MathKt.roundToInt(menuPlacementPlaceMenu.getMenuTop()), 0.0f, new Function1() { // from class: com.wangzan101.mika.chat.ui.ConversationMenuKt$LongPressMenu$5$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationMenuKt$LongPressMenu$5$1.measure_3p2s80s$lambda$2$lambda$1(function0, z, menuPlacementPlaceMenu, (GraphicsLayerScope) obj);
            }
        }, 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$2$lambda$0(Function0 function0, GraphicsLayerScope placeWithLayer) {
        Intrinsics.checkNotNullParameter(placeWithLayer, "$this$placeWithLayer");
        placeWithLayer.setScaleX((((Number) function0.invoke()).floatValue() * 0.03f) + 1.0f);
        placeWithLayer.setScaleY(placeWithLayer.getScaleX());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$2$lambda$1(Function0 function0, boolean z, MenuPlacement menuPlacement, GraphicsLayerScope placeWithLayer) {
        Intrinsics.checkNotNullParameter(placeWithLayer, "$this$placeWithLayer");
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        placeWithLayer.setAlpha(fFloatValue);
        placeWithLayer.setScaleX((fFloatValue * 0.08f) + 0.92f);
        placeWithLayer.setScaleY(placeWithLayer.getScaleX());
        placeWithLayer.mo4035setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(z ? 1.0f : 0.0f, menuPlacement.getAbove() ? 1.0f : 0.0f));
        return Unit.INSTANCE;
    }
}
