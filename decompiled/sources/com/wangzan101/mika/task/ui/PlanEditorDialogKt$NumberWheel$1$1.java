package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: PlanEditorDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.PlanEditorDialogKt$NumberWheel$1$1", f = "PlanEditorDialog.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {})
final class PlanEditorDialogKt$NumberWheel$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $itemPx;
    final /* synthetic */ ScrollState $scroll;
    final /* synthetic */ State<Integer> $selected$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlanEditorDialogKt$NumberWheel$1$1(ScrollState scrollState, int i, State<Integer> state, Continuation<? super PlanEditorDialogKt$NumberWheel$1$1> continuation) {
        super(2, continuation);
        this.$scroll = scrollState;
        this.$itemPx = i;
        this.$selected$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlanEditorDialogKt$NumberWheel$1$1(this.$scroll, this.$itemPx, this.$selected$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PlanEditorDialogKt$NumberWheel$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ScrollState scrollState = this.$scroll;
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$NumberWheel$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(scrollState.isScrollInProgress());
                }
            });
            final int i2 = this.$itemPx;
            final ScrollState scrollState2 = this.$scroll;
            final State<Integer> state = this.$selected$delegate;
            this.label = 1;
            if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$NumberWheel$1$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                    int iNumberWheel$lambda$43;
                    if (z || scrollState2.getValue() == (iNumberWheel$lambda$43 = PlanEditorDialogKt.NumberWheel$lambda$43(state) * i2)) {
                        return Unit.INSTANCE;
                    }
                    Object objAnimateScrollTo$default = ScrollState.animateScrollTo$default(scrollState2, iNumberWheel$lambda$43, null, continuation, 2, null);
                    return objAnimateScrollTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateScrollTo$default : Unit.INSTANCE;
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
}
