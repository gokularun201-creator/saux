package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.text.input.KeyboardType;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.settings.VoiceSettingsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceModelScreenKt$VoiceModelContent$2$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ VoiceChoice $choice;
    final /* synthetic */ VoiceSettings $settings;
    final /* synthetic */ MutableState<String> $speed$delegate;
    final /* synthetic */ MutableState<String> $test$delegate;

    VoiceModelScreenKt$VoiceModelContent$2$2$1(VoiceChoice voiceChoice, VoiceSettings voiceSettings, MutableState<String> mutableState, MutableState<String> mutableState2) {
        this.$choice = voiceChoice;
        this.$settings = voiceSettings;
        this.$speed$delegate = mutableState;
        this.$test$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(VoiceChoice voiceChoice, VoiceSettings voiceSettings, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceModelScreenKt.VoiceModelContent$saveChoice(voiceSettings, mutableState, VoiceChoice.copy$default(voiceChoice, null, null, null, it, 0.0f, false, 55, null));
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1451628806, i, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:98)");
        }
        String strTr = UiTextKt.tr(R.string.voice_name, new Object[0]);
        String voice = this.$choice.getVoice();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$settings) | composer.changed(this.$choice);
        final VoiceChoice voiceChoice = this.$choice;
        final VoiceSettings voiceSettings = this.$settings;
        final MutableState<String> mutableState = this.$test$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceModelScreenKt$VoiceModelContent$2$2$1.invoke$lambda$1$lambda$0(voiceChoice, voiceSettings, mutableState, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9160InputRowzpcZPOU(strTr, voice, (Function1) objRememberedValue, "alloy / Kore", true, 0, false, 0.0f, null, null, null, null, null, composer, 27648, 0, 8160);
        String strTr2 = UiTextKt.tr(R.string.voice_speed, new Object[0]);
        String strVoiceModelContent$lambda$7 = VoiceModelScreenKt.VoiceModelContent$lambda$7(this.$speed$delegate);
        composer.startReplaceGroup(-1224400529);
        boolean zChanged = composer.changed(this.$speed$delegate) | composer.changedInstance(this.$settings) | composer.changed(this.$choice);
        final MutableState<String> mutableState2 = this.$speed$delegate;
        final VoiceChoice voiceChoice2 = this.$choice;
        final VoiceSettings voiceSettings2 = this.$settings;
        final MutableState<String> mutableState3 = this.$test$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$2$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceModelScreenKt$VoiceModelContent$2$2$1.invoke$lambda$5$lambda$4(mutableState2, voiceChoice2, voiceSettings2, mutableState3, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function1 function1 = (Function1) objRememberedValue2;
        composer.endReplaceGroup();
        int iM6020getDecimalPjHm6EE = KeyboardType.INSTANCE.m6020getDecimalPjHm6EE();
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged2 = composer.changed(this.$speed$delegate) | composer.changed(this.$choice);
        final VoiceChoice voiceChoice3 = this.$choice;
        final MutableState<String> mutableState4 = this.$speed$delegate;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$2$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceModelScreenKt$VoiceModelContent$2$2$1.invoke$lambda$7$lambda$6(voiceChoice3, mutableState4, (FocusState) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        RowsKt.m9160InputRowzpcZPOU(strTr2, strVoiceModelContent$lambda$7, function1, "1.0", false, iM6020getDecimalPjHm6EE, false, 0.0f, FocusChangedModifierKt.onFocusChanged(companion, (Function1) objRememberedValue3), null, null, null, null, composer, 199680, 0, 7888);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, VoiceChoice voiceChoice, VoiceSettings voiceSettings, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        Float floatOrNull = StringsKt.toFloatOrNull(it);
        if (floatOrNull != null) {
            if (Math.abs(floatOrNull.floatValue()) > Float.MAX_VALUE) {
                floatOrNull = null;
            }
            if (floatOrNull != null) {
                VoiceModelScreenKt.VoiceModelContent$saveChoice(voiceSettings, mutableState2, VoiceChoice.copy$default(voiceChoice, null, null, null, null, VoiceSettingsKt.normalizeVoiceSpeed(floatOrNull.floatValue()), false, 47, null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(VoiceChoice voiceChoice, MutableState mutableState, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getHasFocus()) {
            mutableState.setValue(String.valueOf(voiceChoice.getSpeed()));
        }
        return Unit.INSTANCE;
    }
}
