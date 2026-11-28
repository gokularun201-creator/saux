package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {667}, m = "ok$app_release", n = {"changed", "relocatedTo", "verification", "hint", "spill", "inProfile", "secret"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
final class AndroidScreen$ok$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$ok$1(AndroidScreen androidScreen, Continuation<? super AndroidScreen$ok$1> continuation) {
        super(continuation);
        this.this$0 = androidScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ok$app_release(null, null, null, null, false, null, null, this);
    }
}
