package com.wangzan101.mika.capsule;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: CapsuleChatCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$3$1", f = "CapsuleChatCard.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleChatCardKt$ThreadList$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $following$delegate;
    final /* synthetic */ LazyListState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleChatCardKt$ThreadList$3$1(LazyListState lazyListState, MutableState<Boolean> mutableState, Continuation<? super CapsuleChatCardKt$ThreadList$3$1> continuation) {
        super(2, continuation);
        this.$state = lazyListState;
        this.$following$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleChatCardKt$ThreadList$3$1(this.$state, this.$following$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleChatCardKt$ThreadList$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LazyListState lazyListState = this.$state;
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$3$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CapsuleChatCardKt$ThreadList$3$1.invokeSuspend$lambda$1(lazyListState);
                }
            });
            final LazyListState lazyListState2 = this.$state;
            final MutableState<Boolean> mutableState = this.$following$delegate;
            this.label = 1;
            if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$3$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Pair<Integer, Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Pair<Integer, Integer> pair, Continuation<? super Unit> continuation) {
                    int iIntValue = pair.component1().intValue();
                    if (!CapsuleChatCardKt.ThreadList$lambda$21(mutableState) || lazyListState2.isScrollInProgress() || iIntValue <= 0) {
                        return Unit.INSTANCE;
                    }
                    Object objScrollToItem = lazyListState2.scrollToItem(iIntValue - 1, 1000000, continuation);
                    return objScrollToItem == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScrollToItem : Unit.INSTANCE;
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
    public static final Pair invokeSuspend$lambda$1(LazyListState lazyListState) {
        LazyListLayoutInfo layoutInfo = lazyListState.getLayoutInfo();
        Integer numValueOf = Integer.valueOf(layoutInfo.getTotalItemsCount());
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull((List) layoutInfo.getVisibleItemsInfo());
        Integer numValueOf2 = null;
        if (lazyListItemInfo != null) {
            if (lazyListItemInfo.getIndex() != layoutInfo.getTotalItemsCount() - 1) {
                lazyListItemInfo = null;
            }
            if (lazyListItemInfo != null) {
                numValueOf2 = Integer.valueOf(lazyListItemInfo.getSize());
            }
        }
        return TuplesKt.to(numValueOf, numValueOf2);
    }
}
