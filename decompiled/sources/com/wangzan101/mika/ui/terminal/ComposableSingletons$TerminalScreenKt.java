package com.wangzan101.mika.ui.terminal;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$TerminalScreenKt {
    public static final ComposableSingletons$TerminalScreenKt INSTANCE = new ComposableSingletons$TerminalScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1902495353 = ComposableLambdaKt.composableLambdaInstance(1902495353, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt$lambda$1902495353$1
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
                ComposerKt.traceEventStart(1902495353, i, -1, "com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt.lambda$1902495353.<anonymous> (TerminalScreen.kt:239)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_close_title, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$865484952 = ComposableLambdaKt.composableLambdaInstance(865484952, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt$lambda$865484952$1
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
                ComposerKt.traceEventStart(865484952, i, -1, "com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt.lambda$865484952.<anonymous> (TerminalScreen.kt:240)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_close_body, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1914348281 = ComposableLambdaKt.composableLambdaInstance(1914348281, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt$lambda$1914348281$1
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
                ComposerKt.traceEventStart(1914348281, i, -1, "com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt.lambda$1914348281.<anonymous> (TerminalScreen.kt:245)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1023095162 = ComposableLambdaKt.composableLambdaInstance(1023095162, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt$lambda$1023095162$1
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
                ComposerKt.traceEventStart(1023095162, i, -1, "com.wangzan101.mika.ui.terminal.ComposableSingletons$TerminalScreenKt.lambda$1023095162.<anonymous> (TerminalScreen.kt:263)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1023095162$app_release() {
        return lambda$1023095162;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1902495353$app_release() {
        return lambda$1902495353;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1914348281$app_release() {
        return lambda$1914348281;
    }

    public final Function2<Composer, Integer, Unit> getLambda$865484952$app_release() {
        return lambda$865484952;
    }
}
