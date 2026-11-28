package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TaskStages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/agent/TaskStage;", "", "number", "", "total", "label", "", "detail", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "getNumber", "()I", "getTotal", "getLabel", "()Ljava/lang/String;", "getDetail", "ordinal", "getOrdinal", "compact", "getCompact", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaskStage {
    private final String detail;
    private final String label;
    private final int number;
    private final int total;

    public static /* synthetic */ TaskStage copy$default(TaskStage taskStage, int i, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = taskStage.number;
        }
        if ((i3 & 2) != 0) {
            i2 = taskStage.total;
        }
        if ((i3 & 4) != 0) {
            str = taskStage.label;
        }
        if ((i3 & 8) != 0) {
            str2 = taskStage.detail;
        }
        return taskStage.copy(i, i2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final TaskStage copy(int number, int total, String label, String detail) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new TaskStage(number, total, label, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskStage)) {
            return false;
        }
        TaskStage taskStage = (TaskStage) other;
        return this.number == taskStage.number && this.total == taskStage.total && Intrinsics.areEqual(this.label, taskStage.label) && Intrinsics.areEqual(this.detail, taskStage.detail);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.number) * 31) + Integer.hashCode(this.total)) * 31) + this.label.hashCode()) * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "TaskStage(number=" + this.number + ", total=" + this.total + ", label=" + this.label + ", detail=" + this.detail + ")";
    }

    public TaskStage(int i, int i2, String label, String detail) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.number = i;
        this.total = i2;
        this.label = label;
        this.detail = detail;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getNumber() {
        return this.number;
    }

    public final int getTotal() {
        return this.total;
    }

    public final String getOrdinal() {
        return this.number + "/" + this.total;
    }

    public final String getCompact() {
        String str = getOrdinal() + StringUtils.SPACE + this.label;
        if (StringsKt.isBlank(this.label) || str.length() > 7) {
            str = null;
        }
        return str == null ? getOrdinal() : str;
    }
}
