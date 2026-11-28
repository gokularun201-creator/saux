package com.wangzan101.mika.core.action;

import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.safety.guard.GuardScope;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolExecution;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ActionExecutor$ran$sub$1 implements SubActions {
    final /* synthetic */ Origin.Script $script;
    final /* synthetic */ List<GuardVerdict> $subVerdicts;
    final /* synthetic */ GuardScope $window;
    final /* synthetic */ ActionExecutor this$0;

    ActionExecutor$ran$sub$1(ActionExecutor actionExecutor, Origin.Script script, GuardScope guardScope, List<GuardVerdict> list) {
        this.this$0 = actionExecutor;
        this.$script = script;
        this.$window = guardScope;
        this.$subVerdicts = list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.SubActions
    public final Object run(Part.ToolCall toolCall, Continuation<? super ToolExecution> continuation) {
        ActionExecutor$ran$sub$1$run$1 actionExecutor$ran$sub$1$run$1;
        if (continuation instanceof ActionExecutor$ran$sub$1$run$1) {
            actionExecutor$ran$sub$1$run$1 = (ActionExecutor$ran$sub$1$run$1) continuation;
            if ((actionExecutor$ran$sub$1$run$1.label & Integer.MIN_VALUE) != 0) {
                actionExecutor$ran$sub$1$run$1.label -= Integer.MIN_VALUE;
            } else {
                actionExecutor$ran$sub$1$run$1 = new ActionExecutor$ran$sub$1$run$1(this, continuation);
            }
        } else {
            actionExecutor$ran$sub$1$run$1 = new ActionExecutor$ran$sub$1$run$1(this, continuation);
        }
        ActionExecutor$ran$sub$1$run$1 actionExecutor$ran$sub$1$run$2 = actionExecutor$ran$sub$1$run$1;
        Object objRun = actionExecutor$ran$sub$1$run$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = actionExecutor$ran$sub$1$run$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRun);
            ActionExecutor actionExecutor = this.this$0;
            Origin.Script script = this.$script;
            FollowUp none = FollowUp.INSTANCE.getNONE();
            GuardScope guardScope = this.$window;
            actionExecutor$ran$sub$1$run$2.label = 1;
            objRun = actionExecutor.run(toolCall, script, none, guardScope, actionExecutor$ran$sub$1$run$2);
            if (objRun == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRun);
        }
        ActionOutcome actionOutcome = (ActionOutcome) objRun;
        CollectionsKt.addAll(this.$subVerdicts, actionOutcome.getBefore());
        if (actionOutcome instanceof ActionOutcome.Ran) {
            CollectionsKt.addAll(this.$subVerdicts, ((ActionOutcome.Ran) actionOutcome).getAfter());
        }
        return ActionOutcomeKt.execution(actionOutcome);
    }
}
