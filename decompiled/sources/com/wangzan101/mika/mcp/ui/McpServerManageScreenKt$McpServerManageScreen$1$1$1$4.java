package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpPresetField;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: McpServerManageScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpServerManageScreenKt$McpServerManageScreen$1$1$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ McpConnectorState $connector;
    final /* synthetic */ McpServerConfig $current;
    final /* synthetic */ String $langTag;
    final /* synthetic */ MutableState<Boolean> $replacing$delegate;
    final /* synthetic */ List<McpPresetField> $secretFields;
    final /* synthetic */ MutableState<Map<String, String>> $secretValues$delegate;
    final /* synthetic */ McpServerStore $store;
    final /* synthetic */ MutableState<String> $token$delegate;

    McpServerManageScreenKt$McpServerManageScreen$1$1$1$4(List<McpPresetField> list, MutableState<String> mutableState, McpConnectorState mcpConnectorState, McpServerConfig mcpServerConfig, MutableState<Map<String, String>> mutableState2, McpServerStore mcpServerStore, String str, MutableState<Boolean> mutableState3) {
        this.$secretFields = list;
        this.$token$delegate = mutableState;
        this.$connector = mcpConnectorState;
        this.$current = mcpServerConfig;
        this.$secretValues$delegate = mutableState2;
        this.$store = mcpServerStore;
        this.$langTag = str;
        this.$replacing$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(McpPresetField mcpPresetField, MutableState mutableState, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        mutableState.setValue(MapsKt.plus(McpServerManageScreenKt.McpServerManageScreen$lambda$27(mutableState), TuplesKt.to(mcpPresetField.getId(), v)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1835403052, i, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpServerManageScreen.kt:164)");
        }
        int i3 = 1;
        int i4 = 0;
        if (this.$secretFields.isEmpty()) {
            composer2.startReplaceGroup(-735590340);
            String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_servers_token, composer2, 0);
            String strMcpServerManageScreen$lambda$30 = McpServerManageScreenKt.McpServerManageScreen$lambda$30(this.$token$delegate);
            composer2.startReplaceGroup(5004770);
            boolean zChanged = composer2.changed(this.$token$delegate);
            final MutableState<String> mutableState = this.$token$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpServerManageScreenKt$McpServerManageScreen$1$1$1$4.invoke$lambda$4$lambda$3(mutableState, (String) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            i2 = 0;
            RowsKt.m9160InputRowzpcZPOU(strStringResource, strMcpServerManageScreen$lambda$30, (Function1) objRememberedValue, StringResources_androidKt.stringResource(R.string.mcp_manage_replace_hint, composer2, 0), true, 0, true, 0.0f, null, null, null, null, null, composer, 1597440, 0, 8096);
            composer.endReplaceGroup();
        } else {
            composer2.startReplaceGroup(-736246207);
            List<McpPresetField> list = this.$secretFields;
            String str = this.$langTag;
            final MutableState<Map<String, String>> mutableState2 = this.$secretValues$delegate;
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final McpPresetField mcpPresetField = (McpPresetField) obj;
                String strResolve = mcpPresetField.getLabel().resolve(str);
                String str2 = (String) McpServerManageScreenKt.McpServerManageScreen$lambda$27(mutableState2).get(mcpPresetField.getId());
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2;
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer2.changed(mutableState2) | composer2.changedInstance(mcpPresetField);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpServerManageScreenKt$McpServerManageScreen$1$1$1$4.invoke$lambda$2$lambda$1$lambda$0(mcpPresetField, mutableState2, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strResolve, str3, function1, StringResources_androidKt.stringResource(R.string.mcp_manage_replace_hint, composer2, i4), i5 == 0 ? i3 : i4, 0, true, 0.0f, null, null, null, null, null, composer, 1572864, 0, 8096);
                composer2 = composer2;
                i5 = i6;
                mutableState2 = mutableState2;
                str = str;
                i4 = 0;
                i3 = 1;
            }
            composer.endReplaceGroup();
            i2 = 0;
        }
        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_manage_replace_hint, composer, i2), null, 0L, composer, 0, 6);
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_servers_save, composer, i2);
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$secretFields) | composer.changedInstance(this.$connector) | composer.changedInstance(this.$current) | composer.changed(this.$secretValues$delegate) | composer.changed(this.$token$delegate) | composer.changedInstance(this.$store);
        final List<McpPresetField> list2 = this.$secretFields;
        final McpConnectorState mcpConnectorState = this.$connector;
        final McpServerConfig mcpServerConfig = this.$current;
        final McpServerStore mcpServerStore = this.$store;
        final MutableState<Map<String, String>> mutableState3 = this.$secretValues$delegate;
        final MutableState<String> mutableState4 = this.$token$delegate;
        final MutableState<Boolean> mutableState5 = this.$replacing$delegate;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpServerManageScreenKt$McpServerManageScreen$1$1$1$4.invoke$lambda$6$lambda$5(list2, mcpConnectorState, mcpServerConfig, mcpServerStore, mutableState3, mutableState4, mutableState5);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, false, composer, 384, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(List list, McpConnectorState mcpConnectorState, McpServerConfig mcpServerConfig, McpServerStore mcpServerStore, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        if (!list.isEmpty()) {
            mcpConnectorState.replaceSecrets(mcpServerConfig, McpServerManageScreenKt.McpServerManageScreen$lambda$27(mutableState));
        } else if (!StringsKt.isBlank(McpServerManageScreenKt.McpServerManageScreen$lambda$30(mutableState2))) {
            mcpServerStore.setToken(mcpServerConfig.getId(), McpServerManageScreenKt.McpServerManageScreen$lambda$30(mutableState2));
        }
        McpServerManageScreenKt.McpServerManageScreen$lambda$10(mutableState3, false);
        return Unit.INSTANCE;
    }
}
