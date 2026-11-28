package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpPackageSpec;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.cap.mcp.McpPresetField;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpConnectScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001aO\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002"}, d2 = {"McpConnectScreen", "", "connector", "Lcom/wangzan101/mika/mcp/ui/McpConnectorState;", "onDone", "Lkotlin/Function0;", "onBack", "(Lcom/wangzan101/mika/mcp/ui/McpConnectorState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ConnectForm", "preset", "Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "form", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Form;", "langTag", "", "openBrowser", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/core/cap/mcp/McpPreset;Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Form;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/mcp/ui/McpConnectorState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ConnectSuccess", "tools", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "stage", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage;", "showTools", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpConnectScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectForm$lambda$5(McpPreset mcpPreset, McpConnectStage.Form form, String str, Function1 function1, McpConnectorState mcpConnectorState, Function0 function0, int i, Composer composer, int i2) {
        ConnectForm(mcpPreset, form, str, function1, mcpConnectorState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectSuccess$lambda$9(List list, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ConnectSuccess(list, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpConnectScreen$lambda$4(McpConnectorState mcpConnectorState, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        McpConnectScreen(mcpConnectorState, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void McpConnectScreen(final McpConnectorState connector, final Function0<Unit> onDone, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(connector, "connector");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1119618803);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(connector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDone) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1119618803, i2, -1, "com.wangzan101.mika.mcp.ui.McpConnectScreen (McpConnectScreen.kt:53)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(connector.getStage(), null, composerStartRestartGroup, 0, 1);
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
            String str = (String) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpConnectScreenKt.McpConnectScreen$lambda$3$lambda$2(context, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            McpConnectStage mcpConnectStageMcpConnectScreen$lambda$0 = McpConnectScreen$lambda$0(stateCollectAsState);
            if (Intrinsics.areEqual(mcpConnectStageMcpConnectScreen$lambda$0, McpConnectStage.Browsing.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(2083142225);
                composerStartRestartGroup.endReplaceGroup();
            } else if (mcpConnectStageMcpConnectScreen$lambda$0 instanceof McpConnectStage.Form) {
                composerStartRestartGroup.startReplaceGroup(2083143566);
                McpConnectStage.Form form = (McpConnectStage.Form) mcpConnectStageMcpConnectScreen$lambda$0;
                ConnectForm(form.getPreset(), form, str, function1, connector, onBack, composerStartRestartGroup, ((i2 << 12) & 57344) | ((i2 << 9) & 458752));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(mcpConnectStageMcpConnectScreen$lambda$0 instanceof McpConnectStage.Connected)) {
                    composerStartRestartGroup.startReplaceGroup(2083140583);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(2083146932);
                ConnectSuccess(((McpConnectStage.Connected) mcpConnectStageMcpConnectScreen$lambda$0).getTools(), onDone, onBack, composerStartRestartGroup, i2 & PointerIconCompat.TYPE_TEXT);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpConnectScreenKt.McpConnectScreen$lambda$4(connector, onDone, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpConnectScreen$lambda$3$lambda$2(Context context, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(link)).addCategory("android.intent.category.BROWSABLE").addFlags(268435456));
        return Unit.INSTANCE;
    }

    private static final void ConnectForm(final McpPreset mcpPreset, final McpConnectStage.Form form, final String str, final Function1<? super String, Unit> function1, final McpConnectorState mcpConnectorState, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1495839836);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(mcpPreset) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(form) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(mcpConnectorState) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((74899 & i2) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1495839836, i2, -1, "com.wangzan101.mika.mcp.ui.ConnectForm (McpConnectScreen.kt:80)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String strOf = McpCategory.INSTANCE.of(mcpPreset);
            if (Intrinsics.areEqual(mcpPreset.getTransport(), "stdio")) {
                i3 = R.string.mcp_connect_auth_stdio;
            } else if (Intrinsics.areEqual(mcpPreset.getAuth(), "oauth")) {
                i3 = R.string.mcp_connect_auth_oauth;
            } else {
                i3 = Intrinsics.areEqual(mcpPreset.getAuth(), "fields") ? R.string.mcp_connect_auth_fields : R.string.mcp_connect_auth_none;
            }
            String strStringResource = StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0);
            McpPackageSpec packageSpec = mcpPreset.getPackageSpec();
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(310756762, true, new AnonymousClass1(mcpPreset, function0, form.getNeedsPackageConsent() && packageSpec != null, form, form.getConnecting(), colors, strOf, strStringResource, str, mcpConnectorState, packageSpec, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpConnectScreenKt.ConnectForm$lambda$5(mcpPreset, form, str, function1, mcpConnectorState, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ConnectForm$value(McpConnectStage.Form form, McpPresetField mcpPresetField) {
        String str;
        if (mcpPresetField.getSecret()) {
            str = form.getSecretValues().get(mcpPresetField.getId());
            if (str == null) {
                return "";
            }
        } else {
            str = form.getValues().get(mcpPresetField.getId());
            if (str == null) {
                return "";
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpConnectScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ String $authLabel;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ String $category;
        final /* synthetic */ boolean $connecting;
        final /* synthetic */ McpConnectorState $connector;
        final /* synthetic */ McpConnectStage.Form $form;
        final /* synthetic */ String $langTag;
        final /* synthetic */ boolean $needsConsent;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function1<String, Unit> $openBrowser;
        final /* synthetic */ McpPreset $preset;
        final /* synthetic */ McpPackageSpec $spec;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(McpPreset mcpPreset, Function0<Unit> function0, boolean z, McpConnectStage.Form form, boolean z2, MikaColors mikaColors, String str, String str2, String str3, McpConnectorState mcpConnectorState, McpPackageSpec mcpPackageSpec, Function1<? super String, Unit> function1) {
            this.$preset = mcpPreset;
            this.$onBack = function0;
            this.$needsConsent = z;
            this.$form = form;
            this.$connecting = z2;
            this.$c = mikaColors;
            this.$category = str;
            this.$authLabel = str2;
            this.$langTag = str3;
            this.$connector = mcpConnectorState;
            this.$spec = mcpPackageSpec;
            this.$openBrowser = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(McpConnectorState mcpConnectorState) {
            mcpConnectorState.cancel();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(boolean z, McpConnectorState mcpConnectorState, McpPreset mcpPreset, Function1 function1) {
            if (z) {
                mcpConnectorState.confirmPackage();
            } else if (Intrinsics.areEqual(mcpPreset.getAuth(), "oauth")) {
                mcpConnectorState.authorize(function1);
            } else {
                mcpConnectorState.connect();
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:88:0x05b6  */
        /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
        public final void invoke(BoxScope PageBackground, Composer composer, int i) {
            McpConnectStage.Form form;
            final McpConnectorState mcpConnectorState;
            int i2;
            final McpPreset mcpPreset;
            Function1<String, Unit> function1;
            McpPreset mcpPreset2;
            Composer composer2;
            Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(310756762, i, -1, "com.wangzan101.mika.mcp.ui.ConnectForm.<anonymous> (McpConnectScreen.kt:99)");
            }
            Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer, 6)), WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composer, 6));
            final McpPreset mcpPreset3 = this.$preset;
            Function0<Unit> function0 = this.$onBack;
            final boolean z = this.$needsConsent;
            McpConnectStage.Form form2 = this.$form;
            boolean z2 = this.$connecting;
            MikaColors mikaColors = this.$c;
            final String str = this.$category;
            final String str2 = this.$authLabel;
            final String str3 = this.$langTag;
            McpConnectorState mcpConnectorState2 = this.$connector;
            final McpPackageSpec mcpPackageSpec = this.$spec;
            final Function1<String, Unit> function2 = this.$openBrowser;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierWindowInsetsPadding);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ControlsKt.m9138TopBar6oU6zVQ(mcpPreset3.getName(), MikaIcons.INSTANCE.getBack(), function0, StringResources_androidKt.stringResource(R.string.back, composer, 0), false, null, null, 0L, 0L, null, composer, 48, PointerIconCompat.TYPE_TEXT);
            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            float f = 8;
            SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(2071831577, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1$1$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer3, int i3) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2071831577, i3, -1, "com.wangzan101.mika.mcp.ui.ConnectForm.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpConnectScreen.kt:105)");
                    }
                    RowsKt.m9161ListRowkE2Emc(McpCategory.INSTANCE.icon(str), str2, mcpPreset3.getSummary().resolve(str3), true, 0L, null, null, null, 0L, null, null, 0, null, null, composer3, 3072, 0, 16368);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 54, 0);
            composer.startReplaceGroup(-623228877);
            if (mcpPreset3.getFields().isEmpty()) {
                form = form2;
                mcpConnectorState = mcpConnectorState2;
            } else {
                form = form2;
                mcpConnectorState = mcpConnectorState2;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1806029108, true, new McpConnectScreenKt$ConnectForm$1$1$1$2(mcpPreset3, str3, mcpConnectorState, form), composer, 54), composer, 48, 1);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-623204633);
            if (z) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-946194325, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1$1$1$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer3, int i3) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i3 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-946194325, i3, -1, "com.wangzan101.mika.mcp.ui.ConnectForm.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpConnectScreen.kt:126)");
                        }
                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getDownload(), StringResources_androidKt.stringResource(R.string.mcp_connect_package_title, composer3, 0), mcpPackageSpec.getName() + StringUtils.SPACE + mcpPackageSpec.getVersion(), true, 0L, TileTone.Warn, null, null, 0L, null, null, 0, null, null, composer3, 199686, 0, 16336);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_connect_package_body, new Object[]{mcpPackageSpec.getName(), mcpPackageSpec.getVersion(), mcpPackageSpec.getSource()}, composer3, 0), null, 0L, composer3, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 48, 1);
            }
            composer.endReplaceGroup();
            if (z) {
                i2 = R.string.mcp_connect_package_confirm;
            } else if (Intrinsics.areEqual(mcpPreset3.getAuth(), "oauth")) {
                i2 = R.string.mcp_connect_authorize;
            } else {
                i2 = form.getError() != null ? R.string.mcp_connect_retry : R.string.mcp_connect_connect;
            }
            String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (z2) {
                composer.startReplaceGroup(538385031);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_connect_cancel, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(mcpConnectorState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpConnectScreenKt.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(mcpConnectorState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                mcpPreset = mcpPreset3;
                ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ButtonKind.Secondary, null, false, composer, 3072, 48);
                composer.endReplaceGroup();
                function1 = function2;
            } else {
                mcpPreset = mcpPreset3;
                composer.startReplaceGroup(538578998);
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(z) | composer.changedInstance(mcpConnectorState) | composer.changedInstance(mcpPreset) | composer.changed(function2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectForm$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpConnectScreenKt.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(z, mcpConnectorState, mcpPreset, function2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                function1 = function2;
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue2, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "mcp-connect-action"), null, null, false, composer, 0, 56);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (!z2) {
                mcpPreset2 = mcpPreset;
                if (form.getError() != null) {
                    composer.startReplaceGroup(-2137374435);
                    TextKt.m2375Text4IGK_g(form.getError(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
                    composer.endReplaceGroup();
                } else {
                    composer2 = composer;
                    composer2.startReplaceGroup(-2137252388);
                    composer.endReplaceGroup();
                }
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.mcp_connect_about, composer2, 0), null, composer2, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1086907920, true, new McpConnectScreenKt$ConnectForm$1$1$1$5(mikaColors, function1, mcpPreset2), composer2, 54), composer2, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_connect_data_note, composer2, 0), null, 0L, composer, 0, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer.startReplaceGroup(-2137634928);
            mcpPreset2 = mcpPreset;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_connect_connecting, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
            composer.endReplaceGroup();
            composer2 = composer;
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.mcp_connect_about, composer2, 0), null, composer2, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1086907920, true, new McpConnectScreenKt$ConnectForm$1$1$1$5(mikaColors, function1, mcpPreset2), composer2, 54), composer2, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_connect_data_note, composer2, 0), null, 0L, composer, 0, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void ConnectSuccess(final List<String> list, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-912021650);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-912021650, i2, -1, "com.wangzan101.mika.mcp.ui.ConnectSuccess (McpConnectScreen.kt:188)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(-651874132, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt.ConnectSuccess.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                    invoke(boxScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxScope PageBackground, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-651874132, i3, -1, "com.wangzan101.mika.mcp.ui.ConnectSuccess.<anonymous> (McpConnectScreen.kt:191)");
                    }
                    Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer2, 6));
                    Function0<Unit> function2 = function1;
                    Function0<Unit> function3 = function0;
                    final List<String> list2 = list;
                    MutableState<Boolean> mutableState2 = mutableState;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierWindowInsetsPadding);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ControlsKt.m9138TopBar6oU6zVQ(StringResources_androidKt.stringResource(R.string.mcp_connect_success_title, composer2, 0), MikaIcons.INSTANCE.getBack(), function2, StringResources_androidKt.stringResource(R.string.back, composer2, 0), false, null, null, 0L, 0L, null, composer2, 48, PointerIconCompat.TYPE_TEXT);
                    Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM685paddingVpY3zN4$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1325479125, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$ConnectSuccess$1$1$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer3, int i4) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1325479125, i4, -1, "com.wangzan101.mika.mcp.ui.ConnectSuccess.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpConnectScreen.kt:197)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getCheck(), StringResources_androidKt.stringResource(R.string.mcp_connect_success_title, composer3, 0), StringResources_androidKt.stringResource(R.string.mcp_connect_success_tools, new Object[]{Integer.valueOf(list2.size())}, composer3, 0), true, 0L, TileTone.Ok, null, null, 0L, null, null, 0, null, null, composer3, 199686, 0, 16336);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 54, 0);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(769108258, true, new McpConnectScreenKt$ConnectSuccess$1$1$1$2(list2, mutableState2), composer2, 54), composer2, 48, 1);
                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_connect_done, composer2, 0), function3, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null), null, null, false, composer2, 384, 56);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpConnectScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpConnectScreenKt.ConnectSuccess$lambda$9(list, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ConnectSuccess$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConnectSuccess$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final McpConnectStage McpConnectScreen$lambda$0(State<? extends McpConnectStage> state) {
        return state.getValue();
    }
}
