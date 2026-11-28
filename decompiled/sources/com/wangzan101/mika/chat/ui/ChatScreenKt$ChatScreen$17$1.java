package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$17$1", f = "ChatScreen.kt", i = {0}, l = {264}, m = "invokeSuspend", n = {"active"}, s = {"L$0"})
final class ChatScreenKt$ChatScreen$17$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ChatJump> $jumpHighlight$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$17$1(MutableState<ChatJump> mutableState, Continuation<? super ChatScreenKt$ChatScreen$17$1> continuation) {
        super(2, continuation);
        this.$jumpHighlight$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$17$1(this.$jumpHighlight$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$17$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChatJump chatJump;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChatJump chatJumpChatScreen$lambda$140 = ChatScreenKt.ChatScreen$lambda$140(this.$jumpHighlight$delegate);
            if (chatJumpChatScreen$lambda$140 == null) {
                return Unit.INSTANCE;
            }
            this.L$0 = chatJumpChatScreen$lambda$140;
            this.label = 1;
            if (DelayKt.delay(ChatScreenStylesKt.JUMP_HIGHLIGHT_MS, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            chatJump = chatJumpChatScreen$lambda$140;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chatJump = (ChatJump) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (Intrinsics.areEqual(ChatScreenKt.ChatScreen$lambda$140(this.$jumpHighlight$delegate), chatJump)) {
            this.$jumpHighlight$delegate.setValue(null);
        }
        return Unit.INSTANCE;
    }
}
