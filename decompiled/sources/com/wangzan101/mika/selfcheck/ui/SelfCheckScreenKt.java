package com.wangzan101.mika.selfcheck.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.Diagnostics;
import com.wangzan101.mika.about.MikaLinks;
import com.wangzan101.mika.core.selfcheck.CheckOutcome;
import com.wangzan101.mika.core.selfcheck.CheckResult;
import com.wangzan101.mika.core.selfcheck.CheckStatus;
import com.wangzan101.mika.core.selfcheck.SelfCheckReport;
import com.wangzan101.mika.core.selfcheck.SelfCheckRunner;
import com.wangzan101.mika.core.selfcheck.SelfCheckState;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.selfcheck.AndroidSelfCheck;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import com.wangzan101.mika.ui.MainActivityKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: SelfCheckScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a \u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002\u001a\u0084\u0001\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00132\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0002\u0010\u001b\u001a\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\t\u001a\u00020 H\u0002\u001a\u0010\u0010!\u001a\u00020\"2\u0006\u0010\t\u001a\u00020 H\u0002¨\u0006#²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010%X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010'X\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010'X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\u001c\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u001d0+X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\nX\u008a\u0084\u0002"}, d2 = {"SelfCheckScreen", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/settings/SystemStatus;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/SystemStatus;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "render", "", "s", "Lcom/wangzan101/mika/core/selfcheck/SelfCheckState;", "copyReport", "context", "Landroid/content/Context;", "text", "toast", "SelfCheckContent", "state", "taskBusy", "", "onStart", "onCancel", "onCopy", "onGithub", "canStart", "screenOffContent", "Landroidx/compose/runtime/Composable;", "(Lcom/wangzan101/mika/core/selfcheck/SelfCheckState;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "look", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Lcom/wangzan101/mika/ui/components/TileTone;", "Lcom/wangzan101/mika/core/selfcheck/CheckStatus;", "valueTone", "Lcom/wangzan101/mika/ui/components/ValueTone;", "app_release", "runner", "Lcom/wangzan101/mika/core/selfcheck/SelfCheckRunner;", "job", "Lkotlinx/coroutines/Job;", "screenOffJob", "screenOffRunning", "screenOffReport", "", "", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SelfCheckScreenKt {

    /* JADX INFO: compiled from: SelfCheckScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckStatus.values().length];
            try {
                iArr[CheckStatus.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckStatus.Running.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckStatus.Pass.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CheckStatus.Partial.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CheckStatus.Fail.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CheckStatus.Skipped.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfCheckContent$lambda$27(SelfCheckState selfCheckState, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, boolean z2, Function2 function5, int i, int i2, Composer composer, int i3) {
        SelfCheckContent(selfCheckState, z, function0, function1, function2, function3, function4, z2, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfCheckScreen$lambda$26(SystemStatus systemStatus, Function0 function0, int i, Composer composer, int i2) {
        SelfCheckScreen(systemStatus, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SelfCheckScreen(final SystemStatus status, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        MutableStateFlow state;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(480784318);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(status) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(480784318, i2, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckScreen (SelfCheckScreen.kt:156)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            MikaApp mikaApp = (MikaApp) applicationContext;
            final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(status, composerStartRestartGroup, i2 & 14);
            State stateCollectAsState = SnapshotStateKt.collectAsState(mikaApp.getTaskState().getBusy(), null, composerStartRestartGroup, 0, 1);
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
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableStateFlow mutableStateFlow = (MutableStateFlow) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(mutableStateFlow, null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = StateFlowKt.MutableStateFlow(new SelfCheckState(null, null, null, 0L, 15, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableStateFlow mutableStateFlow2 = (MutableStateFlow) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            SelfCheckRunner selfCheckRunnerSelfCheckScreen$lambda$2 = SelfCheckScreen$lambda$2(mutableState2);
            if (selfCheckRunnerSelfCheckScreen$lambda$2 == null || (state = selfCheckRunnerSelfCheckScreen$lambda$2.getState()) == null) {
                state = mutableStateFlow2;
            }
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(state, null, composerStartRestartGroup, 0, 1);
            SelfCheckState selfCheckStateSelfCheckScreen$lambda$16 = SelfCheckScreen$lambda$16(stateCollectAsState3);
            boolean zSelfCheckScreen$lambda$0 = SelfCheckScreen$lambda$0(stateCollectAsState);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(coroutineScope);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SelfCheckScreenKt.SelfCheckScreen$lambda$19$lambda$18(context, coroutineScope, stateRememberUpdatedState, mutableState2, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue8 = function0;
            }
            Function0 function1 = (Function0) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState3;
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SelfCheckScreenKt.SelfCheckScreen$lambda$21$lambda$20(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                mutableState = mutableState3;
            }
            Function0 function2 = (Function0) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(stateCollectAsState3);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SelfCheckScreenKt.SelfCheckScreen$lambda$23$lambda$22(context, stateCollectAsState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            Function0 function3 = (Function0) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(stateCollectAsState3);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SelfCheckScreenKt.SelfCheckScreen$lambda$25$lambda$24(context, stateCollectAsState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            composerStartRestartGroup.endReplaceGroup();
            SelfCheckContent(selfCheckStateSelfCheckScreen$lambda$16, zSelfCheckScreen$lambda$0, function1, function2, function3, (Function0) objRememberedValue11, onBack, !SelfCheckScreen$lambda$11(mutableState5), ComposableLambdaKt.rememberComposableLambda(-201059412, true, new AnonymousClass5(mutableStateFlow, coroutineScope, context, stateRememberUpdatedState, mikaApp, stateCollectAsState3, mutableState5, stateCollectAsState, mutableState4, mutableState, stateCollectAsState2), composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 15) & 3670016) | 100666368, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SelfCheckScreenKt.SelfCheckScreen$lambda$26(status, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final SelfCheckRunner SelfCheckScreen$lambda$2(MutableState<SelfCheckRunner> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job SelfCheckScreen$lambda$5(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job SelfCheckScreen$lambda$8(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SelfCheckScreen$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelfCheckScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfCheckScreen$lambda$19$lambda$18(Context context, CoroutineScope coroutineScope, final State state, MutableState mutableState, MutableState mutableState2) {
        SelfCheckRunner selfCheckRunner = new SelfCheckRunner(new AndroidSelfCheck(context, new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SelfCheckScreenKt.SelfCheckScreen$lambda$19$lambda$18$lambda$17(state);
            }
        }), null, 0L, 6, null);
        mutableState.setValue(selfCheckRunner);
        mutableState2.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getDefault(), null, new SelfCheckScreenKt$SelfCheckScreen$1$1$1(selfCheckRunner, null), 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemStatus SelfCheckScreen$lambda$19$lambda$18$lambda$17(State state) {
        return (SystemStatus) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfCheckScreen$lambda$21$lambda$20(MutableState mutableState) {
        Job jobSelfCheckScreen$lambda$5 = SelfCheckScreen$lambda$5(mutableState);
        if (jobSelfCheckScreen$lambda$5 != null) {
            Job.DefaultImpls.cancel$default(jobSelfCheckScreen$lambda$5, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfCheckScreen$lambda$23$lambda$22(Context context, State state) {
        copyReport(context, render(SelfCheckScreen$lambda$16(state)), UiTextKt.tr(R.string.selfcheck_copied, new Object[0]));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfCheckScreen$lambda$25$lambda$24(Context context, State state) {
        copyReport(context, render(SelfCheckScreen$lambda$16(state)), UiTextKt.tr(R.string.selfcheck_github_copied, new Object[0]));
        MainActivityKt.openInBrowser(context, SelfCheckReport.INSTANCE.issueUrl(MikaLinks.NEW_ISSUE, SelfCheckScreen$lambda$16(state).getFacts()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: SelfCheckScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaApp $app;
        final /* synthetic */ Context $context;
        final /* synthetic */ State<SystemStatus> $current;
        final /* synthetic */ MutableState<Job> $job$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Job> $screenOffJob$delegate;
        final /* synthetic */ State<List<Pair<Integer, CheckOutcome>>> $screenOffReport$delegate;
        final /* synthetic */ MutableStateFlow<List<Pair<Integer, CheckOutcome>>> $screenOffResults;
        final /* synthetic */ MutableState<Boolean> $screenOffRunning$delegate;
        final /* synthetic */ State<SelfCheckState> $state$delegate;
        final /* synthetic */ State<Boolean> $taskBusy$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(MutableStateFlow<List<Pair<Integer, CheckOutcome>>> mutableStateFlow, CoroutineScope coroutineScope, Context context, State<SystemStatus> state, MikaApp mikaApp, State<SelfCheckState> state2, MutableState<Boolean> mutableState, State<Boolean> state3, MutableState<Job> mutableState2, MutableState<Job> mutableState3, State<? extends List<Pair<Integer, CheckOutcome>>> state4) {
            this.$screenOffResults = mutableStateFlow;
            this.$scope = coroutineScope;
            this.$context = context;
            this.$current = state;
            this.$app = mikaApp;
            this.$state$delegate = state2;
            this.$screenOffRunning$delegate = mutableState;
            this.$taskBusy$delegate = state3;
            this.$screenOffJob$delegate = mutableState2;
            this.$job$delegate = mutableState3;
            this.$screenOffReport$delegate = state4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableStateFlow mutableStateFlow, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Context context, State state, MikaApp mikaApp) {
            if (SelfCheckScreenKt.SelfCheckScreen$lambda$11(mutableState)) {
                Job jobSelfCheckScreen$lambda$8 = SelfCheckScreenKt.SelfCheckScreen$lambda$8(mutableState2);
                if (jobSelfCheckScreen$lambda$8 != null) {
                    Job.DefaultImpls.cancel$default(jobSelfCheckScreen$lambda$8, (CancellationException) null, 1, (Object) null);
                }
            } else {
                Job jobSelfCheckScreen$lambda$5 = SelfCheckScreenKt.SelfCheckScreen$lambda$5(mutableState3);
                if (jobSelfCheckScreen$lambda$5 == null || !jobSelfCheckScreen$lambda$5.isActive()) {
                    mutableStateFlow.setValue(CollectionsKt.emptyList());
                    SelfCheckScreenKt.SelfCheckScreen$lambda$12(mutableState, true);
                    SelfCheckScreenKt.SelfCheckScreen$lambda$9(mutableState2, BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SelfCheckScreenKt$SelfCheckScreen$5$1$1$1(context, state, mikaApp, mutableStateFlow, mutableState, null), 3, null));
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invoke$lambda$3$lambda$2(Pair pair) {
            Intrinsics.checkNotNullParameter(pair, "<destruct>");
            int iIntValue = ((Number) pair.component1()).intValue();
            CheckOutcome checkOutcome = (CheckOutcome) pair.component2();
            return UiTextKt.tr(iIntValue, new Object[0]) + " · " + SelfCheckCopy.INSTANCE.status(checkOutcome.getStatus()) + " — " + checkOutcome.getDetail();
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-201059412, i, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckScreen.<anonymous> (SelfCheckScreen.kt:188)");
            }
            if (SelfCheckScreenKt.SelfCheckScreen$lambda$16(this.$state$delegate).getPhase() != SelfCheckState.Phase.Running) {
                String strStringResource = StringResources_androidKt.stringResource(SelfCheckScreenKt.SelfCheckScreen$lambda$11(this.$screenOffRunning$delegate) ? R.string.selfcheck_cancel : R.string.selfcheck_screen_off_start, composer, 0);
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-screen-off-start");
                boolean z = SelfCheckScreenKt.SelfCheckScreen$lambda$11(this.$screenOffRunning$delegate) || !SelfCheckScreenKt.SelfCheckScreen$lambda$0(this.$taskBusy$delegate);
                ButtonKind buttonKind = ButtonKind.Tonal;
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$screenOffResults) | composer.changedInstance(this.$scope) | composer.changedInstance(this.$context) | composer.changed(this.$current) | composer.changedInstance(this.$app);
                final MutableStateFlow<List<Pair<Integer, CheckOutcome>>> mutableStateFlow = this.$screenOffResults;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$screenOffRunning$delegate;
                final MutableState<Job> mutableState2 = this.$screenOffJob$delegate;
                final MutableState<Job> mutableState3 = this.$job$delegate;
                final Context context = this.$context;
                final State<SystemStatus> state = this.$current;
                final MikaApp mikaApp = this.$app;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SelfCheckScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableStateFlow, coroutineScope, mutableState, mutableState2, mutableState3, context, state, mikaApp);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, modifierTestTag, buttonKind, null, z, composer, 3456, 16);
                composer.startReplaceGroup(55480509);
                if (SelfCheckScreenKt.SelfCheckScreen$lambda$11(this.$screenOffRunning$delegate) && SelfCheckScreenKt.SelfCheckScreen$lambda$14(this.$screenOffReport$delegate).isEmpty()) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_screen_off_wait, composer, 0), null, 0L, composer, 0, 6);
                }
                composer.endReplaceGroup();
                if (!SelfCheckScreenKt.SelfCheckScreen$lambda$14(this.$screenOffReport$delegate).isEmpty()) {
                    List listSelfCheckScreen$lambda$14 = SelfCheckScreenKt.SelfCheckScreen$lambda$14(this.$screenOffReport$delegate);
                    composer.startReplaceGroup(1849434622);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SelfCheckScreenKt.AnonymousClass5.invoke$lambda$3$lambda$2((Pair) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    final String strJoinToString$default = CollectionsKt.joinToString$default(listSelfCheckScreen$lambda$14, str, null, null, 0, null, (Function1) objRememberedValue2, 30, null);
                    RowsKt.m9157FooterNoteFNF3uiM(strJoinToString$default, null, 0L, composer, 0, 6);
                    if (!SelfCheckScreenKt.SelfCheckScreen$lambda$11(this.$screenOffRunning$delegate)) {
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance2 = composer.changedInstance(this.$context) | composer.changed(strJoinToString$default);
                        final Context context2 = this.$context;
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SelfCheckScreenKt.AnonymousClass5.invoke$lambda$5$lambda$4(context2, strJoinToString$default);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue3, null, ButtonKind.Tonal, null, false, composer, 3072, 52);
                    }
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Context context, String str) {
            SelfCheckScreenKt.copyReport(context, str, UiTextKt.tr(R.string.selfcheck_copied, new Object[0]));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelfCheckScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C16271 extends FunctionReferenceImpl implements Function1<String, String> {
        C16271(Object obj) {
            super(1, obj, Diagnostics.class, "sanitize", "sanitize(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((Diagnostics) this.receiver).sanitize(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String render(SelfCheckState selfCheckState) {
        return SelfCheckReport.INSTANCE.render(selfCheckState, new C16271(Diagnostics.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyReport(Context context, String str, String str2) {
        ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText(SelfCheckReport.HEADER, str));
        Toast.makeText(context, str2, 1).show();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0132  */
    /* JADX WARN: Code duplicated, block: B:103:0x0135  */
    /* JADX WARN: Code duplicated, block: B:104:0x0138  */
    /* JADX WARN: Code duplicated, block: B:106:0x013c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0140  */
    /* JADX WARN: Code duplicated, block: B:110:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x015a  */
    /* JADX WARN: Code duplicated, block: B:114:0x015c  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:87:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    public static final void SelfCheckContent(final SelfCheckState state, final boolean z, final Function0<Unit> onStart, final Function0<Unit> onCancel, final Function0<Unit> onCopy, final Function0<Unit> onGithub, final Function0<Unit> onBack, boolean z2, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function3;
        int i5;
        boolean z3;
        Function2<? super Composer, ? super Integer, Unit> function4;
        boolean z4;
        Composer composer2;
        final boolean z5;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onCopy, "onCopy");
        Intrinsics.checkNotNullParameter(onGithub, "onGithub");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-602491032);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onStart) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCancel) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCopy) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onGithub) ? 131072 : 65536;
        }
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 1048576 : 524288;
        }
        int i6 = i2 & 128;
        if (i6 == 0) {
            if ((12582912 & i) == 0) {
                i3 |= composerStartRestartGroup.changed(z2) ? 8388608 : 4194304;
            }
            i4 = i2 & 256;
            if (i4 != 0) {
                if ((100663296 & i) == 0) {
                    function3 = function2;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i5 = 67108864;
                    } else {
                        i5 = 33554432;
                    }
                    i3 |= i5;
                }
                if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                    if (i6 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-602491032, i3, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent (SelfCheckScreen.kt:250)");
                    }
                    if (state.getPhase() == SelfCheckState.Phase.Running) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.selfcheck_title, composerStartRestartGroup, 0);
                    int i7 = i3;
                    final boolean z6 = z4;
                    final boolean z7 = z3;
                    composer2 = composerStartRestartGroup;
                    final Function2<? super Composer, ? super Integer, Unit> function6 = function4;
                    PageKt.PageScaffold(strStringResource, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-183692177, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r12v0 */
                        /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r12v4 */
                        public final void invoke(ColumnScope PageScaffold, Composer composer3, int i8) {
                            ?? r12;
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i8 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-183692177, i8, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous> (SelfCheckScreen.kt:253)");
                            }
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_intro, composer3, 0), null, 0L, composer3, 0, 6);
                            if (z6) {
                                composer3.startReplaceGroup(-585221458);
                                r12 = 1;
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_cancel, composer3, 0), onCancel, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-cancel"), ButtonKind.Tonal, null, false, composer3, 3456, 48);
                                composer3.endReplaceGroup();
                            } else {
                                r12 = 1;
                                composer3.startReplaceGroup(-585044200);
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(state.getEnded() ? R.string.selfcheck_again : R.string.selfcheck_start, composer3, 0), onStart, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-start"), null, null, !z && z7, composer3, 384, 24);
                                if (z) {
                                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_task_running, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getWarn(), composer3, 48, 0);
                                }
                                composer3.endReplaceGroup();
                            }
                            Function2<Composer, Integer, Unit> function7 = function6;
                            composer3.startReplaceGroup(-434500745);
                            if (function7 != null) {
                                function7.invoke(composer3, 0);
                                Unit unit = Unit.INSTANCE;
                            }
                            composer3.endReplaceGroup();
                            float f = 12;
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_checks, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                            final SelfCheckState selfCheckState = state;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2134974082, r12, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1.1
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
                                        ComposerKt.traceEventStart(2134974082, i9, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous> (SelfCheckScreen.kt:267)");
                                    }
                                    int i10 = 0;
                                    for (Object obj : selfCheckState.getResults()) {
                                        int i11 = i10 + 1;
                                        if (i10 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        final CheckResult checkResult = (CheckResult) obj;
                                        Pair pairLook = SelfCheckScreenKt.look(checkResult.getStatus());
                                        RowsKt.m9161ListRowkE2Emc((ImageVector) pairLook.component1(), SelfCheckCopy.INSTANCE.name(checkResult.getCheck()), SelfCheckCopy.INSTANCE.line(checkResult), i10 == 0, 0L, (TileTone) pairLook.component2(), null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-730126625, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckContent$1$1$1$1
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
                                                    ComposerKt.traceEventStart(-730126625, i12, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SelfCheckScreen.kt:271)");
                                                }
                                                RowsKt.RowValue(SelfCheckCopy.INSTANCE.status(checkResult.getStatus()), SelfCheckScreenKt.valueTone(checkResult.getStatus()), composer5, 0, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer4, 54), composer4, 0, 3072, 8144);
                                        i10 = i11;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, r12);
                            if (state.getEnded()) {
                                composer3.startReplaceGroup(5004770);
                                boolean zChanged = composer3.changed(state);
                                SelfCheckState selfCheckState2 = state;
                                Object objRememberedValue = composer3.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = SelfCheckScreenKt.render(selfCheckState2);
                                    composer3.updateRememberedValue(objRememberedValue);
                                }
                                String str = (String) objRememberedValue;
                                composer3.endReplaceGroup();
                                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_report, composer3, 0), null, composer3, 0, 2);
                                MikaColors colors = MikaTheme.INSTANCE.getColors(composer3, 6);
                                Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(SizeKt.m715heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, null), Dp.m6302constructorimpl(120), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS)), "selfcheck-report"), colors.getFill(), MikaShapes.INSTANCE.getChip()), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), Dp.m6302constructorimpl(f));
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65466);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                                Function0<Unit> function0 = onCopy;
                                Function0<Unit> function1 = onGithub;
                                ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor2);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer3, 0), function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-copy"), null, null, false, composer3, 0, 56);
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_github, composer3, 0), function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-github"), ButtonKind.Tonal, null, false, composer3, 3072, 48);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_report_note, composer3, 0), null, 0L, composer3, 0, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, ((i7 >> 15) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z3;
                    function5 = function4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z5 = z2;
                    function5 = function3;
                    composer2 = composerStartRestartGroup;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SelfCheckScreenKt.SelfCheckContent$lambda$27(state, z, onStart, onCancel, onCopy, onGithub, onBack, z5, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            function3 = function2;
            if ((i3 & 38347923) == 38347922) {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-602491032, i3, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent (SelfCheckScreen.kt:250)");
                }
                if (state.getPhase() == SelfCheckState.Phase.Running) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.selfcheck_title, composerStartRestartGroup, 0);
                int i8 = i3;
                final boolean z8 = z4;
                final boolean z9 = z3;
                composer2 = composerStartRestartGroup;
                final Function2<? super Composer, ? super Integer, Unit> function7 = function4;
                PageKt.PageScaffold(strStringResource2, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-183692177, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r12v0 */
                    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r12v4 */
                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i9) {
                        ?? r12;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i9 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-183692177, i9, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous> (SelfCheckScreen.kt:253)");
                        }
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_intro, composer3, 0), null, 0L, composer3, 0, 6);
                        if (z8) {
                            composer3.startReplaceGroup(-585221458);
                            r12 = 1;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_cancel, composer3, 0), onCancel, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-cancel"), ButtonKind.Tonal, null, false, composer3, 3456, 48);
                            composer3.endReplaceGroup();
                        } else {
                            r12 = 1;
                            composer3.startReplaceGroup(-585044200);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(state.getEnded() ? R.string.selfcheck_again : R.string.selfcheck_start, composer3, 0), onStart, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-start"), null, null, !z && z9, composer3, 384, 24);
                            if (z) {
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_task_running, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getWarn(), composer3, 48, 0);
                            }
                            composer3.endReplaceGroup();
                        }
                        Function2<Composer, Integer, Unit> function8 = function7;
                        composer3.startReplaceGroup(-434500745);
                        if (function8 != null) {
                            function8.invoke(composer3, 0);
                            Unit unit = Unit.INSTANCE;
                        }
                        composer3.endReplaceGroup();
                        float f = 12;
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_checks, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                        final SelfCheckState selfCheckState = state;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2134974082, r12, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i10) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i10 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2134974082, i10, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous> (SelfCheckScreen.kt:267)");
                                }
                                int i11 = 0;
                                for (Object obj : selfCheckState.getResults()) {
                                    int i12 = i11 + 1;
                                    if (i11 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final CheckResult checkResult = (CheckResult) obj;
                                    Pair pairLook = SelfCheckScreenKt.look(checkResult.getStatus());
                                    RowsKt.m9161ListRowkE2Emc((ImageVector) pairLook.component1(), SelfCheckCopy.INSTANCE.name(checkResult.getCheck()), SelfCheckCopy.INSTANCE.line(checkResult), i11 == 0, 0L, (TileTone) pairLook.component2(), null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-730126625, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckContent$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                            invoke(rowScope, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer5, int i13) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i13 & 17) == 16 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-730126625, i13, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SelfCheckScreen.kt:271)");
                                            }
                                            RowsKt.RowValue(SelfCheckCopy.INSTANCE.status(checkResult.getStatus()), SelfCheckScreenKt.valueTone(checkResult.getStatus()), composer5, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer4, 54), composer4, 0, 3072, 8144);
                                    i11 = i12;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, r12);
                        if (state.getEnded()) {
                            composer3.startReplaceGroup(5004770);
                            boolean zChanged = composer3.changed(state);
                            SelfCheckState selfCheckState2 = state;
                            Object objRememberedValue = composer3.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = SelfCheckScreenKt.render(selfCheckState2);
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            String str = (String) objRememberedValue;
                            composer3.endReplaceGroup();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_report, composer3, 0), null, composer3, 0, 2);
                            MikaColors colors = MikaTheme.INSTANCE.getColors(composer3, 6);
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(SizeKt.m715heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, null), Dp.m6302constructorimpl(120), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS)), "selfcheck-report"), colors.getFill(), MikaShapes.INSTANCE.getChip()), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65466);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                            Function0<Unit> function0 = onCopy;
                            Function0<Unit> function1 = onGithub;
                            ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor2);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer3, 0), function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-copy"), null, null, false, composer3, 0, 56);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_github, composer3, 0), function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-github"), ButtonKind.Tonal, null, false, composer3, 3072, 48);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_report_note, composer3, 0), null, 0L, composer3, 0, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i8 >> 15) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z3;
                function5 = function4;
            } else {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-602491032, i3, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent (SelfCheckScreen.kt:250)");
                }
                if (state.getPhase() == SelfCheckState.Phase.Running) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.selfcheck_title, composerStartRestartGroup, 0);
                int i9 = i3;
                final boolean z10 = z4;
                final boolean z11 = z3;
                composer2 = composerStartRestartGroup;
                final Function2<? super Composer, ? super Integer, Unit> function8 = function4;
                PageKt.PageScaffold(strStringResource3, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-183692177, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r12v0 */
                    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r12v4 */
                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i10) {
                        ?? r12;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i10 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-183692177, i10, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous> (SelfCheckScreen.kt:253)");
                        }
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_intro, composer3, 0), null, 0L, composer3, 0, 6);
                        if (z10) {
                            composer3.startReplaceGroup(-585221458);
                            r12 = 1;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_cancel, composer3, 0), onCancel, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-cancel"), ButtonKind.Tonal, null, false, composer3, 3456, 48);
                            composer3.endReplaceGroup();
                        } else {
                            r12 = 1;
                            composer3.startReplaceGroup(-585044200);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(state.getEnded() ? R.string.selfcheck_again : R.string.selfcheck_start, composer3, 0), onStart, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-start"), null, null, !z && z11, composer3, 384, 24);
                            if (z) {
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_task_running, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getWarn(), composer3, 48, 0);
                            }
                            composer3.endReplaceGroup();
                        }
                        Function2<Composer, Integer, Unit> function9 = function8;
                        composer3.startReplaceGroup(-434500745);
                        if (function9 != null) {
                            function9.invoke(composer3, 0);
                            Unit unit = Unit.INSTANCE;
                        }
                        composer3.endReplaceGroup();
                        float f = 12;
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_checks, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                        final SelfCheckState selfCheckState = state;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2134974082, r12, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i11) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i11 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2134974082, i11, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous> (SelfCheckScreen.kt:267)");
                                }
                                int i12 = 0;
                                for (Object obj : selfCheckState.getResults()) {
                                    int i13 = i12 + 1;
                                    if (i12 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final CheckResult checkResult = (CheckResult) obj;
                                    Pair pairLook = SelfCheckScreenKt.look(checkResult.getStatus());
                                    RowsKt.m9161ListRowkE2Emc((ImageVector) pairLook.component1(), SelfCheckCopy.INSTANCE.name(checkResult.getCheck()), SelfCheckCopy.INSTANCE.line(checkResult), i12 == 0, 0L, (TileTone) pairLook.component2(), null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-730126625, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckContent$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                            invoke(rowScope, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer5, int i14) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i14 & 17) == 16 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-730126625, i14, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SelfCheckScreen.kt:271)");
                                            }
                                            RowsKt.RowValue(SelfCheckCopy.INSTANCE.status(checkResult.getStatus()), SelfCheckScreenKt.valueTone(checkResult.getStatus()), composer5, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer4, 54), composer4, 0, 3072, 8144);
                                    i12 = i13;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, r12);
                        if (state.getEnded()) {
                            composer3.startReplaceGroup(5004770);
                            boolean zChanged = composer3.changed(state);
                            SelfCheckState selfCheckState2 = state;
                            Object objRememberedValue = composer3.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = SelfCheckScreenKt.render(selfCheckState2);
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            String str = (String) objRememberedValue;
                            composer3.endReplaceGroup();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_report, composer3, 0), null, composer3, 0, 2);
                            MikaColors colors = MikaTheme.INSTANCE.getColors(composer3, 6);
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(SizeKt.m715heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, null), Dp.m6302constructorimpl(120), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS)), "selfcheck-report"), colors.getFill(), MikaShapes.INSTANCE.getChip()), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65466);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                            Function0<Unit> function0 = onCopy;
                            Function0<Unit> function1 = onGithub;
                            ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor2);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer3, 0), function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-copy"), null, null, false, composer3, 0, 56);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_github, composer3, 0), function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-github"), ButtonKind.Tonal, null, false, composer3, 3072, 48);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_report_note, composer3, 0), null, 0L, composer3, 0, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i9 >> 15) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z3;
                function5 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SelfCheckScreenKt.SelfCheckContent$lambda$27(state, z, onStart, onCancel, onCopy, onGithub, onBack, z5, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        i4 = i2 & 256;
        if (i4 != 0) {
            if ((100663296 & i) == 0) {
                function3 = function2;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i5 = 67108864;
                } else {
                    i5 = 33554432;
                }
                i3 |= i5;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-602491032, i3, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent (SelfCheckScreen.kt:250)");
                }
                if (state.getPhase() == SelfCheckState.Phase.Running) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.selfcheck_title, composerStartRestartGroup, 0);
                int i10 = i3;
                final boolean z12 = z4;
                final boolean z13 = z3;
                composer2 = composerStartRestartGroup;
                final Function2<? super Composer, ? super Integer, Unit> function9 = function4;
                PageKt.PageScaffold(strStringResource4, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-183692177, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r12v0 */
                    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r12v4 */
                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                        ?? r12;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i11 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-183692177, i11, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous> (SelfCheckScreen.kt:253)");
                        }
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_intro, composer3, 0), null, 0L, composer3, 0, 6);
                        if (z12) {
                            composer3.startReplaceGroup(-585221458);
                            r12 = 1;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_cancel, composer3, 0), onCancel, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-cancel"), ButtonKind.Tonal, null, false, composer3, 3456, 48);
                            composer3.endReplaceGroup();
                        } else {
                            r12 = 1;
                            composer3.startReplaceGroup(-585044200);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(state.getEnded() ? R.string.selfcheck_again : R.string.selfcheck_start, composer3, 0), onStart, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-start"), null, null, !z && z13, composer3, 384, 24);
                            if (z) {
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_task_running, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getWarn(), composer3, 48, 0);
                            }
                            composer3.endReplaceGroup();
                        }
                        Function2<Composer, Integer, Unit> function10 = function9;
                        composer3.startReplaceGroup(-434500745);
                        if (function10 != null) {
                            function10.invoke(composer3, 0);
                            Unit unit = Unit.INSTANCE;
                        }
                        composer3.endReplaceGroup();
                        float f = 12;
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_checks, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                        final SelfCheckState selfCheckState = state;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2134974082, r12, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i12) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i12 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2134974082, i12, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous> (SelfCheckScreen.kt:267)");
                                }
                                int i13 = 0;
                                for (Object obj : selfCheckState.getResults()) {
                                    int i14 = i13 + 1;
                                    if (i13 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final CheckResult checkResult = (CheckResult) obj;
                                    Pair pairLook = SelfCheckScreenKt.look(checkResult.getStatus());
                                    RowsKt.m9161ListRowkE2Emc((ImageVector) pairLook.component1(), SelfCheckCopy.INSTANCE.name(checkResult.getCheck()), SelfCheckCopy.INSTANCE.line(checkResult), i13 == 0, 0L, (TileTone) pairLook.component2(), null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-730126625, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckContent$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                            invoke(rowScope, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer5, int i15) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i15 & 17) == 16 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-730126625, i15, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SelfCheckScreen.kt:271)");
                                            }
                                            RowsKt.RowValue(SelfCheckCopy.INSTANCE.status(checkResult.getStatus()), SelfCheckScreenKt.valueTone(checkResult.getStatus()), composer5, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer4, 54), composer4, 0, 3072, 8144);
                                    i13 = i14;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, r12);
                        if (state.getEnded()) {
                            composer3.startReplaceGroup(5004770);
                            boolean zChanged = composer3.changed(state);
                            SelfCheckState selfCheckState2 = state;
                            Object objRememberedValue = composer3.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = SelfCheckScreenKt.render(selfCheckState2);
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            String str = (String) objRememberedValue;
                            composer3.endReplaceGroup();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_report, composer3, 0), null, composer3, 0, 2);
                            MikaColors colors = MikaTheme.INSTANCE.getColors(composer3, 6);
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(SizeKt.m715heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, null), Dp.m6302constructorimpl(120), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS)), "selfcheck-report"), colors.getFill(), MikaShapes.INSTANCE.getChip()), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65466);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                            Function0<Unit> function0 = onCopy;
                            Function0<Unit> function1 = onGithub;
                            ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor2);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer3, 0), function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-copy"), null, null, false, composer3, 0, 56);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_github, composer3, 0), function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-github"), ButtonKind.Tonal, null, false, composer3, 3072, 48);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_report_note, composer3, 0), null, 0L, composer3, 0, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i10 >> 15) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z3;
                function5 = function4;
            } else {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-602491032, i3, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent (SelfCheckScreen.kt:250)");
                }
                if (state.getPhase() == SelfCheckState.Phase.Running) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.selfcheck_title, composerStartRestartGroup, 0);
                int i11 = i3;
                final boolean z14 = z4;
                final boolean z15 = z3;
                composer2 = composerStartRestartGroup;
                final Function2<? super Composer, ? super Integer, Unit> function10 = function4;
                PageKt.PageScaffold(strStringResource5, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-183692177, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r12v0 */
                    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r12v4 */
                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i12) {
                        ?? r12;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i12 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-183692177, i12, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous> (SelfCheckScreen.kt:253)");
                        }
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_intro, composer3, 0), null, 0L, composer3, 0, 6);
                        if (z14) {
                            composer3.startReplaceGroup(-585221458);
                            r12 = 1;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_cancel, composer3, 0), onCancel, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-cancel"), ButtonKind.Tonal, null, false, composer3, 3456, 48);
                            composer3.endReplaceGroup();
                        } else {
                            r12 = 1;
                            composer3.startReplaceGroup(-585044200);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(state.getEnded() ? R.string.selfcheck_again : R.string.selfcheck_start, composer3, 0), onStart, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-start"), null, null, !z && z15, composer3, 384, 24);
                            if (z) {
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_task_running, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getWarn(), composer3, 48, 0);
                            }
                            composer3.endReplaceGroup();
                        }
                        Function2<Composer, Integer, Unit> function11 = function10;
                        composer3.startReplaceGroup(-434500745);
                        if (function11 != null) {
                            function11.invoke(composer3, 0);
                            Unit unit = Unit.INSTANCE;
                        }
                        composer3.endReplaceGroup();
                        float f = 12;
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_checks, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                        final SelfCheckState selfCheckState = state;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2134974082, r12, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i13) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i13 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2134974082, i13, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous> (SelfCheckScreen.kt:267)");
                                }
                                int i14 = 0;
                                for (Object obj : selfCheckState.getResults()) {
                                    int i15 = i14 + 1;
                                    if (i14 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final CheckResult checkResult = (CheckResult) obj;
                                    Pair pairLook = SelfCheckScreenKt.look(checkResult.getStatus());
                                    RowsKt.m9161ListRowkE2Emc((ImageVector) pairLook.component1(), SelfCheckCopy.INSTANCE.name(checkResult.getCheck()), SelfCheckCopy.INSTANCE.line(checkResult), i14 == 0, 0L, (TileTone) pairLook.component2(), null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-730126625, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckContent$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                            invoke(rowScope, composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer5, int i16) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i16 & 17) == 16 && composer5.getSkipping()) {
                                                composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-730126625, i16, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SelfCheckScreen.kt:271)");
                                            }
                                            RowsKt.RowValue(SelfCheckCopy.INSTANCE.status(checkResult.getStatus()), SelfCheckScreenKt.valueTone(checkResult.getStatus()), composer5, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer4, 54), composer4, 0, 3072, 8144);
                                    i14 = i15;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, r12);
                        if (state.getEnded()) {
                            composer3.startReplaceGroup(5004770);
                            boolean zChanged = composer3.changed(state);
                            SelfCheckState selfCheckState2 = state;
                            Object objRememberedValue = composer3.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = SelfCheckScreenKt.render(selfCheckState2);
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            String str = (String) objRememberedValue;
                            composer3.endReplaceGroup();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_report, composer3, 0), null, composer3, 0, 2);
                            MikaColors colors = MikaTheme.INSTANCE.getColors(composer3, 6);
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(SizeKt.m715heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, null), Dp.m6302constructorimpl(120), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS)), "selfcheck-report"), colors.getFill(), MikaShapes.INSTANCE.getChip()), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65466);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                            Function0<Unit> function0 = onCopy;
                            Function0<Unit> function1 = onGithub;
                            ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor2);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer3, 0), function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-copy"), null, null, false, composer3, 0, 56);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_github, composer3, 0), function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-github"), ButtonKind.Tonal, null, false, composer3, 3072, 48);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_report_note, composer3, 0), null, 0L, composer3, 0, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i11 >> 15) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z3;
                function5 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SelfCheckScreenKt.SelfCheckContent$lambda$27(state, z, onStart, onCancel, onCopy, onGithub, onBack, z5, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        function3 = function2;
        if ((i3 & 38347923) == 38347922) {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i4 != 0) {
                function4 = null;
            } else {
                function4 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-602491032, i3, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent (SelfCheckScreen.kt:250)");
            }
            if (state.getPhase() == SelfCheckState.Phase.Running) {
                z4 = true;
            } else {
                z4 = false;
            }
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.selfcheck_title, composerStartRestartGroup, 0);
            int i12 = i3;
            final boolean z16 = z4;
            final boolean z17 = z3;
            composer2 = composerStartRestartGroup;
            final Function2<? super Composer, ? super Integer, Unit> function11 = function4;
            PageKt.PageScaffold(strStringResource6, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-183692177, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference failed for: r12v0 */
                /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r12v4 */
                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i13) {
                    ?? r12;
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i13 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-183692177, i13, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous> (SelfCheckScreen.kt:253)");
                    }
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_intro, composer3, 0), null, 0L, composer3, 0, 6);
                    if (z16) {
                        composer3.startReplaceGroup(-585221458);
                        r12 = 1;
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_cancel, composer3, 0), onCancel, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-cancel"), ButtonKind.Tonal, null, false, composer3, 3456, 48);
                        composer3.endReplaceGroup();
                    } else {
                        r12 = 1;
                        composer3.startReplaceGroup(-585044200);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(state.getEnded() ? R.string.selfcheck_again : R.string.selfcheck_start, composer3, 0), onStart, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-start"), null, null, !z && z17, composer3, 384, 24);
                        if (z) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_task_running, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getWarn(), composer3, 48, 0);
                        }
                        composer3.endReplaceGroup();
                    }
                    Function2<Composer, Integer, Unit> function12 = function11;
                    composer3.startReplaceGroup(-434500745);
                    if (function12 != null) {
                        function12.invoke(composer3, 0);
                        Unit unit = Unit.INSTANCE;
                    }
                    composer3.endReplaceGroup();
                    float f = 12;
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_checks, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                    final SelfCheckState selfCheckState = state;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2134974082, r12, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i14) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i14 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2134974082, i14, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous> (SelfCheckScreen.kt:267)");
                            }
                            int i15 = 0;
                            for (Object obj : selfCheckState.getResults()) {
                                int i16 = i15 + 1;
                                if (i15 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final CheckResult checkResult = (CheckResult) obj;
                                Pair pairLook = SelfCheckScreenKt.look(checkResult.getStatus());
                                RowsKt.m9161ListRowkE2Emc((ImageVector) pairLook.component1(), SelfCheckCopy.INSTANCE.name(checkResult.getCheck()), SelfCheckCopy.INSTANCE.line(checkResult), i15 == 0, 0L, (TileTone) pairLook.component2(), null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-730126625, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckContent$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                        invoke(rowScope, composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer5, int i17) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-730126625, i17, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SelfCheckScreen.kt:271)");
                                        }
                                        RowsKt.RowValue(SelfCheckCopy.INSTANCE.status(checkResult.getStatus()), SelfCheckScreenKt.valueTone(checkResult.getStatus()), composer5, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 0, 3072, 8144);
                                i15 = i16;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, r12);
                    if (state.getEnded()) {
                        composer3.startReplaceGroup(5004770);
                        boolean zChanged = composer3.changed(state);
                        SelfCheckState selfCheckState2 = state;
                        Object objRememberedValue = composer3.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SelfCheckScreenKt.render(selfCheckState2);
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        String str = (String) objRememberedValue;
                        composer3.endReplaceGroup();
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_report, composer3, 0), null, composer3, 0, 2);
                        MikaColors colors = MikaTheme.INSTANCE.getColors(composer3, 6);
                        Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(SizeKt.m715heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, null), Dp.m6302constructorimpl(120), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS)), "selfcheck-report"), colors.getFill(), MikaShapes.INSTANCE.getChip()), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), Dp.m6302constructorimpl(f));
                        ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65466);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                        Function0<Unit> function0 = onCopy;
                        Function0<Unit> function1 = onGithub;
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer3, 0), function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-copy"), null, null, false, composer3, 0, 56);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_github, composer3, 0), function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-github"), ButtonKind.Tonal, null, false, composer3, 3072, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_report_note, composer3, 0), null, 0L, composer3, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i12 >> 15) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z5 = z3;
            function5 = function4;
        } else {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i4 != 0) {
                function4 = null;
            } else {
                function4 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-602491032, i3, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent (SelfCheckScreen.kt:250)");
            }
            if (state.getPhase() == SelfCheckState.Phase.Running) {
                z4 = true;
            } else {
                z4 = false;
            }
            String strStringResource7 = StringResources_androidKt.stringResource(R.string.selfcheck_title, composerStartRestartGroup, 0);
            int i13 = i3;
            final boolean z18 = z4;
            final boolean z19 = z3;
            composer2 = composerStartRestartGroup;
            final Function2<? super Composer, ? super Integer, Unit> function12 = function4;
            PageKt.PageScaffold(strStringResource7, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-183692177, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference failed for: r12v0 */
                /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r12v4 */
                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i14) {
                    ?? r12;
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i14 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-183692177, i14, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous> (SelfCheckScreen.kt:253)");
                    }
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_intro, composer3, 0), null, 0L, composer3, 0, 6);
                    if (z18) {
                        composer3.startReplaceGroup(-585221458);
                        r12 = 1;
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_cancel, composer3, 0), onCancel, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-cancel"), ButtonKind.Tonal, null, false, composer3, 3456, 48);
                        composer3.endReplaceGroup();
                    } else {
                        r12 = 1;
                        composer3.startReplaceGroup(-585044200);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(state.getEnded() ? R.string.selfcheck_again : R.string.selfcheck_start, composer3, 0), onStart, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "selfcheck-start"), null, null, !z && z19, composer3, 384, 24);
                        if (z) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_task_running, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getWarn(), composer3, 48, 0);
                        }
                        composer3.endReplaceGroup();
                    }
                    Function2<Composer, Integer, Unit> function13 = function12;
                    composer3.startReplaceGroup(-434500745);
                    if (function13 != null) {
                        function13.invoke(composer3, 0);
                        Unit unit = Unit.INSTANCE;
                    }
                    composer3.endReplaceGroup();
                    float f = 12;
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_checks, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer3, 48, 0);
                    final SelfCheckState selfCheckState = state;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2134974082, r12, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt.SelfCheckContent.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i15) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i15 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2134974082, i15, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous> (SelfCheckScreen.kt:267)");
                            }
                            int i16 = 0;
                            for (Object obj : selfCheckState.getResults()) {
                                int i17 = i16 + 1;
                                if (i16 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final CheckResult checkResult = (CheckResult) obj;
                                Pair pairLook = SelfCheckScreenKt.look(checkResult.getStatus());
                                RowsKt.m9161ListRowkE2Emc((ImageVector) pairLook.component1(), SelfCheckCopy.INSTANCE.name(checkResult.getCheck()), SelfCheckCopy.INSTANCE.line(checkResult), i16 == 0, 0L, (TileTone) pairLook.component2(), null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-730126625, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckContent$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer5, Integer num) {
                                        invoke(rowScope, composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer5, int i18) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i18 & 17) == 16 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-730126625, i18, -1, "com.wangzan101.mika.selfcheck.ui.SelfCheckContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SelfCheckScreen.kt:271)");
                                        }
                                        RowsKt.RowValue(SelfCheckCopy.INSTANCE.status(checkResult.getStatus()), SelfCheckScreenKt.valueTone(checkResult.getStatus()), composer5, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 0, 3072, 8144);
                                i16 = i17;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, r12);
                    if (state.getEnded()) {
                        composer3.startReplaceGroup(5004770);
                        boolean zChanged = composer3.changed(state);
                        SelfCheckState selfCheckState2 = state;
                        Object objRememberedValue = composer3.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SelfCheckScreenKt.render(selfCheckState2);
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        String str = (String) objRememberedValue;
                        composer3.endReplaceGroup();
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.selfcheck_report, composer3, 0), null, composer3, 0, 2);
                        MikaColors colors = MikaTheme.INSTANCE.getColors(composer3, 6);
                        Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(SizeKt.m715heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, null), Dp.m6302constructorimpl(120), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS)), "selfcheck-report"), colors.getFill(), MikaShapes.INSTANCE.getChip()), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), ScrollKt.rememberScrollState(0, composer3, 0, r12), false, null, false, 14, null), Dp.m6302constructorimpl(f));
                        ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65466);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                        Function0<Unit> function0 = onCopy;
                        Function0<Unit> function1 = onGithub;
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_copy, composer3, 0), function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-copy"), null, null, false, composer3, 0, 56);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.selfcheck_github, composer3, 0), function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "selfcheck-github"), ButtonKind.Tonal, null, false, composer3, 3072, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.selfcheck_report_note, composer3, 0), null, 0L, composer3, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i13 >> 15) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z5 = z3;
            function5 = function4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SelfCheckScreenKt.SelfCheckContent$lambda$27(state, z, onStart, onCancel, onCopy, onGithub, onBack, z5, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<ImageVector, TileTone> look(CheckStatus checkStatus) {
        switch (WhenMappings.$EnumSwitchMapping$0[checkStatus.ordinal()]) {
            case 1:
                return TuplesKt.to(MikaIcons.INSTANCE.getClock(), TileTone.Neutral);
            case 2:
                return TuplesKt.to(MikaIcons.INSTANCE.getRefresh(), TileTone.Accent);
            case 3:
                return TuplesKt.to(MikaIcons.INSTANCE.getCheck(), TileTone.Ok);
            case 4:
                return TuplesKt.to(MikaIcons.INSTANCE.getExclaim(), TileTone.Warn);
            case 5:
                return TuplesKt.to(MikaIcons.INSTANCE.getClose(), TileTone.Bad);
            case 6:
                return TuplesKt.to(MikaIcons.INSTANCE.getMore(), TileTone.Neutral);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ValueTone valueTone(CheckStatus checkStatus) {
        int i = WhenMappings.$EnumSwitchMapping$0[checkStatus.ordinal()];
        if (i == 3) {
            return ValueTone.Ok;
        }
        if (i == 4) {
            return ValueTone.Warn;
        }
        if (i == 5) {
            return ValueTone.Bad;
        }
        return ValueTone.Plain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SelfCheckScreen$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelfCheckScreen$lambda$9(MutableState<Job> mutableState, Job job) {
        mutableState.setValue(job);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Pair<Integer, CheckOutcome>> SelfCheckScreen$lambda$14(State<? extends List<Pair<Integer, CheckOutcome>>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfCheckState SelfCheckScreen$lambda$16(State<SelfCheckState> state) {
        return state.getValue();
    }
}
