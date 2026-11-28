package com.wangzan101.mika.chat.ui;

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

/* JADX INFO: compiled from: AutoArchiveDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AutoArchiveDialogKt {
    public static final ComposableSingletons$AutoArchiveDialogKt INSTANCE = new ComposableSingletons$AutoArchiveDialogKt();
    private static Function2<Composer, Integer, Unit> lambda$1294263622 = ComposableLambdaKt.composableLambdaInstance(1294263622, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$AutoArchiveDialogKt$lambda$1294263622$1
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
                ComposerKt.traceEventStart(1294263622, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$AutoArchiveDialogKt.lambda$1294263622.<anonymous> (AutoArchiveDialog.kt:21)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.settings_auto_archive, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$309791271 = ComposableLambdaKt.composableLambdaInstance(309791271, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$AutoArchiveDialogKt$lambda$309791271$1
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
                ComposerKt.traceEventStart(309791271, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$AutoArchiveDialogKt.lambda$309791271.<anonymous> (AutoArchiveDialog.kt:36)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.ok_got_it, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1294263622$app_release() {
        return lambda$1294263622;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$309791271$app_release() {
        return lambda$309791271;
    }
}
