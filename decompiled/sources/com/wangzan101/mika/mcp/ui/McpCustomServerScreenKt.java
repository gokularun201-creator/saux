package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.CheckboxKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: McpCustomServerScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u001a;\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a1\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a1\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\fX\u008a\u008e\u0002²\u0006\u001c\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0#0\"X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002"}, d2 = {"McpCustomServerScreen", "", "store", "Lcom/wangzan101/mika/settings/McpServerStore;", "initial", "Lcom/wangzan101/mika/settings/McpServerConfig;", "onSaved", "Lkotlin/Function0;", "onBack", "(Lcom/wangzan101/mika/settings/McpServerStore;Lcom/wangzan101/mika/settings/McpServerConfig;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "NumberField", "label", "", "value", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ToggleRow", TerminalActivity.EXTRA_TITLE, UiStates.CHECKED, "", "onChecked", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "name", ImagesContract.URL, HelperHandoff.KEY_TOKEN, "allowLocal", "trustAnnotations", "oauth", NotificationCompat.CATEGORY_TRANSPORT, "command", "allowlist", "headers", "", "Lkotlin/Pair;", "advanced", "timeout", "preview", "budget", "error", "testing", "signingIn", "savedId"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpCustomServerScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpCustomServerScreen$lambda$64(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        McpCustomServerScreen(mcpServerStore, mcpServerConfig, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberField$lambda$65(String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        NumberField(str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleRow$lambda$67(String str, boolean z, Function1 function1, int i, Composer composer, int i2) {
        ToggleRow(str, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void McpCustomServerScreen(final McpServerStore store, final McpServerConfig mcpServerConfig, final Function0<Unit> onSaved, final Function0<Unit> onBack, Composer composer, final int i) {
        Composer composer2;
        Long maxCostUnits;
        ArrayList arrayListEmptyList;
        Map<String, String> headers;
        List<String> allowedTools;
        String transport;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onSaved, "onSaved");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(187975614);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(mcpServerConfig) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSaved) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(187975614, i2, -1, "com.wangzan101.mika.mcp.ui.McpCustomServerScreen (McpCustomServerScreen.kt:58)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                String name = mcpServerConfig != null ? mcpServerConfig.getName() : null;
                if (name == null) {
                    name = "";
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                String url = mcpServerConfig != null ? mcpServerConfig.getUrl() : null;
                if (url == null) {
                    url = "";
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(url, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(mcpServerConfig != null && mcpServerConfig.getAllowLocalHttp()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(Intrinsics.areEqual(mcpServerConfig != null ? mcpServerConfig.getTrust() : null, "trust-annotations")), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(Intrinsics.areEqual(mcpServerConfig != null ? mcpServerConfig.getAuth() : null, "oauth")), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                if (mcpServerConfig == null || (transport = mcpServerConfig.getTransport()) == null) {
                    transport = "streamable-http";
                }
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(transport, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                String command = mcpServerConfig != null ? mcpServerConfig.getCommand() : null;
                if (command == null) {
                    command = "";
                }
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(command, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                String strJoinToString$default = (mcpServerConfig == null || (allowedTools = mcpServerConfig.getAllowedTools()) == null) ? null : CollectionsKt.joinToString$default(allowedTools, ", ", null, null, 0, null, null, 62, null);
                if (strJoinToString$default == null) {
                    strJoinToString$default = "";
                }
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(strJoinToString$default, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                if (mcpServerConfig == null || (headers = mcpServerConfig.getHeaders()) == null) {
                    arrayListEmptyList = null;
                } else {
                    ArrayList arrayList = new ArrayList(headers.size());
                    for (Map.Entry<String, String> entry : headers.entrySet()) {
                        arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue()));
                    }
                    arrayListEmptyList = arrayList;
                }
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(arrayListEmptyList, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(mcpServerConfig != null ? mcpServerConfig.getTimeoutSec() : 60), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            MutableState mutableState12 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(mcpServerConfig != null ? mcpServerConfig.getPreviewChars() : 4000), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            MutableState mutableState13 = (MutableState) objRememberedValue13;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                String string = (mcpServerConfig == null || (maxCostUnits = mcpServerConfig.getMaxCostUnits()) == null) ? null : maxCostUnits.toString();
                objRememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string != null ? string : "", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            MutableState mutableState14 = (MutableState) objRememberedValue14;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState15 = (MutableState) objRememberedValue15;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            MutableState mutableState16 = (MutableState) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            MutableState mutableState17 = (MutableState) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(mcpServerConfig != null ? mcpServerConfig.getId() : null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            MutableState mutableState18 = (MutableState) objRememberedValue18;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue19 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue19).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(-1534922116, true, new AnonymousClass1(mcpServerConfig, onBack, mutableState, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), store, coroutineScope, (Context) objConsume, StringResources_androidKt.stringResource(R.string.mcp_servers_sign_in_ok, composerStartRestartGroup, 0), CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.mcp_servers_transport_http, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.mcp_servers_transport_sse, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.mcp_servers_transport_stdio, composerStartRestartGroup, 0)}), CollectionsKt.listOf((Object[]) new String[]{"streamable-http", "http-sse", "stdio"}), mutableState7, mutableState8, mutableState2, mutableState6, mutableState3, mutableState4, mutableState10, mutableState9, mutableState5, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState16, mutableState17, mutableState18, StringResources_androidKt.stringResource(R.string.mcp_servers_sign_in, composerStartRestartGroup, 0), onSaved), composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpCustomServerScreenKt.McpCustomServerScreen$lambda$64(store, mcpServerConfig, onSaved, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpCustomServerScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCustomServerScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpCustomServerScreen$lambda$13(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCustomServerScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpCustomServerScreen$lambda$16(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCustomServerScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$22(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Pair<String, String>> McpCustomServerScreen$lambda$29(MutableState<List<Pair<String, String>>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpCustomServerScreen$lambda$32(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCustomServerScreen$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$35(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$38(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$41(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCustomServerScreen$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpCustomServerScreen$lambda$47(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCustomServerScreen$lambda$48(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpCustomServerScreen$lambda$50(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCustomServerScreen$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String McpCustomServerScreen$lambda$53(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final McpServerConfig McpCustomServerScreen$config(McpServerConfig mcpServerConfig, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<List<Pair<String, String>>> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12, MutableState<String> mutableState13) {
        String strMcpCustomServerScreen$lambda$53 = McpCustomServerScreen$lambda$53(mutableState);
        if (strMcpCustomServerScreen$lambda$53 == null) {
            strMcpCustomServerScreen$lambda$53 = mcpServerConfig != null ? mcpServerConfig.getId() : null;
            if (strMcpCustomServerScreen$lambda$53 == null) {
                strMcpCustomServerScreen$lambda$53 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(strMcpCustomServerScreen$lambda$53, "toString(...)");
            }
        }
        String str = strMcpCustomServerScreen$lambda$53;
        String string = StringsKt.trim((CharSequence) McpCustomServerScreen$lambda$1(mutableState2)).toString();
        String string2 = Intrinsics.areEqual(McpCustomServerScreen$lambda$19(mutableState3), "stdio") ? "" : StringsKt.trim((CharSequence) McpCustomServerScreen$lambda$4(mutableState4)).toString();
        boolean zMcpCustomServerScreen$lambda$10 = McpCustomServerScreen$lambda$10(mutableState5);
        String str2 = McpCustomServerScreen$lambda$13(mutableState6) ? "trust-annotations" : "restricted";
        String str3 = (!McpCustomServerScreen$lambda$16(mutableState7) || Intrinsics.areEqual(McpCustomServerScreen$lambda$19(mutableState3), "stdio")) ? HelperHandoff.KEY_TOKEN : "oauth";
        String strMcpCustomServerScreen$lambda$19 = McpCustomServerScreen$lambda$19(mutableState3);
        String string3 = Intrinsics.areEqual(McpCustomServerScreen$lambda$19(mutableState3), "stdio") ? StringsKt.trim((CharSequence) McpCustomServerScreen$lambda$22(mutableState8)).toString() : "";
        List listSplit$default = StringsKt.split$default((CharSequence) McpCustomServerScreen$lambda$25(mutableState9), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = !arrayList3.isEmpty() ? arrayList3 : null;
        List<Pair<String, String>> listMcpCustomServerScreen$lambda$29 = McpCustomServerScreen$lambda$29(mutableState10);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listMcpCustomServerScreen$lambda$29) {
            Pair pair = (Pair) obj2;
            if (!StringsKt.isBlank((CharSequence) pair.getFirst()) && !StringsKt.isBlank((CharSequence) pair.getSecond())) {
                arrayList5.add(obj2);
            }
        }
        ArrayList<Pair> arrayList6 = arrayList5;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList6, 10)), 16));
        for (Pair pair2 : arrayList6) {
            Pair pair3 = TuplesKt.to(StringsKt.trim((CharSequence) pair2.getFirst()).toString(), StringsKt.trim((CharSequence) pair2.getSecond()).toString());
            linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
        }
        Integer intOrNull = StringsKt.toIntOrNull(McpCustomServerScreen$lambda$35(mutableState11));
        int iCoerceAtLeast = intOrNull != null ? RangesKt.coerceAtLeast(intOrNull.intValue(), 1) : 60;
        Integer intOrNull2 = StringsKt.toIntOrNull(McpCustomServerScreen$lambda$38(mutableState12));
        return new McpServerConfig(str, string, string2, false, str2, iCoerceAtLeast, intOrNull2 != null ? RangesKt.coerceAtLeast(intOrNull2.intValue(), 0) : 4000, StringsKt.toLongOrNull(StringsKt.trim((CharSequence) McpCustomServerScreen$lambda$41(mutableState13)).toString()), zMcpCustomServerScreen$lambda$10, strMcpCustomServerScreen$lambda$19, string3, str3, (List) arrayList4, (Map) linkedHashMap, (String) null, (McpPreset) null, (Map) null, 114696, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpServerConfig McpCustomServerScreen$save(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<List<Pair<String, String>>> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<String> mutableState15) {
        Object objM8336addgIAlus;
        McpServerConfig mcpServerConfigMcpCustomServerScreen$config = McpCustomServerScreen$config(mcpServerConfig, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13);
        if (McpCustomServerScreen$lambda$53(mutableState) == null) {
            String strMcpCustomServerScreen$lambda$7 = McpCustomServerScreen$lambda$7(mutableState14);
            if (StringsKt.isBlank(strMcpCustomServerScreen$lambda$7)) {
                strMcpCustomServerScreen$lambda$7 = null;
            }
            objM8336addgIAlus = mcpServerStore.m8336addgIAlus(mcpServerConfigMcpCustomServerScreen$config, strMcpCustomServerScreen$lambda$7);
            if (Result.m9756isSuccessimpl(objM8336addgIAlus)) {
                mutableState.setValue(((McpServerConfig) objM8336addgIAlus).getId());
            }
        } else {
            Object objM8342updateIoAF18A = mcpServerStore.m8342updateIoAF18A(mcpServerConfigMcpCustomServerScreen$config);
            if (Result.m9756isSuccessimpl(objM8342updateIoAF18A)) {
                if (Intrinsics.areEqual(mcpServerConfigMcpCustomServerScreen$config.getTransport(), "stdio")) {
                    mcpServerStore.setToken(mcpServerConfigMcpCustomServerScreen$config.getId(), null);
                    mcpServerStore.clearOAuth(mcpServerConfigMcpCustomServerScreen$config.getId());
                } else if (Intrinsics.areEqual(mcpServerConfigMcpCustomServerScreen$config.getAuth(), "oauth")) {
                    mcpServerStore.setToken(mcpServerConfigMcpCustomServerScreen$config.getId(), null);
                } else {
                    mcpServerStore.clearOAuth(mcpServerConfigMcpCustomServerScreen$config.getId());
                    if (!StringsKt.isBlank(McpCustomServerScreen$lambda$7(mutableState14))) {
                        mcpServerStore.setToken(mcpServerConfigMcpCustomServerScreen$config.getId(), McpCustomServerScreen$lambda$7(mutableState14));
                    }
                }
            }
            objM8336addgIAlus = objM8342updateIoAF18A;
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM8336addgIAlus);
        if (thM9752exceptionOrNullimpl != null) {
            mutableState15.setValue(thM9752exceptionOrNullimpl.getMessage());
            return null;
        }
        mutableState15.setValue(null);
        return mcpServerConfigMcpCustomServerScreen$config;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpCustomServerScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $advanced$delegate;
        final /* synthetic */ MutableState<Boolean> $allowLocal$delegate;
        final /* synthetic */ MutableState<String> $allowlist$delegate;
        final /* synthetic */ MutableState<String> $budget$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<String> $command$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ MutableState<List<Pair<String, String>>> $headers$delegate;
        final /* synthetic */ McpServerConfig $initial;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ MutableState<Boolean> $oauth$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function0<Unit> $onSaved;
        final /* synthetic */ MutableState<String> $preview$delegate;
        final /* synthetic */ MutableState<String> $savedId$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ String $signInLabel;
        final /* synthetic */ String $signInOk;
        final /* synthetic */ MutableState<Boolean> $signingIn$delegate;
        final /* synthetic */ McpServerStore $store;
        final /* synthetic */ MutableState<Boolean> $testing$delegate;
        final /* synthetic */ MutableState<String> $timeout$delegate;
        final /* synthetic */ MutableState<String> $token$delegate;
        final /* synthetic */ MutableState<String> $transport$delegate;
        final /* synthetic */ List<String> $transportIds;
        final /* synthetic */ List<String> $transportLabels;
        final /* synthetic */ MutableState<Boolean> $trustAnnotations$delegate;
        final /* synthetic */ MutableState<String> $url$delegate;

        AnonymousClass1(McpServerConfig mcpServerConfig, Function0<Unit> function0, MutableState<String> mutableState, MikaColors mikaColors, McpServerStore mcpServerStore, CoroutineScope coroutineScope, Context context, String str, List<String> list, List<String> list2, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<List<Pair<String, String>>> mutableState8, MutableState<String> mutableState9, MutableState<Boolean> mutableState10, MutableState<Boolean> mutableState11, MutableState<String> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<String> mutableState15, MutableState<Boolean> mutableState16, MutableState<Boolean> mutableState17, MutableState<String> mutableState18, String str2, Function0<Unit> function1) {
            this.$initial = mcpServerConfig;
            this.$onBack = function0;
            this.$name$delegate = mutableState;
            this.$c = mikaColors;
            this.$store = mcpServerStore;
            this.$scope = coroutineScope;
            this.$context = context;
            this.$signInOk = str;
            this.$transportLabels = list;
            this.$transportIds = list2;
            this.$transport$delegate = mutableState2;
            this.$command$delegate = mutableState3;
            this.$url$delegate = mutableState4;
            this.$oauth$delegate = mutableState5;
            this.$token$delegate = mutableState6;
            this.$allowLocal$delegate = mutableState7;
            this.$headers$delegate = mutableState8;
            this.$allowlist$delegate = mutableState9;
            this.$trustAnnotations$delegate = mutableState10;
            this.$advanced$delegate = mutableState11;
            this.$timeout$delegate = mutableState12;
            this.$preview$delegate = mutableState13;
            this.$budget$delegate = mutableState14;
            this.$error$delegate = mutableState15;
            this.$testing$delegate = mutableState16;
            this.$signingIn$delegate = mutableState17;
            this.$savedId$delegate = mutableState18;
            this.$signInLabel = str2;
            this.$onSaved = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$3$lambda$2(CoroutineScope coroutineScope, McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, MutableState mutableState13, MutableState mutableState14, MutableState mutableState15, MutableState mutableState16, Context context, String str) {
            McpServerConfig mcpServerConfigMcpCustomServerScreen$save = McpCustomServerScreenKt.McpCustomServerScreen$save(mcpServerStore, mcpServerConfig, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15);
            if (mcpServerConfigMcpCustomServerScreen$save == null) {
                return Unit.INSTANCE;
            }
            McpCustomServerScreenKt.McpCustomServerScreen$lambda$51(mutableState16, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$6$1$1(mcpServerStore, mcpServerConfigMcpCustomServerScreen$save, context, mutableState16, str, mutableState15, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(CoroutineScope coroutineScope, McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, MutableState mutableState13, MutableState mutableState14, MutableState mutableState15, MutableState mutableState16) {
            McpServerConfig mcpServerConfigMcpCustomServerScreen$save = McpCustomServerScreenKt.McpCustomServerScreen$save(mcpServerStore, mcpServerConfig, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15);
            if (mcpServerConfigMcpCustomServerScreen$save == null) {
                return Unit.INSTANCE;
            }
            McpCustomServerScreenKt.McpCustomServerScreen$lambda$48(mutableState16, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$8$1$1$1(mcpServerStore, mcpServerConfigMcpCustomServerScreen$save, mutableState16, mutableState15, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(Function0 function0, McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, MutableState mutableState13, MutableState mutableState14, MutableState mutableState15) {
            if (McpCustomServerScreenKt.McpCustomServerScreen$save(mcpServerStore, mcpServerConfig, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15) != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v5 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final void invoke(androidx.compose.foundation.layout.BoxScope r80, androidx.compose.runtime.Composer r81, int r82) {
            /*
                Method dump skipped, instruction units count: 1886
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt.AnonymousClass1.invoke(androidx.compose.foundation.layout.BoxScope, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NumberField(final String str, final String str2, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1434988153);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1434988153, i2, -1, "com.wangzan101.mika.mcp.ui.NumberField (McpCustomServerScreen.kt:256)");
            }
            int i3 = i2 >> 3;
            composer2 = composerStartRestartGroup;
            TextFieldsKt.MikaTextField(str2, function1, PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(6)), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(475818257, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt.NumberField.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(475818257, i4, -1, "com.wangzan101.mika.mcp.ui.NumberField.<anonymous> (McpCustomServerScreen.kt:258)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, composer2, (i3 & 14) | 1573248 | (i3 & 112), 12779520, 884664);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpCustomServerScreenKt.NumberField$lambda$65(str, str2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ToggleRow(final String str, final boolean z, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1285102813);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1285102813, i3, -1, "com.wangzan101.mika.mcp.ui.ToggleRow (McpCustomServerScreen.kt:265)");
            }
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(6));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            CheckboxKt.Checkbox(z, function1, null, false, null, null, composerStartRestartGroup, (i3 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 60);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 48, 0, 131068);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpCustomServerScreenKt.ToggleRow$lambda$67(str, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
