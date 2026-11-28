package com.wangzan101.mika.chat.ui;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.task.ScreenControl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: InteractiveOperationScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$2$1$1", f = "InteractiveOperationScreen.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
final class InteractiveOperationScreenKt$InteractiveOperationScreen$2$1$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ boolean $manual;
    final /* synthetic */ ScreenControl $run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InteractiveOperationScreenKt$InteractiveOperationScreen$2$1$1(boolean z, ScreenControl screenControl, Continuation<? super InteractiveOperationScreenKt$InteractiveOperationScreen$2$1$1> continuation) {
        super(1, continuation);
        this.$manual = z;
        this.$run = screenControl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InteractiveOperationScreenKt$InteractiveOperationScreen$2$1$1(this.$manual, this.$run, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((InteractiveOperationScreenKt$InteractiveOperationScreen$2$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zBooleanValue = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$manual) {
                this.label = 1;
                if (this.$run.continueAfterScreenControl(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.label = 2;
                obj = this.$run.beginScreenControl(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        return Boxing.boxBoolean(zBooleanValue);
    }
}
