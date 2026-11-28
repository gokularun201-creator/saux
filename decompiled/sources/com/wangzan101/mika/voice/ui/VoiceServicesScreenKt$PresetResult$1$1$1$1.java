package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceServicesScreenKt$PresetResult$1$1$1$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ VoiceProbeUi $probe;
    final /* synthetic */ VoiceModelRef $ref;
    final /* synthetic */ String $sample;
    final /* synthetic */ VoiceCatalogViewModel $viewModel;

    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    VoiceServicesScreenKt$PresetResult$1$1$1$1(VoiceModelRef voiceModelRef, VoiceCatalogViewModel voiceCatalogViewModel, String str, VoiceProbeUi voiceProbeUi) {
        this.$ref = voiceModelRef;
        this.$viewModel = voiceCatalogViewModel;
        this.$sample = str;
        this.$probe = voiceProbeUi;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(948103170, i, -1, "com.wangzan101.mika.voice.ui.PresetResult.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceServicesScreen.kt:554)");
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[this.$ref.getCapability().ordinal()];
        if (i3 == 1) {
            i2 = R.string.voice_try_stt;
        } else if (i3 == 2) {
            i2 = R.string.voice_try_tts;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.string.voice_try_realtime;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(this.$ref) | composer.changedInstance(this.$viewModel) | composer.changed(this.$sample);
        final VoiceModelRef voiceModelRef = this.$ref;
        final VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
        final String str = this.$sample;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetResult$1$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceServicesScreenKt$PresetResult$1$1$1$1.invoke$lambda$1$lambda$0(voiceModelRef, voiceCatalogViewModel, str);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        ButtonKind buttonKind = ButtonKind.Tonal;
        ButtonSize buttonSize = ButtonSize.Small;
        VoiceProbeUi voiceProbeUi = this.$probe;
        ControlsKt.MikaButton(strStringResource, function0, null, buttonKind, buttonSize, ((voiceProbeUi instanceof VoiceProbeUi.Running) || (voiceProbeUi instanceof VoiceProbeUi.Listening)) ? false : true, composer, 27648, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(VoiceModelRef voiceModelRef, VoiceCatalogViewModel voiceCatalogViewModel, String str) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        int i = WhenMappings.$EnumSwitchMapping$0[voiceModelRef.getCapability().ordinal()];
        if (i == 1) {
            voiceCatalogViewModel.verifyStt(voiceModelRef);
        } else if (i == 2) {
            voiceCatalogViewModel.verifyTts(voiceModelRef, new TtsRequest(str, null, null, null, 14, null));
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            voiceCatalogViewModel.verifyRealtime(voiceModelRef);
        }
        return Unit.INSTANCE;
    }
}
