package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.TaskState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskRun.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/agent/TaskState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$execute$end$1", f = "TaskRun.kt", i = {}, l = {680}, m = "invokeSuspend", n = {}, s = {})
final class TaskRun$execute$end$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TaskState>, Object> {
    final /* synthetic */ AgentLoop $agent;
    final /* synthetic */ RunPrompt $pr;
    int label;
    final /* synthetic */ TaskRun this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskRun$execute$end$1(AgentLoop agentLoop, RunPrompt runPrompt, TaskRun taskRun, Continuation<? super TaskRun$execute$end$1> continuation) {
        super(2, continuation);
        this.$agent = agentLoop;
        this.$pr = runPrompt;
        this.this$0 = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskRun$execute$end$1(this.$agent, this.$pr, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TaskState> continuation) {
        return ((TaskRun$execute$end$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$agent.run(this.$pr.getRunSpec(), this.this$0.getInbox(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
