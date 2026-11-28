package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorStt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorStt$xfyun$1", f = "VendorStt.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2}, l = {125, 135, 139}, m = "recognize", n = {"language", "pcm", "language", "pcm", "socket", "frame", "offset", "first", "socket", "text"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "L$0", "L$1"})
final class VendorStt$xfyun$1$recognize$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorStt.C18511 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorStt$xfyun$1$recognize$1(VendorStt.C18511 c18511, Continuation<? super VendorStt$xfyun$1$recognize$1> continuation) {
        super(continuation);
        this.this$0 = c18511;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.recognize(null, null, this);
    }
}
