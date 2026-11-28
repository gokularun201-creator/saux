package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.task.ParallelLimit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/settings/ui/ParallelSetting;", "", "max", "", "limit", "Lcom/wangzan101/mika/task/ParallelLimit;", "<init>", "(ILcom/wangzan101/mika/task/ParallelLimit;)V", "getMax", "()I", "getLimit", "()Lcom/wangzan101/mika/task/ParallelLimit;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ParallelSetting {
    public static final int $stable = 0;
    private final ParallelLimit limit;
    private final int max;

    public static /* synthetic */ ParallelSetting copy$default(ParallelSetting parallelSetting, int i, ParallelLimit parallelLimit, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = parallelSetting.max;
        }
        if ((i2 & 2) != 0) {
            parallelLimit = parallelSetting.limit;
        }
        return parallelSetting.copy(i, parallelLimit);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ParallelLimit getLimit() {
        return this.limit;
    }

    public final ParallelSetting copy(int max, ParallelLimit limit) {
        Intrinsics.checkNotNullParameter(limit, "limit");
        return new ParallelSetting(max, limit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParallelSetting)) {
            return false;
        }
        ParallelSetting parallelSetting = (ParallelSetting) other;
        return this.max == parallelSetting.max && Intrinsics.areEqual(this.limit, parallelSetting.limit);
    }

    public int hashCode() {
        return (Integer.hashCode(this.max) * 31) + this.limit.hashCode();
    }

    public String toString() {
        return "ParallelSetting(max=" + this.max + ", limit=" + this.limit + ")";
    }

    public ParallelSetting(int i, ParallelLimit limit) {
        Intrinsics.checkNotNullParameter(limit, "limit");
        this.max = i;
        this.limit = limit;
    }

    public final ParallelLimit getLimit() {
        return this.limit;
    }

    public final int getMax() {
        return this.max;
    }
}
