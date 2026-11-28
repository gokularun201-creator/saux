package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Surfaces.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SurfacesKt {
    public static final ComposableSingletons$SurfacesKt INSTANCE = new ComposableSingletons$SurfacesKt();

    /* JADX INFO: renamed from: lambda$-1469491539, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f384lambda$1469491539 = ComposableLambdaKt.composableLambdaInstance(-1469491539, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ComposableSingletons$SurfacesKt$lambda$-1469491539$1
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
                ComposerKt.traceEventStart(-1469491539, i, -1, "com.wangzan101.mika.ui.components.ComposableSingletons$SurfacesKt.lambda$-1469491539.<anonymous> (Surfaces.kt:189)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1469491539$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9128getLambda$1469491539$app_release() {
        return f384lambda$1469491539;
    }
}
