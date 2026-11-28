package com.wangzan101.mika.personal.ui;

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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalReplayDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PersonalReplayDialogKt {
    public static final ComposableSingletons$PersonalReplayDialogKt INSTANCE = new ComposableSingletons$PersonalReplayDialogKt();

    /* JADX INFO: renamed from: lambda$-1897937554, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f212lambda$1897937554 = ComposableLambdaKt.composableLambdaInstance(-1897937554, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalReplayDialogKt$lambda$-1897937554$1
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
                ComposerKt.traceEventStart(-1897937554, i, -1, "com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalReplayDialogKt.lambda$-1897937554.<anonymous> (PersonalReplayDialog.kt:126)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_replay_return_live, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1897937554$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8142getLambda$1897937554$app_release() {
        return f212lambda$1897937554;
    }
}
