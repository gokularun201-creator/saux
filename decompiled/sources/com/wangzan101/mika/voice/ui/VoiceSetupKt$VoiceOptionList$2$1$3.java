package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceSetupKt$VoiceOptionList$2$1$3 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ VoiceOption $choice;
    final /* synthetic */ Function1<VoiceOption, Unit> $onTest;
    final /* synthetic */ VoiceProbeUi $probe;
    final /* synthetic */ String $testLabel;

    /* JADX WARN: Multi-variable type inference failed */
    VoiceSetupKt$VoiceOptionList$2$1$3(VoiceProbeUi voiceProbeUi, VoiceOption voiceOption, String str, Function1<? super VoiceOption, Unit> function1) {
        this.$probe = voiceProbeUi;
        this.$choice = voiceOption;
        this.$testLabel = str;
        this.$onTest = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope RadioRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(186656043, i, -1, "com.wangzan101.mika.voice.ui.VoiceOptionList.<anonymous>.<anonymous>.<anonymous> (VoiceSetup.kt:189)");
        }
        ButtonKind buttonKind = ButtonKind.Tonal;
        ButtonSize buttonSize = ButtonSize.Small;
        VoiceProbeUi voiceProbeUi = this.$probe;
        boolean z = ((voiceProbeUi instanceof VoiceProbeUi.Running) || (voiceProbeUi instanceof VoiceProbeUi.Listening)) ? false : true;
        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "voice-try-" + this.$choice.getRef().getServiceId() + "-" + this.$choice.getRef().getModelId());
        String str = this.$testLabel;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onTest) | composer.changedInstance(this.$choice);
        final Function1<VoiceOption, Unit> function1 = this.$onTest;
        final VoiceOption voiceOption = this.$choice;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceSetupKt$VoiceOptionList$2$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceSetupKt$VoiceOptionList$2$1$3.invoke$lambda$1$lambda$0(function1, voiceOption);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(str, (Function0) objRememberedValue, modifierTestTag, buttonKind, buttonSize, z, composer, 27648, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, VoiceOption voiceOption) {
        function1.invoke(voiceOption);
        return Unit.INSTANCE;
    }
}
