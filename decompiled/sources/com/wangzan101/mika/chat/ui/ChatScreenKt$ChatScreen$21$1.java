package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$21$1", f = "ChatScreen.kt", i = {}, l = {365}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$21$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Density $density;
    final /* synthetic */ MutableState<Boolean> $followingTail$delegate;
    final /* synthetic */ Exchange $last;
    final /* synthetic */ LazyListState $listState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$21$1(Exchange exchange, LazyListState lazyListState, Density density, MutableState<Boolean> mutableState, Continuation<? super ChatScreenKt$ChatScreen$21$1> continuation) {
        super(2, continuation);
        this.$last = exchange;
        this.$listState = lazyListState;
        this.$density = density;
        this.$followingTail$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$21$1(this.$last, this.$listState, this.$density, this.$followingTail$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$21$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Exchange exchange = this.$last;
            Object obj2 = null;
            String draft = exchange != null ? exchange.getDraft() : null;
            if (draft == null || draft.length() == 0 || !ChatScreenKt.ChatScreen$lambda$149(this.$followingTail$delegate) || this.$listState.isScrollInProgress()) {
                return Unit.INSTANCE;
            }
            LazyListLayoutInfo layoutInfo = this.$listState.getLayoutInfo();
            int totalItemsCount = layoutInfo.getTotalItemsCount() - 1;
            for (Object obj3 : layoutInfo.getVisibleItemsInfo()) {
                if (((LazyListItemInfo) obj3).getIndex() == totalItemsCount) {
                    obj2 = obj3;
                    break;
                }
            }
            LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) obj2;
            if (lazyListItemInfo != null && (lazyListItemInfo.getOffset() + lazyListItemInfo.getSize()) - layoutInfo.getViewportEndOffset() <= this.$density.mo369roundToPx0680j_4(Dp.m6302constructorimpl(240))) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast((lazyListItemInfo.getSize() - (layoutInfo.getViewportEndOffset() - layoutInfo.getViewportStartOffset())) + this.$density.mo369roundToPx0680j_4(Dp.m6302constructorimpl(12)), 0);
                this.label = 1;
                if (this.$listState.scrollToItem(totalItemsCount, iCoerceAtLeast, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Unit.INSTANCE;
    }
}
