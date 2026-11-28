package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$22$1", f = "ChatScreen.kt", i = {}, l = {374}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$22$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $composerHeight$delegate;
    final /* synthetic */ MutableState<Boolean> $followingTail$delegate;
    final /* synthetic */ MutableIntState $lastComposerHeight$delegate;
    final /* synthetic */ LazyListState $listState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$22$1(LazyListState lazyListState, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableState<Boolean> mutableState, Continuation<? super ChatScreenKt$ChatScreen$22$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$composerHeight$delegate = mutableIntState;
        this.$lastComposerHeight$delegate = mutableIntState2;
        this.$followingTail$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$22$1(this.$listState, this.$composerHeight$delegate, this.$lastComposerHeight$delegate, this.$followingTail$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$22$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iChatScreen$lambda$133 = ChatScreenKt.ChatScreen$lambda$133(this.$composerHeight$delegate) - ChatScreenKt.ChatScreen$lambda$184(this.$lastComposerHeight$delegate);
            this.$lastComposerHeight$delegate.setIntValue(ChatScreenKt.ChatScreen$lambda$133(this.$composerHeight$delegate));
            if (iChatScreen$lambda$133 > 0 && ChatScreenKt.ChatScreen$lambda$149(this.$followingTail$delegate) && !this.$listState.isScrollInProgress()) {
                this.label = 1;
                if (ScrollExtensionsKt.scrollBy(this.$listState, iChatScreen$lambda$133, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
