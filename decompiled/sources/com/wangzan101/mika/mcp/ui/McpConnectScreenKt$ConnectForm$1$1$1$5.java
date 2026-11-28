package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpConnectScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpConnectScreenKt$ConnectForm$1$1$1$5 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ Function1<String, Unit> $openBrowser;
    final /* synthetic */ McpPreset $preset;

    /* JADX WARN: Multi-variable type inference failed */
    McpConnectScreenKt$ConnectForm$1$1$1$5(MikaColors mikaColors, Function1<? super String, Unit> function1, McpPreset mcpPreset) {
        this.$c = mikaColors;
        this.$openBrowser = function1;
        this.$preset = mcpPreset;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, McpPreset mcpPreset) {
        function1.invoke(mcpPreset.getOfficialSource());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1086907920, i, -1, "com.wangzan101.mika.mcp.ui.ConnectForm.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpConnectScreen.kt:170)");
        }
        ImageVector info = MikaIcons.INSTANCE.getInfo();
        String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_connect_official, composer, 0);
        long accent = this.$c.getAccent();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$openBrowser) | composer.changedInstance(this.$preset);
        final Function1<String, Unit> function1 = this.$openBrowser;
        final McpPreset mcpPreset = this.$preset;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1$1$1$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpConnectScreenKt$ConnectForm$1$1$1$5.invoke$lambda$1$lambda$0(function1, mcpPreset);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(info, strStringResource, null, true, accent, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$McpConnectScreenKt.INSTANCE.m8046getLambda$192219919$app_release(), composer, 3078, 3072, 7652);
        if (Intrinsics.areEqual(this.$preset.getAuth(), "fields")) {
            ImageVector key = MikaIcons.INSTANCE.getKey();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_connect_help, composer, 0);
            long accent2 = this.$c.getAccent();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(this.$openBrowser) | composer.changedInstance(this.$preset);
            final Function1<String, Unit> function2 = this.$openBrowser;
            final McpPreset mcpPreset2 = this.$preset;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1$1$1$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpConnectScreenKt$ConnectForm$1$1$1$5.invoke$lambda$3$lambda$2(function2, mcpPreset2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(key, strStringResource2, null, false, accent2, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableSingletons$McpConnectScreenKt.INSTANCE.m8047getLambda$757248202$app_release(), composer, 6, 3072, 7660);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 function1, McpPreset mcpPreset) {
        function1.invoke(mcpPreset.getOfficialSource());
        return Unit.INSTANCE;
    }
}
