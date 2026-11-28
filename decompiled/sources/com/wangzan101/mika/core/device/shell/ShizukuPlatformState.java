package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ShizukuTransport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", "", "installed", "", "running", "permissionGranted", "<init>", "(ZZZ)V", "getInstalled", "()Z", "getRunning", "getPermissionGranted", "ready", "getReady", "failure", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShizukuPlatformState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ShizukuPlatformState Unavailable = new ShizukuPlatformState(false, false, false, 7, null);
    private final boolean installed;
    private final boolean permissionGranted;
    private final boolean running;

    public ShizukuPlatformState() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ ShizukuPlatformState copy$default(ShizukuPlatformState shizukuPlatformState, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = shizukuPlatformState.installed;
        }
        if ((i & 2) != 0) {
            z2 = shizukuPlatformState.running;
        }
        if ((i & 4) != 0) {
            z3 = shizukuPlatformState.permissionGranted;
        }
        return shizukuPlatformState.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getInstalled() {
        return this.installed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPermissionGranted() {
        return this.permissionGranted;
    }

    public final ShizukuPlatformState copy(boolean installed, boolean running, boolean permissionGranted) {
        return new ShizukuPlatformState(installed, running, permissionGranted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShizukuPlatformState)) {
            return false;
        }
        ShizukuPlatformState shizukuPlatformState = (ShizukuPlatformState) other;
        return this.installed == shizukuPlatformState.installed && this.running == shizukuPlatformState.running && this.permissionGranted == shizukuPlatformState.permissionGranted;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.installed) * 31) + Boolean.hashCode(this.running)) * 31) + Boolean.hashCode(this.permissionGranted);
    }

    public String toString() {
        return "ShizukuPlatformState(installed=" + this.installed + ", running=" + this.running + ", permissionGranted=" + this.permissionGranted + ")";
    }

    public ShizukuPlatformState(boolean z, boolean z2, boolean z3) {
        this.installed = z;
        this.running = z2;
        this.permissionGranted = z3;
    }

    public /* synthetic */ ShizukuPlatformState(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }

    public final boolean getInstalled() {
        return this.installed;
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final boolean getPermissionGranted() {
        return this.permissionGranted;
    }

    public final boolean getReady() {
        return this.installed && this.running && this.permissionGranted;
    }

    public final BuiltinShellFailure failure() {
        if (!this.installed) {
            return BuiltinShellFailure.ShizukuNotInstalled;
        }
        if (this.running) {
            return !this.permissionGranted ? BuiltinShellFailure.ShizukuPermissionNeeded : BuiltinShellFailure.ShizukuBindFailed;
        }
        return BuiltinShellFailure.ShizukuNotRunning;
    }

    /* JADX INFO: compiled from: ShizukuTransport.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState$Companion;", "", "<init>", "()V", "Unavailable", "Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", "getUnavailable", "()Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShizukuPlatformState getUnavailable() {
            return ShizukuPlatformState.Unavailable;
        }
    }
}
