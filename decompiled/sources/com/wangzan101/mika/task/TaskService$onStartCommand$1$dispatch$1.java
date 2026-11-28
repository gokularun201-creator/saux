package com.wangzan101.mika.task;

import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.workflow.WorkflowDispatch;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/workflow/WorkflowDispatch;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskService$onStartCommand$1$dispatch$1", f = "TaskService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TaskService$onStartCommand$1$dispatch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkflowDispatch>, Object> {
    final /* synthetic */ String $attemptId;
    final /* synthetic */ WorkflowRuntime $workflows;
    int label;
    final /* synthetic */ TaskService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskService$onStartCommand$1$dispatch$1(WorkflowRuntime workflowRuntime, String str, TaskService taskService, Continuation<? super TaskService$onStartCommand$1$dispatch$1> continuation) {
        super(2, continuation);
        this.$workflows = workflowRuntime;
        this.$attemptId = str;
        this.this$0 = taskService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskService$onStartCommand$1$dispatch$1(this.$workflows, this.$attemptId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkflowDispatch> continuation) {
        return ((TaskService$onStartCommand$1$dispatch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WorkflowDispatch workflowDispatchClaim = this.$workflows.getStore().claim(this.$attemptId);
        if (workflowDispatchClaim == null) {
            return null;
        }
        ConversationStore.INSTANCE.shared(this.this$0).setTitle(workflowDispatchClaim.getConversationId(), workflowDispatchClaim.getStep().getTitle());
        return workflowDispatchClaim;
    }
}
