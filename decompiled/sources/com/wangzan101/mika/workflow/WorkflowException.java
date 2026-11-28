package com.wangzan101.mika.workflow;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "problem", "Lcom/wangzan101/mika/workflow/WorkflowProblem;", "<init>", "(Lcom/wangzan101/mika/workflow/WorkflowProblem;)V", "getProblem", "()Lcom/wangzan101/mika/workflow/WorkflowProblem;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkflowException extends Exception {
    public static final int $stable = 8;
    private final WorkflowProblem problem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkflowException(WorkflowProblem problem) {
        super(problem.name());
        Intrinsics.checkNotNullParameter(problem, "problem");
        this.problem = problem;
    }

    public final WorkflowProblem getProblem() {
        return this.problem;
    }
}
