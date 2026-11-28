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

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SettingsScreenKt {
    public static final ComposableSingletons$SettingsScreenKt INSTANCE = new ComposableSingletons$SettingsScreenKt();

    /* JADX INFO: renamed from: lambda$-1475619772, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f300lambda$1475619772 = ComposableLambdaKt.composableLambdaInstance(-1475619772, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1475619772$1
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
                ComposerKt.traceEventStart(-1475619772, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1475619772.<anonymous> (SettingsScreen.kt:424)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.ok_got_it, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$350341516 = ComposableLambdaKt.composableLambdaInstance(350341516, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$350341516$1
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
                ComposerKt.traceEventStart(350341516, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$350341516.<anonymous> (SettingsScreen.kt:427)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1062117934, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f296lambda$1062117934 = ComposableLambdaKt.composableLambdaInstance(-1062117934, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1062117934$1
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
                ComposerKt.traceEventStart(-1062117934, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1062117934.<anonymous> (SettingsScreen.kt:438)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.quit_confirm_action, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-857163948, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f307lambda$857163948 = ComposableLambdaKt.composableLambdaInstance(-857163948, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-857163948$1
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
                ComposerKt.traceEventStart(-857163948, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-857163948.<anonymous> (SettingsScreen.kt:441)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-926817383, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f308lambda$926817383 = ComposableLambdaKt.composableLambdaInstance(-926817383, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-926817383$1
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
                ComposerKt.traceEventStart(-926817383, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-926817383.<anonymous> (SettingsScreen.kt:434)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.quit_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-824340390, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f306lambda$824340390 = ComposableLambdaKt.composableLambdaInstance(-824340390, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-824340390$1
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
                ComposerKt.traceEventStart(-824340390, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-824340390.<anonymous> (SettingsScreen.kt:435)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.quit_confirm_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$630188532 = ComposableLambdaKt.composableLambdaInstance(630188532, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$630188532$1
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
                ComposerKt.traceEventStart(630188532, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$630188532.<anonymous> (SettingsScreen.kt:523)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1519152245 = ComposableLambdaKt.composableLambdaInstance(1519152245, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$1519152245$1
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
                ComposerKt.traceEventStart(1519152245, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$1519152245.<anonymous> (SettingsScreen.kt:524)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-997887625, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f309lambda$997887625 = ComposableLambdaKt.composableLambdaInstance(-997887625, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-997887625$1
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
                ComposerKt.traceEventStart(-997887625, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-997887625.<anonymous> (SettingsScreen.kt:529)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-803999720, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f305lambda$803999720 = ComposableLambdaKt.composableLambdaInstance(-803999720, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-803999720$1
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
                ComposerKt.traceEventStart(-803999720, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-803999720.<anonymous> (SettingsScreen.kt:531)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$859170588 = ComposableLambdaKt.composableLambdaInstance(859170588, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$859170588$1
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
                ComposerKt.traceEventStart(859170588, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$859170588.<anonymous> (SettingsScreen.kt:537)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1617978834, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f301lambda$1617978834 = ComposableLambdaKt.composableLambdaInstance(-1617978834, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1617978834$1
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
                ComposerKt.traceEventStart(-1617978834, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1617978834.<anonymous> (SettingsScreen.kt:570)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$152800933 = ComposableLambdaKt.composableLambdaInstance(152800933, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$152800933$1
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
                ComposerKt.traceEventStart(152800933, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$152800933.<anonymous> (SettingsScreen.kt:573)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1977708878, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f303lambda$1977708878 = ComposableLambdaKt.composableLambdaInstance(-1977708878, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1977708878$1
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
                ComposerKt.traceEventStart(-1977708878, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1977708878.<anonymous> (SettingsScreen.kt:591)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1088745165, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f297lambda$1088745165 = ComposableLambdaKt.composableLambdaInstance(-1088745165, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1088745165$1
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
                ComposerKt.traceEventStart(-1088745165, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1088745165.<anonymous> (SettingsScreen.kt:592)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-199781452, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f304lambda$199781452 = ComposableLambdaKt.composableLambdaInstance(-199781452, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-199781452$1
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
                ComposerKt.traceEventStart(-199781452, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-199781452.<anonymous> (SettingsScreen.kt:593)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1748726822, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f302lambda$1748726822 = ComposableLambdaKt.composableLambdaInstance(-1748726822, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1748726822$1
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
                ComposerKt.traceEventStart(-1748726822, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1748726822.<anonymous> (SettingsScreen.kt:598)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1163399769 = ComposableLambdaKt.composableLambdaInstance(1163399769, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$1163399769$1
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
                ComposerKt.traceEventStart(1163399769, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$1163399769.<anonymous> (SettingsScreen.kt:660)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1156535609 = ComposableLambdaKt.composableLambdaInstance(1156535609, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$1156535609$1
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
                ComposerKt.traceEventStart(1156535609, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$1156535609.<anonymous> (SettingsScreen.kt:666)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1150468723, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f298lambda$1150468723 = ComposableLambdaKt.composableLambdaInstance(-1150468723, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1150468723$1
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
                ComposerKt.traceEventStart(-1150468723, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1150468723.<anonymous> (SettingsScreen.kt:697)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$431883342 = ComposableLambdaKt.composableLambdaInstance(431883342, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$431883342$1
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
                ComposerKt.traceEventStart(431883342, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$431883342.<anonymous> (SettingsScreen.kt:703)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1368843536, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f299lambda$1368843536 = ComposableLambdaKt.composableLambdaInstance(-1368843536, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt$lambda$-1368843536$1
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
                ComposerKt.traceEventStart(-1368843536, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsScreenKt.lambda$-1368843536.<anonymous> (SettingsScreen.kt:712)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1062117934$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8495getLambda$1062117934$app_release() {
        return f296lambda$1062117934;
    }

    /* JADX INFO: renamed from: getLambda$-1088745165$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8496getLambda$1088745165$app_release() {
        return f297lambda$1088745165;
    }

    /* JADX INFO: renamed from: getLambda$-1150468723$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8497getLambda$1150468723$app_release() {
        return f298lambda$1150468723;
    }

    /* JADX INFO: renamed from: getLambda$-1368843536$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8498getLambda$1368843536$app_release() {
        return f299lambda$1368843536;
    }

    /* JADX INFO: renamed from: getLambda$-1475619772$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8499getLambda$1475619772$app_release() {
        return f300lambda$1475619772;
    }

    /* JADX INFO: renamed from: getLambda$-1617978834$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8500getLambda$1617978834$app_release() {
        return f301lambda$1617978834;
    }

    /* JADX INFO: renamed from: getLambda$-1748726822$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8501getLambda$1748726822$app_release() {
        return f302lambda$1748726822;
    }

    /* JADX INFO: renamed from: getLambda$-1977708878$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8502getLambda$1977708878$app_release() {
        return f303lambda$1977708878;
    }

    /* JADX INFO: renamed from: getLambda$-199781452$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8503getLambda$199781452$app_release() {
        return f304lambda$199781452;
    }

    /* JADX INFO: renamed from: getLambda$-803999720$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8504getLambda$803999720$app_release() {
        return f305lambda$803999720;
    }

    /* JADX INFO: renamed from: getLambda$-824340390$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8505getLambda$824340390$app_release() {
        return f306lambda$824340390;
    }

    /* JADX INFO: renamed from: getLambda$-857163948$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8506getLambda$857163948$app_release() {
        return f307lambda$857163948;
    }

    /* JADX INFO: renamed from: getLambda$-926817383$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8507getLambda$926817383$app_release() {
        return f308lambda$926817383;
    }

    /* JADX INFO: renamed from: getLambda$-997887625$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8508getLambda$997887625$app_release() {
        return f309lambda$997887625;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1156535609$app_release() {
        return lambda$1156535609;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1163399769$app_release() {
        return lambda$1163399769;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1519152245$app_release() {
        return lambda$1519152245;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$152800933$app_release() {
        return lambda$152800933;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$350341516$app_release() {
        return lambda$350341516;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$431883342$app_release() {
        return lambda$431883342;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$630188532$app_release() {
        return lambda$630188532;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$859170588$app_release() {
        return lambda$859170588;
    }
}
