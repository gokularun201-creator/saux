package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportRunRecord;", "", ProviderStore.USE_MODEL, "", "startedAtMs", "", "steps", "", "Lcom/wangzan101/mika/core/export/ToolStep;", "<init>", "(Ljava/lang/String;JLjava/util/List;)V", "getModel", "()Ljava/lang/String;", "getStartedAtMs", "()J", "getSteps", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportRunRecord {
    private final String model;
    private final long startedAtMs;
    private final List<ToolStep> steps;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExportRunRecord copy$default(ExportRunRecord exportRunRecord, String str, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exportRunRecord.model;
        }
        if ((i & 2) != 0) {
            j = exportRunRecord.startedAtMs;
        }
        if ((i & 4) != 0) {
            list = exportRunRecord.steps;
        }
        return exportRunRecord.copy(str, j, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final List<ToolStep> component3() {
        return this.steps;
    }

    public final ExportRunRecord copy(String model, long startedAtMs, List<ToolStep> steps) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(steps, "steps");
        return new ExportRunRecord(model, startedAtMs, steps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportRunRecord)) {
            return false;
        }
        ExportRunRecord exportRunRecord = (ExportRunRecord) other;
        return Intrinsics.areEqual(this.model, exportRunRecord.model) && this.startedAtMs == exportRunRecord.startedAtMs && Intrinsics.areEqual(this.steps, exportRunRecord.steps);
    }

    public int hashCode() {
        return (((this.model.hashCode() * 31) + Long.hashCode(this.startedAtMs)) * 31) + this.steps.hashCode();
    }

    public String toString() {
        return "ExportRunRecord(model=" + this.model + ", startedAtMs=" + this.startedAtMs + ", steps=" + this.steps + ")";
    }

    public ExportRunRecord(String model, long j, List<ToolStep> steps) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(steps, "steps");
        this.model = model;
        this.startedAtMs = j;
        this.steps = steps;
    }

    public final String getModel() {
        return this.model;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final List<ToolStep> getSteps() {
        return this.steps;
    }
}
