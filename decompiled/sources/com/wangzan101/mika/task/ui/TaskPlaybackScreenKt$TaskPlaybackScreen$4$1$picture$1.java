package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1 implements Function3<Modifier, Composer, Integer, Unit> {
    final /* synthetic */ int $current;
    final /* synthetic */ ReplayFrame $frame;
    final /* synthetic */ List<ReplayFrame> $frames;
    final /* synthetic */ MutableState<Boolean> $fullscreen$delegate;
    final /* synthetic */ MutableState<Boolean> $playing$delegate;
    final /* synthetic */ MutableIntState $position$delegate;
    final /* synthetic */ MutableIntState $ready$delegate;
    final /* synthetic */ TaskReportViewModel $vm;

    TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1(MutableState<Boolean> mutableState, MutableIntState mutableIntState, List<ReplayFrame> list, int i, MutableState<Boolean> mutableState2, TaskReportViewModel taskReportViewModel, ReplayFrame replayFrame, MutableIntState mutableIntState2) {
        this.$playing$delegate = mutableState;
        this.$position$delegate = mutableIntState;
        this.$frames = list;
        this.$current = i;
        this.$fullscreen$delegate = mutableState2;
        this.$vm = taskReportViewModel;
        this.$frame = replayFrame;
        this.$ready$delegate = mutableIntState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer, Integer num) {
        invoke(modifier, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$11(mutableState, false);
        TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$17(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$11(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(int i, List list, MutableState mutableState, MutableIntState mutableIntState, int i2) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$seek(list, mutableState, mutableIntState, i + i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7$lambda$6(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    public final void invoke(Modifier modifier, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if ((i & 6) == 0) {
            i |= composer.changed(modifier) ? 4 : 2;
        }
        if ((i & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(592054731, i, -1, "com.wangzan101.mika.task.ui.TaskPlaybackScreen.<anonymous>.<anonymous>.<anonymous> (TaskPlaybackScreen.kt:149)");
        }
        Modifier modifierTestTag = TestTagKt.testTag(modifier, "playback-viewport");
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$playing$delegate);
        final MutableState<Boolean> mutableState = this.$playing$delegate;
        final MutableState<Boolean> mutableState2 = this.$fullscreen$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged2 = composer.changed(this.$playing$delegate);
        final MutableState<Boolean> mutableState3 = this.$playing$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1.invoke$lambda$3$lambda$2(mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function1 = (Function0) objRememberedValue2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1224400529);
        boolean zChanged3 = composer.changed(this.$playing$delegate) | composer.changed(this.$position$delegate) | composer.changedInstance(this.$frames) | composer.changed(this.$current);
        final int i2 = this.$current;
        final List<ReplayFrame> list = this.$frames;
        final MutableState<Boolean> mutableState4 = this.$playing$delegate;
        final MutableIntState mutableIntState = this.$position$delegate;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1.invoke$lambda$5$lambda$4(i2, list, mutableState4, mutableIntState, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        Modifier modifierPlaybackGestures = TaskPlaybackScreenKt.playbackGestures(modifierTestTag, function0, function1, (Function1) objRememberedValue3, composer, 0);
        Alignment center = Alignment.INSTANCE.getCenter();
        TaskReportViewModel taskReportViewModel = this.$vm;
        ReplayFrame replayFrame = this.$frame;
        final MutableIntState mutableIntState2 = this.$ready$delegate;
        final int i3 = this.$current;
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPlaybackGestures);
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
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged4 = composer.changed(mutableIntState2) | composer.changed(i3);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1.invoke$lambda$8$lambda$7$lambda$6(i3, mutableIntState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        TaskPlaybackScreenKt.AnimatedPlaybackImage(taskReportViewModel, replayFrame, modifierFillMaxSize$default, (Function0) objRememberedValue4, composer, 384);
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
