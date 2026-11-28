package com.wangzan101.mika.core.cap.web;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.web.WebCapability$WebScreen", f = "WebCapability.kt", i = {1, 1, 2, 2, 3}, l = {WebSocketProtocol.PAYLOAD_SHORT, 128, 129, 130, 130}, m = "scroll", n = {"ref", "snapshotId", "ref", "snapshotId", "mark"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
final class WebCapability$WebScreen$scroll$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebCapability.WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebCapability$WebScreen$scroll$1(WebCapability.WebScreen webScreen, Continuation<? super WebCapability$WebScreen$scroll$1> continuation) {
        super(continuation);
        this.this$0 = webScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.scroll(null, null, false, this);
    }
}
