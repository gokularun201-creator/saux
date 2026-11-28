package com.wangzan101.mika.selfcheck;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {}, l = {640}, m = "sandbox$run", n = {}, s = {})
final class AndroidSelfCheck$sandbox$run$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    AndroidSelfCheck$sandbox$run$1(Continuation<? super AndroidSelfCheck$sandbox$run$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objSandbox$run = AndroidSelfCheck.sandbox$run(null, null, this);
        return objSandbox$run == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSandbox$run : Result.m9748boximpl(objSandbox$run);
    }
}
