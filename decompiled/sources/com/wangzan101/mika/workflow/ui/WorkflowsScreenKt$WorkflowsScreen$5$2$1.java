package com.wangzan101.mika.workflow.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.workflow.StepAttempt;
import com.wangzan101.mika.workflow.WorkflowRun;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "text", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$5$2$1", f = "WorkflowsScreen.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
final class WorkflowsScreenKt$WorkflowsScreen$5$2$1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkflowRun $item;
    final /* synthetic */ MutableState<WorkflowRun> $resolving$delegate;
    final /* synthetic */ WorkflowRuntime $runtime;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkflowsScreenKt$WorkflowsScreen$5$2$1(WorkflowRuntime workflowRuntime, WorkflowRun workflowRun, MutableState<WorkflowRun> mutableState, Continuation<? super WorkflowsScreenKt$WorkflowsScreen$5$2$1> continuation) {
        super(2, continuation);
        this.$runtime = workflowRuntime;
        this.$item = workflowRun;
        this.$resolving$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkflowsScreenKt$WorkflowsScreen$5$2$1 workflowsScreenKt$WorkflowsScreen$5$2$1 = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(this.$runtime, this.$item, this.$resolving$delegate, continuation);
        workflowsScreenKt$WorkflowsScreen$5$2$1.L$0 = obj;
        return workflowsScreenKt$WorkflowsScreen$5$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((WorkflowsScreenKt$WorkflowsScreen$5$2$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$5$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkflowsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$5$2$1$1", f = "WorkflowsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkflowRun $item;
        final /* synthetic */ WorkflowRuntime $runtime;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WorkflowRuntime workflowRuntime, WorkflowRun workflowRun, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$runtime = workflowRuntime;
            this.$item = workflowRun;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$runtime, this.$item, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WorkflowRuntime workflowRuntime = this.$runtime;
            String id = this.$item.getId();
            StepAttempt current = this.$item.getCurrent();
            Intrinsics.checkNotNull(current);
            workflowRuntime.resolve(id, current.getId(), this.$text);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$runtime, this.$item, str, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        WorkflowsScreenKt.WorkflowsScreen$lambda$26(this.$resolving$delegate, null);
        return Unit.INSTANCE;
    }
}
