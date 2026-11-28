package com.wangzan101.mika.capsule;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.TaskRun;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "s", "Lcom/wangzan101/mika/core/agent/TaskState;", "st", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "acts", "", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "display", "", "web", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$runs$1$2$1", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleController$runs$1$2$1 extends SuspendLambda implements Function6<TaskState, Takeover.Stage, List<? extends RunEvent.Activity>, Integer, Boolean, Continuation<? super CapsuleRun>, Object> {
    final /* synthetic */ TaskRun $r;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ CapsuleController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleController$runs$1$2$1(TaskRun taskRun, CapsuleController capsuleController, Continuation<? super CapsuleController$runs$1$2$1> continuation) {
        super(6, continuation);
        this.$r = taskRun;
        this.this$0 = capsuleController;
    }

    public final Object invoke(TaskState taskState, Takeover.Stage stage, List<RunEvent.Activity> list, int i, boolean z, Continuation<? super CapsuleRun> continuation) {
        CapsuleController$runs$1$2$1 capsuleController$runs$1$2$1 = new CapsuleController$runs$1$2$1(this.$r, this.this$0, continuation);
        capsuleController$runs$1$2$1.L$0 = taskState;
        capsuleController$runs$1$2$1.L$1 = stage;
        capsuleController$runs$1$2$1.L$2 = list;
        capsuleController$runs$1$2$1.I$0 = i;
        capsuleController$runs$1$2$1.Z$0 = z;
        return capsuleController$runs$1$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Object invoke(TaskState taskState, Takeover.Stage stage, List<? extends RunEvent.Activity> list, Integer num, Boolean bool, Continuation<? super CapsuleRun> continuation) {
        return invoke(taskState, stage, (List<RunEvent.Activity>) list, num.intValue(), bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TaskState taskState = (TaskState) this.L$0;
        return new CapsuleRun(this.$r.getKey(), this.$r.getConversationId(), taskState, (Takeover.Stage) this.L$1, this.$r.getGoal(), this.this$0.exchange$app_release(this.$r, taskState, (List) this.L$2), 0, 0, this.$r.getRunId().getValue(), this.I$0 >= 0 || this.Z$0, null, 1216, null);
    }
}
