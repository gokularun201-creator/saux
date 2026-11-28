package com.wangzan101.mika.core.action;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/action/ActionOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor$aimed$outcome$2", f = "ActionExecutor.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
final class ActionExecutor$aimed$outcome$2 extends SuspendLambda implements Function1<Continuation<? super ActionOutcome>, Object> {
    final /* synthetic */ ActionExecutor.Step $step;
    int label;
    final /* synthetic */ ActionExecutor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActionExecutor$aimed$outcome$2(ActionExecutor actionExecutor, ActionExecutor.Step step, Continuation<? super ActionExecutor$aimed$outcome$2> continuation) {
        super(1, continuation);
        this.this$0 = actionExecutor;
        this.$step = step;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ActionExecutor$aimed$outcome$2(this.this$0, this.$step, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ActionOutcome> continuation) {
        return ((ActionExecutor$aimed$outcome$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = ActionExecutor.aimed$finishAction(this.this$0, this.$step, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
