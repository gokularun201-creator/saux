package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportProgress;", "", "phase", "Lcom/wangzan101/mika/core/export/ExportPhase;", "done", "", "total", "bytesWritten", "", "<init>", "(Lcom/wangzan101/mika/core/export/ExportPhase;IIJ)V", "getPhase", "()Lcom/wangzan101/mika/core/export/ExportPhase;", "getDone", "()I", "getTotal", "getBytesWritten", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportProgress {
    private final long bytesWritten;
    private final int done;
    private final ExportPhase phase;
    private final int total;

    public static /* synthetic */ ExportProgress copy$default(ExportProgress exportProgress, ExportPhase exportPhase, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            exportPhase = exportProgress.phase;
        }
        if ((i3 & 2) != 0) {
            i = exportProgress.done;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = exportProgress.total;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            j = exportProgress.bytesWritten;
        }
        return exportProgress.copy(exportPhase, i4, i5, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExportPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDone() {
        return this.done;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getBytesWritten() {
        return this.bytesWritten;
    }

    public final ExportProgress copy(ExportPhase phase, int done, int total, long bytesWritten) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        return new ExportProgress(phase, done, total, bytesWritten);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportProgress)) {
            return false;
        }
        ExportProgress exportProgress = (ExportProgress) other;
        return this.phase == exportProgress.phase && this.done == exportProgress.done && this.total == exportProgress.total && this.bytesWritten == exportProgress.bytesWritten;
    }

    public int hashCode() {
        return (((((this.phase.hashCode() * 31) + Integer.hashCode(this.done)) * 31) + Integer.hashCode(this.total)) * 31) + Long.hashCode(this.bytesWritten);
    }

    public String toString() {
        return "ExportProgress(phase=" + this.phase + ", done=" + this.done + ", total=" + this.total + ", bytesWritten=" + this.bytesWritten + ")";
    }

    public ExportProgress(ExportPhase phase, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        this.phase = phase;
        this.done = i;
        this.total = i2;
        this.bytesWritten = j;
    }

    public /* synthetic */ ExportProgress(ExportPhase exportPhase, int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(exportPhase, i, i2, (i3 & 8) != 0 ? 0L : j);
    }

    public final ExportPhase getPhase() {
        return this.phase;
    }

    public final int getDone() {
        return this.done;
    }

    public final int getTotal() {
        return this.total;
    }

    public final long getBytesWritten() {
        return this.bytesWritten;
    }
}
