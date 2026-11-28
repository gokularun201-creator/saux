package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.web.WebHandover;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.takeover.Takeover;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunAgentStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1$showWeb$2", f = "RunAgentStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunAgentStageKt$assembleTakeover$handover$1$showWeb$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ int $key;
    final /* synthetic */ String $message;
    final /* synthetic */ String $reason;
    final /* synthetic */ TaskRun $this_assembleTakeover;
    final /* synthetic */ WebStack $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunAgentStageKt$assembleTakeover$handover$1$showWeb$2(WebStack webStack, String str, String str2, int i, TaskRun taskRun, Continuation<? super RunAgentStageKt$assembleTakeover$handover$1$showWeb$2> continuation) {
        super(2, continuation);
        this.$w = webStack;
        this.$reason = str;
        this.$message = str2;
        this.$key = i;
        this.$this_assembleTakeover = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunAgentStageKt$assembleTakeover$handover$1$showWeb$2(this.$w, this.$reason, this.$message, this.$key, this.$this_assembleTakeover, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((RunAgentStageKt$assembleTakeover$handover$1$showWeb$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WebStack webStack = this.$w;
        String str = this.$reason;
        String str2 = this.$message;
        int i = this.$key;
        Function1<WebHandover.Action, Unit> function1TaskActions = WebHandover.INSTANCE.taskActions(this.$this_assembleTakeover.getService(), this.$key, this.$this_assembleTakeover.getKey());
        final TaskRun taskRun = this.$this_assembleTakeover;
        return Boxing.boxBoolean(webStack.showForTakeover(str, str2, i, function1TaskActions, new Function0() { // from class: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1$showWeb$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunAgentStageKt$assembleTakeover$handover$1$showWeb$2.invokeSuspend$lambda$0(taskRun);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer invokeSuspend$lambda$0(TaskRun taskRun) {
        Takeover takeover = taskRun.getTakeover();
        if (takeover != null) {
            return Integer.valueOf(takeover.getWaitKey());
        }
        return null;
    }
}
