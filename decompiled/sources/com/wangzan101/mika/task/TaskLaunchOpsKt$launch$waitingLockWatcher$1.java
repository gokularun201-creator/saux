package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.pocket.LockTriggerPolicy;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.theme.MikaMotion;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: TaskLaunchOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$waitingLockWatcher$1", f = "TaskLaunchOps.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
final class TaskLaunchOpsKt$launch$waitingLockWatcher$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TaskRun $run;
    final /* synthetic */ TaskService $this_launch;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskLaunchOpsKt$launch$waitingLockWatcher$1(TaskRun taskRun, TaskService taskService, Continuation<? super TaskLaunchOpsKt$launch$waitingLockWatcher$1> continuation) {
        super(2, continuation);
        this.$run = taskRun;
        this.$this_launch = taskService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskLaunchOpsKt$launch$waitingLockWatcher$1(this.$run, this.$this_launch, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskLaunchOpsKt$launch$waitingLockWatcher$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskLaunchOpsKt$launch$waitingLockWatcher$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskLaunchOps.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$waitingLockWatcher$1$1", f = "TaskLaunchOps.kt", i = {}, l = {MikaMotion.PAGE_MS, 225}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<TaskState, Continuation<? super Unit>, Object> {
        final /* synthetic */ TaskRun $run;
        final /* synthetic */ TaskService $this_launch;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TaskService taskService, TaskRun taskRun, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_launch = taskService;
            this.$run = taskRun;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_launch, this.$run, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TaskState taskState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(taskState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TaskState taskState = (TaskState) this.L$0;
                if (LockTriggerPolicy.INSTANCE.isWaiting(taskState)) {
                    PocketGuardManager pocketGuard$app_release = this.$this_launch.getPocketGuard$app_release();
                    final TaskRun taskRun = this.$run;
                    final TaskService taskService = this.$this_launch;
                    this.label = 1;
                    if (pocketGuard$app_release.lockWhileWaitingIfCovered(new Function0() { // from class: com.wangzan101.mika.task.TaskLaunchOpsKt$launch$waitingLockWatcher$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(TaskLaunchOpsKt$launch$waitingLockWatcher$1.AnonymousClass1.invokeSuspend$lambda$1(taskRun, taskService));
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (taskState instanceof TaskState.Running) {
                    this.label = 2;
                    if (this.$this_launch.getPocketGuard$app_release().onTaskResumed(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:19:0x0059 A[RETURN, SYNTHETIC] */
        public static final boolean invokeSuspend$lambda$1(TaskRun taskRun, TaskService taskService) {
            if (LockTriggerPolicy.INSTANCE.isWaiting(taskRun.getState().getValue()) && taskService.getCenter$app_release().running().contains(taskRun)) {
                List<TaskRun> listRunning = taskService.getCenter$app_release().running();
                if ((listRunning instanceof Collection) && listRunning.isEmpty()) {
                    if (taskService.getCenter$app_release().queued().isEmpty()) {
                        return true;
                    }
                } else {
                    Iterator<T> it = listRunning.iterator();
                    while (it.hasNext()) {
                        if (((TaskRun) it.next()) != taskRun) {
                        }
                    }
                    if (taskService.getCenter$app_release().queued().isEmpty()) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (FlowKt.collectLatest(this.$run.getState(), new AnonymousClass1(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
