package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003JF\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/agent/ProgressMetric;", "", "name", "", "done", "", "total", "boundary", "part", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getBoundary", "getPart", "()Z", "reached", "getReached", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/run/record/RunEvent$Progress;", "state", "Lcom/wangzan101/mika/core/agent/RunProgress$Task;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/wangzan101/mika/core/agent/ProgressMetric;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProgressMetric {
    private final String boundary;
    private final Integer done;
    private final String name;
    private final boolean part;
    private final Integer total;

    public static /* synthetic */ ProgressMetric copy$default(ProgressMetric progressMetric, String str, Integer num, Integer num2, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = progressMetric.name;
        }
        if ((i & 2) != 0) {
            num = progressMetric.done;
        }
        Integer num3 = num;
        if ((i & 4) != 0) {
            num2 = progressMetric.total;
        }
        Integer num4 = num2;
        if ((i & 8) != 0) {
            str2 = progressMetric.boundary;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            z = progressMetric.part;
        }
        return progressMetric.copy(str, num3, num4, str3, z);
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
    public final boolean getPart() {
        return this.part;
    }

    public final ProgressMetric copy(String name, Integer done, Integer total, String boundary, boolean part) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ProgressMetric(name, done, total, boundary, part);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressMetric)) {
            return false;
        }
        ProgressMetric progressMetric = (ProgressMetric) other;
        return Intrinsics.areEqual(this.name, progressMetric.name) && Intrinsics.areEqual(this.done, progressMetric.done) && Intrinsics.areEqual(this.total, progressMetric.total) && Intrinsics.areEqual(this.boundary, progressMetric.boundary) && this.part == progressMetric.part;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Integer num = this.done;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.total;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.boundary;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.part);
    }

    public String toString() {
        return "ProgressMetric(name=" + this.name + ", done=" + this.done + ", total=" + this.total + ", boundary=" + this.boundary + ", part=" + this.part + ")";
    }

    public ProgressMetric(String name, Integer num, Integer num2, String str, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.done = num;
        this.total = num2;
        this.boundary = str;
        this.part = z;
        if (StringsKt.isBlank(name) || name.length() > 80) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (num != null && num.intValue() < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (num2 != null && num2.intValue() <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (num != null && num2 != null && num.intValue() > num2.intValue()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (str != null && str.length() > 200) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ ProgressMetric(String str, Integer num, Integer num2, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z);
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getDone() {
        return this.done;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final String getBoundary() {
        return this.boundary;
    }

    public final boolean getPart() {
        return this.part;
    }

    public final boolean getReached() {
        Integer num;
        Integer num2 = this.done;
        return (num2 == null || (num = this.total) == null || !Intrinsics.areEqual(num2, num)) ? false : true;
    }

    public final RunEvent.Progress event() {
        return new RunEvent.Progress(this.name, this.done, this.total, this.boundary);
    }

    public final RunProgress.Task state() {
        return new RunProgress.Task(this.name, this.done, this.total, this.boundary, null, 16, null);
    }
}
