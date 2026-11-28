package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: TriagePlanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/proactive/PendingApp;", "", "firstAtMs", "", "count", "", "<init>", "(JI)V", "getFirstAtMs", "()J", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingApp {
    private final int count;
    private final long firstAtMs;

    public static /* synthetic */ PendingApp copy$default(PendingApp pendingApp, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = pendingApp.firstAtMs;
        }
        if ((i2 & 2) != 0) {
            i = pendingApp.count;
        }
        return pendingApp.copy(j, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getFirstAtMs() {
        return this.firstAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final PendingApp copy(long firstAtMs, int count) {
        return new PendingApp(firstAtMs, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingApp)) {
            return false;
        }
        PendingApp pendingApp = (PendingApp) other;
        return this.firstAtMs == pendingApp.firstAtMs && this.count == pendingApp.count;
    }

    public int hashCode() {
        return (Long.hashCode(this.firstAtMs) * 31) + Integer.hashCode(this.count);
    }

    public String toString() {
        return "PendingApp(firstAtMs=" + this.firstAtMs + ", count=" + this.count + ")";
    }

    public PendingApp(long j, int i) {
        this.firstAtMs = j;
        this.count = i;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getFirstAtMs() {
        return this.firstAtMs;
    }
}
