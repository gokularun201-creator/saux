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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanguagePromptDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$LanguagePromptDialogKt {
    public static final ComposableSingletons$LanguagePromptDialogKt INSTANCE = new ComposableSingletons$LanguagePromptDialogKt();

    /* JADX INFO: renamed from: lambda$-53885903, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f268lambda$53885903 = ComposableLambdaKt.composableLambdaInstance(-53885903, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$LanguagePromptDialogKt$lambda$-53885903$1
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
                ComposerKt.traceEventStart(-53885903, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$LanguagePromptDialogKt.lambda$-53885903.<anonymous> (LanguagePromptDialog.kt:108)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.language_prompt_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1977953582, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f267lambda$1977953582 = ComposableLambdaKt.composableLambdaInstance(-1977953582, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$LanguagePromptDialogKt$lambda$-1977953582$1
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
                ComposerKt.traceEventStart(-1977953582, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$LanguagePromptDialogKt.lambda$-1977953582.<anonymous> (LanguagePromptDialog.kt:195)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.language_prompt_confirm, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1808809807, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f266lambda$1808809807 = ComposableLambdaKt.composableLambdaInstance(-1808809807, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$LanguagePromptDialogKt$lambda$-1808809807$1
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
                ComposerKt.traceEventStart(-1808809807, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$LanguagePromptDialogKt.lambda$-1808809807.<anonymous> (LanguagePromptDialog.kt:203)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.language_prompt_dismiss, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1808809807$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8465getLambda$1808809807$app_release() {
        return f266lambda$1808809807;
    }

    /* JADX INFO: renamed from: getLambda$-1977953582$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8466getLambda$1977953582$app_release() {
        return f267lambda$1977953582;
    }

    /* JADX INFO: renamed from: getLambda$-53885903$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8467getLambda$53885903$app_release() {
        return f268lambda$53885903;
    }
}
