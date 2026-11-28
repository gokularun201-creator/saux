package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SpeechResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/voice/SystemCapability;", "", "available", "", "onDevice", "responsive", "<init>", "(ZZZ)V", "getAvailable", "()Z", "getOnDevice", "getResponsive", "usable", "getUsable", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SystemCapability {
    public static final int $stable = 0;
    private final boolean available;
    private final boolean onDevice;
    private final boolean responsive;

    public static /* synthetic */ SystemCapability copy$default(SystemCapability systemCapability, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = systemCapability.available;
        }
        if ((i & 2) != 0) {
            z2 = systemCapability.onDevice;
        }
        if ((i & 4) != 0) {
            z3 = systemCapability.responsive;
        }
        return systemCapability.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOnDevice() {
        return this.onDevice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getResponsive() {
        return this.responsive;
    }

    public final SystemCapability copy(boolean available, boolean onDevice, boolean responsive) {
        return new SystemCapability(available, onDevice, responsive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemCapability)) {
            return false;
        }
        SystemCapability systemCapability = (SystemCapability) other;
        return this.available == systemCapability.available && this.onDevice == systemCapability.onDevice && this.responsive == systemCapability.responsive;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.available) * 31) + Boolean.hashCode(this.onDevice)) * 31) + Boolean.hashCode(this.responsive);
    }

    public String toString() {
        return "SystemCapability(available=" + this.available + ", onDevice=" + this.onDevice + ", responsive=" + this.responsive + ")";
    }

    public SystemCapability(boolean z, boolean z2, boolean z3) {
        this.available = z;
        this.onDevice = z2;
        this.responsive = z3;
    }

    public /* synthetic */ SystemCapability(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? true : z3);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getOnDevice() {
        return this.onDevice;
    }

    public final boolean getResponsive() {
        return this.responsive;
    }

    public final boolean getUsable() {
        return this.available && this.responsive;
    }
}
