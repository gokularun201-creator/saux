package com.wangzan101.mika.task;

import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleMemory$taskMemory$1", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPrepStagesKt$assembleMemory$taskMemory$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TaskMemoryStore>, Object> {
    final /* synthetic */ TaskRun $this_assembleMemory;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPrepStagesKt$assembleMemory$taskMemory$1(TaskRun taskRun, Continuation<? super RunPrepStagesKt$assembleMemory$taskMemory$1> continuation) {
        super(2, continuation);
        this.$this_assembleMemory = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunPrepStagesKt$assembleMemory$taskMemory$1(this.$this_assembleMemory, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TaskMemoryStore> continuation) {
        return ((RunPrepStagesKt$assembleMemory$taskMemory$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$this_assembleMemory.getMemoryRuntime().taskMemory();
    }
}
