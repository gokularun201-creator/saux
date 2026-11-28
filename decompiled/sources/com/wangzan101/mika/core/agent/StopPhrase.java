package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopSummary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fHÆ\u0003J\u0015\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J£\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0013\u00101\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u00066"}, d2 = {"Lcom/wangzan101/mika/core/agent/StopPhrase;", "", "isChinese", "", "headEmpty", "", "headWithActs", "visited", "observed", "actions", "confirmedProgress", "externalSent", "stepsFailed", "drafting", "tailComplete", "Lkotlin/Function1;", "tailIncomplete", "example", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "()Z", "getHeadEmpty", "()Ljava/lang/String;", "getHeadWithActs", "getVisited", "getObserved", "getActions", "getConfirmedProgress", "getExternalSent", "getStepsFailed", "getDrafting", "getTailComplete", "()Lkotlin/jvm/functions/Function1;", "getTailIncomplete", "getExample", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StopPhrase {
    private final String actions;
    private final String confirmedProgress;
    private final String drafting;
    private final String example;
    private final String externalSent;
    private final String headEmpty;
    private final String headWithActs;
    private final boolean isChinese;
    private final String observed;
    private final String stepsFailed;
    private final Function1<String, String> tailComplete;
    private final Function1<String, String> tailIncomplete;
    private final String visited;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsChinese() {
        return this.isChinese;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDrafting() {
        return this.drafting;
    }

    public final Function1<String, String> component11() {
        return this.tailComplete;
    }

    public final Function1<String, String> component12() {
        return this.tailIncomplete;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getExample() {
        return this.example;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeadEmpty() {
        return this.headEmpty;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeadWithActs() {
        return this.headWithActs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVisited() {
        return this.visited;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getObserved() {
        return this.observed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActions() {
        return this.actions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConfirmedProgress() {
        return this.confirmedProgress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExternalSent() {
        return this.externalSent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStepsFailed() {
        return this.stepsFailed;
    }

    public final StopPhrase copy(boolean isChinese, String headEmpty, String headWithActs, String visited, String observed, String actions, String confirmedProgress, String externalSent, String stepsFailed, String drafting, Function1<? super String, String> tailComplete, Function1<? super String, String> tailIncomplete, String example) {
        Intrinsics.checkNotNullParameter(headEmpty, "headEmpty");
        Intrinsics.checkNotNullParameter(headWithActs, "headWithActs");
        Intrinsics.checkNotNullParameter(visited, "visited");
        Intrinsics.checkNotNullParameter(observed, "observed");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(confirmedProgress, "confirmedProgress");
        Intrinsics.checkNotNullParameter(externalSent, "externalSent");
        Intrinsics.checkNotNullParameter(stepsFailed, "stepsFailed");
        Intrinsics.checkNotNullParameter(drafting, "drafting");
        Intrinsics.checkNotNullParameter(tailComplete, "tailComplete");
        Intrinsics.checkNotNullParameter(tailIncomplete, "tailIncomplete");
        Intrinsics.checkNotNullParameter(example, "example");
        return new StopPhrase(isChinese, headEmpty, headWithActs, visited, observed, actions, confirmedProgress, externalSent, stepsFailed, drafting, tailComplete, tailIncomplete, example);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopPhrase)) {
            return false;
        }
        StopPhrase stopPhrase = (StopPhrase) other;
        return this.isChinese == stopPhrase.isChinese && Intrinsics.areEqual(this.headEmpty, stopPhrase.headEmpty) && Intrinsics.areEqual(this.headWithActs, stopPhrase.headWithActs) && Intrinsics.areEqual(this.visited, stopPhrase.visited) && Intrinsics.areEqual(this.observed, stopPhrase.observed) && Intrinsics.areEqual(this.actions, stopPhrase.actions) && Intrinsics.areEqual(this.confirmedProgress, stopPhrase.confirmedProgress) && Intrinsics.areEqual(this.externalSent, stopPhrase.externalSent) && Intrinsics.areEqual(this.stepsFailed, stopPhrase.stepsFailed) && Intrinsics.areEqual(this.drafting, stopPhrase.drafting) && Intrinsics.areEqual(this.tailComplete, stopPhrase.tailComplete) && Intrinsics.areEqual(this.tailIncomplete, stopPhrase.tailIncomplete) && Intrinsics.areEqual(this.example, stopPhrase.example);
    }

    public int hashCode() {
        return (((((((((((((((((((((((Boolean.hashCode(this.isChinese) * 31) + this.headEmpty.hashCode()) * 31) + this.headWithActs.hashCode()) * 31) + this.visited.hashCode()) * 31) + this.observed.hashCode()) * 31) + this.actions.hashCode()) * 31) + this.confirmedProgress.hashCode()) * 31) + this.externalSent.hashCode()) * 31) + this.stepsFailed.hashCode()) * 31) + this.drafting.hashCode()) * 31) + this.tailComplete.hashCode()) * 31) + this.tailIncomplete.hashCode()) * 31) + this.example.hashCode();
    }

    public String toString() {
        return "StopPhrase(isChinese=" + this.isChinese + ", headEmpty=" + this.headEmpty + ", headWithActs=" + this.headWithActs + ", visited=" + this.visited + ", observed=" + this.observed + ", actions=" + this.actions + ", confirmedProgress=" + this.confirmedProgress + ", externalSent=" + this.externalSent + ", stepsFailed=" + this.stepsFailed + ", drafting=" + this.drafting + ", tailComplete=" + this.tailComplete + ", tailIncomplete=" + this.tailIncomplete + ", example=" + this.example + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StopPhrase(boolean z, String headEmpty, String headWithActs, String visited, String observed, String actions, String confirmedProgress, String externalSent, String stepsFailed, String drafting, Function1<? super String, String> tailComplete, Function1<? super String, String> tailIncomplete, String example) {
        Intrinsics.checkNotNullParameter(headEmpty, "headEmpty");
        Intrinsics.checkNotNullParameter(headWithActs, "headWithActs");
        Intrinsics.checkNotNullParameter(visited, "visited");
        Intrinsics.checkNotNullParameter(observed, "observed");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(confirmedProgress, "confirmedProgress");
        Intrinsics.checkNotNullParameter(externalSent, "externalSent");
        Intrinsics.checkNotNullParameter(stepsFailed, "stepsFailed");
        Intrinsics.checkNotNullParameter(drafting, "drafting");
        Intrinsics.checkNotNullParameter(tailComplete, "tailComplete");
        Intrinsics.checkNotNullParameter(tailIncomplete, "tailIncomplete");
        Intrinsics.checkNotNullParameter(example, "example");
        this.isChinese = z;
        this.headEmpty = headEmpty;
        this.headWithActs = headWithActs;
        this.visited = visited;
        this.observed = observed;
        this.actions = actions;
        this.confirmedProgress = confirmedProgress;
        this.externalSent = externalSent;
        this.stepsFailed = stepsFailed;
        this.drafting = drafting;
        this.tailComplete = tailComplete;
        this.tailIncomplete = tailIncomplete;
        this.example = example;
    }

    public final boolean isChinese() {
        return this.isChinese;
    }

    public final String getHeadEmpty() {
        return this.headEmpty;
    }

    public final String getHeadWithActs() {
        return this.headWithActs;
    }

    public final String getVisited() {
        return this.visited;
    }

    public final String getObserved() {
        return this.observed;
    }

    public final String getActions() {
        return this.actions;
    }

    public final String getConfirmedProgress() {
        return this.confirmedProgress;
    }

    public final String getExternalSent() {
        return this.externalSent;
    }

    public final String getStepsFailed() {
        return this.stepsFailed;
    }

    public final String getDrafting() {
        return this.drafting;
    }

    public final Function1<String, String> getTailComplete() {
        return this.tailComplete;
    }

    public final Function1<String, String> getTailIncomplete() {
        return this.tailIncomplete;
    }

    public final String getExample() {
        return this.example;
    }
}
