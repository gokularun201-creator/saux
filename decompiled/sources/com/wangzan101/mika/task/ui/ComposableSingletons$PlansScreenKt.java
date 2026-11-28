package com.wangzan101.mika.task.ui;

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
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlansScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PlansScreenKt {
    public static final ComposableSingletons$PlansScreenKt INSTANCE = new ComposableSingletons$PlansScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$891627874 = ComposableLambdaKt.composableLambdaInstance(891627874, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt$lambda$891627874$1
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
                ComposerKt.traceEventStart(891627874, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt.lambda$891627874.<anonymous> (PlansScreen.kt:192)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.plans_delete_title, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1869921533, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f361lambda$1869921533 = ComposableLambdaKt.composableLambdaInstance(-1869921533, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt$lambda$-1869921533$1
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
                ComposerKt.traceEventStart(-1869921533, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt.lambda$-1869921533.<anonymous> (PlansScreen.kt:195)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.confirm_delete, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1108040222, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f358lambda$1108040222 = ComposableLambdaKt.composableLambdaInstance(-1108040222, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt$lambda$-1108040222$1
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
                ComposerKt.traceEventStart(-1108040222, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt.lambda$-1108040222.<anonymous> (PlansScreen.kt:196)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1225642242, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f359lambda$1225642242 = ComposableLambdaKt.composableLambdaInstance(-1225642242, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt$lambda$-1225642242$1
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
                ComposerKt.traceEventStart(-1225642242, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt.lambda$-1225642242.<anonymous> (PlansScreen.kt:205)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.plans_run_history, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1787599073, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f360lambda$1787599073 = ComposableLambdaKt.composableLambdaInstance(-1787599073, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt$lambda$-1787599073$1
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
                ComposerKt.traceEventStart(-1787599073, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlansScreenKt.lambda$-1787599073.<anonymous> (PlansScreen.kt:222)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.ok_got_it, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1108040222$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8927getLambda$1108040222$app_release() {
        return f358lambda$1108040222;
    }

    /* JADX INFO: renamed from: getLambda$-1225642242$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8928getLambda$1225642242$app_release() {
        return f359lambda$1225642242;
    }

    /* JADX INFO: renamed from: getLambda$-1787599073$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8929getLambda$1787599073$app_release() {
        return f360lambda$1787599073;
    }

    /* JADX INFO: renamed from: getLambda$-1869921533$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8930getLambda$1869921533$app_release() {
        return f361lambda$1869921533;
    }

    public final Function2<Composer, Integer, Unit> getLambda$891627874$app_release() {
        return lambda$891627874;
    }
}
