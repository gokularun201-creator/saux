package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScreenActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions", f = "ScreenActions.kt", i = {0}, l = {141, 143}, m = "tapBackControl$app_release", n = {"clock"}, s = {"L$0"})
final class ScreenActions$tapBackControl$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenActions this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenActions$tapBackControl$1(ScreenActions screenActions, Continuation<? super ScreenActions$tapBackControl$1> continuation) {
        super(continuation);
        this.this$0 = screenActions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.tapBackControl$app_release(null, this);
    }
}
