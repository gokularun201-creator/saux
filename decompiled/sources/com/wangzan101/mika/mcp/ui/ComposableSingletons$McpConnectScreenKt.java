package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpConnectScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$McpConnectScreenKt {
    public static final ComposableSingletons$McpConnectScreenKt INSTANCE = new ComposableSingletons$McpConnectScreenKt();

    /* JADX INFO: renamed from: lambda$-192219919, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f190lambda$192219919 = ComposableLambdaKt.composableLambdaInstance(-192219919, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpConnectScreenKt$lambda$-192219919$1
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
                ComposerKt.traceEventStart(-192219919, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpConnectScreenKt.lambda$-192219919.<anonymous> (McpConnectScreen.kt:173)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-757248202, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f191lambda$757248202 = ComposableLambdaKt.composableLambdaInstance(-757248202, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpConnectScreenKt$lambda$-757248202$1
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
                ComposerKt.traceEventStart(-757248202, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpConnectScreenKt.lambda$-757248202.<anonymous> (McpConnectScreen.kt:178)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1120238595 = ComposableLambdaKt.composableLambdaInstance(1120238595, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpConnectScreenKt$lambda$1120238595$1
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
                ComposerKt.traceEventStart(1120238595, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpConnectScreenKt.lambda$1120238595.<anonymous> (McpConnectScreen.kt:206)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-192219919$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8046getLambda$192219919$app_release() {
        return f190lambda$192219919;
    }

    /* JADX INFO: renamed from: getLambda$-757248202$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8047getLambda$757248202$app_release() {
        return f191lambda$757248202;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1120238595$app_release() {
        return lambda$1120238595;
    }
}
