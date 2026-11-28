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
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: AgentLoopFinish.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/ModelReply;", "Lcom/wangzan101/mika/core/model/ChatModel;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopFinishKt$routedOrRedirect$2$1$2", f = "AgentLoopFinish.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
final class AgentLoopFinishKt$routedOrRedirect$2$1$2 extends SuspendLambda implements Function2<Unit, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>>, Object> {
    final /* synthetic */ Deferred<Pair<ModelReply, ChatModel>> $pending;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AgentLoopFinishKt$routedOrRedirect$2$1$2(Deferred<? extends Pair<ModelReply, ? extends ChatModel>> deferred, Continuation<? super AgentLoopFinishKt$routedOrRedirect$2$1$2> continuation) {
        super(2, continuation);
        this.$pending = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AgentLoopFinishKt$routedOrRedirect$2$1$2(this.$pending, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Unit unit, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>> continuation) {
        return invoke2(unit, (Continuation<? super Pair<ModelReply, ? extends ChatModel>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Unit unit, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        return ((AgentLoopFinishKt$routedOrRedirect$2$1$2) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        if (JobKt.cancelAndJoin(this.$pending, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return null;
    }
}
