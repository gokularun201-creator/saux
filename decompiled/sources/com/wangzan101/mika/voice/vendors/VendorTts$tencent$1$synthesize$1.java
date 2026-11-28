package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorTts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorTts$tencent$1", f = "VendorTts.kt", i = {}, l = {255}, m = "synthesize", n = {}, s = {})
final class VendorTts$tencent$1$synthesize$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorTts.C18561 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorTts$tencent$1$synthesize$1(VendorTts.C18561 c18561, Continuation<? super VendorTts$tencent$1$synthesize$1> continuation) {
        super(continuation);
        this.this$0 = c18561;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.synthesize(null, null, 0.0f, this);
    }
}
