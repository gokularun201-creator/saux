package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$Companion", f = "RunLearning.kt", i = {0, 0}, l = {230}, m = "launchAfter", n = {"scope", "learn"}, s = {"L$0", "L$1"})
final class RunLearning$Companion$launchAfter$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RunLearning.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunLearning$Companion$launchAfter$1(RunLearning.Companion companion, Continuation<? super RunLearning$Companion$launchAfter$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.launchAfter(null, null, null, this);
    }
}
