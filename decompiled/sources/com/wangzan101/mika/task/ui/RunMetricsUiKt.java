package com.wangzan101.mika.task.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunMetricsStore;
import com.wangzan101.mika.core.run.record.RunStats;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: RunMetricsUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001ag\u0010\u000b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\u001e\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bH\u0002\u001a\u001e\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bH\u0002¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u0012\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001bX\u008a\u0084\u0002"}, d2 = {"RunMetricsSummary", "", "m", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "(Lcom/wangzan101/mika/core/run/record/RunMetrics;Landroidx/compose/runtime/Composer;I)V", "RunStatsScreen", "store", "Lcom/wangzan101/mika/core/run/record/RunMetricsStore;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/core/run/record/RunMetricsStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RunStatsContent", "stats", "Lcom/wangzan101/mika/core/run/record/RunStats;", "range", "", "onRange", "Lkotlin/Function1;", "onCopy", "onShare", "loaded", "", "(Lcom/wangzan101/mika/core/run/record/RunStats;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "copyJson", "context", "Landroid/content/Context;", "list", "", "shareJson", "app_release", AbstractCircuitBreaker.PROPERTY_NAME, McpCategory.ALL}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunMetricsUiKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunMetricsSummary$lambda$8(RunMetrics runMetrics, int i, Composer composer, int i2) {
        RunMetricsSummary(runMetrics, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunStatsContent$lambda$29(RunStats runStats, int i, Function1 function1, Function0 function0, Function0 function2, Function0 function3, boolean z, int i2, int i3, Composer composer, int i4) {
        RunStatsContent(runStats, i, function1, function0, function2, function3, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunStatsScreen$lambda$28(RunMetricsStore runMetricsStore, Function0 function0, int i, Composer composer, int i2) {
        RunStatsScreen(runMetricsStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RunMetricsSummary(final RunMetrics m, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(m, "m");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1217000840);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(m) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1217000840, i2, -1, "com.wangzan101.mika.task.ui.RunMetricsSummary (RunMetricsUi.kt:135)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunMetricsUiKt.RunMetricsSummary$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunMetricsUiKt.RunMetricsSummary$lambda$5$lambda$4(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, roleM5590boximpl, (Function0) objRememberedValue2, 3, null), "run-metrics-summary");
            float f = 16;
            float f2 = 10;
            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(modifierTestTag, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR0);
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
            Composer composer3 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(RunMetricsCopy.INSTANCE.summaryLine(m), (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer3, 0, 1572864, 65530);
            TextKt.m2375Text4IGK_g(RunMetricsSummary$lambda$2(mutableState) ? UiTextKt.tr(R.string.collapse, new Object[0]) : UiTextKt.tr(R.string.metrics_where_time, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 48, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (RunMetricsSummary$lambda$2(mutableState)) {
                Iterator<T> it = RunMetricsCopy.INSTANCE.breakdown(m).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    String str = (String) pair.component1();
                    final String str2 = (String) pair.component2();
                    Composer composer4 = composer3;
                    RowsKt.m9161ListRowkE2Emc(null, str, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-434994493, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunMetricsSummary$3$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                            invoke(rowScope, composer5, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer5, int i3) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i3 & 17) == 16 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-434994493, i3, -1, "com.wangzan101.mika.task.ui.RunMetricsSummary.<anonymous>.<anonymous> (RunMetricsUi.kt:145)");
                            }
                            RowsKt.RowValue(str2, null, composer5, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer4, 54), composer4, 6, 3072, 8188);
                    composer3 = composer4;
                }
            }
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunMetricsUiKt.RunMetricsSummary$lambda$8(m, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RunMetricsSummary$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean RunMetricsSummary$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void RunMetricsSummary$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunMetricsSummary$lambda$5$lambda$4(MutableState mutableState) {
        RunMetricsSummary$lambda$3(mutableState, !RunMetricsSummary$lambda$2(mutableState));
        return Unit.INSTANCE;
    }

    public static final void RunStatsScreen(final RunMetricsStore store, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        List<RunMetrics> listTakeLast;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1195303501);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1195303501, i3, -1, "com.wangzan101.mika.task.ui.RunStatsScreen (RunMetricsUi.kt:150)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunMetricsUiKt.RunStatsScreen$lambda$10$lambda$9();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(store);
            RunMetricsUiKt$RunStatsScreen$all$2$1 runMetricsUiKt$RunStatsScreen$all$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            RunStats runStatsOf = null;
            if (zChangedInstance || runMetricsUiKt$RunStatsScreen$all$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                runMetricsUiKt$RunStatsScreen$all$2$1RememberedValue = new RunMetricsUiKt$RunStatsScreen$all$2$1(store, null);
                composerStartRestartGroup.updateRememberedValue(runMetricsUiKt$RunStatsScreen$all$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState((Object) null, store, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) runMetricsUiKt$RunStatsScreen$all$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6);
            List<RunMetrics> listRunStatsScreen$lambda$14 = RunStatsScreen$lambda$14(stateProduceState);
            int iRunStatsScreen$lambda$11 = RunStatsScreen$lambda$11(mutableIntState);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(listRunStatsScreen$lambda$14) | composerStartRestartGroup.changed(iRunStatsScreen$lambda$11);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                List<RunMetrics> listRunStatsScreen$lambda$15 = RunStatsScreen$lambda$14(stateProduceState);
                if (listRunStatsScreen$lambda$15 != null) {
                    Integer num = RunMetricsCopy.INSTANCE.getRANGES().get(RunStatsScreen$lambda$11(mutableIntState));
                    if (num != null && (listTakeLast = CollectionsKt.takeLast(listRunStatsScreen$lambda$15, num.intValue())) != null) {
                        listRunStatsScreen$lambda$15 = listTakeLast;
                    }
                    objRememberedValue2 = listRunStatsScreen$lambda$15;
                } else {
                    objRememberedValue2 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final List<RunMetrics> list = (List) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(list);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                if (list != null) {
                    List<RunMetrics> list2 = !list.isEmpty() ? list : null;
                    if (list2 != null) {
                        runStatsOf = RunStats.INSTANCE.of(list2);
                    }
                }
                composerStartRestartGroup.updateRememberedValue(runStatsOf);
                objRememberedValue3 = runStatsOf;
            }
            RunStats runStats = (RunStats) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            int iRunStatsScreen$lambda$12 = RunStatsScreen$lambda$11(mutableIntState);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(mutableIntState);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunMetricsUiKt.RunStatsScreen$lambda$21$lambda$20(mutableIntState, ((Integer) obj).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function1 function1 = (Function1) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunMetricsUiKt.RunStatsScreen$lambda$24$lambda$23(list, context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Function0 function0 = (Function0) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunMetricsUiKt.RunStatsScreen$lambda$27$lambda$26(list, context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            Function0 function2 = (Function0) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            RunStatsContent(runStats, iRunStatsScreen$lambda$12, function1, function0, function2, onBack, RunStatsScreen$lambda$14(stateProduceState) != null, composerStartRestartGroup, (i3 << 12) & 458752, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunMetricsUiKt.RunStatsScreen$lambda$28(store, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState RunStatsScreen$lambda$10$lambda$9() {
        return SnapshotIntStateKt.mutableIntStateOf(1);
    }

    private static final int RunStatsScreen$lambda$11(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunStatsScreen$lambda$21$lambda$20(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunStatsScreen$lambda$24$lambda$23(List list, Context context) {
        if (list != null) {
            copyJson(context, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunStatsScreen$lambda$27$lambda$26(List list, Context context) {
        if (list != null) {
            shareJson(context, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x014a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0155  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void RunStatsContent(final RunStats runStats, final int i, final Function1<? super Integer, Unit> onRange, final Function0<Unit> onCopy, final Function0<Unit> onShare, final Function0<Unit> onBack, boolean z, Composer composer, final int i2, final int i3) {
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        Composer composer2;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onRange, "onRange");
        Intrinsics.checkNotNullParameter(onCopy, "onCopy");
        Intrinsics.checkNotNullParameter(onShare, "onShare");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1708552723);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(runStats) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onRange) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onCopy) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onShare) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onBack) ? 131072 : 65536;
        }
        int i6 = i3 & 64;
        if (i6 == 0) {
            if ((1572864 & i2) == 0) {
                z2 = z;
                i4 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
            }
            i5 = i4;
            if ((599187 & i5) == 599186 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1708552723, i5, -1, "com.wangzan101.mika.task.ui.RunStatsContent (RunMetricsUi.kt:174)");
                }
                final boolean z5 = z3;
                composer2 = composerStartRestartGroup;
                PageKt.PageScaffold(RunMetricsCopy.INSTANCE.getSTATS_TITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-398988794, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i7) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i7 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-398988794, i7, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous> (RunMetricsUi.kt:176)");
                        }
                        List<String> range_labels = RunMetricsCopy.INSTANCE.getRANGE_LABELS();
                        int i8 = i;
                        Function1<Integer, Unit> function1 = onRange;
                        List<Integer> ranges = RunMetricsCopy.INSTANCE.getRANGES();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ranges, 10));
                        for (Object obj : ranges) {
                            if (obj == null) {
                                obj = McpCategory.ALL;
                            }
                            arrayList.add("run-stats-range-" + obj);
                        }
                        ControlsKt.SegmentedControl(range_labels, i8, function1, null, arrayList, composer3, 0, 8);
                        if (!z5) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.startReplaceGroup(-1176135403);
                        if (runStats == null) {
                            PagePartsKt.EmptyNote(RunMetricsCopy.INSTANCE.getSTATS_EMPTY(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(48), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer3.endReplaceGroup();
                            return;
                        }
                        composer3.endReplaceGroup();
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_overview, new Object[0]), null, composer3, 0, 2);
                        final RunStats runStats2 = runStats;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2135621741, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2135621741, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:183)");
                                }
                                int i10 = 0;
                                for (Object obj2 : RunMetricsCopy.INSTANCE.statsRows(runStats2)) {
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Pair pair = (Pair) obj2;
                                    String str = (String) pair.component1();
                                    final String str2 = (String) pair.component2();
                                    RowsKt.m9161ListRowkE2Emc(null, str, null, i10 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1687682993, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsContent$1$2$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                            invoke(rowScope, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer5, int i12) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i12 & 17) == 16 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1687682993, i12, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:183)");
                                            }
                                            RowsKt.RowValue(str2, null, composer5, 0, 2);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer4, 54), composer4, 6, 3072, 8180);
                                    i10 = i11;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_time_split, new Object[0]), null, composer3, 0, 2);
                        final RunStats runStats3 = runStats;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1078277316, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1078277316, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:185)");
                                }
                                int i10 = 0;
                                for (Object obj2 : RunMetricsCopy.INSTANCE.splitRows(runStats3)) {
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Pair pair = (Pair) obj2;
                                    String str = (String) pair.component1();
                                    final String str2 = (String) pair.component2();
                                    RowsKt.m9161ListRowkE2Emc(null, str, null, i10 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-105870088, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsContent$1$3$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                            invoke(rowScope, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer5, int i12) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i12 & 17) == 16 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-105870088, i12, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:185)");
                                            }
                                            RowsKt.RowValue(str2, null, composer5, 0, 2);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer4, 54), composer4, 6, 3072, 8180);
                                    i10 = i11;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_export, new Object[0]), null, composer3, 0, 2);
                        final RunStats runStats4 = runStats;
                        final Function0<Unit> function0 = onCopy;
                        final Function0<Unit> function2 = onShare;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(103955419, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(103955419, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:188)");
                                }
                                RowsKt.m9161ListRowkE2Emc(null, UiTextKt.trPlural(R.plurals.metrics_summary_of, runStats4.getRuns(), new Object[0]), null, true, 0L, null, null, null, 0L, null, null, 0, UiTextKt.tr(R.string.metrics_summary_sub, new Object[0]), null, composer4, 3078, 0, 12276);
                                final Function0<Unit> function3 = function0;
                                final Function0<Unit> function4 = function2;
                                PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-766239636, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.4.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                        invoke(composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer5, int i10) {
                                        if ((i10 & 3) == 2 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-766239636, i10, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:190)");
                                        }
                                        ControlsKt.MikaButton(RunMetricsCopy.INSTANCE.getCOPY(), function3, TestTagKt.testTag(Modifier.INSTANCE, "run-stats-copy"), null, ButtonSize.Small, false, composer5, 24960, 40);
                                        ControlsKt.MikaButton(RunMetricsCopy.INSTANCE.getSHARE(), function4, TestTagKt.testTag(Modifier.INSTANCE, "run-stats-share"), ButtonKind.Tonal, ButtonSize.Small, false, composer5, 28032, 32);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 48, 1);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(RunMetricsCopy.INSTANCE.getSTATS_NOTE(), null, 0L, composer3, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composer2, ((i5 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RunMetricsUiKt.RunStatsContent$lambda$29(runStats, i, onRange, onCopy, onShare, onBack, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 1572864;
        z2 = z;
        i5 = i4;
        if ((599187 & i5) == 599186) {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1708552723, i5, -1, "com.wangzan101.mika.task.ui.RunStatsContent (RunMetricsUi.kt:174)");
            }
            final boolean z6 = z3;
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(RunMetricsCopy.INSTANCE.getSTATS_TITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-398988794, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i7) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i7 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-398988794, i7, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous> (RunMetricsUi.kt:176)");
                    }
                    List<String> range_labels = RunMetricsCopy.INSTANCE.getRANGE_LABELS();
                    int i8 = i;
                    Function1<Integer, Unit> function1 = onRange;
                    List<Integer> ranges = RunMetricsCopy.INSTANCE.getRANGES();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ranges, 10));
                    for (Object obj : ranges) {
                        if (obj == null) {
                            obj = McpCategory.ALL;
                        }
                        arrayList.add("run-stats-range-" + obj);
                    }
                    ControlsKt.SegmentedControl(range_labels, i8, function1, null, arrayList, composer3, 0, 8);
                    if (!z6) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.startReplaceGroup(-1176135403);
                    if (runStats == null) {
                        PagePartsKt.EmptyNote(RunMetricsCopy.INSTANCE.getSTATS_EMPTY(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(48), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer3.endReplaceGroup();
                        return;
                    }
                    composer3.endReplaceGroup();
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_overview, new Object[0]), null, composer3, 0, 2);
                    final RunStats runStats2 = runStats;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2135621741, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2135621741, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:183)");
                            }
                            int i10 = 0;
                            for (Object obj2 : RunMetricsCopy.INSTANCE.statsRows(runStats2)) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Pair pair = (Pair) obj2;
                                String str = (String) pair.component1();
                                final String str2 = (String) pair.component2();
                                RowsKt.m9161ListRowkE2Emc(null, str, null, i10 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1687682993, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsContent$1$2$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                        invoke(rowScope, composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer5, int i12) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i12 & 17) == 16 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1687682993, i12, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:183)");
                                        }
                                        RowsKt.RowValue(str2, null, composer5, 0, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 6, 3072, 8180);
                                i10 = i11;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_time_split, new Object[0]), null, composer3, 0, 2);
                    final RunStats runStats3 = runStats;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1078277316, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1078277316, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:185)");
                            }
                            int i10 = 0;
                            for (Object obj2 : RunMetricsCopy.INSTANCE.splitRows(runStats3)) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Pair pair = (Pair) obj2;
                                String str = (String) pair.component1();
                                final String str2 = (String) pair.component2();
                                RowsKt.m9161ListRowkE2Emc(null, str, null, i10 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-105870088, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsContent$1$3$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                        invoke(rowScope, composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer5, int i12) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i12 & 17) == 16 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-105870088, i12, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:185)");
                                        }
                                        RowsKt.RowValue(str2, null, composer5, 0, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 6, 3072, 8180);
                                i10 = i11;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_export, new Object[0]), null, composer3, 0, 2);
                    final RunStats runStats4 = runStats;
                    final Function0<Unit> function0 = onCopy;
                    final Function0<Unit> function2 = onShare;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(103955419, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(103955419, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:188)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, UiTextKt.trPlural(R.plurals.metrics_summary_of, runStats4.getRuns(), new Object[0]), null, true, 0L, null, null, null, 0L, null, null, 0, UiTextKt.tr(R.string.metrics_summary_sub, new Object[0]), null, composer4, 3078, 0, 12276);
                            final Function0<Unit> function3 = function0;
                            final Function0<Unit> function4 = function2;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-766239636, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.4.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                    invoke(composer5, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer5, int i10) {
                                    if ((i10 & 3) == 2 && composer5.getSkipping()) {
                                        composer5.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-766239636, i10, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:190)");
                                    }
                                    ControlsKt.MikaButton(RunMetricsCopy.INSTANCE.getCOPY(), function3, TestTagKt.testTag(Modifier.INSTANCE, "run-stats-copy"), null, ButtonSize.Small, false, composer5, 24960, 40);
                                    ControlsKt.MikaButton(RunMetricsCopy.INSTANCE.getSHARE(), function4, TestTagKt.testTag(Modifier.INSTANCE, "run-stats-share"), ButtonKind.Tonal, ButtonSize.Small, false, composer5, 28032, 32);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer4, 54), composer4, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(RunMetricsCopy.INSTANCE.getSTATS_NOTE(), null, 0L, composer3, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, ((i5 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        } else {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1708552723, i5, -1, "com.wangzan101.mika.task.ui.RunStatsContent (RunMetricsUi.kt:174)");
            }
            final boolean z7 = z3;
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(RunMetricsCopy.INSTANCE.getSTATS_TITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-398988794, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i7) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i7 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-398988794, i7, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous> (RunMetricsUi.kt:176)");
                    }
                    List<String> range_labels = RunMetricsCopy.INSTANCE.getRANGE_LABELS();
                    int i8 = i;
                    Function1<Integer, Unit> function1 = onRange;
                    List<Integer> ranges = RunMetricsCopy.INSTANCE.getRANGES();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ranges, 10));
                    for (Object obj : ranges) {
                        if (obj == null) {
                            obj = McpCategory.ALL;
                        }
                        arrayList.add("run-stats-range-" + obj);
                    }
                    ControlsKt.SegmentedControl(range_labels, i8, function1, null, arrayList, composer3, 0, 8);
                    if (!z7) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.startReplaceGroup(-1176135403);
                    if (runStats == null) {
                        PagePartsKt.EmptyNote(RunMetricsCopy.INSTANCE.getSTATS_EMPTY(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(48), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer3.endReplaceGroup();
                        return;
                    }
                    composer3.endReplaceGroup();
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_overview, new Object[0]), null, composer3, 0, 2);
                    final RunStats runStats2 = runStats;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2135621741, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2135621741, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:183)");
                            }
                            int i10 = 0;
                            for (Object obj2 : RunMetricsCopy.INSTANCE.statsRows(runStats2)) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Pair pair = (Pair) obj2;
                                String str = (String) pair.component1();
                                final String str2 = (String) pair.component2();
                                RowsKt.m9161ListRowkE2Emc(null, str, null, i10 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1687682993, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsContent$1$2$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                        invoke(rowScope, composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer5, int i12) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i12 & 17) == 16 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1687682993, i12, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:183)");
                                        }
                                        RowsKt.RowValue(str2, null, composer5, 0, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 6, 3072, 8180);
                                i10 = i11;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_time_split, new Object[0]), null, composer3, 0, 2);
                    final RunStats runStats3 = runStats;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1078277316, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1078277316, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:185)");
                            }
                            int i10 = 0;
                            for (Object obj2 : RunMetricsCopy.INSTANCE.splitRows(runStats3)) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Pair pair = (Pair) obj2;
                                String str = (String) pair.component1();
                                final String str2 = (String) pair.component2();
                                RowsKt.m9161ListRowkE2Emc(null, str, null, i10 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-105870088, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsContent$1$3$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                        invoke(rowScope, composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer5, int i12) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i12 & 17) == 16 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-105870088, i12, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:185)");
                                        }
                                        RowsKt.RowValue(str2, null, composer5, 0, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 6, 3072, 8180);
                                i10 = i11;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.metrics_export, new Object[0]), null, composer3, 0, 2);
                    final RunStats runStats4 = runStats;
                    final Function0<Unit> function0 = onCopy;
                    final Function0<Unit> function2 = onShare;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(103955419, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(103955419, i9, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous> (RunMetricsUi.kt:188)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, UiTextKt.trPlural(R.plurals.metrics_summary_of, runStats4.getRuns(), new Object[0]), null, true, 0L, null, null, null, 0L, null, null, 0, UiTextKt.tr(R.string.metrics_summary_sub, new Object[0]), null, composer4, 3078, 0, 12276);
                            final Function0<Unit> function3 = function0;
                            final Function0<Unit> function4 = function2;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-766239636, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt.RunStatsContent.1.4.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                    invoke(composer5, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer5, int i10) {
                                    if ((i10 & 3) == 2 && composer5.getSkipping()) {
                                        composer5.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-766239636, i10, -1, "com.wangzan101.mika.task.ui.RunStatsContent.<anonymous>.<anonymous>.<anonymous> (RunMetricsUi.kt:190)");
                                    }
                                    ControlsKt.MikaButton(RunMetricsCopy.INSTANCE.getCOPY(), function3, TestTagKt.testTag(Modifier.INSTANCE, "run-stats-copy"), null, ButtonSize.Small, false, composer5, 24960, 40);
                                    ControlsKt.MikaButton(RunMetricsCopy.INSTANCE.getSHARE(), function4, TestTagKt.testTag(Modifier.INSTANCE, "run-stats-share"), ButtonKind.Tonal, ButtonSize.Small, false, composer5, 28032, 32);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer4, 54), composer4, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(RunMetricsCopy.INSTANCE.getSTATS_NOTE(), null, 0L, composer3, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, ((i5 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunMetricsUiKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunMetricsUiKt.RunStatsContent$lambda$29(runStats, i, onRange, onCopy, onShare, onBack, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void copyJson(Context context, List<RunMetrics> list) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText(RunMetricsCopy.INSTANCE.getSTATS_TITLE(), RunMetricsStore.INSTANCE.export(list)));
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Toast.makeText(context, Result.m9756isSuccessimpl(objM9749constructorimpl) ? RunMetricsCopy.INSTANCE.copied(list.size()) : RunMetricsCopy.INSTANCE.getEXPORT_FAILED(), 0).show();
    }

    private static final void shareJson(Context context, List<RunMetrics> list) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", RunMetricsStore.INSTANCE.export(list));
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            context.startActivity(Intent.createChooser(intentPutExtra, RunMetricsCopy.INSTANCE.getSTATS_TITLE()));
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            Toast.makeText(context, RunMetricsCopy.INSTANCE.getEXPORT_FAILED(), 0).show();
        }
    }

    private static final List<RunMetrics> RunStatsScreen$lambda$14(State<? extends List<RunMetrics>> state) {
        return state.getValue();
    }
}
