package com.wangzan101.mika.settings.ui;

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

/* JADX INFO: compiled from: AdvancedSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AdvancedSectionKt {
    public static final ComposableSingletons$AdvancedSectionKt INSTANCE = new ComposableSingletons$AdvancedSectionKt();
    private static Function2<Composer, Integer, Unit> lambda$1175357087 = ComposableLambdaKt.composableLambdaInstance(1175357087, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$1175357087$1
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
                ComposerKt.traceEventStart(1175357087, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$1175357087.<anonymous> (AdvancedSection.kt:194)");
            }
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getCLEAR_TITLE(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1823097600 = ComposableLambdaKt.composableLambdaInstance(1823097600, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$1823097600$1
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
                ComposerKt.traceEventStart(1823097600, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$1823097600.<anonymous> (AdvancedSection.kt:196)");
            }
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getCLEAR(), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1813486817, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f242lambda$1813486817 = ComposableLambdaKt.composableLambdaInstance(-1813486817, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-1813486817$1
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
                ComposerKt.traceEventStart(-1813486817, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-1813486817.<anonymous> (AdvancedSection.kt:197)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-57666833, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f245lambda$57666833 = ComposableLambdaKt.composableLambdaInstance(-57666833, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-57666833$1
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
                ComposerKt.traceEventStart(-57666833, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-57666833.<anonymous> (AdvancedSection.kt:203)");
            }
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getCLEAR_ALL_TITLE(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-418126544, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f243lambda$418126544 = ComposableLambdaKt.composableLambdaInstance(-418126544, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-418126544$1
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
                ComposerKt.traceEventStart(-418126544, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-418126544.<anonymous> (AdvancedSection.kt:204)");
            }
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getCLEAR_ALL_BODY(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-765938642, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f246lambda$765938642 = ComposableLambdaKt.composableLambdaInstance(-765938642, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-765938642$1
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
                ComposerKt.traceEventStart(-765938642, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-765938642.<anonymous> (AdvancedSection.kt:205)");
            }
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getCLEAR(), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1126398353, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f239lambda$1126398353 = ComposableLambdaKt.composableLambdaInstance(-1126398353, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-1126398353$1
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
                ComposerKt.traceEventStart(-1126398353, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-1126398353.<anonymous> (AdvancedSection.kt:206)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-465690448, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f244lambda$465690448 = ComposableLambdaKt.composableLambdaInstance(-465690448, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-465690448$1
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
                ComposerKt.traceEventStart(-465690448, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-465690448.<anonymous> (AdvancedSection.kt:213)");
            }
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getRESET_TITLE(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-826150159, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f247lambda$826150159 = ComposableLambdaKt.composableLambdaInstance(-826150159, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-826150159$1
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
                ComposerKt.traceEventStart(-826150159, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-826150159.<anonymous> (AdvancedSection.kt:214)");
            }
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getRESET_BODY(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1173962257, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f240lambda$1173962257 = ComposableLambdaKt.composableLambdaInstance(-1173962257, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-1173962257$1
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
                ComposerKt.traceEventStart(-1173962257, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-1173962257.<anonymous> (AdvancedSection.kt:215)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.reset, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1534421968, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f241lambda$1534421968 = ComposableLambdaKt.composableLambdaInstance(-1534421968, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt$lambda$-1534421968$1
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
                ComposerKt.traceEventStart(-1534421968, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AdvancedSectionKt.lambda$-1534421968.<anonymous> (AdvancedSection.kt:216)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1126398353$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8438getLambda$1126398353$app_release() {
        return f239lambda$1126398353;
    }

    /* JADX INFO: renamed from: getLambda$-1173962257$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8439getLambda$1173962257$app_release() {
        return f240lambda$1173962257;
    }

    /* JADX INFO: renamed from: getLambda$-1534421968$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8440getLambda$1534421968$app_release() {
        return f241lambda$1534421968;
    }

    /* JADX INFO: renamed from: getLambda$-1813486817$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8441getLambda$1813486817$app_release() {
        return f242lambda$1813486817;
    }

    /* JADX INFO: renamed from: getLambda$-418126544$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8442getLambda$418126544$app_release() {
        return f243lambda$418126544;
    }

    /* JADX INFO: renamed from: getLambda$-465690448$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8443getLambda$465690448$app_release() {
        return f244lambda$465690448;
    }

    /* JADX INFO: renamed from: getLambda$-57666833$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8444getLambda$57666833$app_release() {
        return f245lambda$57666833;
    }

    /* JADX INFO: renamed from: getLambda$-765938642$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8445getLambda$765938642$app_release() {
        return f246lambda$765938642;
    }

    /* JADX INFO: renamed from: getLambda$-826150159$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8446getLambda$826150159$app_release() {
        return f247lambda$826150159;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1175357087$app_release() {
        return lambda$1175357087;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1823097600$app_release() {
        return lambda$1823097600;
    }
}
