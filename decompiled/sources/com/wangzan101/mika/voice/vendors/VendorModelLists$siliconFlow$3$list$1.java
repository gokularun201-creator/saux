package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$siliconFlow$3", f = "VendorModelLists.kt", i = {0, 0, 1, 1, 2}, l = {167, 167, 168}, m = "list", n = {"b", "auth", "b", "auth", "models"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
final class VendorModelLists$siliconFlow$3$list$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorModelLists.AnonymousClass3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorModelLists$siliconFlow$3$list$1(VendorModelLists.AnonymousClass3 anonymousClass3, Continuation<? super VendorModelLists$siliconFlow$3$list$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.list(null, null, null, this);
    }
}
