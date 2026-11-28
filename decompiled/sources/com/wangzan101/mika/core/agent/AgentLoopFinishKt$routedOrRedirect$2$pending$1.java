package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.ToolSpec;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AgentLoopFinish.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/ModelReply;", "Lcom/wangzan101/mika/core/model/ChatModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopFinishKt$routedOrRedirect$2$pending$1", f = "AgentLoopFinish.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
final class AgentLoopFinishKt$routedOrRedirect$2$pending$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>>, Object> {
    final /* synthetic */ List<Message> $history;
    final /* synthetic */ Function1<String, Unit> $onText;
    final /* synthetic */ Function1<Long, Unit> $restarted;
    final /* synthetic */ List<ToolSpec> $specs;
    final /* synthetic */ int $step;
    final /* synthetic */ AgentLoop $this_routedOrRedirect;
    final /* synthetic */ StepTrack $track;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AgentLoopFinishKt$routedOrRedirect$2$pending$1(AgentLoop agentLoop, List<Message> list, List<ToolSpec> list2, StepTrack stepTrack, int i, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, Continuation<? super AgentLoopFinishKt$routedOrRedirect$2$pending$1> continuation) {
        super(2, continuation);
        this.$this_routedOrRedirect = agentLoop;
        this.$history = list;
        this.$specs = list2;
        this.$track = stepTrack;
        this.$step = i;
        this.$restarted = function1;
        this.$onText = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AgentLoopFinishKt$routedOrRedirect$2$pending$1(this.$this_routedOrRedirect, this.$history, this.$specs, this.$track, this.$step, this.$restarted, this.$onText, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<ModelReply, ? extends ChatModel>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        return ((AgentLoopFinishKt$routedOrRedirect$2$pending$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$this_routedOrRedirect.getCaller().routed(this.$history, this.$specs, this.$track, this.$step, this.$restarted, this.$onText, this);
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
