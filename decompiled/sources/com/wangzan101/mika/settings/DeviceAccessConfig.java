package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.device.CredentialKind;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAccessSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/settings/DeviceAccessConfig;", "", PocketGuardManager.ENABLED, "", "localEnabled", "kind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "blocked", "localBlocked", "revision", "", "<init>", "(ZZLcom/wangzan101/mika/core/device/CredentialKind;ZZLjava/lang/String;)V", "getEnabled", "()Z", "getLocalEnabled", "getKind", "()Lcom/wangzan101/mika/core/device/CredentialKind;", "getBlocked", "getLocalBlocked", "getRevision", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceAccessConfig {
    public static final int $stable = 0;
    private final boolean blocked;
    private final boolean enabled;
    private final CredentialKind kind;
    private final boolean localBlocked;
    private final boolean localEnabled;
    private final String revision;

    public DeviceAccessConfig() {
        this(false, false, null, false, false, null, 63, null);
    }

    public static /* synthetic */ DeviceAccessConfig copy$default(DeviceAccessConfig deviceAccessConfig, boolean z, boolean z2, CredentialKind credentialKind, boolean z3, boolean z4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deviceAccessConfig.enabled;
        }
        if ((i & 2) != 0) {
            z2 = deviceAccessConfig.localEnabled;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            credentialKind = deviceAccessConfig.kind;
        }
        CredentialKind credentialKind2 = credentialKind;
        if ((i & 8) != 0) {
            z3 = deviceAccessConfig.blocked;
        }
        boolean z6 = z3;
        if ((i & 16) != 0) {
            z4 = deviceAccessConfig.localBlocked;
        }
        boolean z7 = z4;
        if ((i & 32) != 0) {
            str = deviceAccessConfig.revision;
        }
        return deviceAccessConfig.copy(z, z5, credentialKind2, z6, z7, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLocalEnabled() {
        return this.localEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CredentialKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getBlocked() {
        return this.blocked;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLocalBlocked() {
        return this.localBlocked;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRevision() {
        return this.revision;
    }

    public final DeviceAccessConfig copy(boolean enabled, boolean localEnabled, CredentialKind kind, boolean blocked, boolean localBlocked, String revision) {
        Intrinsics.checkNotNullParameter(revision, "revision");
        return new DeviceAccessConfig(enabled, localEnabled, kind, blocked, localBlocked, revision);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceAccessConfig)) {
            return false;
        }
        DeviceAccessConfig deviceAccessConfig = (DeviceAccessConfig) other;
        return this.enabled == deviceAccessConfig.enabled && this.localEnabled == deviceAccessConfig.localEnabled && this.kind == deviceAccessConfig.kind && this.blocked == deviceAccessConfig.blocked && this.localBlocked == deviceAccessConfig.localBlocked && Intrinsics.areEqual(this.revision, deviceAccessConfig.revision);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.enabled) * 31) + Boolean.hashCode(this.localEnabled)) * 31;
        CredentialKind credentialKind = this.kind;
        return ((((((iHashCode + (credentialKind == null ? 0 : credentialKind.hashCode())) * 31) + Boolean.hashCode(this.blocked)) * 31) + Boolean.hashCode(this.localBlocked)) * 31) + this.revision.hashCode();
    }

    public String toString() {
        return "DeviceAccessConfig(enabled=" + this.enabled + ", localEnabled=" + this.localEnabled + ", kind=" + this.kind + ", blocked=" + this.blocked + ", localBlocked=" + this.localBlocked + ", revision=" + this.revision + ")";
    }

    public DeviceAccessConfig(boolean z, boolean z2, CredentialKind credentialKind, boolean z3, boolean z4, String revision) {
        Intrinsics.checkNotNullParameter(revision, "revision");
        this.enabled = z;
        this.localEnabled = z2;
        this.kind = credentialKind;
        this.blocked = z3;
        this.localBlocked = z4;
        this.revision = revision;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getLocalEnabled() {
        return this.localEnabled;
    }

    public final boolean getBlocked() {
        return this.blocked;
    }

    public final CredentialKind getKind() {
        return this.kind;
    }

    public final boolean getLocalBlocked() {
        return this.localBlocked;
    }

    public /* synthetic */ DeviceAccessConfig(boolean z, boolean z2, CredentialKind credentialKind, boolean z3, boolean z4, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : credentialKind, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? "" : str);
    }

    public final String getRevision() {
        return this.revision;
    }
}
