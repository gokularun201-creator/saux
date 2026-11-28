package com.wangzan101.mika.ui.theme;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.SkinBlur;
import com.wangzan101.mika.settings.SkinSpec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SkinImage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\u000f\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0002\u0010\t\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002"}, d2 = {"LocalSkinBackdrop", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/wangzan101/mika/ui/theme/SkinBackdrop;", "getLocalSkinBackdrop", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "appearanceSkin", "Lcom/wangzan101/mika/settings/SkinSpec;", "(Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/settings/SkinSpec;", "rememberSkinBackdrop", "(Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/ui/theme/SkinBackdrop;", "app_release", "spec", "image", "Landroidx/compose/ui/graphics/ImageBitmap;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SkinImageKt {
    private static final ProvidableCompositionLocal<SkinBackdrop> LocalSkinBackdrop = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.ui.theme.SkinImageKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SkinImageKt.LocalSkinBackdrop$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final SkinBackdrop LocalSkinBackdrop$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<SkinBackdrop> getLocalSkinBackdrop() {
        return LocalSkinBackdrop;
    }

    public static final SkinSpec appearanceSkin(Composer composer, int i) {
        composer.startReplaceGroup(-631397445);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-631397445, i, -1, "com.wangzan101.mika.ui.theme.appearanceSkin (SkinImage.kt:175)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(context);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = FeatureFlags.INSTANCE.get(context);
            composer.updateRememberedValue(objRememberedValue);
        }
        FeatureFlags featureFlags = (FeatureFlags) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged2 = composer.changed(featureFlags);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = featureFlags.skinChanges();
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        SkinSpec skinSpecAppearanceSkin$lambda$3 = appearanceSkin$lambda$3(SnapshotStateKt.collectAsState((Flow) objRememberedValue2, featureFlags.skin(), null, composer, 0, 2));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return skinSpecAppearanceSkin$lambda$3;
    }

    public static final SkinBackdrop rememberSkinBackdrop(Composer composer, int i) {
        composer.startReplaceGroup(2018330625);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2018330625, i, -1, "com.wangzan101.mika.ui.theme.rememberSkinBackdrop (SkinImage.kt:184)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        SkinSpec skinSpecAppearanceSkin = appearanceSkin(composer, 0);
        ImageBitmap imageBitmapCachedFor = SkinImage.INSTANCE.cachedFor(skinSpecAppearanceSkin.getVersion(), skinSpecAppearanceSkin.getBlur());
        Long lValueOf = Long.valueOf(skinSpecAppearanceSkin.getVersion());
        SkinBlur blur = skinSpecAppearanceSkin.getBlur();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(context) | composer.changed(skinSpecAppearanceSkin);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function2) new SkinImageKt$rememberSkinBackdrop$image$2$1(context, skinSpecAppearanceSkin, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        State stateProduceState = SnapshotStateKt.produceState(imageBitmapCachedFor, lValueOf, blur, (Function2) objRememberedValue, composer, 0);
        long bg = MikaTheme.INSTANCE.getColors(composer, 6).getBg();
        ImageBitmap imageBitmapRememberSkinBackdrop$lambda$5 = rememberSkinBackdrop$lambda$5(stateProduceState);
        if (imageBitmapRememberSkinBackdrop$lambda$5 == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new SkinBackdrop(imageBitmapRememberSkinBackdrop$lambda$5);
            composer.updateRememberedValue(objRememberedValue2);
        }
        SkinBackdrop skinBackdrop = (SkinBackdrop) objRememberedValue2;
        composer.endReplaceGroup();
        skinBackdrop.setImage(imageBitmapRememberSkinBackdrop$lambda$5);
        skinBackdrop.setFocus(skinSpecAppearanceSkin.getFocus());
        skinBackdrop.m9261setScrim8_81llA(Color.m3841copywmQWz5c$default(bg, skinSpecAppearanceSkin.getScrim() / 100.0f, 0.0f, 0.0f, 0.0f, 14, null));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return skinBackdrop;
    }

    private static final SkinSpec appearanceSkin$lambda$3(State<SkinSpec> state) {
        return state.getValue();
    }

    private static final ImageBitmap rememberSkinBackdrop$lambda$5(State<? extends ImageBitmap> state) {
        return state.getValue();
    }
}
