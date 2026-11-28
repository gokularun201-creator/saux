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
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput$typeField$2", f = "TextInput.kt", i = {0}, l = {64, 64}, m = "invokeSuspend", n = {"clock"}, s = {"L$0"})
final class TextInput$typeField$2 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref.ObjectRef<AccessibilityNodeInfo> $field;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$typeField$2(TextInput textInput, Ref.ObjectRef<AccessibilityNodeInfo> objectRef, Continuation<? super TextInput$typeField$2> continuation) {
        super(2, continuation);
        this.this$0 = textInput;
        this.$field = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TextInput$typeField$2 textInput$typeField$2 = new TextInput$typeField$2(this.this$0, this.$field, continuation);
        textInput$typeField$2.L$0 = obj;
        return textInput$typeField$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((TextInput$typeField$2) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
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
        obj = this.this$0.screen.click$app_release(this.$field.element, this);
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
