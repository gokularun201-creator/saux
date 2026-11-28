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

/* JADX INFO: compiled from: BrowserPowerSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserPowerSheetsKt {
    public static final ComposableSingletons$BrowserPowerSheetsKt INSTANCE = new ComposableSingletons$BrowserPowerSheetsKt();

    /* JADX INFO: renamed from: lambda$-584114219, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f83lambda$584114219 = ComposableLambdaKt.composableLambdaInstance(-584114219, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt$lambda$-584114219$1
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
                ComposerKt.traceEventStart(-584114219, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt.lambda$-584114219.<anonymous> (BrowserPowerSheets.kt:213)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_clear_history_q, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$370870100 = ComposableLambdaKt.composableLambdaInstance(370870100, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt$lambda$370870100$1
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
                ComposerKt.traceEventStart(370870100, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt.lambda$370870100.<anonymous> (BrowserPowerSheets.kt:215)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.clear, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1072804693 = ComposableLambdaKt.composableLambdaInstance(1072804693, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt$lambda$1072804693$1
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
                ComposerKt.traceEventStart(1072804693, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt.lambda$1072804693.<anonymous> (BrowserPowerSheets.kt:217)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$824691983 = ComposableLambdaKt.composableLambdaInstance(824691983, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt$lambda$824691983$1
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
                ComposerKt.traceEventStart(824691983, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt.lambda$824691983.<anonymous> (BrowserPowerSheets.kt:248)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-57196424, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f82lambda$57196424 = ComposableLambdaKt.composableLambdaInstance(-57196424, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt$lambda$-57196424$1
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
                ComposerKt.traceEventStart(-57196424, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPowerSheetsKt.lambda$-57196424.<anonymous> (BrowserPowerSheets.kt:253)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.clear, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-57196424$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6797getLambda$57196424$app_release() {
        return f82lambda$57196424;
    }

    /* JADX INFO: renamed from: getLambda$-584114219$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6798getLambda$584114219$app_release() {
        return f83lambda$584114219;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1072804693$app_release() {
        return lambda$1072804693;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$370870100$app_release() {
        return lambda$370870100;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$824691983$app_release() {
        return lambda$824691983;
    }
}
