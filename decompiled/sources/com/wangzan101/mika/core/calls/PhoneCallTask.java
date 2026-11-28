package com.wangzan101.mika.core.calls;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneCallTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0003H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/calls/PhoneCallTask;", "", TaskService.EXTRA_GOAL, "", "questions", "", "context", "constraints", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getGoal", "()Ljava/lang/String;", "getQuestions", "()Ljava/util/List;", "getContext", "getConstraints", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoneCallTask {
    private final String constraints;
    private final String context;
    private final String goal;
    private final List<String> questions;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhoneCallTask copy$default(PhoneCallTask phoneCallTask, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = phoneCallTask.goal;
        }
        if ((i & 2) != 0) {
            list = phoneCallTask.questions;
        }
        if ((i & 4) != 0) {
            str2 = phoneCallTask.context;
        }
        if ((i & 8) != 0) {
            str3 = phoneCallTask.constraints;
        }
        return phoneCallTask.copy(str, list, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final List<String> component2() {
        return this.questions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConstraints() {
        return this.constraints;
    }

    public final PhoneCallTask copy(String goal, List<String> questions, String context, String constraints) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return new PhoneCallTask(goal, questions, context, constraints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneCallTask)) {
            return false;
        }
        PhoneCallTask phoneCallTask = (PhoneCallTask) other;
        return Intrinsics.areEqual(this.goal, phoneCallTask.goal) && Intrinsics.areEqual(this.questions, phoneCallTask.questions) && Intrinsics.areEqual(this.context, phoneCallTask.context) && Intrinsics.areEqual(this.constraints, phoneCallTask.constraints);
    }

    public int hashCode() {
        return (((((this.goal.hashCode() * 31) + this.questions.hashCode()) * 31) + this.context.hashCode()) * 31) + this.constraints.hashCode();
    }

    public PhoneCallTask(String goal, List<String> questions, String context, String constraints) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        this.goal = goal;
        this.questions = questions;
        this.context = context;
        this.constraints = constraints;
    }

    public final String getGoal() {
        return this.goal;
    }

    public /* synthetic */ PhoneCallTask(String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3);
    }

    public final List<String> getQuestions() {
        return this.questions;
    }

    public final String getContext() {
        return this.context;
    }

    public final String getConstraints() {
        return this.constraints;
    }

    public String toString() {
        return "PhoneCallTask(questions=" + this.questions.size() + ")";
    }
}
