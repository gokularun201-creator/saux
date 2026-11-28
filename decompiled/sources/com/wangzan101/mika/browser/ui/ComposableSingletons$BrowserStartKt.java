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

/* JADX INFO: compiled from: BrowserStart.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserStartKt {
    public static final ComposableSingletons$BrowserStartKt INSTANCE = new ComposableSingletons$BrowserStartKt();
    private static Function2<Composer, Integer, Unit> lambda$1954011537 = ComposableLambdaKt.composableLambdaInstance(1954011537, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$1954011537$1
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
                ComposerKt.traceEventStart(1954011537, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$1954011537.<anonymous> (BrowserStart.kt:277)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_engine_choose, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1104882043, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f87lambda$1104882043 = ComposableLambdaKt.composableLambdaInstance(-1104882043, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$-1104882043$1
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
                ComposerKt.traceEventStart(-1104882043, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$-1104882043.<anonymous> (BrowserStart.kt:297)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_engine_custom_add, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$4806800 = ComposableLambdaKt.composableLambdaInstance(4806800, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$4806800$1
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
                ComposerKt.traceEventStart(4806800, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$4806800.<anonymous> (BrowserStart.kt:301)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.done, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-128211176, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f89lambda$128211176 = ComposableLambdaKt.composableLambdaInstance(-128211176, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$-128211176$1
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
                ComposerKt.traceEventStart(-128211176, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$-128211176.<anonymous> (BrowserStart.kt:314)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_engine_custom_add, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1246860424, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f88lambda$1246860424 = ComposableLambdaKt.composableLambdaInstance(-1246860424, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$-1246860424$1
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
                ComposerKt.traceEventStart(-1246860424, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$-1246860424.<anonymous> (BrowserStart.kt:319)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_engine_custom_name, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$84436399 = ComposableLambdaKt.composableLambdaInstance(84436399, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$84436399$1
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
                ComposerKt.traceEventStart(84436399, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$84436399.<anonymous> (BrowserStart.kt:323)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_engine_custom_url, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-984860265, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f91lambda$984860265 = ComposableLambdaKt.composableLambdaInstance(-984860265, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$-984860265$1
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
                ComposerKt.traceEventStart(-984860265, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$-984860265.<anonymous> (BrowserStart.kt:337)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.add, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1406646936 = ComposableLambdaKt.composableLambdaInstance(1406646936, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$1406646936$1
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
                ComposerKt.traceEventStart(1406646936, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$1406646936.<anonymous> (BrowserStart.kt:339)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-950857072, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f90lambda$950857072 = ComposableLambdaKt.composableLambdaInstance(-950857072, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt$lambda$-950857072$1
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
                ComposerKt.traceEventStart(-950857072, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$BrowserStartKt.lambda$-950857072.<anonymous> (BrowserStart.kt:527)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1104882043$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6802getLambda$1104882043$app_release() {
        return f87lambda$1104882043;
    }

    /* JADX INFO: renamed from: getLambda$-1246860424$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6803getLambda$1246860424$app_release() {
        return f88lambda$1246860424;
    }

    /* JADX INFO: renamed from: getLambda$-128211176$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6804getLambda$128211176$app_release() {
        return f89lambda$128211176;
    }

    /* JADX INFO: renamed from: getLambda$-950857072$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6805getLambda$950857072$app_release() {
        return f90lambda$950857072;
    }

    /* JADX INFO: renamed from: getLambda$-984860265$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6806getLambda$984860265$app_release() {
        return f91lambda$984860265;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1406646936$app_release() {
        return lambda$1406646936;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1954011537$app_release() {
        return lambda$1954011537;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$4806800$app_release() {
        return lambda$4806800;
    }

    public final Function2<Composer, Integer, Unit> getLambda$84436399$app_release() {
        return lambda$84436399;
    }
}
