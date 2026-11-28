package com.wangzan101.mika.capsule;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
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

/* JADX INFO: compiled from: CapsuleChatCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$2$1", f = "CapsuleChatCard.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleChatCardKt$ThreadList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $anchorKey;
    final /* synthetic */ MutableState<Boolean> $following$delegate;
    final /* synthetic */ MutableState<String> $lastAnchor$delegate;
    final /* synthetic */ MutableState<Job> $scrollToBottomJob$delegate;
    final /* synthetic */ LazyListState $state;
    final /* synthetic */ ChatThread $thread;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleChatCardKt$ThreadList$2$1(String str, LazyListState lazyListState, ChatThread chatThread, MutableState<String> mutableState, MutableState<Job> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super CapsuleChatCardKt$ThreadList$2$1> continuation) {
        super(2, continuation);
        this.$anchorKey = str;
        this.$state = lazyListState;
        this.$thread = chatThread;
        this.$lastAnchor$delegate = mutableState;
        this.$scrollToBottomJob$delegate = mutableState2;
        this.$following$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleChatCardKt$ThreadList$2$1(this.$anchorKey, this.$state, this.$thread, this.$lastAnchor$delegate, this.$scrollToBottomJob$delegate, this.$following$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleChatCardKt$ThreadList$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$anchorKey, CapsuleChatCardKt.ThreadList$lambda$37(this.$lastAnchor$delegate))) {
                return Unit.INSTANCE;
            }
            this.$lastAnchor$delegate.setValue(this.$anchorKey);
            Job jobThreadList$lambda$30 = CapsuleChatCardKt.ThreadList$lambda$30(this.$scrollToBottomJob$delegate);
            if (jobThreadList$lambda$30 != null) {
                Job.DefaultImpls.cancel$default(jobThreadList$lambda$30, (CancellationException) null, 1, (Object) null);
            }
            this.label = 1;
            if (LazyListState.scrollToItem$default(this.$state, this.$thread.getAnchor(), 0, this, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CapsuleChatCardKt.ThreadList$lambda$22(this.$following$delegate, !this.$state.getCanScrollForward());
        return Unit.INSTANCE;
    }
}
