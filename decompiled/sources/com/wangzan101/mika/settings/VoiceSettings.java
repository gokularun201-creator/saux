package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VoiceSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u00020\u0001:\u000256B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\r\u001a\u00020\bH\u0000¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010!\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010#\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'J\b\u0010(\u001a\u0004\u0018\u00010)J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J!\u0010,\u001a\u00020\u00102\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0.¢\u0006\u0002\b/H\u0002J\b\u00100\u001a\u00020\bH\u0002J\u0010\u00101\u001a\u0002022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u00103\u001a\u00020\b2\u0006\u00104\u001a\u000202H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u00067"}, d2 = {"Lcom/wangzan101/mika/settings/VoiceSettings;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/VoiceSettingsState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "legacySnapshot", "legacySnapshot$app_release", "reconcileTtsChoice", "", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "reconcileTtsChoice$app_release", "setEnabled", "on", "", "setChoice", "choice", "Lcom/wangzan101/mika/settings/VoiceChoice;", "setVoice", "voice", "", "setSpeed", "speed", "", "setStreaming", "setAutoRead", "setSpeakTool", "setSaveEnabled", "setAskBeforeSave", "setMaxChars", "n", "", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "protocol", "Lcom/wangzan101/mika/settings/TtsProtocol;", "update", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "read", "encode", "Lkotlinx/serialization/json/JsonObject;", "decode", "obj", "Owner", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceSettings {
    private static final String KEY = "voice_settings";
    private static final String KEY_TTS_ROLE_MIGRATED = "voice_tts_role_migrated";
    private final MutableStateFlow<VoiceSettingsState> _state;
    private final SharedPreferences prefs;
    private final StateFlow<VoiceSettingsState> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VoiceSettings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/settings/VoiceSettings$Owner;", "", "voiceSettings", "Lcom/wangzan101/mika/settings/VoiceSettings;", "getVoiceSettings", "()Lcom/wangzan101/mika/settings/VoiceSettings;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        VoiceSettings getVoiceSettings();
    }

    /* JADX INFO: compiled from: VoiceSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TtsProtocol.values().length];
            try {
                iArr[TtsProtocol.OpenAiSpeech.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TtsProtocol.GeminiTts.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TtsProtocol.AndroidSystem.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VoiceSettings(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
        MutableStateFlow<VoiceSettingsState> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<VoiceSettingsState> getState() {
        return this.state;
    }

    public final VoiceSettingsState legacySnapshot$app_release() {
        return this.state.getValue();
    }

    public final void reconcileTtsChoice$app_release(ProviderStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        VoiceChoice choice = this.state.getValue().getChoice();
        if (this.prefs.getBoolean(KEY_TTS_ROLE_MIGRATED, false)) {
            return;
        }
        if (choice != null && store.provider(choice.getProviderId()) != null) {
            String string = StringsKt.trim((CharSequence) choice.getModel()).toString();
            if (!Intrinsics.areEqual(string, choice.getModel())) {
                setChoice(VoiceChoice.copy$default(choice, null, string, null, null, 0.0f, false, 61, null));
            }
        }
        this.prefs.edit().putBoolean(KEY_TTS_ROLE_MIGRATED, true).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setEnabled$lambda$0(boolean z, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy((767 & 1) != 0 ? update.enabled : z, (767 & 2) != 0 ? update.choice : null, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    public final void setEnabled(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setEnabled$lambda$0(on, (VoiceSettingsState) obj);
            }
        });
    }

    public final void setChoice(final VoiceChoice choice) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setChoice$lambda$1(choice, (VoiceSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setChoice$lambda$1(VoiceChoice voiceChoice, VoiceSettingsState update) {
        VoiceChoice voiceChoiceCopy$default;
        Intrinsics.checkNotNullParameter(update, "$this$update");
        if (voiceChoice != null) {
            voiceChoiceCopy$default = VoiceChoice.copy$default(voiceChoice, null, null, null, null, VoiceSettingsKt.normalizeVoiceSpeed(voiceChoice.getSpeed()), voiceChoice.getStreaming() && voiceChoice.getProtocol() == TtsProtocol.OpenAiSpeech, 15, null);
        } else {
            voiceChoiceCopy$default = null;
        }
        String voice = voiceChoiceCopy$default != null ? voiceChoiceCopy$default.getVoice() : null;
        if (voice == null) {
            voice = "";
        }
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : voiceChoiceCopy$default, (767 & 4) != 0 ? update.voice : voice, (767 & 8) != 0 ? update.speed : voiceChoiceCopy$default != null ? voiceChoiceCopy$default.getSpeed() : 1.0f, (767 & 16) != 0 ? update.streaming : voiceChoiceCopy$default != null ? voiceChoiceCopy$default.getStreaming() : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setVoice$lambda$2(String str, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        VoiceChoice choice = update.getChoice();
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : choice != null ? VoiceChoice.copy$default(choice, null, null, null, str, 0.0f, false, 55, null) : null, (767 & 4) != 0 ? update.voice : str, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    public final void setVoice(final String voice) {
        Intrinsics.checkNotNullParameter(voice, "voice");
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setVoice$lambda$2(voice, (VoiceSettingsState) obj);
            }
        });
    }

    public final void setSpeed(final float speed) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setSpeed$lambda$3(speed, (VoiceSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setSpeed$lambda$3(float f, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        float fNormalizeVoiceSpeed = VoiceSettingsKt.normalizeVoiceSpeed(f);
        VoiceChoice choice = update.getChoice();
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : choice != null ? VoiceChoice.copy$default(choice, null, null, null, null, fNormalizeVoiceSpeed, false, 47, null) : null, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : fNormalizeVoiceSpeed, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    public final void setStreaming(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setStreaming$lambda$4(on, (VoiceSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setStreaming$lambda$4(boolean z, VoiceSettingsState update) {
        VoiceChoice voiceChoiceCopy$default;
        Intrinsics.checkNotNullParameter(update, "$this$update");
        VoiceChoice choice = update.getChoice();
        if (choice != null) {
            voiceChoiceCopy$default = VoiceChoice.copy$default(choice, null, null, null, null, 0.0f, z && update.getChoice().getProtocol() == TtsProtocol.OpenAiSpeech, 31, null);
        } else {
            voiceChoiceCopy$default = null;
        }
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : voiceChoiceCopy$default, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : z, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setAutoRead$lambda$5(boolean z, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : null, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : z, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    public final void setAutoRead(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setAutoRead$lambda$5(on, (VoiceSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setSpeakTool$lambda$6(boolean z, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : null, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : z, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    public final void setSpeakTool(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setSpeakTool$lambda$6(on, (VoiceSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setSaveEnabled$lambda$7(boolean z, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : null, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : z, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    public final void setSaveEnabled(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setSaveEnabled$lambda$7(on, (VoiceSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setAskBeforeSave$lambda$8(boolean z, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : null, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : z, (767 & 512) != 0 ? update.maxCharsPerSpeak : 0);
    }

    public final void setAskBeforeSave(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setAskBeforeSave$lambda$8(on, (VoiceSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState setMaxChars$lambda$9(int i, VoiceSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy((767 & 1) != 0 ? update.enabled : false, (767 & 2) != 0 ? update.choice : null, (767 & 4) != 0 ? update.voice : null, (767 & 8) != 0 ? update.speed : 0.0f, (767 & 16) != 0 ? update.streaming : false, (767 & 32) != 0 ? update.autoRead : false, (767 & 64) != 0 ? update.speakTool : false, (767 & 128) != 0 ? update.saveEnabled : false, (767 & 256) != 0 ? update.askBeforeSave : false, (767 & 512) != 0 ? update.maxCharsPerSpeak : RangesKt.coerceIn(i, 1, 20000));
    }

    public final void setMaxChars(final int n) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.VoiceSettings$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceSettings.setMaxChars$lambda$9(n, (VoiceSettingsState) obj);
            }
        });
    }

    public final TtsCapabilities capabilities() {
        VoiceChoice choice = this._state.getValue().getChoice();
        if (choice == null) {
            return null;
        }
        return capabilities(choice.getProtocol());
    }

    public final TtsCapabilities capabilities(TtsProtocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        int i = WhenMappings.$EnumSwitchMapping$0[protocol.ordinal()];
        if (i == 1) {
            return new TtsCapabilities(null, this._state.getValue().getMaxCharsPerSpeak(), SetsKt.setOf((Object[]) new String[]{"wav", "mp3", "opus", "aac", "flac", "pcm"}));
        }
        if (i == 2) {
            return new TtsCapabilities(null, this._state.getValue().getMaxCharsPerSpeak(), SetsKt.setOf("wav"));
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return new TtsCapabilities(null, this._state.getValue().getMaxCharsPerSpeak(), SetsKt.setOf("wav"));
    }

    private final void update(Function1<? super VoiceSettingsState, VoiceSettingsState> block) {
        VoiceSettingsState voiceSettingsStateInvoke = block.invoke(this._state.getValue());
        this.prefs.edit().putString(KEY, encode(voiceSettingsStateInvoke).toString()).apply();
        this._state.setValue(voiceSettingsStateInvoke);
    }

    private final VoiceSettingsState read() {
        Object objM9749constructorimpl;
        String string = this.prefs.getString(KEY, null);
        if (string == null) {
            return new VoiceSettingsState(false, null, null, 0.0f, false, false, false, false, false, 0, 1023, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceSettings voiceSettings = this;
            objM9749constructorimpl = Result.m9749constructorimpl(decode(JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(string))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        VoiceSettingsState voiceSettingsState = (VoiceSettingsState) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return voiceSettingsState == null ? new VoiceSettingsState(false, null, null, 0.0f, false, false, false, false, false, 0, 1023, null) : voiceSettingsState;
    }

    private static final boolean decode$bool(JsonObject jsonObject, String str, boolean z) {
        Boolean booleanOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return (jsonPrimitive == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive)) == null) ? z : booleanOrNull.booleanValue();
    }

    private final VoiceSettingsState decode(JsonObject obj) {
        VoiceChoice voiceChoice;
        Integer intOrNull;
        String str;
        String contentOrNull;
        Float floatOrNull;
        Object obj2 = obj.get("providerId");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull2 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        Object obj3 = obj.get(ProviderStore.USE_MODEL);
        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String contentOrNull3 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        TtsProtocol.Companion companion = TtsProtocol.INSTANCE;
        Object obj4 = obj.get("protocol");
        JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        TtsProtocol ttsProtocolOf = companion.of(jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null);
        Object obj5 = obj.get("voice");
        JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        String contentOrNull4 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
        if (contentOrNull4 == null) {
            contentOrNull4 = "";
        }
        String str2 = contentOrNull4;
        Object obj6 = obj.get("speed");
        JsonPrimitive jsonPrimitive5 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
        float fNormalizeVoiceSpeed = VoiceSettingsKt.normalizeVoiceSpeed((jsonPrimitive5 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null || (floatOrNull = StringsKt.toFloatOrNull(contentOrNull)) == null) ? 1.0f : floatOrNull.floatValue());
        boolean zDecode$bool = decode$bool(obj, "streaming", false);
        String str3 = contentOrNull2;
        if (str3 == null || StringsKt.isBlank(str3) || (str = contentOrNull3) == null || StringsKt.isBlank(str) || ttsProtocolOf == null) {
            voiceChoice = null;
        } else {
            voiceChoice = new VoiceChoice(contentOrNull2, contentOrNull3, ttsProtocolOf, str2, fNormalizeVoiceSpeed, ttsProtocolOf == TtsProtocol.OpenAiSpeech && zDecode$bool);
        }
        boolean zDecode$bool2 = decode$bool(obj, PocketGuardManager.ENABLED, true);
        boolean zDecode$bool3 = decode$bool(obj, "autoRead", false);
        boolean zDecode$bool4 = decode$bool(obj, "speakTool", false);
        boolean zDecode$bool5 = decode$bool(obj, "saveEnabled", false);
        boolean zDecode$bool6 = decode$bool(obj, "askBeforeSave", true);
        Object obj7 = obj.get("maxCharsPerSpeak");
        JsonPrimitive jsonPrimitive6 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
        return new VoiceSettingsState(zDecode$bool2, voiceChoice, str2, fNormalizeVoiceSpeed, zDecode$bool, zDecode$bool3, zDecode$bool4, zDecode$bool5, zDecode$bool6, RangesKt.coerceIn((jsonPrimitive6 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive6)) == null) ? 2000 : intOrNull.intValue(), 1, 20000));
    }

    /* JADX INFO: compiled from: VoiceSettings.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/settings/VoiceSettings$Companion;", "", "<init>", "()V", "KEY", "", "KEY_TTS_ROLE_MIGRATED", "get", "Lcom/wangzan101/mika/settings/VoiceSettings;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceSettings get(Context context) {
            VoiceSettings voiceSettings;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Owner owner = applicationContext instanceof Owner ? (Owner) applicationContext : null;
            if (owner == null || (voiceSettings = owner.getVoiceSettings()) == null) {
                throw new IllegalStateException("the Application must implement VoiceSettings.Owner".toString());
            }
            return voiceSettings;
        }
    }

    private final JsonObject encode(VoiceSettingsState state) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(state.getEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "autoRead", Boolean.valueOf(state.getAutoRead()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "speakTool", Boolean.valueOf(state.getSpeakTool()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "saveEnabled", Boolean.valueOf(state.getSaveEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "askBeforeSave", Boolean.valueOf(state.getAskBeforeSave()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxCharsPerSpeak", Integer.valueOf(state.getMaxCharsPerSpeak()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "voice", state.getVoice());
        JsonElementBuildersKt.put(jsonObjectBuilder, "speed", Float.valueOf(state.getSpeed()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "streaming", Boolean.valueOf(state.getStreaming()));
        VoiceChoice choice = state.getChoice();
        if (choice != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "providerId", choice.getProviderId());
            JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, choice.getModel());
            JsonElementBuildersKt.put(jsonObjectBuilder, "protocol", choice.getProtocol().getWire());
        }
        return jsonObjectBuilder.build();
    }
}
