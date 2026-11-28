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
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonaScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PersonaScreenKt {
    public static final ComposableSingletons$PersonaScreenKt INSTANCE = new ComposableSingletons$PersonaScreenKt();

    /* JADX INFO: renamed from: lambda$-1235456127, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f274lambda$1235456127 = ComposableLambdaKt.composableLambdaInstance(-1235456127, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$-1235456127$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1235456127, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$-1235456127.<anonymous> (PersonaScreen.kt:182)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1360892715, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f275lambda$1360892715 = ComposableLambdaKt.composableLambdaInstance(-1360892715, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$-1360892715$1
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
                ComposerKt.traceEventStart(-1360892715, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$-1360892715.<anonymous> (PersonaScreen.kt:201)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2058289569, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f277lambda$2058289569 = ComposableLambdaKt.composableLambdaInstance(-2058289569, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$-2058289569$1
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
                ComposerKt.traceEventStart(-2058289569, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$-2058289569.<anonymous> (PersonaScreen.kt:208)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_discard_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$540654368 = ComposableLambdaKt.composableLambdaInstance(540654368, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$540654368$1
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
                ComposerKt.traceEventStart(540654368, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$540654368.<anonymous> (PersonaScreen.kt:209)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_discard_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1320825311 = ComposableLambdaKt.composableLambdaInstance(1320825311, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$1320825311$1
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
                ComposerKt.traceEventStart(1320825311, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$1320825311.<anonymous> (PersonaScreen.kt:215)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_keep_editing, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1861862456 = ComposableLambdaKt.composableLambdaInstance(1861862456, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$1861862456$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1861862456, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$1861862456.<anonymous> (PersonaScreen.kt:277)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$324333276 = ComposableLambdaKt.composableLambdaInstance(324333276, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$324333276$1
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
                ComposerKt.traceEventStart(324333276, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$324333276.<anonymous> (PersonaScreen.kt:325)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_delete_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-808820962, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f279lambda$808820962 = ComposableLambdaKt.composableLambdaInstance(-808820962, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$-808820962$1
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
                ComposerKt.traceEventStart(-808820962, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$-808820962.<anonymous> (PersonaScreen.kt:328)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.confirm_delete, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1791814339, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f276lambda$1791814339 = ComposableLambdaKt.composableLambdaInstance(-1791814339, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$-1791814339$1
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
                ComposerKt.traceEventStart(-1791814339, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$-1791814339.<anonymous> (PersonaScreen.kt:331)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2128633319, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f278lambda$2128633319 = ComposableLambdaKt.composableLambdaInstance(-2128633319, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$-2128633319$1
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
                ComposerKt.traceEventStart(-2128633319, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$-2128633319.<anonymous> (PersonaScreen.kt:355)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$869517531 = ComposableLambdaKt.composableLambdaInstance(869517531, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$869517531$1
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
                ComposerKt.traceEventStart(869517531, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$869517531.<anonymous> (PersonaScreen.kt:364)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1069021766, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f273lambda$1069021766 = ComposableLambdaKt.composableLambdaInstance(-1069021766, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt$lambda$-1069021766$1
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
                ComposerKt.traceEventStart(-1069021766, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PersonaScreenKt.lambda$-1069021766.<anonymous> (PersonaScreen.kt:367)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1069021766$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8472getLambda$1069021766$app_release() {
        return f273lambda$1069021766;
    }

    /* JADX INFO: renamed from: getLambda$-1235456127$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8473getLambda$1235456127$app_release() {
        return f274lambda$1235456127;
    }

    /* JADX INFO: renamed from: getLambda$-1360892715$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8474getLambda$1360892715$app_release() {
        return f275lambda$1360892715;
    }

    /* JADX INFO: renamed from: getLambda$-1791814339$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8475getLambda$1791814339$app_release() {
        return f276lambda$1791814339;
    }

    /* JADX INFO: renamed from: getLambda$-2058289569$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8476getLambda$2058289569$app_release() {
        return f277lambda$2058289569;
    }

    /* JADX INFO: renamed from: getLambda$-2128633319$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8477getLambda$2128633319$app_release() {
        return f278lambda$2128633319;
    }

    /* JADX INFO: renamed from: getLambda$-808820962$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8478getLambda$808820962$app_release() {
        return f279lambda$808820962;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1320825311$app_release() {
        return lambda$1320825311;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1861862456$app_release() {
        return lambda$1861862456;
    }

    public final Function2<Composer, Integer, Unit> getLambda$324333276$app_release() {
        return lambda$324333276;
    }

    public final Function2<Composer, Integer, Unit> getLambda$540654368$app_release() {
        return lambda$540654368;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$869517531$app_release() {
        return lambda$869517531;
    }
}
