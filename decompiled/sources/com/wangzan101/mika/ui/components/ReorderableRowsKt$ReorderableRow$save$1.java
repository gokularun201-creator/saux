package com.wangzan101.mika.ui.components;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ReorderableRows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.components.ReorderableRowsKt$ReorderableRow$save$1", f = "ReorderableRows.kt", i = {}, l = {137, 138}, m = "invokeSuspend", n = {}, s = {})
final class ReorderableRowsKt$ReorderableRow$save$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $orderToSave;
    final /* synthetic */ ReorderableRowsState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReorderableRowsKt$ReorderableRow$save$1(ReorderableRowsState reorderableRowsState, List<String> list, Continuation<? super ReorderableRowsKt$ReorderableRow$save$1> continuation) {
        super(2, continuation);
        this.$state = reorderableRowsState;
        this.$orderToSave = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReorderableRowsKt$ReorderableRow$save$1(this.$state, this.$orderToSave, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReorderableRowsKt$ReorderableRow$save$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(180L, this) == coroutine_suspended) {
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
            if (!((Boolean) obj).booleanValue()) {
                this.$state.setPreviewOrder$app_release(null);
            }
            this.$state.setSaving$app_release(false);
            return Unit.INSTANCE;
        }
        Function2<List<String>, Continuation<? super Boolean>, Object> onSave$app_release = this.$state.getOnSave$app_release();
        List<String> list = this.$orderToSave;
        this.label = 2;
        obj = onSave$app_release.invoke(list, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!((Boolean) obj).booleanValue()) {
            this.$state.setPreviewOrder$app_release(null);
        }
        this.$state.setSaving$app_release(false);
        return Unit.INSTANCE;
    }
}
