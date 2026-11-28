package com.wangzan101.mika.calls.ui;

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
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallModeScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CallModeScreenKt {
    public static final ComposableSingletons$CallModeScreenKt INSTANCE = new ComposableSingletons$CallModeScreenKt();

    /* JADX INFO: renamed from: lambda$-701866442, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f117lambda$701866442 = ComposableLambdaKt.composableLambdaInstance(-701866442, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$-701866442$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope RadioRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-701866442, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$-701866442.<anonymous> (CallModeScreen.kt:100)");
            }
            ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.call_mode_recommended, composer, 0), PillTone.Ok, null, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1341428525 = ComposableLambdaKt.composableLambdaInstance(1341428525, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$1341428525$1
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
                ComposerKt.traceEventStart(1341428525, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$1341428525.<anonymous> (CallModeScreen.kt:118)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1317209962, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f114lambda$1317209962 = ComposableLambdaKt.composableLambdaInstance(-1317209962, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$-1317209962$1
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
                ComposerKt.traceEventStart(-1317209962, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$-1317209962.<anonymous> (CallModeScreen.kt:122)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-140331260, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f115lambda$140331260 = ComposableLambdaKt.composableLambdaInstance(-140331260, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$-140331260$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope RadioRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-140331260, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$-140331260.<anonymous> (CallModeScreen.kt:209)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1823757181 = ComposableLambdaKt.composableLambdaInstance(1823757181, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$1823757181$1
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
                ComposerKt.traceEventStart(1823757181, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$1823757181.<anonymous> (CallModeScreen.kt:231)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.call_mode_idle_dialog_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$831779285 = ComposableLambdaKt.composableLambdaInstance(831779285, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$831779285$1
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
                ComposerKt.traceEventStart(831779285, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$831779285.<anonymous> (CallModeScreen.kt:237)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.call_mode_idle_dialog_hint, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1077263812, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f113lambda$1077263812 = ComposableLambdaKt.composableLambdaInstance(-1077263812, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$-1077263812$1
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
                ComposerKt.traceEventStart(-1077263812, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$-1077263812.<anonymous> (CallModeScreen.kt:244)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-646347011, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f116lambda$646347011 = ComposableLambdaKt.composableLambdaInstance(-646347011, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt$lambda$-646347011$1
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
                ComposerKt.traceEventStart(-646347011, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallModeScreenKt.lambda$-646347011.<anonymous> (CallModeScreen.kt:247)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1077263812$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6973getLambda$1077263812$app_release() {
        return f113lambda$1077263812;
    }

    /* JADX INFO: renamed from: getLambda$-1317209962$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6974getLambda$1317209962$app_release() {
        return f114lambda$1317209962;
    }

    /* JADX INFO: renamed from: getLambda$-140331260$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6975getLambda$140331260$app_release() {
        return f115lambda$140331260;
    }

    /* JADX INFO: renamed from: getLambda$-646347011$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6976getLambda$646347011$app_release() {
        return f116lambda$646347011;
    }

    /* JADX INFO: renamed from: getLambda$-701866442$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6977getLambda$701866442$app_release() {
        return f117lambda$701866442;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1341428525$app_release() {
        return lambda$1341428525;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1823757181$app_release() {
        return lambda$1823757181;
    }

    public final Function2<Composer, Integer, Unit> getLambda$831779285$app_release() {
        return lambda$831779285;
    }
}
