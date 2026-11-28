package com.wangzan101.mika.task.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskReportViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/task/ui/PlaybackFrame;", "", "screenshotId", "", "after", "", "<init>", "(ILjava/lang/Boolean;)V", "getScreenshotId", "()I", "getAfter", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(ILjava/lang/Boolean;)Lcom/wangzan101/mika/task/ui/PlaybackFrame;", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlaybackFrame {
    public static final int $stable = 0;
    private final Boolean after;
    private final int screenshotId;

    public static /* synthetic */ PlaybackFrame copy$default(PlaybackFrame playbackFrame, int i, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = playbackFrame.screenshotId;
        }
        if ((i2 & 2) != 0) {
            bool = playbackFrame.after;
        }
        return playbackFrame.copy(i, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getScreenshotId() {
        return this.screenshotId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAfter() {
        return this.after;
    }

    public final PlaybackFrame copy(int screenshotId, Boolean after) {
        return new PlaybackFrame(screenshotId, after);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackFrame)) {
            return false;
        }
        PlaybackFrame playbackFrame = (PlaybackFrame) other;
        return this.screenshotId == playbackFrame.screenshotId && Intrinsics.areEqual(this.after, playbackFrame.after);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.screenshotId) * 31;
        Boolean bool = this.after;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "PlaybackFrame(screenshotId=" + this.screenshotId + ", after=" + this.after + ")";
    }

    public PlaybackFrame(int i, Boolean bool) {
        this.screenshotId = i;
        this.after = bool;
    }

    public final Boolean getAfter() {
        return this.after;
    }

    public final int getScreenshotId() {
        return this.screenshotId;
    }
}
