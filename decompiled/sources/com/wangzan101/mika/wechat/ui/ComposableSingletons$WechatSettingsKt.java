package com.wangzan101.mika.wechat.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WechatSettingsKt {
    public static final ComposableSingletons$WechatSettingsKt INSTANCE = new ComposableSingletons$WechatSettingsKt();

    /* JADX INFO: renamed from: lambda$-1232111685, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f401lambda$1232111685 = ComposableLambdaKt.composableLambdaInstance(-1232111685, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$-1232111685$1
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
                ComposerKt.traceEventStart(-1232111685, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$-1232111685.<anonymous> (WechatSettings.kt:174)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.wechat_how_body, composer, 0), PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), MikaTheme.INSTANCE.getColors(composer, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1854314272 = ComposableLambdaKt.composableLambdaInstance(1854314272, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$1854314272$1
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
                ComposerKt.traceEventStart(1854314272, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$1854314272.<anonymous> (WechatSettings.kt:243)");
            }
            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.wechat_current_account, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1792425567, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f402lambda$1792425567 = ComposableLambdaKt.composableLambdaInstance(-1792425567, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$-1792425567$1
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
                ComposerKt.traceEventStart(-1792425567, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$-1792425567.<anonymous> (WechatSettings.kt:246)");
            }
            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.wechat_owner_private, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1970951359 = ComposableLambdaKt.composableLambdaInstance(1970951359, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$1970951359$1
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
                ComposerKt.traceEventStart(1970951359, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$1970951359.<anonymous> (WechatSettings.kt:260)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.wechat_unbind, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-636277789, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f405lambda$636277789 = ComposableLambdaKt.composableLambdaInstance(-636277789, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$-636277789$1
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
                ComposerKt.traceEventStart(-636277789, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$-636277789.<anonymous> (WechatSettings.kt:268)");
            }
            ControlsKt.CapabilityTag(StringResources_androidKt.stringResource(R.string.wechat_supported, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-643538470, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f406lambda$643538470 = ComposableLambdaKt.composableLambdaInstance(-643538470, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$-643538470$1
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
                ComposerKt.traceEventStart(-643538470, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$-643538470.<anonymous> (WechatSettings.kt:271)");
            }
            ControlsKt.CapabilityTag(StringResources_androidKt.stringResource(R.string.wechat_supported, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$283216283 = ComposableLambdaKt.composableLambdaInstance(283216283, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$283216283$1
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
                ComposerKt.traceEventStart(283216283, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$283216283.<anonymous> (WechatSettings.kt:274)");
            }
            ControlsKt.CapabilityTag(StringResources_androidKt.stringResource(R.string.wechat_phone_only, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1209971036 = ComposableLambdaKt.composableLambdaInstance(1209971036, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$1209971036$1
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
                ComposerKt.traceEventStart(1209971036, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$1209971036.<anonymous> (WechatSettings.kt:277)");
            }
            ControlsKt.CapabilityTag(StringResources_androidKt.stringResource(R.string.wechat_later, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-251385116, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f404lambda$251385116 = ComposableLambdaKt.composableLambdaInstance(-251385116, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$-251385116$1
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
                ComposerKt.traceEventStart(-251385116, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$-251385116.<anonymous> (WechatSettings.kt:267)");
            }
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.wechat_capability_text, composer, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$WechatSettingsKt.INSTANCE.m9482getLambda$636277789$app_release(), composer, 3078, 3072, 8180);
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.wechat_capability_replies, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$WechatSettingsKt.INSTANCE.m9483getLambda$643538470$app_release(), composer, 6, 3072, 8188);
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.wechat_capability_phone, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$WechatSettingsKt.INSTANCE.getLambda$283216283$app_release(), composer, 6, 3072, 8188);
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.wechat_capability_later, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$WechatSettingsKt.INSTANCE.getLambda$1209971036$app_release(), composer, 6, 3072, 8188);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$686367953 = ComposableLambdaKt.composableLambdaInstance(686367953, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$686367953$1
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
                ComposerKt.traceEventStart(686367953, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$686367953.<anonymous> (WechatSettings.kt:286)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.wechat_unbind_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1765910000 = ComposableLambdaKt.composableLambdaInstance(1765910000, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$1765910000$1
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
                ComposerKt.traceEventStart(1765910000, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$1765910000.<anonymous> (WechatSettings.kt:287)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.wechat_unbind_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1857159118, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f403lambda$1857159118 = ComposableLambdaKt.composableLambdaInstance(-1857159118, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$-1857159118$1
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
                ComposerKt.traceEventStart(-1857159118, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$-1857159118.<anonymous> (WechatSettings.kt:305)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.wechat_unbind, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-777617071, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f407lambda$777617071 = ComposableLambdaKt.composableLambdaInstance(-777617071, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt$lambda$-777617071$1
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
                ComposerKt.traceEventStart(-777617071, i, -1, "com.wangzan101.mika.wechat.ui.ComposableSingletons$WechatSettingsKt.lambda$-777617071.<anonymous> (WechatSettings.kt:307)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1232111685$app_release, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m9478getLambda$1232111685$app_release() {
        return f401lambda$1232111685;
    }

    /* JADX INFO: renamed from: getLambda$-1792425567$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9479getLambda$1792425567$app_release() {
        return f402lambda$1792425567;
    }

    /* JADX INFO: renamed from: getLambda$-1857159118$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9480getLambda$1857159118$app_release() {
        return f403lambda$1857159118;
    }

    /* JADX INFO: renamed from: getLambda$-251385116$app_release, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m9481getLambda$251385116$app_release() {
        return f404lambda$251385116;
    }

    /* JADX INFO: renamed from: getLambda$-636277789$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9482getLambda$636277789$app_release() {
        return f405lambda$636277789;
    }

    /* JADX INFO: renamed from: getLambda$-643538470$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9483getLambda$643538470$app_release() {
        return f406lambda$643538470;
    }

    /* JADX INFO: renamed from: getLambda$-777617071$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9484getLambda$777617071$app_release() {
        return f407lambda$777617071;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1209971036$app_release() {
        return lambda$1209971036;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1765910000$app_release() {
        return lambda$1765910000;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1854314272$app_release() {
        return lambda$1854314272;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1970951359$app_release() {
        return lambda$1970951359;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$283216283$app_release() {
        return lambda$283216283;
    }

    public final Function2<Composer, Integer, Unit> getLambda$686367953$app_release() {
        return lambda$686367953;
    }
}
