package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.learn.skills.DraftInput;
import com.wangzan101.mika.core.learn.skills.DraftResult;
import com.wangzan101.mika.core.learn.skills.SkillDrafter;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.verify.AnswerSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/skills/DraftResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$draft$r$1", f = "RunLearning.kt", i = {}, l = {172, 173}, m = "invokeSuspend", n = {}, s = {})
final class RunLearning$draft$r$1 extends SuspendLambda implements Function1<Continuation<? super DraftResult>, Object> {
    final /* synthetic */ RunAftermath $a;
    final /* synthetic */ SkillDrafter $d;
    final /* synthetic */ TaskState.Succeeded $done;
    final /* synthetic */ List<RunEvent> $events;
    final /* synthetic */ String $runId;
    int label;
    final /* synthetic */ RunLearning this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RunLearning$draft$r$1(RunLearning runLearning, SkillDrafter skillDrafter, String str, RunAftermath runAftermath, TaskState.Succeeded succeeded, List<? extends RunEvent> list, Continuation<? super RunLearning$draft$r$1> continuation) {
        super(1, continuation);
        this.this$0 = runLearning;
        this.$d = skillDrafter;
        this.$runId = str;
        this.$a = runAftermath;
        this.$done = succeeded;
        this.$events = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunLearning$draft$r$1(this.this$0, this.$d, this.$runId, this.$a, this.$done, this.$events, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super DraftResult> continuation) {
        return ((RunLearning$draft$r$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        ResultKt.throwOnFailure(obj);
        Function1 function1 = this.this$0.yieldToForeground;
        this.label = 1;
        if (function1.invoke(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        SkillDrafter skillDrafter = this.$d;
        String str = this.$runId;
        String goal = this.$a.getGoal();
        TaskState.Succeeded succeeded = this.$done;
        String answer = succeeded != null ? succeeded.getAnswer() : null;
        if (answer == null) {
            answer = "";
        }
        String str2 = answer;
        TaskState.Succeeded succeeded2 = this.$done;
        List<AnswerSource> sources = succeeded2 != null ? succeeded2.getSources() : null;
        List<AnswerSource> listEmptyList = sources == null ? CollectionsKt.emptyList() : sources;
        this.label = 2;
        obj = skillDrafter.draft(new DraftInput(str, goal, str2, listEmptyList, this.$events, this.$a.getToolNames(), this.$a.getTools()), this.this$0.skills, this.this$0.catalog, this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
