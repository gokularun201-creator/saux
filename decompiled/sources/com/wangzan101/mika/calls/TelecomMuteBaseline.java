package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelecomMuteLease.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J:\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/calls/TelecomMuteBaseline;", "", "cellularModeReady", "", "telecomMuted", "hardwareMuted", "observationRevision", "", "<init>", "(ZLjava/lang/Boolean;Ljava/lang/Boolean;J)V", "getCellularModeReady", "()Z", "getTelecomMuted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHardwareMuted", "getObservationRevision", "()J", "component1", "component2", "component3", "component4", "copy", "(ZLjava/lang/Boolean;Ljava/lang/Boolean;J)Lcom/wangzan101/mika/calls/TelecomMuteBaseline;", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TelecomMuteBaseline {
    public static final int $stable = 0;
    private final boolean cellularModeReady;
    private final Boolean hardwareMuted;
    private final long observationRevision;
    private final Boolean telecomMuted;

    public static /* synthetic */ TelecomMuteBaseline copy$default(TelecomMuteBaseline telecomMuteBaseline, boolean z, Boolean bool, Boolean bool2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = telecomMuteBaseline.cellularModeReady;
        }
        if ((i & 2) != 0) {
            bool = telecomMuteBaseline.telecomMuted;
        }
        Boolean bool3 = bool;
        if ((i & 4) != 0) {
            bool2 = telecomMuteBaseline.hardwareMuted;
        }
        Boolean bool4 = bool2;
        if ((i & 8) != 0) {
            j = telecomMuteBaseline.observationRevision;
        }
        return telecomMuteBaseline.copy(z, bool3, bool4, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCellularModeReady() {
        return this.cellularModeReady;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getTelecomMuted() {
        return this.telecomMuted;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHardwareMuted() {
        return this.hardwareMuted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getObservationRevision() {
        return this.observationRevision;
    }

    public final TelecomMuteBaseline copy(boolean cellularModeReady, Boolean telecomMuted, Boolean hardwareMuted, long observationRevision) {
        return new TelecomMuteBaseline(cellularModeReady, telecomMuted, hardwareMuted, observationRevision);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelecomMuteBaseline)) {
            return false;
        }
        TelecomMuteBaseline telecomMuteBaseline = (TelecomMuteBaseline) other;
        return this.cellularModeReady == telecomMuteBaseline.cellularModeReady && Intrinsics.areEqual(this.telecomMuted, telecomMuteBaseline.telecomMuted) && Intrinsics.areEqual(this.hardwareMuted, telecomMuteBaseline.hardwareMuted) && this.observationRevision == telecomMuteBaseline.observationRevision;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.cellularModeReady) * 31;
        Boolean bool = this.telecomMuted;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hardwareMuted;
        return ((iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Long.hashCode(this.observationRevision);
    }

    public String toString() {
        return "TelecomMuteBaseline(cellularModeReady=" + this.cellularModeReady + ", telecomMuted=" + this.telecomMuted + ", hardwareMuted=" + this.hardwareMuted + ", observationRevision=" + this.observationRevision + ")";
    }

    public TelecomMuteBaseline(boolean z, Boolean bool, Boolean bool2, long j) {
        this.cellularModeReady = z;
        this.telecomMuted = bool;
        this.hardwareMuted = bool2;
        this.observationRevision = j;
    }

    public final boolean getCellularModeReady() {
        return this.cellularModeReady;
    }

    public final Boolean getTelecomMuted() {
        return this.telecomMuted;
    }

    public final Boolean getHardwareMuted() {
        return this.hardwareMuted;
    }

    public final long getObservationRevision() {
        return this.observationRevision;
    }
}
