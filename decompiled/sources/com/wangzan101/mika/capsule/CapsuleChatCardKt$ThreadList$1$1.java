package com.wangzan101.mika.capsule;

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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CapsuleChatCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$1$1", f = "CapsuleChatCard.kt", i = {}, l = {164, 168}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleChatCardKt$ThreadList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $following$delegate;
    final /* synthetic */ MutableState<Boolean> $scrollingToBottom$delegate;
    final /* synthetic */ MutableState<Boolean> $settled$delegate;
    final /* synthetic */ LazyListState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleChatCardKt$ThreadList$1$1(LazyListState lazyListState, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super CapsuleChatCardKt$ThreadList$1$1> continuation) {
        super(2, continuation);
        this.$state = lazyListState;
        this.$following$delegate = mutableState;
        this.$settled$delegate = mutableState2;
        this.$scrollingToBottom$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleChatCardKt$ThreadList$1$1(this.$state, this.$following$delegate, this.$settled$delegate, this.$scrollingToBottom$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleChatCardKt$ThreadList$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleChatCard.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$1$1$2", f = "CapsuleChatCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
        /* synthetic */ int I$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.I$0 = ((Number) obj).intValue();
            return anonymousClass2;
        }

        public final Object invoke(int i, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.I$0 > 0);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LazyListState lazyListState = this.$state;
            this.label = 1;
            if (FlowKt.first(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(CapsuleChatCardKt$ThreadList$1$1.invokeSuspend$lambda$0(lazyListState));
                }
            }), new AnonymousClass2(null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        CapsuleChatCardKt.ThreadList$lambda$22(this.$following$delegate, !this.$state.getCanScrollForward());
        CapsuleChatCardKt.ThreadList$lambda$25(this.$settled$delegate, true);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final LazyListState lazyListState2 = this.$state;
        Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CapsuleChatCardKt$ThreadList$1$1.invokeSuspend$lambda$1(lazyListState2);
            }
        });
        final MutableState<Boolean> mutableState = this.$scrollingToBottom$delegate;
        final MutableState<Boolean> mutableState2 = this.$following$delegate;
        this.label = 2;
        if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$1$1.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((Pair<Boolean, Boolean>) obj2, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(Pair<Boolean, Boolean> pair, Continuation<? super Unit> continuation) {
                boolean zBooleanValue = pair.component1().booleanValue();
                boolean zBooleanValue2 = pair.component2().booleanValue();
                if (!CapsuleChatCardKt.ThreadList$lambda$27(mutableState) && (zBooleanValue || booleanRef.element)) {
                    CapsuleChatCardKt.ThreadList$lambda$22(mutableState2, zBooleanValue2);
                }
                booleanRef.element = zBooleanValue;
                return Unit.INSTANCE;
            }
        }, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$0(LazyListState lazyListState) {
        return lazyListState.getLayoutInfo().getTotalItemsCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invokeSuspend$lambda$1(LazyListState lazyListState) {
        return TuplesKt.to(Boolean.valueOf(lazyListState.isScrollInProgress()), Boolean.valueOf(!lazyListState.getCanScrollForward()));
    }
}
