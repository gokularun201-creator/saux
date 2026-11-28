package com.wangzan101.mika.capsule;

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

/* JADX INFO: compiled from: CapsuleChatCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$5$2$1$1", f = "CapsuleChatCard.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleChatCardKt$ThreadList$5$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Density $density;
    final /* synthetic */ MutableState<Boolean> $following$delegate;
    final /* synthetic */ boolean $reduceMotion;
    final /* synthetic */ MutableState<Boolean> $scrollingToBottom$delegate;
    final /* synthetic */ LazyListState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleChatCardKt$ThreadList$5$2$1$1(LazyListState lazyListState, Density density, boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super CapsuleChatCardKt$ThreadList$5$2$1$1> continuation) {
        super(2, continuation);
        this.$state = lazyListState;
        this.$density = density;
        this.$reduceMotion = z;
        this.$scrollingToBottom$delegate = mutableState;
        this.$following$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleChatCardKt$ThreadList$5$2$1$1(this.$state, this.$density, this.$reduceMotion, this.$scrollingToBottom$delegate, this.$following$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleChatCardKt$ThreadList$5$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CapsuleChatCardKt.ThreadList$lambda$28(this.$scrollingToBottom$delegate, true);
                this.label = 1;
                if (ScrollToBottomKt.scrollListToBottom(this.$state, this.$density, this.$reduceMotion, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CapsuleChatCardKt.ThreadList$lambda$22(this.$following$delegate, !this.$state.getCanScrollForward());
            CapsuleChatCardKt.ThreadList$lambda$28(this.$scrollingToBottom$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CapsuleChatCardKt.ThreadList$lambda$28(this.$scrollingToBottom$delegate, false);
            throw th;
        }
    }
}
