package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.input.KeyboardType;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.settings.VoiceSettingsKt;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceVoices;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ VoiceModel $model;
    final /* synthetic */ VoiceSettings $settings;
    final /* synthetic */ MutableState<String> $speed$delegate;
    final /* synthetic */ State<VoiceSettingsState> $state$delegate;
    final /* synthetic */ MutableState<String> $test$delegate;
    final /* synthetic */ MutableState<Boolean> $voicesOpen$delegate;

    VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1(VoiceModel voiceModel, VoiceSettings voiceSettings, MutableState<String> mutableState, State<VoiceSettingsState> state, MutableState<Boolean> mutableState2, MutableState<String> mutableState3) {
        this.$model = voiceModel;
        this.$settings = voiceSettings;
        this.$speed$delegate = mutableState;
        this.$state$delegate = state;
        this.$voicesOpen$delegate = mutableState2;
        this.$test$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState) {
        VoiceModelScreenKt.MigratedVoiceModelContent$lambda$19(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(VoiceSettings voiceSettings, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        voiceSettings.setVoice(it);
        VoiceModelScreenKt.MigratedVoiceModelContent$lambda$32(mutableState, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState) {
        VoiceModelScreenKt.MigratedVoiceModelContent$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11(MutableState mutableState, VoiceSettings voiceSettings, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        Float floatOrNull = StringsKt.toFloatOrNull(it);
        if (floatOrNull != null) {
            if (Math.abs(floatOrNull.floatValue()) > Float.MAX_VALUE) {
                floatOrNull = null;
            }
            if (floatOrNull != null) {
                voiceSettings.setSpeed(VoiceSettingsKt.normalizeVoiceSpeed(floatOrNull.floatValue()));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(State state, MutableState mutableState, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getHasFocus()) {
            mutableState.setValue(String.valueOf(VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(state).getSpeed()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1285682504, i, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:257)");
        }
        List<String> listTts = VoiceVoices.INSTANCE.tts(this.$model);
        if (listTts.isEmpty()) {
            TtsBinding tts = this.$model.getTts();
            TtsProtocol protocol = tts != null ? tts.getProtocol() : null;
            if (protocol == null || protocol == TtsProtocol.AndroidSystem) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        composer.startReplaceGroup(1409702659);
        if (z) {
            String strTr = UiTextKt.tr(R.string.voice_voice, new Object[0]);
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$voicesOpen$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1.invoke$lambda$2$lambda$1(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "tts-voice");
            final State<VoiceSettingsState> state = this.$state$delegate;
            final VoiceModel voiceModel = this.$model;
            RowsKt.m9161ListRowkE2Emc(null, strTr, null, true, 0L, null, null, null, 0L, function0, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(2038370782, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1.2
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
                        ComposerKt.traceEventStart(2038370782, i2, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:262)");
                    }
                    String voice = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(state).getVoice();
                    if (StringsKt.isBlank(voice)) {
                        voice = UiTextKt.tr(R.string.voice_voice_default, new Object[0]);
                    }
                    RowsKt.RowValue(VoiceVoices.INSTANCE.label(voiceModel, voice), null, composer2, 0, 2);
                    RowsKt.RowChevron(composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805309446, 3078, 6644);
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(1409715785);
        if (VoiceModelScreenKt.MigratedVoiceModelContent$lambda$18(this.$voicesOpen$delegate)) {
            List<String> listWithCurrent = VoiceVoices.INSTANCE.withCurrent(listTts, VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(this.$state$delegate).getVoice());
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$settings);
            final VoiceSettings voiceSettings = this.$settings;
            final MutableState<String> mutableState2 = this.$test$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1.invoke$lambda$4$lambda$3(voiceSettings, mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            composer.endReplaceGroup();
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState3 = this.$voicesOpen$delegate;
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1.invoke$lambda$6$lambda$5(mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            VoiceSetupKt.VoicePickerSheet(listWithCurrent, function1, (Function0) objRememberedValue3, this.$model, composer, 384, 0);
        }
        composer.endReplaceGroup();
        String strTr2 = UiTextKt.tr(R.string.voice_speed, new Object[0]);
        String strMigratedVoiceModelContent$lambda$28 = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$28(this.$speed$delegate);
        boolean z2 = !z;
        int iM6020getDecimalPjHm6EE = KeyboardType.INSTANCE.m6020getDecimalPjHm6EE();
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$speed$delegate) | composer.changed(this.$state$delegate);
        final State<VoiceSettingsState> state2 = this.$state$delegate;
        final MutableState<String> mutableState4 = this.$speed$delegate;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1.invoke$lambda$8$lambda$7(state2, mutableState4, (FocusState) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(companion, (Function1) objRememberedValue4);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged2 = composer.changed(this.$speed$delegate) | composer.changedInstance(this.$settings);
        final MutableState<String> mutableState5 = this.$speed$delegate;
        final VoiceSettings voiceSettings2 = this.$settings;
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1.invoke$lambda$12$lambda$11(mutableState5, voiceSettings2, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        composer.endReplaceGroup();
        RowsKt.m9160InputRowzpcZPOU(strTr2, strMigratedVoiceModelContent$lambda$28, (Function1) objRememberedValue5, "1.0", z2, iM6020getDecimalPjHm6EE, false, 0.0f, modifierOnFocusChanged, null, null, null, null, composer, 199680, 0, 7872);
        TtsBinding tts2 = this.$model.getTts();
        if ((tts2 != null ? tts2.getProtocol() : null) == TtsProtocol.OpenAiSpeech) {
            RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.voice_streaming, new Object[0]), null, false, 0L, null, null, null, 0L, null, null, 0, UiTextKt.tr(R.string.voice_streaming_note, new Object[0]), ComposableLambdaKt.rememberComposableLambda(-926607898, true, new AnonymousClass7(this.$settings, this.$state$delegate, this.$test$delegate), composer, 54), composer, 6, 3072, 4092);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1$7, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ VoiceSettings $settings;
        final /* synthetic */ State<VoiceSettingsState> $state$delegate;
        final /* synthetic */ MutableState<String> $test$delegate;

        AnonymousClass7(VoiceSettings voiceSettings, State<VoiceSettingsState> state, MutableState<String> mutableState) {
            this.$settings = voiceSettings;
            this.$state$delegate = state;
            this.$test$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-926607898, i, -1, "com.wangzan101.mika.voice.ui.MigratedVoiceModelContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:287)");
            }
            boolean streaming = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(this.$state$delegate).getStreaming();
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$settings);
            final VoiceSettings voiceSettings = this.$settings;
            final MutableState<String> mutableState = this.$test$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceModelScreenKt$MigratedVoiceModelContent$2$5$1.AnonymousClass7.invoke$lambda$1$lambda$0(voiceSettings, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaSwitch(streaming, (Function1) objRememberedValue, null, false, composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(VoiceSettings voiceSettings, MutableState mutableState, boolean z) {
            voiceSettings.setStreaming(z);
            VoiceModelScreenKt.MigratedVoiceModelContent$lambda$32(mutableState, null);
            return Unit.INSTANCE;
        }
    }
}
