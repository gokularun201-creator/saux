package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScreenSpill.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenSpill", f = "ScreenSpill.kt", i = {1, 1}, l = {328, 332}, m = "needsUser$app_release", n = {"pkg", "deadline"}, s = {"L$0", "J$0"})
final class ScreenSpill$needsUser$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenSpill this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenSpill$needsUser$1(ScreenSpill screenSpill, Continuation<? super ScreenSpill$needsUser$1> continuation) {
        super(continuation);
        this.this$0 = screenSpill;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.needsUser$app_release(null, this);
    }
}
