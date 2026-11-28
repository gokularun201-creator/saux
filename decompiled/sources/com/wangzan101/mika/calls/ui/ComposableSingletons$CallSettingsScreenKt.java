package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.IconKt;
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
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CallSettingsScreenKt {
    public static final ComposableSingletons$CallSettingsScreenKt INSTANCE = new ComposableSingletons$CallSettingsScreenKt();

    /* JADX INFO: renamed from: lambda$-1836403261, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f127lambda$1836403261 = ComposableLambdaKt.composableLambdaInstance(-1836403261, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-1836403261$1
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
                ComposerKt.traceEventStart(-1836403261, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-1836403261.<anonymous> (CallSettingsScreen.kt:374)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_task_replace_action, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1853690811, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f128lambda$1853690811 = ComposableLambdaKt.composableLambdaInstance(-1853690811, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-1853690811$1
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
                ComposerKt.traceEventStart(-1853690811, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-1853690811.<anonymous> (CallSettingsScreen.kt:377)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1486061834 = ComposableLambdaKt.composableLambdaInstance(1486061834, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$1486061834$1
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
                ComposerKt.traceEventStart(1486061834, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$1486061834.<anonymous> (CallSettingsScreen.kt:370)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_task_replace_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-670065589, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f130lambda$670065589 = ComposableLambdaKt.composableLambdaInstance(-670065589, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-670065589$1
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
                ComposerKt.traceEventStart(-670065589, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-670065589.<anonymous> (CallSettingsScreen.kt:371)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_task_replace_note, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1978083009, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f129lambda$1978083009 = ComposableLambdaKt.composableLambdaInstance(-1978083009, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-1978083009$1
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
                ComposerKt.traceEventStart(-1978083009, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-1978083009.<anonymous> (CallSettingsScreen.kt:459)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_collapse, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1846299014 = ComposableLambdaKt.composableLambdaInstance(1846299014, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$1846299014$1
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
                ComposerKt.traceEventStart(1846299014, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$1846299014.<anonymous> (CallSettingsScreen.kt:449)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_brief, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1695269054, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f125lambda$1695269054 = ComposableLambdaKt.composableLambdaInstance(-1695269054, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-1695269054$1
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
                ComposerKt.traceEventStart(-1695269054, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-1695269054.<anonymous> (CallSettingsScreen.kt:501)");
            }
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getMessage(), StringResources_androidKt.stringResource(R.string.calls_live_transcript, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getAccent(), composer, 6, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1756531356, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f126lambda$1756531356 = ComposableLambdaKt.composableLambdaInstance(-1756531356, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-1756531356$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1756531356, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-1756531356.<anonymous> (CallSettingsScreen.kt:535)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_auto_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 130558);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-148555698, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f123lambda$148555698 = ComposableLambdaKt.composableLambdaInstance(-148555698, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-148555698$1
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
                ComposerKt.traceEventStart(-148555698, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-148555698.<anonymous> (CallSettingsScreen.kt:546)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-86036126, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f132lambda$86036126 = ComposableLambdaKt.composableLambdaInstance(-86036126, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-86036126$1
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
                ComposerKt.traceEventStart(-86036126, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-86036126.<anonymous> (CallSettingsScreen.kt:647)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1166085402 = ComposableLambdaKt.composableLambdaInstance(1166085402, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$1166085402$1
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
                ComposerKt.traceEventStart(1166085402, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$1166085402.<anonymous> (CallSettingsScreen.kt:861)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1592639900 = ComposableLambdaKt.composableLambdaInstance(1592639900, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$1592639900$1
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
                ComposerKt.traceEventStart(1592639900, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$1592639900.<anonymous> (CallSettingsScreen.kt:863)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$13963617 = ComposableLambdaKt.composableLambdaInstance(13963617, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$13963617$1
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
                ComposerKt.traceEventStart(13963617, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$13963617.<anonymous> (CallSettingsScreen.kt:836)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_profile, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-777121886, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f131lambda$777121886 = ComposableLambdaKt.composableLambdaInstance(-777121886, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-777121886$1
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
                ComposerKt.traceEventStart(-777121886, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-777121886.<anonymous> (CallSettingsScreen.kt:841)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_greeting, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1609642927 = ComposableLambdaKt.composableLambdaInstance(1609642927, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$1609642927$1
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
                ComposerKt.traceEventStart(1609642927, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$1609642927.<anonymous> (CallSettingsScreen.kt:842)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_greeting_hint, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1582333351, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f124lambda$1582333351 = ComposableLambdaKt.composableLambdaInstance(-1582333351, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-1582333351$1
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
                ComposerKt.traceEventStart(-1582333351, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-1582333351.<anonymous> (CallSettingsScreen.kt:844)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_instructions, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-110054758, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f122lambda$110054758 = ComposableLambdaKt.composableLambdaInstance(-110054758, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt$lambda$-110054758$1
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
                ComposerKt.traceEventStart(-110054758, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallSettingsScreenKt.lambda$-110054758.<anonymous> (CallSettingsScreen.kt:846)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_duration, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-110054758$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6982getLambda$110054758$app_release() {
        return f122lambda$110054758;
    }

    /* JADX INFO: renamed from: getLambda$-148555698$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6983getLambda$148555698$app_release() {
        return f123lambda$148555698;
    }

    /* JADX INFO: renamed from: getLambda$-1582333351$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6984getLambda$1582333351$app_release() {
        return f124lambda$1582333351;
    }

    /* JADX INFO: renamed from: getLambda$-1695269054$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6985getLambda$1695269054$app_release() {
        return f125lambda$1695269054;
    }

    /* JADX INFO: renamed from: getLambda$-1756531356$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6986getLambda$1756531356$app_release() {
        return f126lambda$1756531356;
    }

    /* JADX INFO: renamed from: getLambda$-1836403261$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6987getLambda$1836403261$app_release() {
        return f127lambda$1836403261;
    }

    /* JADX INFO: renamed from: getLambda$-1853690811$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6988getLambda$1853690811$app_release() {
        return f128lambda$1853690811;
    }

    /* JADX INFO: renamed from: getLambda$-1978083009$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6989getLambda$1978083009$app_release() {
        return f129lambda$1978083009;
    }

    /* JADX INFO: renamed from: getLambda$-670065589$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6990getLambda$670065589$app_release() {
        return f130lambda$670065589;
    }

    /* JADX INFO: renamed from: getLambda$-777121886$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6991getLambda$777121886$app_release() {
        return f131lambda$777121886;
    }

    /* JADX INFO: renamed from: getLambda$-86036126$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6992getLambda$86036126$app_release() {
        return f132lambda$86036126;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1166085402$app_release() {
        return lambda$1166085402;
    }

    public final Function2<Composer, Integer, Unit> getLambda$13963617$app_release() {
        return lambda$13963617;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1486061834$app_release() {
        return lambda$1486061834;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1592639900$app_release() {
        return lambda$1592639900;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1609642927$app_release() {
        return lambda$1609642927;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1846299014$app_release() {
        return lambda$1846299014;
    }
}
