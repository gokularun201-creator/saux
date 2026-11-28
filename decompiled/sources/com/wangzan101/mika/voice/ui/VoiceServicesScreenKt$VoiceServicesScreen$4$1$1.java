package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoicePresetPlan;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceServicesScreenKt$VoiceServicesScreen$4$1$1 extends FunctionReferenceImpl implements Function1<VoicePresetPlan, Unit> {
    final /* synthetic */ MutableState<List<String>> $saved$delegate;
    final /* synthetic */ VoiceModelEnvironment $voiceModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceServicesScreenKt$VoiceServicesScreen$4$1$1(VoiceModelEnvironment voiceModelEnvironment, MutableState<List<String>> mutableState) {
        super(1, Intrinsics.Kotlin.class, "apply", "VoiceServicesScreen$apply(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Landroidx/compose/runtime/MutableState;Lcom/wangzan101/mika/voice/model/VoicePresetPlan;)V", 0);
        this.$voiceModels = voiceModelEnvironment;
        this.$saved$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(VoicePresetPlan voicePresetPlan) {
        invoke2(voicePresetPlan);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(VoicePresetPlan p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        VoiceServicesScreenKt.VoiceServicesScreen$apply(this.$voiceModels, this.$saved$delegate, p0);
    }
}
