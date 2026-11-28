package com.wangzan101.mika.personal.ui;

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

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalAgentScreen$1$1", f = "PersonalAgentScreen.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
final class PersonalAgentScreenKt$PersonalAgentScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $followLatest$delegate;
    final /* synthetic */ LazyListState $list;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalAgentScreenKt$PersonalAgentScreen$1$1(LazyListState lazyListState, MutableState<Boolean> mutableState, Continuation<? super PersonalAgentScreenKt$PersonalAgentScreen$1$1> continuation) {
        super(2, continuation);
        this.$list = lazyListState;
        this.$followLatest$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersonalAgentScreenKt$PersonalAgentScreen$1$1(this.$list, this.$followLatest$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PersonalAgentScreenKt$PersonalAgentScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LazyListState lazyListState = this.$list;
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalAgentScreen$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PersonalAgentScreenKt$PersonalAgentScreen$1$1.invokeSuspend$lambda$0(lazyListState);
                }
            });
            final MutableState<Boolean> mutableState = this.$followLatest$delegate;
            this.label = 1;
            if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalAgentScreen$1$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Pair<Boolean, ? extends LazyListLayoutInfo>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Pair<Boolean, ? extends LazyListLayoutInfo> pair, Continuation<? super Unit> continuation) {
                    boolean zBooleanValue = pair.component1().booleanValue();
                    LazyListLayoutInfo lazyListLayoutInfoComponent2 = pair.component2();
                    if (zBooleanValue) {
                        MutableState<Boolean> mutableState2 = mutableState;
                        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull((List) lazyListLayoutInfoComponent2.getVisibleItemsInfo());
                        PersonalAgentScreenKt.PersonalAgentScreen$lambda$31(mutableState2, (lazyListItemInfo != null ? lazyListItemInfo.getIndex() : 0) >= lazyListLayoutInfoComponent2.getTotalItemsCount() + (-3));
                    }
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
    public static final Pair invokeSuspend$lambda$0(LazyListState lazyListState) {
        return TuplesKt.to(Boolean.valueOf(lazyListState.isScrollInProgress()), lazyListState.getLayoutInfo());
    }
}
