package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.SttBinding;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCatalogScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceCatalogScreenKt$ModelRow$1$2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ VoiceModel $model;
    final /* synthetic */ Function2<VoiceModelRef, TtsRequest, Unit> $onTest;
    final /* synthetic */ Function1<VoiceModelRef, VoiceProbeUi> $probeState;
    final /* synthetic */ VoiceCatalogSnapshot $snapshot;
    final /* synthetic */ String $ttsSampleText;

    /* JADX WARN: Multi-variable type inference failed */
    VoiceCatalogScreenKt$ModelRow$1$2(VoiceModel voiceModel, Function1<? super VoiceModelRef, ? extends VoiceProbeUi> function1, VoiceCatalogSnapshot voiceCatalogSnapshot, Function2<? super VoiceModelRef, ? super TtsRequest, Unit> function2, String str) {
        this.$model = voiceModel;
        this.$probeState = function1;
        this.$snapshot = voiceCatalogSnapshot;
        this.$onTest = function2;
        this.$ttsSampleText = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function2 function2, VoiceModel voiceModel) {
        function2.invoke(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.STT), null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3(Function2 function2, VoiceModel voiceModel, String str) {
        function2.invoke(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.TTS), new TtsRequest(str, null, null, null, 14, null));
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2096061103, i, -1, "com.wangzan101.mika.voice.ui.ModelRow.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:294)");
        }
        SttBinding stt = this.$model.getStt();
        composer.startReplaceGroup(-24940273);
        if (stt != null) {
            final VoiceModel voiceModel = this.$model;
            Function1<VoiceModelRef, VoiceProbeUi> function1 = this.$probeState;
            VoiceCatalogSnapshot voiceCatalogSnapshot = this.$snapshot;
            final Function2<VoiceModelRef, TtsRequest, Unit> function2 = this.$onTest;
            VoiceModelRef voiceModelRef = new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.STT);
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_catalog_cap_stt, composer, 0);
            String strSttProtocolLabel = VoiceCatalogScreenKt.sttProtocolLabel(stt.getProtocol(), composer, 0);
            VoiceProbeUi voiceProbeUiInvoke = function1.invoke(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.STT));
            boolean zVerified = VoiceCatalogScreenKt.verified(voiceCatalogSnapshot, new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.STT));
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_catalog_test, composer, 0);
            String str = "voice-cap-stt-" + voiceModel.getId();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(function2) | composer.changedInstance(voiceModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ModelRow$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCatalogScreenKt$ModelRow$1$2.invoke$lambda$2$lambda$1$lambda$0(function2, voiceModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            VoiceCatalogScreenKt.CapabilityBadge(voiceModelRef, strStringResource, strSttProtocolLabel, voiceProbeUiInvoke, zVerified, strStringResource2, str, (Function0) objRememberedValue, composer, 0);
            Unit unit = Unit.INSTANCE;
        }
        composer.endReplaceGroup();
        TtsBinding tts = this.$model.getTts();
        composer.startReplaceGroup(-24914905);
        if (tts != null) {
            final VoiceModel voiceModel2 = this.$model;
            Function1<VoiceModelRef, VoiceProbeUi> function3 = this.$probeState;
            VoiceCatalogSnapshot voiceCatalogSnapshot2 = this.$snapshot;
            final Function2<VoiceModelRef, TtsRequest, Unit> function4 = this.$onTest;
            final String str2 = this.$ttsSampleText;
            VoiceModelRef voiceModelRef2 = new VoiceModelRef(voiceModel2.getServiceId(), voiceModel2.getId(), VoiceCapability.TTS);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_catalog_cap_tts, composer, 0);
            String strTtsProtocolLabel = VoiceCatalogScreenKt.ttsProtocolLabel(tts.getProtocol(), composer, 0);
            VoiceProbeUi voiceProbeUiInvoke2 = function3.invoke(new VoiceModelRef(voiceModel2.getServiceId(), voiceModel2.getId(), VoiceCapability.TTS));
            boolean zVerified2 = VoiceCatalogScreenKt.verified(voiceCatalogSnapshot2, new VoiceModelRef(voiceModel2.getServiceId(), voiceModel2.getId(), VoiceCapability.TTS));
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.voice_catalog_try_tts, composer, 0);
            String str3 = "voice-cap-tts-" + voiceModel2.getId();
            composer.startReplaceGroup(-1746271574);
            boolean zChanged2 = composer.changed(function4) | composer.changedInstance(voiceModel2) | composer.changed(str2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ModelRow$1$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCatalogScreenKt$ModelRow$1$2.invoke$lambda$5$lambda$4$lambda$3(function4, voiceModel2, str2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            VoiceCatalogScreenKt.CapabilityBadge(voiceModelRef2, strStringResource3, strTtsProtocolLabel, voiceProbeUiInvoke2, zVerified2, strStringResource4, str3, (Function0) objRememberedValue2, composer, 0);
            Unit unit2 = Unit.INSTANCE;
        }
        composer.endReplaceGroup();
        RealtimeBinding realtime = this.$model.getRealtime();
        if (realtime != null) {
            final VoiceModel voiceModel3 = this.$model;
            Function1<VoiceModelRef, VoiceProbeUi> function5 = this.$probeState;
            VoiceCatalogSnapshot voiceCatalogSnapshot3 = this.$snapshot;
            final Function2<VoiceModelRef, TtsRequest, Unit> function6 = this.$onTest;
            VoiceModelRef voiceModelRef3 = new VoiceModelRef(voiceModel3.getServiceId(), voiceModel3.getId(), VoiceCapability.REALTIME);
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.voice_catalog_cap_realtime, composer, 0);
            String strRealtimeProtocolLabel = VoiceCatalogScreenKt.realtimeProtocolLabel(realtime.getProtocol(), composer, 0);
            VoiceProbeUi voiceProbeUiInvoke3 = function5.invoke(new VoiceModelRef(voiceModel3.getServiceId(), voiceModel3.getId(), VoiceCapability.REALTIME));
            boolean zVerified3 = VoiceCatalogScreenKt.verified(voiceCatalogSnapshot3, new VoiceModelRef(voiceModel3.getServiceId(), voiceModel3.getId(), VoiceCapability.REALTIME));
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.voice_catalog_test_realtime, composer, 0);
            String str4 = "voice-cap-rt-" + voiceModel3.getId();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged3 = composer.changed(function6) | composer.changedInstance(voiceModel3);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ModelRow$1$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCatalogScreenKt$ModelRow$1$2.invoke$lambda$8$lambda$7$lambda$6(function6, voiceModel3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            VoiceCatalogScreenKt.CapabilityBadge(voiceModelRef3, strStringResource5, strRealtimeProtocolLabel, voiceProbeUiInvoke3, zVerified3, strStringResource6, str4, (Function0) objRememberedValue3, composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7$lambda$6(Function2 function2, VoiceModel voiceModel) {
        function2.invoke(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.REALTIME), null);
        return Unit.INSTANCE;
    }
}
