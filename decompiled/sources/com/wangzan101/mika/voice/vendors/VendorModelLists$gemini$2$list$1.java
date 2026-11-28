package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$gemini$2", f = "VendorModelLists.kt", i = {0, 0, 0, 0}, l = {133, 138}, m = "list", n = {"key", "b", "models", "page"}, s = {"L$0", "L$1", "L$2", "I$0"})
final class VendorModelLists$gemini$2$list$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorModelLists.C18412 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorModelLists$gemini$2$list$1(VendorModelLists.C18412 c18412, Continuation<? super VendorModelLists$gemini$2$list$1> continuation) {
        super(continuation);
        this.this$0 = c18412;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.list(null, null, null, this);
    }
}
