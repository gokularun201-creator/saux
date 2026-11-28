package com.wangzan101.mika.voice.vendors;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$openAi$1", f = "VendorModelLists.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "list", n = {}, s = {})
final class VendorModelLists$openAi$1$list$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorModelLists.C18451 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorModelLists$openAi$1$list$1(VendorModelLists.C18451 c18451, Continuation<? super VendorModelLists$openAi$1$list$1> continuation) {
        super(continuation);
        this.this$0 = c18451;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.list(null, null, null, this);
    }
}
