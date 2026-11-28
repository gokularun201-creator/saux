package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpPresetField;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: McpServerManageScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpServerManageScreenKt$McpServerManageScreen$1$1$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ MutableState<Boolean> $confirmingDelete$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ McpServerConfig $current;
    final /* synthetic */ boolean $isOAuth;
    final /* synthetic */ boolean $isPreset;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ Function0<Unit> $onEdit;
    final /* synthetic */ MutableState<Boolean> $replacing$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ List<McpPresetField> $secretFields;
    final /* synthetic */ MutableState<Boolean> $signingIn$delegate;
    final /* synthetic */ McpServerStore $store;
    final /* synthetic */ MutableState<Boolean> $testing$delegate;

    McpServerManageScreenKt$McpServerManageScreen$1$1$1$3(MikaColors mikaColors, CoroutineScope coroutineScope, McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, boolean z, Context context, List<McpPresetField> list, boolean z2, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
        this.$c = mikaColors;
        this.$scope = coroutineScope;
        this.$store = mcpServerStore;
        this.$current = mcpServerConfig;
        this.$isOAuth = z;
        this.$context = context;
        this.$secretFields = list;
        this.$isPreset = z2;
        this.$onEdit = function0;
        this.$testing$delegate = mutableState;
        this.$message$delegate = mutableState2;
        this.$signingIn$delegate = mutableState3;
        this.$replacing$delegate = mutableState4;
        this.$confirmingDelete$delegate = mutableState5;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, MutableState mutableState2) {
        McpServerManageScreenKt.McpServerManageScreen$lambda$16(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$1$1$1(mcpServerStore, mcpServerConfig, mutableState, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(CoroutineScope coroutineScope, MutableState mutableState, McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, Context context, MutableState mutableState2) {
        McpServerManageScreenKt.McpServerManageScreen$lambda$19(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1(mcpServerStore, mcpServerConfig, context, mutableState, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
        McpServerManageScreenKt.McpServerManageScreen$lambda$10(mutableState, !McpServerManageScreenKt.McpServerManageScreen$lambda$9(mutableState));
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-410696823, i, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpServerManageScreen.kt:111)");
        }
        ImageVector refresh = MikaIcons.INSTANCE.getRefresh();
        String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_manage_test, composer, 0);
        long accent = this.$c.getAccent();
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store) | composer.changedInstance(this.$current);
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<Boolean> mutableState = this.$testing$delegate;
        final McpServerStore mcpServerStore = this.$store;
        final McpServerConfig mcpServerConfig = this.$current;
        final MutableState<String> mutableState2 = this.$message$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpServerManageScreenKt$McpServerManageScreen$1$1$1$3.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mcpServerStore, mcpServerConfig, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(refresh, strStringResource, null, true, accent, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$McpServerManageScreenKt.INSTANCE.getLambda$1774475818$app_release(), composer, 3078, 3072, 7652);
        composer.startReplaceGroup(457369921);
        if (this.$isOAuth) {
            ImageVector key = MikaIcons.INSTANCE.getKey();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_manage_reauthorize, composer, 0);
            long accent2 = this.$c.getAccent();
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance2 = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store) | composer.changedInstance(this.$current) | composer.changedInstance(this.$context);
            final CoroutineScope coroutineScope2 = this.$scope;
            final MutableState<Boolean> mutableState3 = this.$signingIn$delegate;
            final McpServerStore mcpServerStore2 = this.$store;
            final McpServerConfig mcpServerConfig2 = this.$current;
            final Context context = this.$context;
            final MutableState<String> mutableState4 = this.$message$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpServerManageScreenKt$McpServerManageScreen$1$1$1$3.invoke$lambda$3$lambda$2(coroutineScope2, mutableState3, mcpServerStore2, mcpServerConfig2, context, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(key, strStringResource2, null, false, accent2, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableSingletons$McpServerManageScreenKt.INSTANCE.getLambda$527164207$app_release(), composer, 6, 3072, 7660);
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(457404422);
        if (!this.$secretFields.isEmpty() || (!this.$isPreset && Intrinsics.areEqual(this.$current.getAuth(), HelperHandoff.KEY_TOKEN))) {
            ImageVector key2 = MikaIcons.INSTANCE.getKey();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.mcp_manage_replace, composer, 0);
            long accent3 = this.$c.getAccent();
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState5 = this.$replacing$delegate;
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpServerManageScreenKt$McpServerManageScreen$1$1$1$3.invoke$lambda$5$lambda$4(mutableState5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(key2, strStringResource3, null, false, accent3, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableSingletons$McpServerManageScreenKt.INSTANCE.getLambda$1280586904$app_release(), composer, 805306374, 3072, 7660);
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(457416182);
        if (!this.$isPreset) {
            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getEdit(), StringResources_androidKt.stringResource(R.string.mcp_manage_edit, composer, 0), null, false, this.$c.getAccent(), null, null, null, 0L, this.$onEdit, null, 0, null, ComposableSingletons$McpServerManageScreenKt.INSTANCE.m8057getLambda$1253163721$app_release(), composer, 6, 3072, 7660);
        }
        composer.endReplaceGroup();
        ImageVector trash = MikaIcons.INSTANCE.getTrash();
        String strStringResource4 = StringResources_androidKt.stringResource(R.string.mcp_servers_delete, composer, 0);
        long bad = this.$c.getBad();
        TileTone tileTone = TileTone.Bad;
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState6 = this.$confirmingDelete$delegate;
        Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpServerManageScreenKt$McpServerManageScreen$1$1$1$3.invoke$lambda$7$lambda$6(mutableState6);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(trash, strStringResource4, null, false, bad, tileTone, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, null, composer, 805502982, 0, 15820);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(MutableState mutableState) {
        McpServerManageScreenKt.McpServerManageScreen$lambda$13(mutableState, true);
        return Unit.INSTANCE;
    }
}
