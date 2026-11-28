package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServersScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpServersScreenKt$McpServerList$1$2$1$5 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ McpServerConfig $server;
    final /* synthetic */ McpServerStore $store;

    McpServersScreenKt$McpServerList$1$2$1$5(McpServerConfig mcpServerConfig, McpServerStore mcpServerStore) {
        this.$server = mcpServerConfig;
        this.$store = mcpServerStore;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, boolean z) {
        mcpServerStore.setEnabled(mcpServerConfig.getId(), z);
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1212001572, i, -1, "com.wangzan101.mika.mcp.ui.McpServerList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpServersScreen.kt:125)");
        }
        boolean enabled = this.$server.getEnabled();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changedInstance(this.$server);
        final McpServerStore mcpServerStore = this.$store;
        final McpServerConfig mcpServerConfig = this.$server;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$McpServerList$1$2$1$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpServersScreenKt$McpServerList$1$2$1$5.invoke$lambda$1$lambda$0(mcpServerStore, mcpServerConfig, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, null, false, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
