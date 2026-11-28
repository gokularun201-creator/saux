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

/* JADX INFO: compiled from: ModelSetupSections.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModelSetupSectionsKt {
    public static final ComposableSingletons$ModelSetupSectionsKt INSTANCE = new ComposableSingletons$ModelSetupSectionsKt();

    /* JADX INFO: renamed from: lambda$-1665933382, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f334lambda$1665933382 = ComposableLambdaKt.composableLambdaInstance(-1665933382, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSectionsKt$lambda$-1665933382$1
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
                ComposerKt.traceEventStart(-1665933382, i, -1, "com.wangzan101.mika.settings.ui.models.ComposableSingletons$ModelSetupSectionsKt.lambda$-1665933382.<anonymous> (ModelSetupSections.kt:151)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1665933382$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8710getLambda$1665933382$app_release() {
        return f334lambda$1665933382;
    }
}
