package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelReply;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AgentLoopFinish.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/ModelReply;", "Lcom/wangzan101/mika/core/model/ChatModel;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopFinishKt$routedOrRedirect$2$1$1", f = "AgentLoopFinish.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AgentLoopFinishKt$routedOrRedirect$2$1$1 extends SuspendLambda implements Function2<Pair<? extends ModelReply, ? extends ChatModel>, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>>, Object> {
    /* synthetic */ Object L$0;
    int label;

    AgentLoopFinishKt$routedOrRedirect$2$1$1(Continuation<? super AgentLoopFinishKt$routedOrRedirect$2$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AgentLoopFinishKt$routedOrRedirect$2$1$1 agentLoopFinishKt$routedOrRedirect$2$1$1 = new AgentLoopFinishKt$routedOrRedirect$2$1$1(continuation);
        agentLoopFinishKt$routedOrRedirect$2$1$1.L$0 = obj;
        return agentLoopFinishKt$routedOrRedirect$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends ModelReply, ? extends ChatModel> pair, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>> continuation) {
        return invoke2((Pair<ModelReply, ? extends ChatModel>) pair, (Continuation<? super Pair<ModelReply, ? extends ChatModel>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<ModelReply, ? extends ChatModel> pair, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        return ((AgentLoopFinishKt$routedOrRedirect$2$1$1) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return (Pair) this.L$0;
    }
}
