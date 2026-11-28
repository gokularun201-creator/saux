package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$checkScreen$2$quiet$1", f = "ScreenCapture.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
final class ScreenCapture$checkScreen$2$quiet$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    ScreenCapture$checkScreen$2$quiet$1(Continuation<? super ScreenCapture$checkScreen$2$quiet$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenCapture$checkScreen$2$quiet$1 screenCapture$checkScreen$2$quiet$1 = new ScreenCapture$checkScreen$2$quiet$1(continuation);
        screenCapture$checkScreen$2$quiet$1.L$0 = obj;
        return screenCapture$checkScreen$2$quiet$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((ScreenCapture$checkScreen$2$quiet$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = ((AndroidScreen.EventClock) this.L$0).awaitQuiet(500L, 1500L, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
