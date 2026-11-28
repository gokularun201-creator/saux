package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoverySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$RecoverySectionKt {
    public static final ComposableSingletons$RecoverySectionKt INSTANCE = new ComposableSingletons$RecoverySectionKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$567298612 = ComposableLambdaKt.composableLambdaInstance(567298612, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$RecoverySectionKt$lambda$567298612$1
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
                ComposerKt.traceEventStart(567298612, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$RecoverySectionKt.lambda$567298612.<anonymous> (RecoverySection.kt:196)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$567298612$app_release() {
        return lambda$567298612;
    }
}
