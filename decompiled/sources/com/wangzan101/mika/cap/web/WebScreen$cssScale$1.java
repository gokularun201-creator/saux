package com.wangzan101.mika.cap.web;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0}, l = {836, 836}, m = "cssScale$app_release", n = {"$this$cssScale"}, s = {"L$0"})
final class WebScreen$cssScale$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$cssScale$1(WebScreen webScreen, Continuation<? super WebScreen$cssScale$1> continuation) {
        super(continuation);
        this.this$0 = webScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.cssScale$app_release(null, null, this);
    }
}
