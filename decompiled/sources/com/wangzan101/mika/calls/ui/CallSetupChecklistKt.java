package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallRuntimeState;
import com.wangzan101.mika.calls.CallVoiceStage;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallSetupChecklist.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\u0002H\u0002\u001a\f\u0010\r\u001a\u00020\u000e*\u00020\u0002H\u0002\u001a9\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014H\u0001¢\u0006\u0002\u0010\u0015\u001a\u009f\u0001\u0010\u0016\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014H\u0001¢\u0006\u0002\u0010\"\u001a\u001f\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\u0010(\u001a\f\u0010)\u001a\u00020\u000e*\u00020%H\u0002¨\u0006*"}, d2 = {"callSetupMissing", "", "Lcom/wangzan101/mika/calls/ui/CallSetupStep;", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "state", "Lcom/wangzan101/mika/calls/CallRuntimeState;", "device", "Lcom/wangzan101/mika/calls/ui/CallDeviceReadiness;", "voiceReady", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", TerminalActivity.EXTRA_TITLE, "", "CallReadyCard", "", "missing", "standby", "onOpen", "Lkotlin/Function0;", "(Ljava/util/List;Lcom/wangzan101/mika/calls/CallConfig;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CallChecklistPage", "Lcom/wangzan101/mika/calls/ui/CallDeviceControls;", "voiceSummary", "", "canConfigure", "canStartStandby", "onBack", "onVoice", "onPrepare", "onHelper", "onAudio", "onStartStandby", "(Ljava/util/List;Lcom/wangzan101/mika/calls/CallConfig;Lcom/wangzan101/mika/calls/CallRuntimeState;Lcom/wangzan101/mika/calls/ui/CallDeviceControls;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CallVoiceStageRow", "stage", "Lcom/wangzan101/mika/calls/CallVoiceStage;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/wangzan101/mika/calls/CallVoiceStage;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "label", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallSetupChecklistKt {

    /* JADX INFO: compiled from: CallSetupChecklist.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CallSetupStep.values().length];
            try {
                iArr[CallSetupStep.Voice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallSetupStep.Phone.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallSetupStep.Helper.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CallSetupStep.Audio.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CallSetupStep.Standby.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CallVoiceStage.values().length];
            try {
                iArr2[CallVoiceStage.Listening.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CallVoiceStage.Thinking.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CallVoiceStage.Speaking.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallChecklistPage$lambda$2(List list, CallConfig callConfig, CallRuntimeState callRuntimeState, CallDeviceControls callDeviceControls, String str, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i, int i2, Composer composer, int i3) {
        CallChecklistPage(list, callConfig, callRuntimeState, callDeviceControls, str, z, z2, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallReadyCard$lambda$1(List list, CallConfig callConfig, boolean z, Function0 function0, int i, Composer composer, int i2) {
        CallReadyCard(list, callConfig, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceStageRow$lambda$7(CallVoiceStage callVoiceStage, Modifier modifier, int i, int i2, Composer composer, int i3) {
        CallVoiceStageRow(callVoiceStage, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<CallSetupStep> callSetupMissing(CallConfig config, CallRuntimeState state, CallDeviceReadiness device, boolean z) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(device, "device");
        EnumEntries<CallSetupStep> entries = CallSetupStep.getEntries();
        ArrayList arrayList = new ArrayList();
        for (CallSetupStep callSetupStep : entries) {
            int i = WhenMappings.$EnumSwitchMapping$0[callSetupStep.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (!config.getAudioVerified()) {
                                arrayList.add(callSetupStep);
                            }
                        } else {
                            if (i != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (config.getAutoAnswer() && (!device.getStandbyNotificationsAllowed() || device.getBatteryPolicy() == CallBatteryPolicy.Restricted)) {
                                arrayList.add(callSetupStep);
                            }
                        }
                    } else if (!state.getShellConnected()) {
                        arrayList.add(callSetupStep);
                    }
                } else if (!config.getEnabled() || !device.getPhoneAllowed() || !device.getCallNotificationsAllowed() || !state.getPrepared()) {
                    arrayList.add(callSetupStep);
                }
            } else if (!z) {
                arrayList.add(callSetupStep);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector icon(CallSetupStep callSetupStep) {
        int i = WhenMappings.$EnumSwitchMapping$0[callSetupStep.ordinal()];
        if (i == 1) {
            return MikaIcons.INSTANCE.getMic();
        }
        if (i == 2) {
            return MikaIcons.INSTANCE.getPhone();
        }
        if (i == 3) {
            return MikaIcons.INSTANCE.getLink();
        }
        if (i == 4) {
            return MikaIcons.INSTANCE.getSound();
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return MikaIcons.INSTANCE.getShield();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int title(CallSetupStep callSetupStep) {
        int i = WhenMappings.$EnumSwitchMapping$0[callSetupStep.ordinal()];
        if (i == 1) {
            return R.string.calls_step_voice;
        }
        if (i == 2) {
            return R.string.calls_step_phone;
        }
        if (i == 3) {
            return R.string.calls_helper_name;
        }
        if (i == 4) {
            return R.string.calls_step_audio;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.calls_step_standby;
    }

    public static final void CallReadyCard(final List<? extends CallSetupStep> missing, final CallConfig config, final boolean z, final Function0<Unit> onOpen, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(missing, "missing");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer composerStartRestartGroup = composer.startRestartGroup(-104660000);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(missing) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(config) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpen) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-104660000, i2, -1, "com.wangzan101.mika.calls.ui.CallReadyCard (CallSetupChecklist.kt:76)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            final boolean zIsEmpty = missing.isEmpty();
            SurfacesKt.MikaCard(TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(10), 7, null), "call-ready-card"), null, ComposableLambdaKt.rememberComposableLambda(-1702320961, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt.CallReadyCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MikaCard, Composer composer2, int i3) {
                    String strStringResource;
                    String strStringResource2;
                    Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1702320961, i3, -1, "com.wangzan101.mika.calls.ui.CallReadyCard.<anonymous> (CallSetupChecklist.kt:80)");
                    }
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), zIsEmpty ? colors.getSurface() : colors.getWarnSoft(), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(14));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    boolean z2 = zIsEmpty;
                    Function0<Unit> function0 = onOpen;
                    List<CallSetupStep> list = missing;
                    MikaColors mikaColors = colors;
                    boolean z3 = z;
                    CallConfig callConfig = config;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684paddingVpY3zN4);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composer2.startReplaceGroup(-2079569909);
                    if (z2) {
                        RowsKt.m9159IconTilegKt5lHk(MikaIcons.INSTANCE.getCheck(), TileTone.Ok, null, composer2, 54, 4);
                    }
                    composer2.endReplaceGroup();
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(3));
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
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
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    if (z2) {
                        composer2.startReplaceGroup(-793685425);
                        strStringResource = StringResources_androidKt.stringResource(R.string.calls_ready_title, composer2, 0);
                    } else {
                        composer2.startReplaceGroup(-793683873);
                        strStringResource = StringResources_androidKt.stringResource(R.string.calls_ready_missing, new Object[]{Integer.valueOf(list.size())}, composer2, 0);
                    }
                    composer2.endReplaceGroup();
                    TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, z2 ? mikaColors.getInk() : mikaColors.getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer2, 0, 1572864, 65530);
                    if (!z2) {
                        composer2.startReplaceGroup(-793670536);
                        List<CallSetupStep> list2 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (CallSetupStep callSetupStep : list2) {
                            arrayList.add(StringResources_androidKt.stringResource(callSetupStep == CallSetupStep.Voice ? R.string.calls_step_voice_missing : CallSetupChecklistKt.title(callSetupStep), composer2, 0));
                        }
                        strStringResource2 = CollectionsKt.joinToString$default(arrayList, " · ", null, null, 0, null, null, 62, null);
                        composer2.endReplaceGroup();
                    } else if (z3) {
                        composer2.startReplaceGroup(-793668720);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_ready_standby, new Object[]{Integer.valueOf(callConfig.getAutoAnswerDelaySeconds())}, composer2, 0);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-793665296);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_ready_manual, composer2, 0);
                        composer2.endReplaceGroup();
                    }
                    TextKt.m2375Text4IGK_g(strStringResource2, (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 0, 1572864, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(z2 ? R.string.calls_ready_view : R.string.calls_ready_finish, composer2, 0), function0, TestTagKt.testTag(Modifier.INSTANCE, "call-ready-open"), z2 ? ButtonKind.Tonal : ButtonKind.Primary, ButtonSize.Small, false, composer2, 24960, 32);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSetupChecklistKt.CallReadyCard$lambda$1(missing, config, z, onOpen, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void CallChecklistPage(final List<? extends CallSetupStep> missing, final CallConfig config, final CallRuntimeState state, final CallDeviceControls device, final String voiceSummary, final boolean z, final boolean z2, final Function0<Unit> onBack, final Function0<Unit> onVoice, final Function0<Unit> onPrepare, final Function0<Unit> onHelper, final Function0<Unit> onAudio, final Function0<Unit> onStartStandby, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        Intrinsics.checkNotNullParameter(missing, "missing");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(voiceSummary, "voiceSummary");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onVoice, "onVoice");
        Intrinsics.checkNotNullParameter(onPrepare, "onPrepare");
        Intrinsics.checkNotNullParameter(onHelper, "onHelper");
        Intrinsics.checkNotNullParameter(onAudio, "onAudio");
        Intrinsics.checkNotNullParameter(onStartStandby, "onStartStandby");
        Composer composerStartRestartGroup = composer.startRestartGroup(-572672646);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(missing) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(config) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(state) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(device) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changed(voiceSummary) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onVoice) ? 67108864 : 33554432;
        }
        if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPrepare) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(onHelper) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onAudio) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onStartStandby) ? 256 : 128;
        }
        int i5 = i4;
        if ((i3 & 306783379) != 306783378 || (i5 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-572672646, i3, i5, "com.wangzan101.mika.calls.ui.CallChecklistPage (CallSetupChecklist.kt:116)");
            }
            final CallDeviceReadiness readiness = device.getReadiness();
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(StringResources_androidKt.stringResource(R.string.calls_checklist_title, composerStartRestartGroup, 0), onBack, ComposableLambdaKt.rememberComposableLambda(-816009576, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt.CallChecklistPage.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i6) {
                    String backgroundStandbyBlockedReason;
                    if ((i6 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-816009576, i6, -1, "com.wangzan101.mika.calls.ui.CallChecklistPage.<anonymous> (CallSetupChecklist.kt:119)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_checklist_lead, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 48, 1572864, 65528);
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-checklist");
                    final List<CallSetupStep> list = missing;
                    final String str = voiceSummary;
                    final Function0<Unit> function0 = onVoice;
                    final CallDeviceReadiness callDeviceReadiness = readiness;
                    final CallDeviceControls callDeviceControls = device;
                    final Function0<Unit> function1 = onPrepare;
                    final Function0<Unit> function2 = onHelper;
                    final Function0<Unit> function3 = onAudio;
                    final boolean z3 = z;
                    SurfacesKt.GroupCard(modifierTestTag, ComposableLambdaKt.rememberComposableLambda(-1409279125, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt.CallChecklistPage.1.1

                        /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$CallChecklistPage$1$1$WhenMappings */
                        /* JADX INFO: compiled from: CallSetupChecklist.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                            static {
                                int[] iArr = new int[CallSetupStep.values().length];
                                try {
                                    iArr[CallSetupStep.Voice.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[CallSetupStep.Phone.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                try {
                                    iArr[CallSetupStep.Helper.ordinal()] = 3;
                                } catch (NoSuchFieldError unused3) {
                                }
                                try {
                                    iArr[CallSetupStep.Audio.ordinal()] = 4;
                                } catch (NoSuchFieldError unused4) {
                                }
                                try {
                                    iArr[CallSetupStep.Standby.ordinal()] = 5;
                                } catch (NoSuchFieldError unused5) {
                                }
                                $EnumSwitchMapping$0 = iArr;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:54:0x0111  */
                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i7) {
                            String strStringResource;
                            final Function0<Unit> notificationAction;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i7 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1409279125, i7, -1, "com.wangzan101.mika.calls.ui.CallChecklistPage.<anonymous>.<anonymous> (CallSetupChecklist.kt:122)");
                            }
                            EnumEntries<CallSetupStep> entries = CallSetupStep.getEntries();
                            List<CallSetupStep> list2 = list;
                            String str2 = str;
                            Function0<Unit> function4 = function0;
                            CallDeviceReadiness callDeviceReadiness2 = callDeviceReadiness;
                            CallDeviceControls callDeviceControls2 = callDeviceControls;
                            Function0<Unit> function5 = function1;
                            Function0<Unit> function6 = function2;
                            Function0<Unit> function7 = function3;
                            boolean z4 = z3;
                            int i8 = 0;
                            for (CallSetupStep callSetupStep : entries) {
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final CallSetupStep callSetupStep2 = callSetupStep;
                                final boolean zContains = list2.contains(callSetupStep2);
                                int i10 = WhenMappings.$EnumSwitchMapping$0[callSetupStep2.ordinal()];
                                if (i10 == 1) {
                                    composer4.startReplaceGroup(-229130746);
                                    strStringResource = zContains ? StringResources_androidKt.stringResource(R.string.calls_step_voice_missing, composer4, 0) : str2;
                                    composer4.endReplaceGroup();
                                } else if (i10 == 2) {
                                    composer4.startReplaceGroup(-1669955460);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_step_phone_sub, composer4, 0);
                                    composer4.endReplaceGroup();
                                } else if (i10 == 3) {
                                    composer4.startReplaceGroup(-1669952579);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_step_helper_sub, composer4, 0);
                                    composer4.endReplaceGroup();
                                } else if (i10 == 4) {
                                    composer4.startReplaceGroup(-1669949700);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_step_audio_sub, composer4, 0);
                                    composer4.endReplaceGroup();
                                } else {
                                    if (i10 != 5) {
                                        composer4.startReplaceGroup(-1669960687);
                                        composer4.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    composer4.startReplaceGroup(-1669946786);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_step_standby_sub, composer4, 0);
                                    composer4.endReplaceGroup();
                                }
                                String str3 = strStringResource;
                                int i11 = WhenMappings.$EnumSwitchMapping$0[callSetupStep2.ordinal()];
                                if (i11 == 1) {
                                    notificationAction = function4;
                                } else if (i11 != 2) {
                                    if (i11 == 3) {
                                        notificationAction = function6;
                                    } else if (i11 == 4) {
                                        notificationAction = function7;
                                    } else {
                                        if (i11 != 5) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (!callDeviceReadiness2.getStandbyNotificationsAllowed()) {
                                            notificationAction = callDeviceControls2.getNotificationAction();
                                        } else if (callDeviceReadiness2.getBatteryPolicy() == CallBatteryPolicy.Restricted) {
                                            notificationAction = callDeviceControls2.getBatteryAction();
                                        } else {
                                            notificationAction = null;
                                        }
                                    }
                                } else if (!callDeviceReadiness2.getPhoneAllowed()) {
                                    notificationAction = callDeviceControls2.getPhoneAction();
                                } else if (!callDeviceReadiness2.getCallNotificationsAllowed()) {
                                    notificationAction = callDeviceControls2.getNotificationAction();
                                } else if (zContains) {
                                    notificationAction = function5;
                                } else {
                                    notificationAction = null;
                                }
                                if (notificationAction == null || !z4) {
                                    notificationAction = null;
                                }
                                Integer numValueOf = zContains ? callSetupStep2 == CallSetupStep.Audio ? Integer.valueOf(R.string.calls_step_test) : Integer.valueOf(R.string.calls_step_go) : (callSetupStep2 == CallSetupStep.Voice || callSetupStep2 == CallSetupStep.Audio) ? Integer.valueOf(R.string.calls_step_change) : null;
                                ImageVector imageVectorIcon = CallSetupChecklistKt.icon(callSetupStep2);
                                Function0<Unit> function8 = function4;
                                String strStringResource2 = StringResources_androidKt.stringResource(CallSetupChecklistKt.title(callSetupStep2), composer4, 0);
                                boolean z5 = i8 == 0;
                                TileTone tileTone = zContains ? TileTone.Warn : TileTone.Ok;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                String lowerCase = callSetupStep2.name().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                boolean z6 = z4;
                                Modifier modifierTestTag2 = TestTagKt.testTag(companion, "call-step-" + lowerCase);
                                final Integer num = numValueOf;
                                RowsKt.m9161ListRowkE2Emc(imageVectorIcon, strStringResource2, str3, z5, 0L, tileTone, null, null, 0L, null, modifierTestTag2, 0, null, ComposableLambdaKt.rememberComposableLambda(999816878, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$CallChecklistPage$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num2) {
                                        invoke(rowScope, composer5, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer5, int i12) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i12 & 17) == 16 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(999816878, i12, -1, "com.wangzan101.mika.calls.ui.CallChecklistPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallSetupChecklist.kt:158)");
                                        }
                                        Integer num2 = num;
                                        if (num2 != null && notificationAction != null) {
                                            String strStringResource3 = StringResources_androidKt.stringResource(num2.intValue(), composer5, 0);
                                            Function0<Unit> function9 = notificationAction;
                                            Modifier.Companion companion2 = Modifier.INSTANCE;
                                            String lowerCase2 = callSetupStep2.name().toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                            ControlsKt.MikaButton(strStringResource3, function9, TestTagKt.testTag(companion2, "call-step-" + lowerCase2 + "-go"), zContains ? ButtonKind.Primary : ButtonKind.Tonal, ButtonSize.Small, false, composer5, CpioConstants.C_ISBLK, 32);
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 0, 3072, 7120);
                                i8 = i9;
                                list2 = list2;
                                str2 = str2;
                                function7 = function7;
                                function5 = function5;
                                function6 = function6;
                                callDeviceControls2 = callDeviceControls2;
                                callDeviceReadiness2 = callDeviceReadiness2;
                                function4 = function8;
                                z4 = z6;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 54, 0);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_checklist_note, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), 0L, composer3, 48, 4);
                    if (config.getEnabled()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_background_settings, composer3, 0), null, composer3, 0, 2);
                        final CallConfig callConfig = config;
                        final CallRuntimeState callRuntimeState = state;
                        final boolean z4 = z2;
                        final Function0<Unit> function4 = onStartStandby;
                        final CallDeviceControls callDeviceControls2 = device;
                        final boolean z5 = z;
                        final CallDeviceReadiness callDeviceReadiness2 = readiness;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1621154618, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt.CallChecklistPage.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i7) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i7 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1621154618, i7, -1, "com.wangzan101.mika.calls.ui.CallChecklistPage.<anonymous>.<anonymous> (CallSetupChecklist.kt:169)");
                                }
                                composer4.startReplaceGroup(1143541221);
                                if (callConfig.getAutoAnswer()) {
                                    CallDeviceReadinessKt.CallBackgroundStandbyRow(callConfig, callRuntimeState, z4, function4, null, composer4, 0, 16);
                                }
                                composer4.endReplaceGroup();
                                CallDeviceReadinessKt.CallBatterySettingsRow(callDeviceControls2, z5, composer4, 0);
                                if (callDeviceReadiness2.getCallNotificationsAllowed()) {
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBell(), StringResources_androidKt.stringResource(R.string.calls_notification_settings, composer4, 0), null, false, 0L, null, null, null, 0L, z5 ? callDeviceControls2.getCallChannelAction() : null, null, 0, null, null, composer4, 6, 0, 15868);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        composer3.startReplaceGroup(1793922714);
                        if (!state.getBackgroundStandbyStarting() && (backgroundStandbyBlockedReason = state.getBackgroundStandbyBlockedReason()) != null) {
                            RowsKt.m9157FooterNoteFNF3uiM(backgroundStandbyBlockedReason, null, 0L, composer3, 0, 6);
                        }
                        composer3.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_background_lock_screen_note, composer3, 0), null, 0L, composer3, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i3 >> 18) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSetupChecklistKt.CallChecklistPage$lambda$2(missing, config, state, device, voiceSummary, z, z2, onBack, onVoice, onPrepare, onHelper, onAudio, onStartStandby, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:45:0x0114  */
    /* JADX WARN: Code duplicated, block: B:46:0x0118  */
    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:51:0x014b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0184  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c  */
    /* JADX WARN: Code duplicated, block: B:58:0x018e  */
    /* JADX WARN: Code duplicated, block: B:61:0x019d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01db  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x023d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0248  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void CallVoiceStageRow(final CallVoiceStage stage, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        MikaColors colors;
        int i4;
        final String strStringResource;
        boolean zChanged;
        Object objRememberedValue;
        int i5;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        int i6;
        long fill;
        Modifier.Companion companionTestTag;
        long ink3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1980295422);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(stage.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1980295422, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceStageRow (CallSetupChecklist.kt:184)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                i4 = 0;
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_stage_now, new Object[]{StringResources_androidKt.stringResource(label(stage), composerStartRestartGroup, 0)}, composerStartRestartGroup, 0);
                Modifier modifierTestTag = TestTagKt.testTag(modifier2, "call-voice-stage");
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strStringResource);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSetupChecklistKt.CallVoiceStageRow$lambda$4$lambda$3(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                i5 = 1;
                Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierTestTag, true, (Function1) objRememberedValue);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(1090923372);
                for (CallVoiceStage callVoiceStage : CallVoiceStage.getEntries()) {
                    if (callVoiceStage == stage) {
                        i6 = i5;
                    } else {
                        i6 = i4;
                    }
                    String strStringResource2 = StringResources_androidKt.stringResource(label(callVoiceStage), composerStartRestartGroup, i4);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if (i6 != 0) {
                        fill = colors.getOkSoft();
                    } else {
                        fill = colors.getFill();
                    }
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(companion, fill, MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(3));
                    companionTestTag = Modifier.INSTANCE;
                    if (i6 != 0) {
                        companionTestTag = TestTagKt.testTag(companionTestTag, "call-voice-stage-now");
                    }
                    Modifier modifierThen = modifierM684paddingVpY3zN4.then(companionTestTag);
                    TextStyle caption = MikaType.INSTANCE.getCaption();
                    if (i6 != 0) {
                        ink3 = colors.getOk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    Composer composer3 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(strStringResource2, modifierThen, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption, composer3, 0, 1572864, 65528);
                    i4 = i4;
                    i5 = i5;
                    composerStartRestartGroup = composer3;
                    modifier2 = modifier2;
                }
                composer2 = composerStartRestartGroup;
                Modifier modifier3 = modifier2;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSetupChecklistKt.CallVoiceStageRow$lambda$7(stage, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) == 18) {
            if (i7 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1980295422, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceStageRow (CallSetupChecklist.kt:184)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            i4 = 0;
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_stage_now, new Object[]{StringResources_androidKt.stringResource(label(stage), composerStartRestartGroup, 0)}, composerStartRestartGroup, 0);
            Modifier modifierTestTag2 = TestTagKt.testTag(modifier2, "call-voice-stage");
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(strStringResource);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSetupChecklistKt.CallVoiceStageRow$lambda$4$lambda$3(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSetupChecklistKt.CallVoiceStageRow$lambda$4$lambda$3(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            i5 = 1;
            Modifier modifierSemantics2 = SemanticsModifierKt.semantics(modifierTestTag2, true, (Function1) objRememberedValue);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1090923372);
            while (r29.hasNext()) {
                if (callVoiceStage == stage) {
                    i6 = i5;
                } else {
                    i6 = i4;
                }
                String strStringResource3 = StringResources_androidKt.stringResource(label(callVoiceStage), composerStartRestartGroup, i4);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if (i6 != 0) {
                    fill = colors.getOkSoft();
                } else {
                    fill = colors.getFill();
                }
                Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(companion2, fill, MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(3));
                companionTestTag = Modifier.INSTANCE;
                if (i6 != 0) {
                    companionTestTag = TestTagKt.testTag(companionTestTag, "call-voice-stage-now");
                }
                Modifier modifierThen2 = modifierM684paddingVpY3zN5.then(companionTestTag);
                TextStyle caption2 = MikaType.INSTANCE.getCaption();
                if (i6 != 0) {
                    ink3 = colors.getOk();
                } else {
                    ink3 = colors.getInk3();
                }
                Composer composer4 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(strStringResource3, modifierThen2, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2, composer4, 0, 1572864, 65528);
                i4 = i4;
                i5 = i5;
                composerStartRestartGroup = composer4;
                modifier2 = modifier2;
            }
            composer2 = composerStartRestartGroup;
            Modifier modifier4 = modifier2;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        } else {
            if (i7 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1980295422, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceStageRow (CallSetupChecklist.kt:184)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            i4 = 0;
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_stage_now, new Object[]{StringResources_androidKt.stringResource(label(stage), composerStartRestartGroup, 0)}, composerStartRestartGroup, 0);
            Modifier modifierTestTag3 = TestTagKt.testTag(modifier2, "call-voice-stage");
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(strStringResource);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSetupChecklistKt.CallVoiceStageRow$lambda$4$lambda$3(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSetupChecklistKt.CallVoiceStageRow$lambda$4$lambda$3(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            i5 = 1;
            Modifier modifierSemantics3 = SemanticsModifierKt.semantics(modifierTestTag3, true, (Function1) objRememberedValue);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1090923372);
            while (r29.hasNext()) {
                if (callVoiceStage == stage) {
                    i6 = i5;
                } else {
                    i6 = i4;
                }
                String strStringResource4 = StringResources_androidKt.stringResource(label(callVoiceStage), composerStartRestartGroup, i4);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                if (i6 != 0) {
                    fill = colors.getOkSoft();
                } else {
                    fill = colors.getFill();
                }
                Modifier modifierM684paddingVpY3zN6 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(companion3, fill, MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(3));
                companionTestTag = Modifier.INSTANCE;
                if (i6 != 0) {
                    companionTestTag = TestTagKt.testTag(companionTestTag, "call-voice-stage-now");
                }
                Modifier modifierThen3 = modifierM684paddingVpY3zN6.then(companionTestTag);
                TextStyle caption3 = MikaType.INSTANCE.getCaption();
                if (i6 != 0) {
                    ink3 = colors.getOk();
                } else {
                    ink3 = colors.getInk3();
                }
                Composer composer5 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(strStringResource4, modifierThen3, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption3, composer5, 0, 1572864, 65528);
                i4 = i4;
                i5 = i5;
                composerStartRestartGroup = composer5;
                modifier2 = modifier2;
            }
            composer2 = composerStartRestartGroup;
            Modifier modifier5 = modifier2;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSetupChecklistKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSetupChecklistKt.CallVoiceStageRow$lambda$7(stage, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceStageRow$lambda$4$lambda$3(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    private static final int label(CallVoiceStage callVoiceStage) {
        int i = WhenMappings.$EnumSwitchMapping$1[callVoiceStage.ordinal()];
        if (i == 1) {
            return R.string.calls_stage_listen;
        }
        if (i == 2) {
            return R.string.calls_stage_think;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.calls_stage_speak;
    }
}
