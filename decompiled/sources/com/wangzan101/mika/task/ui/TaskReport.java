package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskReportViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0010HÆ\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0010HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/task/ui/TaskReport;", "", "header", "Lcom/wangzan101/mika/task/ui/TimelineHeader;", TaskService.EXTRA_ANSWER, "", "playback", "", "Lcom/wangzan101/mika/task/ui/PlaybackStep;", "frames", "Lcom/wangzan101/mika/task/ui/ReplayFrame;", "pages", "Lcom/wangzan101/mika/task/ui/ReportPage;", "stages", "Lcom/wangzan101/mika/task/ui/PlaybackStage;", "missingFrames", "", "<init>", "(Lcom/wangzan101/mika/task/ui/TimelineHeader;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getHeader", "()Lcom/wangzan101/mika/task/ui/TimelineHeader;", "getAnswer", "()Ljava/lang/String;", "getPlayback", "()Ljava/util/List;", "getFrames", "getPages", "getStages", "getMissingFrames", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaskReport {
    public static final int $stable = 8;
    private final String answer;
    private final List<ReplayFrame> frames;
    private final TimelineHeader header;
    private final int missingFrames;
    private final List<ReportPage> pages;
    private final List<PlaybackStep> playback;
    private final List<PlaybackStage> stages;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaskReport copy$default(TaskReport taskReport, TimelineHeader timelineHeader, String str, List list, List list2, List list3, List list4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            timelineHeader = taskReport.header;
        }
        if ((i2 & 2) != 0) {
            str = taskReport.answer;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            list = taskReport.playback;
        }
        List list5 = list;
        if ((i2 & 8) != 0) {
            list2 = taskReport.frames;
        }
        List list6 = list2;
        if ((i2 & 16) != 0) {
            list3 = taskReport.pages;
        }
        List list7 = list3;
        if ((i2 & 32) != 0) {
            list4 = taskReport.stages;
        }
        List list8 = list4;
        if ((i2 & 64) != 0) {
            i = taskReport.missingFrames;
        }
        return taskReport.copy(timelineHeader, str2, list5, list6, list7, list8, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TimelineHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    public final List<PlaybackStep> component3() {
        return this.playback;
    }

    public final List<ReplayFrame> component4() {
        return this.frames;
    }

    public final List<ReportPage> component5() {
        return this.pages;
    }

    public final List<PlaybackStage> component6() {
        return this.stages;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMissingFrames() {
        return this.missingFrames;
    }

    public final TaskReport copy(TimelineHeader header, String answer, List<PlaybackStep> playback, List<ReplayFrame> frames, List<ReportPage> pages, List<PlaybackStage> stages, int missingFrames) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(playback, "playback");
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(stages, "stages");
        return new TaskReport(header, answer, playback, frames, pages, stages, missingFrames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskReport)) {
            return false;
        }
        TaskReport taskReport = (TaskReport) other;
        return Intrinsics.areEqual(this.header, taskReport.header) && Intrinsics.areEqual(this.answer, taskReport.answer) && Intrinsics.areEqual(this.playback, taskReport.playback) && Intrinsics.areEqual(this.frames, taskReport.frames) && Intrinsics.areEqual(this.pages, taskReport.pages) && Intrinsics.areEqual(this.stages, taskReport.stages) && this.missingFrames == taskReport.missingFrames;
    }

    public int hashCode() {
        return (((((((((((this.header.hashCode() * 31) + this.answer.hashCode()) * 31) + this.playback.hashCode()) * 31) + this.frames.hashCode()) * 31) + this.pages.hashCode()) * 31) + this.stages.hashCode()) * 31) + Integer.hashCode(this.missingFrames);
    }

    public String toString() {
        return "TaskReport(header=" + this.header + ", answer=" + this.answer + ", playback=" + this.playback + ", frames=" + this.frames + ", pages=" + this.pages + ", stages=" + this.stages + ", missingFrames=" + this.missingFrames + ")";
    }

    public TaskReport(TimelineHeader header, String answer, List<PlaybackStep> playback, List<ReplayFrame> frames, List<ReportPage> pages, List<PlaybackStage> stages, int i) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(playback, "playback");
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(stages, "stages");
        this.header = header;
        this.answer = answer;
        this.playback = playback;
        this.frames = frames;
        this.pages = pages;
        this.stages = stages;
        this.missingFrames = i;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final TimelineHeader getHeader() {
        return this.header;
    }

    public final List<PlaybackStep> getPlayback() {
        return this.playback;
    }

    public /* synthetic */ TaskReport(TimelineHeader timelineHeader, String str, List list, List list2, List list3, List list4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(timelineHeader, str, list, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 64) != 0 ? 0 : i);
    }

    public final List<ReplayFrame> getFrames() {
        return this.frames;
    }

    public final List<ReportPage> getPages() {
        return this.pages;
    }

    public final int getMissingFrames() {
        return this.missingFrames;
    }

    public final List<PlaybackStage> getStages() {
        return this.stages;
    }
}
