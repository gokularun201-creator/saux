package com.wangzan101.mika.settings;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledQuietHours.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/settings/ScheduledQuietHours;", "", PocketGuardManager.ENABLED, "", RootControl.KEY_START, "Ljava/time/LocalTime;", "end", "<init>", "(ZLjava/time/LocalTime;Ljava/time/LocalTime;)V", "getEnabled", "()Z", "getStart", "()Ljava/time/LocalTime;", "getEnd", "isQuietAt", "time", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScheduledQuietHours {
    private static final ScheduledQuietHours DEFAULT;
    private final boolean enabled;
    private final LocalTime end;
    private final LocalTime start;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ScheduledQuietHours copy$default(ScheduledQuietHours scheduledQuietHours, boolean z, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = scheduledQuietHours.enabled;
        }
        if ((i & 2) != 0) {
            localTime = scheduledQuietHours.start;
        }
        if ((i & 4) != 0) {
            localTime2 = scheduledQuietHours.end;
        }
        return scheduledQuietHours.copy(z, localTime, localTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getEnd() {
        return this.end;
    }

    public final ScheduledQuietHours copy(boolean enabled, LocalTime start, LocalTime end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return new ScheduledQuietHours(enabled, start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduledQuietHours)) {
            return false;
        }
        ScheduledQuietHours scheduledQuietHours = (ScheduledQuietHours) other;
        return this.enabled == scheduledQuietHours.enabled && Intrinsics.areEqual(this.start, scheduledQuietHours.start) && Intrinsics.areEqual(this.end, scheduledQuietHours.end);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.enabled) * 31) + this.start.hashCode()) * 31) + this.end.hashCode();
    }

    public String toString() {
        return "ScheduledQuietHours(enabled=" + this.enabled + ", start=" + this.start + ", end=" + this.end + ")";
    }

    public ScheduledQuietHours(boolean z, LocalTime start, LocalTime end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.enabled = z;
        this.start = start;
        this.end = end;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final LocalTime getEnd() {
        return this.end;
    }

    public final LocalTime getStart() {
        return this.start;
    }

    public final boolean isQuietAt(LocalTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return this.enabled && (this.start.compareTo(this.end) >= 0 ? !(this.start.compareTo(this.end) <= 0 || (time.compareTo(this.start) < 0 && time.compareTo(this.end) >= 0)) : !(time.compareTo(this.start) < 0 || time.compareTo(this.end) >= 0));
    }

    /* JADX INFO: compiled from: ScheduledQuietHours.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/settings/ScheduledQuietHours$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wangzan101/mika/settings/ScheduledQuietHours;", "getDEFAULT", "()Lcom/wangzan101/mika/settings/ScheduledQuietHours;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ScheduledQuietHours getDEFAULT() {
            return ScheduledQuietHours.DEFAULT;
        }
    }

    static {
        LocalTime localTimeOf = LocalTime.of(23, 0);
        Intrinsics.checkNotNullExpressionValue(localTimeOf, "of(...)");
        LocalTime localTimeOf2 = LocalTime.of(8, 0);
        Intrinsics.checkNotNullExpressionValue(localTimeOf2, "of(...)");
        DEFAULT = new ScheduledQuietHours(false, localTimeOf, localTimeOf2);
    }
}
