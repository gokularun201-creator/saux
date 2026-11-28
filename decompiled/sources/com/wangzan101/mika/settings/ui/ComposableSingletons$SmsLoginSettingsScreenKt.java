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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SmsLoginSettingsScreenKt {
    public static final ComposableSingletons$SmsLoginSettingsScreenKt INSTANCE = new ComposableSingletons$SmsLoginSettingsScreenKt();

    /* JADX INFO: renamed from: lambda$-1337638404, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f313lambda$1337638404 = ComposableLambdaKt.composableLambdaInstance(-1337638404, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$-1337638404$1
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
                ComposerKt.traceEventStart(-1337638404, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$-1337638404.<anonymous> (SmsLoginSettingsScreen.kt:69)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.add, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$668906627 = ComposableLambdaKt.composableLambdaInstance(668906627, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$668906627$1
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
                ComposerKt.traceEventStart(668906627, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$668906627.<anonymous> (SmsLoginSettingsScreen.kt:72)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-205555135, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f316lambda$205555135 = ComposableLambdaKt.composableLambdaInstance(-205555135, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$-205555135$1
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
                ComposerKt.traceEventStart(-205555135, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$-205555135.<anonymous> (SmsLoginSettingsScreen.kt:73)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.confirm_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$795352590 = ComposableLambdaKt.composableLambdaInstance(795352590, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$795352590$1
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
                ComposerKt.traceEventStart(795352590, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$795352590.<anonymous> (SmsLoginSettingsScreen.kt:80)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2049013043 = ComposableLambdaKt.composableLambdaInstance(2049013043, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$2049013043$1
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
                ComposerKt.traceEventStart(2049013043, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$2049013043.<anonymous> (SmsLoginSettingsScreen.kt:101)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.sms_login_enable, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$261143221 = ComposableLambdaKt.composableLambdaInstance(261143221, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$261143221$1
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
                ComposerKt.traceEventStart(261143221, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$261143221.<anonymous> (SmsLoginSettingsScreen.kt:102)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1774668550, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f314lambda$1774668550 = ComposableLambdaKt.composableLambdaInstance(-1774668550, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$-1774668550$1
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
                ComposerKt.traceEventStart(-1774668550, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$-1774668550.<anonymous> (SmsLoginSettingsScreen.kt:95)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.sms_login_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1626363835 = ComposableLambdaKt.composableLambdaInstance(1626363835, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$1626363835$1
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
                ComposerKt.traceEventStart(1626363835, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$1626363835.<anonymous> (SmsLoginSettingsScreen.kt:96)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.sms_login_disclosure, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1917923523, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f315lambda$1917923523 = ComposableLambdaKt.composableLambdaInstance(-1917923523, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$-1917923523$1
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
                ComposerKt.traceEventStart(-1917923523, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$-1917923523.<anonymous> (SmsLoginSettingsScreen.kt:133)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$13202111 = ComposableLambdaKt.composableLambdaInstance(13202111, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$13202111$1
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
                ComposerKt.traceEventStart(13202111, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$13202111.<anonymous> (SmsLoginSettingsScreen.kt:134)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1152821244, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f312lambda$1152821244 = ComposableLambdaKt.composableLambdaInstance(-1152821244, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt$lambda$-1152821244$1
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
                ComposerKt.traceEventStart(-1152821244, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SmsLoginSettingsScreenKt.lambda$-1152821244.<anonymous> (SmsLoginSettingsScreen.kt:125)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.sms_profile_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1152821244$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8511getLambda$1152821244$app_release() {
        return f312lambda$1152821244;
    }

    /* JADX INFO: renamed from: getLambda$-1337638404$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8512getLambda$1337638404$app_release() {
        return f313lambda$1337638404;
    }

    /* JADX INFO: renamed from: getLambda$-1774668550$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8513getLambda$1774668550$app_release() {
        return f314lambda$1774668550;
    }

    /* JADX INFO: renamed from: getLambda$-1917923523$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8514getLambda$1917923523$app_release() {
        return f315lambda$1917923523;
    }

    /* JADX INFO: renamed from: getLambda$-205555135$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8515getLambda$205555135$app_release() {
        return f316lambda$205555135;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$13202111$app_release() {
        return lambda$13202111;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1626363835$app_release() {
        return lambda$1626363835;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2049013043$app_release() {
        return lambda$2049013043;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$261143221$app_release() {
        return lambda$261143221;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$668906627$app_release() {
        return lambda$668906627;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$795352590$app_release() {
        return lambda$795352590;
    }
}
