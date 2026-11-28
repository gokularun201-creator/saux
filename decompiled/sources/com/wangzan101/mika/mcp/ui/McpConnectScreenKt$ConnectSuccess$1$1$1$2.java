package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpConnectScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpConnectScreenKt$ConnectSuccess$1$1$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showTools$delegate;
    final /* synthetic */ List<String> $tools;

    McpConnectScreenKt$ConnectSuccess$1$1$1$2(List<String> list, MutableState<Boolean> mutableState) {
        this.$tools = list;
        this.$showTools$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        McpConnectScreenKt.ConnectSuccess$lambda$8(mutableState, !McpConnectScreenKt.ConnectSuccess$lambda$7(mutableState));
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(769108258, i, -1, "com.wangzan101.mika.mcp.ui.ConnectSuccess.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpConnectScreen.kt:203)");
        }
        ImageVector listChecks = MikaIcons.INSTANCE.getListChecks();
        String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_connect_view_tools, composer, 0);
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState = this.$showTools$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectSuccess$1$1$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpConnectScreenKt$ConnectSuccess$1$1$1$2.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(listChecks, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$McpConnectScreenKt.INSTANCE.getLambda$1120238595$app_release(), composer, 805309446, 3072, 7668);
        if (McpConnectScreenKt.ConnectSuccess$lambda$7(this.$showTools$delegate)) {
            Iterator<T> it = this.$tools.iterator();
            while (it.hasNext()) {
                RowsKt.m9161ListRowkE2Emc(null, (String) it.next(), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
            }
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
