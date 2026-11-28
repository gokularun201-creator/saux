package com.wangzan101.mika.teach.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$TeachScreenKt {
    public static final ComposableSingletons$TeachScreenKt INSTANCE = new ComposableSingletons$TeachScreenKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$873041680 = ComposableLambdaKt.composableLambdaInstance(873041680, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.teach.ui.ComposableSingletons$TeachScreenKt$lambda$873041680$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MikaCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(873041680, i, -1, "com.wangzan101.mika.teach.ui.ComposableSingletons$TeachScreenKt.lambda$873041680.<anonymous> (TeachScreen.kt:158)");
            }
            TeachScreenKt.TeachStep(1, StringResources_androidKt.stringResource(R.string.teach_step1, composer, 0), StringResources_androidKt.stringResource(R.string.teach_step1_note, composer, 0), true, composer, 3078, 0);
            TeachScreenKt.TeachStep(2, StringResources_androidKt.stringResource(R.string.teach_step2, composer, 0), StringResources_androidKt.stringResource(R.string.teach_step2_note, composer, 0), false, composer, 6, 8);
            TeachScreenKt.TeachStep(3, StringResources_androidKt.stringResource(R.string.teach_step3, composer, 0), StringResources_androidKt.stringResource(R.string.teach_step3_note, composer, 0), false, composer, 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$873041680$app_release() {
        return lambda$873041680;
    }
}
