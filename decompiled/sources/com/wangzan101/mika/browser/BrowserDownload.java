package com.wangzan101.mika.browser;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BrowserDownloads.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J[\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u001b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0007HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010 \u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u0013\u0010\"\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u00062"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserDownload;", "", "id", "", TerminalActivity.EXTRA_TITLE, "", NotificationCompat.CATEGORY_STATUS, "", "soFar", "total", "mime", HelperHandoff.KEY_REASON, "updatedAt", "<init>", "(JLjava/lang/String;IJJLjava/lang/String;IJ)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getStatus", "()I", "getSoFar", "getTotal", "getMime", "getReason", "getUpdatedAt", "running", "", "getRunning", "()Z", "done", "getDone", "failed", "getFailed", "percent", "getPercent", "()Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BrowserDownload {
    public static final int $stable = 0;
    private final long id;
    private final String mime;
    private final int reason;
    private final long soFar;
    private final int status;
    private final String title;
    private final long total;
    private final long updatedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSoFar() {
        return this.soFar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final BrowserDownload copy(long id, String title, int status, long soFar, long total, String mime, int reason, long updatedAt) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new BrowserDownload(id, title, status, soFar, total, mime, reason, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserDownload)) {
            return false;
        }
        BrowserDownload browserDownload = (BrowserDownload) other;
        return this.id == browserDownload.id && Intrinsics.areEqual(this.title, browserDownload.title) && this.status == browserDownload.status && this.soFar == browserDownload.soFar && this.total == browserDownload.total && Intrinsics.areEqual(this.mime, browserDownload.mime) && this.reason == browserDownload.reason && this.updatedAt == browserDownload.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Long.hashCode(this.soFar)) * 31) + Long.hashCode(this.total)) * 31;
        String str = this.mime;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.reason)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "BrowserDownload(id=" + this.id + ", title=" + this.title + ", status=" + this.status + ", soFar=" + this.soFar + ", total=" + this.total + ", mime=" + this.mime + ", reason=" + this.reason + ", updatedAt=" + this.updatedAt + ")";
    }

    public BrowserDownload(long j, String title, int i, long j2, long j3, String str, int i2, long j4) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = j;
        this.title = title;
        this.status = i;
        this.soFar = j2;
        this.total = j3;
        this.mime = str;
        this.reason = i2;
        this.updatedAt = j4;
    }

    public /* synthetic */ BrowserDownload(long j, String str, int i, long j2, long j3, String str2, int i2, long j4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, i, j2, j3, str2, i2, (i3 & 128) != 0 ? 0L : j4);
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getSoFar() {
        return this.soFar;
    }

    public final long getTotal() {
        return this.total;
    }

    public final String getMime() {
        return this.mime;
    }

    public final int getReason() {
        return this.reason;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean getRunning() {
        int i = this.status;
        return i == 1 || i == 2 || i == 4;
    }

    public final boolean getDone() {
        return this.status == 8;
    }

    public final boolean getFailed() {
        return this.status == 16;
    }

    public final Integer getPercent() {
        if (getRunning()) {
            long j = this.total;
            if (j > 0) {
                return Integer.valueOf(RangesKt.coerceIn((int) ((this.soFar * ((long) 100)) / j), 0, 100));
            }
        }
        return null;
    }
}
