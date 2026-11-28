package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.task.ScreenControl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: InteractiveOperationScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$3$1$1", f = "InteractiveOperationScreen.kt", i = {}, l = {WebSocketProtocol.PAYLOAD_SHORT}, m = "invokeSuspend", n = {}, s = {})
final class InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$3$1$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $entered;
    final /* synthetic */ int $h;
    final /* synthetic */ ScreenControl $run;
    final /* synthetic */ MutableState<String> $text$delegate;
    final /* synthetic */ int $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$3$1$1(ScreenControl screenControl, int i, int i2, String str, MutableState<String> mutableState, Continuation<? super InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$3$1$1> continuation) {
        super(1, continuation);
        this.$run = screenControl;
        this.$w = i;
        this.$h = i2;
        this.$entered = str;
        this.$text$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$3$1$1(this.$run, this.$w, this.$h, this.$entered, this.$text$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$3$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$run.screenText(this.$w, this.$h, this.$entered, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MutableState<String> mutableState = this.$text$delegate;
        if (((Boolean) obj).booleanValue()) {
            InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$6(mutableState, "");
        }
        return obj;
    }
}
