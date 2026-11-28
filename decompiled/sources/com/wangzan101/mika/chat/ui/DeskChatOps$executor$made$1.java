package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.frontdesk.DeskToolExecutor;
import com.wangzan101.mika.core.frontdesk.DeskWords;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeskChatOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$executor$made$1", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DeskChatOps$executor$made$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeskToolExecutor>, Object> {
    final /* synthetic */ DeskWords $check;
    int label;
    final /* synthetic */ DeskChatOps this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeskChatOps$executor$made$1(DeskChatOps deskChatOps, DeskWords deskWords, Continuation<? super DeskChatOps$executor$made$1> continuation) {
        super(2, continuation);
        this.this$0 = deskChatOps;
        this.$check = deskWords;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeskChatOps$executor$made$1(this.this$0, this.$check, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeskToolExecutor> continuation) {
        return ((DeskChatOps$executor$made$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.deps.getExecutor().invoke(this.this$0.conversationId, this.$check);
    }
}
