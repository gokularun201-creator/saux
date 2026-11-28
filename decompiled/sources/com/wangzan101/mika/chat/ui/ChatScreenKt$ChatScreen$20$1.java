package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.cap.web.KeptPage;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$20$1", f = "ChatScreen.kt", i = {}, l = {333, 351, 352}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$20$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CallMarks $calls;
    final /* synthetic */ MutableState<Boolean> $followingTail$delegate;
    final /* synthetic */ ChatJump $jump;
    final /* synthetic */ MutableState<ChatJump> $jumpHighlight$delegate;
    final /* synthetic */ KeptPage $kept;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ List<String> $needs;
    final /* synthetic */ MutableState<String> $previousConversation$delegate;
    final /* synthetic */ MutableState<String> $previousScrollMarker$delegate;
    final /* synthetic */ boolean $reduceMotion;
    final /* synthetic */ int $rowCount;
    final /* synthetic */ String $scrollMarker;
    final /* synthetic */ MutableState<Job> $scrollToBottomJob$delegate;
    final /* synthetic */ Integer $setupRow;
    final /* synthetic */ State<ChatUi> $ui$delegate;
    final /* synthetic */ ChatViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$20$1(ChatJump chatJump, KeptPage keptPage, Integer num, CallMarks callMarks, List<String> list, String str, LazyListState lazyListState, ChatViewModel chatViewModel, int i, boolean z, State<ChatUi> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Job> mutableState3, MutableState<Boolean> mutableState4, MutableState<ChatJump> mutableState5, Continuation<? super ChatScreenKt$ChatScreen$20$1> continuation) {
        super(2, continuation);
        this.$jump = chatJump;
        this.$kept = keptPage;
        this.$setupRow = num;
        this.$calls = callMarks;
        this.$needs = list;
        this.$scrollMarker = str;
        this.$listState = lazyListState;
        this.$vm = chatViewModel;
        this.$rowCount = i;
        this.$reduceMotion = z;
        this.$ui$delegate = state;
        this.$previousScrollMarker$delegate = mutableState;
        this.$previousConversation$delegate = mutableState2;
        this.$scrollToBottomJob$delegate = mutableState3;
        this.$followingTail$delegate = mutableState4;
        this.$jumpHighlight$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$20$1(this.$jump, this.$kept, this.$setupRow, this.$calls, this.$needs, this.$scrollMarker, this.$listState, this.$vm, this.$rowCount, this.$reduceMotion, this.$ui$delegate, this.$previousScrollMarker$delegate, this.$previousConversation$delegate, this.$scrollToBottomJob$delegate, this.$followingTail$delegate, this.$jumpHighlight$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$20$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                this.$jumpHighlight$delegate.setValue(this.$jump);
                this.$vm.consumeJump(this.$jump);
                return Unit.INSTANCE;
            }
            if (i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$jump != null) {
            List<String> listChatItemKeys = ChatRowsKt.chatItemKeys(ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getExchanges(), this.$kept, this.$setupRow, ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getBlocked() != null, this.$calls, this.$needs);
            String strChatTargetKey = ChatRowsKt.chatTargetKey(ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getExchanges(), this.$jump.getTarget());
            int iIndexOf = strChatTargetKey != null ? listChatItemKeys.indexOf(strChatTargetKey) : -1;
            if (iIndexOf < 0) {
                this.$vm.consumeJump(this.$jump);
            } else {
                this.$previousScrollMarker$delegate.setValue(this.$scrollMarker);
                this.$previousConversation$delegate.setValue(ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getConversationId());
                Job jobChatScreen$lambda$155 = ChatScreenKt.ChatScreen$lambda$155(this.$scrollToBottomJob$delegate);
                if (jobChatScreen$lambda$155 != null) {
                    Job.DefaultImpls.cancel$default(jobChatScreen$lambda$155, (CancellationException) null, 1, (Object) null);
                }
                ChatScreenKt.ChatScreen$lambda$150(this.$followingTail$delegate, false);
                this.label = 1;
                if (LazyListState.scrollToItem$default(this.$listState, iIndexOf, 0, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$jumpHighlight$delegate.setValue(this.$jump);
                this.$vm.consumeJump(this.$jump);
                return Unit.INSTANCE;
            }
        }
        if (Intrinsics.areEqual(ChatScreenKt.ChatScreen$lambda$159(this.$previousScrollMarker$delegate), this.$scrollMarker)) {
            return Unit.INSTANCE;
        }
        boolean z = ChatScreenKt.ChatScreen$lambda$159(this.$previousScrollMarker$delegate) == null;
        boolean zAreEqual = Intrinsics.areEqual(ChatScreenKt.ChatScreen$lambda$163(this.$previousConversation$delegate), ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getConversationId());
        this.$previousScrollMarker$delegate.setValue(this.$scrollMarker);
        this.$previousConversation$delegate.setValue(ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getConversationId());
        if (!zAreEqual) {
            Job jobChatScreen$lambda$156 = ChatScreenKt.ChatScreen$lambda$155(this.$scrollToBottomJob$delegate);
            if (jobChatScreen$lambda$156 != null) {
                Job.DefaultImpls.cancel$default(jobChatScreen$lambda$156, (CancellationException) null, 1, (Object) null);
            }
            ChatScreenKt.ChatScreen$lambda$150(this.$followingTail$delegate, true);
        }
        if (!z && zAreEqual && !ChatScreenKt.ChatScreen$lambda$149(this.$followingTail$delegate)) {
            return Unit.INSTANCE;
        }
        int i2 = this.$rowCount;
        if (i2 > 0) {
            if (z || !zAreEqual || this.$reduceMotion) {
                this.label = 2;
                if (LazyListState.scrollToItem$default(this.$listState, i2 - 1, 0, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.label = 3;
                if (LazyListState.animateScrollToItem$default(this.$listState, i2 - 1, 0, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
