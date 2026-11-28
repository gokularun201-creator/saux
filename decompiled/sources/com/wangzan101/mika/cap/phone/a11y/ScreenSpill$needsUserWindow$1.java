package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScreenSpill.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenSpill", f = "ScreenSpill.kt", i = {0, 0, 1, 1}, l = {175, 179}, m = "needsUserWindow$app_release", n = {"pkg", "metrics", "pkg", "metrics"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class ScreenSpill$needsUserWindow$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenSpill this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenSpill$needsUserWindow$1(ScreenSpill screenSpill, Continuation<? super ScreenSpill$needsUserWindow$1> continuation) {
        super(continuation);
        this.this$0 = screenSpill;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.needsUserWindow$app_release(null, null, this);
    }
}
