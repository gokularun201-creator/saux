package com.wangzan101.mika.task;

import android.app.Application;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.agent.JudgedOutcome;
import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskLaunchOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$3$1", f = "TaskLaunchOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TaskLaunchOpsKt$launch$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $attempt;
    final /* synthetic */ TaskState $end;
    final /* synthetic */ TaskService $this_launch;
    final /* synthetic */ JudgedOutcome $workflowJudged;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskLaunchOpsKt$launch$1$3$1(TaskService taskService, String str, TaskState taskState, JudgedOutcome judgedOutcome, Continuation<? super TaskLaunchOpsKt$launch$1$3$1> continuation) {
        super(2, continuation);
        this.$this_launch = taskService;
        this.$attempt = str;
        this.$end = taskState;
        this.$workflowJudged = judgedOutcome;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskLaunchOpsKt$launch$1$3$1(this.$this_launch, this.$attempt, this.$end, this.$workflowJudged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskLaunchOpsKt$launch$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String reason;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Application application = this.$this_launch.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        WorkflowRuntime workflows = ((MikaApp) application).getWorkflows();
        String str = this.$attempt;
        if (this.$end instanceof TaskState.Succeeded) {
            JudgedOutcome judgedOutcome = this.$workflowJudged;
            if ((judgedOutcome != null ? judgedOutcome.getOutcome() : null) == RunOutcome.Done) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        TaskState taskState = this.$end;
        TaskState.Succeeded succeeded = taskState instanceof TaskState.Succeeded ? (TaskState.Succeeded) taskState : null;
        String answer = succeeded != null ? succeeded.getAnswer() : null;
        String str2 = "";
        if (answer == null) {
            answer = "";
        }
        TaskState taskState2 = this.$end;
        TaskState.Failed failed = taskState2 instanceof TaskState.Failed ? (TaskState.Failed) taskState2 : null;
        if (failed == null || (reason = failed.getReason()) == null) {
            JudgedOutcome judgedOutcome2 = this.$workflowJudged;
            String reason2 = judgedOutcome2 != null ? judgedOutcome2.getReason() : null;
            if (reason2 != null) {
                str2 = reason2;
            }
        } else {
            str2 = reason;
        }
        workflows.complete(str, z, answer, str2);
        return Unit.INSTANCE;
    }
}
