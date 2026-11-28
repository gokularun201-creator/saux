package com.wangzan101.mika.core.action;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor$ran$sub$1", f = "ActionExecutor.kt", i = {}, l = {241}, m = "run", n = {}, s = {})
final class ActionExecutor$ran$sub$1$run$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActionExecutor$ran$sub$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActionExecutor$ran$sub$1$run$1(ActionExecutor$ran$sub$1 actionExecutor$ran$sub$1, Continuation<? super ActionExecutor$ran$sub$1$run$1> continuation) {
        super(continuation);
        this.this$0 = actionExecutor$ran$sub$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.run(null, this);
    }
}
