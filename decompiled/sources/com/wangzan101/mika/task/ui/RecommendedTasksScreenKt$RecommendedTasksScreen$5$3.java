package com.wangzan101.mika.task.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RecommendedTasksScreenKt$RecommendedTasksScreen$5$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<RecommendedTaskError> $deleteError$delegate;
    final /* synthetic */ MutableState<RecommendedTask> $deleting$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ RecommendedTaskStore $store;
    final /* synthetic */ RecommendedTask $task;

    RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(CoroutineScope coroutineScope, RecommendedTaskStore recommendedTaskStore, RecommendedTask recommendedTask, MutableState<RecommendedTask> mutableState, MutableState<RecommendedTaskError> mutableState2) {
        this.$scope = coroutineScope;
        this.$store = recommendedTaskStore;
        this.$task = recommendedTask;
        this.$deleting$delegate = mutableState;
        this.$deleteError$delegate = mutableState2;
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
            ComposerKt.traceEventStart(-754746216, i, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:170)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store) | composer.changed(this.$task);
        final CoroutineScope coroutineScope = this.$scope;
        final RecommendedTaskStore recommendedTaskStore = this.$store;
        final RecommendedTask recommendedTask = this.$task;
        final MutableState<RecommendedTask> mutableState = this.$deleting$delegate;
        final MutableState<RecommendedTaskError> mutableState2 = this.$deleteError$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RecommendedTasksScreenKt$RecommendedTasksScreen$5$3.invoke$lambda$1$lambda$0(coroutineScope, recommendedTaskStore, recommendedTask, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "recommendations-delete"), false, null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$1487809493$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, RecommendedTaskStore recommendedTaskStore, RecommendedTask recommendedTask, MutableState mutableState, MutableState mutableState2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3$1$1$1(recommendedTaskStore, recommendedTask, mutableState, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }
}
