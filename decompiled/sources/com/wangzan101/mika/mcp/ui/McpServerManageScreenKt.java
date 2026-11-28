package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.cap.mcp.McpPresetField;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.settings.McpHealth;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: McpServerManageScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fX\u008a\u0084\u0002²\u0006\u0016\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\u0016\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"McpServerManageScreen", "", "store", "Lcom/wangzan101/mika/settings/McpServerStore;", "connector", "Lcom/wangzan101/mika/mcp/ui/McpConnectorState;", "config", "Lcom/wangzan101/mika/settings/McpServerConfig;", "onEdit", "Lkotlin/Function0;", "onDeleted", "onBack", "(Lcom/wangzan101/mika/settings/McpServerStore;Lcom/wangzan101/mika/mcp/ui/McpConnectorState;Lcom/wangzan101/mika/settings/McpServerConfig;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "servers", "", "health", "", "", "Lcom/wangzan101/mika/settings/McpHealth;", "showTools", "", "replacing", "confirmingDelete", "testing", "signingIn", "message", "secretValues", HelperHandoff.KEY_TOKEN}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpServerManageScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServerManageScreen$lambda$35(McpServerStore mcpServerStore, McpConnectorState mcpConnectorState, McpServerConfig mcpServerConfig, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        McpServerManageScreen(mcpServerStore, mcpConnectorState, mcpServerConfig, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void McpServerManageScreen(final McpServerStore store, final McpConnectorState connector, final McpServerConfig config, final Function0<Unit> onEdit, final Function0<Unit> onDeleted, final Function0<Unit> onBack, Composer composer, final int i) {
        Object next;
        int i2;
        SnapshotMutationPolicy snapshotMutationPolicy;
        ArrayList arrayListEmptyList;
        String str;
        Object objMutableStateOf$default;
        Composer composer2;
        final MutableState mutableState;
        String strStringResource;
        List<McpPresetField> fields;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(connector, "connector");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onEdit, "onEdit");
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1102176172);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(connector) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(config) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onEdit) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDeleted) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1102176172, i3, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen (McpServerManageScreen.kt:59)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                String tag = AppLanguage.INSTANCE.resolved(context).getTag();
                if (tag == null) {
                    tag = "en";
                }
                objRememberedValue = tag;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final String str2 = (String) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = McpLogos.INSTANCE.load(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final McpLogos mcpLogos = (McpLogos) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState(store.getServers(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getHealth(), null, composerStartRestartGroup, 0, 1);
            Iterator<T> it = McpServerManageScreen$lambda$2(stateCollectAsState).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((McpServerConfig) next).getId(), config.getId()));
            McpServerConfig mcpServerConfig = (McpServerConfig) next;
            McpServerConfig mcpServerConfig2 = mcpServerConfig == null ? config : mcpServerConfig;
            final McpHealth mcpHealth = McpServerManageScreen$lambda$3(stateCollectAsState2).get(mcpServerConfig2.getId());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue3 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue3).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue4 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                i2 = 2;
                snapshotMutationPolicy = null;
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                i2 = 2;
                snapshotMutationPolicy = null;
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            boolean z = mcpServerConfig2.getPresetSnapshot() != null;
            final boolean zAreEqual = Intrinsics.areEqual(mcpServerConfig2.getAuth(), "oauth");
            McpPreset presetSnapshot = mcpServerConfig2.getPresetSnapshot();
            if (presetSnapshot == null || (fields = presetSnapshot.getFields()) == null) {
                arrayListEmptyList = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : fields) {
                    if (((McpPresetField) obj).getSecret()) {
                        arrayList.add(obj);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            final List list = arrayListEmptyList;
            final String command = Intrinsics.areEqual(mcpServerConfig2.getTransport(), "stdio") ? mcpServerConfig2.getCommand() : mcpServerConfig2.getUrl();
            String presetId = mcpServerConfig2.getPresetId();
            ImageVector imageVectorLogo = presetId != null ? mcpLogos.logo(presetId) : null;
            String id = mcpServerConfig2.getId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(id);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                for (Iterator it2 = r0.iterator(); it2.hasNext(); it2 = it2) {
                    Pair pair = TuplesKt.to(((McpPresetField) it2.next()).getId(), "");
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(linkedHashMap, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue10 = mutableStateMutableStateOf$default2;
            }
            final MutableState mutableState8 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            String id2 = mcpServerConfig2.getId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged4 = composerStartRestartGroup.changed(id2);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                str = null;
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue11;
                str = null;
            }
            final MutableState mutableState9 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1665669860);
            if (mcpHealth != null) {
                if (mcpHealth.getOk()) {
                    composerStartRestartGroup.startReplaceGroup(-2097525635);
                    strStringResource = StringResources_androidKt.stringResource(R.string.mcp_servers_status_ok, new Object[]{Integer.valueOf(mcpHealth.getTools().size())}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2097523226);
                    int i4 = R.string.mcp_servers_status_fail;
                    String message = mcpHealth.getMessage();
                    strStringResource = StringResources_androidKt.stringResource(i4, new Object[]{message != null ? message : ""}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                str = strStringResource;
            }
            composerStartRestartGroup.endReplaceGroup();
            String str3 = str == null ? command : str;
            final McpServerConfig mcpServerConfig3 = mcpServerConfig2;
            final McpServerConfig mcpServerConfig4 = mcpServerConfig2;
            final boolean z2 = z;
            final ImageVector imageVector = imageVectorLogo;
            final String str4 = str3;
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(765813266, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt.McpServerManageScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                    invoke(boxScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxScope PageBackground, Composer composer3, int i5) {
                    Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
                    if ((i5 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(765813266, i5, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous> (McpServerManageScreen.kt:91)");
                    }
                    Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer3, 6)), WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composer3, 6));
                    final McpServerConfig mcpServerConfig5 = mcpServerConfig3;
                    Function0<Unit> function0 = onBack;
                    List<McpPresetField> list2 = list;
                    boolean z3 = z2;
                    MikaColors mikaColors = colors;
                    final ImageVector imageVector2 = imageVector;
                    final String str5 = str4;
                    final String str6 = command;
                    final McpHealth mcpHealth2 = mcpHealth;
                    final McpLogos mcpLogos2 = mcpLogos;
                    final McpServerStore mcpServerStore = store;
                    MutableState<Boolean> mutableState10 = mutableState2;
                    CoroutineScope coroutineScope2 = coroutineScope;
                    boolean z4 = zAreEqual;
                    Context context2 = context;
                    Function0<Unit> function1 = onEdit;
                    MutableState<Boolean> mutableState11 = mutableState5;
                    MutableState<String> mutableState12 = mutableState7;
                    MutableState<Boolean> mutableState13 = mutableState6;
                    MutableState<Boolean> mutableState14 = mutableState3;
                    MutableState<Boolean> mutableState15 = mutableState4;
                    MutableState<String> mutableState16 = mutableState9;
                    McpConnectorState mcpConnectorState = connector;
                    MutableState<Map<String, String>> mutableState17 = mutableState8;
                    String str7 = str2;
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierWindowInsetsPadding);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ControlsKt.m9138TopBar6oU6zVQ(mcpServerConfig5.getName(), MikaIcons.INSTANCE.getBack(), function0, StringResources_androidKt.stringResource(R.string.back, composer3, 0), false, null, null, 0L, 0L, null, composer3, 48, PointerIconCompat.TYPE_TEXT);
                    Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM685paddingVpY3zN4$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    float f = 8;
                    SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1800609583, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i6) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i6 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1800609583, i6, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpServerManageScreen.kt:95)");
                            }
                            ImageVector link = imageVector2;
                            if (link == null) {
                                link = MikaIcons.INSTANCE.getLink();
                            }
                            ImageVector imageVector3 = link;
                            String str8 = str5;
                            String str9 = str6;
                            McpHealth mcpHealth3 = mcpHealth2;
                            TileTone tileTone = (mcpHealth3 == null || !mcpHealth3.getOk()) ? TileTone.Neutral : TileTone.Ok;
                            String presetId2 = mcpServerConfig5.getPresetId();
                            RowsKt.m9161ListRowkE2Emc(imageVector3, str8, str9, true, 0L, tileTone, presetId2 != null ? mcpLogos2.m8085tileijrfgN4(presetId2) : null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(659762098, true, new AnonymousClass2(mcpServerConfig5, mcpServerStore), composer4, 54), composer4, 3072, 3072, 8080);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: McpServerManageScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                            final /* synthetic */ McpServerConfig $current;
                            final /* synthetic */ McpServerStore $store;

                            AnonymousClass2(McpServerConfig mcpServerConfig, McpServerStore mcpServerStore) {
                                this.$current = mcpServerConfig;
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
                                    ComposerKt.traceEventStart(659762098, i, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpServerManageScreen.kt:100)");
                                }
                                boolean enabled = this.$current.getEnabled();
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changedInstance(this.$current);
                                final McpServerStore mcpServerStore = this.$store;
                                final McpServerConfig mcpServerConfig = this.$current;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0052: CONSTRUCTOR (r1v1 'objRememberedValue' java.lang.Object) = 
                                          (r10v3 'mcpServerStore' com.wangzan101.mika.settings.McpServerStore A[DONT_INLINE])
                                          (r7v1 'mcpServerConfig' com.wangzan101.mika.settings.McpServerConfig A[DONT_INLINE])
                                         A[MD:(com.wangzan101.mika.settings.McpServerStore, com.wangzan101.mika.settings.McpServerConfig):void (m)] (LINE:101) call: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1$2$$ExternalSyntheticLambda0.<init>(com.wangzan101.mika.settings.McpServerStore, com.wangzan101.mika.settings.McpServerConfig):void type: CONSTRUCTOR in method: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1.2.invoke(androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, int):void, file: classes3.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1$2$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 25 more
                                        */
                                    /*
                                        this = this;
                                        java.lang.String r0 = "$this$ListRow"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                        r8 = r10 & 17
                                        r0 = 16
                                        if (r8 != r0) goto L16
                                        boolean r8 = r9.getSkipping()
                                        if (r8 != 0) goto L12
                                        goto L16
                                    L12:
                                        r9.skipToGroupEnd()
                                        goto L6f
                                    L16:
                                        boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                        if (r8 == 0) goto L25
                                        r8 = -1
                                        java.lang.String r0 = "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpServerManageScreen.kt:100)"
                                        r1 = 659762098(0x27532bb2, float:2.930582E-15)
                                        androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r8, r0)
                                    L25:
                                        com.wangzan101.mika.settings.McpServerConfig r8 = r7.$current
                                        boolean r0 = r8.getEnabled()
                                        r8 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                                        r9.startReplaceGroup(r8)
                                        com.wangzan101.mika.settings.McpServerStore r8 = r7.$store
                                        boolean r8 = r9.changedInstance(r8)
                                        com.wangzan101.mika.settings.McpServerConfig r10 = r7.$current
                                        boolean r10 = r9.changedInstance(r10)
                                        r8 = r8 | r10
                                        com.wangzan101.mika.settings.McpServerStore r10 = r7.$store
                                        com.wangzan101.mika.settings.McpServerConfig r7 = r7.$current
                                        java.lang.Object r1 = r9.rememberedValue()
                                        if (r8 != 0) goto L50
                                        androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.INSTANCE
                                        java.lang.Object r8 = r8.getEmpty()
                                        if (r1 != r8) goto L58
                                    L50:
                                        com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1$2$$ExternalSyntheticLambda0 r1 = new com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1$2$$ExternalSyntheticLambda0
                                        r1.<init>(r10, r7)
                                        r9.updateRememberedValue(r1)
                                    L58:
                                        kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                                        r9.endReplaceGroup()
                                        r5 = 0
                                        r6 = 12
                                        r2 = 0
                                        r3 = 0
                                        r4 = r9
                                        com.wangzan101.mika.ui.components.ControlsKt.MikaSwitch(r0, r1, r2, r3, r4, r5, r6)
                                        boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                        if (r7 == 0) goto L6f
                                        androidx.compose.runtime.ComposerKt.traceEventEnd()
                                    L6f:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$1.AnonymousClass2.invoke(androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, int):void");
                                }
                            }
                        }, composer3, 54), composer3, 54, 0);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1962351352, true, new McpServerManageScreenKt$McpServerManageScreen$1$1$1$2(mcpHealth2, mutableState10), composer3, 54), composer3, 48, 1);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-410696823, true, new McpServerManageScreenKt$McpServerManageScreen$1$1$1$3(mikaColors, coroutineScope2, mcpServerStore, mcpServerConfig5, z4, context2, list2, z3, function1, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15), composer3, 54), composer3, 48, 1);
                        composer3.startReplaceGroup(-176152952);
                        if (McpServerManageScreenKt.McpServerManageScreen$lambda$9(mutableState14) && (!list2.isEmpty() || (!z3 && Intrinsics.areEqual(mcpServerConfig5.getAuth(), HelperHandoff.KEY_TOKEN)))) {
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1835403052, true, new McpServerManageScreenKt$McpServerManageScreen$1$1$1$4(list2, mutableState16, mcpConnectorState, mcpServerConfig5, mutableState17, mcpServerStore, str7, mutableState14), composer3, 54), composer3, 48, 1);
                        }
                        composer3.endReplaceGroup();
                        composer3.startReplaceGroup(-176088475);
                        if (McpServerManageScreenKt.McpServerManageScreen$lambda$15(mutableState11)) {
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_testing, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer3, 48, 1572864, 65528);
                        }
                        composer3.endReplaceGroup();
                        composer3.startReplaceGroup(-176083606);
                        if (McpServerManageScreenKt.McpServerManageScreen$lambda$18(mutableState13)) {
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_signing_in, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer3, 48, 1572864, 65528);
                        }
                        composer3.endReplaceGroup();
                        String strMcpServerManageScreen$lambda$21 = McpServerManageScreenKt.McpServerManageScreen$lambda$21(mutableState12);
                        composer3.startReplaceGroup(-176078347);
                        if (strMcpServerManageScreen$lambda$21 != null) {
                            TextKt.m2375Text4IGK_g(strMcpServerManageScreen$lambda$21, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer3, 48, 1572864, 65528);
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, 48, 1);
                if (McpServerManageScreen$lambda$12(mutableState4)) {
                    composer2.startReplaceGroup(5004770);
                    Object objRememberedValue12 = composer2.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState4;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return McpServerManageScreenKt.McpServerManageScreen$lambda$34$lambda$33(mutableState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState = mutableState4;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableLambdaKt.rememberComposableLambda(1327854096, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt.McpServerManageScreen.3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i5) {
                            if ((i5 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1327854096, i5, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous> (McpServerManageScreen.kt:210)");
                            }
                            TextKt.m2375Text4IGK_g(mcpServerConfig4.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), ComposableSingletons$McpServerManageScreenKt.INSTANCE.m8060getLambda$1784880465$app_release(), ComposableLambdaKt.rememberComposableLambda(-602647730, true, new AnonymousClass4(store, mcpServerConfig4, onDeleted, mutableState), composer2, 54), ComposableLambdaKt.rememberComposableLambda(579585005, true, new AnonymousClass5(mutableState), composer2, 54), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return McpServerManageScreenKt.McpServerManageScreen$lambda$35(store, connector, config, onEdit, onDeleted, onBack, i, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean McpServerManageScreen$lambda$6(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void McpServerManageScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void McpServerManageScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean McpServerManageScreen$lambda$9(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        private static final boolean McpServerManageScreen$lambda$12(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void McpServerManageScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean McpServerManageScreen$lambda$15(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void McpServerManageScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean McpServerManageScreen$lambda$18(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void McpServerManageScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String McpServerManageScreen$lambda$21(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map<String, String> McpServerManageScreen$lambda$27(MutableState<Map<String, String>> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String McpServerManageScreen$lambda$30(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit McpServerManageScreen$lambda$34$lambda$33(MutableState mutableState) {
            McpServerManageScreen$lambda$13(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$4, reason: invalid class name */
        /* JADX INFO: compiled from: McpServerManageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $confirmingDelete$delegate;
            final /* synthetic */ McpServerConfig $current;
            final /* synthetic */ Function0<Unit> $onDeleted;
            final /* synthetic */ McpServerStore $store;

            AnonymousClass4(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, Function0<Unit> function0, MutableState<Boolean> mutableState) {
                this.$store = mcpServerStore;
                this.$current = mcpServerConfig;
                this.$onDeleted = function0;
                this.$confirmingDelete$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-602647730, i, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous> (McpServerManageScreen.kt:213)");
                }
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changedInstance(this.$current) | composer.changed(this.$onDeleted);
                final McpServerStore mcpServerStore = this.$store;
                final McpServerConfig mcpServerConfig = this.$current;
                final Function0<Unit> function0 = this.$onDeleted;
                final MutableState<Boolean> mutableState = this.$confirmingDelete$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServerManageScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mcpServerStore, mcpServerConfig, function0, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$McpServerManageScreenKt.INSTANCE.m8058getLambda$1335255567$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, Function0 function0, MutableState mutableState) {
                mcpServerStore.remove(mcpServerConfig.getId());
                McpServerManageScreenKt.McpServerManageScreen$lambda$13(mutableState, false);
                function0.invoke();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$5, reason: invalid class name */
        /* JADX INFO: compiled from: McpServerManageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $confirmingDelete$delegate;

            AnonymousClass5(MutableState<Boolean> mutableState) {
                this.$confirmingDelete$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                McpServerManageScreenKt.McpServerManageScreen$lambda$13(mutableState, false);
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(579585005, i, -1, "com.wangzan101.mika.mcp.ui.McpServerManageScreen.<anonymous> (McpServerManageScreen.kt:220)");
                }
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$confirmingDelete$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServerManageScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$McpServerManageScreenKt.INSTANCE.m8059getLambda$153022832$app_release(), composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        private static final List<McpServerConfig> McpServerManageScreen$lambda$2(State<? extends List<McpServerConfig>> state) {
            return state.getValue();
        }

        private static final Map<String, McpHealth> McpServerManageScreen$lambda$3(State<? extends Map<String, McpHealth>> state) {
            return state.getValue();
        }
    }
