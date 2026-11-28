package com.wangzan101.mika.capsule;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.LongRange;

/* JADX INFO: compiled from: DoubleTap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/capsule/DoubleTap;", "", "timeoutMs", "", "slopPx", "", "<init>", "(JF)V", "getTimeoutMs", "()J", "first", "Lcom/wangzan101/mika/capsule/DoubleTap$Point;", "tap", "Lcom/wangzan101/mika/capsule/DoubleTap$Tap;", MainScreenWatch.KEY_NOW, "x", "y", TaskService.EXTRA_SOURCE, "", "settle", "", "reset", "", "Tap", "Point", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubleTap {
    public static final int $stable = 8;
    private Point first;
    private final float slopPx;
    private final long timeoutMs;

    /* JADX INFO: compiled from: DoubleTap.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/capsule/DoubleTap$Tap;", "", "<init>", "(Ljava/lang/String;I)V", "First", "Double", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Tap {
        First,
        Double;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Tap> getEntries() {
            return $ENTRIES;
        }
    }

    public DoubleTap(long j, float f) {
        this.timeoutMs = j;
        this.slopPx = f;
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: compiled from: DoubleTap.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/capsule/DoubleTap$Point;", "", MainScreenWatch.KEY_AT, "", "x", "", "y", TaskService.EXTRA_SOURCE, "", "<init>", "(JFFI)V", "getAt", "()J", "getX", "()F", "getY", "getSource", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Point {
        private final long at;
        private final int source;
        private final float x;
        private final float y;

        public static /* synthetic */ Point copy$default(Point point, long j, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = point.at;
            }
            long j2 = j;
            if ((i2 & 2) != 0) {
                f = point.x;
            }
            float f3 = f;
            if ((i2 & 4) != 0) {
                f2 = point.y;
            }
            float f4 = f2;
            if ((i2 & 8) != 0) {
                i = point.source;
            }
            return point.copy(j2, f3, f4, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSource() {
            return this.source;
        }

        public final Point copy(long at, float x, float y, int source) {
            return new Point(at, x, y, source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return this.at == point.at && Float.compare(this.x, point.x) == 0 && Float.compare(this.y, point.y) == 0 && this.source == point.source;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.at) * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + Integer.hashCode(this.source);
        }

        public String toString() {
            return "Point(at=" + this.at + ", x=" + this.x + ", y=" + this.y + ", source=" + this.source + ")";
        }

        public Point(long j, float f, float f2, int i) {
            this.at = j;
            this.x = f;
            this.y = f2;
            this.source = i;
        }

        public final long getAt() {
            return this.at;
        }

        public final int getSource() {
            return this.source;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    public final Tap tap(long now, float x, float y, int source) {
        boolean z;
        Point point = this.first;
        Long lValueOf = point != null ? Long.valueOf(now - point.getAt()) : null;
        if (point != null) {
            float x2 = x - point.getX();
            float y2 = y - point.getY();
            float f = (x2 * x2) + (y2 * y2);
            float f2 = this.slopPx;
            if (f <= f2 * f2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (point != null && lValueOf != null && new LongRange(0L, this.timeoutMs).contains(lValueOf.longValue()) && z && source == point.getSource()) {
            this.first = null;
            return Tap.Double;
        }
        this.first = new Point(now, x, y, source);
        return Tap.First;
    }

    public final boolean settle(long now) {
        Point point = this.first;
        if (point == null || now - point.getAt() < this.timeoutMs) {
            return false;
        }
        this.first = null;
        return true;
    }

    public final void reset() {
        this.first = null;
    }
}
