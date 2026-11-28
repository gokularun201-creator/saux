package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.cap.mcp.McpCopy;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.cap.mcp.McpPresetField;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpConnectScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpConnectScreenKt$ConnectForm$1$1$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ McpConnectorState $connector;
    final /* synthetic */ McpConnectStage.Form $form;
    final /* synthetic */ String $langTag;
    final /* synthetic */ McpPreset $preset;

    McpConnectScreenKt$ConnectForm$1$1$1$2(McpPreset mcpPreset, String str, McpConnectorState mcpConnectorState, McpConnectStage.Form form) {
        this.$preset = mcpPreset;
        this.$langTag = str;
        this.$connector = mcpConnectorState;
        this.$form = form;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(McpConnectorState mcpConnectorState, McpPresetField mcpPresetField, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mcpConnectorState.updateField(mcpPresetField.getId(), it);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1806029108, i, -1, "com.wangzan101.mika.mcp.ui.ConnectForm.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpConnectScreen.kt:111)");
        }
        List<McpPresetField> fields = this.$preset.getFields();
        String str = this.$langTag;
        final McpConnectorState mcpConnectorState = this.$connector;
        McpConnectStage.Form form = this.$form;
        int i2 = 0;
        for (Object obj : fields) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final McpPresetField mcpPresetField = (McpPresetField) obj;
            String strResolve = mcpPresetField.getLabel().resolve(str);
            String strConnectForm$value = McpConnectScreenKt.ConnectForm$value(form, mcpPresetField);
            composer2.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer2.changedInstance(mcpConnectorState) | composer2.changedInstance(mcpPresetField);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1$1$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return McpConnectScreenKt$ConnectForm$1$1$1$2.invoke$lambda$2$lambda$1$lambda$0(mcpConnectorState, mcpPresetField, (String) obj2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composer.endReplaceGroup();
            McpCopy help = mcpPresetField.getHelp();
            String strResolve2 = help != null ? help.resolve(str) : null;
            if (strResolve2 == null) {
                strResolve2 = "";
            }
            composer2 = composer;
            RowsKt.m9160InputRowzpcZPOU(strResolve, strConnectForm$value, function1, strResolve2, i2 == 0, 0, mcpPresetField.getSecret(), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "mcp-field-" + mcpPresetField.getId()), null, null, null, null, composer2, 0, 0, 7840);
            i2 = i3;
            form = form;
            mcpConnectorState = mcpConnectorState;
            str = str;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
