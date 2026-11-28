package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Rows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$RowsKt {
    public static final ComposableSingletons$RowsKt INSTANCE = new ComposableSingletons$RowsKt();

    /* JADX INFO: renamed from: lambda$-666364251, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f383lambda$666364251 = ComposableLambdaKt.composableLambdaInstance(-666364251, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ComposableSingletons$RowsKt$lambda$-666364251$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope rowScope, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(rowScope, "<this>");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-666364251, i, -1, "com.wangzan101.mika.ui.components.ComposableSingletons$RowsKt.lambda$-666364251.<anonymous> (Rows.kt:163)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$122641384 = ComposableLambdaKt.composableLambdaInstance(122641384, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ComposableSingletons$RowsKt$lambda$122641384$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope rowScope, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(rowScope, "<this>");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(122641384, i, -1, "com.wangzan101.mika.ui.components.ComposableSingletons$RowsKt.lambda$122641384.<anonymous> (Rows.kt:231)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-666364251$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9127getLambda$666364251$app_release() {
        return f383lambda$666364251;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$122641384$app_release() {
        return lambda$122641384;
    }
}
