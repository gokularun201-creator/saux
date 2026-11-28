package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Density;
import com.wangzan101.mika.ui.components.ScrollToBottomKt;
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
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$22$1$1", f = "ChatScreen.kt", i = {}, l = {600}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$26$22$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Density $density;
    final /* synthetic */ MutableState<Boolean> $followingTail$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ boolean $reduceMotion;
    final /* synthetic */ MutableState<Boolean> $scrollingToBottom$delegate;
    final /* synthetic */ int $tailThresholdPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$26$22$1$1(LazyListState lazyListState, Density density, boolean z, int i, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$26$22$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$density = density;
        this.$reduceMotion = z;
        this.$tailThresholdPx = i;
        this.$scrollingToBottom$delegate = mutableState;
        this.$followingTail$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$26$22$1$1(this.$listState, this.$density, this.$reduceMotion, this.$tailThresholdPx, this.$scrollingToBottom$delegate, this.$followingTail$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$26$22$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChatScreenKt.ChatScreen$lambda$153(this.$scrollingToBottom$delegate, true);
                this.label = 1;
                if (ScrollToBottomKt.scrollListToBottom(this.$listState, this.$density, this.$reduceMotion, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ChatScreenKt.ChatScreen$lambda$150(this.$followingTail$delegate, ChatScreenKt.nearTail(this.$listState, this.$tailThresholdPx));
            ChatScreenKt.ChatScreen$lambda$153(this.$scrollingToBottom$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ChatScreenKt.ChatScreen$lambda$153(this.$scrollingToBottom$delegate, false);
            throw th;
        }
    }
}
