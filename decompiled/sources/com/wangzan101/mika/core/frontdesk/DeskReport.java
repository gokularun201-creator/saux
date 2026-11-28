package com.wangzan101.mika.core.frontdesk;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskSurface.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", TerminalActivity.EXTRA_TITLE, "", "<init>", "(Lcom/wangzan101/mika/core/frontdesk/DeskEvent;Ljava/lang/String;)V", "getEvent", "()Lcom/wangzan101/mika/core/frontdesk/DeskEvent;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeskReport {
    private final DeskEvent event;
    private final String title;

    public static /* synthetic */ DeskReport copy$default(DeskReport deskReport, DeskEvent deskEvent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            deskEvent = deskReport.event;
        }
        if ((i & 2) != 0) {
            str = deskReport.title;
        }
        return deskReport.copy(deskEvent, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeskEvent getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final DeskReport copy(DeskEvent event, String title) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(title, "title");
        return new DeskReport(event, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeskReport)) {
            return false;
        }
        DeskReport deskReport = (DeskReport) other;
        return Intrinsics.areEqual(this.event, deskReport.event) && Intrinsics.areEqual(this.title, deskReport.title);
    }

    public int hashCode() {
        return (this.event.hashCode() * 31) + this.title.hashCode();
    }

    public String toString() {
        return "DeskReport(event=" + this.event + ", title=" + this.title + ")";
    }

    public DeskReport(DeskEvent event, String title) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(title, "title");
        this.event = event;
        this.title = title;
    }

    public final DeskEvent getEvent() {
        return this.event;
    }

    public final String getTitle() {
        return this.title;
    }
}
