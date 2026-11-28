package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/agent/MetricUpdate;", "", "name", "", "done", "", "total", "boundary", "part", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getBoundary", "getPart", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/wangzan101/mika/core/agent/MetricUpdate;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MetricUpdate {
    private final String boundary;
    private final Integer done;
    private final String name;
    private final Boolean part;
    private final Integer total;

    public MetricUpdate() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ MetricUpdate copy$default(MetricUpdate metricUpdate, String str, Integer num, Integer num2, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metricUpdate.name;
        }
        if ((i & 2) != 0) {
            num = metricUpdate.done;
        }
        Integer num3 = num;
        if ((i & 4) != 0) {
            num2 = metricUpdate.total;
        }
        Integer num4 = num2;
        if ((i & 8) != 0) {
            str2 = metricUpdate.boundary;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            bool = metricUpdate.part;
        }
        return metricUpdate.copy(str, num3, num4, str3, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDone() {
        return this.done;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBoundary() {
        return this.boundary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getPart() {
        return this.part;
    }

    public final MetricUpdate copy(String name, Integer done, Integer total, String boundary, Boolean part) {
        return new MetricUpdate(name, done, total, boundary, part);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricUpdate)) {
            return false;
        }
        MetricUpdate metricUpdate = (MetricUpdate) other;
        return Intrinsics.areEqual(this.name, metricUpdate.name) && Intrinsics.areEqual(this.done, metricUpdate.done) && Intrinsics.areEqual(this.total, metricUpdate.total) && Intrinsics.areEqual(this.boundary, metricUpdate.boundary) && Intrinsics.areEqual(this.part, metricUpdate.part);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.done;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.total;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.boundary;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.part;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "MetricUpdate(name=" + this.name + ", done=" + this.done + ", total=" + this.total + ", boundary=" + this.boundary + ", part=" + this.part + ")";
    }

    public MetricUpdate(String str, Integer num, Integer num2, String str2, Boolean bool) {
        this.name = str;
        this.done = num;
        this.total = num2;
        this.boundary = str2;
        this.part = bool;
    }

    public /* synthetic */ MetricUpdate(String str, Integer num, Integer num2, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : bool);
    }

    public final String getBoundary() {
        return this.boundary;
    }

    public final Integer getDone() {
        return this.done;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getPart() {
        return this.part;
    }

    public final Integer getTotal() {
        return this.total;
    }
}
