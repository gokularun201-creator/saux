package com.wangzan101.mika.task.ui;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.run.record.PlaybackMark;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0007¢\u0006\u0002\u0010\r\u001a \u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0000\u001aA\u0010\u0013\u001a\u00020\u0014*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a3\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003¢\u0006\u0002\u0010\u001f\u001a%\u0010 \u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0014H\u0001¢\u0006\u0002\u0010\"\u001a'\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u001d\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010(¨\u0006)²\u0006\n\u0010*\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020-X\u008a\u008e\u0002²\u0006\u0010\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\fX\u008a\u0084\u0002²\u0006\u0016\u00101\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0018X\u008a\u0084\u0002²\u0006\f\u00102\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\u0010\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\fX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u0004\u0018\u00010%X\u008a\u008e\u0002"}, d2 = {"stepLabel", "", "step", "Lcom/wangzan101/mika/task/ui/PlaybackStep;", "(Lcom/wangzan101/mika/task/ui/PlaybackStep;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "TaskPlaybackScreen", "", "vm", "Lcom/wangzan101/mika/task/ui/TaskReportViewModel;", "initialScreenshotId", "", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/task/ui/TaskReportViewModel;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "replaySwipeDirection", "dx", "", "dy", "threshold", "playbackGestures", "Landroidx/compose/ui/Modifier;", "onTap", "onDrag", "onSwipe", "Lkotlin/Function1;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "AnimatedPlaybackImage", "frame", "Lcom/wangzan101/mika/task/ui/ReplayFrame;", "modifier", "onReady", "(Lcom/wangzan101/mika/task/ui/TaskReportViewModel;Lcom/wangzan101/mika/task/ui/ReplayFrame;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StaticPlaybackImage", "id", "(Lcom/wangzan101/mika/task/ui/TaskReportViewModel;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "FittedPlaybackImage", "bitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "mark", "Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "(Landroidx/compose/ui/graphics/ImageBitmap;Lcom/wangzan101/mika/core/run/record/PlaybackMark;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "app_release", "position", "speedIndex", "playing", "", "ready", "fullscreen", "drag", "swipe", "displayed", "Lcom/wangzan101/mika/task/ui/LoadedPlayback;", "image"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskPlaybackScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedPlaybackImage$lambda$34(TaskReportViewModel taskReportViewModel, ReplayFrame replayFrame, Modifier modifier, Function0 function0, int i, Composer composer, int i2) {
        AnimatedPlaybackImage(taskReportViewModel, replayFrame, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FittedPlaybackImage$lambda$42(ImageBitmap imageBitmap, PlaybackMark playbackMark, Modifier modifier, int i, Composer composer, int i2) {
        FittedPlaybackImage(imageBitmap, playbackMark, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StaticPlaybackImage$lambda$41(TaskReportViewModel taskReportViewModel, int i, Modifier modifier, int i2, Composer composer, int i3) {
        StaticPlaybackImage(taskReportViewModel, i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskPlaybackScreen$lambda$24(TaskReportViewModel taskReportViewModel, Integer num, Function0 function0, int i, Composer composer, int i2) {
        TaskPlaybackScreen(taskReportViewModel, num, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TaskPlaybackScreen(final TaskReportViewModel vm, final Integer num, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(704318084);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(num) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(704318084, i3, -1, "com.wangzan101.mika.task.ui.TaskPlaybackScreen (TaskPlaybackScreen.kt:64)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, (i3 >> 3) & 112, 1);
            Pair<Boolean, TaskReport> pairRememberReport = TaskReportScreenKt.rememberReport(vm, composerStartRestartGroup, i3 & 14);
            boolean zBooleanValue = pairRememberReport.component1().booleanValue();
            TaskReport taskReportComponent2 = pairRememberReport.component2();
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = {vm.getRunId(), num};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$2$lambda$1();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = {vm.getRunId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$6$lambda$5();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableIntState mutableIntState2 = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            List listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f)});
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(vm);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue3 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(vm);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(-1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableIntState mutableIntState3 = (MutableIntState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Lifecycle lifecycle = ((LifecycleOwner) objConsume).getLifecycle();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(lifecycle);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$21$lambda$20(lifecycle, mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycle, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue6, composerStartRestartGroup, 0);
            List<ReplayFrame> frames = taskReportComponent2 != null ? taskReportComponent2.getFrames() : null;
            if (frames == null) {
                frames = CollectionsKt.emptyList();
            }
            List<ReplayFrame> list = frames;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            int i4 = i3 & 112;
            boolean zChanged4 = composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changedInstance(list) | (i4 == 32);
            TaskPlaybackScreenKt$TaskPlaybackScreen$2$1 taskPlaybackScreenKt$TaskPlaybackScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || taskPlaybackScreenKt$TaskPlaybackScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                taskPlaybackScreenKt$TaskPlaybackScreen$2$1RememberedValue = new TaskPlaybackScreenKt$TaskPlaybackScreen$2$1(list, num, mutableIntState, null);
                composerStartRestartGroup.updateRememberedValue(taskPlaybackScreenKt$TaskPlaybackScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(list, num, (Function2) taskPlaybackScreenKt$TaskPlaybackScreen$2$1RememberedValue, composerStartRestartGroup, i4);
            int iCoerceIn = RangesKt.coerceIn(TaskPlaybackScreen$lambda$3(mutableIntState), 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(list), 0));
            Object[] objArr3 = {Boolean.valueOf(TaskPlaybackScreen$lambda$10(mutableState)), Integer.valueOf(TaskPlaybackScreen$lambda$7(mutableIntState2)), Integer.valueOf(iCoerceIn), Integer.valueOf(TaskPlaybackScreen$lambda$13(mutableIntState3))};
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged5 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableIntState3) | composerStartRestartGroup.changed(iCoerceIn) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(mutableIntState2) | composerStartRestartGroup.changed(mutableIntState);
            TaskPlaybackScreenKt$TaskPlaybackScreen$3$1 taskPlaybackScreenKt$TaskPlaybackScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || taskPlaybackScreenKt$TaskPlaybackScreen$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                taskPlaybackScreenKt$TaskPlaybackScreen$3$1RememberedValue = new TaskPlaybackScreenKt$TaskPlaybackScreen$3$1(iCoerceIn, list, listListOf, mutableState, mutableIntState3, mutableIntState2, mutableIntState, null);
                composerStartRestartGroup.updateRememberedValue(taskPlaybackScreenKt$TaskPlaybackScreen$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) taskPlaybackScreenKt$TaskPlaybackScreen$3$1RememberedValue, composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(-2006034494, true, new AnonymousClass4(onBack, taskReportComponent2, list, zBooleanValue, iCoerceIn, colors, mutableState, mutableIntState, mutableIntState2, listListOf, mutableState2, vm, mutableIntState3), composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$24(vm, num, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState TaskPlaybackScreen$lambda$2$lambda$1() {
        return SnapshotIntStateKt.mutableIntStateOf(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TaskPlaybackScreen$lambda$3(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState TaskPlaybackScreen$lambda$6$lambda$5() {
        return SnapshotIntStateKt.mutableIntStateOf(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TaskPlaybackScreen$lambda$7(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TaskPlaybackScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskPlaybackScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TaskPlaybackScreen$lambda$13(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TaskPlaybackScreen$lambda$16(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskPlaybackScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TaskPlaybackScreen$lambda$21$lambda$20(final Lifecycle lifecycle, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$21$lambda$20$lambda$18(mutableState, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$lambda$21$lambda$20$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycle.removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskPlaybackScreen$lambda$21$lambda$20$lambda$18(MutableState mutableState, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            TaskPlaybackScreen$lambda$11(mutableState, false);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: TaskPlaybackScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ int $current;
        final /* synthetic */ List<ReplayFrame> $frames;
        final /* synthetic */ MutableState<Boolean> $fullscreen$delegate;
        final /* synthetic */ boolean $loaded;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ MutableState<Boolean> $playing$delegate;
        final /* synthetic */ MutableIntState $position$delegate;
        final /* synthetic */ MutableIntState $ready$delegate;
        final /* synthetic */ TaskReport $report;
        final /* synthetic */ MutableIntState $speedIndex$delegate;
        final /* synthetic */ List<Float> $speeds;
        final /* synthetic */ TaskReportViewModel $vm;

        AnonymousClass4(Function0<Unit> function0, TaskReport taskReport, List<ReplayFrame> list, boolean z, int i, MikaColors mikaColors, MutableState<Boolean> mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, List<Float> list2, MutableState<Boolean> mutableState2, TaskReportViewModel taskReportViewModel, MutableIntState mutableIntState3) {
            this.$onBack = function0;
            this.$report = taskReport;
            this.$frames = list;
            this.$loaded = z;
            this.$current = i;
            this.$c = mikaColors;
            this.$playing$delegate = mutableState;
            this.$position$delegate = mutableIntState;
            this.$speedIndex$delegate = mutableIntState2;
            this.$speeds = list2;
            this.$fullscreen$delegate = mutableState2;
            this.$vm = taskReportViewModel;
            this.$ready$delegate = mutableIntState3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState mutableState) {
            TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$17(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(BoxScope PageBackground, Composer composer, int i) {
            int i2;
            PlaybackStage playbackStagePrevious;
            Object obj;
            Object obj2;
            final MutableState<Boolean> mutableState;
            Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2006034494, i, -1, "com.wangzan101.mika.task.ui.TaskPlaybackScreen.<anonymous> (TaskPlaybackScreen.kt:98)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Function0<Unit> function0 = this.$onBack;
            final TaskReport taskReport = this.$report;
            List<ReplayFrame> list = this.$frames;
            boolean z = this.$loaded;
            int i3 = this.$current;
            final MikaColors mikaColors = this.$c;
            MutableState<Boolean> mutableState2 = this.$playing$delegate;
            MutableIntState mutableIntState = this.$position$delegate;
            MutableIntState mutableIntState2 = this.$speedIndex$delegate;
            List<Float> list2 = this.$speeds;
            MutableState<Boolean> mutableState3 = this.$fullscreen$delegate;
            TaskReportViewModel taskReportViewModel = this.$vm;
            MutableIntState mutableIntState3 = this.$ready$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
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
            ControlsKt.m9138TopBar6oU6zVQ(StringResources_androidKt.stringResource(R.string.playback_title, composer, 0), MikaIcons.INSTANCE.getBack(), function0, StringResources_androidKt.stringResource(R.string.back, composer, 0), false, null, null, 0L, 0L, null, composer, 48, PointerIconCompat.TYPE_TEXT);
            if (taskReport == null || list.isEmpty()) {
                composer.startReplaceGroup(-1809029971);
                if (z) {
                    if (taskReport == null) {
                        i2 = R.string.timeline_expired;
                    } else {
                        i2 = taskReport.getMissingFrames() > 0 ? R.string.playback_missing : R.string.playback_empty;
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(24)), composer, 48, 0);
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1808586268);
                final ReplayFrame replayFrame = list.get(i3);
                final PlaybackStep playbackStep = taskReport.getPlayback().get(replayFrame.getStepIndex());
                final boolean z2 = replayFrame.getResultOnly() && i3 == CollectionsKt.getLastIndex(list) && replayFrame.getStepIndex() == CollectionsKt.getLastIndex(taskReport.getPlayback());
                List<PlaybackStage> stages = taskReport.getStages();
                ListIterator<PlaybackStage> listIterator = stages.listIterator(stages.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        playbackStagePrevious = null;
                        break;
                    }
                    playbackStagePrevious = listIterator.previous();
                } while (playbackStagePrevious.getStepIndex() > replayFrame.getStepIndex());
                PlaybackStage playbackStage = playbackStagePrevious;
                LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer, 0, 3);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged = composer.changed(lazyListStateRememberLazyListState) | composer.changedInstance(taskReport) | composer.changed(playbackStage);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = null;
                    obj2 = (Function2) new TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$1$1(lazyListStateRememberLazyListState, taskReport, playbackStage, null);
                    composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue;
                    obj = null;
                }
                composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(playbackStage, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj2, composer, 0);
                final ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(488141580, true, new TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$controls$1(mikaColors, i3, list, mutableState2, mutableIntState, playbackStep, taskReport, lazyListStateRememberLazyListState, playbackStage, z2, replayFrame, mutableIntState2, list2), composer, 54);
                final ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(592054731, true, new TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$picture$1(mutableState2, mutableIntState, list, i3, mutableState3, taskReportViewModel, replayFrame, mutableIntState3), composer, 54);
                BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m684paddingVpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, obj)), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(6)), null, false, ComposableLambdaKt.rememberComposableLambda(26547250, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, Integer num) {
                        invoke(boxWithConstraintsScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:91:0x037c  */
                    public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer2, int i4) {
                        int i5;
                        int i6;
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i4 & 6) == 0) {
                            i5 = i4 | (composer2.changed(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i5 = i4;
                        }
                        if ((i5 & 19) == 18 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(26547250, i5, -1, "com.wangzan101.mika.task.ui.TaskPlaybackScreen.<anonymous>.<anonymous>.<anonymous> (TaskPlaybackScreen.kt:156)");
                        }
                        if (Dp.m6301compareTo0680j_4(BoxWithConstraints.mo592getMaxWidthD9Ej5fM(), BoxWithConstraints.mo591getMaxHeightD9Ej5fM()) > 0) {
                            composer2.startReplaceGroup(-257894699);
                            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Function3<Modifier, Composer, Integer, Unit> function3 = composableLambdaRememberComposableLambda2;
                            Function2<Composer, Integer, Unit> function2 = composableLambdaRememberComposableLambda;
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer2, 54);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            function3.invoke(SizeKt.fillMaxHeight$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), composer2, 48);
                            Modifier modifierM733width3ABfNKs = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(300));
                            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM733width3ABfNKs);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            function2.invoke(composer2, 6);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-257884189);
                            Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                            Function3<Modifier, Composer, Integer, Unit> function4 = composableLambdaRememberComposableLambda2;
                            boolean z3 = z2;
                            ReplayFrame replayFrame2 = replayFrame;
                            PlaybackStep playbackStep2 = playbackStep;
                            MikaColors mikaColors2 = mikaColors;
                            Function2<Composer, Integer, Unit> function5 = composableLambdaRememberComposableLambda;
                            TaskReport taskReport2 = taskReport;
                            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default3);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor4);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer2);
                            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            function4.invoke(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), composer2, 48);
                            if (z3) {
                                i6 = R.string.report_final_page;
                            } else if (replayFrame2.getResultOnly()) {
                                i6 = R.string.playback_result;
                            } else if (playbackStep2.getElementClick()) {
                                i6 = R.string.playback_element_click;
                            } else {
                                PlaybackMark mark = replayFrame2.getMark();
                                if (Intrinsics.areEqual(mark != null ? mark.getKind() : null, "tap") && replayFrame2.getMark().getApproximate()) {
                                    i6 = R.string.playback_element_click;
                                } else if (playbackStep2.getLegacy()) {
                                    i6 = R.string.playback_legacy;
                                } else {
                                    PlaybackMark mark2 = replayFrame2.getMark();
                                    if (mark2 != null && mark2.getApproximate()) {
                                        i6 = R.string.playback_approximate;
                                    } else if (replayFrame2.getMark() != null) {
                                        i6 = R.string.playback_marks;
                                    } else {
                                        i6 = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"phone_tap", "phone_swipe", "phone_scroll"}), playbackStep2.getTool()) ? R.string.playback_no_mark : R.string.playback_image;
                                    }
                                }
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i6, composer2, 0), columnScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), mikaColors2.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1575984, 55288);
                            function5.invoke(composer2, 6);
                            composer2.startReplaceGroup(460465420);
                            if (taskReport2.getMissingFrames() > 0) {
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.playback_skipped, new Object[]{Integer.valueOf(taskReport2.getMissingFrames())}, composer2, 0), (Modifier) null, mikaColors2.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3072, 6);
                if (TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$16(mutableState3)) {
                    composer.startReplaceGroup(5004770);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState3;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TaskPlaybackScreenKt.AnonymousClass4.invoke$lambda$4$lambda$3$lambda$2(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    } else {
                        mutableState = mutableState3;
                    }
                    composer.endReplaceGroup();
                    AndroidDialog_androidKt.Dialog((Function0) objRememberedValue2, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(268585742, true, new TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$4(mikaColors, taskReportViewModel, replayFrame, mutableState2, mutableIntState, list, i3, mutableState), composer, 54), composer, 438, 0);
                }
                composer.endReplaceGroup();
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskPlaybackScreen$seek(List<ReplayFrame> list, MutableState<Boolean> mutableState, MutableIntState mutableIntState, int i) {
        TaskPlaybackScreen$lambda$11(mutableState, false);
        mutableIntState.setIntValue(RangesKt.coerceIn(i, 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(list), 0)));
    }

    public static final int replaySwipeDirection(float f, float f2, float f3) {
        if (Math.abs(f) < Math.abs(f2)) {
            f = f2;
        }
        if (Math.abs(f) < f3) {
            return 0;
        }
        return f < 0.0f ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier playbackGestures(Modifier modifier, Function0<Unit> function0, Function0<Unit> function1, Function1<? super Integer, Unit> function2, Composer composer, int i) {
        composer.startReplaceGroup(989765628);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(989765628, i, -1, "com.wangzan101.mika.task.ui.playbackGestures (TaskPlaybackScreen.kt:196)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        float fMo375toPx0680j_4 = ((Density) objConsume).mo375toPx0680j_4(Dp.m6302constructorimpl(48));
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, composer, (i >> 6) & 14);
        State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function2, composer, (i >> 9) & 14);
        Float fValueOf = Float.valueOf(fMo375toPx0680j_4);
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(stateRememberUpdatedState) | composer.changed(fMo375toPx0680j_4) | composer.changed(stateRememberUpdatedState2);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function2) new TaskPlaybackScreenKt$playbackGestures$1$1(stateRememberUpdatedState, fMo375toPx0680j_4, stateRememberUpdatedState2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(SuspendingPointerInputFilterKt.pointerInput(modifier, fValueOf, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue), false, null, null, function0, 7, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierM271clickableXHw0xAI$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AnimatedPlaybackImage(final TaskReportViewModel taskReportViewModel, final ReplayFrame replayFrame, final Modifier modifier, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(989194843);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(taskReportViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(replayFrame) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(989194843, i3, -1, "com.wangzan101.mika.task.ui.AnimatedPlaybackImage (TaskPlaybackScreen.kt:214)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(taskReportViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function0, composerStartRestartGroup, (i3 >> 9) & 14);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(taskReportViewModel) | composerStartRestartGroup.changedInstance(replayFrame) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1 taskPlaybackScreenKt$AnimatedPlaybackImage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || taskPlaybackScreenKt$AnimatedPlaybackImage$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                taskPlaybackScreenKt$AnimatedPlaybackImage$1$1RememberedValue = new TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1(replayFrame, taskReportViewModel, mutableState, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(taskPlaybackScreenKt$AnimatedPlaybackImage$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(taskReportViewModel, replayFrame, (Function2) taskPlaybackScreenKt$AnimatedPlaybackImage$1$1RememberedValue, composerStartRestartGroup, i3 & WebSocketProtocol.PAYLOAD_SHORT);
            composer2 = composerStartRestartGroup;
            CrossfadeKt.Crossfade(AnimatedPlaybackImage$lambda$30(mutableState), modifier, AnimationSpecKt.tween$default(TaskReportViewModel.TRANSITION_MS, 0, null, 6, null), "replay-frame", ComposableSingletons$TaskPlaybackScreenKt.INSTANCE.getLambda$1989141326$app_release(), composerStartRestartGroup, ((i3 >> 3) & 112) | 28032, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskPlaybackScreenKt.AnimatedPlaybackImage$lambda$34(taskReportViewModel, replayFrame, modifier, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LoadedPlayback AnimatedPlaybackImage$lambda$30(MutableState<LoadedPlayback> mutableState) {
        return mutableState.getValue();
    }

    public static final void StaticPlaybackImage(final TaskReportViewModel vm, final int i, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(1346509201);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1346509201, i3, -1, "com.wangzan101.mika.task.ui.StaticPlaybackImage (TaskPlaybackScreen.kt:234)");
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i4 = i3 & 112;
            boolean zChanged = composerStartRestartGroup.changed(vm) | (i4 == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(i);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(vm) | (i4 == 32);
            TaskPlaybackScreenKt$StaticPlaybackImage$1$1 taskPlaybackScreenKt$StaticPlaybackImage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || taskPlaybackScreenKt$StaticPlaybackImage$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                taskPlaybackScreenKt$StaticPlaybackImage$1$1RememberedValue = new TaskPlaybackScreenKt$StaticPlaybackImage$1$1(vm, i, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(taskPlaybackScreenKt$StaticPlaybackImage$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(vm, numValueOf, (Function2) taskPlaybackScreenKt$StaticPlaybackImage$1$1RememberedValue, composerStartRestartGroup, i3 & WebSocketProtocol.PAYLOAD_SHORT);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ImageBitmap imageBitmapStaticPlaybackImage$lambda$36 = StaticPlaybackImage$lambda$36(mutableState);
            composerStartRestartGroup.startReplaceGroup(-1425688930);
            if (imageBitmapStaticPlaybackImage$lambda$36 != null) {
                ImageKt.m294Image5hnEew(imageBitmapStaticPlaybackImage$lambda$36, StringResources_androidKt.stringResource(R.string.playback_image, composerStartRestartGroup, 0), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, 24960, 232);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composerStartRestartGroup = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskPlaybackScreenKt.StaticPlaybackImage$lambda$41(vm, i, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ImageBitmap StaticPlaybackImage$lambda$36(MutableState<ImageBitmap> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FittedPlaybackImage(final ImageBitmap imageBitmap, final PlaybackMark playbackMark, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1792467577);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(imageBitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(playbackMark) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1792467577, i2, -1, "com.wangzan101.mika.task.ui.FittedPlaybackImage (TaskPlaybackScreen.kt:241)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(modifier, Alignment.INSTANCE.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(-911320625, true, new AnonymousClass1(imageBitmap, playbackMark, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6)), composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 14) | 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskPlaybackScreenKt.FittedPlaybackImage$lambda$42(imageBitmap, playbackMark, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$FittedPlaybackImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskPlaybackScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ ImageBitmap $bitmap;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ PlaybackMark $mark;

        AnonymousClass1(ImageBitmap imageBitmap, PlaybackMark playbackMark, MikaColors mikaColors) {
            this.$bitmap = imageBitmap;
            this.$mark = playbackMark;
            this.$c = mikaColors;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        private static final long invoke$lambda$5$lambda$4$lambda$3$lambda$2$point(DrawScope drawScope, int i, int i2) {
            return OffsetKt.Offset((i / 999.0f) * Size.m3670getWidthimpl(drawScope.mo4398getSizeNHjbRc()), (i2 / 999.0f) * Size.m3667getHeightimpl(drawScope.mo4398getSizeNHjbRc()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PlaybackMark playbackMark, MikaColors mikaColors, DrawScope Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            long jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point = invoke$lambda$5$lambda$4$lambda$3$lambda$2$point(Canvas, playbackMark.getX(), playbackMark.getY());
            if (Intrinsics.areEqual(playbackMark.getKind(), "tap")) {
                DrawScope.m4379drawCircleVaOC9Bg$default(Canvas, Color.m3841copywmQWz5c$default(mikaColors.getBad(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null), Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(11)), jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point, 0.0f, null, null, 0, 120, null);
                DrawScope.m4379drawCircleVaOC9Bg$default(Canvas, mikaColors.getBad(), Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(9)), jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point, 0.0f, new Stroke(Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(2)), 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
            } else {
                Integer endX = playbackMark.getEndX();
                Intrinsics.checkNotNull(endX);
                int iIntValue = endX.intValue();
                Integer endY = playbackMark.getEndY();
                Intrinsics.checkNotNull(endY);
                long jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2 = invoke$lambda$5$lambda$4$lambda$3$lambda$2$point(Canvas, iIntValue, endY.intValue());
                DrawScope.m4384drawLineNGM6Ib0$default(Canvas, mikaColors.getBad(), jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point, jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2, Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl((float) 2.5d)), 0, null, 0.0f, null, 0, 496, null);
                float fAtan2 = (float) Math.atan2(Offset.m3602getYimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2) - Offset.m3602getYimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point), Offset.m3601getXimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2) - Offset.m3601getXimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point));
                float f = Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(9));
                Path Path = AndroidPath_androidKt.Path();
                Path.moveTo(Offset.m3601getXimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2), Offset.m3602getYimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2));
                double d = fAtan2 - 0.5f;
                Path.lineTo(Offset.m3601getXimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2) - (((float) Math.cos(d)) * f), Offset.m3602getYimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2) - (((float) Math.sin(d)) * f));
                double d2 = fAtan2 + 0.5f;
                Path.lineTo(Offset.m3601getXimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2) - (((float) Math.cos(d2)) * f), Offset.m3602getYimpl(jInvoke$lambda$5$lambda$4$lambda$3$lambda$2$point2) - (f * ((float) Math.sin(d2))));
                Path.close();
                DrawScope.m4388drawPathLG529CI$default(Canvas, Path, mikaColors.getBad(), 0.0f, null, null, 0, 60, null);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-911320625, i2, -1, "com.wangzan101.mika.task.ui.FittedPlaybackImage.<anonymous> (TaskPlaybackScreen.kt:244)");
            }
            float width = this.$bitmap.getWidth() / this.$bitmap.getHeight();
            float fM6316unboximpl = ((Dp) ComparisonsKt.minOf(Dp.m6300boximpl(BoxWithConstraints.mo592getMaxWidthD9Ej5fM()), Dp.m6300boximpl(Dp.m6302constructorimpl(BoxWithConstraints.mo591getMaxHeightD9Ej5fM() * width)))).m6316unboximpl();
            Modifier modifierTestTag = TestTagKt.testTag(ClipKt.clip(SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, fM6316unboximpl, Dp.m6302constructorimpl(fM6316unboximpl / width)), MikaShapes.INSTANCE.getTile()), "playback-image");
            ImageBitmap imageBitmap = this.$bitmap;
            final PlaybackMark playbackMark = this.$mark;
            final MikaColors mikaColors = this.$c;
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
            ImageKt.m294Image5hnEew(imageBitmap, StringResources_androidKt.stringResource(R.string.playback_image, composer, 0), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer, 24960, 232);
            if (playbackMark == null || !playbackMark.valid()) {
                playbackMark = null;
            }
            composer.startReplaceGroup(1997581850);
            if (playbackMark != null) {
                Modifier modifierTestTag2 = TestTagKt.testTag(boxScopeInstance.matchParentSize(Modifier.INSTANCE), "playback-mark-" + playbackMark.getKind());
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(playbackMark) | composer.changed(mikaColors);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$FittedPlaybackImage$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TaskPlaybackScreenKt.AnonymousClass1.invoke$lambda$5$lambda$4$lambda$3$lambda$2(playbackMark, mikaColors, (DrawScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                CanvasKt.Canvas(modifierTestTag2, (Function1) objRememberedValue, composer, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final String stepLabel(PlaybackStep playbackStep, Composer composer, int i) {
        composer.startReplaceGroup(-251400352);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-251400352, i, -1, "com.wangzan101.mika.task.ui.stepLabel (TaskPlaybackScreen.kt:58)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new ToolLabels(TaskToolsKt.knownTools(), null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        ToolLabels toolLabels = (ToolLabels) objRememberedValue;
        composer.endReplaceGroup();
        String tool = playbackStep.getTool();
        String strLabel = tool != null ? toolLabels.label(tool) : null;
        if (strLabel == null) {
            strLabel = StringResources_androidKt.stringResource(R.string.step_number, new Object[]{Integer.valueOf(playbackStep.getStep())}, composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strLabel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> playbackGestures$lambda$26(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Integer, Unit> playbackGestures$lambda$27(State<? extends Function1<? super Integer, Unit>> state) {
        return (Function1) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> AnimatedPlaybackImage$lambda$32(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }
}
