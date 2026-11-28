package com.wangzan101.mika.voice.ui;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.ui.models.ModelContextControlsKt;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.ui.MainActivityKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.AsrLanguage;
import com.wangzan101.mika.voice.BailianProtocol;
import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.FunAsrProtocol;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: LiveSpeechSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u001aY\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a)\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a¡\u0001\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b26\u0010\u001f\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010)\u001aA\u0010*\u001a\u00020\u00012\b\u0010+\u001a\u0004\u0018\u00010\u00032\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010 H\u0003¢\u0006\u0002\u0010.\u001ae\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00010\u0016H\u0003¢\u0006\u0002\u00104¨\u00065²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"LiveServiceRow", "", TerminalActivity.EXTRA_TITLE, "", "subtitle", UiStates.SELECTED, "", "configured", "first", "tag", "onPick", "Lkotlin/Function0;", "onOpen", "(Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "funAsrTabName", "tab", "Lcom/wangzan101/mika/voice/ui/FunAsrTab;", "asrLanguageName", "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "LanguagePicker", "onSelect", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/voice/AsrLanguage;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FunAsrSetupPage", RootControl.KEY_START, "saved", "Lcom/wangzan101/mika/voice/ui/FunAsrSaved;", ProviderStore.PROBE_ID, "Lcom/wangzan101/mika/voice/ui/LiveProbeUi;", "onTab", "onSaveLocal", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "onSaveBailian", "Lcom/wangzan101/mika/voice/ui/BailianInput;", "onClearBailian", "Lcom/wangzan101/mika/voice/BailianRegion;", "onBack", "(Lcom/wangzan101/mika/voice/ui/FunAsrTab;Lcom/wangzan101/mika/voice/ui/FunAsrSaved;Lcom/wangzan101/mika/voice/ui/LiveProbeUi;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LocalFunAsr", "savedUrl", "savedLanguage", "onSave", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;Lcom/wangzan101/mika/voice/ui/LiveProbeUi;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "BailianFunAsr", VoiceVendors.F_REGION, "savedModel", "savedWorkspace", "onClear", "(Lcom/wangzan101/mika/voice/BailianRegion;ZLjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;Lcom/wangzan101/mika/voice/ui/LiveProbeUi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "address", "key", ProviderStore.USE_MODEL, "workspaceText"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LiveSpeechSetupKt {

    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FunAsrTab.values().length];
            try {
                iArr[FunAsrTab.Local.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FunAsrTab.Beijing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FunAsrTab.Singapore.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AsrLanguage.values().length];
            try {
                iArr2[AsrLanguage.Auto.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AsrLanguage.Chinese.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AsrLanguage.English.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AsrLanguage.Japanese.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AsrLanguage.Cantonese.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AsrLanguage.Korean.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BailianFunAsr$lambda$45(BailianRegion bailianRegion, boolean z, String str, String str2, AsrLanguage asrLanguage, LiveProbeUi liveProbeUi, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        BailianFunAsr(bailianRegion, z, str, str2, asrLanguage, liveProbeUi, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FunAsrSetupPage$lambda$7(FunAsrTab funAsrTab, FunAsrSaved funAsrSaved, LiveProbeUi liveProbeUi, Function0 function0, Function2 function2, Function1 function1, Function1 function3, Function0 function4, int i, Composer composer, int i2) {
        FunAsrSetupPage(funAsrTab, funAsrSaved, liveProbeUi, function0, function2, function1, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagePicker$lambda$3(AsrLanguage asrLanguage, Function1 function1, int i, Composer composer, int i2) {
        LanguagePicker(asrLanguage, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveServiceRow$lambda$2(String str, String str2, boolean z, boolean z2, boolean z3, String str3, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        LiveServiceRow(str, str2, z, z2, z3, str3, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalFunAsr$lambda$23(String str, AsrLanguage asrLanguage, LiveProbeUi liveProbeUi, Function2 function2, int i, Composer composer, int i2) {
        LocalFunAsr(str, asrLanguage, liveProbeUi, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LiveServiceRow(final String title, final String subtitle, final boolean z, final boolean z2, final boolean z3, final String tag, final Function0<Unit> onPick, final Function0<Unit> onOpen, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer composerStartRestartGroup = composer.startRestartGroup(539158788);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(subtitle) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(tag) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onPick) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpen) ? 8388608 : 4194304;
        }
        if ((4793491 & i2) != 4793490 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(539158788, i2, -1, "com.wangzan101.mika.voice.ui.LiveServiceRow (LiveSpeechSetup.kt:56)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean z4 = ((i2 & 7168) == 2048) | ((3670016 & i2) == 1048576) | ((29360128 & i2) == 8388608);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiveSpeechSetupKt.LiveServiceRow$lambda$1$lambda$0(z2, onPick, onOpen);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            RowsKt.RadioRow(title, z, (Function0) objRememberedValue, subtitle, z3, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1910429471, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt.LiveServiceRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope RadioRow, Composer composer3, int i3) {
                    Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                    if ((i3 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1910429471, i3, -1, "com.wangzan101.mika.voice.ui.LiveServiceRow.<anonymous> (LiveSpeechSetup.kt:63)");
                    }
                    if (z2) {
                        composer3.startReplaceGroup(992773892);
                        float f = 6;
                        Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getPill()), false, null, null, onOpen, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 4, null), tag);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        MikaColors mikaColors = colors;
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer3, 48);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierTestTag);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_doubao_edit, new Object[0]), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getValue(), composer3, 0, 1572864, 65530);
                        RowsKt.RowChevron(composer3, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(993182379);
                        ControlsKt.StatusPill(UiTextKt.tr(R.string.settings_not_set, new Object[0]), PillTone.Neutral, null, composer3, 48, 4);
                        RowsKt.RowChevron(composer3, 0);
                        composer3.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 << 6) & 7168) | (i2 & 57344), 6, 992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LiveSpeechSetupKt.LiveServiceRow$lambda$2(title, subtitle, z, z2, z3, tag, onPick, onOpen, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveServiceRow$lambda$1$lambda$0(boolean z, Function0 function0, Function0 function1) {
        if (z) {
            function0.invoke();
        } else {
            function1.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final String funAsrTabName(FunAsrTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        int i = WhenMappings.$EnumSwitchMapping$0[tab.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.speech_funasr_tab_local, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.speech_bailian_tab, UiTextKt.tr(R.string.speech_bailian_beijing, new Object[0]));
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.speech_bailian_tab, UiTextKt.tr(R.string.speech_bailian_singapore, new Object[0]));
    }

    public static final String asrLanguageName(AsrLanguage language) {
        int i;
        Intrinsics.checkNotNullParameter(language, "language");
        switch (WhenMappings.$EnumSwitchMapping$1[language.ordinal()]) {
            case 1:
                i = R.string.speech_asr_language_auto;
                break;
            case 2:
                i = R.string.speech_asr_language_zh;
                break;
            case 3:
                i = R.string.speech_asr_language_en;
                break;
            case 4:
                i = R.string.speech_asr_language_ja;
                break;
            case 5:
                i = R.string.speech_asr_language_yue;
                break;
            case 6:
                i = R.string.speech_asr_language_ko;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    private static final void LanguagePicker(final AsrLanguage asrLanguage, final Function1<? super AsrLanguage, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(168698743);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(asrLanguage.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(168698743, i2, -1, "com.wangzan101.mika.voice.ui.LanguagePicker (LiveSpeechSetup.kt:127)");
            }
            RowsKt.GroupLabel(UiTextKt.tr(R.string.speech_asr_language, new Object[0]), null, composerStartRestartGroup, 0, 2);
            float f = 6;
            FlowLayoutKt.FlowRow(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "speech-asr-language"), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(363716018, true, new C18151(asrLanguage, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 1573302, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LiveSpeechSetupKt.LanguagePicker$lambda$3(asrLanguage, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$LanguagePicker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18151 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<AsrLanguage, Unit> $onSelect;
        final /* synthetic */ AsrLanguage $selected;

        /* JADX WARN: Multi-variable type inference failed */
        C18151(AsrLanguage asrLanguage, Function1<? super AsrLanguage, Unit> function1) {
            this.$selected = asrLanguage;
            this.$onSelect = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
            invoke(flowRowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, AsrLanguage asrLanguage) {
            function1.invoke(asrLanguage);
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(363716018, i, -1, "com.wangzan101.mika.voice.ui.LanguagePicker.<anonymous> (LiveSpeechSetup.kt:134)");
            }
            EnumEntries<AsrLanguage> entries = AsrLanguage.getEntries();
            AsrLanguage asrLanguage = this.$selected;
            final Function1<AsrLanguage, Unit> function1 = this.$onSelect;
            Iterator<AsrLanguage> it = entries.iterator();
            while (it.hasNext()) {
                final AsrLanguage next = it.next();
                String strAsrLanguageName = LiveSpeechSetupKt.asrLanguageName(next);
                boolean z = next == asrLanguage;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(function1) | composer.changed(next.ordinal());
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$LanguagePicker$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LiveSpeechSetupKt.C18151.invoke$lambda$2$lambda$1$lambda$0(function1, next);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.SelectChip(strAsrLanguageName, z, (Function0) objRememberedValue, null, false, false, composer, 0, 56);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void FunAsrSetupPage(final FunAsrTab start, final FunAsrSaved saved, final LiveProbeUi probe, final Function0<Unit> onTab, final Function2<? super String, ? super AsrLanguage, Unit> onSaveLocal, final Function1<? super BailianInput, Unit> onSaveBailian, final Function1<? super BailianRegion, Unit> onClearBailian, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(probe, "probe");
        Intrinsics.checkNotNullParameter(onTab, "onTab");
        Intrinsics.checkNotNullParameter(onSaveLocal, "onSaveLocal");
        Intrinsics.checkNotNullParameter(onSaveBailian, "onSaveBailian");
        Intrinsics.checkNotNullParameter(onClearBailian, "onClearBailian");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1971710059);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(start.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(saved) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(probe) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onTab) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSaveLocal) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSaveBailian) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClearBailian) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if ((4793491 & i3) != 4793490 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1971710059, i3, -1, "com.wangzan101.mika.voice.ui.FunAsrSetupPage (LiveSpeechSetup.kt:151)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(start, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(UiTextKt.tr(R.string.speech_funasr_service, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1046282931, true, new C18141(onTab, saved, probe, onSaveLocal, onSaveBailian, onClearBailian, (MutableState) objRememberedValue), composer2, 54), composer2, ((i3 >> 18) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LiveSpeechSetupKt.FunAsrSetupPage$lambda$7(start, saved, probe, onTab, onSaveLocal, onSaveBailian, onClearBailian, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$FunAsrSetupPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18141 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<BailianRegion, Unit> $onClearBailian;
        final /* synthetic */ Function1<BailianInput, Unit> $onSaveBailian;
        final /* synthetic */ Function2<String, AsrLanguage, Unit> $onSaveLocal;
        final /* synthetic */ Function0<Unit> $onTab;
        final /* synthetic */ LiveProbeUi $probe;
        final /* synthetic */ FunAsrSaved $saved;
        final /* synthetic */ MutableState<FunAsrTab> $tab$delegate;

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$FunAsrSetupPage$1$WhenMappings */
        /* JADX INFO: compiled from: LiveSpeechSetup.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[BailianRegion.values().length];
        }

        /* JADX WARN: Multi-variable type inference failed */
        C18141(Function0<Unit> function0, FunAsrSaved funAsrSaved, LiveProbeUi liveProbeUi, Function2<? super String, ? super AsrLanguage, Unit> function2, Function1<? super BailianInput, Unit> function1, Function1<? super BailianRegion, Unit> function3, MutableState<FunAsrTab> mutableState) {
            this.$onTab = function0;
            this.$saved = funAsrSaved;
            this.$probe = liveProbeUi;
            this.$onSaveLocal = function2;
            this.$onSaveBailian = function1;
            this.$onClearBailian = function3;
            this.$tab$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState, int i) {
            LiveSpeechSetupKt.FunAsrSetupPage$lambda$6(mutableState, FunAsrTab.getEntries().get(i));
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1046282931, i, -1, "com.wangzan101.mika.voice.ui.FunAsrSetupPage.<anonymous> (LiveSpeechSetup.kt:154)");
            }
            EnumEntries<FunAsrTab> entries = FunAsrTab.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<FunAsrTab> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(LiveSpeechSetupKt.funAsrTabName(it.next()));
            }
            ArrayList arrayList2 = arrayList;
            int iOrdinal = LiveSpeechSetupKt.FunAsrSetupPage$lambda$5(this.$tab$delegate).ordinal();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onTab);
            final Function0<Unit> function0 = this.$onTab;
            final MutableState<FunAsrTab> mutableState = this.$tab$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$FunAsrSetupPage$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiveSpeechSetupKt.C18141.invoke$lambda$1$lambda$0(function0, mutableState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.SegmentedControl(arrayList2, iOrdinal, (Function1) objRememberedValue, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(8), 5, null), "speech-funasr-tabs"), null, composer, 3072, 16);
            BailianRegion region = LiveSpeechSetupKt.FunAsrSetupPage$lambda$5(this.$tab$delegate).getRegion();
            if ((region == null ? -1 : WhenMappings.$EnumSwitchMapping$0[region.ordinal()]) == -1) {
                composer.startReplaceGroup(455559602);
                LiveSpeechSetupKt.LocalFunAsr(this.$saved.getUrl(), this.$saved.getLocalLanguage(), this.$probe, this.$onSaveLocal, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1230769647);
                composer.startMovableGroup(455564679, region);
                boolean zContains = this.$saved.getKeys().contains(region);
                String str = this.$saved.getModels().get(region);
                if (str == null) {
                    str = BailianProtocol.DEFAULT_MODEL;
                }
                String str2 = str;
                String str3 = this.$saved.getWorkspaces().get(region);
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str3;
                AsrLanguage asrLanguage = this.$saved.getLanguages().get(region);
                if (asrLanguage == null) {
                    asrLanguage = AsrLanguage.Auto;
                }
                LiveSpeechSetupKt.BailianFunAsr(region, zContains, str2, str4, asrLanguage, this.$probe, this.$onSaveBailian, this.$onClearBailian, composer, 0);
                composer.endMovableGroup();
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FunAsrTab FunAsrSetupPage$lambda$5(MutableState<FunAsrTab> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to calculate best type for var: r15v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v8 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void LocalFunAsr(java.lang.String r35, com.wangzan101.mika.voice.AsrLanguage r36, com.wangzan101.mika.voice.ui.LiveProbeUi r37, kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.wangzan101.mika.voice.AsrLanguage, kotlin.Unit> r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instruction units count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt.LocalFunAsr(java.lang.String, com.wangzan101.mika.voice.AsrLanguage, com.wangzan101.mika.voice.ui.LiveProbeUi, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LocalFunAsr$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final AsrLanguage LocalFunAsr$lambda$12(MutableState<AsrLanguage> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalFunAsr$lambda$16$lambda$15(Context context) {
        try {
            Result.Companion companion = Result.INSTANCE;
            MainActivityKt.openInBrowser(context, FunAsrProtocol.DEPLOY_GUIDE);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$LocalFunAsr$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18172 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $address$delegate;

        C18172(MutableState<String> mutableState) {
            this.$address$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1522564500, i, -1, "com.wangzan101.mika.voice.ui.LocalFunAsr.<anonymous> (LiveSpeechSetup.kt:190)");
            }
            String strTr = UiTextKt.tr(R.string.speech_funasr_address, new Object[0]);
            String strLocalFunAsr$lambda$9 = LiveSpeechSetupKt.LocalFunAsr$lambda$9(this.$address$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState = this.$address$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$LocalFunAsr$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiveSpeechSetupKt.C18172.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(strTr, strLocalFunAsr$lambda$9, (Function1) objRememberedValue, UiTextKt.tr(R.string.speech_funasr_enter_address, new Object[0]), true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, Dp.m6302constructorimpl(84), TestTagKt.testTag(Modifier.INSTANCE, "speech-funasr-address"), null, null, null, null, composer, 113467776, 0, 7744);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            LiveSpeechSetupKt.LocalFunAsr$lambda$10(mutableState, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalFunAsr$lambda$18$lambda$17(MutableState mutableState, AsrLanguage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalFunAsr$lambda$21$lambda$20(String str, Function2 function2, MutableState mutableState) {
        if (str != null) {
            function2.invoke(str, LocalFunAsr$lambda$12(mutableState));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BailianFunAsr(final BailianRegion bailianRegion, final boolean z, final String str, final String str2, final AsrLanguage asrLanguage, final LiveProbeUi liveProbeUi, final Function1<? super BailianInput, Unit> function1, final Function1<? super BailianRegion, Unit> function2, Composer composer, final int i) {
        int i2;
        final String str3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1010321211);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(bailianRegion.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(asrLanguage.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(liveProbeUi) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
        }
        if ((i2 & 4793491) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1010321211, i2, -1, "com.wangzan101.mika.voice.ui.BailianFunAsr (LiveSpeechSetup.kt:212)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str2, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(asrLanguage, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            String strWorkspace = BailianProtocol.INSTANCE.workspace(BailianFunAsr$lambda$31(mutableState3));
            boolean zValidModel = BailianProtocol.INSTANCE.validModel(BailianFunAsr$lambda$28(mutableState2));
            float f = 4;
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_bailian_setup_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 5, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 48, 1572864, 65528);
            RowsKt.GroupLabel(UiTextKt.tr(R.string.speech_doubao_credentials, new Object[0]), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1579992690, true, new AnonymousClass1(z, mutableState, mutableState3), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (strWorkspace == null) {
                composerStartRestartGroup.startReplaceGroup(256120449);
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_bailian_workspace_invalid, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), colors.getBad(), composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(256124368);
                RowsKt.m9157FooterNoteFNF3uiM(strWorkspace.length() == 0 ? UiTextKt.tr(R.string.speech_bailian_workspace_note, new Object[0]) : StringsKt.removeSuffix(bailianRegion.endpoint(strWorkspace), (CharSequence) "/api-ws/v1/inference"), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composerStartRestartGroup, 48, 4);
                composerStartRestartGroup.endReplaceGroup();
            }
            RowsKt.GroupLabel(UiTextKt.tr(R.string.speech_bailian_model_label, new Object[0]), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(385197125, true, new AnonymousClass2(mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            AsrLanguage asrLanguageBailianFunAsr$lambda$34 = BailianFunAsr$lambda$34(mutableState4);
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiveSpeechSetupKt.BailianFunAsr$lambda$37$lambda$36(mutableState4, (AsrLanguage) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            LanguagePicker(asrLanguageBailianFunAsr$lambda$34, (Function1) objRememberedValue5, composerStartRestartGroup, 48);
            float f2 = 8;
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_bailian_privacy, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, composerStartRestartGroup, 48, 4);
            String strTr = UiTextKt.tr(liveProbeUi.getTesting() ? R.string.speech_live_testing : R.string.speech_live_save, new Object[0]);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i3 = i2 & 14;
            boolean zChanged = composerStartRestartGroup.changed(strWorkspace) | ((3670016 & i2) == 1048576) | (i3 == 4);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                str3 = strWorkspace;
                composer2 = composerStartRestartGroup;
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiveSpeechSetupKt.BailianFunAsr$lambda$40$lambda$39(str3, function1, bailianRegion, mutableState, mutableState2, mutableState4);
                    }
                };
                composer2.updateRememberedValue(function0);
                objRememberedValue6 = function0;
            } else {
                str3 = strWorkspace;
                composer2 = composerStartRestartGroup;
            }
            Function0 function3 = (Function0) objRememberedValue6;
            composer2.endReplaceGroup();
            ControlsKt.MikaButton(strTr, function3, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), "speech-bailian-save"), null, null, !liveProbeUi.getTesting() && zValidModel && str3 != null && (!StringsKt.isBlank(BailianFunAsr$lambda$25(mutableState)) || z), composer2, 384, 24);
            String error = liveProbeUi.getError();
            composer2.startReplaceGroup(256166620);
            if (error != null) {
                RowsKt.m9157FooterNoteFNF3uiM(error, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), "speech-live-failed"), colors.getBad(), composer2, 48, 0);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (z) {
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                String strTr2 = UiTextKt.tr(R.string.speech_bailian_remove, new Object[0]);
                Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getPill());
                composer2.startReplaceGroup(-1633490746);
                boolean z2 = ((i2 & 29360128) == 8388608) | (i3 == 4);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (z2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LiveSpeechSetupKt.BailianFunAsr$lambda$44$lambda$43$lambda$42(function2, bailianRegion);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                composer2.endReplaceGroup();
                TextKt.m2375Text4IGK_g(strTr2, TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) objRememberedValue7, 7, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12)), "speech-bailian-remove"), colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1572864, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LiveSpeechSetupKt.BailianFunAsr$lambda$45(bailianRegion, z, str, str2, asrLanguage, liveProbeUi, function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BailianFunAsr$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BailianFunAsr$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BailianFunAsr$lambda$31(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final AsrLanguage BailianFunAsr$lambda$34(MutableState<AsrLanguage> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$BailianFunAsr$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $configured;
        final /* synthetic */ MutableState<String> $key$delegate;
        final /* synthetic */ MutableState<String> $workspaceText$delegate;

        AnonymousClass1(boolean z, MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$configured = z;
            this.$key$delegate = mutableState;
            this.$workspaceText$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            LiveSpeechSetupKt.BailianFunAsr$lambda$26(mutableState, it);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1579992690, i, -1, "com.wangzan101.mika.voice.ui.BailianFunAsr.<anonymous> (LiveSpeechSetup.kt:223)");
            }
            String strBailianFunAsr$lambda$25 = LiveSpeechSetupKt.BailianFunAsr$lambda$25(this.$key$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState = this.$key$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$BailianFunAsr$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiveSpeechSetupKt.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composer.endReplaceGroup();
            float f = 116;
            RowsKt.m9160InputRowzpcZPOU("API Key", strBailianFunAsr$lambda$25, function1, UiTextKt.tr(this.$configured ? R.string.speech_bailian_keep_key : R.string.speech_bailian_enter_key, new Object[0]), true, 0, true, Dp.m6302constructorimpl(f), TestTagKt.testTag(Modifier.INSTANCE, "speech-bailian-key"), null, null, null, null, composer, 114844038, 0, 7712);
            String strTr = UiTextKt.tr(R.string.speech_bailian_workspace, new Object[0]);
            String strBailianFunAsr$lambda$31 = LiveSpeechSetupKt.BailianFunAsr$lambda$31(this.$workspaceText$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState2 = this.$workspaceText$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$BailianFunAsr$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiveSpeechSetupKt.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(strTr, strBailianFunAsr$lambda$31, (Function1) objRememberedValue2, UiTextKt.tr(R.string.speech_bailian_workspace_hint, new Object[0]), false, 0, false, Dp.m6302constructorimpl(f), TestTagKt.testTag(Modifier.INSTANCE, "speech-bailian-workspace"), null, null, null, null, composer, 113246592, 0, 7792);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            LiveSpeechSetupKt.BailianFunAsr$lambda$32(mutableState, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$BailianFunAsr$2, reason: invalid class name */
    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $model$delegate;

        AnonymousClass2(MutableState<String> mutableState) {
            this.$model$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(String str, MutableState mutableState) {
            LiveSpeechSetupKt.BailianFunAsr$lambda$29(mutableState, str);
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
                ComposerKt.traceEventStart(385197125, i, -1, "com.wangzan101.mika.voice.ui.BailianFunAsr.<anonymous> (LiveSpeechSetup.kt:242)");
            }
            List<String> models = BailianProtocol.INSTANCE.getMODELS();
            composer2.startReplaceGroup(807251774);
            final MutableState<String> mutableState = this.$model$delegate;
            boolean z = false;
            int i2 = 0;
            for (Object obj : models) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final String str = (String) obj;
                boolean zAreEqual = Intrinsics.areEqual(LiveSpeechSetupKt.BailianFunAsr$lambda$28(mutableState), str);
                boolean z2 = i2 == 0 ? true : z;
                TextStyle modelIdStyle = ModelContextControlsKt.getModelIdStyle();
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(str);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$BailianFunAsr$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LiveSpeechSetupKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(str, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(str, zAreEqual, (Function0) objRememberedValue, null, z2, false, modelIdStyle, null, null, null, null, composer, 1572864, 0, 1960);
                composer2 = composer;
                i2 = i3;
                mutableState = mutableState;
                models = models;
                z = false;
            }
            composer.endReplaceGroup();
            String strTr = UiTextKt.tr(R.string.speech_bailian_other_model, new Object[0]);
            String strBailianFunAsr$lambda$28 = models.contains(LiveSpeechSetupKt.BailianFunAsr$lambda$28(this.$model$delegate)) ? "" : LiveSpeechSetupKt.BailianFunAsr$lambda$28(this.$model$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState2 = this.$model$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.LiveSpeechSetupKt$BailianFunAsr$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LiveSpeechSetupKt.AnonymousClass2.invoke$lambda$5$lambda$4(mutableState2, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(strTr, strBailianFunAsr$lambda$28, (Function1) objRememberedValue2, BailianProtocol.DEFAULT_MODEL, false, 0, false, Dp.m6302constructorimpl(116), null, null, null, null, null, composer, 12586368, 0, 8048);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String string = StringsKt.trim((CharSequence) it).toString();
            if (string.length() == 0) {
                string = BailianProtocol.DEFAULT_MODEL;
            }
            LiveSpeechSetupKt.BailianFunAsr$lambda$29(mutableState, string);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BailianFunAsr$lambda$37$lambda$36(MutableState mutableState, AsrLanguage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BailianFunAsr$lambda$40$lambda$39(String str, Function1 function1, BailianRegion bailianRegion, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        if (str != null) {
            function1.invoke(new BailianInput(StringsKt.trim((CharSequence) BailianFunAsr$lambda$25(mutableState)).toString(), StringsKt.trim((CharSequence) BailianFunAsr$lambda$28(mutableState2)).toString(), bailianRegion, str, BailianFunAsr$lambda$34(mutableState3)));
        }
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BailianFunAsr$lambda$44$lambda$43$lambda$42(Function1 function1, BailianRegion bailianRegion) {
        function1.invoke(bailianRegion);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FunAsrSetupPage$lambda$6(MutableState<FunAsrTab> mutableState, FunAsrTab funAsrTab) {
        mutableState.setValue(funAsrTab);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LocalFunAsr$lambda$10(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BailianFunAsr$lambda$26(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BailianFunAsr$lambda$29(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BailianFunAsr$lambda$32(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
