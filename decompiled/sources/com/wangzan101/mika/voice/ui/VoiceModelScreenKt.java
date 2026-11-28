package com.wangzan101.mika.voice.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderServicesKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.voice.VoicePlayback;
import com.wangzan101.mika.voice.VoicePlayer;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.TtsSelectionController;
import com.wangzan101.mika.voice.model.TtsSelectionControllerKt;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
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

/* JADX INFO: compiled from: VoiceModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a+\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u000b\u001aC\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002"}, d2 = {"VoiceModelScreen", "", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "onBack", "Lkotlin/Function0;", "onOpenServices", "(Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "VoiceModelContent", "settings", "Lcom/wangzan101/mika/settings/VoiceSettings;", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/settings/VoiceSettings;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MigratedVoiceModelContent", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lcom/wangzan101/mika/settings/VoiceSettings;Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "state", "Lcom/wangzan101/mika/settings/VoiceSettingsState;", "providers", "", "Lcom/wangzan101/mika/settings/Provider;", "playback", "Lcom/wangzan101/mika/voice/VoicePlayback;", "speed", "", "test", "voicesOpen", "", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceModelScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MigratedVoiceModelContent$lambda$36(VoiceModelEnvironment voiceModelEnvironment, VoiceSettings voiceSettings, ProviderStore providerStore, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        MigratedVoiceModelContent(voiceModelEnvironment, voiceSettings, providerStore, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceModelContent$lambda$15(ProviderStore providerStore, VoiceSettings voiceSettings, Function0 function0, int i, Composer composer, int i2) {
        VoiceModelContent(providerStore, voiceSettings, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceModelScreen$lambda$1(ProviderStore providerStore, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        VoiceModelScreen(providerStore, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ List access$MigratedVoiceModelContent$lambda$16(State state) {
        return MigratedVoiceModelContent$lambda$16(state);
    }

    public static final /* synthetic */ VoiceCatalogSnapshot access$MigratedVoiceModelContent$lambda$21(State state) {
        return MigratedVoiceModelContent$lambda$21(state);
    }

    public static final /* synthetic */ VoicePlayback access$MigratedVoiceModelContent$lambda$26(State state) {
        return MigratedVoiceModelContent$lambda$26(state);
    }

    public static final /* synthetic */ String access$MigratedVoiceModelContent$lambda$31(MutableState mutableState) {
        return MigratedVoiceModelContent$lambda$31(mutableState);
    }

    public static final void VoiceModelScreen(final ProviderStore store, final Function0<Unit> onBack, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-368313819);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-368313819, i3, -1, "com.wangzan101.mika.voice.ui.VoiceModelScreen (VoiceModelScreen.kt:55)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            VoiceSettings voiceSettings = VoiceSettings.INSTANCE.get(context);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = VoiceModelEnvironment.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            VoiceModelEnvironment voiceModelEnvironment = (VoiceModelEnvironment) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (voiceModelEnvironment.getTts().getMigrated()) {
                composerStartRestartGroup.startReplaceGroup(1204763966);
                MigratedVoiceModelContent(voiceModelEnvironment, voiceSettings, store, onBack, function0, composerStartRestartGroup, (i3 << 6) & 65408);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1204863011);
                VoiceModelContent(store, voiceSettings, onBack, composerStartRestartGroup, (i3 & 14) | ((i3 << 3) & 896));
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final Function0<Unit> function1 = function0;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceModelScreenKt.VoiceModelScreen$lambda$1(store, onBack, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void VoiceModelContent(final ProviderStore store, final VoiceSettings settings, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1834074203);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(settings) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1834074203, i3, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent (VoiceModelScreen.kt:67)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            State stateCollectAsState = SnapshotStateKt.collectAsState(settings.getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getProviders(), null, composerStartRestartGroup, 0, 1);
            VoiceChoice choice = VoiceModelContent$lambda$2(stateCollectAsState).getChoice();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new VoicePlayer(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final VoicePlayer voicePlayer = (VoicePlayer) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(voicePlayer.getState(), null, composerStartRestartGroup, 0, 1);
            String providerId = choice != null ? choice.getProviderId() : null;
            String model = choice != null ? choice.getModel() : null;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(providerId) | composerStartRestartGroup.changed(model);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(choice != null ? choice.getSpeed() : 1.0f), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            String providerId2 = choice != null ? choice.getProviderId() : null;
            String model2 = choice != null ? choice.getModel() : null;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(voicePlayer);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceModelScreenKt.VoiceModelContent$lambda$14$lambda$13(voicePlayer, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(voicePlayer, providerId2, model2, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
            composerStartRestartGroup.startMovableGroup(-1608692696, composerStartRestartGroup.joinKey(choice != null ? choice.getProviderId() : null, choice != null ? choice.getModel() : null));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue5 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue5).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endMovableGroup();
            ModelsScreenKt.Page(UiTextKt.tr(R.string.role_voice, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(-1015667897, true, new C18262(choice, settings, store, coroutineScope, voicePlayer, stateCollectAsState, stateCollectAsState2, mutableState, mutableState2, stateCollectAsState3), composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceModelScreenKt.VoiceModelContent$lambda$15(store, settings, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VoiceModelContent$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VoiceModelContent$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceModelContent$saveChoice(VoiceSettings voiceSettings, MutableState<String> mutableState, VoiceChoice voiceChoice) {
        voiceSettings.setChoice(voiceChoice);
        mutableState.setValue(null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18262 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ VoiceChoice $choice;
        final /* synthetic */ State<VoicePlayback> $playback$delegate;
        final /* synthetic */ VoicePlayer $player;
        final /* synthetic */ CoroutineScope $previewScope;
        final /* synthetic */ State<List<Provider>> $providers$delegate;
        final /* synthetic */ VoiceSettings $settings;
        final /* synthetic */ MutableState<String> $speed$delegate;
        final /* synthetic */ State<VoiceSettingsState> $state$delegate;
        final /* synthetic */ ProviderStore $store;
        final /* synthetic */ MutableState<String> $test$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C18262(VoiceChoice voiceChoice, VoiceSettings voiceSettings, ProviderStore providerStore, CoroutineScope coroutineScope, VoicePlayer voicePlayer, State<VoiceSettingsState> state, State<? extends List<Provider>> state2, MutableState<String> mutableState, MutableState<String> mutableState2, State<? extends VoicePlayback> state3) {
            this.$choice = voiceChoice;
            this.$settings = voiceSettings;
            this.$store = providerStore;
            this.$previewScope = coroutineScope;
            this.$player = voicePlayer;
            this.$state$delegate = state;
            this.$providers$delegate = state2;
            this.$speed$delegate = mutableState;
            this.$test$delegate = mutableState2;
            this.$playback$delegate = state3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceModelScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ VoiceSettings $settings;
            final /* synthetic */ State<VoiceSettingsState> $state$delegate;

            AnonymousClass3(VoiceSettings voiceSettings, State<VoiceSettingsState> state) {
                this.$settings = voiceSettings;
                this.$state$delegate = state;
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
                    ComposerKt.traceEventStart(1080321917, i, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous> (VoiceModelScreen.kt:137)");
                }
                String strTr = UiTextKt.tr(R.string.voice_auto_read, new Object[0]);
                final VoiceSettings voiceSettings = this.$settings;
                final State<VoiceSettingsState> state = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr, null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1076352892, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.VoiceModelContent.2.3.1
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
                            ComposerKt.traceEventStart(1076352892, i2, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:139)");
                        }
                        boolean autoRead = VoiceModelScreenKt.VoiceModelContent$lambda$2(state).getAutoRead();
                        VoiceSettings voiceSettings2 = voiceSettings;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings2);
                        VoiceModelScreenKt$VoiceModelContent$2$3$1$1$1 voiceModelScreenKt$VoiceModelContent$2$3$1$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$VoiceModelContent$2$3$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$VoiceModelContent$2$3$1$1$1RememberedValue = new VoiceModelScreenKt$VoiceModelContent$2$3$1$1$1(voiceSettings2);
                            composer2.updateRememberedValue(voiceModelScreenKt$VoiceModelContent$2$3$1$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(autoRead, (Function1) ((KFunction) voiceModelScreenKt$VoiceModelContent$2$3$1$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 8180);
                String strTr2 = UiTextKt.tr(R.string.voice_speak_tool, new Object[0]);
                final VoiceSettings voiceSettings2 = this.$settings;
                final State<VoiceSettingsState> state2 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr2, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(2072900723, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.VoiceModelContent.2.3.2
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
                            ComposerKt.traceEventStart(2072900723, i2, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:143)");
                        }
                        boolean speakTool = VoiceModelScreenKt.VoiceModelContent$lambda$2(state2).getSpeakTool();
                        VoiceSettings voiceSettings3 = voiceSettings2;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings3);
                        VoiceModelScreenKt$VoiceModelContent$2$3$2$1$1 voiceModelScreenKt$VoiceModelContent$2$3$2$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$VoiceModelContent$2$3$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$VoiceModelContent$2$3$2$1$1RememberedValue = new VoiceModelScreenKt$VoiceModelContent$2$3$2$1$1(voiceSettings3);
                            composer2.updateRememberedValue(voiceModelScreenKt$VoiceModelContent$2$3$2$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(speakTool, (Function1) ((KFunction) voiceModelScreenKt$VoiceModelContent$2$3$2$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 8188);
                String strTr3 = UiTextKt.tr(R.string.voice_save_enabled, new Object[0]);
                String strTr4 = UiTextKt.tr(R.string.voice_save_note, new Object[0]);
                final VoiceSettings voiceSettings3 = this.$settings;
                final State<VoiceSettingsState> state3 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr3, null, false, 0L, null, null, null, 0L, null, null, 0, strTr4, ComposableLambdaKt.rememberComposableLambda(-1003786956, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.VoiceModelContent.2.3.3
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
                            ComposerKt.traceEventStart(-1003786956, i2, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:147)");
                        }
                        boolean saveEnabled = VoiceModelScreenKt.VoiceModelContent$lambda$2(state3).getSaveEnabled();
                        VoiceSettings voiceSettings4 = voiceSettings3;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings4);
                        VoiceModelScreenKt$VoiceModelContent$2$3$3$1$1 voiceModelScreenKt$VoiceModelContent$2$3$3$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$VoiceModelContent$2$3$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$VoiceModelContent$2$3$3$1$1RememberedValue = new VoiceModelScreenKt$VoiceModelContent$2$3$3$1$1(voiceSettings4);
                            composer2.updateRememberedValue(voiceModelScreenKt$VoiceModelContent$2$3$3$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(saveEnabled, (Function1) ((KFunction) voiceModelScreenKt$VoiceModelContent$2$3$3$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 4092);
                String strTr5 = UiTextKt.tr(R.string.voice_ask_before_save, new Object[0]);
                final VoiceSettings voiceSettings4 = this.$settings;
                final State<VoiceSettingsState> state4 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr5, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(214492661, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.VoiceModelContent.2.3.4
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
                            ComposerKt.traceEventStart(214492661, i2, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:151)");
                        }
                        boolean askBeforeSave = VoiceModelScreenKt.VoiceModelContent$lambda$2(state4).getAskBeforeSave();
                        VoiceSettings voiceSettings5 = voiceSettings4;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings5);
                        VoiceModelScreenKt$VoiceModelContent$2$3$4$1$1 voiceModelScreenKt$VoiceModelContent$2$3$4$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$VoiceModelContent$2$3$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$VoiceModelContent$2$3$4$1$1RememberedValue = new VoiceModelScreenKt$VoiceModelContent$2$3$4$1$1(voiceSettings5);
                            composer2.updateRememberedValue(voiceModelScreenKt$VoiceModelContent$2$3$4$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(askBeforeSave, (Function1) ((KFunction) voiceModelScreenKt$VoiceModelContent$2$3$4$1$1RememberedValue), null, VoiceModelScreenKt.VoiceModelContent$lambda$2(state4).getSaveEnabled(), composer2, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 8188);
                String strTr6 = UiTextKt.tr(R.string.voice_max_chars, new Object[0]);
                String strValueOf = String.valueOf(VoiceModelScreenKt.VoiceModelContent$lambda$2(this.$state$delegate).getMaxCharsPerSpeak());
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$settings);
                final VoiceSettings voiceSettings5 = this.$settings;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceModelScreenKt.C18262.AnonymousClass3.invoke$lambda$1$lambda$0(voiceSettings5, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strTr6, strValueOf, (Function1) objRememberedValue, "2000", false, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, 0.0f, null, null, null, null, null, composer, 199680, 0, 8144);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(VoiceSettings voiceSettings, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Integer intOrNull = StringsKt.toIntOrNull(it);
                if (intOrNull != null) {
                    voiceSettings.setMaxChars(intOrNull.intValue());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(VoiceChoice voiceChoice, VoiceSettings voiceSettings, ProviderStore providerStore, CoroutineScope coroutineScope, VoicePlayer voicePlayer, MutableState mutableState) {
            TtsModel ttsModel;
            if (voiceChoice == null) {
                return Unit.INSTANCE;
            }
            TtsCapabilities ttsCapabilitiesCapabilities = voiceSettings.capabilities();
            if (ttsCapabilitiesCapabilities != null && (ttsModel = ProviderServicesKt.ttsModel(providerStore, voiceChoice, ttsCapabilitiesCapabilities)) != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceModelScreenKt$VoiceModelContent$2$4$1$1(voicePlayer, ttsModel, voiceChoice, mutableState, null), 3, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            String strTr;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1015667897, i, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous> (VoiceModelScreen.kt:85)");
            }
            final VoiceSettings voiceSettings = this.$settings;
            final State<VoiceSettingsState> state = this.$state$delegate;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(288979796, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.VoiceModelContent.2.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(288979796, i2, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous> (VoiceModelScreen.kt:86)");
                    }
                    String strTr2 = UiTextKt.tr(R.string.voice_enable, new Object[0]);
                    String strTr3 = UiTextKt.tr(R.string.voice_enable_note, new Object[0]);
                    final VoiceSettings voiceSettings2 = voiceSettings;
                    final State<VoiceSettingsState> state2 = state;
                    RowsKt.m9161ListRowkE2Emc(null, strTr2, null, true, 0L, null, null, null, 0L, null, null, 0, strTr3, ComposableLambdaKt.rememberComposableLambda(1053220627, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.VoiceModelContent.2.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer3, int i3) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i3 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1053220627, i3, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:88)");
                            }
                            boolean enabled = VoiceModelScreenKt.VoiceModelContent$lambda$2(state2).getEnabled();
                            VoiceSettings voiceSettings3 = voiceSettings2;
                            composer3.startReplaceGroup(5004770);
                            boolean zChangedInstance = composer3.changedInstance(voiceSettings3);
                            VoiceModelScreenKt$VoiceModelContent$2$1$1$1$1 voiceModelScreenKt$VoiceModelContent$2$1$1$1$1RememberedValue = composer3.rememberedValue();
                            if (zChangedInstance || voiceModelScreenKt$VoiceModelContent$2$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                voiceModelScreenKt$VoiceModelContent$2$1$1$1$1RememberedValue = new VoiceModelScreenKt$VoiceModelContent$2$1$1$1$1(voiceSettings3);
                                composer3.updateRememberedValue(voiceModelScreenKt$VoiceModelContent$2$1$1$1$1RememberedValue);
                            }
                            composer3.endReplaceGroup();
                            ControlsKt.MikaSwitch(enabled, (Function1) ((KFunction) voiceModelScreenKt$VoiceModelContent$2$1$1$1$1RememberedValue), null, false, composer3, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3078, 3072, 4084);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 48, 1);
            composer.startReplaceGroup(-1099264477);
            if (VoiceModelScreenKt.VoiceModelContent$lambda$3(this.$providers$delegate).isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.voice_no_providers, new Object[0]), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            VoiceChoice voiceChoice = this.$choice;
            composer.startReplaceGroup(-1099259148);
            if (voiceChoice != null) {
                VoiceChoice voiceChoice2 = this.$choice;
                VoiceSettings voiceSettings2 = this.$settings;
                MutableState<String> mutableState = this.$speed$delegate;
                MutableState<String> mutableState2 = this.$test$delegate;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1451628806, true, new VoiceModelScreenKt$VoiceModelContent$2$2$1(voiceChoice2, voiceSettings2, mutableState, mutableState2), composer, 54), composer, 48, 1);
                RowsKt.GroupLabel(UiTextKt.tr(R.string.voice_protocol, new Object[0]), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1559244817, true, new VoiceModelScreenKt$VoiceModelContent$2$2$2(voiceChoice2, voiceSettings2, mutableState2), composer, 54), composer, 48, 1);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1080321917, true, new AnonymousClass3(this.$settings, this.$state$delegate), composer, 54), composer, 48, 1);
            String strTr2 = UiTextKt.tr(R.string.voice_test, new Object[0]);
            boolean z = this.$choice != null;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null);
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$choice) | composer.changedInstance(this.$settings) | composer.changedInstance(this.$store) | composer.changedInstance(this.$previewScope) | composer.changedInstance(this.$player);
            final VoiceChoice voiceChoice3 = this.$choice;
            final VoiceSettings voiceSettings3 = this.$settings;
            final ProviderStore providerStore = this.$store;
            final CoroutineScope coroutineScope = this.$previewScope;
            final VoicePlayer voicePlayer = this.$player;
            final MutableState<String> mutableState3 = this.$test$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceModelScreenKt.C18262.invoke$lambda$2$lambda$1(voiceChoice3, voiceSettings3, providerStore, coroutineScope, voicePlayer, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strTr2, (Function0) objRememberedValue, modifierM687paddingqDBjuR0$default, null, null, z, composer, 384, 24);
            composer.startReplaceGroup(-1099123847);
            VoicePlayback voicePlaybackVoiceModelContent$lambda$5 = VoiceModelScreenKt.VoiceModelContent$lambda$5(this.$playback$delegate);
            if (Intrinsics.areEqual(voicePlaybackVoiceModelContent$lambda$5, VoicePlayback.Playing.INSTANCE)) {
                strTr = UiTextKt.tr(R.string.voice_playing, new Object[0]);
            } else if (Intrinsics.areEqual(voicePlaybackVoiceModelContent$lambda$5, VoicePlayback.Loading.INSTANCE)) {
                strTr = UiTextKt.tr(R.string.voice_loading, new Object[0]);
            } else if (voicePlaybackVoiceModelContent$lambda$5 instanceof VoicePlayback.Error) {
                strTr = UiTextKt.tr(R.string.voice_play_failed, ((VoicePlayback.Error) voicePlaybackVoiceModelContent$lambda$5).getMessage());
            } else {
                if (!Intrinsics.areEqual(voicePlaybackVoiceModelContent$lambda$5, VoicePlayback.Idle.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                strTr = null;
            }
            composer.startReplaceGroup(-1099113317);
            if (strTr != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strTr, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.endReplaceGroup();
            String strVoiceModelContent$lambda$10 = VoiceModelScreenKt.VoiceModelContent$lambda$10(this.$test$delegate);
            composer.startReplaceGroup(-1099110853);
            if (strVoiceModelContent$lambda$10 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strVoiceModelContent$lambda$10, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
                Unit unit3 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.voice_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void MigratedVoiceModelContent(final VoiceModelEnvironment voiceModelEnvironment, final VoiceSettings voiceSettings, final ProviderStore providerStore, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        VoiceModel voiceModel;
        int i3;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Object objMutableStateOf$default;
        Object next;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1811886750);
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(voiceModelEnvironment) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(voiceSettings) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(providerStore) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i4 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1811886750, i4, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent (VoiceModelScreen.kt:211)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            VoiceCatalogViewModel voiceCatalogViewModelRememberVoiceCatalogViewModel = VoiceSetupKt.rememberVoiceCatalogViewModel(voiceModelEnvironment, composerStartRestartGroup, i4 & 14);
            State stateCollectAsState = SnapshotStateKt.collectAsState(providerStore.getProviders(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(voiceSettings.getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(voiceModelEnvironment.getCatalog().getState(), null, composerStartRestartGroup, 0, 1);
            TtsSelectionController tts = voiceModelEnvironment.getTts();
            VoiceModelRef tts2 = MigratedVoiceModelContent$lambda$21(stateCollectAsState3).getSelections().getTts();
            List<VoiceModel> models = MigratedVoiceModelContent$lambda$21(stateCollectAsState3).getModels();
            ArrayList arrayList = new ArrayList();
            for (Object obj : models) {
                if (((VoiceModel) obj).getTts() != null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (tts2 != null) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    VoiceModel voiceModel2 = (VoiceModel) next;
                    if (Intrinsics.areEqual(voiceModel2.getServiceId(), tts2.getServiceId()) && Intrinsics.areEqual(voiceModel2.getId(), tts2.getModelId())) {
                        break;
                    }
                }
                voiceModel = (VoiceModel) next;
                i2 = 1849434622;
            } else {
                i2 = 1849434622;
                voiceModel = null;
            }
            composerStartRestartGroup.startReplaceGroup(i2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new VoicePlayer(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final VoicePlayer voicePlayer = (VoicePlayer) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(voicePlayer.getState(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(tts2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                i3 = 2;
                snapshotMutationPolicy = null;
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(MigratedVoiceModelContent$lambda$20(stateCollectAsState2).getSpeed()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue3;
                i3 = 2;
                snapshotMutationPolicy = null;
            }
            MutableState mutableState2 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i3, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(voicePlayer);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VoiceModelScreenKt.MigratedVoiceModelContent$lambda$35$lambda$34(voicePlayer, (DisposableEffectScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(voicePlayer, tts2, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
            composerStartRestartGroup.startMovableGroup(-1761375251, tts2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue6 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue6).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endMovableGroup();
            ModelsScreenKt.Page(UiTextKt.tr(R.string.role_voice, new Object[0]), function0, ComposableLambdaKt.rememberComposableLambda(893708036, true, new AnonymousClass2(tts2, voiceCatalogViewModelRememberVoiceCatalogViewModel, tts, function1, voiceModel, voiceSettings, context, coroutineScope, voicePlayer, stateCollectAsState2, stateCollectAsState3, stateCollectAsState, mutableState3, mutableState2, mutableState, stateCollectAsState4), composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 6) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return VoiceModelScreenKt.MigratedVoiceModelContent$lambda$36(voiceModelEnvironment, voiceSettings, providerStore, function0, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MigratedVoiceModelContent$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MigratedVoiceModelContent$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MigratedVoiceModelContent$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MigratedVoiceModelContent$lambda$31(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ State<VoiceCatalogSnapshot> $catalog$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Unit> $onOpenServices;
        final /* synthetic */ State<VoicePlayback> $playback$delegate;
        final /* synthetic */ VoicePlayer $player;
        final /* synthetic */ CoroutineScope $previewScope;
        final /* synthetic */ State<List<Provider>> $providers$delegate;
        final /* synthetic */ VoiceModel $selectedModel;
        final /* synthetic */ VoiceModelRef $selection;
        final /* synthetic */ VoiceSettings $settings;
        final /* synthetic */ MutableState<String> $speed$delegate;
        final /* synthetic */ State<VoiceSettingsState> $state$delegate;
        final /* synthetic */ MutableState<String> $test$delegate;
        final /* synthetic */ TtsSelectionController $tts;
        final /* synthetic */ VoiceCatalogViewModel $voiceVm;
        final /* synthetic */ MutableState<Boolean> $voicesOpen$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(VoiceModelRef voiceModelRef, VoiceCatalogViewModel voiceCatalogViewModel, TtsSelectionController ttsSelectionController, Function0<Unit> function0, VoiceModel voiceModel, VoiceSettings voiceSettings, Context context, CoroutineScope coroutineScope, VoicePlayer voicePlayer, State<VoiceSettingsState> state, State<VoiceCatalogSnapshot> state2, State<? extends List<Provider>> state3, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, State<? extends VoicePlayback> state4) {
            this.$selection = voiceModelRef;
            this.$voiceVm = voiceCatalogViewModel;
            this.$tts = ttsSelectionController;
            this.$onOpenServices = function0;
            this.$selectedModel = voiceModel;
            this.$settings = voiceSettings;
            this.$context = context;
            this.$previewScope = coroutineScope;
            this.$player = voicePlayer;
            this.$state$delegate = state;
            this.$catalog$delegate = state2;
            this.$providers$delegate = state3;
            this.$test$delegate = mutableState;
            this.$speed$delegate = mutableState2;
            this.$voicesOpen$delegate = mutableState3;
            this.$playback$delegate = state4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(TtsSelectionController ttsSelectionController, VoiceCatalogViewModel voiceCatalogViewModel, MutableState mutableState, VoiceOption choice) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            ttsSelectionController.select(VoiceSetupKt.ensureInCatalog(voiceCatalogViewModel, choice));
            VoiceModelScreenKt.MigratedVoiceModelContent$lambda$32(mutableState, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption choice) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
            Intrinsics.checkNotNullParameter(choice, "choice");
            VoiceSetupKt.tryChoice(voiceCatalogViewModel, choice, UiTextKt.tr(R.string.voice_try_sample, new Object[0]));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceModelScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ VoiceSettings $settings;
            final /* synthetic */ State<VoiceSettingsState> $state$delegate;

            AnonymousClass6(VoiceSettings voiceSettings, State<VoiceSettingsState> state) {
                this.$settings = voiceSettings;
                this.$state$delegate = state;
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
                    ComposerKt.traceEventStart(-513262278, i, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous> (VoiceModelScreen.kt:298)");
                }
                String strTr = UiTextKt.tr(R.string.voice_auto_read, new Object[0]);
                final VoiceSettings voiceSettings = this.$settings;
                final State<VoiceSettingsState> state = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr, null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(677085753, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.MigratedVoiceModelContent.2.6.1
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
                            ComposerKt.traceEventStart(677085753, i2, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:300)");
                        }
                        boolean autoRead = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(state).getAutoRead();
                        VoiceSettings voiceSettings2 = voiceSettings;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings2);
                        VoiceModelScreenKt$MigratedVoiceModelContent$2$6$1$1$1 voiceModelScreenKt$MigratedVoiceModelContent$2$6$1$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$MigratedVoiceModelContent$2$6$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$MigratedVoiceModelContent$2$6$1$1$1RememberedValue = new VoiceModelScreenKt$MigratedVoiceModelContent$2$6$1$1$1(voiceSettings2);
                            composer2.updateRememberedValue(voiceModelScreenKt$MigratedVoiceModelContent$2$6$1$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(autoRead, (Function1) ((KFunction) voiceModelScreenKt$MigratedVoiceModelContent$2$6$1$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 8180);
                String strTr2 = UiTextKt.tr(R.string.voice_speak_tool, new Object[0]);
                final VoiceSettings voiceSettings2 = this.$settings;
                final State<VoiceSettingsState> state2 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr2, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1191240656, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.MigratedVoiceModelContent.2.6.2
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
                            ComposerKt.traceEventStart(-1191240656, i2, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:304)");
                        }
                        boolean speakTool = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(state2).getSpeakTool();
                        VoiceSettings voiceSettings3 = voiceSettings2;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings3);
                        VoiceModelScreenKt$MigratedVoiceModelContent$2$6$2$1$1 voiceModelScreenKt$MigratedVoiceModelContent$2$6$2$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$MigratedVoiceModelContent$2$6$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$MigratedVoiceModelContent$2$6$2$1$1RememberedValue = new VoiceModelScreenKt$MigratedVoiceModelContent$2$6$2$1$1(voiceSettings3);
                            composer2.updateRememberedValue(voiceModelScreenKt$MigratedVoiceModelContent$2$6$2$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(speakTool, (Function1) ((KFunction) voiceModelScreenKt$MigratedVoiceModelContent$2$6$2$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 8188);
                String strTr3 = UiTextKt.tr(R.string.voice_save_enabled, new Object[0]);
                String strTr4 = UiTextKt.tr(R.string.voice_save_note, new Object[0]);
                final VoiceSettings voiceSettings3 = this.$settings;
                final State<VoiceSettingsState> state3 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr3, null, false, 0L, null, null, null, 0L, null, null, 0, strTr4, ComposableLambdaKt.rememberComposableLambda(2038759409, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.MigratedVoiceModelContent.2.6.3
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
                            ComposerKt.traceEventStart(2038759409, i2, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:308)");
                        }
                        boolean saveEnabled = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(state3).getSaveEnabled();
                        VoiceSettings voiceSettings4 = voiceSettings3;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings4);
                        VoiceModelScreenKt$MigratedVoiceModelContent$2$6$3$1$1 voiceModelScreenKt$MigratedVoiceModelContent$2$6$3$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$MigratedVoiceModelContent$2$6$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$MigratedVoiceModelContent$2$6$3$1$1RememberedValue = new VoiceModelScreenKt$MigratedVoiceModelContent$2$6$3$1$1(voiceSettings4);
                            composer2.updateRememberedValue(voiceModelScreenKt$MigratedVoiceModelContent$2$6$3$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(saveEnabled, (Function1) ((KFunction) voiceModelScreenKt$MigratedVoiceModelContent$2$6$3$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 4092);
                String strTr5 = UiTextKt.tr(R.string.voice_ask_before_save, new Object[0]);
                final VoiceSettings voiceSettings4 = this.$settings;
                final State<VoiceSettingsState> state4 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr5, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(973792178, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.MigratedVoiceModelContent.2.6.4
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
                            ComposerKt.traceEventStart(973792178, i2, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:312)");
                        }
                        boolean askBeforeSave = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(state4).getAskBeforeSave();
                        VoiceSettings voiceSettings5 = voiceSettings4;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer2.changedInstance(voiceSettings5);
                        VoiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1 voiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || voiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1RememberedValue = new VoiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1(voiceSettings5);
                            composer2.updateRememberedValue(voiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(askBeforeSave, (Function1) ((KFunction) voiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1RememberedValue), null, VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(state4).getSaveEnabled(), composer2, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 8188);
                String strTr6 = UiTextKt.tr(R.string.voice_max_chars, new Object[0]);
                String strValueOf = String.valueOf(VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(this.$state$delegate).getMaxCharsPerSpeak());
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$settings);
                final VoiceSettings voiceSettings5 = this.$settings;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceModelScreenKt.AnonymousClass2.AnonymousClass6.invoke$lambda$1$lambda$0(voiceSettings5, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strTr6, strValueOf, (Function1) objRememberedValue, "2000", false, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, 0.0f, null, null, null, null, null, composer, 199680, 0, 8144);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(VoiceSettings voiceSettings, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Integer intOrNull = StringsKt.toIntOrNull(it);
                if (intOrNull != null) {
                    voiceSettings.setMaxChars(intOrNull.intValue());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(VoiceModelRef voiceModelRef, VoiceModel voiceModel, VoiceSettings voiceSettings, TtsSelectionController ttsSelectionController, Context context, CoroutineScope coroutineScope, VoicePlayer voicePlayer, MutableState mutableState, State state) {
            TtsBinding tts;
            TtsProtocol protocol;
            if (voiceModelRef == null) {
                return Unit.INSTANCE;
            }
            if (voiceModel == null || (tts = voiceModel.getTts()) == null || (protocol = tts.getProtocol()) == null) {
                return Unit.INSTANCE;
            }
            com.wangzan101.mika.settings.TtsProtocol ttsProtocol = TtsSelectionControllerKt.settingsProtocol(protocol);
            if (ttsProtocol == null) {
                return Unit.INSTANCE;
            }
            try {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1(voicePlayer, ttsSelectionController.createTts(context, voiceModelRef, voiceSettings.capabilities(ttsProtocol)), mutableState, state, null), 3, null);
                return Unit.INSTANCE;
            } catch (VoiceModelError unused) {
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Failed to calculate best type for var: r6v11 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v11 ??, new type: boolean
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
        /* JADX WARN: Failed to calculate best type for var: r6v11 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v11 ??, new type: boolean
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
        /* JADX WARN: Failed to calculate best type for var: r6v12 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v12 ??, new type: boolean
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
        /* JADX WARN: Failed to calculate best type for var: r6v17 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v17 ??, new type: boolean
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
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v11 ??, new type: boolean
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
        public final void invoke(androidx.compose.runtime.Composer r27, int r28) {
            /*
                Method dump skipped, instruction units count: 776
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.ui.VoiceModelScreenKt.AnonymousClass2.invoke(androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState VoiceModelContent$lambda$2(State<VoiceSettingsState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Provider> VoiceModelContent$lambda$3(State<? extends List<Provider>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePlayback VoiceModelContent$lambda$5(State<? extends VoicePlayback> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult VoiceModelContent$lambda$14$lambda$13(final VoicePlayer voicePlayer, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$lambda$14$lambda$13$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                voicePlayer.stop();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Provider> MigratedVoiceModelContent$lambda$16(State<? extends List<Provider>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState MigratedVoiceModelContent$lambda$20(State<VoiceSettingsState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot MigratedVoiceModelContent$lambda$21(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePlayback MigratedVoiceModelContent$lambda$26(State<? extends VoicePlayback> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MigratedVoiceModelContent$lambda$32(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult MigratedVoiceModelContent$lambda$35$lambda$34(final VoicePlayer voicePlayer, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$lambda$35$lambda$34$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                voicePlayer.stop();
            }
        };
    }
}
