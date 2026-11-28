package com.wangzan101.mika.chat.ui;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.IntSize;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.task.ScreenControl;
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

/* JADX INFO: compiled from: InteractiveOperationScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$1$1", f = "InteractiveOperationScreen.kt", i = {}, l = {58, 59}, m = "invokeSuspend", n = {}, s = {})
final class InteractiveOperationScreenKt$InteractiveOperationScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ManualControl.State> $control$delegate;
    final /* synthetic */ Bitmap $frame;
    final /* synthetic */ MutableState<Boolean> $resizing$delegate;
    final /* synthetic */ ScreenControl $run;
    final /* synthetic */ MutableState<IntSize> $viewport$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InteractiveOperationScreenKt$InteractiveOperationScreen$1$1(Bitmap bitmap, ScreenControl screenControl, MutableState<IntSize> mutableState, State<? extends ManualControl.State> state, MutableState<Boolean> mutableState2, Continuation<? super InteractiveOperationScreenKt$InteractiveOperationScreen$1$1> continuation) {
        super(2, continuation);
        this.$frame = bitmap;
        this.$run = screenControl;
        this.$viewport$delegate = mutableState;
        this.$control$delegate = state;
        this.$resizing$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractiveOperationScreenKt$InteractiveOperationScreen$1$1(this.$frame, this.$run, this.$viewport$delegate, this.$control$delegate, this.$resizing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InteractiveOperationScreenKt$InteractiveOperationScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ((Boolean) obj).booleanValue();
                InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$12(this.$resizing$delegate, false);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (IntSize.m6472getWidthimpl(InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$8(this.$viewport$delegate)) >= 64 && IntSize.m6471getHeightimpl(InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$8(this.$viewport$delegate)) >= 64 && this.$frame != null && InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$0(this.$control$delegate) != ManualControl.State.Closed) {
                InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$12(this.$resizing$delegate, true);
                this.label = 1;
                if (DelayKt.delay(180L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
            this.label = 2;
            obj = this.$run.resizeScreen(IntSize.m6472getWidthimpl(InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$8(this.$viewport$delegate)), IntSize.m6471getHeightimpl(InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$8(this.$viewport$delegate)), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            ((Boolean) obj).booleanValue();
            InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$12(this.$resizing$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$12(this.$resizing$delegate, false);
            throw th;
        }
    }
}
