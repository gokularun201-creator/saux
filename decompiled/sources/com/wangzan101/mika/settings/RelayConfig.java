package com.wangzan101.mika.settings;

import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RelaySettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/settings/RelayConfig;", "", PocketGuardManager.ENABLED, "", "gateway", "", "deviceAccess", "<init>", "(ZLjava/lang/String;Z)V", "getEnabled", "()Z", "getGateway", "()Ljava/lang/String;", "getDeviceAccess", "paired", "getPaired", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RelayConfig {
    public static final int $stable = 0;
    private final boolean deviceAccess;
    private final boolean enabled;
    private final String gateway;

    public RelayConfig() {
        this(false, null, false, 7, null);
    }

    public static /* synthetic */ RelayConfig copy$default(RelayConfig relayConfig, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = relayConfig.enabled;
        }
        if ((i & 2) != 0) {
            str = relayConfig.gateway;
        }
        if ((i & 4) != 0) {
            z2 = relayConfig.deviceAccess;
        }
        return relayConfig.copy(z, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGateway() {
        return this.gateway;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDeviceAccess() {
        return this.deviceAccess;
    }

    public final RelayConfig copy(boolean enabled, String gateway, boolean deviceAccess) {
        return new RelayConfig(enabled, gateway, deviceAccess);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RelayConfig)) {
            return false;
        }
        RelayConfig relayConfig = (RelayConfig) other;
        return this.enabled == relayConfig.enabled && Intrinsics.areEqual(this.gateway, relayConfig.gateway) && this.deviceAccess == relayConfig.deviceAccess;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        String str = this.gateway;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.deviceAccess);
    }

    public String toString() {
        return "RelayConfig(enabled=" + this.enabled + ", gateway=" + this.gateway + ", deviceAccess=" + this.deviceAccess + ")";
    }

    public RelayConfig(boolean z, String str, boolean z2) {
        this.enabled = z;
        this.gateway = str;
        this.deviceAccess = z2;
    }

    public /* synthetic */ RelayConfig(boolean z, String str, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z2);
    }

    public final boolean getDeviceAccess() {
        return this.deviceAccess;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getGateway() {
        return this.gateway;
    }

    public final boolean getPaired() {
        return this.gateway != null;
    }
}
