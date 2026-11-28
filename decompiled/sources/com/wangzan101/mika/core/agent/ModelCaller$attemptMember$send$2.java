package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.ToolSpec;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ModelReply;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.ModelCaller$attemptMember$send$2", f = "ModelCaller.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
final class ModelCaller$attemptMember$send$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ModelReply>, Object> {
    final /* synthetic */ Function1<String, Unit> $onText;
    final /* synthetic */ Compressed $sent;
    final /* synthetic */ List<ToolSpec> $specs;
    final /* synthetic */ ChatModel $using;
    int label;
    final /* synthetic */ ModelCaller this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ModelCaller$attemptMember$send$2(ModelCaller modelCaller, Function1<? super String, Unit> function1, ChatModel chatModel, Compressed compressed, List<ToolSpec> list, Continuation<? super ModelCaller$attemptMember$send$2> continuation) {
        super(2, continuation);
        this.this$0 = modelCaller;
        this.$onText = function1;
        this.$using = chatModel;
        this.$sent = compressed;
        this.$specs = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelCaller$attemptMember$send$2(this.this$0, this.$onText, this.$using, this.$sent, this.$specs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ModelReply> continuation) {
        return ((ModelCaller$attemptMember$send$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = ModelCaller.attemptMember$invokeModel(this.this$0, this.$onText, this.$using, this.$sent, this.$specs, this);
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
