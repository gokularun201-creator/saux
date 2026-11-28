package com.wangzan101.mika.core.cap.web.cdp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.InputTrack", f = "CdpInput.kt", i = {0, 0, 0}, l = {88}, m = "mouse$core", n = {"type", "x", "y"}, s = {"L$0", "D$0", "D$1"})
final class InputTrack$mouse$1 extends ContinuationImpl {
    double D$0;
    double D$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InputTrack this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InputTrack$mouse$1(InputTrack inputTrack, Continuation<? super InputTrack$mouse$1> continuation) {
        super(continuation);
        this.this$0 = inputTrack;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mouse$core(null, 0.0d, 0.0d, null, 0, 0, this);
    }
}
