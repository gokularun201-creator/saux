package com.wangzan101.mika.settings.ui.models;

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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupSignIn.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModelSetupSignInKt {
    public static final ComposableSingletons$ModelSetupSignInKt INSTANCE = new ComposableSingletons$ModelSetupSignInKt();

    /* JADX INFO: renamed from: lambda$-344758602, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f335lambda$344758602 = ComposableLambdaKt.composableLambdaInstance(-344758602, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSignInKt$lambda$-344758602$1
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
                ComposerKt.traceEventStart(-344758602, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSignInKt.lambda$-344758602.<anonymous> (ModelSetupSignIn.kt:28)");
            }
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getCHATGPT_WELCOME_TITLE(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-985844745, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f336lambda$985844745 = ComposableLambdaKt.composableLambdaInstance(-985844745, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSignInKt$lambda$-985844745$1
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
                ComposerKt.traceEventStart(-985844745, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSignInKt.lambda$-985844745.<anonymous> (ModelSetupSignIn.kt:29)");
            }
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getCHATGPT_WELCOME_BODY(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1544850677 = ComposableLambdaKt.composableLambdaInstance(1544850677, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSignInKt$lambda$1544850677$1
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
                ComposerKt.traceEventStart(1544850677, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSignInKt.lambda$1544850677.<anonymous> (ModelSetupSignIn.kt:30)");
            }
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getCHATGPT_GOT_IT(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-344758602$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8711getLambda$344758602$app_release() {
        return f335lambda$344758602;
    }

    /* JADX INFO: renamed from: getLambda$-985844745$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8712getLambda$985844745$app_release() {
        return f336lambda$985844745;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1544850677$app_release() {
        return lambda$1544850677;
    }
}
