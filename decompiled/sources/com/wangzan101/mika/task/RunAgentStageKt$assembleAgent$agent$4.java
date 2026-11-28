package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.safety.gate.ScreenRecoveryRequired;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAgentStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "w", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/TaskState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$agent$4", f = "RunAgentStage.kt", i = {0}, l = {97, TaskService.REQUEST_CLOSE_KEPT}, m = "invokeSuspend", n = {"w"}, s = {"L$0"})
final class RunAgentStageKt$assembleAgent$agent$4 extends SuspendLambda implements Function2<Function1<? super TaskState, ? extends Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunAssembly $dispatcher$delegate;
    final /* synthetic */ LazyPhoneScreen $phoneScreen;
    final /* synthetic */ TaskGate $taskGate;
    final /* synthetic */ TaskRun $this_assembleAgent;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunAgentStageKt$assembleAgent$agent$4(LazyPhoneScreen lazyPhoneScreen, TaskRun taskRun, TaskGate taskGate, RunAssembly runAssembly, Continuation<? super RunAgentStageKt$assembleAgent$agent$4> continuation) {
        super(2, continuation);
        this.$phoneScreen = lazyPhoneScreen;
        this.$this_assembleAgent = taskRun;
        this.$taskGate = taskGate;
        this.$dispatcher$delegate = runAssembly;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunAgentStageKt$assembleAgent$agent$4 runAgentStageKt$assembleAgent$agent$4 = new RunAgentStageKt$assembleAgent$agent$4(this.$phoneScreen, this.$this_assembleAgent, this.$taskGate, this.$dispatcher$delegate, continuation);
        runAgentStageKt$assembleAgent$agent$4.L$0 = obj;
        return runAgentStageKt$assembleAgent$agent$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Function1<? super TaskState, ? extends Unit> function1, Continuation<? super Unit> continuation) {
        return invoke2((Function1<? super TaskState, Unit>) function1, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Function1<? super TaskState, Unit> function1, Continuation<? super Unit> continuation) {
        return ((RunAgentStageKt$assembleAgent$agent$4) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UnattendedLockException, ScreenRecoveryRequired {
        Function1<? super TaskState, Unit> function1;
        PhoneSide phone;
        AndroidScreen screen;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                function1 = (Function1) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                throw new ScreenRecoveryRequired();
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        function1 = (Function1) this.L$0;
        if (this.$phoneScreen.getAcquired()) {
            ToolDispatcher dispatcher = this.$dispatcher$delegate.getDispatcher();
            if (!Intrinsics.areEqual(dispatcher != null ? dispatcher.getSurface() : null, "web") && (phone = this.$this_assembleAgent.getPhone()) != null && (screen = phone.getScreen()) != null) {
                TaskRun taskRun = this.$this_assembleAgent;
                TaskGate taskGate = this.$taskGate;
                PhoneRuntime phoneRuntime = taskRun.getPhoneRuntime();
                this.L$0 = function1;
                this.label = 1;
                if (phoneRuntime.awaitUserPick(screen, taskGate, function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        TaskGate taskGate2 = this.$taskGate;
        final LazyPhoneScreen lazyPhoneScreen = this.$phoneScreen;
        final RunAssembly runAssembly = this.$dispatcher$delegate;
        this.L$0 = null;
        this.label = 2;
        obj = taskGate2.pass(new Function0() { // from class: com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$agent$4$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RunAgentStageKt$assembleAgent$agent$4.invokeSuspend$lambda$1(lazyPhoneScreen, runAssembly));
            }
        }, function1, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!((Boolean) obj).booleanValue()) {
            throw new ScreenRecoveryRequired();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(LazyPhoneScreen lazyPhoneScreen, RunAssembly runAssembly) {
        if (lazyPhoneScreen.getAcquired()) {
            ToolDispatcher dispatcher = runAssembly.getDispatcher();
            if (!Intrinsics.areEqual(dispatcher != null ? dispatcher.getSurface() : null, "web")) {
                return true;
            }
        }
        return false;
    }
}
