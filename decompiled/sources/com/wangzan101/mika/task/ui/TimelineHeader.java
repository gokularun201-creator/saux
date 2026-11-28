package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.TileTone;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTimelineViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b5\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u000eHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010/J\t\u0010D\u001a\u00020\u0013HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019HÆ\u0003JÌ\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020\n2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\u000eHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/task/ui/TimelineHeader;", "", TaskService.EXTRA_GOAL, "", "criteria", "", "outcome", "outcomeTone", "Lcom/wangzan101/mika/ui/components/TileTone;", "running", "", "verdict", "duration", "modelCalls", "", "stepLimit", "persona", "stepsUsed", "tokenBudget", "", "tokensUsed", "usedMemory", "metrics", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "confirmedIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/wangzan101/mika/ui/components/TileTone;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;ILjava/lang/Long;JLjava/util/List;Lcom/wangzan101/mika/core/run/record/RunMetrics;Ljava/util/Set;)V", "getGoal", "()Ljava/lang/String;", "getCriteria", "()Ljava/util/List;", "getOutcome", "getOutcomeTone", "()Lcom/wangzan101/mika/ui/components/TileTone;", "getRunning", "()Z", "getVerdict", "getDuration", "getModelCalls", "()I", "getStepLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPersona", "getStepsUsed", "getTokenBudget", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTokensUsed", "()J", "getUsedMemory", "getMetrics", "()Lcom/wangzan101/mika/core/run/record/RunMetrics;", "getConfirmedIds", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/wangzan101/mika/ui/components/TileTone;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;ILjava/lang/Long;JLjava/util/List;Lcom/wangzan101/mika/core/run/record/RunMetrics;Ljava/util/Set;)Lcom/wangzan101/mika/task/ui/TimelineHeader;", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TimelineHeader {
    public static final int $stable = 8;
    private final Set<Integer> confirmedIds;
    private final List<String> criteria;
    private final String duration;
    private final String goal;
    private final RunMetrics metrics;
    private final int modelCalls;
    private final String outcome;
    private final TileTone outcomeTone;
    private final String persona;
    private final boolean running;
    private final Integer stepLimit;
    private final int stepsUsed;
    private final Long tokenBudget;
    private final long tokensUsed;
    private final List<String> usedMemory;
    private final String verdict;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPersona() {
        return this.persona;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getStepsUsed() {
        return this.stepsUsed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getTokenBudget() {
        return this.tokenBudget;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getTokensUsed() {
        return this.tokensUsed;
    }

    public final List<String> component14() {
        return this.usedMemory;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final RunMetrics getMetrics() {
        return this.metrics;
    }

    public final Set<Integer> component16() {
        return this.confirmedIds;
    }

    public final List<String> component2() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TileTone getOutcomeTone() {
        return this.outcomeTone;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVerdict() {
        return this.verdict;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getModelCalls() {
        return this.modelCalls;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getStepLimit() {
        return this.stepLimit;
    }

    public final TimelineHeader copy(String goal, List<String> criteria, String outcome, TileTone outcomeTone, boolean running, String verdict, String duration, int modelCalls, Integer stepLimit, String persona, int stepsUsed, Long tokenBudget, long tokensUsed, List<String> usedMemory, RunMetrics metrics, Set<Integer> confirmedIds) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(outcomeTone, "outcomeTone");
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        return new TimelineHeader(goal, criteria, outcome, outcomeTone, running, verdict, duration, modelCalls, stepLimit, persona, stepsUsed, tokenBudget, tokensUsed, usedMemory, metrics, confirmedIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimelineHeader)) {
            return false;
        }
        TimelineHeader timelineHeader = (TimelineHeader) other;
        return Intrinsics.areEqual(this.goal, timelineHeader.goal) && Intrinsics.areEqual(this.criteria, timelineHeader.criteria) && Intrinsics.areEqual(this.outcome, timelineHeader.outcome) && this.outcomeTone == timelineHeader.outcomeTone && this.running == timelineHeader.running && Intrinsics.areEqual(this.verdict, timelineHeader.verdict) && Intrinsics.areEqual(this.duration, timelineHeader.duration) && this.modelCalls == timelineHeader.modelCalls && Intrinsics.areEqual(this.stepLimit, timelineHeader.stepLimit) && Intrinsics.areEqual(this.persona, timelineHeader.persona) && this.stepsUsed == timelineHeader.stepsUsed && Intrinsics.areEqual(this.tokenBudget, timelineHeader.tokenBudget) && this.tokensUsed == timelineHeader.tokensUsed && Intrinsics.areEqual(this.usedMemory, timelineHeader.usedMemory) && Intrinsics.areEqual(this.metrics, timelineHeader.metrics) && Intrinsics.areEqual(this.confirmedIds, timelineHeader.confirmedIds);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.goal.hashCode() * 31) + this.criteria.hashCode()) * 31) + this.outcome.hashCode()) * 31) + this.outcomeTone.hashCode()) * 31) + Boolean.hashCode(this.running)) * 31) + this.verdict.hashCode()) * 31;
        String str = this.duration;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.modelCalls)) * 31;
        Integer num = this.stepLimit;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.persona;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.stepsUsed)) * 31;
        Long l = this.tokenBudget;
        int iHashCode5 = (((((iHashCode4 + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.tokensUsed)) * 31) + this.usedMemory.hashCode()) * 31;
        RunMetrics runMetrics = this.metrics;
        int iHashCode6 = (iHashCode5 + (runMetrics == null ? 0 : runMetrics.hashCode())) * 31;
        Set<Integer> set = this.confirmedIds;
        return iHashCode6 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TimelineHeader(goal=" + this.goal + ", criteria=" + this.criteria + ", outcome=" + this.outcome + ", outcomeTone=" + this.outcomeTone + ", running=" + this.running + ", verdict=" + this.verdict + ", duration=" + this.duration + ", modelCalls=" + this.modelCalls + ", stepLimit=" + this.stepLimit + ", persona=" + this.persona + ", stepsUsed=" + this.stepsUsed + ", tokenBudget=" + this.tokenBudget + ", tokensUsed=" + this.tokensUsed + ", usedMemory=" + this.usedMemory + ", metrics=" + this.metrics + ", confirmedIds=" + this.confirmedIds + ")";
    }

    public TimelineHeader(String goal, List<String> criteria, String outcome, TileTone outcomeTone, boolean z, String verdict, String str, int i, Integer num, String str2, int i2, Long l, long j, List<String> usedMemory, RunMetrics runMetrics, Set<Integer> set) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(outcomeTone, "outcomeTone");
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        this.goal = goal;
        this.criteria = criteria;
        this.outcome = outcome;
        this.outcomeTone = outcomeTone;
        this.running = z;
        this.verdict = verdict;
        this.duration = str;
        this.modelCalls = i;
        this.stepLimit = num;
        this.persona = str2;
        this.stepsUsed = i2;
        this.tokenBudget = l;
        this.tokensUsed = j;
        this.usedMemory = usedMemory;
        this.metrics = runMetrics;
        this.confirmedIds = set;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final List<String> getCriteria() {
        return this.criteria;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public /* synthetic */ TimelineHeader(String str, List list, String str2, TileTone tileTone, boolean z, String str3, String str4, int i, Integer num, String str5, int i2, Long l, long j, List list2, RunMetrics runMetrics, Set set, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, (i3 & 8) != 0 ? TileTone.Neutral : tileTone, (i3 & 16) != 0 ? false : z, str3, str4, i, (i3 & 256) != 0 ? null : num, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? 0 : i2, (i3 & 2048) != 0 ? null : l, (i3 & 4096) != 0 ? 0L : j, (i3 & 8192) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 16384) != 0 ? null : runMetrics, (i3 & 32768) != 0 ? null : set);
    }

    public final TileTone getOutcomeTone() {
        return this.outcomeTone;
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final String getVerdict() {
        return this.verdict;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final int getModelCalls() {
        return this.modelCalls;
    }

    public final Integer getStepLimit() {
        return this.stepLimit;
    }

    public final String getPersona() {
        return this.persona;
    }

    public final int getStepsUsed() {
        return this.stepsUsed;
    }

    public final Long getTokenBudget() {
        return this.tokenBudget;
    }

    public final long getTokensUsed() {
        return this.tokensUsed;
    }

    public final List<String> getUsedMemory() {
        return this.usedMemory;
    }

    public final RunMetrics getMetrics() {
        return this.metrics;
    }

    public final Set<Integer> getConfirmedIds() {
        return this.confirmedIds;
    }
}
