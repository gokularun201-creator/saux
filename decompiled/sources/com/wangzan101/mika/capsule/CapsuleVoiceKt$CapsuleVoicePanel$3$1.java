package com.wangzan101.mika.capsule;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleVoice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CapsuleVoiceKt$CapsuleVoicePanel$3$1 implements MeasurePolicy {
    final /* synthetic */ int $anchorBottom;
    final /* synthetic */ int $anchorTop;
    final /* synthetic */ MutableState<Boolean> $below$delegate;
    final /* synthetic */ int $insetBottom;
    final /* synthetic */ int $insetTop;

    CapsuleVoiceKt$CapsuleVoicePanel$3$1(int i, int i2, int i3, int i4, MutableState<Boolean> mutableState) {
        this.$insetTop = i;
        this.$insetBottom = i2;
        this.$anchorTop = i3;
        this.$anchorBottom = i4;
        this.$below$delegate = mutableState;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo40measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, final long j) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        long jM6246copyZbe2FdA$default = Constraints.m6246copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        final Placeable placeableMo5178measureBRTryo0 = measurables.get(0).mo5178measureBRTryo0(jM6246copyZbe2FdA$default);
        final Placeable placeableMo5178measureBRTryo1 = measurables.get(1).mo5178measureBRTryo0(jM6246copyZbe2FdA$default);
        int i = Layout.mo369roundToPx0680j_4(CapsuleVoiceKt.PanelGap);
        final int i2 = Layout.mo369roundToPx0680j_4(CapsuleVoiceKt.TargetsGap);
        int height = placeableMo5178measureBRTryo0.getHeight() + i2 + placeableMo5178measureBRTryo1.getHeight();
        int i3 = this.$insetTop + i;
        int iM6254getMaxHeightimpl = (Constraints.m6254getMaxHeightimpl(j) - this.$insetBottom) - i;
        final boolean z = (this.$anchorTop - i) - height < i3;
        if (z != CapsuleVoiceKt.CapsuleVoicePanel$lambda$4(this.$below$delegate)) {
            CapsuleVoiceKt.CapsuleVoicePanel$lambda$5(this.$below$delegate, z);
        }
        final int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(z ? this.$anchorBottom + i : (this.$anchorTop - i) - height, iM6254getMaxHeightimpl - height), i3);
        return MeasureScope.layout$default(Layout, Constraints.m6255getMaxWidthimpl(j), Constraints.m6254getMaxHeightimpl(j), null, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$CapsuleVoicePanel$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleVoiceKt$CapsuleVoicePanel$3$1.measure_3p2s80s$lambda$0(z, placeableMo5178measureBRTryo1, j, iCoerceAtLeast, placeableMo5178measureBRTryo0, i2, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$0(boolean z, Placeable placeable, long j, int i, Placeable placeable2, int i2, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        if (z) {
            Placeable.PlacementScope.place$default(layout, placeable, (Constraints.m6255getMaxWidthimpl(j) - placeable.getWidth()) / 2, i, 0.0f, 4, null);
            Placeable.PlacementScope.place$default(layout, placeable2, (Constraints.m6255getMaxWidthimpl(j) - placeable2.getWidth()) / 2, i + placeable.getHeight() + i2, 0.0f, 4, null);
        } else {
            Placeable.PlacementScope.place$default(layout, placeable2, (Constraints.m6255getMaxWidthimpl(j) - placeable2.getWidth()) / 2, i, 0.0f, 4, null);
            Placeable.PlacementScope.place$default(layout, placeable, (Constraints.m6255getMaxWidthimpl(j) - placeable.getWidth()) / 2, i + placeable2.getHeight() + i2, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
