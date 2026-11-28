package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskReportViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/task/ui/ReportPage;", "", TerminalActivity.EXTRA_TITLE, "", "stepIndex", "", "screenshotId", "<init>", "(Ljava/lang/String;II)V", "getTitle", "()Ljava/lang/String;", "getStepIndex", "()I", "getScreenshotId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReportPage {
    public static final int $stable = 0;
    private final int screenshotId;
    private final int stepIndex;
    private final String title;

    public static /* synthetic */ ReportPage copy$default(ReportPage reportPage, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = reportPage.title;
        }
        if ((i3 & 2) != 0) {
            i = reportPage.stepIndex;
        }
        if ((i3 & 4) != 0) {
            i2 = reportPage.screenshotId;
        }
        return reportPage.copy(str, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStepIndex() {
        return this.stepIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScreenshotId() {
        return this.screenshotId;
    }

    public final ReportPage copy(String title, int stepIndex, int screenshotId) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ReportPage(title, stepIndex, screenshotId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportPage)) {
            return false;
        }
        ReportPage reportPage = (ReportPage) other;
        return Intrinsics.areEqual(this.title, reportPage.title) && this.stepIndex == reportPage.stepIndex && this.screenshotId == reportPage.screenshotId;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + Integer.hashCode(this.stepIndex)) * 31) + Integer.hashCode(this.screenshotId);
    }

    public String toString() {
        return "ReportPage(title=" + this.title + ", stepIndex=" + this.stepIndex + ", screenshotId=" + this.screenshotId + ")";
    }

    public ReportPage(String title, int i, int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.stepIndex = i;
        this.screenshotId = i2;
    }

    public final int getScreenshotId() {
        return this.screenshotId;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    public final String getTitle() {
        return this.title;
    }
}
