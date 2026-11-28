package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.ui.theme.MikaColors;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ int $current;
    final /* synthetic */ ReplayFrame $frame;
    final /* synthetic */ List<ReplayFrame> $frames;
    final /* synthetic */ MutableState<Boolean> $fullscreen$delegate;
    final /* synthetic */ MutableState<Boolean> $playing$delegate;
    final /* synthetic */ MutableIntState $position$delegate;
    final /* synthetic */ TaskReportViewModel $vm;

    TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4(MikaColors mikaColors, TaskReportViewModel taskReportViewModel, ReplayFrame replayFrame, MutableState<Boolean> mutableState, MutableIntState mutableIntState, List<ReplayFrame> list, int i, MutableState<Boolean> mutableState2) {
        this.$c = mikaColors;
        this.$vm = taskReportViewModel;
        this.$frame = replayFrame;
        this.$playing$delegate = mutableState;
        this.$position$delegate = mutableIntState;
        this.$frames = list;
        this.$current = i;
        this.$fullscreen$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$1$lambda$0(MutableState mutableState) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$17(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$5$lambda$4(MutableState mutableState) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$11(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$7$lambda$6(int i, List list, MutableState mutableState, MutableIntState mutableIntState, int i2) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$seek(list, mutableState, mutableIntState, i + i2);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(268585742, i, -1, "com.wangzan101.mika.task.ui.TaskPlaybackScreen.<anonymous>.<anonymous>.<anonymous> (TaskPlaybackScreen.kt:177)");
        }
        Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(WindowInsetsPadding_androidKt.systemBarsPadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), this.$c.getBg(), null, 2, null)), Dp.m6302constructorimpl(12));
        TaskReportViewModel taskReportViewModel = this.$vm;
        ReplayFrame replayFrame = this.$frame;
        final MutableState<Boolean> mutableState = this.$playing$delegate;
        final MutableIntState mutableIntState = this.$position$delegate;
        final List<ReplayFrame> list = this.$frames;
        final int i2 = this.$current;
        final MutableState<Boolean> mutableState2 = this.$fullscreen$delegate;
        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM683padding3ABfNKs);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        composer.startReplaceGroup(5004770);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4.invoke$lambda$10$lambda$1$lambda$0(mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd()), false, null, null, null, null, null, null, ComposableSingletons$TaskPlaybackScreenKt.INSTANCE.getLambda$147762305$app_release(), composer, 805306374, TarConstants.XSTAR_MAGIC_OFFSET);
        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), "playback-fullscreen");
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function0 = (Function0) objRememberedValue2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(mutableState);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4.invoke$lambda$10$lambda$5$lambda$4(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        Function0 function1 = (Function0) objRememberedValue3;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1224400529);
        boolean zChanged2 = composer.changed(mutableState) | composer.changed(mutableIntState) | composer.changedInstance(list) | composer.changed(i2);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4.invoke$lambda$10$lambda$7$lambda$6(i2, list, mutableState, mutableIntState, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        Modifier modifierPlaybackGestures = TaskPlaybackScreenKt.playbackGestures(modifierTestTag, function0, function1, (Function1) objRememberedValue4, composer, 48);
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue5 = composer.rememberedValue();
        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        composer.endReplaceGroup();
        TaskPlaybackScreenKt.AnimatedPlaybackImage(taskReportViewModel, replayFrame, modifierPlaybackGestures, (Function0) objRememberedValue5, composer, 3072);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
