package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TriagePlanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageCounts;", "", "pending", "", "judged", "failed", "sending", "cooling", "<init>", "(IIIII)V", "getPending", "()I", "getJudged", "getFailed", "getSending", "getCooling", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TriageCounts {
    private final int cooling;
    private final int failed;
    private final int judged;
    private final int pending;
    private final int sending;

    public TriageCounts() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ TriageCounts copy$default(TriageCounts triageCounts, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = triageCounts.pending;
        }
        if ((i6 & 2) != 0) {
            i2 = triageCounts.judged;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = triageCounts.failed;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = triageCounts.sending;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = triageCounts.cooling;
        }
        return triageCounts.copy(i, i7, i8, i9, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPending() {
        return this.pending;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getJudged() {
        return this.judged;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFailed() {
        return this.failed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSending() {
        return this.sending;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCooling() {
        return this.cooling;
    }

    public final TriageCounts copy(int pending, int judged, int failed, int sending, int cooling) {
        return new TriageCounts(pending, judged, failed, sending, cooling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriageCounts)) {
            return false;
        }
        TriageCounts triageCounts = (TriageCounts) other;
        return this.pending == triageCounts.pending && this.judged == triageCounts.judged && this.failed == triageCounts.failed && this.sending == triageCounts.sending && this.cooling == triageCounts.cooling;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.pending) * 31) + Integer.hashCode(this.judged)) * 31) + Integer.hashCode(this.failed)) * 31) + Integer.hashCode(this.sending)) * 31) + Integer.hashCode(this.cooling);
    }

    public String toString() {
        return "TriageCounts(pending=" + this.pending + ", judged=" + this.judged + ", failed=" + this.failed + ", sending=" + this.sending + ", cooling=" + this.cooling + ")";
    }

    public TriageCounts(int i, int i2, int i3, int i4, int i5) {
        this.pending = i;
        this.judged = i2;
        this.failed = i3;
        this.sending = i4;
        this.cooling = i5;
    }

    public /* synthetic */ TriageCounts(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5);
    }

    public final int getCooling() {
        return this.cooling;
    }

    public final int getFailed() {
        return this.failed;
    }

    public final int getJudged() {
        return this.judged;
    }

    public final int getPending() {
        return this.pending;
    }

    public final int getSending() {
        return this.sending;
    }
}
