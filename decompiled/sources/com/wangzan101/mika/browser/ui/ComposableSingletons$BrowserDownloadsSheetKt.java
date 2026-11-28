package com.wangzan101.mika.browser.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserDownloadsSheetKt {
    public static final ComposableSingletons$BrowserDownloadsSheetKt INSTANCE = new ComposableSingletons$BrowserDownloadsSheetKt();

    /* JADX INFO: renamed from: lambda$-880657524, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f79lambda$880657524 = ComposableLambdaKt.composableLambdaInstance(-880657524, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserDownloadsSheetKt$lambda$-880657524$1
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
                ComposerKt.traceEventStart(-880657524, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserDownloadsSheetKt.lambda$-880657524.<anonymous> (BrowserDownloadsSheet.kt:120)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_download_delete_q, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1539603637, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f77lambda$1539603637 = ComposableLambdaKt.composableLambdaInstance(-1539603637, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserDownloadsSheetKt$lambda$-1539603637$1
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
                ComposerKt.traceEventStart(-1539603637, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserDownloadsSheetKt.lambda$-1539603637.<anonymous> (BrowserDownloadsSheet.kt:127)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_download_delete, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-532680948, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f78lambda$532680948 = ComposableLambdaKt.composableLambdaInstance(-532680948, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserDownloadsSheetKt$lambda$-532680948$1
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
                ComposerKt.traceEventStart(-532680948, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserDownloadsSheetKt.lambda$-532680948.<anonymous> (BrowserDownloadsSheet.kt:129)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1539603637$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6792getLambda$1539603637$app_release() {
        return f77lambda$1539603637;
    }

    /* JADX INFO: renamed from: getLambda$-532680948$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6793getLambda$532680948$app_release() {
        return f78lambda$532680948;
    }

    /* JADX INFO: renamed from: getLambda$-880657524$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6794getLambda$880657524$app_release() {
        return f79lambda$880657524;
    }
}
