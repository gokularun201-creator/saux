package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$DeveloperOptionsScreenKt {
    public static final ComposableSingletons$DeveloperOptionsScreenKt INSTANCE = new ComposableSingletons$DeveloperOptionsScreenKt();

    /* JADX INFO: renamed from: lambda$-14458468, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f259lambda$14458468 = ComposableLambdaKt.composableLambdaInstance(-14458468, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$DeveloperOptionsScreenKt$lambda$-14458468$1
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
                ComposerKt.traceEventStart(-14458468, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$DeveloperOptionsScreenKt.lambda$-14458468.<anonymous> (DeveloperOptionsScreen.kt:85)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1506202814 = ComposableLambdaKt.composableLambdaInstance(1506202814, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$DeveloperOptionsScreenKt$lambda$1506202814$1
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
                ComposerKt.traceEventStart(1506202814, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$DeveloperOptionsScreenKt.lambda$1506202814.<anonymous> (DeveloperOptionsScreen.kt:100)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$18545395 = ComposableLambdaKt.composableLambdaInstance(18545395, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$DeveloperOptionsScreenKt$lambda$18545395$1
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
                ComposerKt.traceEventStart(18545395, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$DeveloperOptionsScreenKt.lambda$18545395.<anonymous> (DeveloperOptionsScreen.kt:108)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-14458468$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8458getLambda$14458468$app_release() {
        return f259lambda$14458468;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1506202814$app_release() {
        return lambda$1506202814;
    }

    public final Function2<Composer, Integer, Unit> getLambda$18545395$app_release() {
        return lambda$18545395;
    }
}
