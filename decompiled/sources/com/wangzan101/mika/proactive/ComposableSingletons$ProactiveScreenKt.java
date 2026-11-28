package com.wangzan101.mika.proactive;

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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ProactiveScreenKt {
    public static final ComposableSingletons$ProactiveScreenKt INSTANCE = new ComposableSingletons$ProactiveScreenKt();

    /* JADX INFO: renamed from: lambda$-1373596796, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f231lambda$1373596796 = ComposableLambdaKt.composableLambdaInstance(-1373596796, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-1373596796$1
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
                ComposerKt.traceEventStart(-1373596796, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-1373596796.<anonymous> (ProactiveScreen.kt:184)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_open_access, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1215240898 = ComposableLambdaKt.composableLambdaInstance(1215240898, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$1215240898$1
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
                ComposerKt.traceEventStart(1215240898, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$1215240898.<anonymous> (ProactiveScreen.kt:203)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_triage_reconfirm_action, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$97835278 = ComposableLambdaKt.composableLambdaInstance(97835278, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$97835278$1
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
                ComposerKt.traceEventStart(97835278, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$97835278.<anonymous> (ProactiveScreen.kt:222)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1992169164 = ComposableLambdaKt.composableLambdaInstance(1992169164, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$1992169164$1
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
                ComposerKt.traceEventStart(1992169164, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$1992169164.<anonymous> (ProactiveScreen.kt:280)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1355631189, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f230lambda$1355631189 = ComposableLambdaKt.composableLambdaInstance(-1355631189, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-1355631189$1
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
                ComposerKt.traceEventStart(-1355631189, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-1355631189.<anonymous> (ProactiveScreen.kt:293)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$784347027 = ComposableLambdaKt.composableLambdaInstance(784347027, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$784347027$1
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
                ComposerKt.traceEventStart(784347027, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$784347027.<anonymous> (ProactiveScreen.kt:310)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_triage_consent_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1698158574, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f233lambda$1698158574 = ComposableLambdaKt.composableLambdaInstance(-1698158574, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-1698158574$1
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
                ComposerKt.traceEventStart(-1698158574, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-1698158574.<anonymous> (ProactiveScreen.kt:317)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_triage_reconfirm_action, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$494355219 = ComposableLambdaKt.composableLambdaInstance(494355219, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$494355219$1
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
                ComposerKt.traceEventStart(494355219, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$494355219.<anonymous> (ProactiveScreen.kt:319)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-959964765, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f238lambda$959964765 = ComposableLambdaKt.composableLambdaInstance(-959964765, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-959964765$1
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
                ComposerKt.traceEventStart(-959964765, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-959964765.<anonymous> (ProactiveScreen.kt:342)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_helper_grant, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$162314434 = ComposableLambdaKt.composableLambdaInstance(162314434, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$162314434$1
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
                ComposerKt.traceEventStart(162314434, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$162314434.<anonymous> (ProactiveScreen.kt:343)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_helper_grant_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1746282748, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f234lambda$1746282748 = ComposableLambdaKt.composableLambdaInstance(-1746282748, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-1746282748$1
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
                ComposerKt.traceEventStart(-1746282748, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-1746282748.<anonymous> (ProactiveScreen.kt:359)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_helper_grant_confirm, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-624003549, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f236lambda$624003549 = ComposableLambdaKt.composableLambdaInstance(-624003549, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-624003549$1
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
                ComposerKt.traceEventStart(-624003549, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-624003549.<anonymous> (ProactiveScreen.kt:361)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1107688143 = ComposableLambdaKt.composableLambdaInstance(1107688143, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$1107688143$1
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
                ComposerKt.traceEventStart(1107688143, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$1107688143.<anonymous> (ProactiveScreen.kt:387)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1769452222, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f235lambda$1769452222 = ComposableLambdaKt.composableLambdaInstance(-1769452222, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-1769452222$1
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
                ComposerKt.traceEventStart(-1769452222, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-1769452222.<anonymous> (ProactiveScreen.kt:393)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_level, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1739197091 = ComposableLambdaKt.composableLambdaInstance(1739197091, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$1739197091$1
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
                ComposerKt.traceEventStart(1739197091, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$1739197091.<anonymous> (ProactiveScreen.kt:406)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1716027617 = ComposableLambdaKt.composableLambdaInstance(1716027617, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$1716027617$1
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
                ComposerKt.traceEventStart(1716027617, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$1716027617.<anonymous> (ProactiveScreen.kt:412)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_digest_switch, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1456660480, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f232lambda$1456660480 = ComposableLambdaKt.composableLambdaInstance(-1456660480, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-1456660480$1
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
                ComposerKt.traceEventStart(-1456660480, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-1456660480.<anonymous> (ProactiveScreen.kt:413)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_digest_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$929709634 = ComposableLambdaKt.composableLambdaInstance(929709634, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$929709634$1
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
                ComposerKt.traceEventStart(929709634, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$929709634.<anonymous> (ProactiveScreen.kt:418)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_on_confirm, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2051988833 = ComposableLambdaKt.composableLambdaInstance(2051988833, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$2051988833$1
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
                ComposerKt.traceEventStart(2051988833, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$2051988833.<anonymous> (ProactiveScreen.kt:420)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$906540160 = ComposableLambdaKt.composableLambdaInstance(906540160, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$906540160$1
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
                ComposerKt.traceEventStart(906540160, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$906540160.<anonymous> (ProactiveScreen.kt:426)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2028819359 = ComposableLambdaKt.composableLambdaInstance(2028819359, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$2028819359$1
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
                ComposerKt.traceEventStart(2028819359, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$2028819359.<anonymous> (ProactiveScreen.kt:427)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_on_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$120222177 = ComposableLambdaKt.composableLambdaInstance(120222177, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$120222177$1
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
                ComposerKt.traceEventStart(120222177, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$120222177.<anonymous> (ProactiveScreen.kt:432)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_on_confirm, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1242501376 = ComposableLambdaKt.composableLambdaInstance(1242501376, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$1242501376$1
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
                ComposerKt.traceEventStart(1242501376, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$1242501376.<anonymous> (ProactiveScreen.kt:434)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$97052703 = ComposableLambdaKt.composableLambdaInstance(97052703, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$97052703$1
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
                ComposerKt.traceEventStart(97052703, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$97052703.<anonymous> (ProactiveScreen.kt:441)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_off_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1219331902 = ComposableLambdaKt.composableLambdaInstance(1219331902, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$1219331902$1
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
                ComposerKt.traceEventStart(1219331902, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$1219331902.<anonymous> (ProactiveScreen.kt:442)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_off_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-689265280, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f237lambda$689265280 = ComposableLambdaKt.composableLambdaInstance(-689265280, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$-689265280$1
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
                ComposerKt.traceEventStart(-689265280, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$-689265280.<anonymous> (ProactiveScreen.kt:447)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$433013919 = ComposableLambdaKt.composableLambdaInstance(433013919, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt$lambda$433013919$1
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
                ComposerKt.traceEventStart(433013919, i, -1, "com.wangzan101.mika.proactive.ComposableSingletons$ProactiveScreenKt.lambda$433013919.<anonymous> (ProactiveScreen.kt:453)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_keep, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1355631189$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8205getLambda$1355631189$app_release() {
        return f230lambda$1355631189;
    }

    /* JADX INFO: renamed from: getLambda$-1373596796$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8206getLambda$1373596796$app_release() {
        return f231lambda$1373596796;
    }

    /* JADX INFO: renamed from: getLambda$-1456660480$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8207getLambda$1456660480$app_release() {
        return f232lambda$1456660480;
    }

    /* JADX INFO: renamed from: getLambda$-1698158574$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8208getLambda$1698158574$app_release() {
        return f233lambda$1698158574;
    }

    /* JADX INFO: renamed from: getLambda$-1746282748$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8209getLambda$1746282748$app_release() {
        return f234lambda$1746282748;
    }

    /* JADX INFO: renamed from: getLambda$-1769452222$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8210getLambda$1769452222$app_release() {
        return f235lambda$1769452222;
    }

    /* JADX INFO: renamed from: getLambda$-624003549$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8211getLambda$624003549$app_release() {
        return f236lambda$624003549;
    }

    /* JADX INFO: renamed from: getLambda$-689265280$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8212getLambda$689265280$app_release() {
        return f237lambda$689265280;
    }

    /* JADX INFO: renamed from: getLambda$-959964765$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8213getLambda$959964765$app_release() {
        return f238lambda$959964765;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1107688143$app_release() {
        return lambda$1107688143;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$120222177$app_release() {
        return lambda$120222177;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1215240898$app_release() {
        return lambda$1215240898;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1219331902$app_release() {
        return lambda$1219331902;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1242501376$app_release() {
        return lambda$1242501376;
    }

    public final Function2<Composer, Integer, Unit> getLambda$162314434$app_release() {
        return lambda$162314434;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1716027617$app_release() {
        return lambda$1716027617;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1739197091$app_release() {
        return lambda$1739197091;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1992169164$app_release() {
        return lambda$1992169164;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2028819359$app_release() {
        return lambda$2028819359;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2051988833$app_release() {
        return lambda$2051988833;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$433013919$app_release() {
        return lambda$433013919;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$494355219$app_release() {
        return lambda$494355219;
    }

    public final Function2<Composer, Integer, Unit> getLambda$784347027$app_release() {
        return lambda$784347027;
    }

    public final Function2<Composer, Integer, Unit> getLambda$906540160$app_release() {
        return lambda$906540160;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$929709634$app_release() {
        return lambda$929709634;
    }

    public final Function2<Composer, Integer, Unit> getLambda$97052703$app_release() {
        return lambda$97052703;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$97835278$app_release() {
        return lambda$97835278;
    }
}
