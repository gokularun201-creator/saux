package com.wangzan101.mika.proactive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime", f = "ProactiveRuntime.kt", i = {}, l = {386}, m = "learnRaw$app_release", n = {}, s = {})
final class ProactiveRuntime$learnRaw$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProactiveRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveRuntime$learnRaw$1(ProactiveRuntime proactiveRuntime, Continuation<? super ProactiveRuntime$learnRaw$1> continuation) {
        super(continuation);
        this.this$0 = proactiveRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.learnRaw$app_release(null, this);
    }
}
