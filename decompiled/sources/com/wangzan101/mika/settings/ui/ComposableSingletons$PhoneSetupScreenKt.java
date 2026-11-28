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

/* JADX INFO: compiled from: PhoneSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PhoneSetupScreenKt {
    public static final ComposableSingletons$PhoneSetupScreenKt INSTANCE = new ComposableSingletons$PhoneSetupScreenKt();

    /* JADX INFO: renamed from: lambda$-1039017556, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f287lambda$1039017556 = ComposableLambdaKt.composableLambdaInstance(-1039017556, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$-1039017556$1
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
                ComposerKt.traceEventStart(-1039017556, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$-1039017556.<anonymous> (PhoneSetupScreen.kt:584)");
            }
            TextKt.m2375Text4IGK_g(PhoneSetupCopy.INSTANCE.getCODE_LABEL(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1554851814, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f289lambda$1554851814 = ComposableLambdaKt.composableLambdaInstance(-1554851814, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$-1554851814$1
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
                ComposerKt.traceEventStart(-1554851814, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$-1554851814.<anonymous> (PhoneSetupScreen.kt:590)");
            }
            TextKt.m2375Text4IGK_g(PhoneSetupCopy.INSTANCE.getPORT_LABEL(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1668341677 = ComposableLambdaKt.composableLambdaInstance(1668341677, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$1668341677$1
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
                ComposerKt.traceEventStart(1668341677, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$1668341677.<anonymous> (PhoneSetupScreen.kt:590)");
            }
            TextKt.m2375Text4IGK_g(PhoneSetupCopy.INSTANCE.getPORT_HINT(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1800847103 = ComposableLambdaKt.composableLambdaInstance(1800847103, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$1800847103$1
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
                ComposerKt.traceEventStart(1800847103, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$1800847103.<anonymous> (PhoneSetupScreen.kt:623)");
            }
            TextKt.m2375Text4IGK_g(PhoneSetupCopy.INSTANCE.getCONNECT_PORT_LABEL(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-174840984, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f290lambda$174840984 = ComposableLambdaKt.composableLambdaInstance(-174840984, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$-174840984$1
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
                ComposerKt.traceEventStart(-174840984, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$-174840984.<anonymous> (PhoneSetupScreen.kt:666)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$148495119 = ComposableLambdaKt.composableLambdaInstance(148495119, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$148495119$1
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
                ComposerKt.traceEventStart(148495119, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$148495119.<anonymous> (PhoneSetupScreen.kt:677)");
            }
            TextKt.m2375Text4IGK_g(PhoneSetupCopy.INSTANCE.getUNPAIR_TITLE(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$397773520 = ComposableLambdaKt.composableLambdaInstance(397773520, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$397773520$1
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
                ComposerKt.traceEventStart(397773520, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$397773520.<anonymous> (PhoneSetupScreen.kt:678)");
            }
            TextKt.m2375Text4IGK_g(PhoneSetupCopy.INSTANCE.getUNPAIR_BODY(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1234575666, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f288lambda$1234575666 = ComposableLambdaKt.composableLambdaInstance(-1234575666, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$-1234575666$1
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
                ComposerKt.traceEventStart(-1234575666, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$-1234575666.<anonymous> (PhoneSetupScreen.kt:679)");
            }
            TextKt.m2375Text4IGK_g(PhoneSetupCopy.INSTANCE.getUNPAIR_CONFIRM(), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-985297265, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f291lambda$985297265 = ComposableLambdaKt.composableLambdaInstance(-985297265, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt$lambda$-985297265$1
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
                ComposerKt.traceEventStart(-985297265, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$PhoneSetupScreenKt.lambda$-985297265.<anonymous> (PhoneSetupScreen.kt:680)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1039017556$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8486getLambda$1039017556$app_release() {
        return f287lambda$1039017556;
    }

    /* JADX INFO: renamed from: getLambda$-1234575666$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8487getLambda$1234575666$app_release() {
        return f288lambda$1234575666;
    }

    /* JADX INFO: renamed from: getLambda$-1554851814$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8488getLambda$1554851814$app_release() {
        return f289lambda$1554851814;
    }

    /* JADX INFO: renamed from: getLambda$-174840984$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8489getLambda$174840984$app_release() {
        return f290lambda$174840984;
    }

    /* JADX INFO: renamed from: getLambda$-985297265$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8490getLambda$985297265$app_release() {
        return f291lambda$985297265;
    }

    public final Function2<Composer, Integer, Unit> getLambda$148495119$app_release() {
        return lambda$148495119;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1668341677$app_release() {
        return lambda$1668341677;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1800847103$app_release() {
        return lambda$1800847103;
    }

    public final Function2<Composer, Integer, Unit> getLambda$397773520$app_release() {
        return lambda$397773520;
    }
}
