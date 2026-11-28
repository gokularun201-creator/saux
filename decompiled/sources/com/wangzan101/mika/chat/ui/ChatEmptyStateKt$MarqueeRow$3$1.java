package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatEmptyState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatEmptyStateKt$MarqueeRow$3$1", f = "ChatEmptyState.kt", i = {0}, l = {231}, m = "invokeSuspend", n = {"last"}, s = {"L$0"})
final class ChatEmptyStateKt$MarqueeRow$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $cycle$delegate;
    final /* synthetic */ MutableFloatState $shift$delegate;
    final /* synthetic */ float $speed;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatEmptyStateKt$MarqueeRow$3$1(MutableIntState mutableIntState, float f, MutableFloatState mutableFloatState, Continuation<? super ChatEmptyStateKt$MarqueeRow$3$1> continuation) {
        super(2, continuation);
        this.$cycle$delegate = mutableIntState;
        this.$speed = f;
        this.$shift$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatEmptyStateKt$MarqueeRow$3$1(this.$cycle$delegate, this.$speed, this.$shift$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatEmptyStateKt$MarqueeRow$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref.LongRef longRef;
        final float f;
        final MutableFloatState mutableFloatState;
        final MutableIntState mutableIntState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (ChatEmptyStateKt.MarqueeRow$lambda$37(this.$cycle$delegate) == 0) {
                return Unit.INSTANCE;
            }
            longRef = new Ref.LongRef();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            f = this.$speed;
            mutableFloatState = this.$shift$delegate;
            mutableIntState = this.$cycle$delegate;
            this.L$0 = longRef;
            this.label = 1;
        } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatEmptyStateKt$MarqueeRow$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ChatEmptyStateKt$MarqueeRow$3$1.invokeSuspend$lambda$0(longRef, f, mutableFloatState, mutableIntState, ((Long) obj2).longValue());
            }
        }, this) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Ref.LongRef longRef, float f, MutableFloatState mutableFloatState, MutableIntState mutableIntState, long j) {
        if (longRef.element != 0) {
            mutableFloatState.setFloatValue((ChatEmptyStateKt.MarqueeRow$lambda$40(mutableFloatState) + ((f * (j - longRef.element)) / 1.0E9f)) % ChatEmptyStateKt.MarqueeRow$lambda$37(mutableIntState));
        }
        longRef.element = j;
        return Unit.INSTANCE;
    }
}
