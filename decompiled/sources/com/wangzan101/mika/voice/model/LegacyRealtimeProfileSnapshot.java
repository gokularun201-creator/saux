package com.wangzan101.mika.voice.model;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.calls.CallVoiceProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyVoiceSnapshot.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/LegacyRealtimeProfileSnapshot;", "", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "<init>", "(Lcom/wangzan101/mika/calls/CallVoiceProfile;Lcom/wangzan101/mika/voice/model/VoiceCredentials;)V", "getProfile", "()Lcom/wangzan101/mika/calls/CallVoiceProfile;", "getCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LegacyRealtimeProfileSnapshot {
    public static final int $stable = 8;
    private final VoiceCredentials credentials;
    private final CallVoiceProfile profile;

    public static /* synthetic */ LegacyRealtimeProfileSnapshot copy$default(LegacyRealtimeProfileSnapshot legacyRealtimeProfileSnapshot, CallVoiceProfile callVoiceProfile, VoiceCredentials voiceCredentials, int i, Object obj) {
        if ((i & 1) != 0) {
            callVoiceProfile = legacyRealtimeProfileSnapshot.profile;
        }
        if ((i & 2) != 0) {
            voiceCredentials = legacyRealtimeProfileSnapshot.credentials;
        }
        return legacyRealtimeProfileSnapshot.copy(callVoiceProfile, voiceCredentials);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CallVoiceProfile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceCredentials getCredentials() {
        return this.credentials;
    }

    public final LegacyRealtimeProfileSnapshot copy(CallVoiceProfile profile, VoiceCredentials credentials) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        return new LegacyRealtimeProfileSnapshot(profile, credentials);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyRealtimeProfileSnapshot)) {
            return false;
        }
        LegacyRealtimeProfileSnapshot legacyRealtimeProfileSnapshot = (LegacyRealtimeProfileSnapshot) other;
        return Intrinsics.areEqual(this.profile, legacyRealtimeProfileSnapshot.profile) && Intrinsics.areEqual(this.credentials, legacyRealtimeProfileSnapshot.credentials);
    }

    public int hashCode() {
        int iHashCode = this.profile.hashCode() * 31;
        VoiceCredentials voiceCredentials = this.credentials;
        return iHashCode + (voiceCredentials == null ? 0 : voiceCredentials.hashCode());
    }

    public String toString() {
        return "LegacyRealtimeProfileSnapshot(profile=" + this.profile + ", credentials=" + this.credentials + ")";
    }

    public LegacyRealtimeProfileSnapshot(CallVoiceProfile profile, VoiceCredentials voiceCredentials) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        this.profile = profile;
        this.credentials = voiceCredentials;
    }

    public /* synthetic */ LegacyRealtimeProfileSnapshot(CallVoiceProfile callVoiceProfile, VoiceCredentials voiceCredentials, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(callVoiceProfile, (i & 2) != 0 ? null : voiceCredentials);
    }

    public final CallVoiceProfile getProfile() {
        return this.profile;
    }

    public final VoiceCredentials getCredentials() {
        return this.credentials;
    }
}
