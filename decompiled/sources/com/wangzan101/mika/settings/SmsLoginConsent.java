package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmsLoginSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/settings/SmsLoginConsent;", "", PocketGuardManager.ENABLED, "", "revision", "", "profiles", "", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", "<init>", "(ZJLjava/util/List;)V", "getEnabled", "()Z", "getRevision", "()J", "getProfiles", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsLoginConsent {
    public static final int $stable = 8;
    private final boolean enabled;
    private final List<SmsLoginProfile> profiles;
    private final long revision;

    public SmsLoginConsent() {
        this(false, 0L, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmsLoginConsent copy$default(SmsLoginConsent smsLoginConsent, boolean z, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = smsLoginConsent.enabled;
        }
        if ((i & 2) != 0) {
            j = smsLoginConsent.revision;
        }
        if ((i & 4) != 0) {
            list = smsLoginConsent.profiles;
        }
        return smsLoginConsent.copy(z, j, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    public final List<SmsLoginProfile> component3() {
        return this.profiles;
    }

    public final SmsLoginConsent copy(boolean enabled, long revision, List<SmsLoginProfile> profiles) {
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        return new SmsLoginConsent(enabled, revision, profiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsLoginConsent)) {
            return false;
        }
        SmsLoginConsent smsLoginConsent = (SmsLoginConsent) other;
        return this.enabled == smsLoginConsent.enabled && this.revision == smsLoginConsent.revision && Intrinsics.areEqual(this.profiles, smsLoginConsent.profiles);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.enabled) * 31) + Long.hashCode(this.revision)) * 31) + this.profiles.hashCode();
    }

    public String toString() {
        return "SmsLoginConsent(enabled=" + this.enabled + ", revision=" + this.revision + ", profiles=" + this.profiles + ")";
    }

    public SmsLoginConsent(boolean z, long j, List<SmsLoginProfile> profiles) {
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        this.enabled = z;
        this.revision = j;
        this.profiles = profiles;
    }

    public /* synthetic */ SmsLoginConsent(boolean z, long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final List<SmsLoginProfile> getProfiles() {
        return this.profiles;
    }

    public final long getRevision() {
        return this.revision;
    }
}
