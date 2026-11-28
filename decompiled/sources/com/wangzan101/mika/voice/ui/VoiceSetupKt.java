package com.wangzan101.mika.voice.ui;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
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
import com.wangzan101.mika.calls.ui.CallModeScreenKt;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.ui.models.ModelContextControlsKt;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.ActionSheetKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SheetAction;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TagTone;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.VoicePlayer;
import com.wangzan101.mika.voice.model.CallEngine;
import com.wangzan101.mika.voice.model.ProviderVoiceOffers;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.SttSelection;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceAccount;
import com.wangzan101.mika.voice.model.VoiceAccountManager;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceCatalogStore;
import com.wangzan101.mika.voice.model.VoiceCredentialStore;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelProbe;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceSelections;
import com.wangzan101.mika.voice.model.VoiceService;
import com.wangzan101.mika.voice.model.VoiceVoices;
import com.wangzan101.mika.voice.model.adapters.SttHooks;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: VoiceSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a\u001c\u0010\t\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010\u0014\u001a\u008a\u0001\u0010\u0015\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u001c2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0\u001c2\u0015\b\u0002\u0010 \u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010!¢\u0006\u0002\b\"H\u0001¢\u0006\u0002\u0010#\u001aI\u0010$\u001a\u00020\n2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u001c2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0!2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(H\u0001¢\u0006\u0002\u0010)\u001a\u001b\u0010*\u001a\u00020\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0!H\u0001¢\u0006\u0002\u0010,\u001a\u0018\u0010-\u001a\u0004\u0018\u00010(*\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0000\u001a\u001d\u00100\u001a\u0004\u0018\u00010\f*\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0002\u00101\u001a\u001e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020.2\f\u00105\u001a\b\u0012\u0004\u0012\u0002060\u0017H\u0000\u001ac\u00107\u001a\u00020\n2\u0006\u00104\u001a\u00020.2\f\u00105\u001a\b\u0012\u0004\u0012\u0002060\u00172\u0006\u00108\u001a\u00020\u001f2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0!2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0!2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0!2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\n0!H\u0001¢\u0006\u0002\u0010=\u001a?\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020@2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\n0!2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0!2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0!H\u0007¢\u0006\u0002\u0010C\u001a\u0015\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u001fH\u0001¢\u0006\u0002\u0010F¨\u0006G²\u0006\u0016\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020J0IX\u008a\u0084\u0002²\u0006\n\u0010K\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020.X\u008a\u0084\u0002²\u0006\u0010\u00105\u001a\b\u0012\u0004\u0012\u0002060\u0017X\u008a\u0084\u0002²\u0006\n\u0010L\u001a\u00020\u001fX\u008a\u008e\u0002"}, d2 = {"rememberVoiceCatalogViewModel", "Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;", "ensureInCatalog", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "choice", "Lcom/wangzan101/mika/voice/ui/VoiceOption;", "tryChoice", "", "sample", "", "voiceSourceLabel", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/voice/ui/VoiceSource;", "(Lcom/wangzan101/mika/voice/ui/VoiceSource;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "voiceTraitLabel", "trait", "Lcom/wangzan101/mika/voice/ui/VoiceTrait;", "(Lcom/wangzan101/mika/voice/ui/VoiceTrait;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "VoiceOptionList", "choices", "", UiStates.SELECTED, "testLabel", "viewModel", "onPick", "Lkotlin/Function1;", "onTest", "pickable", "", "extraTop", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/util/List;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "VoicePickerSheet", "voices", "onDismiss", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/voice/model/VoiceModel;Landroidx/compose/runtime/Composer;II)V", "VoiceMoreServices", "onOpenServices", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "modelOf", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "ref", "nameOf", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "voiceServiceCount", "", "snapshot", "providers", "Lcom/wangzan101/mika/settings/Provider;", "VoiceHubSection", "readAloudOn", "onStt", "onTts", "onCallMode", "onServices", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RealtimeVoiceScreen", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "onBack", "onOpenCalls", "(Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "VoiceUsablePill", "usable", "(ZLandroidx/compose/runtime/Composer;I)V", "app_release", "probes", "", "Lcom/wangzan101/mika/voice/ui/VoiceProbeUi;", "typing", "voicesOpen"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceSetupKt {

    /* JADX INFO: compiled from: VoiceSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VoiceCapability.values().length];
            try {
                iArr[VoiceCapability.STT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VoiceCapability.TTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VoiceCapability.REALTIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VoiceTrait.values().length];
            try {
                iArr2[VoiceTrait.Live.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[VoiceTrait.AfterSpeech.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[VoiceTrait.Free.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[VoiceTrait.StreamingRead.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VoiceTrait.WholeRead.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VoiceTrait.Interruptible.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VoiceTrait.PhoneOnly.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealtimeVoiceScreen$lambda$39(ProviderStore providerStore, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        RealtimeVoiceScreen(providerStore, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceHubSection$lambda$31(VoiceCatalogSnapshot voiceCatalogSnapshot, List list, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        VoiceHubSection(voiceCatalogSnapshot, list, z, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceMoreServices$lambda$24(Function0 function0, int i, Composer composer, int i2) {
        VoiceMoreServices(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean VoiceOptionList$lambda$7$lambda$6(VoiceOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceOptionList$lambda$9(List list, VoiceModelRef voiceModelRef, String str, VoiceCatalogViewModel voiceCatalogViewModel, Function1 function1, Function1 function2, Function1 function3, Function2 function4, int i, int i2, Composer composer, int i3) {
        VoiceOptionList(list, voiceModelRef, str, voiceCatalogViewModel, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePickerSheet$lambda$15(List list, Function1 function1, Function0 function0, VoiceModel voiceModel, int i, int i2, Composer composer, int i3) {
        VoicePickerSheet(list, function1, function0, voiceModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePickerSheet$lambda$23(List list, Function1 function1, Function0 function0, VoiceModel voiceModel, int i, int i2, Composer composer, int i3) {
        VoicePickerSheet(list, function1, function0, voiceModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceUsablePill$lambda$40(boolean z, int i, Composer composer, int i2) {
        VoiceUsablePill(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final VoiceCatalogViewModel rememberVoiceCatalogViewModel(final VoiceModelEnvironment voiceModels, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(voiceModels, "voiceModels");
        composer.startReplaceGroup(702437803);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(702437803, i, -1, "com.wangzan101.mika.voice.ui.rememberVoiceCatalogViewModel (VoiceSetup.kt:72)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, -954367824, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new VoicePlayer(context);
            composer.updateRememberedValue(objRememberedValue2);
        }
        final VoicePlayer voicePlayer = (VoicePlayer) objRememberedValue2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(voiceModels);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            VoiceCatalogStore catalog = voiceModels.getCatalog();
            VoiceCredentialStore credentialStore = voiceModels.getCredentialStore();
            if (credentialStore == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            Object voiceCatalogViewModel = new VoiceCatalogViewModel(voiceModels, new VoiceAccountManager(catalog, credentialStore), new VoiceModelProbe(voiceModels, new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceSetupKt.rememberVoiceCatalogViewModel$lambda$2$lambda$1(voiceModels, context, (VoiceModelRef) obj);
                }
            }, new VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2(voiceModels, context, null), new VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3(voiceModels, null)), coroutineScope, new VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1(voicePlayer, null), null, 32, null);
            composer.updateRememberedValue(voiceCatalogViewModel);
            objRememberedValue3 = voiceCatalogViewModel;
        }
        VoiceCatalogViewModel voiceCatalogViewModel2 = (VoiceCatalogViewModel) objRememberedValue3;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance = composer.changedInstance(voicePlayer);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceSetupKt.rememberVoiceCatalogViewModel$lambda$5$lambda$4(voicePlayer, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        EffectsKt.DisposableEffect(voiceCatalogViewModel2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue4, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return voiceCatalogViewModel2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechSession rememberVoiceCatalogViewModel$lambda$2$lambda$1(VoiceModelEnvironment voiceModelEnvironment, Context context, VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        return voiceModelEnvironment.getStt().start(context, ref, null, new SttHooks(null, null, null, null, null, false, null, null, 255, null));
    }

    public static final VoiceModelRef ensureInCatalog(VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption choice) {
        VoiceModel offer;
        Intrinsics.checkNotNullParameter(voiceCatalogViewModel, "<this>");
        Intrinsics.checkNotNullParameter(choice, "choice");
        Provider provider = choice.getProvider();
        if (provider != null && (offer = choice.getOffer()) != null) {
            return ProviderVoiceOffers.INSTANCE.adopt(voiceCatalogViewModel.getCatalog(), provider, offer, choice.getRef().getCapability());
        }
        return choice.getRef();
    }

    public static final void tryChoice(VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption choice, String sample) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(voiceCatalogViewModel, "<this>");
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(sample, "sample");
        VoiceModelRef voiceModelRefEnsureInCatalog = ensureInCatalog(voiceCatalogViewModel, choice);
        int i = WhenMappings.$EnumSwitchMapping$0[voiceModelRefEnsureInCatalog.getCapability().ordinal()];
        if (i == 1) {
            voiceCatalogViewModel.verifyStt(voiceModelRefEnsureInCatalog);
        } else if (i == 2) {
            voiceCatalogViewModel.verifyTts(voiceModelRefEnsureInCatalog, new TtsRequest(sample, null, null, null, 14, null));
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            voiceCatalogViewModel.verifyRealtime(voiceModelRefEnsureInCatalog);
        }
    }

    public static final String voiceSourceLabel(VoiceSource source, Composer composer, int i) {
        String strStringResource;
        Intrinsics.checkNotNullParameter(source, "source");
        composer.startReplaceGroup(91720353);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(91720353, i, -1, "com.wangzan101.mika.voice.ui.voiceSourceLabel (VoiceSetup.kt:119)");
        }
        if (Intrinsics.areEqual(source, VoiceSource.Device.INSTANCE)) {
            composer.startReplaceGroup(-2051050259);
            strStringResource = StringResources_androidKt.stringResource(R.string.voice_source_device, composer, 0);
            composer.endReplaceGroup();
        } else if (source instanceof VoiceSource.ChatAccount) {
            composer.startReplaceGroup(-2051047717);
            strStringResource = StringResources_androidKt.stringResource(R.string.voice_source_account, new Object[]{((VoiceSource.ChatAccount) source).getName()}, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (!(source instanceof VoiceSource.Service)) {
                composer.startReplaceGroup(-2051051377);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-2051044869);
            strStringResource = StringResources_androidKt.stringResource(R.string.voice_source_service, new Object[]{((VoiceSource.Service) source).getName()}, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String voiceTraitLabel(VoiceTrait voiceTrait, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-196606111);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-196606111, i, -1, "com.wangzan101.mika.voice.ui.voiceTraitLabel (VoiceSetup.kt:126)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[voiceTrait.ordinal()]) {
            case 1:
                i2 = R.string.voice_trait_live;
                break;
            case 2:
                i2 = R.string.voice_trait_after;
                break;
            case 3:
                i2 = R.string.voice_trait_free;
                break;
            case 4:
                i2 = R.string.voice_trait_streaming_read;
                break;
            case 5:
                i2 = R.string.voice_trait_whole_read;
                break;
            case 6:
                i2 = R.string.voice_trait_interruptible;
                break;
            case 7:
                i2 = R.string.voice_trait_phone_only;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0144  */
    /* JADX WARN: Code duplicated, block: B:106:0x0192  */
    /* JADX WARN: Code duplicated, block: B:110:0x019f  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0112  */
    /* JADX WARN: Code duplicated, block: B:94:0x0124  */
    /* JADX WARN: Code duplicated, block: B:96:0x0134  */
    /* JADX WARN: Code duplicated, block: B:99:0x0139  */
    public static final void VoiceOptionList(final List<VoiceOption> choices, final VoiceModelRef voiceModelRef, final String testLabel, final VoiceCatalogViewModel viewModel, final Function1<? super VoiceOption, Unit> onPick, final Function1<? super VoiceOption, Unit> onTest, Function1<? super VoiceOption, Boolean> function1, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super VoiceOption, Boolean> function3;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i5;
        Function1<? super VoiceOption, Boolean> function5;
        Function2<? super Composer, ? super Integer, Unit> function6;
        Composer composer2;
        final Function1<? super VoiceOption, Boolean> function7;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        Object objRememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(choices, "choices");
        Intrinsics.checkNotNullParameter(testLabel, "testLabel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onTest, "onTest");
        Composer composerStartRestartGroup = composer.startRestartGroup(-739638791);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(choices) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(voiceModelRef) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(testLabel) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(viewModel) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPick) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onTest) ? 131072 : 65536;
        }
        int i6 = i2 & 64;
        if (i6 == 0) {
            if ((1572864 & i) == 0) {
                function3 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                if ((12582912 & i) == 0) {
                    function4 = function2;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i3 |= i5;
                }
                if ((4793491 & i3) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(VoiceSetupKt.VoiceOptionList$lambda$7$lambda$6((VoiceOption) obj));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-739638791, i3, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList (VoiceSetup.kt:153)");
                    }
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1293401926, true, new C18352(function6, choices, viewModel, voiceModelRef, function5, onPick, SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), testLabel, onTest), composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function7 = function5;
                    function8 = function6;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function7 = function3;
                    composer2 = composerStartRestartGroup;
                    function8 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceSetupKt.VoiceOptionList$lambda$9(choices, voiceModelRef, testLabel, viewModel, onPick, onTest, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            function4 = function2;
            if ((4793491 & i3) == 4793490) {
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(VoiceSetupKt.VoiceOptionList$lambda$7$lambda$6((VoiceOption) obj));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-739638791, i3, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList (VoiceSetup.kt:153)");
                }
                composer2 = composerStartRestartGroup;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1293401926, true, new C18352(function6, choices, viewModel, voiceModelRef, function5, onPick, SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), testLabel, onTest), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function7 = function5;
                function8 = function6;
            } else {
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(VoiceSetupKt.VoiceOptionList$lambda$7$lambda$6((VoiceOption) obj));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-739638791, i3, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList (VoiceSetup.kt:153)");
                }
                composer2 = composerStartRestartGroup;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1293401926, true, new C18352(function6, choices, viewModel, voiceModelRef, function5, onPick, SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), testLabel, onTest), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function7 = function5;
                function8 = function6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceSetupKt.VoiceOptionList$lambda$9(choices, voiceModelRef, testLabel, viewModel, onPick, onTest, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        function3 = function1;
        i4 = i2 & 128;
        if (i4 != 0) {
            if ((12582912 & i) == 0) {
                function4 = function2;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            if ((4793491 & i3) == 4793490) {
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(VoiceSetupKt.VoiceOptionList$lambda$7$lambda$6((VoiceOption) obj));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-739638791, i3, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList (VoiceSetup.kt:153)");
                }
                composer2 = composerStartRestartGroup;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1293401926, true, new C18352(function6, choices, viewModel, voiceModelRef, function5, onPick, SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), testLabel, onTest), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function7 = function5;
                function8 = function6;
            } else {
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(VoiceSetupKt.VoiceOptionList$lambda$7$lambda$6((VoiceOption) obj));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-739638791, i3, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList (VoiceSetup.kt:153)");
                }
                composer2 = composerStartRestartGroup;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1293401926, true, new C18352(function6, choices, viewModel, voiceModelRef, function5, onPick, SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), testLabel, onTest), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function7 = function5;
                function8 = function6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceSetupKt.VoiceOptionList$lambda$9(choices, voiceModelRef, testLabel, viewModel, onPick, onTest, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        function4 = function2;
        if ((4793491 & i3) == 4793490) {
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(VoiceSetupKt.VoiceOptionList$lambda$7$lambda$6((VoiceOption) obj));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-739638791, i3, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList (VoiceSetup.kt:153)");
            }
            composer2 = composerStartRestartGroup;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1293401926, true, new C18352(function6, choices, viewModel, voiceModelRef, function5, onPick, SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), testLabel, onTest), composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function7 = function5;
            function8 = function6;
        } else {
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(VoiceSetupKt.VoiceOptionList$lambda$7$lambda$6((VoiceOption) obj));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-739638791, i3, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList (VoiceSetup.kt:153)");
            }
            composer2 = composerStartRestartGroup;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1293401926, true, new C18352(function6, choices, viewModel, voiceModelRef, function5, onPick, SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), testLabel, onTest), composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function7 = function5;
            function8 = function6;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSetupKt.VoiceOptionList$lambda$9(choices, voiceModelRef, testLabel, viewModel, onPick, onTest, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceSetupKt$VoiceOptionList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18352 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ List<VoiceOption> $choices;
        final /* synthetic */ Function2<Composer, Integer, Unit> $extraTop;
        final /* synthetic */ Function1<VoiceOption, Unit> $onPick;
        final /* synthetic */ Function1<VoiceOption, Unit> $onTest;
        final /* synthetic */ Function1<VoiceOption, Boolean> $pickable;
        final /* synthetic */ State<Map<String, VoiceProbeUi>> $probes$delegate;
        final /* synthetic */ VoiceModelRef $selected;
        final /* synthetic */ String $testLabel;
        final /* synthetic */ VoiceCatalogViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        C18352(Function2<? super Composer, ? super Integer, Unit> function2, List<VoiceOption> list, VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelRef voiceModelRef, Function1<? super VoiceOption, Boolean> function1, Function1<? super VoiceOption, Unit> function3, State<? extends Map<String, ? extends VoiceProbeUi>> state, MikaColors mikaColors, String str, Function1<? super VoiceOption, Unit> function4) {
            this.$extraTop = function2;
            this.$choices = list;
            this.$viewModel = voiceCatalogViewModel;
            this.$selected = voiceModelRef;
            this.$pickable = function1;
            this.$onPick = function3;
            this.$probes$delegate = state;
            this.$c = mikaColors;
            this.$testLabel = str;
            this.$onTest = function4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, VoiceOption voiceOption) {
            function1.invoke(voiceOption);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            final VoiceProbeUi.Idle idle;
            String strProbeFingerprint;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1293401926, i, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList.<anonymous> (VoiceSetup.kt:157)");
            }
            Function2<Composer, Integer, Unit> function2 = this.$extraTop;
            composer.startReplaceGroup(1713702990);
            int i2 = 0;
            if (function2 != null) {
                function2.invoke(composer, 0);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            List<VoiceOption> list = this.$choices;
            VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
            VoiceModelRef voiceModelRef = this.$selected;
            Function1<VoiceOption, Boolean> function1 = this.$pickable;
            Function2<Composer, Integer, Unit> function3 = this.$extraTop;
            final Function1<VoiceOption, Unit> function4 = this.$onPick;
            State<Map<String, VoiceProbeUi>> state = this.$probes$delegate;
            final MikaColors mikaColors = this.$c;
            String str = this.$testLabel;
            Function1<VoiceOption, Unit> function5 = this.$onTest;
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final VoiceOption voiceOption = (VoiceOption) obj;
                if (voiceOption.getOffer() != null || (strProbeFingerprint = voiceCatalogViewModel.probeFingerprint(voiceOption.getRef())) == null || (idle = (VoiceProbeUi) VoiceSetupKt.VoiceOptionList$lambda$8(state).get(strProbeFingerprint)) == null) {
                    idle = VoiceProbeUi.Idle.INSTANCE;
                }
                String strVoiceModelDisplayName = VoiceCatalogScreenKt.voiceModelDisplayName(voiceOption.getModel(), composer, i2);
                boolean zAreEqual = Intrinsics.areEqual(voiceOption.getRef(), voiceModelRef);
                boolean zBooleanValue = function1.invoke(voiceOption).booleanValue();
                State<Map<String, VoiceProbeUi>> state2 = state;
                String strVoiceSourceLabel = VoiceSetupKt.voiceSourceLabel(voiceOption.getSource(), composer, i2);
                boolean z = i3 == 0 && function3 == null;
                TextStyle modelIdStyle = ModelContextControlsKt.getModelIdStyle();
                Function2<Composer, Integer, Unit> function6 = function3;
                Function1<VoiceOption, Boolean> function7 = function1;
                VoiceModelRef voiceModelRef2 = voiceModelRef;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "voice-choice-" + voiceOption.getRef().getServiceId() + "-" + voiceOption.getRef().getModelId());
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(function4) | composer.changedInstance(voiceOption);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$VoiceOptionList$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.C18352.invoke$lambda$3$lambda$2$lambda$1(function4, voiceOption);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strVoiceModelDisplayName, zAreEqual, (Function0) objRememberedValue, strVoiceSourceLabel, z, zBooleanValue, modelIdStyle, ComposableLambdaKt.rememberComposableLambda(-737759277, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$VoiceOptionList$2$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i5) {
                        if ((i5 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-737759277, i5, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList.<anonymous>.<anonymous>.<anonymous> (VoiceSetup.kt:171)");
                        }
                        final VoiceOption voiceOption2 = voiceOption;
                        VoiceProbeUi voiceProbeUi = idle;
                        MikaColors mikaColors2 = mikaColors;
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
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
                        composer2.startReplaceGroup(1767286332);
                        if (!voiceOption2.getTraits().isEmpty()) {
                            float f = 4;
                            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1346472547, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$VoiceOptionList$2$1$2$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer3, Integer num) {
                                    invoke(flowRowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(FlowRowScope FlowRow, Composer composer3, int i6) {
                                    Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                                    if ((i6 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1346472547, i6, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceSetup.kt:174)");
                                    }
                                    for (VoiceTrait voiceTrait : voiceOption2.getTraits()) {
                                        ControlsKt.CapabilityTag(VoiceSetupKt.voiceTraitLabel(voiceTrait, composer3, 0), (voiceTrait == VoiceTrait.Live || voiceTrait == VoiceTrait.StreamingRead || voiceTrait == VoiceTrait.Interruptible) ? TagTone.Accent : TagTone.Neutral, composer3, 0, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 1573296, 57);
                        }
                        composer2.endReplaceGroup();
                        if (Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Idle.INSTANCE)) {
                            composer2.startReplaceGroup(-1048084072);
                            if (voiceOption2.getVerified()) {
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_verified, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), mikaColors2.getOk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65528);
                            }
                            composer2.endReplaceGroup();
                        } else if (Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Running.INSTANCE)) {
                            composer2.startReplaceGroup(-1047892244);
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_testing, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), mikaColors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65528);
                            composer2.endReplaceGroup();
                        } else if (voiceProbeUi instanceof VoiceProbeUi.Listening) {
                            composer2.startReplaceGroup(-1047713715);
                            composer2.startReplaceGroup(1767318713);
                            String transcript = ((VoiceProbeUi.Listening) voiceProbeUi).getTranscript();
                            if (StringsKt.isBlank(transcript)) {
                                transcript = StringResources_androidKt.stringResource(R.string.voice_catalog_listening, composer2, 0);
                            }
                            composer2.endReplaceGroup();
                            TextKt.m2375Text4IGK_g(transcript, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), mikaColors2.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65528);
                            composer2.endReplaceGroup();
                        } else if (voiceProbeUi instanceof VoiceProbeUi.Failed) {
                            composer2.startReplaceGroup(-1047510231);
                            TextKt.m2375Text4IGK_g(((VoiceProbeUi.Failed) voiceProbeUi).getError().getDetail(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), mikaColors2.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65528);
                            composer2.endReplaceGroup();
                        } else {
                            if (!Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Verified.INSTANCE)) {
                                composer2.startReplaceGroup(1767304901);
                                composer2.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composer2.startReplaceGroup(-1047364531);
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_verified, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), mikaColors2.getOk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65528);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), modifierTestTag, null, ComposableLambdaKt.rememberComposableLambda(186656043, true, new VoiceSetupKt$VoiceOptionList$2$1$3(idle, voiceOption, str, function5), composer, 54), composer, 14155776, 6, 512);
                i3 = i4;
                str = str;
                function5 = function5;
                mikaColors = mikaColors;
                function1 = function7;
                function3 = function6;
                voiceModelRef = voiceModelRef2;
                state = state2;
                i2 = 0;
                voiceCatalogViewModel = voiceCatalogViewModel;
                function4 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0211  */
    /* JADX WARN: Code duplicated, block: B:105:0x0219  */
    /* JADX WARN: Code duplicated, block: B:108:0x022f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:73:0x0106  */
    /* JADX WARN: Code duplicated, block: B:76:0x0128  */
    /* JADX WARN: Code duplicated, block: B:79:0x0131  */
    /* JADX WARN: Code duplicated, block: B:81:0x0146  */
    /* JADX WARN: Code duplicated, block: B:84:0x0169  */
    /* JADX WARN: Code duplicated, block: B:86:0x017c  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e  */
    /* JADX WARN: Code duplicated, block: B:90:0x018b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0193  */
    /* JADX WARN: Code duplicated, block: B:96:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:99:0x0208  */
    public static final void VoicePickerSheet(final List<String> voices, final Function1<? super String, Unit> onPick, final Function0<Unit> onDismiss, VoiceModel voiceModel, Composer composer, final int i, final int i2) {
        int i3;
        VoiceModel voiceModel2;
        VoiceModel voiceModel3;
        Object objRememberedValue;
        final MutableState mutableState;
        ArrayList arrayList;
        Object objRememberedValue2;
        boolean z;
        Object objRememberedValue3;
        final VoiceModel voiceModel4;
        boolean z2;
        boolean zChanged;
        Object objRememberedValue4;
        boolean z3;
        boolean z4;
        Object objRememberedValue5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(voices, "voices");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(745542045);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(voices) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = 32;
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPick) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                voiceModel2 = voiceModel;
                i3 |= composerStartRestartGroup.changedInstance(voiceModel2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    voiceModel3 = null;
                } else {
                    voiceModel3 = voiceModel2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(745542045, i3, -1, "com.wangzan101.mika.voice.ui.VoicePickerSheet (VoiceSetup.kt:205)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-793626534);
                if (VoicePickerSheet$lambda$11(mutableState)) {
                    String strStringResource = StringResources_androidKt.stringResource(R.string.voice_enter_voice_id, composerStartRestartGroup, 0);
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_voice_id, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i6 = i3 & 896;
                    z4 = z3 | (i6 == 256);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (z4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceSetupKt.VoicePickerSheet$lambda$14$lambda$13(onPick, onDismiss, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    VoiceServicesScreenKt.TextEntryDialog(strStringResource, strStringResource2, onDismiss, (Function1) objRememberedValue5, "voice-id-input", composerStartRestartGroup, i6 | CpioConstants.C_ISBLK);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final VoiceModel voiceModel5 = voiceModel3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VoiceSetupKt.VoicePickerSheet$lambda$15(voices, onPick, onDismiss, voiceModel5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-793616788);
                List<String> list = voices;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (final String str : list) {
                    String strLabel = VoiceVoices.INSTANCE.label(voiceModel3, str);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 112) == i4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(str);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VoiceSetupKt.VoicePickerSheet$lambda$18$lambda$17$lambda$16(onPick, str);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    arrayList.add(new SheetAction(strLabel, null, false, (Function0) objRememberedValue4, 6, null));
                    i4 = 32;
                }
                composerStartRestartGroup.endReplaceGroup();
                ArrayList arrayList2 = arrayList;
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_enter_voice_id, composerStartRestartGroup, 0);
                ImageVector edit = MikaIcons.INSTANCE.getEdit();
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.VoicePickerSheet$lambda$20$lambda$19(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                List listPlus = CollectionsKt.plus((Collection<? extends SheetAction>) arrayList2, new SheetAction(strStringResource3, edit, false, (Function0) objRememberedValue2, 4, null));
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.voice_voice, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.VoicePickerSheet$lambda$22$lambda$21(onDismiss, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ActionSheetKt.ActionSheet(strStringResource4, listPlus, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                voiceModel4 = voiceModel3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                voiceModel4 = voiceModel2;
            }
            scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceSetupKt.VoicePickerSheet$lambda$23(voices, onPick, onDismiss, voiceModel4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        voiceModel2 = voiceModel;
        if ((i3 & 1171) == 1170) {
            if (i5 != 0) {
                voiceModel3 = null;
            } else {
                voiceModel3 = voiceModel2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(745542045, i3, -1, "com.wangzan101.mika.voice.ui.VoicePickerSheet (VoiceSetup.kt:205)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-793626534);
            if (VoicePickerSheet$lambda$11(mutableState)) {
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.voice_enter_voice_id, composerStartRestartGroup, 0);
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.voice_voice_id, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i7 = i3 & 896;
                z4 = z3 | (i7 == 256);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceSetupKt.VoicePickerSheet$lambda$14$lambda$13(onPick, onDismiss, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceSetupKt.VoicePickerSheet$lambda$14$lambda$13(onPick, onDismiss, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                VoiceServicesScreenKt.TextEntryDialog(strStringResource5, strStringResource6, onDismiss, (Function1) objRememberedValue5, "voice-id-input", composerStartRestartGroup, i7 | CpioConstants.C_ISBLK);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final VoiceModel voiceModel6 = voiceModel3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceSetupKt.VoicePickerSheet$lambda$15(voices, onPick, onDismiss, voiceModel6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-793616788);
            List<String> list2 = voices;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            while (r4.hasNext()) {
                String strLabel2 = VoiceVoices.INSTANCE.label(voiceModel3, str);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 112) == i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(str);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.VoicePickerSheet$lambda$18$lambda$17$lambda$16(onPick, str);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.VoicePickerSheet$lambda$18$lambda$17$lambda$16(onPick, str);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                arrayList.add(new SheetAction(strLabel2, null, false, (Function0) objRememberedValue4, 6, null));
                i4 = 32;
            }
            composerStartRestartGroup.endReplaceGroup();
            ArrayList arrayList3 = arrayList;
            String strStringResource7 = StringResources_androidKt.stringResource(R.string.voice_enter_voice_id, composerStartRestartGroup, 0);
            ImageVector edit2 = MikaIcons.INSTANCE.getEdit();
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceSetupKt.VoicePickerSheet$lambda$20$lambda$19(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            List listPlus2 = CollectionsKt.plus((Collection<? extends SheetAction>) arrayList3, new SheetAction(strStringResource7, edit2, false, (Function0) objRememberedValue2, 4, null));
            String strStringResource8 = StringResources_androidKt.stringResource(R.string.voice_voice, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i3 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceSetupKt.VoicePickerSheet$lambda$22$lambda$21(onDismiss, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceSetupKt.VoicePickerSheet$lambda$22$lambda$21(onDismiss, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ActionSheetKt.ActionSheet(strStringResource8, listPlus2, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            voiceModel4 = voiceModel3;
        } else {
            if (i5 != 0) {
                voiceModel3 = null;
            } else {
                voiceModel3 = voiceModel2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(745542045, i3, -1, "com.wangzan101.mika.voice.ui.VoicePickerSheet (VoiceSetup.kt:205)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-793626534);
            if (VoicePickerSheet$lambda$11(mutableState)) {
                String strStringResource9 = StringResources_androidKt.stringResource(R.string.voice_enter_voice_id, composerStartRestartGroup, 0);
                String strStringResource10 = StringResources_androidKt.stringResource(R.string.voice_voice_id, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i8 = i3 & 896;
                z4 = z3 | (i8 == 256);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceSetupKt.VoicePickerSheet$lambda$14$lambda$13(onPick, onDismiss, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceSetupKt.VoicePickerSheet$lambda$14$lambda$13(onPick, onDismiss, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                VoiceServicesScreenKt.TextEntryDialog(strStringResource9, strStringResource10, onDismiss, (Function1) objRememberedValue5, "voice-id-input", composerStartRestartGroup, i8 | CpioConstants.C_ISBLK);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final VoiceModel voiceModel7 = voiceModel3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceSetupKt.VoicePickerSheet$lambda$15(voices, onPick, onDismiss, voiceModel7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-793616788);
            List<String> list3 = voices;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            while (r4.hasNext()) {
                String strLabel3 = VoiceVoices.INSTANCE.label(voiceModel3, str);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 112) == i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(str);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.VoicePickerSheet$lambda$18$lambda$17$lambda$16(onPick, str);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.VoicePickerSheet$lambda$18$lambda$17$lambda$16(onPick, str);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                arrayList.add(new SheetAction(strLabel3, null, false, (Function0) objRememberedValue4, 6, null));
                i4 = 32;
            }
            composerStartRestartGroup.endReplaceGroup();
            ArrayList arrayList4 = arrayList;
            String strStringResource11 = StringResources_androidKt.stringResource(R.string.voice_enter_voice_id, composerStartRestartGroup, 0);
            ImageVector edit3 = MikaIcons.INSTANCE.getEdit();
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceSetupKt.VoicePickerSheet$lambda$20$lambda$19(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            List listPlus3 = CollectionsKt.plus((Collection<? extends SheetAction>) arrayList4, new SheetAction(strStringResource11, edit3, false, (Function0) objRememberedValue2, 4, null));
            String strStringResource12 = StringResources_androidKt.stringResource(R.string.voice_voice, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i3 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceSetupKt.VoicePickerSheet$lambda$22$lambda$21(onDismiss, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceSetupKt.VoicePickerSheet$lambda$22$lambda$21(onDismiss, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ActionSheetKt.ActionSheet(strStringResource12, listPlus3, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            voiceModel4 = voiceModel3;
        }
        scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSetupKt.VoicePickerSheet$lambda$23(voices, onPick, onDismiss, voiceModel4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean VoicePickerSheet$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void VoicePickerSheet$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePickerSheet$lambda$14$lambda$13(Function1 function1, Function0 function0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePickerSheet$lambda$18$lambda$17$lambda$16(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePickerSheet$lambda$20$lambda$19(MutableState mutableState) {
        VoicePickerSheet$lambda$12(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePickerSheet$lambda$22$lambda$21(Function0 function0, MutableState mutableState) {
        if (!VoicePickerSheet$lambda$11(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void VoiceMoreServices(final Function0<Unit> onOpenServices, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onOpenServices, "onOpenServices");
        Composer composerStartRestartGroup = composer.startRestartGroup(218315303);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onOpenServices) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(218315303, i2, -1, "com.wangzan101.mika.voice.ui.VoiceMoreServices (VoiceSetup.kt:222)");
            }
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_more_label, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(662755124, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt.VoiceMoreServices.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(662755124, i3, -1, "com.wangzan101.mika.voice.ui.VoiceMoreServices.<anonymous> (VoiceSetup.kt:225)");
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getPlus(), StringResources_androidKt.stringResource(R.string.voice_more_services, composer2, 0), null, true, 0L, null, null, null, 0L, onOpenServices, null, 0, null, ComposableSingletons$VoiceSetupKt.INSTANCE.m9340getLambda$1842945549$app_release(), composer2, 3078, 3072, 7668);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSetupKt.VoiceMoreServices$lambda$24(onOpenServices, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final VoiceModel modelOf(VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceModelRef voiceModelRef) {
        Intrinsics.checkNotNullParameter(voiceCatalogSnapshot, "<this>");
        Object obj = null;
        if (voiceModelRef == null) {
            return null;
        }
        for (Object obj2 : voiceCatalogSnapshot.getModels()) {
            VoiceModel voiceModel = (VoiceModel) obj2;
            if (Intrinsics.areEqual(voiceModel.getServiceId(), voiceModelRef.getServiceId()) && Intrinsics.areEqual(voiceModel.getId(), voiceModelRef.getModelId())) {
                obj = obj2;
                break;
            }
        }
        return (VoiceModel) obj;
    }

    public static final String nameOf(VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceModelRef voiceModelRef, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(voiceCatalogSnapshot, "<this>");
        composer.startReplaceGroup(-2072628208);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2072628208, i, -1, "com.wangzan101.mika.voice.ui.nameOf (VoiceSetup.kt:235)");
        }
        VoiceModel voiceModelModelOf = modelOf(voiceCatalogSnapshot, voiceModelRef);
        String strVoiceModelDisplayName = voiceModelModelOf == null ? null : VoiceCatalogScreenKt.voiceModelDisplayName(voiceModelModelOf, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strVoiceModelDisplayName;
    }

    public static final int voiceServiceCount(VoiceCatalogSnapshot snapshot, List<Provider> providers) {
        int i;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(providers, "providers");
        List<Provider> list = providers;
        int i2 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (Provider provider : list) {
                if (ProviderVoiceOffers.INSTANCE.offers(provider).isEmpty()) {
                    List<VoiceService> services = snapshot.getServices();
                    if (!(services instanceof Collection) || !services.isEmpty()) {
                        Iterator<T> it = services.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                VoiceAccount account = ((VoiceService) it.next()).getAccount();
                                VoiceAccount.ExistingProvider existingProvider = account instanceof VoiceAccount.ExistingProvider ? (VoiceAccount.ExistingProvider) account : null;
                                if (Intrinsics.areEqual(existingProvider != null ? existingProvider.getProviderId() : null, provider.getId())) {
                                }
                            }
                        }
                    }
                }
                i++;
                if (i < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<VoiceService> services2 = snapshot.getServices();
        if (!(services2 instanceof Collection) || !services2.isEmpty()) {
            for (VoiceService voiceService : services2) {
                if (!(voiceService.getAccount() instanceof VoiceAccount.ExistingProvider) && !Intrinsics.areEqual(voiceService.getId(), SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE().getId()) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i + 1 + i2;
    }

    public static final void VoiceHubSection(final VoiceCatalogSnapshot snapshot, final List<Provider> providers, final boolean z, final Function0<Unit> onStt, final Function0<Unit> onTts, final Function0<Unit> onCallMode, final Function0<Unit> onServices, Composer composer, final int i) {
        int i2;
        String strNameOf;
        Composer composer2;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(onStt, "onStt");
        Intrinsics.checkNotNullParameter(onTts, "onTts");
        Intrinsics.checkNotNullParameter(onCallMode, "onCallMode");
        Intrinsics.checkNotNullParameter(onServices, "onServices");
        Composer composerStartRestartGroup = composer.startRestartGroup(1556507767);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(snapshot) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(providers) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onStt) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onTts) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCallMode) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onServices) ? 1048576 : 524288;
        }
        if ((599187 & i2) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1556507767, i2, -1, "com.wangzan101.mika.voice.ui.VoiceHubSection (VoiceSetup.kt:260)");
            }
            final VoiceSelections selections = snapshot.getSelections();
            SttSelection stt = selections.getStt();
            if (Intrinsics.areEqual(stt, SttSelection.Off.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(1155356701);
                strNameOf = StringResources_androidKt.stringResource(R.string.voice_hub_off, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(stt, SttSelection.Auto.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(1155358883);
                strNameOf = StringResources_androidKt.stringResource(R.string.voice_source_device, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(stt instanceof SttSelection.Model)) {
                    composerStartRestartGroup.startReplaceGroup(1155354960);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(1456465096);
                strNameOf = nameOf(snapshot, ((SttSelection.Model) stt).getRef(), composerStartRestartGroup, i2 & 14);
                if (strNameOf == null) {
                    strNameOf = StringResources_androidKt.stringResource(R.string.voice_hub_none, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            final String str = strNameOf;
            int i3 = i2 & 14;
            final String strNameOf2 = nameOf(snapshot, selections.getTts(), composerStartRestartGroup, i3);
            final String strNameOf3 = nameOf(snapshot, selections.getRealtime(), composerStartRestartGroup, i3);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_hub_group, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            composer2 = composerStartRestartGroup;
            SurfacesKt.GroupCard(TestTagKt.testTag(Modifier.INSTANCE, "voice-hub"), ComposableLambdaKt.rememberComposableLambda(-320274236, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt.VoiceHubSection.1

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceSetupKt$VoiceHubSection$1$WhenMappings */
                /* JADX INFO: compiled from: VoiceSetup.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[CallEngine.values().length];
                        try {
                            iArr[CallEngine.Standard.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[CallEngine.Realtime.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:20:0x00da  */
                /* JADX WARN: Code duplicated, block: B:22:0x00dd  */
                /* JADX WARN: Code duplicated, block: B:25:0x00e2  */
                /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
                /* JADX WARN: Code duplicated, block: B:28:0x00ea  */
                /* JADX WARN: Code duplicated, block: B:32:0x00fa  */
                /* JADX WARN: Code duplicated, block: B:35:0x014b  */
                /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
                public final void invoke(ColumnScope GroupCard, Composer composer3, int i4) {
                    int i5;
                    String strStringResource;
                    int i6;
                    final boolean z2;
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-320274236, i4, -1, "com.wangzan101.mika.voice.ui.VoiceHubSection.<anonymous> (VoiceSetup.kt:271)");
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getMic(), StringResources_androidKt.stringResource(R.string.voice_hub_stt, composer3, 0), str, true, 0L, null, null, null, 0L, onStt, TestTagKt.testTag(Modifier.INSTANCE, "voice-hub-stt"), 0, null, ComposableSingletons$VoiceSetupKt.INSTANCE.m9341getLambda$330483901$app_release(), composer3, 3078, 3078, 6640);
                    ImageVector sound = MikaIcons.INSTANCE.getSound();
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_hub_tts, composer3, 0);
                    if (z) {
                        composer3.startReplaceGroup(2127856268);
                        strStringResource = strNameOf2;
                        if (strStringResource == null) {
                            i5 = R.string.voice_hub_none;
                        }
                        composer3.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(sound, strStringResource2, strStringResource, false, 0L, null, null, null, 0L, onTts, TestTagKt.testTag(Modifier.INSTANCE, "voice-hub-tts"), 0, null, ComposableSingletons$VoiceSetupKt.INSTANCE.getLambda$1005964986$app_release(), composer3, 6, 3078, 6648);
                        CallEngine resolvedEngine = selections.getResolvedEngine();
                        i6 = WhenMappings.$EnumSwitchMapping$0[resolvedEngine.ordinal()];
                        if (i6 == 1) {
                            if (i6 == 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (strNameOf3 == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else if (!CallModeScreenKt.listenUnusableForCalls(selections) || selections.getTts() == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getHandset(), StringResources_androidKt.stringResource(R.string.voice_hub_call_mode, composer3, 0), CallModeScreenKt.callModeLine(snapshot, resolvedEngine, composer3, 0), false, 0L, null, null, null, 0L, onCallMode, TestTagKt.testTag(Modifier.INSTANCE, "voice-hub-call-mode"), 0, null, ComposableLambdaKt.rememberComposableLambda(645505275, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt.VoiceHubSection.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i7) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i7 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(645505275, i7, -1, "com.wangzan101.mika.voice.ui.VoiceHubSection.<anonymous>.<anonymous> (VoiceSetup.kt:283)");
                                }
                                composer4.startReplaceGroup(1855279182);
                                if (z2) {
                                    ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_hub_setup, composer4, 0), PillTone.Warn, null, composer4, 48, 4);
                                }
                                composer4.endReplaceGroup();
                                RowsKt.RowChevron(composer4, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 6, 3078, 6648);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    composer3.startReplaceGroup(1454115626);
                    i5 = R.string.voice_hub_off;
                    strStringResource = StringResources_androidKt.stringResource(i5, composer3, 0);
                    composer3.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(sound, strStringResource2, strStringResource, false, 0L, null, null, null, 0L, onTts, TestTagKt.testTag(Modifier.INSTANCE, "voice-hub-tts"), 0, null, ComposableSingletons$VoiceSetupKt.INSTANCE.getLambda$1005964986$app_release(), composer3, 6, 3078, 6648);
                    CallEngine resolvedEngine2 = selections.getResolvedEngine();
                    i6 = WhenMappings.$EnumSwitchMapping$0[resolvedEngine2.ordinal()];
                    if (i6 == 1) {
                        if (CallModeScreenKt.listenUnusableForCalls(selections)) {
                        }
                        z2 = true;
                    } else {
                        if (i6 == 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (strNameOf3 == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getHandset(), StringResources_androidKt.stringResource(R.string.voice_hub_call_mode, composer3, 0), CallModeScreenKt.callModeLine(snapshot, resolvedEngine2, composer3, 0), false, 0L, null, null, null, 0L, onCallMode, TestTagKt.testTag(Modifier.INSTANCE, "voice-hub-call-mode"), 0, null, ComposableLambdaKt.rememberComposableLambda(645505275, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt.VoiceHubSection.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                            invoke(rowScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer4, int i7) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i7 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(645505275, i7, -1, "com.wangzan101.mika.voice.ui.VoiceHubSection.<anonymous>.<anonymous> (VoiceSetup.kt:283)");
                            }
                            composer4.startReplaceGroup(1855279182);
                            if (z2) {
                                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_hub_setup, composer4, 0), PillTone.Warn, null, composer4, 48, 4);
                            }
                            composer4.endReplaceGroup();
                            RowsKt.RowChevron(composer4, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 6, 3078, 6648);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, 54, 0);
            SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(1518099501, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt.VoiceHubSection.2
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
                        ComposerKt.traceEventStart(1518099501, i4, -1, "com.wangzan101.mika.voice.ui.VoiceHubSection.<anonymous> (VoiceSetup.kt:288)");
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getKey(), StringResources_androidKt.stringResource(R.string.voice_hub_services, composer3, 0), StringResources_androidKt.stringResource(R.string.voice_hub_services_sub, new Object[]{Integer.valueOf(VoiceSetupKt.voiceServiceCount(snapshot, providers))}, composer3, 0), true, 0L, null, null, null, 0L, onServices, TestTagKt.testTag(Modifier.INSTANCE, "voice-hub-services"), 0, null, ComposableSingletons$VoiceSetupKt.INSTANCE.getLambda$296546028$app_release(), composer3, 3078, 3078, 6640);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, 54, 0);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_hub_footer, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSetupKt.VoiceHubSection$lambda$31(snapshot, providers, z, onStt, onTts, onCallMode, onServices, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RealtimeVoiceScreen(final ProviderStore store, final Function0<Unit> onBack, final Function0<Unit> onOpenCalls, final Function0<Unit> onOpenServices, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenCalls, "onOpenCalls");
        Intrinsics.checkNotNullParameter(onOpenServices, "onOpenServices");
        Composer composerStartRestartGroup = composer.startRestartGroup(1737036605);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenCalls) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenServices) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1737036605, i3, -1, "com.wangzan101.mika.voice.ui.RealtimeVoiceScreen (VoiceSetup.kt:300)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = VoiceModelEnvironment.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            VoiceModelEnvironment voiceModelEnvironment = (VoiceModelEnvironment) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            VoiceCatalogViewModel voiceCatalogViewModelRememberVoiceCatalogViewModel = rememberVoiceCatalogViewModel(voiceModelEnvironment, composerStartRestartGroup, 0);
            State stateCollectAsState = SnapshotStateKt.collectAsState(voiceModelEnvironment.getCatalog().getState(), null, composerStartRestartGroup, 0, 1);
            List<VoiceOption> listVoiceOptions = VoiceOptionsKt.voiceOptions(VoiceCapability.REALTIME, RealtimeVoiceScreen$lambda$33(stateCollectAsState), RealtimeVoiceScreen$lambda$34(SnapshotStateKt.collectAsState(store.getProviders(), null, composerStartRestartGroup, 0, 1)));
            VoiceModelRef realtime = RealtimeVoiceScreen$lambda$33(stateCollectAsState).getSelections().getRealtime();
            VoiceModel voiceModelModelOf = modelOf(RealtimeVoiceScreen$lambda$33(stateCollectAsState), realtime);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceSetupKt.RealtimeVoiceScreen$lambda$36$lambda$35();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(StringResources_androidKt.stringResource(R.string.voice_hub_realtime, composerStartRestartGroup, 0), onBack, ComposableLambdaKt.rememberComposableLambda(-2048485793, true, new AnonymousClass1(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), realtime, listVoiceOptions, voiceCatalogViewModelRememberVoiceCatalogViewModel, voiceModelEnvironment, voiceModelModelOf, (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6), onOpenServices, onOpenCalls, stateCollectAsState), composer2, 54), composer2, (i3 & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSetupKt.RealtimeVoiceScreen$lambda$39(store, onBack, onOpenCalls, onOpenServices, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RealtimeVoiceScreen$lambda$36$lambda$35() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RealtimeVoiceScreen$lambda$37(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RealtimeVoiceScreen$lambda$38(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ List<VoiceOption> $choices;
        final /* synthetic */ Function0<Unit> $onOpenCalls;
        final /* synthetic */ Function0<Unit> $onOpenServices;
        final /* synthetic */ VoiceModelRef $selected;
        final /* synthetic */ VoiceModel $selectedModel;
        final /* synthetic */ State<VoiceCatalogSnapshot> $snapshot$delegate;
        final /* synthetic */ VoiceCatalogViewModel $viewModel;
        final /* synthetic */ VoiceModelEnvironment $voiceModels;
        final /* synthetic */ MutableState<Boolean> $voicesOpen$delegate;

        AnonymousClass1(MikaColors mikaColors, VoiceModelRef voiceModelRef, List<VoiceOption> list, VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelEnvironment voiceModelEnvironment, VoiceModel voiceModel, MutableState<Boolean> mutableState, Function0<Unit> function0, Function0<Unit> function1, State<VoiceCatalogSnapshot> state) {
            this.$c = mikaColors;
            this.$selected = voiceModelRef;
            this.$choices = list;
            this.$viewModel = voiceCatalogViewModel;
            this.$voiceModels = voiceModelEnvironment;
            this.$selectedModel = voiceModel;
            this.$voicesOpen$delegate = mutableState;
            this.$onOpenServices = function0;
            this.$onOpenCalls = function1;
            this.$snapshot$delegate = state;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(VoiceModelEnvironment voiceModelEnvironment, VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption choice) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            voiceModelEnvironment.getRealtime().select(VoiceSetupKt.ensureInCatalog(voiceCatalogViewModel, choice));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption choice) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
            Intrinsics.checkNotNullParameter(choice, "choice");
            VoiceSetupKt.tryChoice(voiceCatalogViewModel, choice, "");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$5$lambda$4(VoiceOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return !it.getTraits().contains(VoiceTrait.PhoneOnly);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceSetup.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ RealtimeBinding $binding;
            final /* synthetic */ MutableState<Boolean> $voicesOpen$delegate;

            AnonymousClass4(RealtimeBinding realtimeBinding, MutableState<Boolean> mutableState) {
                this.$binding = realtimeBinding;
                this.$voicesOpen$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                VoiceSetupKt.RealtimeVoiceScreen$lambda$38(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-423294087, i, -1, "com.wangzan101.mika.voice.ui.RealtimeVoiceScreen.<anonymous>.<anonymous> (VoiceSetup.kt:334)");
                }
                final String speaker = this.$binding.getSpeaker();
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_voice, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$voicesOpen$delegate);
                final MutableState<Boolean> mutableState = this.$voicesOpen$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceSetupKt.AnonymousClass1.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "realtime-voice"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1101171464, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt.RealtimeVoiceScreen.1.4.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1101171464, i2, -1, "com.wangzan101.mika.voice.ui.RealtimeVoiceScreen.<anonymous>.<anonymous>.<anonymous> (VoiceSetup.kt:337)");
                        }
                        composer2.startReplaceGroup(-1663820997);
                        String strStringResource2 = StringsKt.isBlank(speaker) ? StringResources_androidKt.stringResource(R.string.voice_voice_default, composer2, 0) : VoiceVoices.INSTANCE.label(speaker);
                        composer2.endReplaceGroup();
                        RowsKt.RowValue(strStringResource2, null, composer2, 0, 2);
                        RowsKt.RowChevron(composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3078, 6644);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(VoiceModelEnvironment voiceModelEnvironment, VoiceModel voiceModel, RealtimeBinding realtimeBinding, String voice) {
            Intrinsics.checkNotNullParameter(voice, "voice");
            voiceModelEnvironment.getCatalog().upsertModel(voiceModel.copy((254 & 1) != 0 ? voiceModel.serviceId : null, (254 & 2) != 0 ? voiceModel.id : null, (254 & 4) != 0 ? voiceModel.displayName : null, (254 & 8) != 0 ? voiceModel.stt : null, (254 & 16) != 0 ? voiceModel.tts : null, (254 & 32) != 0 ? voiceModel.realtime : RealtimeBinding.copy$default(realtimeBinding, null, null, voice, 3, null), (254 & 64) != 0 ? voiceModel.origin : null, (254 & 128) != 0 ? voiceModel.guessed : false));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(MutableState mutableState) {
            VoiceSetupKt.RealtimeVoiceScreen$lambda$38(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            int i2;
            int i3;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2048485793, i, -1, "com.wangzan101.mika.voice.ui.RealtimeVoiceScreen.<anonymous> (VoiceSetup.kt:312)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.realtime_lead, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), this.$c.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            composer.startReplaceGroup(-1499820556);
            if (this.$selected == null) {
                SurfacesKt.GroupCard(null, ComposableSingletons$VoiceSetupKt.INSTANCE.getLambda$580123249$app_release(), composer, 48, 1);
            }
            composer.endReplaceGroup();
            if (this.$choices.isEmpty()) {
                composer.startReplaceGroup(750442993);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.realtime_none_available, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
                composer.endReplaceGroup();
                i3 = 0;
                i2 = 2;
            } else {
                composer.startReplaceGroup(750574774);
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_choices_label, composer, 0), null, composer, 0, 2);
                List<VoiceOption> list = this.$choices;
                VoiceModelRef voiceModelRef = this.$selected;
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_try_realtime, composer, 0);
                VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$voiceModels) | composer.changedInstance(this.$viewModel);
                final VoiceModelEnvironment voiceModelEnvironment = this.$voiceModels;
                final VoiceCatalogViewModel voiceCatalogViewModel2 = this.$viewModel;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceSetupKt.AnonymousClass1.invoke$lambda$1$lambda$0(voiceModelEnvironment, voiceCatalogViewModel2, (VoiceOption) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance2 = composer.changedInstance(this.$viewModel);
                final VoiceCatalogViewModel voiceCatalogViewModel3 = this.$viewModel;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceSetupKt.AnonymousClass1.invoke$lambda$3$lambda$2(voiceCatalogViewModel3, (VoiceOption) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function2 = (Function1) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(VoiceSetupKt.AnonymousClass1.invoke$lambda$5$lambda$4((VoiceOption) obj));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                i2 = 2;
                i3 = 0;
                VoiceSetupKt.VoiceOptionList(list, voiceModelRef, strStringResource, voiceCatalogViewModel, function1, function2, (Function1) objRememberedValue3, null, composer, 1572864, 128);
                composer.endReplaceGroup();
            }
            VoiceModel voiceModel = this.$selectedModel;
            final RealtimeBinding realtime = voiceModel != null ? voiceModel.getRealtime() : null;
            composer.startReplaceGroup(-1499789527);
            if (this.$selectedModel != null && realtime != null) {
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_settings_of, new Object[]{VoiceCatalogScreenKt.voiceModelDisplayName(this.$selectedModel, composer, i3)}, composer, i3), null, composer, i3, i2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-423294087, true, new AnonymousClass4(realtime, this.$voicesOpen$delegate), composer, 54), composer, 48, 1);
                if (VoiceSetupKt.RealtimeVoiceScreen$lambda$37(this.$voicesOpen$delegate)) {
                    List<String> listWithCurrent = VoiceVoices.INSTANCE.withCurrent(VoiceVoices.INSTANCE.realtime(realtime.getProtocol()), realtime.getSpeaker());
                    composer.startReplaceGroup(-1746271574);
                    boolean zChangedInstance3 = composer.changedInstance(this.$voiceModels) | composer.changedInstance(this.$selectedModel) | composer.changed(realtime);
                    final VoiceModelEnvironment voiceModelEnvironment2 = this.$voiceModels;
                    final VoiceModel voiceModel2 = this.$selectedModel;
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceSetupKt.AnonymousClass1.invoke$lambda$7$lambda$6(voiceModelEnvironment2, voiceModel2, realtime, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    Function1 function3 = (Function1) objRememberedValue4;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    boolean zChanged = composer.changed(this.$voicesOpen$delegate);
                    final MutableState<Boolean> mutableState = this.$voicesOpen$delegate;
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$RealtimeVoiceScreen$1$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VoiceSetupKt.AnonymousClass1.invoke$lambda$9$lambda$8(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    composer.endReplaceGroup();
                    VoiceSetupKt.VoicePickerSheet(listWithCurrent, function3, (Function0) objRememberedValue5, null, composer, 0, 8);
                }
            }
            composer.endReplaceGroup();
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.realtime_also_used, composer, i3), null, composer, i3, i2);
            final Function0<Unit> function0 = this.$onOpenCalls;
            final State<VoiceCatalogSnapshot> state = this.$snapshot$delegate;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1882464044, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt.RealtimeVoiceScreen.1.7
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i4) {
                    String strStringResource2;
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1882464044, i4, -1, "com.wangzan101.mika.voice.ui.RealtimeVoiceScreen.<anonymous>.<anonymous> (VoiceSetup.kt:351)");
                    }
                    VoiceModelRef callRealtime = VoiceSetupKt.RealtimeVoiceScreen$lambda$33(state).getSelections().getCallRealtime();
                    ImageVector phone = MikaIcons.INSTANCE.getPhone();
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_title, composer2, 0);
                    if (callRealtime == null) {
                        composer2.startReplaceGroup(866720538);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.realtime_calls_follow, composer2, 0);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(866722748);
                        int i5 = R.string.realtime_calls_own;
                        String strNameOf = VoiceSetupKt.nameOf(VoiceSetupKt.RealtimeVoiceScreen$lambda$33(state), callRealtime, composer2, 0);
                        if (strNameOf == null) {
                            strNameOf = callRealtime.getModelId();
                        }
                        strStringResource2 = StringResources_androidKt.stringResource(i5, new Object[]{strNameOf}, composer2, 0);
                        composer2.endReplaceGroup();
                    }
                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource3, strStringResource2, true, 0L, null, null, null, 0L, function0, null, 0, null, ComposableSingletons$VoiceSetupKt.INSTANCE.getLambda$1878495019$app_release(), composer2, 3078, 3072, 7664);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 48, 1);
            VoiceSetupKt.VoiceMoreServices(this.$onOpenServices, composer, i3);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.realtime_footer, composer, i3), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void VoiceUsablePill(final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-717866279);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-717866279, i2, -1, "com.wangzan101.mika.voice.ui.VoiceUsablePill (VoiceSetup.kt:366)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1620243033);
                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.voice_hub_ready, composerStartRestartGroup, 0), ValueTone.Ok, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1620245404);
                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_hub_setup, composerStartRestartGroup, 0), PillTone.Warn, null, composerStartRestartGroup, 48, 4);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSetupKt.VoiceUsablePill$lambda$40(z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberVoiceCatalogViewModel$lambda$5$lambda$4(final VoicePlayer voicePlayer, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$rememberVoiceCatalogViewModel$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                voicePlayer.stop();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, VoiceProbeUi> VoiceOptionList$lambda$8(State<? extends Map<String, ? extends VoiceProbeUi>> state) {
        return (Map) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot RealtimeVoiceScreen$lambda$33(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }

    private static final List<Provider> RealtimeVoiceScreen$lambda$34(State<? extends List<Provider>> state) {
        return state.getValue();
    }
}
