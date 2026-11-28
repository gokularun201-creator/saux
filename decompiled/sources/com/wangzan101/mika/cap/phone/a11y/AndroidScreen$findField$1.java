package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0}, l = {746}, m = "findField$app_release", n = {"relocatedTo", "focusedBefore"}, s = {"L$0", "L$1"})
final class AndroidScreen$findField$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$findField$1(AndroidScreen androidScreen, Continuation<? super AndroidScreen$findField$1> continuation) {
        super(continuation);
        this.this$0 = androidScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.findField$app_release(null, null, false, this);
    }
}
