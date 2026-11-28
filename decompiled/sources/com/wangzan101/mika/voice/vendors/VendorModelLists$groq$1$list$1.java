package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$groq$1", f = "VendorModelLists.kt", i = {}, l = {105}, m = "list", n = {}, s = {})
final class VendorModelLists$groq$1$list$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorModelLists.C18431 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorModelLists$groq$1$list$1(VendorModelLists.C18431 c18431, Continuation<? super VendorModelLists$groq$1$list$1> continuation) {
        super(continuation);
        this.this$0 = c18431;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.list(null, null, null, this);
    }
}
