package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TaskService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class TaskService$center$2$1 extends FunctionReferenceImpl implements Function0<ParallelLimit> {
    TaskService$center$2$1(Object obj) {
        super(0, obj, TaskQueueOpsKt.class, "limit", "limit(Lcom/wangzan101/mika/task/TaskService;)Lcom/wangzan101/mika/task/ParallelLimit;", 1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ParallelLimit invoke() {
        return TaskQueueOpsKt.limit((TaskService) this.receiver);
    }
}
