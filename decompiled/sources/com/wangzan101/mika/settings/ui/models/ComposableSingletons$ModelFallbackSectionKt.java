package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelFallbackSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModelFallbackSectionKt {
    public static final ComposableSingletons$ModelFallbackSectionKt INSTANCE = new ComposableSingletons$ModelFallbackSectionKt();

    /* JADX INFO: renamed from: lambda$-834268025, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f325lambda$834268025 = ComposableLambdaKt.composableLambdaInstance(-834268025, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelFallbackSectionKt$lambda$-834268025$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-834268025, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelFallbackSectionKt.lambda$-834268025.<anonymous> (ModelFallbackSection.kt:310)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_fallback_remove_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1124259833, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f324lambda$1124259833 = ComposableLambdaKt.composableLambdaInstance(-1124259833, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelFallbackSectionKt$lambda$-1124259833$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1124259833, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelFallbackSectionKt.lambda$-1124259833.<anonymous> (ModelFallbackSection.kt:325)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1124259833$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8700getLambda$1124259833$app_release() {
        return f324lambda$1124259833;
    }

    /* JADX INFO: renamed from: getLambda$-834268025$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8701getLambda$834268025$app_release() {
        return f325lambda$834268025;
    }
}
