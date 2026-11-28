package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReorderableRows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.components.ReorderableRowsKt$ReorderableRow$4$1$2$1", f = "ReorderableRows.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
final class ReorderableRowsKt$ReorderableRow$4$1$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableFloatState $handleTop$delegate;
    final /* synthetic */ String $id;
    final /* synthetic */ List<String> $ids;
    final /* synthetic */ ReorderableRowsState $state;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReorderableRowsKt$ReorderableRow$4$1$2$1(ReorderableRowsState reorderableRowsState, String str, List<String> list, MutableFloatState mutableFloatState, Continuation<? super ReorderableRowsKt$ReorderableRow$4$1$2$1> continuation) {
        super(2, continuation);
        this.$state = reorderableRowsState;
        this.$id = str;
        this.$ids = list;
        this.$handleTop$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReorderableRowsKt$ReorderableRow$4$1$2$1 reorderableRowsKt$ReorderableRow$4$1$2$1 = new ReorderableRowsKt$ReorderableRow$4$1$2$1(this.$state, this.$id, this.$ids, this.$handleTop$delegate, continuation);
        reorderableRowsKt$ReorderableRow$4$1$2$1.L$0 = obj;
        return reorderableRowsKt$ReorderableRow$4$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((ReorderableRowsKt$ReorderableRow$4$1$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final ReorderableRowsState reorderableRowsState = this.$state;
            final String str = this.$id;
            final List<String> list = this.$ids;
            final MutableFloatState mutableFloatState = this.$handleTop$delegate;
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$ReorderableRow$4$1$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReorderableRowsKt$ReorderableRow$4$1$2$1.invokeSuspend$lambda$0(reorderableRowsState, str, list, mutableFloatState, (Offset) obj2);
                }
            };
            final ReorderableRowsState reorderableRowsState2 = this.$state;
            final String str2 = this.$id;
            final List<String> list2 = this.$ids;
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$ReorderableRow$4$1$2$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReorderableRowsKt$ReorderableRow$4$1$2$1.invokeSuspend$lambda$1(reorderableRowsState2, str2, list2);
                }
            };
            final ReorderableRowsState reorderableRowsState3 = this.$state;
            final String str3 = this.$id;
            Function0 function2 = new Function0() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$ReorderableRow$4$1$2$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReorderableRowsKt$ReorderableRow$4$1$2$1.invokeSuspend$lambda$2(reorderableRowsState3, str3);
                }
            };
            final ReorderableRowsState reorderableRowsState4 = this.$state;
            final String str4 = this.$id;
            final MutableFloatState mutableFloatState2 = this.$handleTop$delegate;
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, function0, function2, new Function2() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$ReorderableRow$4$1$2$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ReorderableRowsKt$ReorderableRow$4$1$2$1.invokeSuspend$lambda$3(reorderableRowsState4, str4, mutableFloatState2, (PointerInputChange) obj2, (Offset) obj3);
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
    public static final Unit invokeSuspend$lambda$0(ReorderableRowsState reorderableRowsState, String str, List list, MutableFloatState mutableFloatState, Offset offset) {
        if (!reorderableRowsState.getSaving$app_release()) {
            reorderableRowsState.setDraggedId$app_release(str);
            reorderableRowsState.setDragDistance$app_release(0.0f);
            reorderableRowsState.setStartScroll$app_release(reorderableRowsState.getScroll().getValue());
            reorderableRowsState.setPointerY$app_release(ReorderableRowsKt.ReorderableRow$lambda$6(mutableFloatState) + Offset.m3602getYimpl(offset.getPackedValue()));
            reorderableRowsState.setPreviewOrder$app_release(list);
            reorderableRowsState.getOnStart$app_release().invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ReorderableRowsState reorderableRowsState, String str, List list) {
        if (Intrinsics.areEqual(reorderableRowsState.getDraggedId$app_release(), str)) {
            List<String> previewOrder$app_release = reorderableRowsState.getPreviewOrder$app_release();
            if (previewOrder$app_release != null) {
                list = previewOrder$app_release;
            }
            ReorderableRowsKt.ReorderableRow$save(reorderableRowsState, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(ReorderableRowsState reorderableRowsState, String str) {
        if (Intrinsics.areEqual(reorderableRowsState.getDraggedId$app_release(), str)) {
            reorderableRowsState.setDraggedId$app_release(null);
            reorderableRowsState.setPreviewOrder$app_release(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(ReorderableRowsState reorderableRowsState, String str, MutableFloatState mutableFloatState, PointerInputChange pointerInputChange, Offset offset) {
        if (Intrinsics.areEqual(reorderableRowsState.getDraggedId$app_release(), str)) {
            pointerInputChange.consume();
            reorderableRowsState.setDragDistance$app_release(reorderableRowsState.getDragDistance$app_release() + Offset.m3602getYimpl(offset.getPackedValue()));
            reorderableRowsState.setPointerY$app_release(ReorderableRowsKt.ReorderableRow$lambda$6(mutableFloatState) + Offset.m3602getYimpl(pointerInputChange.getPosition()));
            reorderableRowsState.updatePreview$app_release();
        }
        return Unit.INSTANCE;
    }
}
