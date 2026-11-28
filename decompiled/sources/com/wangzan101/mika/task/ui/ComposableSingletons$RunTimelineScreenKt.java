package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTimelineScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$RunTimelineScreenKt {
    public static final ComposableSingletons$RunTimelineScreenKt INSTANCE = new ComposableSingletons$RunTimelineScreenKt();

    /* JADX INFO: renamed from: lambda$-2055155405, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f369lambda$2055155405 = ComposableLambdaKt.composableLambdaInstance(-2055155405, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RunTimelineScreenKt$lambda$-2055155405$1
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
                ComposerKt.traceEventStart(-2055155405, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RunTimelineScreenKt.lambda$-2055155405.<anonymous> (RunTimelineScreen.kt:211)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-2055155405$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8938getLambda$2055155405$app_release() {
        return f369lambda$2055155405;
    }
}
