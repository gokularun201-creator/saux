package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.TtsProtocol;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: VoiceModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceModelScreenKt$VoiceModelContent$2$2$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ VoiceChoice $choice;
    final /* synthetic */ VoiceSettings $settings;
    final /* synthetic */ MutableState<String> $test$delegate;

    VoiceModelScreenKt$VoiceModelContent$2$2$2(VoiceChoice voiceChoice, VoiceSettings voiceSettings, MutableState<String> mutableState) {
        this.$choice = voiceChoice;
        this.$settings = voiceSettings;
        this.$test$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(VoiceChoice voiceChoice, VoiceSettings voiceSettings, MutableState mutableState) {
        VoiceModelScreenKt.VoiceModelContent$saveChoice(voiceSettings, mutableState, VoiceChoice.copy$default(voiceChoice, null, null, TtsProtocol.OpenAiSpeech, null, 0.0f, false, 59, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(VoiceChoice voiceChoice, VoiceSettings voiceSettings, MutableState mutableState) {
        VoiceModelScreenKt.VoiceModelContent$saveChoice(voiceSettings, mutableState, VoiceChoice.copy$default(voiceChoice, null, null, TtsProtocol.GeminiTts, null, 0.0f, false, 59, null));
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1559244817, i, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:114)");
        }
        String strTr = UiTextKt.tr(R.string.voice_protocol_openai, new Object[0]);
        boolean z = this.$choice.getProtocol() == TtsProtocol.OpenAiSpeech;
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$settings) | composer.changed(this.$choice);
        final VoiceChoice voiceChoice = this.$choice;
        final VoiceSettings voiceSettings = this.$settings;
        final MutableState<String> mutableState = this.$test$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$2$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceModelScreenKt$VoiceModelContent$2$2$2.invoke$lambda$1$lambda$0(voiceChoice, voiceSettings, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.RadioRow(strTr, z, (Function0) objRememberedValue, null, true, false, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 2024);
        String strTr2 = UiTextKt.tr(R.string.voice_protocol_gemini, new Object[0]);
        boolean z2 = this.$choice.getProtocol() == TtsProtocol.GeminiTts;
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance2 = composer.changedInstance(this.$settings) | composer.changed(this.$choice);
        final VoiceChoice voiceChoice2 = this.$choice;
        final VoiceSettings voiceSettings2 = this.$settings;
        final MutableState<String> mutableState2 = this.$test$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$2$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceModelScreenKt$VoiceModelContent$2$2$2.invoke$lambda$3$lambda$2(voiceChoice2, voiceSettings2, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        RowsKt.RadioRow(strTr2, z2, (Function0) objRememberedValue2, null, false, false, null, null, null, null, null, composer, 0, 0, 2040);
        if (this.$choice.getProtocol() == TtsProtocol.OpenAiSpeech) {
            RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.voice_streaming, new Object[0]), null, false, 0L, null, null, null, 0L, null, null, 0, UiTextKt.tr(R.string.voice_streaming_note, new Object[0]), ComposableLambdaKt.rememberComposableLambda(-1914646647, true, new AnonymousClass3(this.$choice, this.$settings, this.$test$delegate), composer, 54), composer, 6, 3072, 4092);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$2$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ VoiceChoice $choice;
        final /* synthetic */ VoiceSettings $settings;
        final /* synthetic */ MutableState<String> $test$delegate;

        AnonymousClass3(VoiceChoice voiceChoice, VoiceSettings voiceSettings, MutableState<String> mutableState) {
            this.$choice = voiceChoice;
            this.$settings = voiceSettings;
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
                ComposerKt.traceEventStart(-1914646647, i, -1, "com.wangzan101.mika.voice.ui.VoiceModelContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceModelScreen.kt:126)");
            }
            boolean streaming = this.$choice.getStreaming();
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$settings) | composer.changed(this.$choice);
            final VoiceSettings voiceSettings = this.$settings;
            final VoiceChoice voiceChoice = this.$choice;
            final MutableState<String> mutableState = this.$test$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$VoiceModelContent$2$2$2$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceModelScreenKt$VoiceModelContent$2$2$2.AnonymousClass3.invoke$lambda$1$lambda$0(voiceSettings, voiceChoice, mutableState, ((Boolean) obj).booleanValue());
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
        public static final Unit invoke$lambda$1$lambda$0(VoiceSettings voiceSettings, VoiceChoice voiceChoice, MutableState mutableState, boolean z) {
            voiceSettings.setChoice(VoiceChoice.copy$default(voiceChoice, null, null, null, null, 0.0f, z, 31, null));
            mutableState.setValue(null);
            return Unit.INSTANCE;
        }
    }
}
