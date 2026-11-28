package com.wangzan101.mika.ui.theme;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/ui/theme/MikaTheme;", "", "<init>", "()V", "colors", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "getColors", "(Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/ui/theme/MikaColors;", "reduceMotion", "", "getReduceMotion", "(Landroidx/compose/runtime/Composer;I)Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaTheme {
    public static final int $stable = 0;
    public static final MikaTheme INSTANCE = new MikaTheme();

    private MikaTheme() {
    }

    public final MikaColors getColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1928628427, i, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<get-colors> (Theme.kt:53)");
        }
        ProvidableCompositionLocal<MikaColors> localMikaColors = ColorsKt.getLocalMikaColors();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localMikaColors);
        ComposerKt.sourceInformationMarkerEnd(composer);
        MikaColors mikaColors = (MikaColors) objConsume;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mikaColors;
    }

    public final boolean getReduceMotion(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-791844063, i, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<get-reduceMotion> (Theme.kt:56)");
        }
        ProvidableCompositionLocal<Boolean> localReduceMotion = ThemeKt.getLocalReduceMotion();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localReduceMotion);
        ComposerKt.sourceInformationMarkerEnd(composer);
        boolean zBooleanValue = ((Boolean) objConsume).booleanValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return zBooleanValue;
    }
}
