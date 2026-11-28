package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ int $current;
    final /* synthetic */ boolean $finalResult;
    final /* synthetic */ ReplayFrame $frame;
    final /* synthetic */ List<ReplayFrame> $frames;
    final /* synthetic */ MutableState<Boolean> $playing$delegate;
    final /* synthetic */ MutableIntState $position$delegate;
    final /* synthetic */ TaskReport $r;
    final /* synthetic */ MutableIntState $speedIndex$delegate;
    final /* synthetic */ List<Float> $speeds;
    final /* synthetic */ PlaybackStage $stage;
    final /* synthetic */ LazyListState $stageScroll;
    final /* synthetic */ PlaybackStep $step;

    TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1(MikaColors mikaColors, int i, List<ReplayFrame> list, MutableState<Boolean> mutableState, MutableIntState mutableIntState, PlaybackStep playbackStep, TaskReport taskReport, LazyListState lazyListState, PlaybackStage playbackStage, boolean z, ReplayFrame replayFrame, MutableIntState mutableIntState2, List<Float> list2) {
        this.$c = mikaColors;
        this.$current = i;
        this.$frames = list;
        this.$playing$delegate = mutableState;
        this.$position$delegate = mutableIntState;
        this.$step = playbackStep;
        this.$r = taskReport;
        this.$stageScroll = lazyListState;
        this.$stage = playbackStage;
        this.$finalResult = z;
        this.$frame = replayFrame;
        this.$speedIndex$delegate = mutableIntState2;
        this.$speeds = list2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$4$lambda$3(List list, MutableState mutableState, MutableIntState mutableIntState, float f) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$seek(list, mutableState, mutableIntState, (int) f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$2$lambda$1(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$13$lambda$6$lambda$5(int i, List list, MutableState mutableState, MutableIntState mutableIntState) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$seek(list, mutableState, mutableIntState, i - 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$13$lambda$8$lambda$7(int i, List list, MutableState mutableState, MutableIntState mutableIntState) {
        if (TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$10(mutableState)) {
            TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$11(mutableState, false);
        } else {
            if (i == CollectionsKt.getLastIndex(list)) {
                mutableIntState.setIntValue(0);
            }
            TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$11(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$13$lambda$10$lambda$9(int i, List list, MutableState mutableState, MutableIntState mutableIntState) {
        TaskPlaybackScreenKt.TaskPlaybackScreen$seek(list, mutableState, mutableIntState, i + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$13$lambda$12$lambda$11(List list, MutableIntState mutableIntState) {
        mutableIntState.setIntValue((TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$7(mutableIntState) + 1) % list.size());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$18$lambda$17(TaskReport taskReport, final PlaybackStage playbackStage, final MikaColors mikaColors, final MutableState mutableState, final MutableIntState mutableIntState, final List list, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final List<PlaybackStage> stages = taskReport.getStages();
        LazyRow.items(stages.size(), null, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$invoke$lambda$19$lambda$18$lambda$17$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                stages.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$invoke$lambda$19$lambda$18$lambda$17$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                final PlaybackStage playbackStage2 = (PlaybackStage) stages.get(i);
                composer.startReplaceGroup(-21336094);
                String str = (i + 1) + " · " + playbackStage2.getTitle();
                Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(180), 1, null), MikaShapes.INSTANCE.getTile()), Intrinsics.areEqual(playbackStage2, playbackStage) ? mikaColors.getAccentSoft() : mikaColors.getBg(), null, 2, null);
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(mutableState) | composer.changed(mutableIntState) | composer.changedInstance(list) | composer.changed(playbackStage2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final List list2 = list;
                    final MutableState mutableState2 = mutableState;
                    final MutableIntState mutableIntState2 = mutableIntState;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$1$6$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            TaskPlaybackScreenKt.TaskPlaybackScreen$seek(list2, mutableState2, mutableIntState2, TaskReportViewModel.INSTANCE.framePosition$app_release(list2, playbackStage2.getScreenshotId(), playbackStage2.getStepIndex()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m6302constructorimpl(9), Dp.m6302constructorimpl(7));
                TextStyle hint = MikaType.INSTANCE.getHint();
                boolean zAreEqual = Intrinsics.areEqual(playbackStage2, playbackStage);
                MikaColors mikaColors2 = mikaColors;
                TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN4, zAreEqual ? mikaColors2.getAccent() : mikaColors2.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer, 0, 1575984, 55288);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        String strStepLabel;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(488141580, i, -1, "com.wangzan101.mika.task.ui.TaskPlaybackScreen.<anonymous>.<anonymous>.<anonymous> (TaskPlaybackScreen.kt:111)");
        }
        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9228getBubbleD9Ej5fM())), this.$c.getSurface(), null, 2, null), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(8));
        final int i2 = this.$current;
        final List<ReplayFrame> list = this.$frames;
        final MikaColors mikaColors = this.$c;
        final MutableState<Boolean> mutableState = this.$playing$delegate;
        final MutableIntState mutableIntState = this.$position$delegate;
        PlaybackStep playbackStep = this.$step;
        final TaskReport taskReport = this.$r;
        LazyListState lazyListState = this.$stageScroll;
        final PlaybackStage playbackStage = this.$stage;
        boolean z = this.$finalResult;
        ReplayFrame replayFrame = this.$frame;
        final MutableIntState mutableIntState2 = this.$speedIndex$delegate;
        final List<Float> list2 = this.$speeds;
        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN4);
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
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor2);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
        }
        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        if (z) {
            composer.startReplaceGroup(525219004);
            strStepLabel = StringResources_androidKt.stringResource(R.string.report_final_page, composer, 0);
            composer.endReplaceGroup();
        } else if (replayFrame.getResultOnly()) {
            composer.startReplaceGroup(525222042);
            strStepLabel = StringResources_androidKt.stringResource(R.string.playback_result, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(525224609);
            strStepLabel = TaskPlaybackScreenKt.stepLabel(playbackStep, composer, 0);
            composer.endReplaceGroup();
        }
        TextKt.m2375Text4IGK_g(strStepLabel, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer, 0, 1575984, 55288);
        TextKt.m2375Text4IGK_g((i2 + 1) + LearnBuffer.LINE_BREAK + list.size(), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final String strStringResource = StringResources_androidKt.stringResource(R.string.playback_progress, composer, 0);
        float f = i2;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(list), 1));
        boolean z2 = list.size() > 1;
        Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(28));
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(strStringResource);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1.invoke$lambda$19$lambda$2$lambda$1(strStringResource, (SemanticsPropertyReceiver) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM714height3ABfNKs, false, (Function1) objRememberedValue, 1, null);
        SliderColors sliderColorsM2177colorsq0g_0yA = SliderDefaults.INSTANCE.m2177colorsq0g_0yA(mikaColors.getAccent(), mikaColors.getAccent(), 0L, mikaColors.getFill(), 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 6, PointerIconCompat.TYPE_NO_DROP);
        composer.startReplaceGroup(-1746271574);
        boolean zChanged2 = composer.changed(mutableState) | composer.changed(mutableIntState) | composer.changedInstance(list);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1.invoke$lambda$19$lambda$4$lambda$3(list, mutableState, mutableIntState, ((Float) obj).floatValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        SliderKt.Slider(f, (Function1) objRememberedValue2, modifierSemantics$default, z2, closedFloatingPointRangeRangeTo, 0, null, sliderColorsM2177colorsq0g_0yA, null, composer, 0, 352);
        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
        float f2 = 4;
        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically2, composer, 54);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor3);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
        }
        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
        boolean z3 = i2 > 0;
        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
        float f3 = 2;
        PaddingValues paddingValuesM676PaddingValues0680j_4 = PaddingKt.m676PaddingValues0680j_4(Dp.m6302constructorimpl(f3));
        composer.startReplaceGroup(-1224400529);
        boolean zChanged3 = composer.changed(mutableState) | composer.changed(mutableIntState) | composer.changedInstance(list) | composer.changed(i2);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1.invoke$lambda$19$lambda$13$lambda$6$lambda$5(i2, list, mutableState, mutableIntState);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue3, modifierWeight$default, z3, null, null, null, null, paddingValuesM676PaddingValues0680j_4, null, ComposableSingletons$TaskPlaybackScreenKt.INSTANCE.getLambda$1001053438$app_release(), composer, 817889280, 376);
        String strStringResource2 = StringResources_androidKt.stringResource(TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$10(mutableState) ? R.string.playback_pause : R.string.playback_play, composer, 0);
        composer.startReplaceGroup(-1224400529);
        boolean zChanged4 = composer.changed(mutableState) | composer.changed(i2) | composer.changedInstance(list) | composer.changed(mutableIntState);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1.invoke$lambda$19$lambda$13$lambda$8$lambda$7(i2, list, mutableState, mutableIntState);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue4, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.2f, false, 2, null), ButtonKind.Primary, ButtonSize.Small, false, composer, 27648, 32);
        boolean z4 = i2 < CollectionsKt.getLastIndex(list);
        Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
        PaddingValues paddingValuesM676PaddingValues0680j_5 = PaddingKt.m676PaddingValues0680j_4(Dp.m6302constructorimpl(f3));
        composer.startReplaceGroup(-1224400529);
        boolean zChanged5 = composer.changed(mutableState) | composer.changed(mutableIntState) | composer.changedInstance(list) | composer.changed(i2);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1.invoke$lambda$19$lambda$13$lambda$10$lambda$9(i2, list, mutableState, mutableIntState);
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue5, modifierWeight$default2, z4, null, null, null, null, paddingValuesM676PaddingValues0680j_5, null, ComposableSingletons$TaskPlaybackScreenKt.INSTANCE.m8946getLambda$342149849$app_release(), composer, 817889280, 376);
        PaddingValues paddingValuesM676PaddingValues0680j_6 = PaddingKt.m676PaddingValues0680j_4(Dp.m6302constructorimpl(f3));
        Modifier modifierM733width3ABfNKs = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(42));
        composer.startReplaceGroup(-1633490746);
        boolean zChanged6 = composer.changed(mutableIntState2);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1.invoke$lambda$19$lambda$13$lambda$12$lambda$11(list2, mutableIntState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue6);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue6, modifierM733width3ABfNKs, false, null, null, null, null, paddingValuesM676PaddingValues0680j_6, null, ComposableLambdaKt.rememberComposableLambda(-1373611066, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$1$4$5
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                invoke(rowScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope TextButton, Composer composer2, int i3) {
                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1373611066, i3, -1, "com.wangzan101.mika.task.ui.TaskPlaybackScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskPlaybackScreen.kt:135)");
                }
                TextKt.m2375Text4IGK_g((String) CollectionsKt.listOf((Object[]) new String[]{"0.5×", "1×", "2×"}).get(TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$7(mutableIntState2)), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 0, 1572864, 65534);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, 817889328, 380);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        String failure = playbackStep.getFailure();
        composer.startReplaceGroup(325439084);
        if (failure != null) {
            TextKt.m2375Text4IGK_g(failure, (Modifier) null, mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(325442312);
        if (!taskReport.getStages().isEmpty()) {
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, Dp.m6302constructorimpl(f3), 5, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(taskReport) | composer.changed(playbackStage) | composer.changed(mikaColors) | composer.changed(mutableState) | composer.changed(mutableIntState) | composer.changedInstance(list);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1.invoke$lambda$19$lambda$18$lambda$17(taskReport, playbackStage, mikaColors, mutableState, mutableIntState, list, (LazyListScope) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue7 = obj;
            }
            composer.endReplaceGroup();
            LazyDslKt.LazyRow(modifierM687paddingqDBjuR0$default, lazyListState, null, false, horizontalOrVerticalM563spacedBy0680j_5, null, null, false, (Function1) objRememberedValue7, composer, 24582, 236);
        }
        composer.endReplaceGroup();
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
