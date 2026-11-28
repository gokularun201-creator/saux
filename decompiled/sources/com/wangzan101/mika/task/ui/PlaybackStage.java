package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskReportViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/task/ui/PlaybackStage;", "", "stepIndex", "", TerminalActivity.EXTRA_TITLE, "", "screenshotId", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;)V", "getStepIndex", "()I", "getTitle", "()Ljava/lang/String;", "getScreenshotId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Integer;)Lcom/wangzan101/mika/task/ui/PlaybackStage;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlaybackStage {
    public static final int $stable = 0;
    private final Integer screenshotId;
    private final int stepIndex;
    private final String title;

    public static /* synthetic */ PlaybackStage copy$default(PlaybackStage playbackStage, int i, String str, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = playbackStage.stepIndex;
        }
        if ((i2 & 2) != 0) {
            str = playbackStage.title;
        }
        if ((i2 & 4) != 0) {
            num = playbackStage.screenshotId;
        }
        return playbackStage.copy(i, str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStepIndex() {
        return this.stepIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getScreenshotId() {
        return this.screenshotId;
    }

    public final PlaybackStage copy(int stepIndex, String title, Integer screenshotId) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new PlaybackStage(stepIndex, title, screenshotId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackStage)) {
            return false;
        }
        PlaybackStage playbackStage = (PlaybackStage) other;
        return this.stepIndex == playbackStage.stepIndex && Intrinsics.areEqual(this.title, playbackStage.title) && Intrinsics.areEqual(this.screenshotId, playbackStage.screenshotId);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.stepIndex) * 31) + this.title.hashCode()) * 31;
        Integer num = this.screenshotId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "PlaybackStage(stepIndex=" + this.stepIndex + ", title=" + this.title + ", screenshotId=" + this.screenshotId + ")";
    }

    public PlaybackStage(int i, String title, Integer num) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.stepIndex = i;
        this.title = title;
        this.screenshotId = num;
    }

    public /* synthetic */ PlaybackStage(int i, String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : num);
    }

    public final Integer getScreenshotId() {
        return this.screenshotId;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    public final String getTitle() {
        return this.title;
    }
}
