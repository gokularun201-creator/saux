package com.wangzan101.mika.core.model;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {}, l = {378}, m = "fetch-gIAlu-s", n = {}, s = {})
final class ModelCatalog$fetch$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ModelCatalog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelCatalog$fetch$1(ModelCatalog modelCatalog, Continuation<? super ModelCatalog$fetch$1> continuation) {
        super(continuation);
        this.this$0 = modelCatalog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7746fetchgIAlus = this.this$0.m7746fetchgIAlus(null, this);
        return objM7746fetchgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7746fetchgIAlus : Result.m9748boximpl(objM7746fetchgIAlus);
    }
}
