package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorTts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorTts$azure$1", f = "VendorTts.kt", i = {}, l = {234}, m = "synthesize", n = {}, s = {})
final class VendorTts$azure$1$synthesize$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorTts.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorTts$azure$1$synthesize$1(VendorTts.AnonymousClass1 anonymousClass1, Continuation<? super VendorTts$azure$1$synthesize$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.synthesize(null, null, 0.0f, this);
    }
}
