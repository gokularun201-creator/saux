package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/settings/VoiceChoice;", "", "providerId", "", ProviderStore.USE_MODEL, "protocol", "Lcom/wangzan101/mika/settings/TtsProtocol;", "voice", "speed", "", "streaming", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/settings/TtsProtocol;Ljava/lang/String;FZ)V", "getProviderId", "()Ljava/lang/String;", "getModel", "getProtocol", "()Lcom/wangzan101/mika/settings/TtsProtocol;", "getVoice", "getSpeed", "()F", "getStreaming", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceChoice {
    public static final int $stable = 0;
    private final String model;
    private final TtsProtocol protocol;
    private final String providerId;
    private final float speed;
    private final boolean streaming;
    private final String voice;

    public static /* synthetic */ VoiceChoice copy$default(VoiceChoice voiceChoice, String str, String str2, TtsProtocol ttsProtocol, String str3, float f, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voiceChoice.providerId;
        }
        if ((i & 2) != 0) {
            str2 = voiceChoice.model;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            ttsProtocol = voiceChoice.protocol;
        }
        TtsProtocol ttsProtocol2 = ttsProtocol;
        if ((i & 8) != 0) {
            str3 = voiceChoice.voice;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            f = voiceChoice.speed;
        }
        float f2 = f;
        if ((i & 32) != 0) {
            z = voiceChoice.streaming;
        }
        return voiceChoice.copy(str, str4, ttsProtocol2, str5, f2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TtsProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVoice() {
        return this.voice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getStreaming() {
        return this.streaming;
    }

    public final VoiceChoice copy(String providerId, String model, TtsProtocol protocol, String voice, float speed, boolean streaming) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(voice, "voice");
        return new VoiceChoice(providerId, model, protocol, voice, speed, streaming);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceChoice)) {
            return false;
        }
        VoiceChoice voiceChoice = (VoiceChoice) other;
        return Intrinsics.areEqual(this.providerId, voiceChoice.providerId) && Intrinsics.areEqual(this.model, voiceChoice.model) && this.protocol == voiceChoice.protocol && Intrinsics.areEqual(this.voice, voiceChoice.voice) && Float.compare(this.speed, voiceChoice.speed) == 0 && this.streaming == voiceChoice.streaming;
    }

    public int hashCode() {
        return (((((((((this.providerId.hashCode() * 31) + this.model.hashCode()) * 31) + this.protocol.hashCode()) * 31) + this.voice.hashCode()) * 31) + Float.hashCode(this.speed)) * 31) + Boolean.hashCode(this.streaming);
    }

    public String toString() {
        return "VoiceChoice(providerId=" + this.providerId + ", model=" + this.model + ", protocol=" + this.protocol + ", voice=" + this.voice + ", speed=" + this.speed + ", streaming=" + this.streaming + ")";
    }

    public VoiceChoice(String providerId, String model, TtsProtocol protocol, String voice, float f, boolean z) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(voice, "voice");
        this.providerId = providerId;
        this.model = model;
        this.protocol = protocol;
        this.voice = voice;
        this.speed = f;
        this.streaming = z;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getModel() {
        return this.model;
    }

    public final TtsProtocol getProtocol() {
        return this.protocol;
    }

    public /* synthetic */ VoiceChoice(String str, String str2, TtsProtocol ttsProtocol, String str3, float f, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, ttsProtocol, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? 1.0f : f, (i & 32) != 0 ? false : z);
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
}
