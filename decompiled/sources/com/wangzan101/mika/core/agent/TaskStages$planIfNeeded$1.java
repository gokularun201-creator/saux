package com.wangzan101.mika.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TaskStages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.TaskStages", f = "TaskStages.kt", i = {}, l = {53}, m = "planIfNeeded$core", n = {}, s = {})
final class TaskStages$planIfNeeded$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskStages this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskStages$planIfNeeded$1(TaskStages taskStages, Continuation<? super TaskStages$planIfNeeded$1> continuation) {
        super(continuation);
        this.this$0 = taskStages;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.planIfNeeded$core(null, null, this);
    }
}
