package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.run.RunInbox;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/agent/TaskState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$runLoop$end$1", f = "AgentLoop.kt", i = {}, l = {327}, m = "invokeSuspend", n = {}, s = {})
final class AgentLoop$runLoop$end$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TaskState>, Object> {
    final /* synthetic */ RunInbox $inbox;
    final /* synthetic */ List<Turn> $priorTurns;
    final /* synthetic */ String $task;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AgentLoop this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$runLoop$end$1(RunInbox runInbox, AgentLoop agentLoop, String str, List<Turn> list, Continuation<? super AgentLoop$runLoop$end$1> continuation) {
        super(2, continuation);
        this.$inbox = runInbox;
        this.this$0 = agentLoop;
        this.$task = str;
        this.$priorTurns = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AgentLoop$runLoop$end$1 agentLoop$runLoop$end$1 = new AgentLoop$runLoop$end$1(this.$inbox, this.this$0, this.$task, this.$priorTurns, continuation);
        agentLoop$runLoop$end$1.L$0 = obj;
        return agentLoop$runLoop$end$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TaskState> continuation) {
        return ((AgentLoop$runLoop$end$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineContext signal;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            RunInbox runInbox = this.$inbox;
            if (runInbox == null || (signal = runInbox.getSignal()) == null) {
                signal = EmptyCoroutineContext.INSTANCE;
            }
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, signal, null, new AgentLoop$runLoop$end$1$body$1(this.this$0, this.$task, this.$priorTurns, this.$inbox, null), 2, null);
            Deferred deferred = deferredAsync$default;
            this.this$0.setJob$core(deferred);
            if (this.this$0.getCancelRequested()) {
                Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
            }
            this.label = 1;
            obj = deferredAsync$default.await(this);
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
