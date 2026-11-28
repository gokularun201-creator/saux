package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.core.run.record.PlaybackMark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskReportViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/task/ui/ReplayFrame;", "", "stepIndex", "", "frame", "Lcom/wangzan101/mika/task/ui/PlaybackFrame;", "mark", "Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "<init>", "(ILcom/wangzan101/mika/task/ui/PlaybackFrame;Lcom/wangzan101/mika/core/run/record/PlaybackMark;)V", "getStepIndex", "()I", "getFrame", "()Lcom/wangzan101/mika/task/ui/PlaybackFrame;", "getMark", "()Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "resultOnly", "", "getResultOnly", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReplayFrame {
    public static final int $stable = 8;
    private final PlaybackFrame frame;
    private final PlaybackMark mark;
    private final int stepIndex;

    public static /* synthetic */ ReplayFrame copy$default(ReplayFrame replayFrame, int i, PlaybackFrame playbackFrame, PlaybackMark playbackMark, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = replayFrame.stepIndex;
        }
        if ((i2 & 2) != 0) {
            playbackFrame = replayFrame.frame;
        }
        if ((i2 & 4) != 0) {
            playbackMark = replayFrame.mark;
        }
        return replayFrame.copy(i, playbackFrame, playbackMark);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStepIndex() {
        return this.stepIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlaybackFrame getFrame() {
        return this.frame;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlaybackMark getMark() {
        return this.mark;
    }

    public final ReplayFrame copy(int stepIndex, PlaybackFrame frame, PlaybackMark mark) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return new ReplayFrame(stepIndex, frame, mark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplayFrame)) {
            return false;
        }
        ReplayFrame replayFrame = (ReplayFrame) other;
        return this.stepIndex == replayFrame.stepIndex && Intrinsics.areEqual(this.frame, replayFrame.frame) && Intrinsics.areEqual(this.mark, replayFrame.mark);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.stepIndex) * 31) + this.frame.hashCode()) * 31;
        PlaybackMark playbackMark = this.mark;
        return iHashCode + (playbackMark == null ? 0 : playbackMark.hashCode());
    }

    public String toString() {
        return "ReplayFrame(stepIndex=" + this.stepIndex + ", frame=" + this.frame + ", mark=" + this.mark + ")";
    }

    public ReplayFrame(int i, PlaybackFrame frame, PlaybackMark playbackMark) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.stepIndex = i;
        this.frame = frame;
        this.mark = playbackMark;
    }

    public final PlaybackFrame getFrame() {
        return this.frame;
    }

    public final PlaybackMark getMark() {
        return this.mark;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    public final boolean getResultOnly() {
        return Intrinsics.areEqual((Object) this.frame.getAfter(), (Object) true);
    }
}
