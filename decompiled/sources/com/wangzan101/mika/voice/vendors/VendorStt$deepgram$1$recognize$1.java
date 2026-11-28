package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorStt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorStt$deepgram$1", f = "VendorStt.kt", i = {}, l = {58}, m = "recognize", n = {}, s = {})
final class VendorStt$deepgram$1$recognize$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorStt.C18481 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorStt$deepgram$1$recognize$1(VendorStt.C18481 c18481, Continuation<? super VendorStt$deepgram$1$recognize$1> continuation) {
        super(continuation);
        this.this$0 = c18481;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.recognize(null, null, this);
    }
}
