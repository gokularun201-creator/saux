package com.wangzan101.mika.workflow;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowDispatch;", "", "runId", "", "attemptId", TerminalActivity.EXTRA_CONVERSATION, "step", "Lcom/wangzan101/mika/workflow/WorkflowStep;", "input", "previous", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/workflow/WorkflowStep;Ljava/lang/String;Ljava/lang/String;)V", "getRunId", "()Ljava/lang/String;", "getAttemptId", "getConversationId", "getStep", "()Lcom/wangzan101/mika/workflow/WorkflowStep;", "getInput", "getPrevious", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WorkflowDispatch {
    public static final int $stable = 0;
    private final String attemptId;
    private final String conversationId;
    private final String input;
    private final String previous;
    private final String runId;
    private final WorkflowStep step;

    public static /* synthetic */ WorkflowDispatch copy$default(WorkflowDispatch workflowDispatch, String str, String str2, String str3, WorkflowStep workflowStep, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workflowDispatch.runId;
        }
        if ((i & 2) != 0) {
            str2 = workflowDispatch.attemptId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = workflowDispatch.conversationId;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            workflowStep = workflowDispatch.step;
        }
        WorkflowStep workflowStep2 = workflowStep;
        if ((i & 16) != 0) {
            str4 = workflowDispatch.input;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = workflowDispatch.previous;
        }
        return workflowDispatch.copy(str, str6, str7, workflowStep2, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttemptId() {
        return this.attemptId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WorkflowStep getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrevious() {
        return this.previous;
    }

    public final WorkflowDispatch copy(String runId, String attemptId, String conversationId, WorkflowStep step, String input, String previous) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(attemptId, "attemptId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(previous, "previous");
        return new WorkflowDispatch(runId, attemptId, conversationId, step, input, previous);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkflowDispatch)) {
            return false;
        }
        WorkflowDispatch workflowDispatch = (WorkflowDispatch) other;
        return Intrinsics.areEqual(this.runId, workflowDispatch.runId) && Intrinsics.areEqual(this.attemptId, workflowDispatch.attemptId) && Intrinsics.areEqual(this.conversationId, workflowDispatch.conversationId) && Intrinsics.areEqual(this.step, workflowDispatch.step) && Intrinsics.areEqual(this.input, workflowDispatch.input) && Intrinsics.areEqual(this.previous, workflowDispatch.previous);
    }

    public int hashCode() {
        return (((((((((this.runId.hashCode() * 31) + this.attemptId.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.step.hashCode()) * 31) + this.input.hashCode()) * 31) + this.previous.hashCode();
    }

    public String toString() {
        return "WorkflowDispatch(runId=" + this.runId + ", attemptId=" + this.attemptId + ", conversationId=" + this.conversationId + ", step=" + this.step + ", input=" + this.input + ", previous=" + this.previous + ")";
    }

    public WorkflowDispatch(String runId, String attemptId, String conversationId, WorkflowStep step, String input, String previous) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(attemptId, "attemptId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(previous, "previous");
        this.runId = runId;
        this.attemptId = attemptId;
        this.conversationId = conversationId;
        this.step = step;
        this.input = input;
        this.previous = previous;
    }

    public final String getAttemptId() {
        return this.attemptId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getInput() {
        return this.input;
    }

    public final String getPrevious() {
        return this.previous;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final WorkflowStep getStep() {
        return this.step;
    }
}
