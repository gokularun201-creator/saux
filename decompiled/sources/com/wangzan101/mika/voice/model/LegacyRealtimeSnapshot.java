package com.wangzan101.mika.voice.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyVoiceSnapshot.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/LegacyRealtimeSnapshot;", "", "profiles", "", "Lcom/wangzan101/mika/voice/model/LegacyRealtimeProfileSnapshot;", "activeProfileId", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getProfiles", "()Ljava/util/List;", "getActiveProfileId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LegacyRealtimeSnapshot {
    public static final int $stable = 8;
    private final String activeProfileId;
    private final List<LegacyRealtimeProfileSnapshot> profiles;

    /* JADX WARN: Multi-variable type inference failed */
    public LegacyRealtimeSnapshot() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegacyRealtimeSnapshot copy$default(LegacyRealtimeSnapshot legacyRealtimeSnapshot, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = legacyRealtimeSnapshot.profiles;
        }
        if ((i & 2) != 0) {
            str = legacyRealtimeSnapshot.activeProfileId;
        }
        return legacyRealtimeSnapshot.copy(list, str);
    }

    public final List<LegacyRealtimeProfileSnapshot> component1() {
        return this.profiles;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActiveProfileId() {
        return this.activeProfileId;
    }

    public final LegacyRealtimeSnapshot copy(List<LegacyRealtimeProfileSnapshot> profiles, String activeProfileId) {
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        return new LegacyRealtimeSnapshot(profiles, activeProfileId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyRealtimeSnapshot)) {
            return false;
        }
        LegacyRealtimeSnapshot legacyRealtimeSnapshot = (LegacyRealtimeSnapshot) other;
        return Intrinsics.areEqual(this.profiles, legacyRealtimeSnapshot.profiles) && Intrinsics.areEqual(this.activeProfileId, legacyRealtimeSnapshot.activeProfileId);
    }

    public int hashCode() {
        int iHashCode = this.profiles.hashCode() * 31;
        String str = this.activeProfileId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LegacyRealtimeSnapshot(profiles=" + this.profiles + ", activeProfileId=" + this.activeProfileId + ")";
    }

    public LegacyRealtimeSnapshot(List<LegacyRealtimeProfileSnapshot> profiles, String str) {
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        this.profiles = profiles;
        this.activeProfileId = str;
    }

    public /* synthetic */ LegacyRealtimeSnapshot(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : str);
    }

    public final List<LegacyRealtimeProfileSnapshot> getProfiles() {
        return this.profiles;
    }

    public final String getActiveProfileId() {
        return this.activeProfileId;
    }
}
