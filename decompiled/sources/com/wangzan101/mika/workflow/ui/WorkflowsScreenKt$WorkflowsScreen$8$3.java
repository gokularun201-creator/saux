package com.wangzan101.mika.workflow.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.workflow.WorkflowProblem;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import com.wangzan101.mika.workflow.WorkflowTemplate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class WorkflowsScreenKt$WorkflowsScreen$8$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Pair<String, Boolean>> $deleting$delegate;
    final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
    final /* synthetic */ String $id;
    final /* synthetic */ boolean $record;
    final /* synthetic */ WorkflowRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ WorkflowTemplate $template;

    WorkflowsScreenKt$WorkflowsScreen$8$3(WorkflowTemplate workflowTemplate, CoroutineScope coroutineScope, boolean z, WorkflowRuntime workflowRuntime, String str, MutableState<Boolean> mutableState, MutableState<WorkflowProblem> mutableState2, MutableState<Pair<String, Boolean>> mutableState3) {
        this.$template = workflowTemplate;
        this.$scope = coroutineScope;
        this.$record = z;
        this.$runtime = workflowRuntime;
        this.$id = str;
        this.$busy$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$deleting$delegate = mutableState3;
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
            ComposerKt.traceEventStart(-89839796, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:190)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$template) | composer.changedInstance(this.$scope) | composer.changed(this.$record) | composer.changedInstance(this.$runtime) | composer.changed(this.$id);
        final WorkflowTemplate workflowTemplate = this.$template;
        final boolean z = this.$record;
        final WorkflowRuntime workflowRuntime = this.$runtime;
        final String str = this.$id;
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<Boolean> mutableState = this.$busy$delegate;
        final MutableState<WorkflowProblem> mutableState2 = this.$error$delegate;
        final MutableState<Pair<String, Boolean>> mutableState3 = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkflowsScreenKt$WorkflowsScreen$8$3.invoke$lambda$2$lambda$1(workflowTemplate, z, workflowRuntime, str, coroutineScope, mutableState, mutableState2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1813886409$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(WorkflowTemplate workflowTemplate, final boolean z, final WorkflowRuntime workflowRuntime, final String str, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        final Integer numValueOf = workflowTemplate != null ? Integer.valueOf(workflowTemplate.getRevision()) : null;
        WorkflowsScreenKt.WorkflowsScreen$perform(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$3$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkflowsScreenKt$WorkflowsScreen$8$3.invoke$lambda$2$lambda$1$lambda$0(z, workflowRuntime, str, numValueOf);
            }
        });
        WorkflowsScreenKt.WorkflowsScreen$lambda$23(mutableState3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, WorkflowRuntime workflowRuntime, String str, Integer num) {
        if (z) {
            workflowRuntime.getStore().deleteRun(str);
        } else {
            workflowRuntime.getStore().deleteTemplate(str, num != null ? num.intValue() : 0);
        }
        return Unit.INSTANCE;
    }
}
