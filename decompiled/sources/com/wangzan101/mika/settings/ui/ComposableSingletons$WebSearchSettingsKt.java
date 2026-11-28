package com.wangzan101.mika.settings.ui;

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

/* JADX INFO: compiled from: WebSearchSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WebSearchSettingsKt {
    public static final ComposableSingletons$WebSearchSettingsKt INSTANCE = new ComposableSingletons$WebSearchSettingsKt();

    /* JADX INFO: renamed from: lambda$-389894177, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f320lambda$389894177 = ComposableLambdaKt.composableLambdaInstance(-389894177, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt$lambda$-389894177$1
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
                ComposerKt.traceEventStart(-389894177, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt.lambda$-389894177.<anonymous> (WebSearchSettings.kt:134)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.web_search_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1001369004 = ComposableLambdaKt.composableLambdaInstance(1001369004, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt$lambda$1001369004$1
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
                ComposerKt.traceEventStart(1001369004, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt.lambda$1001369004.<anonymous> (WebSearchSettings.kt:228)");
            }
            TextKt.m2375Text4IGK_g(WebSearchCopy.INSTANCE.endpointLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-804134291, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f321lambda$804134291 = ComposableLambdaKt.composableLambdaInstance(-804134291, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt$lambda$-804134291$1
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
                ComposerKt.traceEventStart(-804134291, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt.lambda$-804134291.<anonymous> (WebSearchSettings.kt:228)");
            }
            TextKt.m2375Text4IGK_g(WebSearchCopy.ENDPOINT_PLACEHOLDER, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2032242672, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f319lambda$2032242672 = ComposableLambdaKt.composableLambdaInstance(-2032242672, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt$lambda$-2032242672$1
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
                ComposerKt.traceEventStart(-2032242672, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt.lambda$-2032242672.<anonymous> (WebSearchSettings.kt:244)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.web_search_get_key, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-883017984, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f322lambda$883017984 = ComposableLambdaKt.composableLambdaInstance(-883017984, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt$lambda$-883017984$1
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
                ComposerKt.traceEventStart(-883017984, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt.lambda$-883017984.<anonymous> (WebSearchSettings.kt:269)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1469770847 = ComposableLambdaKt.composableLambdaInstance(1469770847, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt$lambda$1469770847$1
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
                ComposerKt.traceEventStart(1469770847, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$WebSearchSettingsKt.lambda$1469770847.<anonymous> (WebSearchSettings.kt:271)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-2032242672$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8518getLambda$2032242672$app_release() {
        return f319lambda$2032242672;
    }

    /* JADX INFO: renamed from: getLambda$-389894177$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8519getLambda$389894177$app_release() {
        return f320lambda$389894177;
    }

    /* JADX INFO: renamed from: getLambda$-804134291$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8520getLambda$804134291$app_release() {
        return f321lambda$804134291;
    }

    /* JADX INFO: renamed from: getLambda$-883017984$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8521getLambda$883017984$app_release() {
        return f322lambda$883017984;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1001369004$app_release() {
        return lambda$1001369004;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1469770847$app_release() {
        return lambda$1469770847;
    }
}
