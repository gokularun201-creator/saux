package com.wangzan101.mika.calls;

import kotlin.Metadata;

/* JADX INFO: compiled from: CallFarewellPlayback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/calls/CallFarewellFence;", "", "epoch", "", "dataBytes", "explicit", "", "<init>", "(JJZ)V", "getEpoch", "()J", "getDataBytes", "getExplicit", "()Z", "reached", "playedEpoch", "acceptedBytes", "primeFrames", "playedFrames", "fresh", "routed", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallFarewellFence {
    public static final int $stable = 0;
    private final long dataBytes;
    private final long epoch;
    private final boolean explicit;

    public static /* synthetic */ CallFarewellFence copy$default(CallFarewellFence callFarewellFence, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = callFarewellFence.epoch;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = callFarewellFence.dataBytes;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            z = callFarewellFence.explicit;
        }
        return callFarewellFence.copy(j3, j4, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getEpoch() {
        return this.epoch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDataBytes() {
        return this.dataBytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getExplicit() {
        return this.explicit;
    }

    public final CallFarewellFence copy(long epoch, long dataBytes, boolean explicit) {
        return new CallFarewellFence(epoch, dataBytes, explicit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallFarewellFence)) {
            return false;
        }
        CallFarewellFence callFarewellFence = (CallFarewellFence) other;
        return this.epoch == callFarewellFence.epoch && this.dataBytes == callFarewellFence.dataBytes && this.explicit == callFarewellFence.explicit;
    }

    public int hashCode() {
        return (((Long.hashCode(this.epoch) * 31) + Long.hashCode(this.dataBytes)) * 31) + Boolean.hashCode(this.explicit);
    }

    public String toString() {
        return "CallFarewellFence(epoch=" + this.epoch + ", dataBytes=" + this.dataBytes + ", explicit=" + this.explicit + ")";
    }

    public CallFarewellFence(long j, long j2, boolean z) {
        this.epoch = j;
        this.dataBytes = j2;
        this.explicit = z;
    }

    public final long getDataBytes() {
        return this.dataBytes;
    }

    public final long getEpoch() {
        return this.epoch;
    }

    public final boolean getExplicit() {
        return this.explicit;
    }

    public final boolean reached(long playedEpoch, long acceptedBytes, long primeFrames, long playedFrames, boolean fresh, boolean routed) {
        if (fresh && routed && playedEpoch == this.epoch) {
            long j = this.dataBytes;
            if (acceptedBytes == j && j > 0 && j % 2 == 0 && primeFrames > 0 && playedFrames >= primeFrames && playedFrames - primeFrames >= j / 2) {
                return true;
            }
        }
        return false;
    }
}
