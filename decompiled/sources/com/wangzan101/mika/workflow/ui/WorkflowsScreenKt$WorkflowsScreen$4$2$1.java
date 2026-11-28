package com.wangzan101.mika.workflow.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import com.wangzan101.mika.workflow.WorkflowTemplate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "text", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$4$2$1", f = "WorkflowsScreen.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
final class WorkflowsScreenKt$WorkflowsScreen$4$2$1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkflowTemplate $item;
    final /* synthetic */ WorkflowRuntime $runtime;
    final /* synthetic */ MutableState<String> $selectedRun$delegate;
    final /* synthetic */ MutableState<WorkflowTemplate> $starting$delegate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkflowsScreenKt$WorkflowsScreen$4$2$1(WorkflowRuntime workflowRuntime, WorkflowTemplate workflowTemplate, MutableState<String> mutableState, MutableState<WorkflowTemplate> mutableState2, Continuation<? super WorkflowsScreenKt$WorkflowsScreen$4$2$1> continuation) {
        super(2, continuation);
        this.$runtime = workflowRuntime;
        this.$item = workflowTemplate;
        this.$selectedRun$delegate = mutableState;
        this.$starting$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkflowsScreenKt$WorkflowsScreen$4$2$1 workflowsScreenKt$WorkflowsScreen$4$2$1 = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(this.$runtime, this.$item, this.$selectedRun$delegate, this.$starting$delegate, continuation);
        workflowsScreenKt$WorkflowsScreen$4$2$1.L$0 = obj;
        return workflowsScreenKt$WorkflowsScreen$4$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((WorkflowsScreenKt$WorkflowsScreen$4$2$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new WorkflowsScreenKt$WorkflowsScreen$4$2$1$id$1(this.$runtime, this.$item, str, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        WorkflowsScreenKt.WorkflowsScreen$lambda$10(this.$selectedRun$delegate, (String) obj);
        WorkflowsScreenKt.WorkflowsScreen$lambda$20(this.$starting$delegate, null);
        return Unit.INSTANCE;
    }
}
