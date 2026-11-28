package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.capsule.CapsuleRun;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.TaskRun;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: BrowserPageAsk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/task/TaskRun;", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "s", "Lcom/wangzan101/mika/core/agent/TaskState;", "st", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "acts", "", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "steers", "Lcom/wangzan101/mika/task/SteerNote;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$watch$3$1", f = "BrowserPageAsk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PageChat$watch$3$1 extends SuspendLambda implements Function5<TaskState, Takeover.Stage, List<? extends RunEvent.Activity>, List<? extends SteerNote>, Continuation<? super Pair<? extends TaskRun, ? extends CapsuleRun>>, Object> {
    final /* synthetic */ TaskRun $r;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;
    final /* synthetic */ PageChat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageChat$watch$3$1(TaskRun taskRun, PageChat pageChat, Continuation<? super PageChat$watch$3$1> continuation) {
        super(5, continuation);
        this.$r = taskRun;
        this.this$0 = pageChat;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(TaskState taskState, Takeover.Stage stage, List<RunEvent.Activity> list, List<SteerNote> list2, Continuation<? super Pair<TaskRun, CapsuleRun>> continuation) {
        PageChat$watch$3$1 pageChat$watch$3$1 = new PageChat$watch$3$1(this.$r, this.this$0, continuation);
        pageChat$watch$3$1.L$0 = taskState;
        pageChat$watch$3$1.L$1 = stage;
        pageChat$watch$3$1.L$2 = list;
        pageChat$watch$3$1.L$3 = list2;
        return pageChat$watch$3$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(TaskState taskState, Takeover.Stage stage, List<? extends RunEvent.Activity> list, List<? extends SteerNote> list2, Continuation<? super Pair<? extends TaskRun, ? extends CapsuleRun>> continuation) {
        return invoke2(taskState, stage, (List<RunEvent.Activity>) list, (List<SteerNote>) list2, (Continuation<? super Pair<TaskRun, CapsuleRun>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TaskState taskState = (TaskState) this.L$0;
            Takeover.Stage stage = (Takeover.Stage) this.L$1;
            List list = (List) this.L$2;
            return TuplesKt.to(this.$r, new CapsuleRun(this.$r.getKey(), this.$r.getConversationId(), taskState, stage, this.$r.getGoal(), this.this$0.exchangeOf(this.$r, taskState, list), 0, 0, this.$r.getRunId().getValue(), true, (List) this.L$3, 192, null));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
