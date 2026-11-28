package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TaskCenterState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "display", "", "web", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskCenterStateKt$screenConversations$1$1$1", f = "TaskCenterState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TaskCenterStateKt$screenConversations$1$1$1 extends SuspendLambda implements Function3<Integer, Boolean, Continuation<? super String>, Object> {
    final /* synthetic */ TaskRun $run;
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterStateKt$screenConversations$1$1$1(TaskRun taskRun, Continuation<? super TaskCenterStateKt$screenConversations$1$1$1> continuation) {
        super(3, continuation);
        this.$run = taskRun;
    }

    public final Object invoke(int i, boolean z, Continuation<? super String> continuation) {
        TaskCenterStateKt$screenConversations$1$1$1 taskCenterStateKt$screenConversations$1$1$1 = new TaskCenterStateKt$screenConversations$1$1$1(this.$run, continuation);
        taskCenterStateKt$screenConversations$1$1$1.I$0 = i;
        taskCenterStateKt$screenConversations$1$1$1.Z$0 = z;
        return taskCenterStateKt$screenConversations$1$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Boolean bool, Continuation<? super String> continuation) {
        return invoke(num.intValue(), bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = this.I$0;
        boolean z = this.Z$0;
        String conversationId = this.$run.getConversationId();
        if (i >= 0 || z) {
            return conversationId;
        }
        return null;
    }
}
