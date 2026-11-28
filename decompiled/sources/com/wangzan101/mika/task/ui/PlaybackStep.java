package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.core.run.record.PlaybackMark;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskReportViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J~\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u00067"}, d2 = {"Lcom/wangzan101/mika/task/ui/PlaybackStep;", "", "step", "", "tool", "", "beforeId", "afterId", "mark", "Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "succeeded", "", "legacy", "callId", "failure", "elementClick", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/wangzan101/mika/core/run/record/PlaybackMark;ZZLjava/lang/String;Ljava/lang/String;Z)V", "getStep", "()I", "getTool", "()Ljava/lang/String;", "getBeforeId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAfterId", "getMark", "()Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "getSucceeded", "()Z", "getLegacy", "getCallId", "getFailure", "getElementClick", "frames", "", "Lcom/wangzan101/mika/task/ui/PlaybackFrame;", "getFrames", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/wangzan101/mika/core/run/record/PlaybackMark;ZZLjava/lang/String;Ljava/lang/String;Z)Lcom/wangzan101/mika/task/ui/PlaybackStep;", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlaybackStep {
    public static final int $stable = 8;
    private final Integer afterId;
    private final Integer beforeId;
    private final String callId;
    private final boolean elementClick;
    private final String failure;
    private final boolean legacy;
    private final PlaybackMark mark;
    private final int step;
    private final boolean succeeded;
    private final String tool;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getElementClick() {
        return this.elementClick;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBeforeId() {
        return this.beforeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAfterId() {
        return this.afterId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlaybackMark getMark() {
        return this.mark;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSucceeded() {
        return this.succeeded;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getLegacy() {
        return this.legacy;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCallId() {
        return this.callId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFailure() {
        return this.failure;
    }

    public final PlaybackStep copy(int step, String tool, Integer beforeId, Integer afterId, PlaybackMark mark, boolean succeeded, boolean legacy, String callId, String failure, boolean elementClick) {
        return new PlaybackStep(step, tool, beforeId, afterId, mark, succeeded, legacy, callId, failure, elementClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackStep)) {
            return false;
        }
        PlaybackStep playbackStep = (PlaybackStep) other;
        return this.step == playbackStep.step && Intrinsics.areEqual(this.tool, playbackStep.tool) && Intrinsics.areEqual(this.beforeId, playbackStep.beforeId) && Intrinsics.areEqual(this.afterId, playbackStep.afterId) && Intrinsics.areEqual(this.mark, playbackStep.mark) && this.succeeded == playbackStep.succeeded && this.legacy == playbackStep.legacy && Intrinsics.areEqual(this.callId, playbackStep.callId) && Intrinsics.areEqual(this.failure, playbackStep.failure) && this.elementClick == playbackStep.elementClick;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.step) * 31;
        String str = this.tool;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.beforeId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.afterId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        PlaybackMark playbackMark = this.mark;
        int iHashCode5 = (((((iHashCode4 + (playbackMark == null ? 0 : playbackMark.hashCode())) * 31) + Boolean.hashCode(this.succeeded)) * 31) + Boolean.hashCode(this.legacy)) * 31;
        String str2 = this.callId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.failure;
        return ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.elementClick);
    }

    public String toString() {
        return "PlaybackStep(step=" + this.step + ", tool=" + this.tool + ", beforeId=" + this.beforeId + ", afterId=" + this.afterId + ", mark=" + this.mark + ", succeeded=" + this.succeeded + ", legacy=" + this.legacy + ", callId=" + this.callId + ", failure=" + this.failure + ", elementClick=" + this.elementClick + ")";
    }

    public PlaybackStep(int i, String str, Integer num, Integer num2, PlaybackMark playbackMark, boolean z, boolean z2, String str2, String str3, boolean z3) {
        this.step = i;
        this.tool = str;
        this.beforeId = num;
        this.afterId = num2;
        this.mark = playbackMark;
        this.succeeded = z;
        this.legacy = z2;
        this.callId = str2;
        this.failure = str3;
        this.elementClick = z3;
    }

    public /* synthetic */ PlaybackStep(int i, String str, Integer num, Integer num2, PlaybackMark playbackMark, boolean z, boolean z2, String str2, String str3, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, num, num2, (i2 & 16) != 0 ? null : playbackMark, (i2 & 32) != 0 ? true : z, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? null : str2, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? false : z3);
    }

    public final Integer getAfterId() {
        return this.afterId;
    }

    public final Integer getBeforeId() {
        return this.beforeId;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getTool() {
        return this.tool;
    }

    public final boolean getLegacy() {
        return this.legacy;
    }

    public final PlaybackMark getMark() {
        return this.mark;
    }

    public final boolean getSucceeded() {
        return this.succeeded;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final boolean getElementClick() {
        return this.elementClick;
    }

    public final String getFailure() {
        return this.failure;
    }

    public final List<PlaybackFrame> getFrames() {
        if (this.legacy) {
            Integer num = this.beforeId;
            return CollectionsKt.listOfNotNull(num != null ? new PlaybackFrame(num.intValue(), null) : null);
        }
        PlaybackFrame[] playbackFrameArr = new PlaybackFrame[2];
        Integer num2 = this.beforeId;
        playbackFrameArr[0] = num2 != null ? new PlaybackFrame(num2.intValue(), false) : null;
        Integer num3 = this.afterId;
        playbackFrameArr[1] = num3 != null ? new PlaybackFrame(num3.intValue(), true) : null;
        return CollectionsKt.listOfNotNull((Object[]) playbackFrameArr);
    }
}
