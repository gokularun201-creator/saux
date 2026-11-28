package com.wangzan101.mika.about;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ApkUpdater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u000fHÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/about/ApkDownloadState;", "", "phase", "Lcom/wangzan101/mika/about/DownloadPhase;", "bytes", "", "total", "<init>", "(Lcom/wangzan101/mika/about/DownloadPhase;JJ)V", "getPhase", "()Lcom/wangzan101/mika/about/DownloadPhase;", "getBytes", "()J", "getTotal", "percent", "", "getPercent", "()Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ApkDownloadState {
    public static final int $stable = 0;
    private final long bytes;
    private final DownloadPhase phase;
    private final long total;

    public ApkDownloadState() {
        this(null, 0L, 0L, 7, null);
    }

    public static /* synthetic */ ApkDownloadState copy$default(ApkDownloadState apkDownloadState, DownloadPhase downloadPhase, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            downloadPhase = apkDownloadState.phase;
        }
        if ((i & 2) != 0) {
            j = apkDownloadState.bytes;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = apkDownloadState.total;
        }
        return apkDownloadState.copy(downloadPhase, j3, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DownloadPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBytes() {
        return this.bytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTotal() {
        return this.total;
    }

    public final ApkDownloadState copy(DownloadPhase phase, long bytes, long total) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        return new ApkDownloadState(phase, bytes, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApkDownloadState)) {
            return false;
        }
        ApkDownloadState apkDownloadState = (ApkDownloadState) other;
        return this.phase == apkDownloadState.phase && this.bytes == apkDownloadState.bytes && this.total == apkDownloadState.total;
    }

    public int hashCode() {
        return (((this.phase.hashCode() * 31) + Long.hashCode(this.bytes)) * 31) + Long.hashCode(this.total);
    }

    public String toString() {
        return "ApkDownloadState(phase=" + this.phase + ", bytes=" + this.bytes + ", total=" + this.total + ")";
    }

    public ApkDownloadState(DownloadPhase phase, long j, long j2) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        this.phase = phase;
        this.bytes = j;
        this.total = j2;
    }

    public /* synthetic */ ApkDownloadState(DownloadPhase downloadPhase, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DownloadPhase.Idle : downloadPhase, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? -1L : j2);
    }

    public final DownloadPhase getPhase() {
        return this.phase;
    }

    public final long getBytes() {
        return this.bytes;
    }

    public final long getTotal() {
        return this.total;
    }

    public final Integer getPercent() {
        long j = this.total;
        if (j > 0) {
            return Integer.valueOf(RangesKt.coerceIn((int) ((this.bytes / j) * ((double) 100)), 0, 100));
        }
        return null;
    }
}
