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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserScreenKt {
    public static final ComposableSingletons$BrowserScreenKt INSTANCE = new ComposableSingletons$BrowserScreenKt();

    /* JADX INFO: renamed from: lambda$-1662154676, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f86lambda$1662154676 = ComposableLambdaKt.composableLambdaInstance(-1662154676, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserScreenKt$lambda$-1662154676$1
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
                ComposerKt.traceEventStart(-1662154676, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserScreenKt.lambda$-1662154676.<anonymous> (BrowserScreen.kt:443)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_permission_allow, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1627330739, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f84lambda$1627330739 = ComposableLambdaKt.composableLambdaInstance(-1627330739, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserScreenKt$lambda$-1627330739$1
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
                ComposerKt.traceEventStart(-1627330739, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserScreenKt.lambda$-1627330739.<anonymous> (BrowserScreen.kt:444)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_permission_block, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1651976539, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f85lambda$1651976539 = ComposableLambdaKt.composableLambdaInstance(-1651976539, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserScreenKt$lambda$-1651976539$1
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
                ComposerKt.traceEventStart(-1651976539, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserScreenKt.lambda$-1651976539.<anonymous> (BrowserScreen.kt:486)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1627330739$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6799getLambda$1627330739$app_release() {
        return f84lambda$1627330739;
    }

    /* JADX INFO: renamed from: getLambda$-1651976539$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6800getLambda$1651976539$app_release() {
        return f85lambda$1651976539;
    }

    /* JADX INFO: renamed from: getLambda$-1662154676$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6801getLambda$1662154676$app_release() {
        return f86lambda$1662154676;
    }
}
