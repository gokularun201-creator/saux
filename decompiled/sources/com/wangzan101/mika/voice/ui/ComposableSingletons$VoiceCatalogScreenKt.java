package com.wangzan101.mika.voice.ui;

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

/* JADX INFO: compiled from: VoiceCatalogScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$VoiceCatalogScreenKt {
    public static final ComposableSingletons$VoiceCatalogScreenKt INSTANCE = new ComposableSingletons$VoiceCatalogScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1687624802 = ComposableLambdaKt.composableLambdaInstance(1687624802, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$1687624802$1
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
                ComposerKt.traceEventStart(1687624802, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$1687624802.<anonymous> (VoiceCatalogScreen.kt:179)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_delete_model_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1028678689 = ComposableLambdaKt.composableLambdaInstance(1028678689, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$1028678689$1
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
                ComposerKt.traceEventStart(1028678689, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$1028678689.<anonymous> (VoiceCatalogScreen.kt:189)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2035601378 = ComposableLambdaKt.composableLambdaInstance(2035601378, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$2035601378$1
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
                ComposerKt.traceEventStart(2035601378, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$2035601378.<anonymous> (VoiceCatalogScreen.kt:181)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-55544858, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f392lambda$55544858 = ComposableLambdaKt.composableLambdaInstance(-55544858, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$-55544858$1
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
                ComposerKt.traceEventStart(-55544858, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$-55544858.<anonymous> (VoiceCatalogScreen.kt:197)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_repair_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1630355077 = ComposableLambdaKt.composableLambdaInstance(1630355077, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$1630355077$1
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
                ComposerKt.traceEventStart(1630355077, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$1630355077.<anonymous> (VoiceCatalogScreen.kt:198)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_repair_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1699366343 = ComposableLambdaKt.composableLambdaInstance(1699366343, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$1699366343$1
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
                ComposerKt.traceEventStart(1699366343, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$1699366343.<anonymous> (VoiceCatalogScreen.kt:207)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_repair, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-909701018, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f393lambda$909701018 = ComposableLambdaKt.composableLambdaInstance(-909701018, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$-909701018$1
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
                ComposerKt.traceEventStart(-909701018, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$-909701018.<anonymous> (VoiceCatalogScreen.kt:199)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1443849082, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f391lambda$1443849082 = ComposableLambdaKt.composableLambdaInstance(-1443849082, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$-1443849082$1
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
                ComposerKt.traceEventStart(-1443849082, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$-1443849082.<anonymous> (VoiceCatalogScreen.kt:285)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_edit, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1239076611, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f390lambda$1239076611 = ComposableLambdaKt.composableLambdaInstance(-1239076611, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt$lambda$-1239076611$1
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
                ComposerKt.traceEventStart(-1239076611, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceCatalogScreenKt.lambda$-1239076611.<anonymous> (VoiceCatalogScreen.kt:288)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1239076611$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9331getLambda$1239076611$app_release() {
        return f390lambda$1239076611;
    }

    /* JADX INFO: renamed from: getLambda$-1443849082$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9332getLambda$1443849082$app_release() {
        return f391lambda$1443849082;
    }

    /* JADX INFO: renamed from: getLambda$-55544858$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9333getLambda$55544858$app_release() {
        return f392lambda$55544858;
    }

    /* JADX INFO: renamed from: getLambda$-909701018$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9334getLambda$909701018$app_release() {
        return f393lambda$909701018;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1028678689$app_release() {
        return lambda$1028678689;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1630355077$app_release() {
        return lambda$1630355077;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1687624802$app_release() {
        return lambda$1687624802;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1699366343$app_release() {
        return lambda$1699366343;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2035601378$app_release() {
        return lambda$2035601378;
    }
}
