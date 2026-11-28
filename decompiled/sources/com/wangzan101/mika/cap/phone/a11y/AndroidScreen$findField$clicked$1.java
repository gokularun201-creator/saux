package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$findField$clicked$1", f = "AndroidScreen.kt", i = {0}, l = {748, 748}, m = "invokeSuspend", n = {"clock"}, s = {"L$0"})
final class AndroidScreen$findField$clicked$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ AccessibilityNodeInfo $node;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$findField$clicked$1(AndroidScreen androidScreen, AccessibilityNodeInfo accessibilityNodeInfo, Continuation<? super AndroidScreen$findField$clicked$1> continuation) {
        super(2, continuation);
        this.this$0 = androidScreen;
        this.$node = accessibilityNodeInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$findField$clicked$1 androidScreen$findField$clicked$1 = new AndroidScreen$findField$clicked$1(this.this$0, this.$node, continuation);
        androidScreen$findField$clicked$1.L$0 = obj;
        return androidScreen$findField$clicked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$findField$clicked$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AndroidScreen.EventClock eventClock;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                eventClock = (AndroidScreen.EventClock) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return obj2;
        }
        ResultKt.throwOnFailure(obj);
        eventClock = (AndroidScreen.EventClock) this.L$0;
        eventClock.mark();
        this.L$0 = eventClock;
        this.label = 1;
        obj = this.this$0.click$app_release(this.$node, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        AndroidScreen.EventClock eventClock2 = eventClock;
        if (!((Boolean) obj).booleanValue()) {
            return obj;
        }
        this.L$0 = obj;
        this.label = 2;
        if (eventClock2.awaitQuiet(500L, 2000L, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj2 = obj;
        return obj2;
    }
}
