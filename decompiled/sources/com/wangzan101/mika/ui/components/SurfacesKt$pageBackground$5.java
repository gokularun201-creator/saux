package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.SkinBackdrop;
import com.wangzan101.mika.ui.theme.SkinImageKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Surfaces.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SurfacesKt$pageBackground$5 implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ long $color;
    final /* synthetic */ Brush $fade;

    SurfacesKt$pageBackground$5(long j, Brush brush) {
        this.$color = j;
        this.$fade = brush;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return invoke(modifier, composer, num.intValue());
    }

    public final Modifier invoke(Modifier composed, Composer composer, int i) {
        Modifier modifierDrawBehind;
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(2009447135);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2009447135, i, -1, "com.wangzan101.mika.ui.components.pageBackground.<anonymous> (Surfaces.kt:85)");
        }
        ProvidableCompositionLocal<SkinBackdrop> localSkinBackdrop = SkinImageKt.getLocalSkinBackdrop();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localSkinBackdrop);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final SkinBackdrop skinBackdrop = (SkinBackdrop) objConsume;
        composer.startReplaceGroup(-1656584657);
        boolean z = skinBackdrop == null || !Color.m3843equalsimpl0(this.$color, MikaTheme.INSTANCE.getColors(composer, 6).getBg());
        composer.endReplaceGroup();
        if (z) {
            Brush brush = this.$fade;
            Modifier modifierBackground$default = brush != null ? BackgroundKt.background$default(composed, brush, null, 0.0f, 6, null) : BackgroundKt.m238backgroundbw27NRU$default(composed, this.$color, null, 2, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return modifierBackground$default;
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        final MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.components.SurfacesKt$pageBackground$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SurfacesKt$pageBackground$5.invoke$lambda$4$lambda$3(mutableState, (LayoutCoordinates) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(composed, (Function1) objRememberedValue2);
        if (this.$fade == null) {
            composer.startReplaceGroup(185757506);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(skinBackdrop);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.components.SurfacesKt$pageBackground$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SurfacesKt$pageBackground$5.invoke$lambda$6$lambda$5(skinBackdrop, mutableState, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            modifierDrawBehind = DrawModifierKt.drawBehind(modifierOnGloballyPositioned, (Function1) objRememberedValue3);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(185834355);
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.ui.components.SurfacesKt$pageBackground$5$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SurfacesKt$pageBackground$5.invoke$lambda$8$lambda$7((GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierOnGloballyPositioned, (Function1) objRememberedValue4);
            composer.startReplaceGroup(-1746271574);
            boolean zChanged2 = composer.changed(skinBackdrop) | composer.changed(this.$fade);
            final Brush brush2 = this.$fade;
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.ui.components.SurfacesKt$pageBackground$5$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SurfacesKt$pageBackground$5.invoke$lambda$10$lambda$9(skinBackdrop, brush2, mutableState, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            modifierDrawBehind = DrawModifierKt.drawBehind(modifierGraphicsLayer, (Function1) objRememberedValue5);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierDrawBehind;
    }

    private static final long invoke$lambda$1(MutableState<Offset> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    private static final void invoke$lambda$2(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m3590boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        invoke$lambda$2(mutableState, LayoutCoordinatesKt.positionInRoot(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(SkinBackdrop skinBackdrop, MutableState mutableState, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        skinBackdrop.m9255drawUv8p0NA(drawBehind, invoke$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo4033setCompositingStrategyaDBOjCE(CompositingStrategy.INSTANCE.m3933getOffscreenNrFUSI());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(SkinBackdrop skinBackdrop, Brush brush, MutableState mutableState, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        skinBackdrop.m9255drawUv8p0NA(drawBehind, invoke$lambda$1(mutableState));
        DrawScope.m4391drawRectAsUm42w$default(drawBehind, brush, 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m3765getDstIn0nO6VwU(), 62, null);
        return Unit.INSTANCE;
    }
}
