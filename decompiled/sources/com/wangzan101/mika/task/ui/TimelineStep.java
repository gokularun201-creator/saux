package com.wangzan101.mika.task.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTimelineViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\nHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J|\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/wangzan101/mika/task/ui/TimelineStep;", "", "step", "", "said", "", "tool", "detail", "result", "tags", "", "Lcom/wangzan101/mika/task/ui/Tag;", "screenshotId", "activities", "Lcom/wangzan101/mika/task/ui/TimelineActivity;", "timing", "Lcom/wangzan101/mika/task/ui/StepTiming;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lcom/wangzan101/mika/task/ui/StepTiming;)V", "getStep", "()I", "getSaid", "()Ljava/lang/String;", "getTool", "getDetail", "getResult", "getTags", "()Ljava/util/List;", "getScreenshotId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getActivities", "getTiming", "()Lcom/wangzan101/mika/task/ui/StepTiming;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lcom/wangzan101/mika/task/ui/StepTiming;)Lcom/wangzan101/mika/task/ui/TimelineStep;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TimelineStep {
    public static final int $stable = 8;
    private final List<TimelineActivity> activities;
    private final String detail;
    private final String result;
    private final String said;
    private final Integer screenshotId;
    private final int step;
    private final List<Tag> tags;
    private final StepTiming timing;
    private final String tool;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSaid() {
        return this.said;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final List<Tag> component6() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getScreenshotId() {
        return this.screenshotId;
    }

    public final List<TimelineActivity> component8() {
        return this.activities;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final StepTiming getTiming() {
        return this.timing;
    }

    public final TimelineStep copy(int step, String said, String tool, String detail, String result, List<Tag> tags, Integer screenshotId, List<TimelineActivity> activities, StepTiming timing) {
        Intrinsics.checkNotNullParameter(said, "said");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(timing, "timing");
        return new TimelineStep(step, said, tool, detail, result, tags, screenshotId, activities, timing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimelineStep)) {
            return false;
        }
        TimelineStep timelineStep = (TimelineStep) other;
        return this.step == timelineStep.step && Intrinsics.areEqual(this.said, timelineStep.said) && Intrinsics.areEqual(this.tool, timelineStep.tool) && Intrinsics.areEqual(this.detail, timelineStep.detail) && Intrinsics.areEqual(this.result, timelineStep.result) && Intrinsics.areEqual(this.tags, timelineStep.tags) && Intrinsics.areEqual(this.screenshotId, timelineStep.screenshotId) && Intrinsics.areEqual(this.activities, timelineStep.activities) && Intrinsics.areEqual(this.timing, timelineStep.timing);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.step) * 31) + this.said.hashCode()) * 31;
        String str = this.tool;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.detail;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.result;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.tags.hashCode()) * 31;
        Integer num = this.screenshotId;
        return ((((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + this.activities.hashCode()) * 31) + this.timing.hashCode();
    }

    public String toString() {
        return "TimelineStep(step=" + this.step + ", said=" + this.said + ", tool=" + this.tool + ", detail=" + this.detail + ", result=" + this.result + ", tags=" + this.tags + ", screenshotId=" + this.screenshotId + ", activities=" + this.activities + ", timing=" + this.timing + ")";
    }

    public TimelineStep(int i, String said, String str, String str2, String str3, List<Tag> tags, Integer num, List<TimelineActivity> activities, StepTiming timing) {
        Intrinsics.checkNotNullParameter(said, "said");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(timing, "timing");
        this.step = i;
        this.said = said;
        this.tool = str;
        this.detail = str2;
        this.result = str3;
        this.tags = tags;
        this.screenshotId = num;
        this.activities = activities;
        this.timing = timing;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getSaid() {
        return this.said;
    }

    public final String getTool() {
        return this.tool;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getResult() {
        return this.result;
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final Integer getScreenshotId() {
        return this.screenshotId;
    }

    public /* synthetic */ TimelineStep(int i, String str, String str2, String str3, String str4, List list, Integer num, List list2, StepTiming stepTiming, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, str4, list, num, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 256) != 0 ? new StepTiming(null, null, 0L, 7, null) : stepTiming);
    }

    public final List<TimelineActivity> getActivities() {
        return this.activities;
    }

    public final StepTiming getTiming() {
        return this.timing;
    }
}
