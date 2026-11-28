package com.wangzan101.mika.chat;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ConversationDeleter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ConversationDeleter$delete$sharedWorkspace$1", f = "ConversationDeleter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ConversationDeleter$delete$sharedWorkspace$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $conversationId;
    int label;
    final /* synthetic */ ConversationDeleter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConversationDeleter$delete$sharedWorkspace$1(ConversationDeleter conversationDeleter, String str, Continuation<? super ConversationDeleter$delete$sharedWorkspace$1> continuation) {
        super(2, continuation);
        this.this$0 = conversationDeleter;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConversationDeleter$delete$sharedWorkspace$1(this.this$0, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ConversationDeleter$delete$sharedWorkspace$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) this.this$0.isSharedWorkspace.invoke(this.$conversationId)).booleanValue();
            this.this$0.forgetRemoteTasks.invoke(this.$conversationId);
            this.this$0.store.delete(this.$conversationId);
            return Boxing.boxBoolean(zBooleanValue);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
