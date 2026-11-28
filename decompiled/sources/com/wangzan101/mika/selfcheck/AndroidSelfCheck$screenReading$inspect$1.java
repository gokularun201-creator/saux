package com.wangzan101.mika.selfcheck;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0}, l = {454}, m = "screenReading$inspect", n = {"this$0"}, s = {"L$0"})
final class AndroidSelfCheck$screenReading$inspect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    AndroidSelfCheck$screenReading$inspect$1(Continuation<? super AndroidSelfCheck$screenReading$inspect$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AndroidSelfCheck.screenReading$inspect(null, null, null, null, this);
    }
}
