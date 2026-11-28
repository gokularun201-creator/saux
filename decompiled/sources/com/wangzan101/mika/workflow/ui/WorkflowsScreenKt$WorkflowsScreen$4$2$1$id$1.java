package com.wangzan101.mika.workflow.ui;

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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$4$2$1$id$1", f = "WorkflowsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WorkflowsScreenKt$WorkflowsScreen$4$2$1$id$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ WorkflowTemplate $item;
    final /* synthetic */ WorkflowRuntime $runtime;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkflowsScreenKt$WorkflowsScreen$4$2$1$id$1(WorkflowRuntime workflowRuntime, WorkflowTemplate workflowTemplate, String str, Continuation<? super WorkflowsScreenKt$WorkflowsScreen$4$2$1$id$1> continuation) {
        super(2, continuation);
        this.$runtime = workflowRuntime;
        this.$item = workflowTemplate;
        this.$text = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkflowsScreenKt$WorkflowsScreen$4$2$1$id$1(this.$runtime, this.$item, this.$text, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((WorkflowsScreenKt$WorkflowsScreen$4$2$1$id$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$runtime.start(this.$item, this.$text);
    }
}
