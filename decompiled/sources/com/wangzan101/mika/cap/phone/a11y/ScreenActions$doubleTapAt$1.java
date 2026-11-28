package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScreenActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions", f = "ScreenActions.kt", i = {0}, l = {68, 69}, m = "doubleTapAt$app_release", n = {MainScreenWatch.KEY_AT}, s = {"L$0"})
final class ScreenActions$doubleTapAt$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenActions this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenActions$doubleTapAt$1(ScreenActions screenActions, Continuation<? super ScreenActions$doubleTapAt$1> continuation) {
        super(continuation);
        this.this$0 = screenActions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doubleTapAt$app_release(null, this);
    }
}
