package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import com.wangzan101.mika.core.run.trace.TraceRow;
import com.wangzan101.mika.core.run.trace.TraceStore;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.record.DetailedTraces;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: RunTraceSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0002\u0010\r\u001a%\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u0014\u001a.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00112\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0082@¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u001d\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e²\u0006\u001e\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010 X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"TRACE_REFRESH_MS", "", "RunTraceSection", "", "runId", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "TraceDetails", "archive", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", McpCategory.ALL, "", "Lcom/wangzan101/mika/core/run/trace/TraceRow;", "(Lcom/wangzan101/mika/core/run/trace/TraceArchive;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "TraceEntryRow", "row", "worst", "", "(Lcom/wangzan101/mika/core/run/trace/TraceArchive;Lcom/wangzan101/mika/core/run/trace/TraceRow;ZLandroidx/compose/runtime/Composer;I)V", "TraceExportControls", "(Lcom/wangzan101/mika/core/run/trace/TraceArchive;Landroidx/compose/runtime/Composer;I)V", "saveTrace", "", "includeBody", AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function0;", "Ljava/io/OutputStream;", "(Lcom/wangzan101/mika/core/run/trace/TraceArchive;ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TraceSettingsRows", "(Landroidx/compose/runtime/Composer;I)V", "app_release", "loaded", "Lkotlin/Pair;", UiStates.EXPANDED, "page", "body", "Lcom/wangzan101/mika/core/run/trace/TraceArchive$Page;", "result", "traceEnabled", "traceLimitMiB", "editingLimit", "text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunTraceSectionKt {
    private static final long TRACE_REFRESH_MS = 1000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RunTraceSection$lambda$3(String str, int i, Composer composer, int i2) {
        RunTraceSection(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceDetails$lambda$8(TraceArchive traceArchive, List list, int i, Composer composer, int i2) {
        TraceDetails(traceArchive, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceEntryRow$lambda$32(TraceArchive traceArchive, TraceRow traceRow, boolean z, int i, Composer composer, int i2) {
        TraceEntryRow(traceArchive, traceRow, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceExportControls$lambda$49(TraceArchive traceArchive, int i, Composer composer, int i2) {
        TraceExportControls(traceArchive, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceSettingsRows$lambda$71(int i, Composer composer, int i2) {
        TraceSettingsRows(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RunTraceSection(final String runId, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(runId, "runId");
        Composer composerStartRestartGroup = composer.startRestartGroup(-39736765);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(runId) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-39736765, i2, -1, "com.wangzan101.mika.task.ui.RunTraceSection (RunTraceSection.kt:46)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context applicationContext = ((Context) objConsume).getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            TraceStore store = ((MikaApp) applicationContext).getDetailedTraces().getStore();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = ((i2 & 14) == 4) | composerStartRestartGroup.changedInstance(store);
            RunTraceSectionKt$RunTraceSection$loaded$2$1 runTraceSectionKt$RunTraceSection$loaded$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || runTraceSectionKt$RunTraceSection$loaded$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                runTraceSectionKt$RunTraceSection$loaded$2$1RememberedValue = new RunTraceSectionKt$RunTraceSection$loaded$2$1(store, runId, null);
                composerStartRestartGroup.updateRememberedValue(runTraceSectionKt$RunTraceSection$loaded$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Pair<TraceArchive, List<TraceRow>> pairRunTraceSection$lambda$1 = RunTraceSection$lambda$1(SnapshotStateKt.produceState((Object) null, runId, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) runTraceSectionKt$RunTraceSection$loaded$2$1RememberedValue, composerStartRestartGroup, ((i2 << 3) & 112) | 6));
            if (pairRunTraceSection$lambda$1 != null) {
                TraceDetails(pairRunTraceSection$lambda$1.component1(), pairRunTraceSection$lambda$1.component2(), composerStartRestartGroup, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTraceSectionKt.RunTraceSection$lambda$3(runId, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TraceDetails(final TraceArchive traceArchive, final List<TraceRow> list, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(569805487);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(traceArchive) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(569805487, i2, -1, "com.wangzan101.mika.task.ui.TraceDetails (RunTraceSection.kt:65)");
            }
            TraceRow traceRow = (TraceRow) CollectionsKt.firstOrNull((List) list);
            Object[] objArr = {traceArchive.getRunId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceDetails$lambda$5$lambda$4();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(265131266, true, new AnonymousClass1(traceRow, (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6), list, traceArchive), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTraceSectionKt.TraceDetails$lambda$8(traceArchive, list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceDetails$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunTraceSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ List<TraceRow> $all;
        final /* synthetic */ TraceArchive $archive;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ TraceRow $root;

        AnonymousClass1(TraceRow traceRow, MutableState<Boolean> mutableState, List<TraceRow> list, TraceArchive traceArchive) {
            this.$root = traceRow;
            this.$expanded$delegate = mutableState;
            this.$all = list;
            this.$archive = traceArchive;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            RunTraceSectionKt.TraceDetails$lambda$7(mutableState, !RunTraceSectionKt.TraceDetails$lambda$6(mutableState));
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Object obj;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(265131266, i, -1, "com.wangzan101.mika.task.ui.TraceDetails.<anonymous> (RunTraceSection.kt:69)");
            }
            ImageVector code = MikaIcons.INSTANCE.getCode();
            String strStringResource = StringResources_androidKt.stringResource(R.string.trace_title, composer, 0);
            TraceRow traceRow = this.$root;
            String strStringResource2 = StringResources_androidKt.stringResource((traceRow == null || Intrinsics.areEqual(traceRow.getStatus(), "partial")) ? R.string.trace_partial : R.string.trace_recorded, composer, 0);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$expanded$delegate);
            final MutableState<Boolean> mutableState = this.$expanded$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceDetails$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(code, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$RunTraceSectionKt.INSTANCE.m8940getLambda$886520477$app_release(), composer, 3078, 3072, 7664);
            if (RunTraceSectionKt.TraceDetails$lambda$6(this.$expanded$delegate) && this.$root != null) {
                Iterator<T> it = this.$all.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        Long uncached = ((TraceRow) next).getUncached();
                        long jLongValue = uncached != null ? uncached.longValue() : -1L;
                        do {
                            Object next2 = it.next();
                            Long uncached2 = ((TraceRow) next2).getUncached();
                            long jLongValue2 = uncached2 != null ? uncached2.longValue() : -1L;
                            if (jLongValue < jLongValue2) {
                                next = next2;
                                jLongValue = jLongValue2;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                TraceRow traceRow2 = (TraceRow) obj;
                composer.startReplaceGroup(1388088812);
                for (TraceRow traceRow3 : CollectionsKt.drop(this.$all, 1)) {
                    composer.startMovableGroup(1388089587, traceRow3.getId());
                    RunTraceSectionKt.TraceEntryRow(this.$archive, traceRow3, Intrinsics.areEqual(traceRow3, traceRow2) && traceRow3.getUncached() != null, composer, 0);
                    composer.endMovableGroup();
                }
                composer.endReplaceGroup();
                RunTraceSectionKt.TraceExportControls(this.$archive, composer, 0);
                TraceSendRowKt.TraceSendRow(this.$archive, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TraceDetails$lambda$5$lambda$4() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TraceDetails$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceDetails$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:63:0x0126  */
    public static final void TraceEntryRow(final TraceArchive traceArchive, final TraceRow traceRow, final boolean z, Composer composer, final int i) {
        int i2;
        String strStringResource;
        int i3;
        int i4;
        boolean z2;
        Function0 function0;
        Composer composer2;
        String string;
        String string2;
        String string3;
        String string4;
        Composer composerStartRestartGroup = composer.startRestartGroup(1811259752);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(traceArchive) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(traceRow) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1811259752, i2, -1, "com.wangzan101.mika.task.ui.TraceEntryRow (RunTraceSection.kt:82)");
            }
            Object[] objArr = {traceRow.getId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceEntryRow$lambda$10$lambda$9();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.trace_unknown, composerStartRestartGroup, 0);
            Long attempt = traceRow.getAttempt();
            if (attempt == null) {
                composerStartRestartGroup.startReplaceGroup(1158875972);
                int i5 = R.string.trace_tool;
                Long step = traceRow.getStep();
                strStringResource = StringResources_androidKt.stringResource(i5, new Object[]{Long.valueOf(step != null ? step.longValue() : 0L), traceRow.getName()}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1158878352);
                int i6 = R.string.trace_attempt;
                Long step2 = traceRow.getStep();
                strStringResource = StringResources_androidKt.stringResource(i6, new Object[]{Long.valueOf(step2 != null ? step2.longValue() : 0L), attempt, traceRow.getName()}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            String status = traceRow.getStatus();
            int iHashCode = status.hashCode();
            if (iHashCode != 3548) {
                if (iHashCode != 96784904) {
                    if (iHashCode == 476588369 && status.equals(RemoteStatus.CANCELLED)) {
                        i3 = R.string.trace_cancelled;
                    } else {
                        i3 = R.string.trace_partial;
                    }
                } else if (status.equals("error")) {
                    i3 = R.string.trace_error;
                } else {
                    i3 = R.string.trace_partial;
                }
            } else if (status.equals("ok")) {
                i3 = R.string.trace_ok;
            } else {
                i3 = R.string.trace_partial;
            }
            String strStringResource3 = StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1158888940);
            StringBuilder sb = new StringBuilder();
            int i7 = i2;
            sb.append(strStringResource3).append(" · ").append(traceRow.getDurationMs()).append(" ms");
            composerStartRestartGroup.startReplaceGroup(1158891516);
            if (attempt != null) {
                StringBuilder sbAppend = sb.append('\n');
                int i8 = R.string.trace_counts;
                Long input = traceRow.getInput();
                String str = (input == null || (string4 = input.toString()) == null) ? strStringResource2 : string4;
                Long cached = traceRow.getCached();
                String str2 = (cached == null || (string3 = cached.toString()) == null) ? strStringResource2 : string3;
                Long uncached = traceRow.getUncached();
                String str3 = (uncached == null || (string2 = uncached.toString()) == null) ? strStringResource2 : string2;
                Long output = traceRow.getOutput();
                if (output != null && (string = output.toString()) != null) {
                    strStringResource2 = string;
                }
                Object[] objArr2 = {str, str2, str3, strStringResource2};
                i4 = 0;
                sbAppend.append(StringResources_androidKt.stringResource(i8, objArr2, composerStartRestartGroup, 0));
            } else {
                strStringResource2 = strStringResource2;
                i4 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1158899439);
            if (z) {
                sb.append(" · ").append(StringResources_androidKt.stringResource(R.string.trace_largest, composerStartRestartGroup, i4));
            }
            composerStartRestartGroup.endReplaceGroup();
            String difference = traceRow.getDifference();
            composerStartRestartGroup.startReplaceGroup(1158902508);
            if (difference != null) {
                sb.append('\n').append(StringResources_androidKt.stringResource(R.string.trace_diff, new Object[]{difference}, composerStartRestartGroup, 0));
            }
            composerStartRestartGroup.endReplaceGroup();
            String contextChange = traceRow.getContextChange();
            if (contextChange != null) {
                sb.append('\n').append(contextChange);
            }
            String toolCallId = traceRow.getToolCallId();
            if (toolCallId != null) {
                sb.append('\n').append(toolCallId);
            }
            composerStartRestartGroup.startReplaceGroup(1158908681);
            if (attempt == null || traceRow.getCaptured()) {
                z2 = false;
            } else {
                z2 = false;
                sb.append('\n').append(StringResources_androidKt.stringResource(R.string.trace_no_body, composerStartRestartGroup, 0));
            }
            composerStartRestartGroup.endReplaceGroup();
            String string5 = sb.toString();
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1158913334);
            if (traceRow.getCaptured()) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RunTraceSectionKt.TraceEntryRow$lambda$18$lambda$17(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function0 = (Function0) objRememberedValue2;
            } else {
                function0 = null;
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, string5, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(133524233, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt.TraceEntryRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i9) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i9 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(133524233, i9, -1, "com.wangzan101.mika.task.ui.TraceEntryRow.<anonymous> (RunTraceSection.kt:106)");
                    }
                    if (traceRow.getCaptured()) {
                        RowsKt.RowChevron(composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 7672);
            if (TraceEntryRow$lambda$11(mutableState)) {
                Object[] objArr3 = {traceRow.getId()};
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RunTraceSectionKt.TraceEntryRow$lambda$20$lambda$19();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                String id = traceRow.getId();
                Integer numValueOf = Integer.valueOf(TraceEntryRow$lambda$21(mutableIntState));
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(traceArchive) | composerStartRestartGroup.changedInstance(traceRow) | composerStartRestartGroup.changed(mutableIntState);
                RunTraceSectionKt$TraceEntryRow$body$2$1 runTraceSectionKt$TraceEntryRow$body$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || runTraceSectionKt$TraceEntryRow$body$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    runTraceSectionKt$TraceEntryRow$body$2$1RememberedValue = new RunTraceSectionKt$TraceEntryRow$body$2$1(traceArchive, traceRow, mutableIntState, null);
                    composerStartRestartGroup.updateRememberedValue(runTraceSectionKt$TraceEntryRow$body$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                final String str4 = strStringResource2;
                final TraceArchive.Page pageTraceEntryRow$lambda$24 = TraceEntryRow$lambda$24(SnapshotStateKt.produceState(null, traceArchive, id, numValueOf, (Function2) runTraceSectionKt$TraceEntryRow$body$2$1RememberedValue, composerStartRestartGroup, ((i7 << 3) & 112) | 6));
                if (pageTraceEntryRow$lambda$24 == null) {
                    composer2 = composerStartRestartGroup;
                } else {
                    Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    composer2 = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM685paddingVpY3zN4$default);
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
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(745842822, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceEntryRow$3$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i9) {
                            if ((i9 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(745842822, i9, -1, "com.wangzan101.mika.task.ui.TraceEntryRow.<anonymous>.<anonymous>.<anonymous> (RunTraceSection.kt:115)");
                            }
                            String text = pageTraceEntryRow$lambda$24.getText();
                            String str5 = str4;
                            if (text.length() == 0) {
                                text = str5;
                            }
                            TextKt.m2375Text4IGK_g(text, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    composer2.startReplaceGroup(-413412098);
                    if (TraceEntryRow$lambda$21(mutableIntState) > 0 || pageTraceEntryRow$lambda$24.getHasMore()) {
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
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
                        composer2.startReplaceGroup(5004770);
                        boolean zChanged2 = composer2.changed(mutableIntState);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RunTraceSectionKt.TraceEntryRow$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(mutableIntState);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function1 = (Function0) objRememberedValue4;
                        composer2.endReplaceGroup();
                        ButtonKt.TextButton(function1, null, TraceEntryRow$lambda$21(mutableIntState) > 0, null, null, null, null, null, null, ComposableSingletons$RunTraceSectionKt.INSTANCE.getLambda$396501471$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 506);
                        TextKt.m2375Text4IGK_g(String.valueOf(TraceEntryRow$lambda$21(mutableIntState) + 1), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        composer2.startReplaceGroup(5004770);
                        boolean zChanged3 = composer2.changed(mutableIntState);
                        Object objRememberedValue5 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RunTraceSectionKt.TraceEntryRow$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(mutableIntState);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        composer2.endReplaceGroup();
                        ButtonKt.TextButton((Function0) objRememberedValue5, null, pageTraceEntryRow$lambda$24.getHasMore(), null, null, null, null, null, null, ComposableSingletons$RunTraceSectionKt.INSTANCE.getLambda$368681686$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 506);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTraceSectionKt.TraceEntryRow$lambda$32(traceArchive, traceRow, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TraceEntryRow$lambda$10$lambda$9() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean TraceEntryRow$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TraceEntryRow$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceEntryRow$lambda$18$lambda$17(MutableState mutableState) {
        TraceEntryRow$lambda$12(mutableState, !TraceEntryRow$lambda$11(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState TraceEntryRow$lambda$20$lambda$19() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TraceEntryRow$lambda$21(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceEntryRow$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(TraceEntryRow$lambda$21(mutableIntState) - 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceEntryRow$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(TraceEntryRow$lambda$21(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceExportControls(final TraceArchive traceArchive, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1269164165);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(traceArchive) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1269164165, i2, -1, "com.wangzan101.mika.task.ui.TraceExportControls (RunTraceSection.kt:127)");
            }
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
            Object[] objArr = {traceArchive.getRunId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceExportControls$lambda$34$lambda$33();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = {traceArchive.getRunId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceExportControls$lambda$38$lambda$37();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            ActivityResultContracts.CreateDocument createDocument = new ActivityResultContracts.CreateDocument("application/zip");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changedInstance(traceArchive) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunTraceSectionKt.TraceExportControls$lambda$42$lambda$41(coroutineScope, traceArchive, context, mutableIntState, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
            ActivityResultContracts.CreateDocument createDocument2 = new ActivityResultContracts.CreateDocument("application/x-protobuf");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changedInstance(traceArchive) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunTraceSectionKt.TraceExportControls$lambda$44$lambda$43(coroutineScope, traceArchive, context, mutableIntState, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument2, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
            String strStringResource = StringResources_androidKt.stringResource(R.string.trace_attach, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.trace_attach_hint, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceExportControls$lambda$46$lambda$45(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue6, null, 0, strStringResource2, ComposableLambdaKt.rememberComposableLambda(-1858598790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt.TraceExportControls.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i3) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i3 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1858598790, i3, -1, "com.wangzan101.mika.task.ui.TraceExportControls.<anonymous> (RunTraceSection.kt:143)");
                    }
                    ControlsKt.MikaSwitch(RunTraceSectionKt.TraceExportControls$lambda$35(mutableState), null, null, false, composer3, 48, 12);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 3580);
            ImageVector doc = MikaIcons.INSTANCE.getDoc();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.trace_save, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult) | composerStartRestartGroup.changedInstance(traceArchive) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceExportControls$lambda$48$lambda$47(managedActivityResultLauncherRememberLauncherForActivityResult, traceArchive, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(doc, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue7, null, 0, null, ComposableSingletons$RunTraceSectionKt.INSTANCE.getLambda$853519985$app_release(), composerStartRestartGroup, 6, 3072, 7676);
            if (TraceExportControls$lambda$39(mutableIntState) != 0) {
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(TraceExportControls$lambda$39(mutableIntState), composerStartRestartGroup, 0), PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(6)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65532);
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTraceSectionKt.TraceExportControls$lambda$49(traceArchive, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TraceExportControls$lambda$34$lambda$33() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TraceExportControls$lambda$35(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TraceExportControls$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState TraceExportControls$lambda$38$lambda$37() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    private static final int TraceExportControls$lambda$39(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceExportControls$lambda$42$lambda$41(CoroutineScope coroutineScope, TraceArchive traceArchive, Context context, MutableIntState mutableIntState, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunTraceSectionKt$TraceExportControls$zip$1$1$1(traceArchive, context, uri, mutableIntState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceExportControls$lambda$44$lambda$43(CoroutineScope coroutineScope, TraceArchive traceArchive, Context context, MutableIntState mutableIntState, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunTraceSectionKt$TraceExportControls$proto$1$1$1(traceArchive, context, uri, mutableIntState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceExportControls$lambda$46$lambda$45(MutableState mutableState) {
        TraceExportControls$lambda$36(mutableState, !TraceExportControls$lambda$35(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceExportControls$lambda$48$lambda$47(ManagedActivityResultLauncher managedActivityResultLauncher, TraceArchive traceArchive, ManagedActivityResultLauncher managedActivityResultLauncher2, MutableState mutableState) {
        if (TraceExportControls$lambda$35(mutableState)) {
            managedActivityResultLauncher.launch("mika-trace-" + traceArchive.getRunId() + ".zip");
        } else {
            managedActivityResultLauncher2.launch("mika-trace-" + traceArchive.getRunId() + ".pb");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTraceSectionKt$saveTrace$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTraceSection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTraceSectionKt$saveTrace$2", f = "RunTraceSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ TraceArchive $archive;
        final /* synthetic */ boolean $includeBody;
        final /* synthetic */ Function0<OutputStream> $open;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17712(Function0<? extends OutputStream> function0, TraceArchive traceArchive, boolean z, Continuation<? super C17712> continuation) {
            super(2, continuation);
            this.$open = function0;
            this.$archive = traceArchive;
            this.$includeBody = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17712(this.$open, this.$archive, this.$includeBody, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((C17712) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                OutputStream outputStreamInvoke = this.$open.invoke();
                if (outputStreamInvoke == null) {
                    throw new IOException("No destination");
                }
                OutputStream outputStream = outputStreamInvoke;
                try {
                    this.$archive.save(outputStream, this.$includeBody);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    i = R.string.trace_saved;
                    return Boxing.boxInt(i);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStream, th);
                        throw th2;
                    }
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                i = R.string.trace_failed;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object saveTrace(TraceArchive traceArchive, boolean z, Function0<? extends OutputStream> function0, Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C17712(function0, traceArchive, z, null), continuation);
    }

    public static final void TraceSettingsRows(Composer composer, final int i) {
        Composer composer2;
        final MutableIntState mutableIntState;
        Composer composerStartRestartGroup = composer.startRestartGroup(-382736374);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-382736374, i, -1, "com.wangzan101.mika.task.ui.TraceSettingsRows (RunTraceSection.kt:160)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context applicationContext = ((Context) objConsume).getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            final DetailedTraces detailedTraces = ((MikaApp) applicationContext).getDetailedTraces();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) objConsume2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(detailedTraces.getEnabled()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(detailedTraces.getLimitMiB());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableIntState mutableIntState2 = (MutableIntState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceSettingsRows$lambda$57$lambda$56();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.trace_switch, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.trace_switch_detail, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(detailedTraces);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceSettingsRows$lambda$61$lambda$60(mutableState, detailedTraces);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, strStringResource2, ComposableLambdaKt.rememberComposableLambda(1006498633, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt.TraceSettingsRows.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i2) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i2 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1006498633, i2, -1, "com.wangzan101.mika.task.ui.TraceSettingsRows.<anonymous> (RunTraceSection.kt:172)");
                    }
                    boolean zTraceSettingsRows$lambda$51 = RunTraceSectionKt.TraceSettingsRows$lambda$51(mutableState);
                    composer3.startReplaceGroup(-1633490746);
                    boolean zChangedInstance2 = composer3.changedInstance(detailedTraces);
                    DetailedTraces detailedTraces2 = detailedTraces;
                    MutableState<Boolean> mutableState3 = mutableState;
                    RunTraceSectionKt$TraceSettingsRows$2$1$1 runTraceSectionKt$TraceSettingsRows$2$1$1RememberedValue = composer3.rememberedValue();
                    if (zChangedInstance2 || runTraceSectionKt$TraceSettingsRows$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        runTraceSectionKt$TraceSettingsRows$2$1$1RememberedValue = new RunTraceSectionKt$TraceSettingsRows$2$1$1(detailedTraces2, mutableState3);
                        composer3.updateRememberedValue(runTraceSectionKt$TraceSettingsRows$2$1$1RememberedValue);
                    }
                    composer3.endReplaceGroup();
                    ControlsKt.MikaSwitch(zTraceSettingsRows$lambda$51, (Function1) ((KFunction) runTraceSectionKt$TraceSettingsRows$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "dev-trace"), false, composer3, 384, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 3072, 3572);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.trace_storage_limit, composerStartRestartGroup, 0);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.trace_storage_hint, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(mutableState2);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.TraceSettingsRows$lambda$63$lambda$62(mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue5, null, 0, strStringResource4, ComposableLambdaKt.rememberComposableLambda(716785024, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt.TraceSettingsRows.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i2) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i2 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(716785024, i2, -1, "com.wangzan101.mika.task.ui.TraceSettingsRows.<anonymous> (RunTraceSection.kt:175)");
                    }
                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.trace_storage_value, new Object[]{Integer.valueOf(RunTraceSectionKt.TraceSettingsRows$lambda$54(mutableIntState2))}, composer3, 0), null, composer3, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 3580);
            if (TraceSettingsRows$lambda$58(mutableState2)) {
                Object[] objArr2 = new Object[0];
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    mutableIntState = mutableIntState2;
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RunTraceSectionKt.TraceSettingsRows$lambda$65$lambda$64(mutableIntState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                } else {
                    mutableIntState = mutableIntState2;
                }
                composer2.endReplaceGroup();
                MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue6, composer2, 3072, 6);
                Integer intOrNull = StringsKt.toIntOrNull(TraceSettingsRows$lambda$66(mutableState3));
                Integer num = (intOrNull == null || intOrNull.intValue() <= 0) ? null : intOrNull;
                composer2.startReplaceGroup(5004770);
                boolean zChanged2 = composer2.changed(mutableState2);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RunTraceSectionKt.TraceSettingsRows$lambda$70$lambda$69(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$RunTraceSectionKt.INSTANCE.getLambda$238746062$app_release(), ComposableLambdaKt.rememberComposableLambda(-584935409, true, new AnonymousClass6(mutableState3), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1408616880, true, new AnonymousClass7(num, lifecycleScope, detailedTraces, mutableState2, mutableIntState), composer2, 54), ComposableLambdaKt.rememberComposableLambda(2062668945, true, new AnonymousClass8(mutableState2), composer2, 54), null, composer2, 224640, 66);
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunTraceSectionKt.TraceSettingsRows$lambda$71(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TraceSettingsRows$lambda$51(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TraceSettingsRows$lambda$52(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TraceSettingsRows$lambda$54(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TraceSettingsRows$lambda$57$lambda$56() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean TraceSettingsRows$lambda$58(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceSettingsRows$lambda$59(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceSettingsRows$onTrace(DetailedTraces detailedTraces, MutableState<Boolean> mutableState, boolean z) {
        detailedTraces.setEnabled(z);
        TraceSettingsRows$lambda$52(mutableState, detailedTraces.getEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceSettingsRows$lambda$61$lambda$60(MutableState mutableState, DetailedTraces detailedTraces) {
        TraceSettingsRows$onTrace(detailedTraces, mutableState, !TraceSettingsRows$lambda$51(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceSettingsRows$lambda$63$lambda$62(MutableState mutableState) {
        TraceSettingsRows$lambda$59(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TraceSettingsRows$lambda$65$lambda$64(MutableIntState mutableIntState) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(TraceSettingsRows$lambda$54(mutableIntState)), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TraceSettingsRows$lambda$66(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceSettingsRows$lambda$70$lambda$69(MutableState mutableState) {
        TraceSettingsRows$lambda$59(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceSettingsRows$6, reason: invalid class name */
    /* JADX INFO: compiled from: RunTraceSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $text$delegate;

        AnonymousClass6(MutableState<String> mutableState) {
            this.$text$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            RunTraceSectionKt.TraceSettingsRows$lambda$67(mutableState, it);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-584935409, i, -1, "com.wangzan101.mika.task.ui.TraceSettingsRows.<anonymous> (RunTraceSection.kt:184)");
            }
            String strTraceSettingsRows$lambda$66 = RunTraceSectionKt.TraceSettingsRows$lambda$66(this.$text$delegate);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$text$delegate);
            final MutableState<String> mutableState = this.$text$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceSettingsRows$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunTraceSectionKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strTraceSettingsRows$lambda$66, (Function1<? super String, Unit>) objRememberedValue, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$RunTraceSectionKt.INSTANCE.m8939getLambda$717846631$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1572864, 12779520, 884668);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceSettingsRows$7, reason: invalid class name */
    /* JADX INFO: compiled from: RunTraceSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editingLimit$delegate;
        final /* synthetic */ Integer $limit;
        final /* synthetic */ LifecycleCoroutineScope $scope;
        final /* synthetic */ MutableIntState $traceLimitMiB$delegate;
        final /* synthetic */ DetailedTraces $traces;

        AnonymousClass7(Integer num, LifecycleCoroutineScope lifecycleCoroutineScope, DetailedTraces detailedTraces, MutableState<Boolean> mutableState, MutableIntState mutableIntState) {
            this.$limit = num;
            this.$scope = lifecycleCoroutineScope;
            this.$traces = detailedTraces;
            this.$editingLimit$delegate = mutableState;
            this.$traceLimitMiB$delegate = mutableIntState;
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
                ComposerKt.traceEventStart(-1408616880, i, -1, "com.wangzan101.mika.task.ui.TraceSettingsRows.<anonymous> (RunTraceSection.kt:188)");
            }
            boolean z = this.$limit != null;
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$limit) | composer.changedInstance(this.$scope) | composer.changedInstance(this.$traces) | composer.changed(this.$editingLimit$delegate);
            final Integer num = this.$limit;
            final LifecycleCoroutineScope lifecycleCoroutineScope = this.$scope;
            final DetailedTraces detailedTraces = this.$traces;
            final MutableIntState mutableIntState = this.$traceLimitMiB$delegate;
            final MutableState<Boolean> mutableState = this.$editingLimit$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceSettingsRows$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.AnonymousClass7.invoke$lambda$1$lambda$0(num, lifecycleCoroutineScope, detailedTraces, mutableIntState, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, z, null, null, null, null, null, null, ComposableSingletons$RunTraceSectionKt.INSTANCE.getLambda$1604964109$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Integer num, LifecycleCoroutineScope lifecycleCoroutineScope, DetailedTraces detailedTraces, MutableIntState mutableIntState, MutableState mutableState) {
            if (num != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, null, null, new RunTraceSectionKt$TraceSettingsRows$7$1$1$1(detailedTraces, num, mutableIntState, null), 3, null);
            }
            RunTraceSectionKt.TraceSettingsRows$lambda$59(mutableState, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceSettingsRows$8, reason: invalid class name */
    /* JADX INFO: compiled from: RunTraceSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editingLimit$delegate;

        AnonymousClass8(MutableState<Boolean> mutableState) {
            this.$editingLimit$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            RunTraceSectionKt.TraceSettingsRows$lambda$59(mutableState, false);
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
                ComposerKt.traceEventStart(2062668945, i, -1, "com.wangzan101.mika.task.ui.TraceSettingsRows.<anonymous> (RunTraceSection.kt:196)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$editingLimit$delegate);
            final MutableState<Boolean> mutableState = this.$editingLimit$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceSettingsRows$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunTraceSectionKt.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RunTraceSectionKt.INSTANCE.getLambda$781282638$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final Pair<TraceArchive, List<TraceRow>> RunTraceSection$lambda$1(State<? extends Pair<TraceArchive, ? extends List<TraceRow>>> state) {
        return (Pair) state.getValue();
    }

    private static final TraceArchive.Page TraceEntryRow$lambda$24(State<TraceArchive.Page> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceSettingsRows$lambda$67(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
