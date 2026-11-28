package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorTts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorTts$xfyun$1", f = "VendorTts.kt", i = {0, 0, 0, 1, 1}, l = {278, 282}, m = "synthesize", n = {"text", "voice", "speed", "socket", "out"}, s = {"L$0", "L$1", "F$0", "L$0", "L$1"})
final class VendorTts$xfyun$1$synthesize$1 extends ContinuationImpl {
    float F$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorTts.C18581 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorTts$xfyun$1$synthesize$1(VendorTts.C18581 c18581, Continuation<? super VendorTts$xfyun$1$synthesize$1> continuation) {
        super(continuation);
        this.this$0 = c18581;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.synthesize(null, null, 0.0f, this);
    }
}
