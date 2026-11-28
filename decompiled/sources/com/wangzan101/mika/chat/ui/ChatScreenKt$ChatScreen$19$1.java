package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$19$1", f = "ChatScreen.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$19$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $followingTail$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MutableState<Boolean> $scrollingToBottom$delegate;
    final /* synthetic */ int $tailThresholdPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$19$1(LazyListState lazyListState, int i, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$19$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$tailThresholdPx = i;
        this.$scrollingToBottom$delegate = mutableState;
        this.$followingTail$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$19$1(this.$listState, this.$tailThresholdPx, this.$scrollingToBottom$delegate, this.$followingTail$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$19$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final LazyListState lazyListState = this.$listState;
            final int i2 = this.$tailThresholdPx;
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$19$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$19$1.invokeSuspend$lambda$0(lazyListState, i2);
                }
            });
            final MutableState<Boolean> mutableState = this.$scrollingToBottom$delegate;
            final MutableState<Boolean> mutableState2 = this.$followingTail$delegate;
            this.label = 1;
            if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$19$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Pair<Boolean, Boolean>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Pair<Boolean, Boolean> pair, Continuation<? super Unit> continuation) {
                    boolean zBooleanValue = pair.component1().booleanValue();
                    boolean zBooleanValue2 = pair.component2().booleanValue();
                    if (!ChatScreenKt.ChatScreen$lambda$152(mutableState) && (zBooleanValue || booleanRef.element)) {
                        ChatScreenKt.ChatScreen$lambda$150(mutableState2, zBooleanValue2);
                    }
                    booleanRef.element = zBooleanValue;
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invokeSuspend$lambda$0(LazyListState lazyListState, int i) {
        return TuplesKt.to(Boolean.valueOf(lazyListState.isScrollInProgress()), Boolean.valueOf(ChatScreenKt.nearTail(lazyListState, i)));
    }
}
