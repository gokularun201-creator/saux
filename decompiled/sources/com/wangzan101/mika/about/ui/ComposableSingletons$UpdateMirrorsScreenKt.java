package com.wangzan101.mika.about.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.unit.Dp;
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

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UpdateMirrorsScreenKt {
    public static final ComposableSingletons$UpdateMirrorsScreenKt INSTANCE = new ComposableSingletons$UpdateMirrorsScreenKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$1246667915 = ComposableLambdaKt.composableLambdaInstance(1246667915, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$1246667915$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1246667915, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$1246667915.<anonymous> (UpdateMirrorsScreen.kt:73)");
            }
            ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(SizeKt.m728size3ABfNKs(PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), Dp.m6302constructorimpl(24)), MikaTheme.INSTANCE.getColors(composer, 6).getAccent(), 0.0f, 0L, 0, composer, 6, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$53440414 = ComposableLambdaKt.composableLambdaInstance(53440414, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$53440414$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(53440414, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$53440414.<anonymous> (UpdateMirrorsScreen.kt:157)");
            }
            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.about_mirrors_official, composer, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16372);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1130897031, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f67lambda$1130897031 = ComposableLambdaKt.composableLambdaInstance(-1130897031, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$-1130897031$1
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
                ComposerKt.traceEventStart(-1130897031, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$-1130897031.<anonymous> (UpdateMirrorsScreen.kt:180)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_delete_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$979794328 = ComposableLambdaKt.composableLambdaInstance(979794328, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$979794328$1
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
                ComposerKt.traceEventStart(979794328, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$979794328.<anonymous> (UpdateMirrorsScreen.kt:181)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_delete_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1983437350, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f68lambda$1983437350 = ComposableLambdaKt.composableLambdaInstance(-1983437350, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$-1983437350$1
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
                ComposerKt.traceEventStart(-1983437350, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$-1983437350.<anonymous> (UpdateMirrorsScreen.kt:188)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$127254009 = ComposableLambdaKt.composableLambdaInstance(127254009, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$127254009$1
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
                ComposerKt.traceEventStart(127254009, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$127254009.<anonymous> (UpdateMirrorsScreen.kt:190)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-274268187, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f71lambda$274268187 = ComposableLambdaKt.composableLambdaInstance(-274268187, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$-274268187$1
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
                ComposerKt.traceEventStart(-274268187, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$-274268187.<anonymous> (UpdateMirrorsScreen.kt:196)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_reset_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$691294630 = ComposableLambdaKt.composableLambdaInstance(691294630, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$691294630$1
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
                ComposerKt.traceEventStart(691294630, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$691294630.<anonymous> (UpdateMirrorsScreen.kt:197)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_reset_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$459039140 = ComposableLambdaKt.composableLambdaInstance(459039140, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$459039140$1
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
                ComposerKt.traceEventStart(459039140, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$459039140.<anonymous> (UpdateMirrorsScreen.kt:204)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_reset, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1424601957 = ComposableLambdaKt.composableLambdaInstance(1424601957, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$1424601957$1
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
                ComposerKt.traceEventStart(1424601957, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$1424601957.<anonymous> (UpdateMirrorsScreen.kt:206)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2131597927 = ComposableLambdaKt.composableLambdaInstance(2131597927, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$2131597927$1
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
                ComposerKt.traceEventStart(2131597927, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$2131597927.<anonymous> (UpdateMirrorsScreen.kt:255)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-211136802, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f69lambda$211136802 = ComposableLambdaKt.composableLambdaInstance(-211136802, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$-211136802$1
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
                ComposerKt.traceEventStart(-211136802, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$-211136802.<anonymous> (UpdateMirrorsScreen.kt:262)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_prefix, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$38964477 = ComposableLambdaKt.composableLambdaInstance(38964477, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$38964477$1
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
                ComposerKt.traceEventStart(38964477, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$38964477.<anonymous> (UpdateMirrorsScreen.kt:263)");
            }
            TextKt.m2375Text4IGK_g("https://", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2146607899, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f70lambda$2146607899 = ComposableLambdaKt.composableLambdaInstance(-2146607899, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$-2146607899$1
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
                ComposerKt.traceEventStart(-2146607899, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$-2146607899.<anonymous> (UpdateMirrorsScreen.kt:294)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2070369126 = ComposableLambdaKt.composableLambdaInstance(2070369126, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt$lambda$2070369126$1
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
                ComposerKt.traceEventStart(2070369126, i, -1, "com.wangzan101.mika.about.ui.ComposableSingletons$UpdateMirrorsScreenKt.lambda$2070369126.<anonymous> (UpdateMirrorsScreen.kt:297)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1130897031$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6662getLambda$1130897031$app_release() {
        return f67lambda$1130897031;
    }

    /* JADX INFO: renamed from: getLambda$-1983437350$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6663getLambda$1983437350$app_release() {
        return f68lambda$1983437350;
    }

    /* JADX INFO: renamed from: getLambda$-211136802$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6664getLambda$211136802$app_release() {
        return f69lambda$211136802;
    }

    /* JADX INFO: renamed from: getLambda$-2146607899$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6665getLambda$2146607899$app_release() {
        return f70lambda$2146607899;
    }

    /* JADX INFO: renamed from: getLambda$-274268187$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6666getLambda$274268187$app_release() {
        return f71lambda$274268187;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$1246667915$app_release() {
        return lambda$1246667915;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$127254009$app_release() {
        return lambda$127254009;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1424601957$app_release() {
        return lambda$1424601957;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2070369126$app_release() {
        return lambda$2070369126;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2131597927$app_release() {
        return lambda$2131597927;
    }

    public final Function2<Composer, Integer, Unit> getLambda$38964477$app_release() {
        return lambda$38964477;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$459039140$app_release() {
        return lambda$459039140;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$53440414$app_release() {
        return lambda$53440414;
    }

    public final Function2<Composer, Integer, Unit> getLambda$691294630$app_release() {
        return lambda$691294630;
    }

    public final Function2<Composer, Integer, Unit> getLambda$979794328$app_release() {
        return lambda$979794328;
    }
}
