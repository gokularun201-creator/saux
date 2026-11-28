package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.core.view.MotionEventCompat;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: KeyboardDismiss.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.components.KeyboardDismissKt$KeyboardDismissArea$2$1", f = "KeyboardDismiss.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
final class KeyboardDismissKt$KeyboardDismissArea$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FocusManager $focus;
    final /* synthetic */ KeyboardKeeper $keeper;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KeyboardDismissKt$KeyboardDismissArea$2$1(KeyboardKeeper keyboardKeeper, FocusManager focusManager, Continuation<? super KeyboardDismissKt$KeyboardDismissArea$2$1> continuation) {
        super(2, continuation);
        this.$keeper = keyboardKeeper;
        this.$focus = focusManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KeyboardDismissKt$KeyboardDismissArea$2$1 keyboardDismissKt$KeyboardDismissArea$2$1 = new KeyboardDismissKt$KeyboardDismissArea$2$1(this.$keeper, this.$focus, continuation);
        keyboardDismissKt$KeyboardDismissArea$2$1.L$0 = obj;
        return keyboardDismissKt$KeyboardDismissArea$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((KeyboardDismissKt$KeyboardDismissArea$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.components.KeyboardDismissKt$KeyboardDismissArea$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: KeyboardDismiss.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.components.KeyboardDismissKt$KeyboardDismissArea$2$1$1", f = "KeyboardDismiss.kt", i = {0, 1, 1}, l = {44, 49}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FocusManager $focus;
        final /* synthetic */ KeyboardKeeper $keeper;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(KeyboardKeeper keyboardKeeper, FocusManager focusManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$keeper = keyboardKeeper;
            this.$focus = focusManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keeper, this.$focus, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x008e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:51:0x00b7 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008c -> B:32:0x008f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            AwaitPointerEventScope awaitPointerEventScope2;
            PointerInputChange pointerInputChange;
            Iterator<T> it;
            Object next;
            PointerInputChange pointerInputChange2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                this.L$0 = awaitPointerEventScope;
                this.label = 1;
                obj = TapGestureDetectorKt.awaitFirstDown(awaitPointerEventScope, false, PointerEventPass.Initial, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pointerInputChange = (PointerInputChange) this.L$1;
                    awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                it = ((PointerEvent) obj).getChanges().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!PointerId.m5031equalsimpl0(((PointerInputChange) next).getId(), pointerInputChange.getId()));
                pointerInputChange2 = (PointerInputChange) next;
                if (pointerInputChange2 != null) {
                    if (!pointerInputChange2.getPressed() && Offset.m3599getDistanceimpl(Offset.m3605minusMKHz9U(pointerInputChange2.getPosition(), pointerInputChange.getPosition())) <= awaitPointerEventScope2.getViewConfiguration().getTouchSlop()) {
                        this.L$0 = awaitPointerEventScope2;
                        this.L$1 = pointerInputChange;
                        this.label = 2;
                        obj = awaitPointerEventScope2.awaitPointerEvent(PointerEventPass.Initial, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        it = ((PointerEvent) obj).getChanges().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!PointerId.m5031equalsimpl0(((PointerInputChange) next).getId(), pointerInputChange.getId()));
                        pointerInputChange2 = (PointerInputChange) next;
                        if (pointerInputChange2 != null) {
                            if (!pointerInputChange2.getPressed()) {
                            }
                            FocusManager.clearFocus$default(this.$focus, false, 1, null);
                        }
                    } else {
                        FocusManager.clearFocus$default(this.$focus, false, 1, null);
                    }
                }
                return Unit.INSTANCE;
            }
            PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
            if (this.$keeper.getFocused().isEmpty()) {
                return Unit.INSTANCE;
            }
            LayoutCoordinates area = this.$keeper.getArea();
            if (area != null) {
                if (!area.isAttached()) {
                    area = null;
                }
                if (area != null) {
                    if (this.$keeper.m9146containsk4lQ0M(area.mo5189localToRootMKHz9U(pointerInputChange3.getPosition()))) {
                        return Unit.INSTANCE;
                    }
                    awaitPointerEventScope2 = awaitPointerEventScope;
                    pointerInputChange = pointerInputChange3;
                    this.L$0 = awaitPointerEventScope2;
                    this.L$1 = pointerInputChange;
                    this.label = 2;
                    obj = awaitPointerEventScope2.awaitPointerEvent(PointerEventPass.Initial, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = ((PointerEvent) obj).getChanges().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!PointerId.m5031equalsimpl0(((PointerInputChange) next).getId(), pointerInputChange.getId()));
                    pointerInputChange2 = (PointerInputChange) next;
                    if (pointerInputChange2 != null) {
                        if (!pointerInputChange2.getPressed()) {
                        }
                        FocusManager.clearFocus$default(this.$focus, false, 1, null);
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture((PointerInputScope) this.L$0, new AnonymousClass1(this.$keeper, this.$focus, null), this) == coroutine_suspended) {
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
