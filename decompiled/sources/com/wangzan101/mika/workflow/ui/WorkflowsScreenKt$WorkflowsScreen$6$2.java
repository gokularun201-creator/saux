package com.wangzan101.mika.workflow.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.workflow.StepAttempt;
import com.wangzan101.mika.workflow.WorkflowProblem;
import com.wangzan101.mika.workflow.WorkflowRun;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class WorkflowsScreenKt$WorkflowsScreen$6$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
    final /* synthetic */ WorkflowRun $item;
    final /* synthetic */ MutableState<WorkflowRun> $retrying$delegate;
    final /* synthetic */ WorkflowRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;

    WorkflowsScreenKt$WorkflowsScreen$6$2(CoroutineScope coroutineScope, WorkflowRuntime workflowRuntime, WorkflowRun workflowRun, MutableState<Boolean> mutableState, MutableState<WorkflowProblem> mutableState2, MutableState<WorkflowRun> mutableState3) {
        this.$scope = coroutineScope;
        this.$runtime = workflowRuntime;
        this.$item = workflowRun;
        this.$busy$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$retrying$delegate = mutableState3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(final WorkflowRuntime workflowRuntime, final WorkflowRun workflowRun, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        WorkflowsScreenKt.WorkflowsScreen$perform(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$6$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkflowsScreenKt$WorkflowsScreen$6$2.invoke$lambda$2$lambda$1$lambda$0(workflowRuntime, workflowRun);
            }
        });
        WorkflowsScreenKt.WorkflowsScreen$lambda$29(mutableState3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(WorkflowRuntime workflowRuntime, WorkflowRun workflowRun) {
        String id = workflowRun.getId();
        StepAttempt current = workflowRun.getCurrent();
        Intrinsics.checkNotNull(current);
        workflowRuntime.resolve(id, current.getId(), null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-492148932, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:177)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$runtime) | composer.changedInstance(this.$item);
        final WorkflowRuntime workflowRuntime = this.$runtime;
        final WorkflowRun workflowRun = this.$item;
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<Boolean> mutableState = this.$busy$delegate;
        final MutableState<WorkflowProblem> mutableState2 = this.$error$delegate;
        final MutableState<WorkflowRun> mutableState3 = this.$retrying$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$6$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkflowsScreenKt$WorkflowsScreen$6$2.invoke$lambda$2$lambda$1(workflowRuntime, workflowRun, coroutineScope, mutableState, mutableState2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "workflow-retry-confirm"), false, null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9489getLambda$100072929$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
