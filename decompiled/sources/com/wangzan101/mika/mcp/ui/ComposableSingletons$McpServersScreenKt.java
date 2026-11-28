package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServersScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$McpServersScreenKt {
    public static final ComposableSingletons$McpServersScreenKt INSTANCE = new ComposableSingletons$McpServersScreenKt();

    /* JADX INFO: renamed from: lambda$-1993051804, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f205lambda$1993051804 = ComposableLambdaKt.composableLambdaInstance(-1993051804, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpServersScreenKt$lambda$-1993051804$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1993051804, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpServersScreenKt.lambda$-1993051804.<anonymous> (McpServersScreen.kt:99)");
            }
            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), StringResources_androidKt.stringResource(R.string.mcp_servers_empty, composer, 0), StringResources_androidKt.stringResource(R.string.mcp_servers_empty_sub, composer, 0), true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16368);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1993051804$app_release, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m8061getLambda$1993051804$app_release() {
        return f205lambda$1993051804;
    }
}
