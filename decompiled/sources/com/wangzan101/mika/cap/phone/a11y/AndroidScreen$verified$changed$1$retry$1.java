package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$verified$changed$1$retry$1", f = "AndroidScreen.kt", i = {}, l = {558}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$verified$changed$1$retry$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> $backup;
    final /* synthetic */ Rect $beforeIme;
    final /* synthetic */ String $beforePkg;
    final /* synthetic */ AndroidScreen.EventClock $clock;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidScreen$verified$changed$1$retry$1(AndroidScreen androidScreen, String str, Rect rect, Function2<? super AndroidScreen.EventClock, ? super Continuation<? super Boolean>, ? extends Object> function2, AndroidScreen.EventClock eventClock, Continuation<? super AndroidScreen$verified$changed$1$retry$1> continuation) {
        super(1, continuation);
        this.this$0 = androidScreen;
        this.$beforePkg = str;
        this.$beforeIme = rect;
        this.$backup = function2;
        this.$clock = eventClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidScreen$verified$changed$1$retry$1(this.this$0, this.$beforePkg, this.$beforeIme, this.$backup, this.$clock, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$verified$changed$1$retry$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.getHandedOver$app_release().invoke().booleanValue() && Intrinsics.areEqual(ScreenReader.INSTANCE.topPackage(this.this$0.windows$app_release()), this.$beforePkg) && Intrinsics.areEqual(this.this$0.getTextInput().imeBounds$app_release(), this.$beforeIme)) {
                Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> function2 = this.$backup;
                AndroidScreen.EventClock eventClock = this.$clock;
                this.label = 1;
                obj = function2.invoke(eventClock, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }
}
