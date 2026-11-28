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

/* JADX INFO: compiled from: BrowserPageParts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserPagePartsKt {
    public static final ComposableSingletons$BrowserPagePartsKt INSTANCE = new ComposableSingletons$BrowserPagePartsKt();

    /* JADX INFO: renamed from: lambda$-999648767, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f81lambda$999648767 = ComposableLambdaKt.composableLambdaInstance(-999648767, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt$lambda$-999648767$1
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
                ComposerKt.traceEventStart(-999648767, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt.lambda$-999648767.<anonymous> (BrowserPageParts.kt:448)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_bookmark_rename, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1101723863 = ComposableLambdaKt.composableLambdaInstance(1101723863, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt$lambda$1101723863$1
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
                ComposerKt.traceEventStart(1101723863, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt.lambda$1101723863.<anonymous> (BrowserPageParts.kt:450)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_bookmark_name, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1492772574, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f80lambda$1492772574 = ComposableLambdaKt.composableLambdaInstance(-1492772574, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt$lambda$-1492772574$1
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
                ComposerKt.traceEventStart(-1492772574, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt.lambda$-1492772574.<anonymous> (BrowserPageParts.kt:453)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.save, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$860016257 = ComposableLambdaKt.composableLambdaInstance(860016257, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt$lambda$860016257$1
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
                ComposerKt.traceEventStart(860016257, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserPagePartsKt.lambda$860016257.<anonymous> (BrowserPageParts.kt:455)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1492772574$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6795getLambda$1492772574$app_release() {
        return f80lambda$1492772574;
    }

    /* JADX INFO: renamed from: getLambda$-999648767$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6796getLambda$999648767$app_release() {
        return f81lambda$999648767;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1101723863$app_release() {
        return lambda$1101723863;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$860016257$app_release() {
        return lambda$860016257;
    }
}
