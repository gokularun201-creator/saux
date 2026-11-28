package com.wangzan101.mika.calls.ui;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallAudioMode;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.model.CallEngine;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.SttSelection;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.TtsSelectionController;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceSelections;
import com.wangzan101.mika.voice.model.VoiceVoices;
import com.wangzan101.mika.voice.ui.VoiceCatalogViewModel;
import com.wangzan101.mika.voice.ui.VoiceOption;
import com.wangzan101.mika.voice.ui.VoiceOptionsKt;
import com.wangzan101.mika.voice.ui.VoiceSetupKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: CallVoiceSetup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0007\u001a\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\u0089\u0001\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00192(\u0010\u001a\u001a$\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0019\u0012\u0004\u0012\u00020\u00010\u0019H\u0003¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010 \u001ae\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00192\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010*\u001a\u0015\u0010+\u001a\u00020\t2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\u0010,¨\u0006-²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"CallVoiceScreen", "", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "onBack", "Lkotlin/Function0;", "onOpenServices", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "followLine", "", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "RealtimeForCalls", "providers", "", "Lcom/wangzan101/mika/settings/Provider;", "viewModel", "Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "busy", "", "voicesOpen", "setVoicesOpen", "Lkotlin/Function1;", "run", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/calls/CallActionResult;", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Ljava/util/List;Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "callVoiceSummary", "(Lcom/wangzan101/mika/calls/CallRuntime;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "CallAudioScreen", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "audioDetail", "canConfigure", "canVerify", "onMode", "Lcom/wangzan101/mika/calls/CallAudioMode;", "onVerify", "(Lcom/wangzan101/mika/calls/CallConfig;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "callAudioSummary", "(Lcom/wangzan101/mika/calls/CallConfig;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "feedback"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallVoiceSetupKt {

    /* JADX INFO: compiled from: CallVoiceSetup.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallAudioScreen$lambda$30(CallConfig callConfig, String str, boolean z, boolean z2, Function1 function1, Function1 function2, Function0 function0, int i, Composer composer, int i2) {
        CallAudioScreen(callConfig, str, z, z2, function1, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceScreen$lambda$15(CallRuntime callRuntime, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        CallVoiceScreen(callRuntime, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RealtimeForCalls$lambda$22$lambda$21(boolean z, VoiceOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealtimeForCalls$lambda$28(CallRuntime callRuntime, VoiceCatalogSnapshot voiceCatalogSnapshot, List list, VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelEnvironment voiceModelEnvironment, boolean z, boolean z2, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        RealtimeForCalls(callRuntime, voiceCatalogSnapshot, list, voiceCatalogViewModel, voiceModelEnvironment, z, z2, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ VoiceCatalogSnapshot access$CallVoiceScreen$lambda$1(State state) {
        return CallVoiceScreen$lambda$1(state);
    }

    public static final /* synthetic */ boolean access$CallVoiceScreen$lambda$5(MutableState mutableState) {
        return CallVoiceScreen$lambda$5(mutableState);
    }

    public static final /* synthetic */ String access$followLine(VoiceCatalogSnapshot voiceCatalogSnapshot, Composer composer, int i) {
        return followLine(voiceCatalogSnapshot, composer, i);
    }

    public static final void CallVoiceScreen(final CallRuntime runtime, final Function0<Unit> onBack, final Function0<Unit> onOpenServices, Composer composer, final int i) {
        int i2;
        Composer composer2;
        VoiceModelRef ref;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenServices, "onOpenServices");
        Composer composerStartRestartGroup = composer.startRestartGroup(349739895);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenServices) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(349739895, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceScreen (CallVoiceSetup.kt:74)");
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
            VoiceCatalogViewModel voiceCatalogViewModelRememberVoiceCatalogViewModel = VoiceSetupKt.rememberVoiceCatalogViewModel(voiceModelEnvironment, composerStartRestartGroup, 0);
            State stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getRealtimeCatalog$app_release(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = ProviderStore.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(((ProviderStore) objRememberedValue2).getProviders(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue3 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue3).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String strStringResource = StringResources_androidKt.stringResource(R.string.calls_action_failed, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_try_sample, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallVoiceSetupKt.CallVoiceScreen$lambda$11$lambda$10();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 3072, 6);
            VoiceSelections selections = CallVoiceScreen$lambda$1(stateCollectAsState).getSelections();
            boolean z = selections.getCallEngine() == null && selections.getCallStt() == null && selections.getCallTts() == null && selections.getCallRealtime() == null;
            CallEngine resolvedCallEngine = selections.getResolvedCallEngine();
            SttSelection stt = selections.getStt();
            SttSelection.Model model = stt instanceof SttSelection.Model ? (SttSelection.Model) stt : null;
            VoiceModelRef voiceModelRef = (model == null || (ref = model.getRef()) == null || Intrinsics.areEqual(ref, SttSelectionController.INSTANCE.getSYSTEM_STT_REF())) ? null : ref;
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_voice_title, composerStartRestartGroup, 0);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-voice");
            C08941 c08941 = new C08941(z, resolvedCallEngine, coroutineScope, strStringResource, runtime, selections, voiceModelRef, voiceCatalogViewModelRememberVoiceCatalogViewModel, strStringResource2, mutableState3, voiceModelEnvironment, onOpenServices, mutableState2, mutableState, stateCollectAsState, stateCollectAsState2);
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(strStringResource3, onBack, modifierTestTag, null, null, ComposableLambdaKt.rememberComposableLambda(-980327216, true, c08941, composer2, 54), composer2, (i3 & 112) | 196992, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallVoiceSetupKt.CallVoiceScreen$lambda$15(runtime, onBack, onOpenServices, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallVoiceScreen$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallActionResult CallVoiceScreen$lambda$8(MutableState<CallActionResult> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallVoiceScreen$lambda$11$lambda$10() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallVoiceScreen$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceScreen$run(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<CallActionResult> mutableState2, String str, Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1) {
        if (CallVoiceScreen$lambda$5(mutableState)) {
            return;
        }
        CallVoiceScreen$lambda$6(mutableState, true);
        mutableState2.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallVoiceSetupKt$CallVoiceScreen$run$1(function1, str, mutableState2, mutableState, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallVoiceSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08941 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ CallEngine $engine;
        final /* synthetic */ String $failureText;
        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
        final /* synthetic */ boolean $follows;
        final /* synthetic */ Function0<Unit> $onOpenServices;
        final /* synthetic */ State<List<Provider>> $providers$delegate;
        final /* synthetic */ CallRuntime $runtime;
        final /* synthetic */ VoiceSelections $s;
        final /* synthetic */ String $sample;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ VoiceModelRef $sharedListen;
        final /* synthetic */ State<VoiceCatalogSnapshot> $snapshot$delegate;
        final /* synthetic */ VoiceCatalogViewModel $viewModel;
        final /* synthetic */ VoiceModelEnvironment $voiceModels;
        final /* synthetic */ MutableState<Boolean> $voicesOpen$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C08941(boolean z, CallEngine callEngine, CoroutineScope coroutineScope, String str, CallRuntime callRuntime, VoiceSelections voiceSelections, VoiceModelRef voiceModelRef, VoiceCatalogViewModel voiceCatalogViewModel, String str2, MutableState<Boolean> mutableState, VoiceModelEnvironment voiceModelEnvironment, Function0<Unit> function0, MutableState<CallActionResult> mutableState2, MutableState<Boolean> mutableState3, State<VoiceCatalogSnapshot> state, State<? extends List<Provider>> state2) {
            this.$follows = z;
            this.$engine = callEngine;
            this.$scope = coroutineScope;
            this.$failureText = str;
            this.$runtime = callRuntime;
            this.$s = voiceSelections;
            this.$sharedListen = voiceModelRef;
            this.$viewModel = voiceCatalogViewModel;
            this.$sample = str2;
            this.$voicesOpen$delegate = mutableState;
            this.$voiceModels = voiceModelEnvironment;
            this.$onOpenServices = function0;
            this.$feedback$delegate = mutableState2;
            this.$busy$delegate = mutableState3;
            this.$snapshot$delegate = state;
            this.$providers$delegate = state2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: CallVoiceSetup.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $busy$delegate;
            final /* synthetic */ CallEngine $engine;
            final /* synthetic */ String $failureText;
            final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
            final /* synthetic */ boolean $follows;
            final /* synthetic */ CallRuntime $runtime;
            final /* synthetic */ VoiceSelections $s;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ VoiceModelRef $sharedListen;
            final /* synthetic */ State<VoiceCatalogSnapshot> $snapshot$delegate;

            AnonymousClass2(VoiceSelections voiceSelections, VoiceModelRef voiceModelRef, boolean z, CoroutineScope coroutineScope, String str, CallRuntime callRuntime, CallEngine callEngine, MutableState<Boolean> mutableState, State<VoiceCatalogSnapshot> state, MutableState<CallActionResult> mutableState2) {
                this.$s = voiceSelections;
                this.$sharedListen = voiceModelRef;
                this.$follows = z;
                this.$scope = coroutineScope;
                this.$failureText = str;
                this.$runtime = callRuntime;
                this.$engine = callEngine;
                this.$busy$delegate = mutableState;
                this.$snapshot$delegate = state;
                this.$feedback$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(boolean z, CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str) {
                if (!z) {
                    CallVoiceSetupKt.CallVoiceScreen$run(coroutineScope, mutableState, mutableState2, str, new CallVoiceSetupKt$CallVoiceScreen$1$2$1$1$1(callRuntime, null));
                }
                return Unit.INSTANCE;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v19 ??, still in use, count: 1, list:
                  (r2v19 ?? I:java.lang.Object) from 0x0178: INVOKE (r26v0 ?? I:androidx.compose.runtime.Composer), (r2v19 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:318)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            public final void invoke(
            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v19 ??, still in use, count: 1, list:
                  (r2v19 ?? I:java.lang.Object) from 0x0178: INVOKE (r26v0 ?? I:androidx.compose.runtime.Composer), (r2v19 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:318)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(boolean z, CallRuntime callRuntime, CallEngine callEngine, VoiceModelRef voiceModelRef, VoiceSelections voiceSelections, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str) {
                if (z) {
                    CallVoiceSetupKt.CallVoiceScreen$run(coroutineScope, mutableState, mutableState2, str, new CallVoiceSetupKt$CallVoiceScreen$1$2$2$1$1(callRuntime, callEngine, voiceModelRef, voiceSelections, null));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(CallEngine callEngine, CallRuntime callRuntime, VoiceSelections voiceSelections, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str, int i) {
            CallEngine callEngine2 = i == 0 ? CallEngine.Standard : CallEngine.Realtime;
            if (callEngine2 != callEngine) {
                CallVoiceSetupKt.CallVoiceScreen$run(coroutineScope, mutableState, mutableState2, str, new CallVoiceSetupKt$CallVoiceScreen$1$3$1$1(callRuntime, callEngine2, voiceSelections, null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(CallRuntime callRuntime, VoiceCatalogViewModel voiceCatalogViewModel, VoiceSelections voiceSelections, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str, VoiceOption option) {
            Intrinsics.checkNotNullParameter(option, "option");
            CallVoiceSetupKt.CallVoiceScreen$run(coroutineScope, mutableState, mutableState2, str, new CallVoiceSetupKt$CallVoiceScreen$1$5$1$1(callRuntime, voiceCatalogViewModel, option, voiceSelections, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(VoiceCatalogViewModel voiceCatalogViewModel, String str, VoiceOption option) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
            Intrinsics.checkNotNullParameter(option, "option");
            VoiceSetupKt.tryChoice(voiceCatalogViewModel, option, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$9$lambda$8(MutableState mutableState, VoiceOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return !CallVoiceSetupKt.CallVoiceScreen$lambda$5(mutableState);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11(CallRuntime callRuntime, VoiceSelections voiceSelections, VoiceCatalogViewModel voiceCatalogViewModel, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str, VoiceOption option) {
            Intrinsics.checkNotNullParameter(option, "option");
            CallVoiceSetupKt.CallVoiceScreen$run(coroutineScope, mutableState, mutableState2, str, new CallVoiceSetupKt$CallVoiceScreen$1$9$1$1(callRuntime, voiceSelections, voiceCatalogViewModel, option, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13(VoiceCatalogViewModel voiceCatalogViewModel, String str, VoiceOption option) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
            Intrinsics.checkNotNullParameter(option, "option");
            VoiceSetupKt.tryChoice(voiceCatalogViewModel, option, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$16$lambda$15(MutableState mutableState, VoiceOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return !CallVoiceSetupKt.CallVoiceScreen$lambda$5(mutableState);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$12, reason: invalid class name */
        /* JADX INFO: compiled from: CallVoiceSetup.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass12 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ VoiceModel $model;
            final /* synthetic */ VoiceSelections $s;
            final /* synthetic */ MutableState<Boolean> $voicesOpen$delegate;

            AnonymousClass12(MutableState<Boolean> mutableState, VoiceSelections voiceSelections, VoiceModel voiceModel) {
                this.$voicesOpen$delegate = mutableState;
                this.$s = voiceSelections;
                this.$model = voiceModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                CallVoiceSetupKt.CallVoiceScreen$lambda$13(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(796392620, i, -1, "com.wangzan101.mika.calls.ui.CallVoiceScreen.<anonymous>.<anonymous> (CallVoiceSetup.kt:163)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_voice, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$voicesOpen$delegate);
                final MutableState<Boolean> mutableState = this.$voicesOpen$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$12$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallVoiceSetupKt.C08941.AnonymousClass12.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-voice-tts-voice");
                final VoiceSelections voiceSelections = this.$s;
                final VoiceModel voiceModel = this.$model;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(-400132757, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt.CallVoiceScreen.1.12.2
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
                            ComposerKt.traceEventStart(-400132757, i2, -1, "com.wangzan101.mika.calls.ui.CallVoiceScreen.<anonymous>.<anonymous>.<anonymous> (CallVoiceSetup.kt:165)");
                        }
                        composer2.startReplaceGroup(2019478531);
                        String strStringResource2 = StringsKt.isBlank(voiceSelections.getCallTtsVoice()) ? StringResources_androidKt.stringResource(R.string.voice_voice_default, composer2, 0) : VoiceVoices.INSTANCE.label(voiceModel, voiceSelections.getCallTtsVoice());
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
        public static final Unit invoke$lambda$18$lambda$17(CallRuntime callRuntime, VoiceSelections voiceSelections, VoiceModelRef voiceModelRef, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str, String picked) {
            Intrinsics.checkNotNullParameter(picked, "picked");
            CallVoiceSetupKt.CallVoiceScreen$run(coroutineScope, mutableState, mutableState2, str, new CallVoiceSetupKt$CallVoiceScreen$1$13$1$1(callRuntime, voiceSelections, voiceModelRef, picked, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$19(MutableState mutableState) {
            CallVoiceSetupKt.CallVoiceScreen$lambda$13(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21(MutableState mutableState, boolean z) {
            CallVoiceSetupKt.CallVoiceScreen$lambda$13(mutableState, z);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-980327216, i, -1, "com.wangzan101.mika.calls.ui.CallVoiceScreen.<anonymous> (CallVoiceSetup.kt:109)");
            }
            float f = 12;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_voice_phone_lead, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), MikaTheme.INSTANCE.getColors(composer, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            CallActionResult callActionResultCallVoiceScreen$lambda$8 = CallVoiceSetupKt.CallVoiceScreen$lambda$8(this.$feedback$delegate);
            composer.startReplaceGroup(-1496611288);
            if (callActionResultCallVoiceScreen$lambda$8 != null) {
                CallSettingsScreenKt.CallFeedback(callActionResultCallVoiceScreen$lambda$8, composer, 0);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(681824413, true, new AnonymousClass2(this.$s, this.$sharedListen, this.$follows, this.$scope, this.$failureText, this.$runtime, this.$engine, this.$busy$delegate, this.$snapshot$delegate, this.$feedback$delegate), composer, 54), composer, 48, 1);
            composer.startReplaceGroup(-1496572314);
            if (!this.$follows) {
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_voice_for_calls, composer, 0), null, composer, 0, 2);
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.call_mode_standard, composer, 0), StringResources_androidKt.stringResource(R.string.call_mode_realtime, composer, 0)});
                int i2 = this.$engine == CallEngine.Standard ? 0 : 1;
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(this.$engine.ordinal()) | composer.changedInstance(this.$scope) | composer.changed(this.$failureText) | composer.changedInstance(this.$runtime) | composer.changedInstance(this.$s);
                final CallEngine callEngine = this.$engine;
                final CallRuntime callRuntime = this.$runtime;
                final VoiceSelections voiceSelections = this.$s;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$busy$delegate;
                final MutableState<CallActionResult> mutableState2 = this.$feedback$delegate;
                final String str = this.$failureText;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallVoiceSetupKt.C08941.invoke$lambda$2$lambda$1(callEngine, callRuntime, voiceSelections, coroutineScope, mutableState, mutableState2, str, ((Integer) obj).intValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.SegmentedControl(listListOf, i2, (Function1) objRememberedValue, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), CollectionsKt.listOf((Object[]) new String[]{"call-engine-standard", "call-engine-realtime"}), composer, 27648, 0);
                if (this.$engine == CallEngine.Standard) {
                    composer.startReplaceGroup(851584399);
                    VoiceModelRef callStt = this.$s.getCallStt();
                    if (callStt == null) {
                        callStt = this.$sharedListen;
                    }
                    VoiceModelRef voiceModelRef = callStt;
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.call_mode_listen, composer, 0), null, composer, 0, 2);
                    List<VoiceOption> listVoiceOptions = VoiceOptionsKt.voiceOptions(VoiceCapability.STT, CallVoiceSetupKt.CallVoiceScreen$lambda$1(this.$snapshot$delegate), CallVoiceSetupKt.CallVoiceScreen$lambda$3(this.$providers$delegate));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listVoiceOptions) {
                        if (!Intrinsics.areEqual(((VoiceOption) obj).getRef(), SttSelectionController.INSTANCE.getSYSTEM_STT_REF())) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    String strStringResource = StringResources_androidKt.stringResource(R.string.voice_try_stt, composer, 0);
                    VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changed(this.$failureText) | composer.changedInstance(this.$runtime) | composer.changedInstance(this.$viewModel) | composer.changedInstance(this.$s);
                    final CallRuntime callRuntime2 = this.$runtime;
                    final VoiceCatalogViewModel voiceCatalogViewModel2 = this.$viewModel;
                    final VoiceSelections voiceSelections2 = this.$s;
                    final CoroutineScope coroutineScope2 = this.$scope;
                    final MutableState<Boolean> mutableState3 = this.$busy$delegate;
                    final MutableState<CallActionResult> mutableState4 = this.$feedback$delegate;
                    final String str2 = this.$failureText;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return CallVoiceSetupKt.C08941.invoke$lambda$5$lambda$4(callRuntime2, voiceCatalogViewModel2, voiceSelections2, coroutineScope2, mutableState3, mutableState4, str2, (VoiceOption) obj2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    Function1 function1 = (Function1) objRememberedValue2;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance2 = composer.changedInstance(this.$viewModel) | composer.changed(this.$sample);
                    final VoiceCatalogViewModel voiceCatalogViewModel3 = this.$viewModel;
                    final String str3 = this.$sample;
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return CallVoiceSetupKt.C08941.invoke$lambda$7$lambda$6(voiceCatalogViewModel3, str3, (VoiceOption) obj2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    Function1 function2 = (Function1) objRememberedValue3;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    final MutableState<Boolean> mutableState5 = this.$busy$delegate;
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(CallVoiceSetupKt.C08941.invoke$lambda$9$lambda$8(mutableState5, (VoiceOption) obj2));
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    composer.endReplaceGroup();
                    VoiceSetupKt.VoiceOptionList(arrayList2, voiceModelRef, strStringResource, voiceCatalogViewModel, function1, function2, (Function1) objRememberedValue4, null, composer, 1572864, 128);
                    VoiceModelRef callTts = this.$s.getCallTts();
                    if (callTts == null) {
                        callTts = this.$s.getTts();
                    }
                    VoiceModelRef voiceModelRef2 = callTts;
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.call_mode_speak, composer, 0), null, composer, 0, 2);
                    List<VoiceOption> listVoiceOptions2 = VoiceOptionsKt.voiceOptions(VoiceCapability.TTS, CallVoiceSetupKt.CallVoiceScreen$lambda$1(this.$snapshot$delegate), CallVoiceSetupKt.CallVoiceScreen$lambda$3(this.$providers$delegate));
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listVoiceOptions2) {
                        if (!Intrinsics.areEqual(((VoiceOption) obj2).getRef(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_REF())) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = arrayList3;
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_try_tts, composer, 0);
                    VoiceCatalogViewModel voiceCatalogViewModel4 = this.$viewModel;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChangedInstance3 = composer.changedInstance(this.$scope) | composer.changed(this.$failureText) | composer.changedInstance(this.$runtime) | composer.changedInstance(this.$s) | composer.changedInstance(this.$viewModel);
                    final CallRuntime callRuntime3 = this.$runtime;
                    final VoiceSelections voiceSelections3 = this.$s;
                    final VoiceCatalogViewModel voiceCatalogViewModel5 = this.$viewModel;
                    final CoroutineScope coroutineScope3 = this.$scope;
                    final MutableState<Boolean> mutableState6 = this.$busy$delegate;
                    final MutableState<CallActionResult> mutableState7 = this.$feedback$delegate;
                    final String str4 = this.$failureText;
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return CallVoiceSetupKt.C08941.invoke$lambda$12$lambda$11(callRuntime3, voiceSelections3, voiceCatalogViewModel5, coroutineScope3, mutableState6, mutableState7, str4, (VoiceOption) obj3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    Function1 function3 = (Function1) objRememberedValue5;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance4 = composer.changedInstance(this.$viewModel) | composer.changed(this.$sample);
                    final VoiceCatalogViewModel voiceCatalogViewModel6 = this.$viewModel;
                    final String str5 = this.$sample;
                    Object objRememberedValue6 = composer.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return CallVoiceSetupKt.C08941.invoke$lambda$14$lambda$13(voiceCatalogViewModel6, str5, (VoiceOption) obj3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    Function1 function4 = (Function1) objRememberedValue6;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    final MutableState<Boolean> mutableState8 = this.$busy$delegate;
                    Object objRememberedValue7 = composer.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return Boolean.valueOf(CallVoiceSetupKt.C08941.invoke$lambda$16$lambda$15(mutableState8, (VoiceOption) obj3));
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue7);
                    }
                    composer.endReplaceGroup();
                    VoiceSetupKt.VoiceOptionList(arrayList4, voiceModelRef2, strStringResource2, voiceCatalogViewModel4, function3, function4, (Function1) objRememberedValue7, null, composer, 1572864, 128);
                    final VoiceModelRef callTts2 = this.$s.getCallTts();
                    VoiceModel voiceModelModelOf = VoiceSetupKt.modelOf(CallVoiceSetupKt.CallVoiceScreen$lambda$1(this.$snapshot$delegate), callTts2);
                    if (callTts2 != null && voiceModelModelOf != null) {
                        SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(796392620, true, new AnonymousClass12(this.$voicesOpen$delegate, this.$s, voiceModelModelOf), composer, 54), composer, 54, 0);
                        if (CallVoiceSetupKt.CallVoiceScreen$lambda$12(this.$voicesOpen$delegate)) {
                            List<String> listWithCurrent = VoiceVoices.INSTANCE.withCurrent(VoiceVoices.INSTANCE.tts(voiceModelModelOf), this.$s.getCallTtsVoice());
                            composer.startReplaceGroup(-1224400529);
                            boolean zChangedInstance5 = composer.changedInstance(this.$scope) | composer.changed(this.$failureText) | composer.changedInstance(this.$runtime) | composer.changedInstance(this.$s) | composer.changed(callTts2);
                            final CallRuntime callRuntime4 = this.$runtime;
                            final VoiceSelections voiceSelections4 = this.$s;
                            final CoroutineScope coroutineScope4 = this.$scope;
                            final MutableState<Boolean> mutableState9 = this.$busy$delegate;
                            final MutableState<CallActionResult> mutableState10 = this.$feedback$delegate;
                            final String str6 = this.$failureText;
                            Object objRememberedValue8 = composer.rememberedValue();
                            if (zChangedInstance5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        return CallVoiceSetupKt.C08941.invoke$lambda$18$lambda$17(callRuntime4, voiceSelections4, callTts2, coroutineScope4, mutableState9, mutableState10, str6, (String) obj3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue8);
                            }
                            Function1 function5 = (Function1) objRememberedValue8;
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged2 = composer.changed(this.$voicesOpen$delegate);
                            final MutableState<Boolean> mutableState11 = this.$voicesOpen$delegate;
                            Object objRememberedValue9 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallVoiceSetupKt.C08941.invoke$lambda$20$lambda$19(mutableState11);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue9);
                            }
                            composer.endReplaceGroup();
                            VoiceSetupKt.VoicePickerSheet(listWithCurrent, function5, (Function0) objRememberedValue9, voiceModelModelOf, composer, 0, 0);
                        }
                    }
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(853965726);
                    CallRuntime callRuntime5 = this.$runtime;
                    VoiceCatalogSnapshot voiceCatalogSnapshotCallVoiceScreen$lambda$1 = CallVoiceSetupKt.CallVoiceScreen$lambda$1(this.$snapshot$delegate);
                    List listCallVoiceScreen$lambda$3 = CallVoiceSetupKt.CallVoiceScreen$lambda$3(this.$providers$delegate);
                    VoiceCatalogViewModel voiceCatalogViewModel7 = this.$viewModel;
                    VoiceModelEnvironment voiceModelEnvironment = this.$voiceModels;
                    boolean zCallVoiceScreen$lambda$5 = CallVoiceSetupKt.CallVoiceScreen$lambda$5(this.$busy$delegate);
                    boolean zCallVoiceScreen$lambda$12 = CallVoiceSetupKt.CallVoiceScreen$lambda$12(this.$voicesOpen$delegate);
                    composer.startReplaceGroup(5004770);
                    boolean zChanged3 = composer.changed(this.$voicesOpen$delegate);
                    final MutableState<Boolean> mutableState12 = this.$voicesOpen$delegate;
                    Object objRememberedValue10 = composer.rememberedValue();
                    if (zChanged3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return CallVoiceSetupKt.C08941.invoke$lambda$22$lambda$21(mutableState12, ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue10);
                    }
                    Function1 function6 = (Function1) objRememberedValue10;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1224400529);
                    boolean zChangedInstance6 = composer.changedInstance(this.$scope) | composer.changed(this.$failureText);
                    CoroutineScope coroutineScope5 = this.$scope;
                    MutableState<Boolean> mutableState13 = this.$busy$delegate;
                    MutableState<CallActionResult> mutableState14 = this.$feedback$delegate;
                    String str7 = this.$failureText;
                    Object objRememberedValue11 = composer.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = (KFunction) new CallVoiceSetupKt$CallVoiceScreen$1$16$1(coroutineScope5, mutableState13, mutableState14, str7);
                        composer.updateRememberedValue(objRememberedValue11);
                    }
                    composer.endReplaceGroup();
                    CallVoiceSetupKt.RealtimeForCalls(callRuntime5, voiceCatalogSnapshotCallVoiceScreen$lambda$1, listCallVoiceScreen$lambda$3, voiceCatalogViewModel7, voiceModelEnvironment, zCallVoiceScreen$lambda$5, zCallVoiceScreen$lambda$12, function6, (Function1) ((KFunction) objRememberedValue11), composer, 0);
                    composer.endReplaceGroup();
                }
            }
            composer.endReplaceGroup();
            VoiceSetupKt.VoiceMoreServices(this.$onOpenServices, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String followLine(VoiceCatalogSnapshot voiceCatalogSnapshot, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(856021504);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(856021504, i, -1, "com.wangzan101.mika.calls.ui.followLine (CallVoiceSetup.kt:187)");
        }
        VoiceSelections selections = voiceCatalogSnapshot.getSelections();
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_hub_none, composer, 0);
        int i2 = WhenMappings.$EnumSwitchMapping$0[selections.getResolvedEngine().ordinal()];
        if (i2 == 1) {
            composer.startReplaceGroup(-1778940088);
            SttSelection stt = selections.getStt();
            SttSelection.Model model = stt instanceof SttSelection.Model ? (SttSelection.Model) stt : null;
            composer.startReplaceGroup(-1997046145);
            String strNameOf = model != null ? VoiceSetupKt.nameOf(voiceCatalogSnapshot, model.getRef(), composer, i & 14) : null;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1997047089);
            if (strNameOf == null) {
                strNameOf = StringResources_androidKt.stringResource(R.string.voice_source_device, composer, 0);
            }
            composer.endReplaceGroup();
            int i3 = R.string.calls_voice_listen_speak;
            String strNameOf2 = VoiceSetupKt.nameOf(voiceCatalogSnapshot, selections.getTts(), composer, i & 14);
            if (strNameOf2 != null) {
                strStringResource2 = strNameOf2;
            }
            strStringResource = StringResources_androidKt.stringResource(i3, new Object[]{strNameOf, strStringResource2}, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (i2 != 2) {
                composer.startReplaceGroup(-1997049500);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-1997038997);
            strStringResource = CallModeScreenKt.callModeLine(voiceCatalogSnapshot, CallEngine.Realtime, composer, (i & 14) | 48);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to calculate best type for var: r13v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v14 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v14 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v15 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v15 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v20 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v21 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v22 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v24 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r13v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v25 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r15v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v0 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r15v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v0 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r1v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v9 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r1v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v9 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r4v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r4v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v4 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r4v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v5 ??, new type: boolean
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
    /* JADX WARN: Failed to set immutable type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v9 ??, new type: boolean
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
    public static final void RealtimeForCalls(com.wangzan101.mika.calls.CallRuntime r24, com.wangzan101.mika.voice.model.VoiceCatalogSnapshot r25, java.util.List<com.wangzan101.mika.settings.Provider> r26, com.wangzan101.mika.voice.ui.VoiceCatalogViewModel r27, com.wangzan101.mika.voice.model.VoiceModelEnvironment r28, boolean r29, boolean r30, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r31, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.wangzan101.mika.calls.CallActionResult>, ? extends java.lang.Object>, kotlin.Unit> r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instruction units count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.ui.CallVoiceSetupKt.RealtimeForCalls(com.wangzan101.mika.calls.CallRuntime, com.wangzan101.mika.voice.model.VoiceCatalogSnapshot, java.util.List, com.wangzan101.mika.voice.ui.VoiceCatalogViewModel, com.wangzan101.mika.voice.model.VoiceModelEnvironment, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealtimeForCalls$lambda$18$lambda$17(Function1 function1, CallRuntime callRuntime, VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        function1.invoke(new CallVoiceSetupKt$RealtimeForCalls$1$1$1(callRuntime, voiceCatalogViewModel, option, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealtimeForCalls$lambda$20$lambda$19(VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption option) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(option, "option");
        VoiceSetupKt.tryChoice(voiceCatalogViewModel, option, "");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$RealtimeForCalls$4, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $setVoicesOpen;
        final /* synthetic */ String $voice;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Function1<? super Boolean, Unit> function1, String str) {
            this.$setVoicesOpen = function1;
            this.$voice = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(true);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1574164708, i, -1, "com.wangzan101.mika.calls.ui.RealtimeForCalls.<anonymous> (CallVoiceSetup.kt:221)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_voice, composer, 0);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$setVoicesOpen);
            final Function1<Boolean, Unit> function1 = this.$setVoicesOpen;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$RealtimeForCalls$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallVoiceSetupKt.AnonymousClass4.invoke$lambda$1$lambda$0(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-voice-speaker");
            final String str = this.$voice;
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(951568133, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt.RealtimeForCalls.4.2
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
                        ComposerKt.traceEventStart(951568133, i2, -1, "com.wangzan101.mika.calls.ui.RealtimeForCalls.<anonymous>.<anonymous> (CallVoiceSetup.kt:223)");
                    }
                    composer2.startReplaceGroup(-371057276);
                    String strStringResource2 = StringsKt.isBlank(str) ? StringResources_androidKt.stringResource(R.string.voice_voice_default, composer2, 0) : VoiceVoices.INSTANCE.label(str);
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
    public static final Unit RealtimeForCalls$lambda$25$lambda$24(VoiceModelRef voiceModelRef, Function1 function1, VoiceModelEnvironment voiceModelEnvironment, VoiceModel voiceModel, RealtimeBinding realtimeBinding, CallRuntime callRuntime, String picked) {
        Intrinsics.checkNotNullParameter(picked, "picked");
        if (voiceModelRef != null) {
            function1.invoke(new CallVoiceSetupKt$RealtimeForCalls$5$1$1(callRuntime, voiceModelRef, picked, null));
        } else {
            voiceModelEnvironment.getCatalog().upsertModel(voiceModel.copy((254 & 1) != 0 ? voiceModel.serviceId : null, (254 & 2) != 0 ? voiceModel.id : null, (254 & 4) != 0 ? voiceModel.displayName : null, (254 & 8) != 0 ? voiceModel.stt : null, (254 & 16) != 0 ? voiceModel.tts : null, (254 & 32) != 0 ? voiceModel.realtime : RealtimeBinding.copy$default(realtimeBinding, null, null, picked, 3, null), (254 & 64) != 0 ? voiceModel.origin : null, (254 & 128) != 0 ? voiceModel.guessed : false));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealtimeForCalls$lambda$27$lambda$26(Function1 function1) {
        function1.invoke(false);
        return Unit.INSTANCE;
    }

    public static final String callVoiceSummary(CallRuntime runtime, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        composer.startReplaceGroup(-108252530);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-108252530, i, -1, "com.wangzan101.mika.calls.ui.callVoiceSummary (CallVoiceSetup.kt:243)");
        }
        VoiceModelRef ref = null;
        State stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getRealtimeCatalog$app_release(), null, composer, 0, 1);
        VoiceSelections selections = callVoiceSummary$lambda$29(stateCollectAsState).getSelections();
        boolean z = selections.getCallEngine() == null && selections.getCallStt() == null && selections.getCallTts() == null && selections.getCallRealtime() == null;
        composer.startReplaceGroup(-951457227);
        if (z) {
            String str = StringResources_androidKt.stringResource(R.string.calls_voice_follow_settings, composer, 0) + " · " + followLine(callVoiceSummary$lambda$29(stateCollectAsState), composer, 0);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return str;
        }
        composer.endReplaceGroup();
        String strStringResource = StringResources_androidKt.stringResource(R.string.voice_hub_none, composer, 0);
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_voice_own_settings, composer, 0);
        int i2 = WhenMappings.$EnumSwitchMapping$0[selections.getResolvedCallEngine().ordinal()];
        if (i2 == 1) {
            composer.startReplaceGroup(-951447802);
            int i3 = R.string.calls_voice_listen_speak;
            VoiceCatalogSnapshot voiceCatalogSnapshotCallVoiceSummary$lambda$29 = callVoiceSummary$lambda$29(stateCollectAsState);
            VoiceModelRef callStt = selections.getCallStt();
            if (callStt == null) {
                SttSelection stt = selections.getStt();
                SttSelection.Model model = stt instanceof SttSelection.Model ? (SttSelection.Model) stt : null;
                if (model != null) {
                    ref = model.getRef();
                }
            } else {
                ref = callStt;
            }
            String strNameOf = VoiceSetupKt.nameOf(voiceCatalogSnapshotCallVoiceSummary$lambda$29, ref, composer, 0);
            if (strNameOf == null) {
                strNameOf = strStringResource;
            }
            VoiceCatalogSnapshot voiceCatalogSnapshotCallVoiceSummary$lambda$210 = callVoiceSummary$lambda$29(stateCollectAsState);
            VoiceModelRef callTts = selections.getCallTts();
            if (callTts == null) {
                callTts = selections.getTts();
            }
            String strNameOf2 = VoiceSetupKt.nameOf(voiceCatalogSnapshotCallVoiceSummary$lambda$210, callTts, composer, 0);
            if (strNameOf2 != null) {
                strStringResource = strNameOf2;
            }
            strStringResource = StringResources_androidKt.stringResource(i3, new Object[]{strNameOf, strStringResource}, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (i2 != 2) {
                composer.startReplaceGroup(-951449602);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(570130175);
            VoiceCatalogSnapshot voiceCatalogSnapshotCallVoiceSummary$lambda$211 = callVoiceSummary$lambda$29(stateCollectAsState);
            VoiceModelRef callRealtime = selections.getCallRealtime();
            if (callRealtime == null) {
                callRealtime = selections.getRealtime();
            }
            String strNameOf3 = VoiceSetupKt.nameOf(voiceCatalogSnapshotCallVoiceSummary$lambda$211, callRealtime, composer, 0);
            if (strNameOf3 != null) {
                strStringResource = strNameOf3;
            }
            composer.endReplaceGroup();
        }
        String str2 = strStringResource2 + " · " + strStringResource;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str2;
    }

    public static final void CallAudioScreen(final CallConfig config, final String str, final boolean z, final boolean z2, final Function1<? super CallAudioMode, Unit> onMode, final Function1<? super Boolean, Unit> onVerify, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onMode, "onMode");
        Intrinsics.checkNotNullParameter(onVerify, "onVerify");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1982203222);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(config) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onMode) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onVerify) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((599187 & i3) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1982203222, i3, -1, "com.wangzan101.mika.calls.ui.CallAudioScreen (CallVoiceSetup.kt:267)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.calls_audio_title, composerStartRestartGroup, 0), onBack, TestTagKt.testTag(Modifier.INSTANCE, "call-audio"), null, null, ComposableLambdaKt.rememberComposableLambda(2100240387, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt.CallAudioScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallAudioScreen$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CallVoiceSetup.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01521 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ boolean $canConfigure;
                    final /* synthetic */ CallConfig $config;
                    final /* synthetic */ Function1<CallAudioMode, Unit> $onMode;

                    /* JADX WARN: Multi-variable type inference failed */
                    C01521(CallConfig callConfig, Function1<? super CallAudioMode, Unit> function1, boolean z) {
                        this.$config = callConfig;
                        this.$onMode = function1;
                        this.$canConfigure = z;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(CallConfig callConfig, CallAudioMode callAudioMode, Function1 function1) {
                        if (callConfig.getAudioMode() != callAudioMode) {
                            function1.invoke(callAudioMode);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(160896976, i, -1, "com.wangzan101.mika.calls.ui.CallAudioScreen.<anonymous>.<anonymous> (CallVoiceSetup.kt:273)");
                        }
                        EnumEntries<CallAudioMode> entries = CallAudioMode.getEntries();
                        final CallConfig callConfig = this.$config;
                        final Function1<CallAudioMode, Unit> function1 = this.$onMode;
                        boolean z = this.$canConfigure;
                        int i2 = 0;
                        int i3 = 0;
                        for (CallAudioMode callAudioMode : entries) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final CallAudioMode callAudioMode2 = callAudioMode;
                            String strStringResource = StringResources_androidKt.stringResource(callAudioMode2 == CallAudioMode.DIRECT ? R.string.calls_audio_direct : R.string.calls_audio_redirect, composer, i2);
                            int i5 = callConfig.getAudioMode() == callAudioMode2 ? 1 : i2;
                            boolean z2 = i3 != 0 ? i2 : 1;
                            String strStringResource2 = StringResources_androidKt.stringResource(callAudioMode2 == CallAudioMode.DIRECT ? R.string.calls_audio_direct_note : R.string.calls_audio_redirect_note, composer, i2);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            String lowerCase = callAudioMode2.name().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            Modifier modifierTestTag = TestTagKt.testTag(companion, "call-audio-" + lowerCase);
                            composer.startReplaceGroup(-1746271574);
                            boolean zChangedInstance = composer.changedInstance(callConfig) | composer.changed(callAudioMode2.ordinal()) | composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallAudioScreen$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallVoiceSetupKt.AnonymousClass1.C01521.invoke$lambda$2$lambda$1$lambda$0(callConfig, callAudioMode2, function1);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.RadioRow(strStringResource, i5, (Function0) objRememberedValue, null, z2, z, null, null, modifierTestTag, strStringResource2, null, composer, 0, 0, 1224);
                            i3 = i4;
                            callConfig = callConfig;
                            i2 = i2;
                            function1 = function1;
                            z = z;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i4) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2100240387, i4, -1, "com.wangzan101.mika.calls.ui.CallAudioScreen.<anonymous> (CallVoiceSetup.kt:270)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_audio_lead, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 48, 1572864, 65528);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_audio_route, composer3, 0), null, composer3, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(160896976, true, new C01521(config, onMode, z), composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_audio_check, composer3, 0), null, composer3, 0, 2);
                    final CallConfig callConfig = config;
                    final boolean z3 = z2;
                    final Function1<Boolean, Unit> function1 = onVerify;
                    final MikaColors mikaColors = colors;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1378500423, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt.CallAudioScreen.1.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i5) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i5 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1378500423, i5, -1, "com.wangzan101.mika.calls.ui.CallAudioScreen.<anonymous>.<anonymous> (CallVoiceSetup.kt:285)");
                            }
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(PaddingKt.m684paddingVpY3zN4(ToggleableKt.m941toggleableXHw0xAI(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), callConfig.getAudioVerified(), z3, Role.m5590boximpl(Role.INSTANCE.m5598getCheckboxo7Vup1c()), function1), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), Dp.m6302constructorimpl(48), 0.0f, 2, null), "call-audio-verified");
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            CallConfig callConfig2 = callConfig;
                            boolean z4 = z3;
                            MikaColors mikaColors2 = mikaColors;
                            ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer4, 54);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierTestTag);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer4);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            CheckboxKt.Checkbox(callConfig2.getAudioVerified(), null, null, z4, null, null, composer4, 48, 52);
                            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(2));
                            ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer4, 6);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor2);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer4);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_audio_verified, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer4, 0, 1572864, 65534);
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_verify_note, composer4, 0), (Modifier) null, mikaColors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer4, 0, 1572864, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    String str2 = str;
                    composer3.startReplaceGroup(-303558279);
                    if (str2 != null) {
                        RowsKt.m9157FooterNoteFNF3uiM(str2, null, 0L, composer3, 0, 6);
                        Unit unit = Unit.INSTANCE;
                    }
                    composer3.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_audio_footer, composer3, 0), null, 0L, composer3, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 15) & 112) | 196992, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallVoiceSetupKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallVoiceSetupKt.CallAudioScreen$lambda$30(config, str, z, z2, onMode, onVerify, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String callAudioSummary(CallConfig config, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(config, "config");
        composer.startReplaceGroup(-1020807500);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1020807500, i, -1, "com.wangzan101.mika.calls.ui.callAudioSummary (CallVoiceSetup.kt:304)");
        }
        String str = StringResources_androidKt.stringResource(config.getAudioMode() == CallAudioMode.DIRECT ? R.string.calls_audio_direct : R.string.calls_audio_redirect, composer, 0) + " · " + StringResources_androidKt.stringResource(config.getAudioVerified() ? R.string.calls_audio_checked : R.string.calls_audio_unchecked, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot CallVoiceScreen$lambda$1(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Provider> CallVoiceScreen$lambda$3(State<? extends List<Provider>> state) {
        return state.getValue();
    }

    private static final VoiceCatalogSnapshot callVoiceSummary$lambda$29(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }
}
