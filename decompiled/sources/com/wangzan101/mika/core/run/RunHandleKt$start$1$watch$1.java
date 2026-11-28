package com.wangzan101.mika.core.run;

import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.TaskState;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RunHandle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.run.RunHandleKt$start$1$watch$1", f = "RunHandle.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
final class RunHandleKt$start$1$watch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableStateFlow<RunPhase> $phase;
    final /* synthetic */ AgentLoop $this_start;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunHandleKt$start$1$watch$1(AgentLoop agentLoop, MutableStateFlow<RunPhase> mutableStateFlow, Continuation<? super RunHandleKt$start$1$watch$1> continuation) {
        super(2, continuation);
        this.$this_start = agentLoop;
        this.$phase = mutableStateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunHandleKt$start$1$watch$1(this.$this_start, this.$phase, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RunHandleKt$start$1$watch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<TaskState> state = this.$this_start.getState();
            final MutableStateFlow<RunPhase> mutableStateFlow = this.$phase;
            final AgentLoop agentLoop = this.$this_start;
            this.label = 1;
            if (state.collect(new FlowCollector() { // from class: com.wangzan101.mika.core.run.RunHandleKt$start$1$watch$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((TaskState) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(TaskState taskState, Continuation<? super Unit> continuation) {
                    RunPhase.WaitingUser waitingUser;
                    MutableStateFlow<RunPhase> mutableStateFlow2 = mutableStateFlow;
                    if (Intrinsics.areEqual(taskState, TaskState.Idle.INSTANCE)) {
                        waitingUser = RunPhase.Preparing.INSTANCE;
                    } else if (taskState instanceof TaskState.Running) {
                        waitingUser = RunPhase.Running.INSTANCE;
                    } else if ((taskState instanceof TaskState.WaitingInput) || (taskState instanceof TaskState.WaitingConfirmation) || (taskState instanceof TaskState.WaitingTakeover)) {
                        Delivery.Ask activeAsk = agentLoop.getActiveAsk();
                        waitingUser = new RunPhase.WaitingUser(activeAsk != null ? activeAsk.getAskId() : null);
                    } else if (taskState instanceof TaskState.Held) {
                        waitingUser = new RunPhase.Paused(((TaskState.Held) taskState).getReason().getCode());
                    } else {
                        if (!(taskState instanceof TaskState.Succeeded) && !(taskState instanceof TaskState.Failed) && !Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        waitingUser = RunPhase.Finishing.INSTANCE;
                    }
                    mutableStateFlow2.setValue(waitingUser);
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
