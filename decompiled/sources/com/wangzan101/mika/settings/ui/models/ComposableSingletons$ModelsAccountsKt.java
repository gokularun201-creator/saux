package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelsAccounts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModelsAccountsKt {
    public static final ComposableSingletons$ModelsAccountsKt INSTANCE = new ComposableSingletons$ModelsAccountsKt();

    /* JADX INFO: renamed from: lambda$-245409030, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f337lambda$245409030 = ComposableLambdaKt.composableLambdaInstance(-245409030, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelsAccountsKt$lambda$-245409030$1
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
                ComposerKt.traceEventStart(-245409030, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelsAccountsKt.lambda$-245409030.<anonymous> (ModelsAccounts.kt:37)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-547176112, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f339lambda$547176112 = ComposableLambdaKt.composableLambdaInstance(-547176112, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelsAccountsKt$lambda$-547176112$1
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
                ComposerKt.traceEventStart(-547176112, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelsAccountsKt.lambda$-547176112.<anonymous> (ModelsAccounts.kt:83)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-276332043, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f338lambda$276332043 = ComposableLambdaKt.composableLambdaInstance(-276332043, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelsAccountsKt$lambda$-276332043$1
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
                ComposerKt.traceEventStart(-276332043, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelsAccountsKt.lambda$-276332043.<anonymous> (ModelsAccounts.kt:85)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-245409030$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8713getLambda$245409030$app_release() {
        return f337lambda$245409030;
    }

    /* JADX INFO: renamed from: getLambda$-276332043$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8714getLambda$276332043$app_release() {
        return f338lambda$276332043;
    }

    /* JADX INFO: renamed from: getLambda$-547176112$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8715getLambda$547176112$app_release() {
        return f339lambda$547176112;
    }
}
