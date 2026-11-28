package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ScreenActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapRef$2$touchFallback$1", f = "ScreenActions.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
final class ScreenActions$tapRef$2$touchFallback$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Rect $rect;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenActions this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenActions$tapRef$2$touchFallback$1(ScreenActions screenActions, Rect rect, Continuation<? super ScreenActions$tapRef$2$touchFallback$1> continuation) {
        super(2, continuation);
        this.this$0 = screenActions;
        this.$rect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenActions$tapRef$2$touchFallback$1 screenActions$tapRef$2$touchFallback$1 = new ScreenActions$tapRef$2$touchFallback$1(this.this$0, this.$rect, continuation);
        screenActions$tapRef$2$touchFallback$1.L$0 = obj;
        return screenActions$tapRef$2$touchFallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((ScreenActions$tapRef$2$touchFallback$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ((AndroidScreen.EventClock) this.L$0).mark();
            this.label = 1;
            obj = this.this$0.screen.touch$app_release(this.this$0.screen.getPacing().within(this.$rect.left, this.$rect.top, this.$rect.right, this.$rect.bottom), this);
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
