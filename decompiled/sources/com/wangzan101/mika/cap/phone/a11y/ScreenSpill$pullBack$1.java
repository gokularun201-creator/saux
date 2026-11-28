package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScreenSpill.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenSpill", f = "ScreenSpill.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2}, l = {239, 240, 241}, m = "pullBack$app_release", n = {"a", "pkg", "byUser", "deadline", "a", "pkg", "byUser", "pkg", "byUser"}, s = {"L$0", "L$1", "Z$0", "J$0", "L$0", "L$1", "Z$0", "L$0", "Z$0"})
final class ScreenSpill$pullBack$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenSpill this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenSpill$pullBack$1(ScreenSpill screenSpill, Continuation<? super ScreenSpill$pullBack$1> continuation) {
        super(continuation);
        this.this$0 = screenSpill;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.pullBack$app_release(null, null, false, this);
    }
}
