package com.wangzan101.mika.workflow.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.workflow.WorkflowException;
import com.wangzan101.mika.workflow.WorkflowProblem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowTextDialog$4$1$1$1", f = "WorkflowsScreen.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
final class WorkflowsScreenKt$WorkflowTextDialog$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
    final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> $onSave;
    final /* synthetic */ MutableState<String> $value$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkflowsScreenKt$WorkflowTextDialog$4$1$1$1(Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, MutableState<String> mutableState, MutableState<WorkflowProblem> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super WorkflowsScreenKt$WorkflowTextDialog$4$1$1$1> continuation) {
        super(2, continuation);
        this.$onSave = function2;
        this.$value$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$busy$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkflowsScreenKt$WorkflowTextDialog$4$1$1$1(this.$onSave, this.$value$delegate, this.$error$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkflowsScreenKt$WorkflowTextDialog$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState<java.lang.Boolean>] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<String, Continuation<? super Unit>, Object> function2 = this.$onSave;
                String strWorkflowTextDialog$lambda$88 = WorkflowsScreenKt.WorkflowTextDialog$lambda$88(this.$value$delegate);
                this.label = 1;
                if (function2.invoke(strWorkflowTextDialog$lambda$88, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (WorkflowException e) {
            WorkflowsScreenKt.WorkflowTextDialog$lambda$92(this.$error$delegate, e.getProblem());
        } finally {
            WorkflowsScreenKt.WorkflowTextDialog$lambda$95(this.$busy$delegate, false);
        }
        return Unit.INSTANCE;
    }
}
