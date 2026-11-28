package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 1, 1, 1}, l = {875, 877}, m = "touch$app_release", n = {"x", "y", "x", "y", "press"}, s = {"I$0", "I$1", "I$0", "I$1", "J$0"})
final class AndroidScreen$touch$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$touch$1(AndroidScreen androidScreen, Continuation<? super AndroidScreen$touch$1> continuation) {
        super(continuation);
        this.this$0 = androidScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.touch$app_release(null, this);
    }
}
