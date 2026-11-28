package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.McpHealth;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServerManageScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpServerManageScreenKt$McpServerManageScreen$1$1$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showTools$delegate;
    final /* synthetic */ McpHealth $state;

    McpServerManageScreenKt$McpServerManageScreen$1$1$1$2(McpHealth mcpHealth, MutableState<Boolean> mutableState) {
        this.$state = mcpHealth;
        this.$showTools$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        McpServerManageScreenKt.McpServerManageScreen$lambda$7(mutableState, !McpServerManageScreenKt.McpServerManageScreen$lambda$6(mutableState));
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1962351352, i, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpServerManageScreen.kt:104)");
        }
        ImageVector listChecks = MikaIcons.INSTANCE.getListChecks();
        String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_connect_view_tools, composer, 0);
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState = this.$showTools$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpServerManageScreenKt$McpServerManageScreen$1$1$1$2.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(listChecks, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$McpServerManageScreenKt.INSTANCE.getLambda$222821289$app_release(), composer, 805309446, 3072, 7668);
        if (McpServerManageScreenKt.McpServerManageScreen$lambda$6(this.$showTools$delegate)) {
            McpHealth mcpHealth = this.$state;
            List<String> tools = mcpHealth != null ? mcpHealth.getTools() : null;
            if (tools == null) {
                tools = CollectionsKt.emptyList();
            }
            Iterator<T> it = tools.iterator();
            while (it.hasNext()) {
                RowsKt.m9161ListRowkE2Emc(null, (String) it.next(), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
            }
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
