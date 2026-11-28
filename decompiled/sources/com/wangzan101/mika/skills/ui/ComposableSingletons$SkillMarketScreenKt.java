package com.wangzan101.mika.skills.ui;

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

/* JADX INFO: compiled from: SkillMarketScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SkillMarketScreenKt {
    public static final ComposableSingletons$SkillMarketScreenKt INSTANCE = new ComposableSingletons$SkillMarketScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1137648567 = ComposableLambdaKt.composableLambdaInstance(1137648567, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt$lambda$1137648567$1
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
                ComposerKt.traceEventStart(1137648567, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt.lambda$1137648567.<anonymous> (SkillMarketScreen.kt:63)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1649167336 = ComposableLambdaKt.composableLambdaInstance(1649167336, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt$lambda$1649167336$1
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
                ComposerKt.traceEventStart(1649167336, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt.lambda$1649167336.<anonymous> (SkillMarketScreen.kt:102)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.market_source, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1579259459, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f349lambda$1579259459 = ComposableLambdaKt.composableLambdaInstance(-1579259459, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt$lambda$-1579259459$1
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
                ComposerKt.traceEventStart(-1579259459, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt.lambda$-1579259459.<anonymous> (SkillMarketScreen.kt:104)");
            }
            TextKt.m2375Text4IGK_g("GitHub", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1447037758 = ComposableLambdaKt.composableLambdaInstance(1447037758, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt$lambda$1447037758$1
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
                ComposerKt.traceEventStart(1447037758, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt.lambda$1447037758.<anonymous> (SkillMarketScreen.kt:104)");
            }
            TextKt.m2375Text4IGK_g("owner/repository", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1520435255, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f348lambda$1520435255 = ComposableLambdaKt.composableLambdaInstance(-1520435255, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt$lambda$-1520435255$1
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
                ComposerKt.traceEventStart(-1520435255, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt.lambda$-1520435255.<anonymous> (SkillMarketScreen.kt:109)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-181671832, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f350lambda$181671832 = ComposableLambdaKt.composableLambdaInstance(-181671832, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt$lambda$-181671832$1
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
                ComposerKt.traceEventStart(-181671832, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillMarketScreenKt.lambda$-181671832.<anonymous> (SkillMarketScreen.kt:110)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1520435255$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8823getLambda$1520435255$app_release() {
        return f348lambda$1520435255;
    }

    /* JADX INFO: renamed from: getLambda$-1579259459$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8824getLambda$1579259459$app_release() {
        return f349lambda$1579259459;
    }

    /* JADX INFO: renamed from: getLambda$-181671832$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8825getLambda$181671832$app_release() {
        return f350lambda$181671832;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1137648567$app_release() {
        return lambda$1137648567;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1447037758$app_release() {
        return lambda$1447037758;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1649167336$app_release() {
        return lambda$1649167336;
    }
}
