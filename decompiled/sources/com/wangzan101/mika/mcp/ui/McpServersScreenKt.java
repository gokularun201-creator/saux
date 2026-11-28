package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpCatalog;
import com.wangzan101.mika.settings.McpHealth;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: McpServersScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aS\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0013X\u008a\u0084\u0002²\u0006\u0016\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"McpServersScreen", "", "store", "Lcom/wangzan101/mika/settings/McpServerStore;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/McpServerStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "McpServerList", "onBrowseCatalog", "onCustomServer", "onEdit", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/McpServerConfig;", "(Lcom/wangzan101/mika/settings/McpServerStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "route", "Lcom/wangzan101/mika/mcp/ui/McpRoute;", "editing", "servers", "", "health", "", "", "Lcom/wangzan101/mika/settings/McpHealth;", "refreshing", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpServersScreenKt {

    /* JADX INFO: compiled from: McpServersScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[McpRoute.values().length];
            try {
                iArr[McpRoute.List.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[McpRoute.Catalog.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[McpRoute.Connect.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[McpRoute.Manage.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[McpRoute.Custom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServerList$lambda$41(McpServerStore mcpServerStore, Function0 function0, Function0 function1, Function1 function2, Function0 function3, int i, Composer composer, int i2) {
        McpServerList(mcpServerStore, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$34(McpServerStore mcpServerStore, Function0 function0, int i, Composer composer, int i2) {
        McpServersScreen(mcpServerStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void McpServersScreen(final McpServerStore store, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-961255113);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-961255113, i2, -1, "com.wangzan101.mika.mcp.ui.McpServersScreen (McpServersScreen.kt:37)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new McpConnectorState(store, store.getCatalog(), coroutineScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final McpConnectorState mcpConnectorState = (McpConnectorState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(McpRoute.List, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            int i3 = WhenMappings.$EnumSwitchMapping$0[McpServersScreen$lambda$2(mutableState).ordinal()];
            if (i3 == 1) {
                composerStartRestartGroup.startReplaceGroup(-348182675);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$8$lambda$7(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                Function0 function0 = (Function0) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$10$lambda$9(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                Function0 function1 = (Function0) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return McpServersScreenKt.McpServersScreen$lambda$12$lambda$11(mutableState2, mutableState, (McpServerConfig) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                McpServerList(store, function0, function1, (Function1) objRememberedValue7, onBack, composerStartRestartGroup, (i2 & 14) | 3504 | ((i2 << 9) & 57344));
                composerStartRestartGroup.endReplaceGroup();
            } else if (i3 == 2) {
                composerStartRestartGroup.startReplaceGroup(-348172860);
                McpCatalog catalog = store.getCatalog();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(mcpConnectorState);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return McpServersScreenKt.McpServersScreen$lambda$14$lambda$13(mcpConnectorState, mutableState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                Function1 function2 = (Function1) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$16$lambda$15(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function3 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$18$lambda$17(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                McpCatalogScreenKt.McpCatalogScreen(catalog, function2, function3, (Function0) objRememberedValue10, composerStartRestartGroup, 3456);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i3 == 3) {
                composerStartRestartGroup.startReplaceGroup(-348163393);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(mcpConnectorState);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$20$lambda$19(mcpConnectorState, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                Function0 function4 = (Function0) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(mcpConnectorState);
                Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$22$lambda$21(mcpConnectorState, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                composerStartRestartGroup.endReplaceGroup();
                McpConnectScreenKt.McpConnectScreen(mcpConnectorState, function4, (Function0) objRememberedValue12, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i3 == 4) {
                composerStartRestartGroup.startReplaceGroup(2092076895);
                McpServerConfig mcpServerConfigMcpServersScreen$lambda$5 = McpServersScreen$lambda$5(mutableState2);
                if (mcpServerConfigMcpServersScreen$lambda$5 != null) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return McpServersScreenKt.McpServersScreen$lambda$29$lambda$24$lambda$23(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    Function0 function5 = (Function0) objRememberedValue13;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return McpServersScreenKt.McpServersScreen$lambda$29$lambda$26$lambda$25(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    Function0 function6 = (Function0) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return McpServersScreenKt.McpServersScreen$lambda$29$lambda$28$lambda$27(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    McpServerManageScreenKt.McpServerManageScreen(store, mcpConnectorState, mcpServerConfigMcpServersScreen$lambda$5, function5, function6, (Function0) objRememberedValue15, composerStartRestartGroup, (i2 & 14) | 224256);
                    Unit unit = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (i3 != 5) {
                    composerStartRestartGroup.startReplaceGroup(-348182682);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-348143194);
                McpServerConfig mcpServerConfigMcpServersScreen$lambda$6 = McpServersScreen$lambda$5(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$31$lambda$30(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                }
                Function0 function7 = (Function0) objRememberedValue16;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.McpServersScreen$lambda$33$lambda$32(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                }
                composerStartRestartGroup.endReplaceGroup();
                McpCustomServerScreenKt.McpCustomServerScreen(store, mcpServerConfigMcpServersScreen$lambda$6, function7, (Function0) objRememberedValue17, composerStartRestartGroup, (i2 & 14) | 3456);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpServersScreenKt.McpServersScreen$lambda$34(store, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final McpRoute McpServersScreen$lambda$2(MutableState<McpRoute> mutableState) {
        return mutableState.getValue();
    }

    private static final McpServerConfig McpServersScreen$lambda$5(MutableState<McpServerConfig> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$8$lambda$7(MutableState mutableState) {
        mutableState.setValue(McpRoute.Catalog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$10$lambda$9(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue(McpRoute.Custom);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$12$lambda$11(MutableState mutableState, MutableState mutableState2, McpServerConfig it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        mutableState2.setValue(McpRoute.Manage);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$14$lambda$13(McpConnectorState mcpConnectorState, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mcpConnectorState.openPreset(it);
        mutableState.setValue(McpRoute.Connect);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$16$lambda$15(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue(McpRoute.Custom);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$18$lambda$17(MutableState mutableState) {
        mutableState.setValue(McpRoute.List);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$20$lambda$19(McpConnectorState mcpConnectorState, MutableState mutableState) {
        mcpConnectorState.close();
        mutableState.setValue(McpRoute.List);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$22$lambda$21(McpConnectorState mcpConnectorState, MutableState mutableState) {
        mcpConnectorState.cancel();
        mutableState.setValue(McpRoute.Catalog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$29$lambda$24$lambda$23(MutableState mutableState) {
        mutableState.setValue(McpRoute.Custom);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$29$lambda$26$lambda$25(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue(McpRoute.List);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$29$lambda$28$lambda$27(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue(McpRoute.List);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$31$lambda$30(MutableState mutableState, MutableState mutableState2) {
        mutableState2.setValue(McpServersScreen$lambda$5(mutableState) == null ? McpRoute.List : McpRoute.Manage);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpServersScreen$lambda$33$lambda$32(MutableState mutableState, MutableState mutableState2) {
        mutableState2.setValue(McpServersScreen$lambda$5(mutableState) == null ? McpRoute.List : McpRoute.Manage);
        return Unit.INSTANCE;
    }

    private static final void McpServerList(final McpServerStore mcpServerStore, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super McpServerConfig, Unit> function2, final Function0<Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-179926033);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(mcpServerStore) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192;
        }
        if ((i2 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-179926033, i2, -1, "com.wangzan101.mika.mcp.ui.McpServerList (McpServersScreen.kt:88)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(mcpServerStore.getServers(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(mcpServerStore.getHealth(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue2 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue2).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = McpLogos.INSTANCE.load(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.mcp_servers_title, composerStartRestartGroup, 0), function3, null, null, null, ComposableLambdaKt.rememberComposableLambda(731071542, true, new AnonymousClass1(stateCollectAsState, function0, function1, function2, stateCollectAsState2, (McpLogos) objRememberedValue3, mcpServerStore, coroutineScope, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpServersScreenKt.McpServerList$lambda$41(mcpServerStore, function0, function1, function2, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpServerList$lambda$38(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpServerList$lambda$39(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpServersScreenKt$McpServerList$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpServersScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ State<Map<String, McpHealth>> $health$delegate;
        final /* synthetic */ McpLogos $logos;
        final /* synthetic */ Function0<Unit> $onBrowseCatalog;
        final /* synthetic */ Function0<Unit> $onCustomServer;
        final /* synthetic */ Function1<McpServerConfig, Unit> $onEdit;
        final /* synthetic */ MutableState<Boolean> $refreshing$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ State<List<McpServerConfig>> $servers$delegate;
        final /* synthetic */ McpServerStore $store;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(State<? extends List<McpServerConfig>> state, Function0<Unit> function0, Function0<Unit> function1, Function1<? super McpServerConfig, Unit> function2, State<? extends Map<String, McpHealth>> state2, McpLogos mcpLogos, McpServerStore mcpServerStore, CoroutineScope coroutineScope, MutableState<Boolean> mutableState) {
            this.$servers$delegate = state;
            this.$onBrowseCatalog = function0;
            this.$onCustomServer = function1;
            this.$onEdit = function2;
            this.$health$delegate = state2;
            this.$logos = mcpLogos;
            this.$store = mcpServerStore;
            this.$scope = coroutineScope;
            this.$refreshing$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpServersScreenKt$McpServerList$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: McpServersScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<Map<String, McpHealth>> $health$delegate;
            final /* synthetic */ McpLogos $logos;
            final /* synthetic */ Function1<McpServerConfig, Unit> $onEdit;
            final /* synthetic */ State<List<McpServerConfig>> $servers$delegate;
            final /* synthetic */ McpServerStore $store;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(State<? extends List<McpServerConfig>> state, Function1<? super McpServerConfig, Unit> function1, State<? extends Map<String, McpHealth>> state2, McpLogos mcpLogos, McpServerStore mcpServerStore) {
                this.$servers$delegate = state;
                this.$onEdit = function1;
                this.$health$delegate = state2;
                this.$logos = mcpLogos;
                this.$store = mcpServerStore;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5$lambda$4(Function1 function1, McpServerConfig mcpServerConfig) {
                function1.invoke(mcpServerConfig);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                String strStringResource;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(129007405, i, -1, "com.wangzan101.mika.mcp.ui.McpServerList.<anonymous>.<anonymous> (McpServersScreen.kt:110)");
                }
                List listMcpServerList$lambda$35 = McpServersScreenKt.McpServerList$lambda$35(this.$servers$delegate);
                final Function1<McpServerConfig, Unit> function1 = this.$onEdit;
                State<Map<String, McpHealth>> state = this.$health$delegate;
                McpLogos mcpLogos = this.$logos;
                McpServerStore mcpServerStore = this.$store;
                int i2 = 0;
                int i3 = 0;
                for (Object obj : listMcpServerList$lambda$35) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final McpServerConfig mcpServerConfig = (McpServerConfig) obj;
                    McpHealth mcpHealth = (McpHealth) McpServersScreenKt.McpServerList$lambda$36(state).get(mcpServerConfig.getId());
                    String command = Intrinsics.areEqual(mcpServerConfig.getTransport(), "stdio") ? mcpServerConfig.getCommand() : mcpServerConfig.getUrl();
                    String presetId = mcpServerConfig.getPresetId();
                    ImageVector imageVectorLogo = presetId != null ? mcpLogos.logo(presetId) : null;
                    if (imageVectorLogo == null) {
                        imageVectorLogo = MikaIcons.INSTANCE.getLink();
                    }
                    ImageVector imageVector = imageVectorLogo;
                    String name = mcpServerConfig.getName();
                    composer.startReplaceGroup(-577922087);
                    if (mcpHealth == null) {
                        strStringResource = null;
                    } else if (mcpHealth.getOk()) {
                        composer.startReplaceGroup(-162307004);
                        strStringResource = StringResources_androidKt.stringResource(R.string.mcp_servers_status_ok, new Object[]{Integer.valueOf(mcpHealth.getTools().size())}, composer, i2);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-162303955);
                        int i5 = R.string.mcp_servers_status_fail;
                        String message = mcpHealth.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        strStringResource = StringResources_androidKt.stringResource(i5, new Object[]{message}, composer, i2);
                        composer.endReplaceGroup();
                    }
                    composer.endReplaceGroup();
                    String str = strStringResource == null ? command : strStringResource;
                    String str2 = mcpHealth != null ? command : null;
                    int i6 = i3 == 0 ? 1 : i2;
                    String presetId2 = mcpServerConfig.getPresetId();
                    Color colorM8085tileijrfgN4 = presetId2 != null ? mcpLogos.m8085tileijrfgN4(presetId2) : null;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(function1) | composer.changedInstance(mcpServerConfig);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$McpServerList$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return McpServersScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$4(function1, mcpServerConfig);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    McpLogos mcpLogos2 = mcpLogos;
                    String str3 = str;
                    State<Map<String, McpHealth>> state2 = state;
                    RowsKt.m9161ListRowkE2Emc(imageVector, name, str3, i6, 0L, null, colorM8085tileijrfgN4, str2, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1212001572, true, new McpServersScreenKt$McpServerList$1$2$1$5(mcpServerConfig, mcpServerStore), composer, 54), composer, 0, 3072, 7472);
                    i3 = i4;
                    mcpLogos = mcpLogos2;
                    state = state2;
                    function1 = function1;
                    mcpServerStore = mcpServerStore;
                    i2 = i2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(CoroutineScope coroutineScope, MutableState mutableState, McpServerStore mcpServerStore) {
            McpServersScreenKt.McpServerList$lambda$39(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new McpServersScreenKt$McpServerList$1$3$1$1$1(mcpServerStore, mutableState, null), 3, null);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(731071542, i, -1, "com.wangzan101.mika.mcp.ui.McpServerList.<anonymous> (McpServersScreen.kt:97)");
            }
            if (McpServersScreenKt.McpServerList$lambda$35(this.$servers$delegate).isEmpty()) {
                composer.startReplaceGroup(-426796228);
                SurfacesKt.GroupCard(null, ComposableSingletons$McpServersScreenKt.INSTANCE.m8061getLambda$1993051804$app_release(), composer, 48, 1);
                float f = 12;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                Function0<Unit> function0 = this.$onBrowseCatalog;
                Function0<Unit> function1 = this.$onCustomServer;
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_catalog_browse, composer, 0), function0, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), null, ButtonSize.Medium, false, composer, CpioConstants.C_ISBLK, 40);
                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_catalog_custom_server, composer, 0), function1, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ButtonKind.Secondary, ButtonSize.Medium, false, composer, 27648, 32);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                i2 = 0;
            } else {
                composer.startReplaceGroup(-426072099);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(129007405, true, new AnonymousClass2(this.$servers$delegate, this.$onEdit, this.$health$delegate, this.$logos, this.$store), composer, 54), composer, 48, 1);
                float f2 = 12;
                Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                Function0<Unit> function2 = this.$onBrowseCatalog;
                final CoroutineScope coroutineScope = this.$scope;
                final McpServerStore mcpServerStore = this.$store;
                final MutableState<Boolean> mutableState = this.$refreshing$delegate;
                State<List<McpServerConfig>> state = this.$servers$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                i2 = 0;
                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_servers_add, composer, 0), function2, null, null, ButtonSize.Small, false, composer, CpioConstants.C_ISBLK, 44);
                String strStringResource = StringResources_androidKt.stringResource(McpServersScreenKt.McpServerList$lambda$38(mutableState) ? R.string.mcp_servers_testing : R.string.mcp_servers_refresh_all, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(mcpServerStore);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpServersScreenKt$McpServerList$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpServersScreenKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(coroutineScope, mutableState, mcpServerStore);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function3 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, function3, null, null, ButtonSize.Small, (McpServersScreenKt.McpServerList$lambda$38(mutableState) || McpServersScreenKt.McpServerList$lambda$35(state).isEmpty()) ? false : true, composer, CpioConstants.C_ISBLK, 12);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.mcp_servers_help, composer, i2), null, composer, i2, 2);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_help_text, composer, i2), PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), 0.0f, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<McpServerConfig> McpServerList$lambda$35(State<? extends List<McpServerConfig>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, McpHealth> McpServerList$lambda$36(State<? extends Map<String, McpHealth>> state) {
        return state.getValue();
    }
}
