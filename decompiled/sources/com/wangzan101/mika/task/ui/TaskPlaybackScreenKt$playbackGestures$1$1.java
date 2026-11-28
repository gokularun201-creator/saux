package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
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
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$playbackGestures$1$1", f = "TaskPlaybackScreen.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
final class TaskPlaybackScreenKt$playbackGestures$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function0<Unit>> $drag$delegate;
    final /* synthetic */ State<Function1<Integer, Unit>> $swipe$delegate;
    final /* synthetic */ float $threshold;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TaskPlaybackScreenKt$playbackGestures$1$1(State<? extends Function0<Unit>> state, float f, State<? extends Function1<? super Integer, Unit>> state2, Continuation<? super TaskPlaybackScreenKt$playbackGestures$1$1> continuation) {
        super(2, continuation);
        this.$drag$delegate = state;
        this.$threshold = f;
        this.$swipe$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TaskPlaybackScreenKt$playbackGestures$1$1 taskPlaybackScreenKt$playbackGestures$1$1 = new TaskPlaybackScreenKt$playbackGestures$1$1(this.$drag$delegate, this.$threshold, this.$swipe$delegate, continuation);
        taskPlaybackScreenKt$playbackGestures$1$1.L$0 = obj;
        return taskPlaybackScreenKt$playbackGestures$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((TaskPlaybackScreenKt$playbackGestures$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = Offset.INSTANCE.m3617getZeroF1C5BW0();
            final State<Function0<Unit>> state = this.$drag$delegate;
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$playbackGestures$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TaskPlaybackScreenKt$playbackGestures$1$1.invokeSuspend$lambda$0(longRef, state, (Offset) obj2);
                }
            };
            final float f = this.$threshold;
            final State<Function1<Integer, Unit>> state2 = this.$swipe$delegate;
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$playbackGestures$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$playbackGestures$1$1.invokeSuspend$lambda$2(longRef, f, state2);
                }
            }, new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$playbackGestures$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$playbackGestures$1$1.invokeSuspend$lambda$3(longRef);
                }
            }, new Function2() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$playbackGestures$1$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TaskPlaybackScreenKt$playbackGestures$1$1.invokeSuspend$lambda$4(longRef, (PointerInputChange) obj2, (Offset) obj3);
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
    public static final Unit invokeSuspend$lambda$0(Ref.LongRef longRef, State state, Offset offset) {
        longRef.element = Offset.INSTANCE.m3617getZeroF1C5BW0();
        TaskPlaybackScreenKt.playbackGestures$lambda$26(state).invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(Ref.LongRef longRef, PointerInputChange pointerInputChange, Offset offset) {
        pointerInputChange.consume();
        longRef.element = Offset.m3606plusMKHz9U(longRef.element, offset.getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(Ref.LongRef longRef) {
        longRef.element = Offset.INSTANCE.m3617getZeroF1C5BW0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(Ref.LongRef longRef, float f, State state) {
        Integer numValueOf = Integer.valueOf(TaskPlaybackScreenKt.replaySwipeDirection(Offset.m3601getXimpl(longRef.element), Offset.m3602getYimpl(longRef.element), f));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            TaskPlaybackScreenKt.playbackGestures$lambda$27(state).invoke(numValueOf);
        }
        longRef.element = Offset.INSTANCE.m3617getZeroF1C5BW0();
        return Unit.INSTANCE;
    }
}
