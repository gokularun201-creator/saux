package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.settings.VoiceSettingsState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyVoiceSnapshot.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/voice/model/LegacyVoiceSnapshot;", "", "speech", "Lcom/wangzan101/mika/voice/model/LegacySpeechSnapshot;", "tts", "Lcom/wangzan101/mika/settings/VoiceSettingsState;", "realtime", "Lcom/wangzan101/mika/voice/model/LegacyRealtimeSnapshot;", "<init>", "(Lcom/wangzan101/mika/voice/model/LegacySpeechSnapshot;Lcom/wangzan101/mika/settings/VoiceSettingsState;Lcom/wangzan101/mika/voice/model/LegacyRealtimeSnapshot;)V", "getSpeech", "()Lcom/wangzan101/mika/voice/model/LegacySpeechSnapshot;", "getTts", "()Lcom/wangzan101/mika/settings/VoiceSettingsState;", "getRealtime", "()Lcom/wangzan101/mika/voice/model/LegacyRealtimeSnapshot;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LegacyVoiceSnapshot {
    public static final int $stable = 8;
    private final LegacyRealtimeSnapshot realtime;
    private final LegacySpeechSnapshot speech;
    private final VoiceSettingsState tts;

    public LegacyVoiceSnapshot() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ LegacyVoiceSnapshot copy$default(LegacyVoiceSnapshot legacyVoiceSnapshot, LegacySpeechSnapshot legacySpeechSnapshot, VoiceSettingsState voiceSettingsState, LegacyRealtimeSnapshot legacyRealtimeSnapshot, int i, Object obj) {
        if ((i & 1) != 0) {
            legacySpeechSnapshot = legacyVoiceSnapshot.speech;
        }
        if ((i & 2) != 0) {
            voiceSettingsState = legacyVoiceSnapshot.tts;
        }
        if ((i & 4) != 0) {
            legacyRealtimeSnapshot = legacyVoiceSnapshot.realtime;
        }
        return legacyVoiceSnapshot.copy(legacySpeechSnapshot, voiceSettingsState, legacyRealtimeSnapshot);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LegacySpeechSnapshot getSpeech() {
        return this.speech;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceSettingsState getTts() {
        return this.tts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LegacyRealtimeSnapshot getRealtime() {
        return this.realtime;
    }

    public final LegacyVoiceSnapshot copy(LegacySpeechSnapshot speech, VoiceSettingsState tts, LegacyRealtimeSnapshot realtime) {
        Intrinsics.checkNotNullParameter(speech, "speech");
        Intrinsics.checkNotNullParameter(tts, "tts");
        Intrinsics.checkNotNullParameter(realtime, "realtime");
        return new LegacyVoiceSnapshot(speech, tts, realtime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyVoiceSnapshot)) {
            return false;
        }
        LegacyVoiceSnapshot legacyVoiceSnapshot = (LegacyVoiceSnapshot) other;
        return Intrinsics.areEqual(this.speech, legacyVoiceSnapshot.speech) && Intrinsics.areEqual(this.tts, legacyVoiceSnapshot.tts) && Intrinsics.areEqual(this.realtime, legacyVoiceSnapshot.realtime);
    }

    public int hashCode() {
        return (((this.speech.hashCode() * 31) + this.tts.hashCode()) * 31) + this.realtime.hashCode();
    }

    public String toString() {
        return "LegacyVoiceSnapshot(speech=" + this.speech + ", tts=" + this.tts + ", realtime=" + this.realtime + ")";
    }

    public LegacyVoiceSnapshot(LegacySpeechSnapshot speech, VoiceSettingsState tts, LegacyRealtimeSnapshot realtime) {
        Intrinsics.checkNotNullParameter(speech, "speech");
        Intrinsics.checkNotNullParameter(tts, "tts");
        Intrinsics.checkNotNullParameter(realtime, "realtime");
        this.speech = speech;
        this.tts = tts;
        this.realtime = realtime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ LegacyVoiceSnapshot(LegacySpeechSnapshot legacySpeechSnapshot, VoiceSettingsState voiceSettingsState, LegacyRealtimeSnapshot legacyRealtimeSnapshot, int i, DefaultConstructorMarker defaultConstructorMarker) {
        LegacyRealtimeSnapshot legacyRealtimeSnapshot2;
        LegacySpeechSnapshot legacySpeechSnapshot2 = (i & 1) != 0 ? new LegacySpeechSnapshot(null, null, null, null, 15, null) : legacySpeechSnapshot;
        VoiceSettingsState voiceSettingsState2 = (i & 2) != 0 ? new VoiceSettingsState(false, null, null, 0.0f, false, false, false, false, false, 0, 1023, null) : voiceSettingsState;
        if ((i & 4) != 0) {
            legacyRealtimeSnapshot2 = new LegacyRealtimeSnapshot(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        } else {
            legacyRealtimeSnapshot2 = legacyRealtimeSnapshot;
        }
        this(legacySpeechSnapshot2, voiceSettingsState2, legacyRealtimeSnapshot2);
    }

    public final LegacySpeechSnapshot getSpeech() {
        return this.speech;
    }

    public final VoiceSettingsState getTts() {
        return this.tts;
    }

    public final LegacyRealtimeSnapshot getRealtime() {
        return this.realtime;
    }
}
