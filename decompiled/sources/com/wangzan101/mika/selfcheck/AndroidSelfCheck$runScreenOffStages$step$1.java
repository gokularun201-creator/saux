package com.wangzan101.mika.selfcheck;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 0}, l = {244}, m = "runScreenOffStages$step", n = {"$report", "$valid", "label"}, s = {"L$0", "L$1", "I$0"})
final class AndroidSelfCheck$runScreenOffStages$step$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    AndroidSelfCheck$runScreenOffStages$step$1(Continuation<? super AndroidSelfCheck$runScreenOffStages$step$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AndroidSelfCheck.runScreenOffStages$step(null, null, null, 0, null, this);
    }
}
