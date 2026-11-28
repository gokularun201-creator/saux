package com.wangzan101.mika.workflow.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.workflow.WorkflowException;
import com.wangzan101.mika.workflow.WorkflowProblem;
import com.wangzan101.mika.workflow.WorkflowStep;
import com.wangzan101.mika.workflow.WorkflowStore;
import com.wangzan101.mika.workflow.WorkflowTemplate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$5$1$1", f = "WorkflowsScreen.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
final class WorkflowsScreenKt$WorkflowEditor$3$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
    final /* synthetic */ WorkflowTemplate $initial;
    final /* synthetic */ Function1<String, Unit> $onSaved;
    final /* synthetic */ List<WorkflowStep> $steps;
    final /* synthetic */ WorkflowStore $store;
    final /* synthetic */ MutableState<String> $title$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkflowsScreenKt$WorkflowEditor$3$5$1$1(Function1<? super String, Unit> function1, WorkflowTemplate workflowTemplate, WorkflowStore workflowStore, List<WorkflowStep> list, MutableState<String> mutableState, MutableState<WorkflowProblem> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super WorkflowsScreenKt$WorkflowEditor$3$5$1$1> continuation) {
        super(2, continuation);
        this.$onSaved = function1;
        this.$initial = workflowTemplate;
        this.$store = workflowStore;
        this.$steps = list;
        this.$title$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$busy$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkflowsScreenKt$WorkflowEditor$3$5$1$1(this.$onSaved, this.$initial, this.$store, this.$steps, this.$title$delegate, this.$error$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkflowsScreenKt$WorkflowEditor$3$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$5$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkflowsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/workflow/WorkflowTemplate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$5$1$1$1", f = "WorkflowsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkflowTemplate>, Object> {
        final /* synthetic */ WorkflowTemplate $initial;
        final /* synthetic */ List<WorkflowStep> $steps;
        final /* synthetic */ WorkflowStore $store;
        final /* synthetic */ MutableState<String> $title$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WorkflowStore workflowStore, WorkflowTemplate workflowTemplate, List<WorkflowStep> list, MutableState<String> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$store = workflowStore;
            this.$initial = workflowTemplate;
            this.$steps = list;
            this.$title$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$store, this.$initial, this.$steps, this.$title$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkflowTemplate> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$store.saveTemplate(this.$initial.getId(), this.$initial.getRevision(), WorkflowsScreenKt.WorkflowEditor$lambda$68(this.$title$delegate), this.$steps);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$store, this.$initial, this.$steps, this.$title$delegate, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$onSaved.invoke(this.$initial.getId());
        } catch (WorkflowException e) {
            WorkflowsScreenKt.WorkflowEditor$lambda$80(this.$error$delegate, e.getProblem());
        } finally {
            WorkflowsScreenKt.WorkflowEditor$lambda$77(this.$busy$delegate, false);
        }
        return Unit.INSTANCE;
    }
}
