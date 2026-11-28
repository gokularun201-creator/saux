package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "e", "Landroid/view/accessibility/AccessibilityEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2$2$event$1", f = "ScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ScreenCapture$nextEvent$2$2$event$1 extends SuspendLambda implements Function2<AccessibilityEvent, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $kind;
    final /* synthetic */ String $packageName;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenCapture$nextEvent$2$2$event$1(String str, String str2, Continuation<? super ScreenCapture$nextEvent$2$2$event$1> continuation) {
        super(2, continuation);
        this.$packageName = str;
        this.$kind = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenCapture$nextEvent$2$2$event$1 screenCapture$nextEvent$2$2$event$1 = new ScreenCapture$nextEvent$2$2$event$1(this.$packageName, this.$kind, continuation);
        screenCapture$nextEvent$2$2$event$1.L$0 = obj;
        return screenCapture$nextEvent$2$2$event$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AccessibilityEvent accessibilityEvent, Continuation<? super Boolean> continuation) {
        return ((ScreenCapture$nextEvent$2$2$event$1) create(accessibilityEvent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AccessibilityEvent accessibilityEvent = (AccessibilityEvent) this.L$0;
        if (this.$packageName == null) {
            str = this.$kind;
            if (Intrinsics.areEqual(str, "window") ? !(!Intrinsics.areEqual(str, "content") || accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 16) : !(accessibilityEvent.getEventType() == 32 || accessibilityEvent.getEventType() == 4194304)) {
                z = false;
            }
        } else {
            CharSequence packageName = accessibilityEvent.getPackageName();
            if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, this.$packageName)) {
                str = this.$kind;
                z = Intrinsics.areEqual(str, "window") ? true : true;
            } else {
                z = false;
            }
        }
        return Boxing.boxBoolean(z);
    }
}
