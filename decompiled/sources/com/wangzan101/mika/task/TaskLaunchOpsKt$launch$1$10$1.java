package com.wangzan101.mika.task;

import android.content.Context;
import android.util.Log;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.DeliveryState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskLaunchOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$10$1", f = "TaskLaunchOps.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
final class TaskLaunchOpsKt$launch$1$10$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ Ref.BooleanRef $delivered;
    final /* synthetic */ Delivery.Result $delivery;
    final /* synthetic */ TaskState $end;
    final /* synthetic */ TaskRun $run;
    final /* synthetic */ TaskService $this_launch;
    final /* synthetic */ CoroutineScope $this_runCatching;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskLaunchOpsKt$launch$1$10$1(Ref.BooleanRef booleanRef, TaskService taskService, TaskRun taskRun, Delivery.Result result, TaskState taskState, CoroutineScope coroutineScope, Context context, Continuation<? super TaskLaunchOpsKt$launch$1$10$1> continuation) {
        super(1, continuation);
        this.$delivered = booleanRef;
        this.$this_launch = taskService;
        this.$run = taskRun;
        this.$delivery = result;
        this.$end = taskState;
        this.$this_runCatching = coroutineScope;
        this.$app = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TaskLaunchOpsKt$launch$1$10$1(this.$delivered, this.$this_launch, this.$run, this.$delivery, this.$end, this.$this_runCatching, this.$app, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((TaskLaunchOpsKt$launch$1$10$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        String triggerWindowKey;
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = this.$delivered;
            this.L$0 = booleanRef2;
            this.label = 1;
            Object objNotifyResult = TaskNotificationsKt.notifyResult(this.$this_launch, this.$run, this.$delivery, this);
            if (objNotifyResult == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
            obj = objNotifyResult;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        booleanRef.element = obj == DeliveryState.Delivered;
        if (this.$delivered.element && !(this.$end instanceof TaskState.Succeeded) && (triggerWindowKey = this.$run.getTriggerWindowKey()) != null) {
            Context context = this.$app;
            TaskState taskState = this.$end;
            try {
                Result.Companion companion = Result.INSTANCE;
                TriggerRuntime triggerRuntime = TriggerRuntime.INSTANCE;
                Intrinsics.checkNotNull(context);
                triggerRuntime.actionFailed(context, triggerWindowKey, (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState, null, 2, null).getSecond());
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaTask", "could not record trigger result", thM9752exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }
}
