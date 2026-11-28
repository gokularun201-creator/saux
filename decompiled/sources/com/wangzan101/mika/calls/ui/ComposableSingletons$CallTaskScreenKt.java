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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallTaskScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CallTaskScreenKt {
    public static final ComposableSingletons$CallTaskScreenKt INSTANCE = new ComposableSingletons$CallTaskScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1138345847 = ComposableLambdaKt.composableLambdaInstance(1138345847, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt$lambda$1138345847$1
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
                ComposerKt.traceEventStart(1138345847, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt.lambda$1138345847.<anonymous> (CallTaskScreen.kt:289)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1431666544, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f133lambda$1431666544 = ComposableLambdaKt.composableLambdaInstance(-1431666544, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt$lambda$-1431666544$1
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
                ComposerKt.traceEventStart(-1431666544, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt.lambda$-1431666544.<anonymous> (CallTaskScreen.kt:271)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_sim, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2022108921 = ComposableLambdaKt.composableLambdaInstance(2022108921, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt$lambda$2022108921$1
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
                ComposerKt.traceEventStart(2022108921, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt.lambda$2022108921.<anonymous> (CallTaskScreen.kt:341)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_task_back_to_edit, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2052630974 = ComposableLambdaKt.composableLambdaInstance(2052630974, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt$lambda$2052630974$1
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
                ComposerKt.traceEventStart(2052630974, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallTaskScreenKt.lambda$2052630974.<anonymous> (CallTaskScreen.kt:298)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_task_review, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1431666544$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6993getLambda$1431666544$app_release() {
        return f133lambda$1431666544;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1138345847$app_release() {
        return lambda$1138345847;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2022108921$app_release() {
        return lambda$2022108921;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2052630974$app_release() {
        return lambda$2052630974;
    }
}
