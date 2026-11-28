package com.wangzan101.mika.plugin.ui;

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

/* JADX INFO: compiled from: PluginsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PluginsScreenKt {
    public static final ComposableSingletons$PluginsScreenKt INSTANCE = new ComposableSingletons$PluginsScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1890814400 = ComposableLambdaKt.composableLambdaInstance(1890814400, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$1890814400$1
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
                ComposerKt.traceEventStart(1890814400, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$1890814400.<anonymous> (PluginsScreen.kt:121)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.done, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1890998247, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f214lambda$1890998247 = ComposableLambdaKt.composableLambdaInstance(-1890998247, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$-1890998247$1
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
                ComposerKt.traceEventStart(-1890998247, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$-1890998247.<anonymous> (PluginsScreen.kt:119)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.plugins_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-275627145, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f215lambda$275627145 = ComposableLambdaKt.composableLambdaInstance(-275627145, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$-275627145$1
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
                ComposerKt.traceEventStart(-275627145, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$-275627145.<anonymous> (PluginsScreen.kt:138)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.done, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1652963646 = ComposableLambdaKt.composableLambdaInstance(1652963646, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$1652963646$1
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
                ComposerKt.traceEventStart(1652963646, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$1652963646.<anonymous> (PluginsScreen.kt:130)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.plugins_disclosure_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-691082612, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f216lambda$691082612 = ComposableLambdaKt.composableLambdaInstance(-691082612, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$-691082612$1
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
                ComposerKt.traceEventStart(-691082612, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$-691082612.<anonymous> (PluginsScreen.kt:213)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.plugins_uninstall, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1302351670, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f213lambda$1302351670 = ComposableLambdaKt.composableLambdaInstance(-1302351670, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$-1302351670$1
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
                ComposerKt.traceEventStart(-1302351670, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$-1302351670.<anonymous> (PluginsScreen.kt:215)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1742029797 = ComposableLambdaKt.composableLambdaInstance(1742029797, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$1742029797$1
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
                ComposerKt.traceEventStart(1742029797, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$1742029797.<anonymous> (PluginsScreen.kt:204)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.plugins_uninstall, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1436395268 = ComposableLambdaKt.composableLambdaInstance(1436395268, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$1436395268$1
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
                ComposerKt.traceEventStart(1436395268, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$1436395268.<anonymous> (PluginsScreen.kt:205)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.plugins_uninstall_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$121747011 = ComposableLambdaKt.composableLambdaInstance(121747011, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$121747011$1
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
                ComposerKt.traceEventStart(121747011, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$121747011.<anonymous> (PluginsScreen.kt:227)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.done, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1880563036 = ComposableLambdaKt.composableLambdaInstance(1880563036, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt$lambda$1880563036$1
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
                ComposerKt.traceEventStart(1880563036, i, -1, "com.wangzan101.mika.plugin.ui.ComposableSingletons$PluginsScreenKt.lambda$1880563036.<anonymous> (PluginsScreen.kt:225)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.plugins_rules, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1302351670$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8176getLambda$1302351670$app_release() {
        return f213lambda$1302351670;
    }

    /* JADX INFO: renamed from: getLambda$-1890998247$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8177getLambda$1890998247$app_release() {
        return f214lambda$1890998247;
    }

    /* JADX INFO: renamed from: getLambda$-275627145$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8178getLambda$275627145$app_release() {
        return f215lambda$275627145;
    }

    /* JADX INFO: renamed from: getLambda$-691082612$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8179getLambda$691082612$app_release() {
        return f216lambda$691082612;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$121747011$app_release() {
        return lambda$121747011;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1436395268$app_release() {
        return lambda$1436395268;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1652963646$app_release() {
        return lambda$1652963646;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1742029797$app_release() {
        return lambda$1742029797;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1880563036$app_release() {
        return lambda$1880563036;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1890814400$app_release() {
        return lambda$1890814400;
    }
}
