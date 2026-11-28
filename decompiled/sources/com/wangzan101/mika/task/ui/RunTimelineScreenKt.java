package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.chat.ui.ChatTokensCopy;
import com.wangzan101.mika.core.model.usage.DeepSeekCost;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.UsageCopy;
import com.wangzan101.mika.ui.MarkdownModel;
import com.wangzan101.mika.ui.MarkdownTextKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.StepLineKt;
import com.wangzan101.mika.ui.components.StepState;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaMotion;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: RunTimelineScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0007¢\u0006\u0002\u0010\b\u001a+\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0003¢\u0006\u0002\u0010\u000f\u001a\u001d\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u0011\u001a!\u0010\u0012\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0017\u001a-\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H\u0003¢\u0006\u0002\u0010\"\u001a%\u0010#\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0003¢\u0006\u0002\u0010&\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006'²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010-X\u008a\u0084\u0002"}, d2 = {"LIVE_REFRESH_MS", "", "RunTimelineScreen", "", "vm", "Lcom/wangzan101/mika/task/ui/RunTimelineViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/task/ui/RunTimelineViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "HeaderGroup", "h", "Lcom/wangzan101/mika/task/ui/TimelineHeader;", "stepCount", "", "onExport", "(Lcom/wangzan101/mika/task/ui/TimelineHeader;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ResultSummaryCard", "(Lcom/wangzan101/mika/task/ui/TimelineHeader;ILandroidx/compose/runtime/Composer;I)V", "SummaryStat", "Landroidx/compose/foundation/layout/RowScope;", "label", "", "value", "(Landroidx/compose/foundation/layout/RowScope;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "TimelineRow", "s", "Lcom/wangzan101/mika/task/ui/TimelineStep;", "first", "", "last", "(Lcom/wangzan101/mika/task/ui/TimelineStep;ZZLcom/wangzan101/mika/task/ui/RunTimelineViewModel;Landroidx/compose/runtime/Composer;I)V", "TagChip", "t", "Lcom/wangzan101/mika/task/ui/Tag;", "(Lcom/wangzan101/mika/task/ui/Tag;Landroidx/compose/runtime/Composer;I)V", "Shot", "id", "step", "(Lcom/wangzan101/mika/task/ui/RunTimelineViewModel;IILandroidx/compose/runtime/Composer;I)V", "app_release", "ui", "Lcom/wangzan101/mika/task/ui/TimelineUi;", "more", AbstractCircuitBreaker.PROPERTY_NAME, "image", "Landroidx/compose/ui/graphics/ImageBitmap;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunTimelineScreenKt {
    private static final long LIVE_REFRESH_MS = 1000;

    /* JADX INFO: compiled from: RunTimelineScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TileTone.values().length];
            try {
                iArr[TileTone.Ok.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TileTone.Bad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TagTone.values().length];
            try {
                iArr2[TagTone.Ok.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TagTone.Warn.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TagTone.Bad.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderGroup$lambda$9(TimelineHeader timelineHeader, int i, Function0 function0, int i2, Composer composer, int i3) {
        HeaderGroup(timelineHeader, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResultSummaryCard$lambda$10(TimelineHeader timelineHeader, int i, int i2, Composer composer, int i3) {
        ResultSummaryCard(timelineHeader, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunTimelineScreen$lambda$4(RunTimelineViewModel runTimelineViewModel, Function0 function0, int i, Composer composer, int i2) {
        RunTimelineScreen(runTimelineViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Shot$lambda$28(RunTimelineViewModel runTimelineViewModel, int i, int i2, int i3, Composer composer, int i4) {
        Shot(runTimelineViewModel, i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SummaryStat$lambda$12(RowScope rowScope, String str, String str2, int i, Composer composer, int i2) {
        SummaryStat(rowScope, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TagChip$lambda$24(Tag tag, int i, Composer composer, int i2) {
        TagChip(tag, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimelineRow$lambda$23(TimelineStep timelineStep, boolean z, boolean z2, RunTimelineViewModel runTimelineViewModel, int i, Composer composer, int i2) {
        TimelineRow(timelineStep, z, z2, runTimelineViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RunTimelineScreen(final RunTimelineViewModel vm, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(513972048);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(513972048, i2, -1, "com.wangzan101.mika.task.ui.RunTimelineScreen (RunTimelineScreen.kt:91)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            TimelineUi.Loading loading = TimelineUi.Loading.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(vm);
            RunTimelineScreenKt$RunTimelineScreen$ui$2$1 runTimelineScreenKt$RunTimelineScreen$ui$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || runTimelineScreenKt$RunTimelineScreen$ui$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                runTimelineScreenKt$RunTimelineScreen$ui$2$1RememberedValue = new RunTimelineScreenKt$RunTimelineScreen$ui$2$1(vm, null);
                composerStartRestartGroup.updateRememberedValue(runTimelineScreenKt$RunTimelineScreen$ui$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState(loading, vm, (Function2<? super ProduceStateScope<TimelineUi.Loading>, ? super Continuation<? super Unit>, ? extends Object>) runTimelineScreenKt$RunTimelineScreen$ui$2$1RememberedValue, composerStartRestartGroup, ((i2 << 3) & 112) | 6);
            float bottom = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6), composerStartRestartGroup, 0).getBottom();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ActivityResultContracts.CreateDocument createDocument = new ActivityResultContracts.CreateDocument("application/x-ndjson");
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunTimelineScreenKt.RunTimelineScreen$lambda$3$lambda$2(coroutineScope, context, vm, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(-217613486, true, new C17671(onBack, bottom, ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument, (Function1) objRememberedValue2, composerStartRestartGroup, 0), vm, context, stateProduceState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTimelineScreenKt.RunTimelineScreen$lambda$4(vm, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunTimelineScreen$lambda$3$lambda$2(CoroutineScope coroutineScope, Context context, RunTimelineViewModel runTimelineViewModel, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1(context, runTimelineViewModel, uri, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTimelineScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17671 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ float $bottom;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $saveLog;
        final /* synthetic */ State<TimelineUi> $ui$delegate;
        final /* synthetic */ RunTimelineViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        C17671(Function0<Unit> function0, float f, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, RunTimelineViewModel runTimelineViewModel, Context context, State<? extends TimelineUi> state) {
            this.$onBack = function0;
            this.$bottom = f;
            this.$saveLog = managedActivityResultLauncher;
            this.$vm = runTimelineViewModel;
            this.$context = context;
            this.$ui$delegate = state;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(final TimelineUi timelineUi, ManagedActivityResultLauncher managedActivityResultLauncher, final RunTimelineViewModel runTimelineViewModel, Context context, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, "header", null, ComposableLambdaKt.composableLambdaInstance(-402649016, true, new RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$1(timelineUi, managedActivityResultLauncher, runTimelineViewModel, context)), 2, null);
            LazyListScope.item$default(LazyColumn, "trace", null, ComposableLambdaKt.composableLambdaInstance(1453399793, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1453399793, i, -1, "com.wangzan101.mika.task.ui.RunTimelineScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:136)");
                    }
                    RunTraceSectionKt.RunTraceSection(runTimelineViewModel.getRunId(), composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, null);
            if (!((TimelineUi.Ready) timelineUi).getSteps().isEmpty()) {
                LazyListScope.item$default(LazyColumn, "label", null, ComposableLambdaKt.composableLambdaInstance(267857229, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(267857229, i, -1, "com.wangzan101.mika.task.ui.RunTimelineScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:138)");
                        }
                        RowsKt.GroupLabel(UiTextKt.trPlural(R.plurals.timeline_total_steps, ((TimelineUi.Ready) timelineUi).getSteps().size(), new Object[0]), null, composer, 0, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
                LazyListScope.item$default(LazyColumn, "steps", null, ComposableLambdaKt.composableLambdaInstance(907590838, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(907590838, i, -1, "com.wangzan101.mika.task.ui.RunTimelineScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:140)");
                        }
                        final TimelineUi timelineUi2 = timelineUi;
                        final RunTimelineViewModel runTimelineViewModel2 = runTimelineViewModel;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(140574659, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$4.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                invoke(columnScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(140574659, i2, -1, "com.wangzan101.mika.task.ui.RunTimelineScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:141)");
                                }
                                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
                                TimelineUi timelineUi3 = timelineUi2;
                                RunTimelineViewModel runTimelineViewModel3 = runTimelineViewModel2;
                                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                composer2.startReplaceGroup(936273121);
                                TimelineUi.Ready ready = (TimelineUi.Ready) timelineUi3;
                                int i3 = 0;
                                for (Object obj : ready.getSteps()) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    TimelineStep timelineStep = (TimelineStep) obj;
                                    boolean z = true;
                                    boolean z2 = i3 == 0;
                                    if (i3 != CollectionsKt.getLastIndex(ready.getSteps())) {
                                        z = false;
                                    }
                                    RunTimelineScreenKt.TimelineRow(timelineStep, z2, z, runTimelineViewModel3, composer2, 0);
                                    i3 = i4;
                                }
                                composer2.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(BoxScope PageBackground, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-217613486, i, -1, "com.wangzan101.mika.task.ui.RunTimelineScreen.<anonymous> (RunTimelineScreen.kt:118)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Function0<Unit> function0 = this.$onBack;
            float f = this.$bottom;
            final ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$saveLog;
            final RunTimelineViewModel runTimelineViewModel = this.$vm;
            final Context context = this.$context;
            State<TimelineUi> state = this.$ui$delegate;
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
            ControlsKt.m9138TopBar6oU6zVQ(StringResources_androidKt.stringResource(R.string.timeline_title, composer, 0), MikaIcons.INSTANCE.getBack(), function0, StringResources_androidKt.stringResource(R.string.back, composer, 0), false, null, null, 0L, 0L, null, composer, 48, PointerIconCompat.TYPE_TEXT);
            final TimelineUi timelineUiRunTimelineScreen$lambda$1 = RunTimelineScreenKt.RunTimelineScreen$lambda$1(state);
            if (Intrinsics.areEqual(timelineUiRunTimelineScreen$lambda$1, TimelineUi.Loading.INSTANCE)) {
                composer.startReplaceGroup(-616245760);
                composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(timelineUiRunTimelineScreen$lambda$1, TimelineUi.Expired.INSTANCE)) {
                composer.startReplaceGroup(-616244323);
                PagePartsKt.EmptyNote(TimelineUi.INSTANCE.getEXPIRED_TEXT(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(80), 0.0f, 0.0f, 13, null), composer, 48, 0);
                composer.endReplaceGroup();
            } else {
                if (!(timelineUiRunTimelineScreen$lambda$1 instanceof TimelineUi.Ready)) {
                    composer.startReplaceGroup(-616246015);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-616239643);
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                float f2 = 16;
                PaddingValues paddingValuesM679PaddingValuesa9UjIt4 = PaddingKt.m679PaddingValuesa9UjIt4(Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f + Dp.m6302constructorimpl(f2)));
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(timelineUiRunTimelineScreen$lambda$1) | composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(runTimelineViewModel) | composer.changedInstance(context);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RunTimelineScreenKt.C17671.invoke$lambda$2$lambda$1$lambda$0(timelineUiRunTimelineScreen$lambda$1, managedActivityResultLauncher, runTimelineViewModel, context, (LazyListScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default2, null, paddingValuesM679PaddingValuesa9UjIt4, false, null, null, null, false, (Function1) objRememberedValue, composer, 6, 250);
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
    public static final void HeaderGroup(final TimelineHeader timelineHeader, final int i, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(263237777);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(timelineHeader) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(263237777, i4, -1, "com.wangzan101.mika.task.ui.HeaderGroup (RunTimelineScreen.kt:156)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTimelineScreenKt.HeaderGroup$lambda$6$lambda$5();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            ResultSummaryCard(timelineHeader, i, composerStartRestartGroup, i4 & WebSocketProtocol.PAYLOAD_SHORT);
            composerStartRestartGroup.startReplaceGroup(-431556771);
            if (!timelineHeader.getCriteria().isEmpty()) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(915812543, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt.HeaderGroup.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i5) {
                        String strStringResource;
                        boolean z;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i5 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(915812543, i5, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous> (RunTimelineScreen.kt:164)");
                        }
                        float f = 16;
                        float f2 = 13;
                        Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
                        TimelineHeader timelineHeader2 = timelineHeader;
                        MikaColors mikaColors = colors;
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM686paddingqDBjuR0);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        Set<Integer> confirmedIds = timelineHeader2.getConfirmedIds();
                        if (confirmedIds == null) {
                            composer2.startReplaceGroup(1979437971);
                            strStringResource = StringResources_androidKt.stringResource(R.string.timeline_criteria, composer2, 0);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1979440177);
                            strStringResource = StringResources_androidKt.stringResource(R.string.chat_confirmed_goals, new Object[]{Integer.valueOf(confirmedIds.size()), Integer.valueOf(timelineHeader2.getCriteria().size())}, composer2, 0);
                            composer2.endReplaceGroup();
                        }
                        Set<Integer> set = confirmedIds;
                        TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 0, 1572864, 65530);
                        composer2.startReplaceGroup(1979444949);
                        int i6 = 0;
                        for (Object obj : timelineHeader2.getCriteria()) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            String str = (String) obj;
                            Set<Integer> set2 = set;
                            if (set2 != null) {
                                str = (set2.contains(Integer.valueOf(i7)) ? "✓" : "○") + "  " + str;
                                z = true;
                            } else {
                                z = true;
                                if (timelineHeader2.getCriteria().size() > 1) {
                                    str = i7 + ". " + str;
                                }
                            }
                            TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                            set = set2;
                            i6 = i7;
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1707333220, true, new AnonymousClass2(mutableState, timelineHeader, function0, colors), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTimelineScreenKt.HeaderGroup$lambda$9(timelineHeader, i, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState HeaderGroup$lambda$6$lambda$5() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HeaderGroup$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HeaderGroup$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTimelineScreenKt$HeaderGroup$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunTimelineScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ TimelineHeader $h;
        final /* synthetic */ MutableState<Boolean> $more$delegate;
        final /* synthetic */ Function0<Unit> $onExport;

        AnonymousClass2(MutableState<Boolean> mutableState, TimelineHeader timelineHeader, Function0<Unit> function0, MikaColors mikaColors) {
            this.$more$delegate = mutableState;
            this.$h = timelineHeader;
            this.$onExport = function0;
            this.$c = mikaColors;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            RunTimelineScreenKt.HeaderGroup$lambda$8(mutableState, !RunTimelineScreenKt.HeaderGroup$lambda$7(mutableState));
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1707333220, i, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous> (RunTimelineScreen.kt:179)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.timeline_more, composer, 0);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$more$delegate);
            final MutableState<Boolean> mutableState = this.$more$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$HeaderGroup$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTimelineScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final MutableState<Boolean> mutableState2 = this.$more$delegate;
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-511935163, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt.HeaderGroup.2.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                    int i3;
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-511935163, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous> (RunTimelineScreen.kt:180)");
                    }
                    if (RunTimelineScreenKt.HeaderGroup$lambda$7(mutableState2)) {
                        composer2.startReplaceGroup(1951548486);
                        i3 = R.string.collapse;
                    } else {
                        composer2.startReplaceGroup(1951549732);
                        i3 = R.string.expand;
                    }
                    String strStringResource2 = StringResources_androidKt.stringResource(i3, composer2, 0);
                    composer2.endReplaceGroup();
                    RowsKt.RowValue(strStringResource2, null, composer2, 0, 2);
                    RowsKt.RowChevron(composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 6, 3072, 7676);
            if (RunTimelineScreenKt.HeaderGroup$lambda$7(this.$more$delegate)) {
                RunMetrics metrics = this.$h.getMetrics();
                composer.startReplaceGroup(69726177);
                if (metrics != null) {
                    RunMetricsUiKt.RunMetricsSummary(metrics, composer, 0);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                RunMetrics metrics2 = this.$h.getMetrics();
                final DeepSeekCost deepSeekCost = metrics2 != null ? metrics2.getDeepSeekCost() : null;
                composer.startReplaceGroup(69728429);
                if (deepSeekCost != null) {
                    RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.timeline_cost, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-878600977, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$HeaderGroup$2$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-878600977, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:186)");
                            }
                            RowsKt.RowValue(ChatTokensCopy.INSTANCE.cost(deepSeekCost), null, composer2, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6, 3072, 8188);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                Integer stepLimit = this.$h.getStepLimit();
                composer.startReplaceGroup(69733733);
                if (stepLimit != null) {
                    final TimelineHeader timelineHeader = this.$h;
                    final int iIntValue = stepLimit.intValue();
                    RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.timeline_step_limit, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(179484424, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$HeaderGroup$2$5$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(179484424, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:190)");
                            }
                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.timeline_step_limit_value, new Object[]{Integer.valueOf(timelineHeader.getStepsUsed()), Integer.valueOf(iIntValue)}, composer2, 0), null, composer2, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6, 3072, 8188);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                final String persona = this.$h.getPersona();
                composer.startReplaceGroup(69741598);
                if (persona != null) {
                    RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.persona_title, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(618705549, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$HeaderGroup$2$6$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(618705549, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:194)");
                            }
                            RowsKt.RowValue(persona, null, composer2, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6, 3072, 8188);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                Long tokenBudget = this.$h.getTokenBudget();
                composer.startReplaceGroup(69746542);
                if (tokenBudget != null) {
                    final TimelineHeader timelineHeader2 = this.$h;
                    final long jLongValue = tokenBudget.longValue();
                    RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.timeline_token_budget, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(738873505, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$HeaderGroup$2$7$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(738873505, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:198)");
                            }
                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.timeline_token_budget_value, new Object[]{UsageCopy.INSTANCE.tokens(timelineHeader2.getTokensUsed()), UsageCopy.INSTANCE.tokens(jLongValue)}, composer2, 0), null, composer2, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6, 3072, 8188);
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(69755337);
                if (!Intrinsics.areEqual(this.$h.getVerdict(), StringResources_androidKt.stringResource(R.string.verify_none, composer, 0))) {
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.timeline_check, composer, 0);
                    final TimelineHeader timelineHeader3 = this.$h;
                    RowsKt.m9161ListRowkE2Emc(null, strStringResource2, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-415051889, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt.HeaderGroup.2.8
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-415051889, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous> (RunTimelineScreen.kt:201)");
                            }
                            RowsKt.RowValue(timelineHeader3.getVerdict(), null, composer2, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6, 3072, 8188);
                }
                composer.endReplaceGroup();
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.timeline_model_calls, composer, 0);
                final TimelineHeader timelineHeader4 = this.$h;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(2028785546, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt.HeaderGroup.2.9
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2028785546, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous> (RunTimelineScreen.kt:202)");
                        }
                        RowsKt.RowValue(UiTextKt.trPlural(R.plurals.times, timelineHeader4.getModelCalls(), new Object[0]), null, composer2, 0, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 8188);
                composer.startReplaceGroup(69764412);
                if (!this.$h.getUsedMemory().isEmpty()) {
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.timeline_memory_used, composer, 0);
                    final TimelineHeader timelineHeader5 = this.$h;
                    RowsKt.m9161ListRowkE2Emc(null, strStringResource4, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1235819528, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt.HeaderGroup.2.10
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1235819528, i2, -1, "com.wangzan101.mika.task.ui.HeaderGroup.<anonymous>.<anonymous> (RunTimelineScreen.kt:204)");
                            }
                            RowsKt.RowValue(UiTextKt.trPlural(R.plurals.items, timelineHeader5.getUsedMemory().size(), new Object[0]), null, composer2, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6, 3072, 8188);
                    float f = 16;
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(8), 2, null);
                    TimelineHeader timelineHeader6 = this.$h;
                    MikaColors mikaColors = this.$c;
                    ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
                    composer.startReplaceGroup(978330713);
                    Iterator<T> it = timelineHeader6.getUsedMemory().iterator();
                    while (it.hasNext()) {
                        TextKt.m2375Text4IGK_g("· " + ((String) it.next()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(3), 0.0f, 0.0f, 13, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                        mikaColors = mikaColors;
                    }
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.timeline_export, composer, 0), null, false, 0L, null, null, null, 0L, this.$onExport, null, 0, StringResources_androidKt.stringResource(R.string.timeline_export_hint, composer, 0), ComposableSingletons$RunTimelineScreenKt.INSTANCE.m8938getLambda$2055155405$app_release(), composer, 6, 3072, 3580);
                float f2 = 16;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.timeline_timing_note, composer, 0), PaddingKt.m686paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(12)), this.$c.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65528);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void ResultSummaryCard(final TimelineHeader timelineHeader, final int i, Composer composer, final int i2) {
        int i3;
        ImageVector check;
        Composer composerStartRestartGroup = composer.startRestartGroup(1873110692);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(timelineHeader) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1873110692, i3, -1, "com.wangzan101.mika.task.ui.ResultSummaryCard (RunTimelineScreen.kt:223)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int i4 = WhenMappings.$EnumSwitchMapping$0[timelineHeader.getOutcomeTone().ordinal()];
            if (i4 == 1) {
                check = MikaIcons.INSTANCE.getCheck();
            } else if (i4 == 2) {
                check = MikaIcons.INSTANCE.getClose();
            } else {
                check = MikaIcons.INSTANCE.getInfo();
            }
            final ImageVector imageVector = check;
            composerStartRestartGroup.startReplaceGroup(468086955);
            final String strStringResource = timelineHeader.getRunning() ? StringResources_androidKt.stringResource(R.string.timeline_running, composerStartRestartGroup, 0) : timelineHeader.getOutcome();
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1426222583, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt.ResultSummaryCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i5 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1426222583, i5, -1, "com.wangzan101.mika.task.ui.ResultSummaryCard.<anonymous> (RunTimelineScreen.kt:232)");
                    }
                    float f = 16;
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(14));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    float f2 = 12;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                    TimelineHeader timelineHeader2 = timelineHeader;
                    MikaColors mikaColors = colors;
                    ImageVector imageVector2 = imageVector;
                    String str = strStringResource;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684paddingVpY3zN4);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    Pair<Color, Color> pairColors = timelineHeader2.getOutcomeTone().colors(mikaColors);
                    long jM3852unboximpl = pairColors.component1().m3852unboximpl();
                    long jM3852unboximpl2 = pairColors.component2().m3852unboximpl();
                    Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(36)), jM3852unboximpl, RoundedCornerShapeKt.getCircleShape());
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM237backgroundbw27NRU);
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
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(imageVector2, (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), jM3852unboximpl2, composer2, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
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
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer2, 0, 1572864, 65530);
                    composer2.startReplaceGroup(783653840);
                    if (!StringsKt.isBlank(timelineHeader2.getGoal())) {
                        TextKt.m2375Text4IGK_g(MarkdownModel.INSTANCE.toPlainText(timelineHeader2.getGoal()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1575984, 55288);
                    }
                    composer2.endReplaceGroup();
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
                    BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl((float) 0.5d)), colors.getHair(), null, 2, null), composer2, 0);
                    Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
                    TimelineHeader timelineHeader3 = timelineHeader;
                    int i6 = i;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM684paddingVpY3zN5);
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
                    Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.timeline_duration, composer2, 0);
                    String duration = timelineHeader3.getDuration();
                    if (duration == null) {
                        duration = "—";
                    }
                    RunTimelineScreenKt.SummaryStat(rowScopeInstance2, strStringResource2, duration, composer2, 6);
                    RunTimelineScreenKt.SummaryStat(rowScopeInstance2, StringResources_androidKt.stringResource(R.string.metrics_steps, composer2, 0), String.valueOf(i6), composer2, 6);
                    RunTimelineScreenKt.SummaryStat(rowScopeInstance2, UsageCopy.UNIT, UsageCopy.INSTANCE.tokens(timelineHeader3.getTokensUsed()), composer2, 54);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTimelineScreenKt.ResultSummaryCard$lambda$10(timelineHeader, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SummaryStat(final RowScope rowScope, String str, final String str2, Composer composer, int i) {
        int i2;
        Composer composer2;
        final int i3;
        final String str3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1333692250);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1333692250, i4, -1, "com.wangzan101.mika.task.ui.SummaryStat (RunTimelineScreen.kt:259)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            i3 = i;
            str3 = str;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, (i4 >> 3) & 14, 1572864, 65530);
            TextKt.m2375Text4IGK_g(str2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer2, ((i4 >> 6) & 14) | 48, 1575936, 57336);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str;
            composer2 = composerStartRestartGroup;
            i3 = i;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTimelineScreenKt.SummaryStat$lambda$12(rowScope, str3, str2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void TimelineRow(final TimelineStep timelineStep, final boolean z, final boolean z2, final RunTimelineViewModel runTimelineViewModel, Composer composer, final int i) {
        boolean z3;
        String strJoinToString$default;
        String strJoinToString$default2;
        Modifier.Companion companionM271clickableXHw0xAI$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1630092304);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(timelineStep) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(runTimelineViewModel) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1630092304, i2, -1, "com.wangzan101.mika.task.ui.TimelineRow (RunTimelineScreen.kt:269)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = {Integer.valueOf(timelineStep.getStep())};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTimelineScreenKt.TimelineRow$lambda$14$lambda$13();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            final Integer screenshotId = timelineStep.getScreenshotId();
            String result = timelineStep.getResult();
            composerStartRestartGroup.startReplaceGroup(1144368616);
            Boolean boolValueOf = result == null ? null : Boolean.valueOf(StringsKt.startsWith$default(result, StringResources_androidKt.stringResource(R.string.result_error_prefix, composerStartRestartGroup, 0), false, 2, (Object) null));
            composerStartRestartGroup.endReplaceGroup();
            final boolean zAreEqual = Intrinsics.areEqual((Object) boolValueOf, (Object) true);
            final boolean z4 = (timelineStep.getSaid().length() <= 0 && timelineStep.getActivities().isEmpty() && timelineStep.getTags().isEmpty() && screenshotId == null) ? false : true;
            List<TimelineActivity> activities = timelineStep.getActivities();
            ArrayList arrayList = new ArrayList();
            for (Object obj : activities) {
                if (Intrinsics.areEqual(((TimelineActivity) obj).getKind(), "mcp")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((TimelineActivity) it.next()).getLabel());
            }
            List listDistinct = CollectionsKt.distinct(arrayList3);
            if (listDistinct.isEmpty()) {
                String strJoinToString$default3 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{timelineStep.getTool(), timelineStep.getDetail()}), " · ", null, null, 0, null, null, 62, null);
                if (strJoinToString$default3.length() == 0) {
                    TimelineActivity timelineActivity = (TimelineActivity) CollectionsKt.firstOrNull((List) timelineStep.getActivities());
                    if (timelineActivity != null) {
                        z3 = true;
                        strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{timelineActivity.getLabel(), timelineActivity.getTarget()}), " · ", null, null, 0, null, null, 62, null);
                    } else {
                        z3 = true;
                        strJoinToString$default2 = null;
                    }
                    strJoinToString$default3 = strJoinToString$default2 == null ? "" : strJoinToString$default2;
                } else {
                    z3 = true;
                }
                strJoinToString$default = strJoinToString$default3;
            } else {
                strJoinToString$default = CollectionsKt.joinToString$default(listDistinct, " · ", null, null, 0, null, null, 62, null);
                z3 = true;
            }
            StepState stepState = zAreEqual ? StepState.Failed : StepState.Done;
            Modifier.Companion companion = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1144390158);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (z4) {
                Modifier.Companion companion3 = companion2;
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RunTimelineScreenKt.TimelineRow$lambda$22$lambda$21(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion3, false, null, null, (Function0) objRememberedValue2, 7, null);
            } else {
                companionM271clickableXHw0xAI$default = companion2;
            }
            composerStartRestartGroup.endReplaceGroup();
            final String str = strJoinToString$default;
            StepLineKt.m9166StepItemWHejsw(stepState, z, z2, companion.then(companionM271clickableXHw0xAI$default), Dp.m6302constructorimpl(20), ComposableLambdaKt.rememberComposableLambda(-1148813905, z3, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt.TimelineRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope StepItem, Composer composer2, int i3) {
                    int i4;
                    final TimelineStep timelineStep2;
                    char c;
                    String label;
                    Pair pair;
                    Intrinsics.checkNotNullParameter(StepItem, "$this$StepItem");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1148813905, i3, -1, "com.wangzan101.mika.task.ui.TimelineRow.<anonymous> (RunTimelineScreen.kt:285)");
                    }
                    float f = 16;
                    float f2 = 11;
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2), 1, null);
                    TimelineStep timelineStep3 = timelineStep;
                    MikaColors mikaColors = colors;
                    boolean z5 = z4;
                    Integer num = screenshotId;
                    RunTimelineViewModel runTimelineViewModel2 = runTimelineViewModel;
                    String str2 = str;
                    boolean z6 = zAreEqual;
                    MutableState<Boolean> mutableState2 = mutableState;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion4);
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
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.step_number, new Object[]{Integer.valueOf(timelineStep3.getStep())}, composer2, 0), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 0, 1572864, 65530);
                    float f3 = 8;
                    TextKt.m2375Text4IGK_g(str2, PaddingKt.m687paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575984, 55288);
                    String result2 = timelineStep3.getResult();
                    composer2.startReplaceGroup(-671323894);
                    if (result2 != null) {
                        composer2.startReplaceGroup(-671322626);
                        if (z6) {
                            pair = TuplesKt.to(Color.m3832boximpl(mikaColors.getBadSoft()), Color.m3832boximpl(mikaColors.getBad()));
                        } else {
                            composer2.startReplaceGroup(1134148774);
                            boolean zAreEqual2 = Intrinsics.areEqual(result2, StringResources_androidKt.stringResource(R.string.result_effective, composer2, 0));
                            composer2.endReplaceGroup();
                            pair = zAreEqual2 ? TuplesKt.to(Color.m3832boximpl(mikaColors.getOkSoft()), Color.m3832boximpl(mikaColors.getOk())) : TuplesKt.to(Color.m3832boximpl(mikaColors.getNeutralSoft()), Color.m3832boximpl(mikaColors.getInk2()));
                        }
                        composer2.endReplaceGroup();
                        TextKt.m2375Text4IGK_g(result2, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), ((Color) pair.component1()).m3852unboximpl(), MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(2)), ((Color) pair.component2()).m3852unboximpl(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 1575936, 57304);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-671304742);
                    if (z5) {
                        i4 = 2;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getChevron(), (String) null, PaddingKt.m687paddingqDBjuR0$default(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), Dp.m6302constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), mikaColors.getInk3(), composer2, 438, 0);
                    } else {
                        i4 = 2;
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    int i5 = i4;
                    TextKt.m2375Text4IGK_g(RunTimelineViewModel.INSTANCE.timingLabel$app_release(timelineStep3.getTiming()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i4), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65528);
                    composer2.startReplaceGroup(-417731815);
                    if (RunTimelineScreenKt.TimelineRow$lambda$15(mutableState2) && z5) {
                        composer2.startReplaceGroup(-417731501);
                        if (timelineStep3.getSaid().length() > 0) {
                            String said = timelineStep3.getSaid();
                            TextStyle caption = MikaType.INSTANCE.getCaption();
                            MarkdownTextKt.MarkdownText(said, caption.m5813copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m5737getColor0d7_KjU() : mikaColors.getInk2(), (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(9), 0.0f, 0.0f, 13, null), false, false, composer2, 384, 24);
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-417725273);
                        for (TimelineActivity timelineActivity2 : timelineStep3.getActivities()) {
                            if (timelineActivity2.getCount() > 1) {
                                c = 0;
                                label = UiTextKt.trPlural(R.plurals.timeline_viewed_times, timelineActivity2.getCount(), new Object[0]);
                            } else {
                                c = 0;
                                label = timelineActivity2.getLabel();
                            }
                            String strEffectLabel = ChatCopy.INSTANCE.effectLabel(timelineActivity2.getEffect());
                            String[] strArr = new String[3];
                            strArr[c] = label;
                            String target = timelineActivity2.getTarget();
                            if (target == null || StringsKt.isBlank(target)) {
                                target = null;
                            }
                            strArr[1] = target;
                            if (StringsKt.isBlank(strEffectLabel)) {
                                strEffectLabel = null;
                            }
                            strArr[i5] = strEffectLabel;
                            TextKt.m2375Text4IGK_g(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(3), 0.0f, 0.0f, 13, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-417709132);
                        if (timelineStep3.getTags().isEmpty()) {
                            timelineStep2 = timelineStep3;
                        } else {
                            float f4 = 6;
                            timelineStep2 = timelineStep3;
                            FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f4), 0.0f, 0.0f, 13, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f4)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-401096473, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$TimelineRow$2$1$3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer3, Integer num2) {
                                    invoke(flowRowScope, composer3, num2.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(FlowRowScope FlowRow, Composer composer3, int i6) {
                                    Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                                    if ((i6 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-401096473, i6, -1, "com.wangzan101.mika.task.ui.TimelineRow.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:320)");
                                    }
                                    Iterator<T> it2 = timelineStep2.getTags().iterator();
                                    while (it2.hasNext()) {
                                        RunTimelineScreenKt.TagChip((Tag) it2.next(), composer3, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 1573302, 56);
                        }
                        composer2.endReplaceGroup();
                        if (num != null) {
                            RunTimelineScreenKt.Shot(runTimelineViewModel2, num.intValue(), timelineStep2.getStep(), composer2, 0);
                        }
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | 221184 | (i2 & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RunTimelineScreenKt.TimelineRow$lambda$23(timelineStep, z, z2, runTimelineViewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TimelineRow$lambda$14$lambda$13() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TimelineRow$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TimelineRow$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimelineRow$lambda$22$lambda$21(MutableState mutableState) {
        TimelineRow$lambda$16(mutableState, !TimelineRow$lambda$15(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TagChip(final Tag tag, Composer composer, final int i) {
        int i2;
        Pair pair;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1050584424);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(tag) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1050584424, i2, -1, "com.wangzan101.mika.task.ui.TagChip (RunTimelineScreen.kt:330)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int i3 = WhenMappings.$EnumSwitchMapping$1[tag.getTone().ordinal()];
            if (i3 == 1) {
                pair = TuplesKt.to(Color.m3832boximpl(colors.getOkSoft()), Color.m3832boximpl(colors.getOk()));
            } else if (i3 == 2) {
                pair = TuplesKt.to(Color.m3832boximpl(colors.getWarnSoft()), Color.m3832boximpl(colors.getWarn()));
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(Color.m3832boximpl(colors.getBadSoft()), Color.m3832boximpl(colors.getBad()));
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(tag.getText(), PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, ((Color) pair.component1()).m3852unboximpl(), MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(2)), ((Color) pair.component2()).m3852unboximpl(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 1572864, 65496);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTimelineScreenKt.TagChip$lambda$24(tag, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Shot(final RunTimelineViewModel runTimelineViewModel, final int i, final int i2, Composer composer, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(1115260788);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(runTimelineViewModel) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1115260788, i4, -1, "com.wangzan101.mika.task.ui.Shot (RunTimelineScreen.kt:345)");
            }
            Integer numValueOf = Integer.valueOf(i);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i5 = i4 & 112;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(runTimelineViewModel) | (i5 == 32);
            RunTimelineScreenKt$Shot$image$2$1 runTimelineScreenKt$Shot$image$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || runTimelineScreenKt$Shot$image$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                runTimelineScreenKt$Shot$image$2$1RememberedValue = new RunTimelineScreenKt$Shot$image$2$1(runTimelineViewModel, i, null);
                composerStartRestartGroup.updateRememberedValue(runTimelineScreenKt$Shot$image$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState((Object) null, numValueOf, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) runTimelineScreenKt$Shot$image$2$1RememberedValue, composerStartRestartGroup, i5 | 6);
            RoundedCornerShape chip = MikaShapes.INSTANCE.getChip();
            ImageBitmap imageBitmapShot$lambda$26 = Shot$lambda$26(stateProduceState);
            if (imageBitmapShot$lambda$26 != null) {
                RoundedCornerShape roundedCornerShape = chip;
                ImageKt.m294Image5hnEew(imageBitmapShot$lambda$26, StringResources_androidKt.stringResource(R.string.timeline_step_screen, new Object[]{Integer.valueOf(i2)}, composerStartRestartGroup, 0), BackgroundKt.m237backgroundbw27NRU(ClipKt.clip(SizeKt.m735widthInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0.0f, Dp.m6302constructorimpl(MikaMotion.PAGE_MS), 1, null), roundedCornerShape), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getFill(), roundedCornerShape), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composerStartRestartGroup = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTimelineScreenKt.Shot$lambda$28(runTimelineViewModel, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimelineUi RunTimelineScreen$lambda$1(State<? extends TimelineUi> state) {
        return state.getValue();
    }

    private static final ImageBitmap Shot$lambda$26(State<? extends ImageBitmap> state) {
        return state.getValue();
    }
}
