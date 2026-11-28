package com.wangzan101.mika.settings;

import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003Jo\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0010HÖ\u0001J\t\u00100\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/wangzan101/mika/settings/VoiceSettingsState;", "", PocketGuardManager.ENABLED, "", "choice", "Lcom/wangzan101/mika/settings/VoiceChoice;", "voice", "", "speed", "", "streaming", "autoRead", "speakTool", "saveEnabled", "askBeforeSave", "maxCharsPerSpeak", "", "<init>", "(ZLcom/wangzan101/mika/settings/VoiceChoice;Ljava/lang/String;FZZZZZI)V", "getEnabled", "()Z", "getChoice", "()Lcom/wangzan101/mika/settings/VoiceChoice;", "getVoice", "()Ljava/lang/String;", "getSpeed", "()F", "getStreaming", "getAutoRead", "getSpeakTool", "getSaveEnabled", "getAskBeforeSave", "getMaxCharsPerSpeak", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceSettingsState {
    public static final int $stable = 0;
    public static final int DEFAULT_MAX_CHARS = 2000;
    public static final int MAX_CHARS_LIMIT = 20000;
    private final boolean askBeforeSave;
    private final boolean autoRead;
    private final VoiceChoice choice;
    private final boolean enabled;
    private final int maxCharsPerSpeak;
    private final boolean saveEnabled;
    private final boolean speakTool;
    private final float speed;
    private final boolean streaming;
    private final String voice;

    public VoiceSettingsState() {
        this(false, null, null, 0.0f, false, false, false, false, false, 0, 1023, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMaxCharsPerSpeak() {
        return this.maxCharsPerSpeak;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceChoice getChoice() {
        return this.choice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVoice() {
        return this.voice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getStreaming() {
        return this.streaming;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAutoRead() {
        return this.autoRead;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSpeakTool() {
        return this.speakTool;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSaveEnabled() {
        return this.saveEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getAskBeforeSave() {
        return this.askBeforeSave;
    }

    public final VoiceSettingsState copy(boolean enabled, VoiceChoice choice, String voice, float speed, boolean streaming, boolean autoRead, boolean speakTool, boolean saveEnabled, boolean askBeforeSave, int maxCharsPerSpeak) {
        Intrinsics.checkNotNullParameter(voice, "voice");
        return new VoiceSettingsState(enabled, choice, voice, speed, streaming, autoRead, speakTool, saveEnabled, askBeforeSave, maxCharsPerSpeak);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceSettingsState)) {
            return false;
        }
        VoiceSettingsState voiceSettingsState = (VoiceSettingsState) other;
        return this.enabled == voiceSettingsState.enabled && Intrinsics.areEqual(this.choice, voiceSettingsState.choice) && Intrinsics.areEqual(this.voice, voiceSettingsState.voice) && Float.compare(this.speed, voiceSettingsState.speed) == 0 && this.streaming == voiceSettingsState.streaming && this.autoRead == voiceSettingsState.autoRead && this.speakTool == voiceSettingsState.speakTool && this.saveEnabled == voiceSettingsState.saveEnabled && this.askBeforeSave == voiceSettingsState.askBeforeSave && this.maxCharsPerSpeak == voiceSettingsState.maxCharsPerSpeak;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        VoiceChoice voiceChoice = this.choice;
        return ((((((((((((((((iHashCode + (voiceChoice == null ? 0 : voiceChoice.hashCode())) * 31) + this.voice.hashCode()) * 31) + Float.hashCode(this.speed)) * 31) + Boolean.hashCode(this.streaming)) * 31) + Boolean.hashCode(this.autoRead)) * 31) + Boolean.hashCode(this.speakTool)) * 31) + Boolean.hashCode(this.saveEnabled)) * 31) + Boolean.hashCode(this.askBeforeSave)) * 31) + Integer.hashCode(this.maxCharsPerSpeak);
    }

    public String toString() {
        return "VoiceSettingsState(enabled=" + this.enabled + ", choice=" + this.choice + ", voice=" + this.voice + ", speed=" + this.speed + ", streaming=" + this.streaming + ", autoRead=" + this.autoRead + ", speakTool=" + this.speakTool + ", saveEnabled=" + this.saveEnabled + ", askBeforeSave=" + this.askBeforeSave + ", maxCharsPerSpeak=" + this.maxCharsPerSpeak + ")";
    }

    public VoiceSettingsState(boolean z, VoiceChoice voiceChoice, String voice, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        Intrinsics.checkNotNullParameter(voice, "voice");
        this.enabled = z;
        this.choice = voiceChoice;
        this.voice = voice;
        this.speed = f;
        this.streaming = z2;
        this.autoRead = z3;
        this.speakTool = z4;
        this.saveEnabled = z5;
        this.askBeforeSave = z6;
        this.maxCharsPerSpeak = i;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final VoiceChoice getChoice() {
        return this.choice;
    }

    public /* synthetic */ VoiceSettingsState(boolean z, VoiceChoice voiceChoice, String str, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? null : voiceChoice, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3, (i2 & 64) != 0 ? false : z4, (i2 & 128) != 0 ? false : z5, (i2 & 256) != 0 ? true : z6, (i2 & 512) != 0 ? 2000 : i);
    }

    public final String getVoice() {
        return this.voice;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final boolean getStreaming() {
        return this.streaming;
    }

    public final boolean getAutoRead() {
        return this.autoRead;
    }

    public final boolean getSpeakTool() {
        return this.speakTool;
    }

    public final boolean getSaveEnabled() {
        return this.saveEnabled;
    }

    public final boolean getAskBeforeSave() {
        return this.askBeforeSave;
    }

    public final int getMaxCharsPerSpeak() {
        return this.maxCharsPerSpeak;
    }
}
