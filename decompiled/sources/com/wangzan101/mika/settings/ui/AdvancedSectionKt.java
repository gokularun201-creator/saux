package com.wangzan101.mika.settings.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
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
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.cap.sandbox.SandboxUsage;
import com.wangzan101.mika.cap.sandbox.SandboxUsageReader;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.cap.sandbox.WorkspaceUsage;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.terminal.TerminalLauncher;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AdvancedSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u008f\u0001\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\n2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\n2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aK\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\n\u0010\u0004\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010\r\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"AdvancedSettings", "", "(Landroidx/compose/runtime/Composer;I)V", "AdvancedSection", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "networkAllowed", "", "isolationIssue", "onNetworkChange", "Lkotlin/Function1;", "onReset", "Lkotlin/Function0;", "usage", "Lcom/wangzan101/mika/cap/sandbox/SandboxUsage;", "onOpenTerminal", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceUsage;", "onClearWorkspace", "onClearAll", "(Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/cap/sandbox/SandboxUsage;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Note", "text", "", "color", "Landroidx/compose/ui/graphics/Color;", "Note-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "UsageGroup", "u", "onClear", "(Lcom/wangzan101/mika/cap/sandbox/SandboxUsage;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "network", "reload", "", "confirming", "clearing", "clearingAll"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AdvancedSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$33(SandboxStatus sandboxStatus, boolean z, boolean z2, Function1 function1, Function0 function0, SandboxUsage sandboxUsage, Function1 function2, Function1 function3, Function0 function4, int i, int i2, Composer composer, int i3) {
        AdvancedSection(sandboxStatus, z, z2, function1, function0, sandboxUsage, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$55(SandboxStatus sandboxStatus, boolean z, boolean z2, Function1 function1, Function0 function0, SandboxUsage sandboxUsage, Function1 function2, Function1 function3, Function0 function4, int i, int i2, Composer composer, int i3) {
        AdvancedSection(sandboxStatus, z, z2, function1, function0, sandboxUsage, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSettings$lambda$26(int i, Composer composer, int i2) {
        AdvancedSettings(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Note_RPmYEkk$lambda$56(String str, long j, int i, Composer composer, int i2) {
        m8416NoteRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageGroup$lambda$57(SandboxUsage sandboxUsage, Function1 function1, Function1 function2, Function0 function0, int i, Composer composer, int i2) {
        UsageGroup(sandboxUsage, function1, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AdvancedSettings(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1023033516);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1023033516, i, -1, "com.wangzan101.mika.settings.ui.AdvancedSettings (AdvancedSection.kt:111)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SandboxState.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final SandboxState sandboxState = (SandboxState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState(sandboxState.getStatus(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sandboxState.getNetworkAllowed()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            final MikaApp mikaApp = (MikaApp) applicationContext;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new SandboxUsageReader(new SandboxDirs(context), new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AdvancedSettings$lambda$8$lambda$5(mikaApp);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AdvancedSettings$lambda$8$lambda$6(mikaApp);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AdvancedSettings$lambda$8$lambda$7(mikaApp);
                    }
                }, WorkspaceResolver.INSTANCE.resolver(context));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final SandboxUsageReader sandboxUsageReader = (SandboxUsageReader) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(AdvancedSettings$lambda$13(mutableIntState));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(sandboxUsageReader);
            AdvancedSectionKt$AdvancedSettings$1$1 advancedSectionKt$AdvancedSettings$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || advancedSectionKt$AdvancedSettings$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                advancedSectionKt$AdvancedSettings$1$1RememberedValue = new AdvancedSectionKt$AdvancedSettings$1$1(sandboxUsageReader, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(advancedSectionKt$AdvancedSettings$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) advancedSectionKt$AdvancedSettings$1$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue6 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue6).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SandboxStatus sandboxStatusAdvancedSettings$lambda$1 = AdvancedSettings$lambda$1(stateCollectAsState);
            boolean zAdvancedSettings$lambda$3 = AdvancedSettings$lambda$3(mutableState);
            boolean z = sandboxState.getIsolationIssue() != null;
            SandboxUsage sandboxUsageAdvancedSettings$lambda$10 = AdvancedSettings$lambda$10(mutableState2);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(sandboxState);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdvancedSectionKt.AdvancedSettings$lambda$17$lambda$16(sandboxState, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function1 function1 = (Function1) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AdvancedSettings$lambda$19$lambda$18(coroutineScope, context, mutableIntState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function0 function0 = (Function0) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdvancedSectionKt.AdvancedSettings$lambda$21$lambda$20(context, (WorkspaceUsage) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            Function1 function2 = (Function1) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(sandboxUsageReader);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdvancedSectionKt.AdvancedSettings$lambda$23$lambda$22(sandboxUsageReader, coroutineScope, mutableIntState, (WorkspaceUsage) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            Function1 function3 = (Function1) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(sandboxUsageReader);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AdvancedSettings$lambda$25$lambda$24(sandboxUsageReader, coroutineScope, mutableIntState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            composerStartRestartGroup.endReplaceGroup();
            AdvancedSection(sandboxStatusAdvancedSettings$lambda$1, zAdvancedSettings$lambda$3, z, function1, function0, sandboxUsageAdvancedSettings$lambda$10, function2, function3, (Function0) objRememberedValue11, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdvancedSectionKt.AdvancedSettings$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean AdvancedSettings$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AdvancedSettings$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List AdvancedSettings$lambda$8$lambda$5(MikaApp mikaApp) {
        return mikaApp.getConversations().list(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection AdvancedSettings$lambda$8$lambda$6(MikaApp mikaApp) {
        return mikaApp.getTaskState().getActiveConversations().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List AdvancedSettings$lambda$8$lambda$7(MikaApp mikaApp) {
        return mikaApp.getProjects().getProjects().getValue();
    }

    private static final SandboxUsage AdvancedSettings$lambda$10(MutableState<SandboxUsage> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AdvancedSettings$lambda$13(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final void AdvancedSettings$clearing(CoroutineScope coroutineScope, MutableIntState mutableIntState, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AdvancedSectionKt$AdvancedSettings$clearing$1(function1, mutableIntState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSettings$lambda$17$lambda$16(SandboxState sandboxState, MutableState mutableState, boolean z) {
        sandboxState.setNetworkAllowed(z);
        AdvancedSettings$lambda$4(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSettings$lambda$21$lambda$20(Context context, WorkspaceUsage w) {
        Intrinsics.checkNotNullParameter(w, "w");
        String projectId = w.getProjectId();
        String conversationId = w.getConversationId();
        if (projectId != null) {
            TerminalLauncher.INSTANCE.openWorkspace(context, new WorkspaceKey.Project(projectId), w.getTitle());
        } else if (conversationId != null) {
            TerminalLauncher.INSTANCE.open(context, conversationId, w.getTitle());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSettings$lambda$23$lambda$22(SandboxUsageReader sandboxUsageReader, CoroutineScope coroutineScope, MutableIntState mutableIntState, WorkspaceUsage w) {
        Intrinsics.checkNotNullParameter(w, "w");
        AdvancedSettings$clearing(coroutineScope, mutableIntState, new AdvancedSectionKt$AdvancedSettings$5$1$1(sandboxUsageReader, w, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSettings$lambda$25$lambda$24(SandboxUsageReader sandboxUsageReader, CoroutineScope coroutineScope, MutableIntState mutableIntState) {
        AdvancedSettings$clearing(coroutineScope, mutableIntState, new AdvancedSectionKt$AdvancedSettings$6$1$1(sandboxUsageReader, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSettings$lambda$19$lambda$18(CoroutineScope coroutineScope, Context context, MutableIntState mutableIntState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AdvancedSectionKt$AdvancedSettings$3$1$1(context, mutableIntState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$28$lambda$27(WorkspaceUsage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$30$lambda$29(WorkspaceUsage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0131  */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:107:0x013b  */
    /* JADX WARN: Code duplicated, block: B:109:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x015a  */
    /* JADX WARN: Code duplicated, block: B:113:0x015e  */
    /* JADX WARN: Code duplicated, block: B:115:0x016d  */
    /* JADX WARN: Code duplicated, block: B:117:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0180  */
    /* JADX WARN: Code duplicated, block: B:121:0x018f  */
    /* JADX WARN: Code duplicated, block: B:123:0x019e  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:142:0x0214  */
    /* JADX WARN: Code duplicated, block: B:145:0x0232  */
    /* JADX WARN: Code duplicated, block: B:148:0x027a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0280  */
    /* JADX WARN: Code duplicated, block: B:151:0x028f  */
    /* JADX WARN: Code duplicated, block: B:152:0x029a  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:166:0x0359  */
    /* JADX WARN: Code duplicated, block: B:168:0x0368  */
    /* JADX WARN: Code duplicated, block: B:172:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:179:0x0419  */
    /* JADX WARN: Code duplicated, block: B:183:0x0428  */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x010d  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    public static final void AdvancedSection(final SandboxStatus status, final boolean z, final boolean z2, final Function1<? super Boolean, Unit> onNetworkChange, final Function0<Unit> onReset, SandboxUsage sandboxUsage, Function1<? super WorkspaceUsage, Unit> function1, Function1<? super WorkspaceUsage, Unit> function2, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Function1<? super WorkspaceUsage, Unit> function3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        SandboxUsage sandboxUsage2;
        Function1<? super WorkspaceUsage, Unit> function4;
        Function1<? super WorkspaceUsage, Unit> function5;
        Function0<Unit> function6;
        Object objRememberedValue;
        int i10;
        MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object objRememberedValue3;
        final MutableState mutableState3;
        int i11;
        Object objRememberedValue4;
        final MutableState mutableState4;
        Object objRememberedValue5;
        final WorkspaceUsage workspaceUsageAdvancedSection$lambda$38;
        Object objRememberedValue6;
        Function1<? super WorkspaceUsage, Unit> function7;
        Function0<Unit> function8;
        final Function1<? super WorkspaceUsage, Unit> function9;
        Function1<? super WorkspaceUsage, Unit> function10;
        final SandboxUsage sandboxUsage3;
        Object objRememberedValue7;
        final MutableState mutableState5;
        Object objRememberedValue8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue9;
        Object objRememberedValue10;
        Object objRememberedValue11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(onNetworkChange, "onNetworkChange");
        Intrinsics.checkNotNullParameter(onReset, "onReset");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1217737356);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(status) ? 4 : 2) | i;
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
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onNetworkChange) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onReset) ? 16384 : 8192;
        }
        int i12 = i2 & 32;
        if (i12 == 0) {
            if ((196608 & i) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(sandboxUsage) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 256;
                if (i8 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                    if (i12 != 0) {
                        sandboxUsage2 = null;
                    } else {
                        sandboxUsage2 = sandboxUsage;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AdvancedSectionKt.AdvancedSection$lambda$28$lambda$27((WorkspaceUsage) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue11;
                    } else {
                        function4 = function3;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AdvancedSectionKt.AdvancedSection$lambda$30$lambda$29((WorkspaceUsage) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue10;
                    } else {
                        function5 = function2;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue9;
                    } else {
                        function6 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1217737356, i3, -1, "com.wangzan101.mika.settings.ui.AdvancedSection (AdvancedSection.kt:173)");
                    }
                    if (status instanceof SandboxStatus.Unsupported) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final SandboxUsage sandboxUsage4 = sandboxUsage2;
                            final Function1<? super WorkspaceUsage, Unit> function11 = function4;
                            final Function1<? super WorkspaceUsage, Unit> function12 = function5;
                            final Function0<Unit> function13 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return AdvancedSectionKt.AdvancedSection$lambda$33(status, z, z2, onNetworkChange, onReset, sandboxUsage4, function11, function12, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        i10 = 2;
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        i10 = 2;
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i10, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    i11 = i3;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1764421895, true, new AnonymousClass5(z, z2, status, onNetworkChange, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    composerStartRestartGroup.startReplaceGroup(-2014452992);
                    if (sandboxUsage2 == null) {
                        mutableState4 = mutableState2;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            mutableState4 = mutableState2;
                            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$44$lambda$43(mutableState4, (WorkspaceUsage) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        } else {
                            mutableState4 = mutableState2;
                        }
                        Function1 function14 = (Function1) objRememberedValue4;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$46$lambda$45(mutableState3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        UsageGroup(sandboxUsage2, function4, function14, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11 >> 15) & 112) | 3456);
                        Unit unit = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    workspaceUsageAdvancedSection$lambda$38 = AdvancedSection$lambda$38(mutableState4);
                    composerStartRestartGroup.startReplaceGroup(-2014448685);
                    if (workspaceUsageAdvancedSection$lambda$38 == null) {
                        function7 = function5;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AdvancedSectionKt.AdvancedSection$lambda$50$lambda$49$lambda$48(mutableState4);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = function5;
                        DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1175357087$app_release(), ComposableLambdaKt.rememberComposableLambda(1833739966, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1833739966, i13, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:195)");
                                }
                                TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.clearBody(workspaceUsageAdvancedSection$lambda$38), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1802844451, true, new AdvancedSectionKt$AdvancedSection$7$3(function7, workspaceUsageAdvancedSection$lambda$38, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1144461572, true, new AdvancedSectionKt$AdvancedSection$7$4(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-2014434202);
                    if (AdvancedSection$lambda$41(mutableState3)) {
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AdvancedSectionKt.AdvancedSection$lambda$52$lambda$51(mutableState3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8444getLambda$57666833$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8442getLambda$418126544$app_release(), ComposableLambdaKt.rememberComposableLambda(-778586255, true, new AnonymousClass9(function6, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1139045966, true, new AnonymousClass10(mutableState3), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (AdvancedSection$lambda$35(mutableState)) {
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            mutableState5 = mutableState;
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AdvancedSectionKt.AdvancedSection$lambda$54$lambda$53(mutableState5);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        } else {
                            mutableState5 = mutableState;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8443getLambda$465690448$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8446getLambda$826150159$app_release(), ComposableLambdaKt.rememberComposableLambda(-1186609870, true, new AnonymousClass12(onReset, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1547069581, true, new AnonymousClass13(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function6;
                    function9 = function4;
                    function10 = function7;
                    sandboxUsage3 = sandboxUsage2;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    sandboxUsage3 = sandboxUsage;
                    function10 = function2;
                    function9 = function3;
                    function8 = function0;
                }
                scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Function1<? super WorkspaceUsage, Unit> function15 = function10;
                    final Function0<Unit> function16 = function8;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AdvancedSectionKt.AdvancedSection$lambda$55(status, z, z2, onNetworkChange, onReset, sandboxUsage3, function9, function15, function16, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            function3 = function1;
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i2 & 256;
            if (i8 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i12 != 0) {
                    sandboxUsage2 = null;
                } else {
                    sandboxUsage2 = sandboxUsage;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$28$lambda$27((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue11;
                } else {
                    function4 = function3;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$30$lambda$29((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue10;
                } else {
                    function5 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue9;
                } else {
                    function6 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1217737356, i3, -1, "com.wangzan101.mika.settings.ui.AdvancedSection (AdvancedSection.kt:173)");
                }
                if (status instanceof SandboxStatus.Unsupported) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final SandboxUsage sandboxUsage5 = sandboxUsage2;
                        final Function1 function17 = function4;
                        final Function1 function18 = function5;
                        final Function0 function19 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return AdvancedSectionKt.AdvancedSection$lambda$33(status, z, z2, onNetworkChange, onReset, sandboxUsage5, function17, function18, function19, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    i10 = 2;
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    i10 = 2;
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i10, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                i11 = i3;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1764421895, true, new AnonymousClass5(z, z2, status, onNetworkChange, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.startReplaceGroup(-2014452992);
                if (sandboxUsage2 == null) {
                    mutableState4 = mutableState2;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState2;
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$44$lambda$43(mutableState4, (WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        mutableState4 = mutableState2;
                    }
                    Function1 function110 = (Function1) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$46$lambda$45(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    UsageGroup(sandboxUsage2, function4, function110, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11 >> 15) & 112) | 3456);
                    Unit unit3 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workspaceUsageAdvancedSection$lambda$38 = AdvancedSection$lambda$38(mutableState4);
                composerStartRestartGroup.startReplaceGroup(-2014448685);
                if (workspaceUsageAdvancedSection$lambda$38 == null) {
                    function7 = function5;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$50$lambda$49$lambda$48(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function5;
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1175357087$app_release(), ComposableLambdaKt.rememberComposableLambda(1833739966, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1833739966, i13, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:195)");
                            }
                            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.clearBody(workspaceUsageAdvancedSection$lambda$38), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1802844451, true, new AdvancedSectionKt$AdvancedSection$7$3(function7, workspaceUsageAdvancedSection$lambda$38, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1144461572, true, new AdvancedSectionKt$AdvancedSection$7$4(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit4 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-2014434202);
                if (AdvancedSection$lambda$41(mutableState3)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$52$lambda$51(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8444getLambda$57666833$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8442getLambda$418126544$app_release(), ComposableLambdaKt.rememberComposableLambda(-778586255, true, new AnonymousClass9(function6, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1139045966, true, new AnonymousClass10(mutableState3), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (AdvancedSection$lambda$35(mutableState)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState;
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$54$lambda$53(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        mutableState5 = mutableState;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8443getLambda$465690448$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8446getLambda$826150159$app_release(), ComposableLambdaKt.rememberComposableLambda(-1186609870, true, new AnonymousClass12(onReset, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1547069581, true, new AnonymousClass13(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function6;
                function9 = function4;
                function10 = function7;
                sandboxUsage3 = sandboxUsage2;
            } else {
                if (i12 != 0) {
                    sandboxUsage2 = null;
                } else {
                    sandboxUsage2 = sandboxUsage;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$28$lambda$27((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue11;
                } else {
                    function4 = function3;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$30$lambda$29((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue10;
                } else {
                    function5 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue9;
                } else {
                    function6 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1217737356, i3, -1, "com.wangzan101.mika.settings.ui.AdvancedSection (AdvancedSection.kt:173)");
                }
                if (status instanceof SandboxStatus.Unsupported) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final SandboxUsage sandboxUsage6 = sandboxUsage2;
                        final Function1 function111 = function4;
                        final Function1 function112 = function5;
                        final Function0 function113 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return AdvancedSectionKt.AdvancedSection$lambda$33(status, z, z2, onNetworkChange, onReset, sandboxUsage6, function111, function112, function113, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    i10 = 2;
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    i10 = 2;
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i10, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                i11 = i3;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1764421895, true, new AnonymousClass5(z, z2, status, onNetworkChange, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.startReplaceGroup(-2014452992);
                if (sandboxUsage2 == null) {
                    mutableState4 = mutableState2;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState2;
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$44$lambda$43(mutableState4, (WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        mutableState4 = mutableState2;
                    }
                    Function1 function114 = (Function1) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$46$lambda$45(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    UsageGroup(sandboxUsage2, function4, function114, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11 >> 15) & 112) | 3456);
                    Unit unit5 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workspaceUsageAdvancedSection$lambda$38 = AdvancedSection$lambda$38(mutableState4);
                composerStartRestartGroup.startReplaceGroup(-2014448685);
                if (workspaceUsageAdvancedSection$lambda$38 == null) {
                    function7 = function5;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$50$lambda$49$lambda$48(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function5;
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1175357087$app_release(), ComposableLambdaKt.rememberComposableLambda(1833739966, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1833739966, i13, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:195)");
                            }
                            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.clearBody(workspaceUsageAdvancedSection$lambda$38), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1802844451, true, new AdvancedSectionKt$AdvancedSection$7$3(function7, workspaceUsageAdvancedSection$lambda$38, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1144461572, true, new AdvancedSectionKt$AdvancedSection$7$4(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit6 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-2014434202);
                if (AdvancedSection$lambda$41(mutableState3)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$52$lambda$51(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8444getLambda$57666833$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8442getLambda$418126544$app_release(), ComposableLambdaKt.rememberComposableLambda(-778586255, true, new AnonymousClass9(function6, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1139045966, true, new AnonymousClass10(mutableState3), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (AdvancedSection$lambda$35(mutableState)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState;
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$54$lambda$53(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        mutableState5 = mutableState;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8443getLambda$465690448$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8446getLambda$826150159$app_release(), ComposableLambdaKt.rememberComposableLambda(-1186609870, true, new AnonymousClass12(onReset, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1547069581, true, new AnonymousClass13(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function6;
                function9 = function4;
                function10 = function7;
                sandboxUsage3 = sandboxUsage2;
            }
            scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                final Function1 function115 = function10;
                final Function0 function116 = function8;
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AdvancedSectionKt.AdvancedSection$lambda$55(status, z, z2, onNetworkChange, onReset, sandboxUsage3, function9, function115, function116, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                function3 = function1;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i2 & 256;
            if (i8 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i12 != 0) {
                    sandboxUsage2 = null;
                } else {
                    sandboxUsage2 = sandboxUsage;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$28$lambda$27((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue11;
                } else {
                    function4 = function3;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$30$lambda$29((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue10;
                } else {
                    function5 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue9;
                } else {
                    function6 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1217737356, i3, -1, "com.wangzan101.mika.settings.ui.AdvancedSection (AdvancedSection.kt:173)");
                }
                if (status instanceof SandboxStatus.Unsupported) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final SandboxUsage sandboxUsage7 = sandboxUsage2;
                        final Function1 function117 = function4;
                        final Function1 function118 = function5;
                        final Function0 function119 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return AdvancedSectionKt.AdvancedSection$lambda$33(status, z, z2, onNetworkChange, onReset, sandboxUsage7, function117, function118, function119, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    i10 = 2;
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    i10 = 2;
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i10, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                i11 = i3;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1764421895, true, new AnonymousClass5(z, z2, status, onNetworkChange, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.startReplaceGroup(-2014452992);
                if (sandboxUsage2 == null) {
                    mutableState4 = mutableState2;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState2;
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$44$lambda$43(mutableState4, (WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        mutableState4 = mutableState2;
                    }
                    Function1 function1110 = (Function1) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$46$lambda$45(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    UsageGroup(sandboxUsage2, function4, function1110, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11 >> 15) & 112) | 3456);
                    Unit unit7 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workspaceUsageAdvancedSection$lambda$38 = AdvancedSection$lambda$38(mutableState4);
                composerStartRestartGroup.startReplaceGroup(-2014448685);
                if (workspaceUsageAdvancedSection$lambda$38 == null) {
                    function7 = function5;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$50$lambda$49$lambda$48(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function5;
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1175357087$app_release(), ComposableLambdaKt.rememberComposableLambda(1833739966, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1833739966, i13, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:195)");
                            }
                            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.clearBody(workspaceUsageAdvancedSection$lambda$38), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1802844451, true, new AdvancedSectionKt$AdvancedSection$7$3(function7, workspaceUsageAdvancedSection$lambda$38, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1144461572, true, new AdvancedSectionKt$AdvancedSection$7$4(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit8 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-2014434202);
                if (AdvancedSection$lambda$41(mutableState3)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$52$lambda$51(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8444getLambda$57666833$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8442getLambda$418126544$app_release(), ComposableLambdaKt.rememberComposableLambda(-778586255, true, new AnonymousClass9(function6, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1139045966, true, new AnonymousClass10(mutableState3), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (AdvancedSection$lambda$35(mutableState)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState;
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$54$lambda$53(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        mutableState5 = mutableState;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8443getLambda$465690448$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8446getLambda$826150159$app_release(), ComposableLambdaKt.rememberComposableLambda(-1186609870, true, new AnonymousClass12(onReset, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1547069581, true, new AnonymousClass13(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function6;
                function9 = function4;
                function10 = function7;
                sandboxUsage3 = sandboxUsage2;
            } else {
                if (i12 != 0) {
                    sandboxUsage2 = null;
                } else {
                    sandboxUsage2 = sandboxUsage;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$28$lambda$27((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue11;
                } else {
                    function4 = function3;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$30$lambda$29((WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue10;
                } else {
                    function5 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue9;
                } else {
                    function6 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1217737356, i3, -1, "com.wangzan101.mika.settings.ui.AdvancedSection (AdvancedSection.kt:173)");
                }
                if (status instanceof SandboxStatus.Unsupported) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final SandboxUsage sandboxUsage8 = sandboxUsage2;
                        final Function1 function1111 = function4;
                        final Function1 function1112 = function5;
                        final Function0 function1113 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return AdvancedSectionKt.AdvancedSection$lambda$33(status, z, z2, onNetworkChange, onReset, sandboxUsage8, function1111, function1112, function1113, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    i10 = 2;
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    i10 = 2;
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i10, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                i11 = i3;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1764421895, true, new AnonymousClass5(z, z2, status, onNetworkChange, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.startReplaceGroup(-2014452992);
                if (sandboxUsage2 == null) {
                    mutableState4 = mutableState2;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState2;
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$44$lambda$43(mutableState4, (WorkspaceUsage) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        mutableState4 = mutableState2;
                    }
                    Function1 function1114 = (Function1) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$46$lambda$45(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    UsageGroup(sandboxUsage2, function4, function1114, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11 >> 15) & 112) | 3456);
                    Unit unit9 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workspaceUsageAdvancedSection$lambda$38 = AdvancedSection$lambda$38(mutableState4);
                composerStartRestartGroup.startReplaceGroup(-2014448685);
                if (workspaceUsageAdvancedSection$lambda$38 == null) {
                    function7 = function5;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$50$lambda$49$lambda$48(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function5;
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1175357087$app_release(), ComposableLambdaKt.rememberComposableLambda(1833739966, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1833739966, i13, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:195)");
                            }
                            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.clearBody(workspaceUsageAdvancedSection$lambda$38), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1802844451, true, new AdvancedSectionKt$AdvancedSection$7$3(function7, workspaceUsageAdvancedSection$lambda$38, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1144461572, true, new AdvancedSectionKt$AdvancedSection$7$4(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit10 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-2014434202);
                if (AdvancedSection$lambda$41(mutableState3)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$52$lambda$51(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8444getLambda$57666833$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8442getLambda$418126544$app_release(), ComposableLambdaKt.rememberComposableLambda(-778586255, true, new AnonymousClass9(function6, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1139045966, true, new AnonymousClass10(mutableState3), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (AdvancedSection$lambda$35(mutableState)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState;
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AdvancedSection$lambda$54$lambda$53(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        mutableState5 = mutableState;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8443getLambda$465690448$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8446getLambda$826150159$app_release(), ComposableLambdaKt.rememberComposableLambda(-1186609870, true, new AnonymousClass12(onReset, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1547069581, true, new AnonymousClass13(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function6;
                function9 = function4;
                function10 = function7;
                sandboxUsage3 = sandboxUsage2;
            }
            scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                final Function1 function1115 = function10;
                final Function0 function1116 = function8;
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AdvancedSectionKt.AdvancedSection$lambda$55(status, z, z2, onNetworkChange, onReset, sandboxUsage3, function9, function1115, function1116, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        function3 = function1;
        i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i7 = 8388608;
            } else {
                i7 = 4194304;
            }
            i3 |= i7;
        }
        i8 = i2 & 256;
        if (i8 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i3 |= i9;
        }
        if ((i3 & 38347923) == 38347922) {
            if (i12 != 0) {
                sandboxUsage2 = null;
            } else {
                sandboxUsage2 = sandboxUsage;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AdvancedSectionKt.AdvancedSection$lambda$28$lambda$27((WorkspaceUsage) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue11;
            } else {
                function4 = function3;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AdvancedSectionKt.AdvancedSection$lambda$30$lambda$29((WorkspaceUsage) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue10;
            } else {
                function5 = function2;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function0) objRememberedValue9;
            } else {
                function6 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1217737356, i3, -1, "com.wangzan101.mika.settings.ui.AdvancedSection (AdvancedSection.kt:173)");
            }
            if (status instanceof SandboxStatus.Unsupported) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final SandboxUsage sandboxUsage9 = sandboxUsage2;
                    final Function1 function1117 = function4;
                    final Function1 function1118 = function5;
                    final Function0 function1119 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AdvancedSectionKt.AdvancedSection$lambda$33(status, z, z2, onNetworkChange, onReset, sandboxUsage9, function1117, function1118, function1119, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                i10 = 2;
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                i10 = 2;
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i10, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            i11 = i3;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1764421895, true, new AnonymousClass5(z, z2, status, onNetworkChange, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            composerStartRestartGroup.startReplaceGroup(-2014452992);
            if (sandboxUsage2 == null) {
                mutableState4 = mutableState2;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState2;
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$44$lambda$43(mutableState4, (WorkspaceUsage) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState4 = mutableState2;
                }
                Function1 function11110 = (Function1) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$46$lambda$45(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                UsageGroup(sandboxUsage2, function4, function11110, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11 >> 15) & 112) | 3456);
                Unit unit11 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            workspaceUsageAdvancedSection$lambda$38 = AdvancedSection$lambda$38(mutableState4);
            composerStartRestartGroup.startReplaceGroup(-2014448685);
            if (workspaceUsageAdvancedSection$lambda$38 == null) {
                function7 = function5;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$50$lambda$49$lambda$48(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function5;
                DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1175357087$app_release(), ComposableLambdaKt.rememberComposableLambda(1833739966, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1833739966, i13, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:195)");
                        }
                        TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.clearBody(workspaceUsageAdvancedSection$lambda$38), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1802844451, true, new AdvancedSectionKt$AdvancedSection$7$3(function7, workspaceUsageAdvancedSection$lambda$38, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1144461572, true, new AdvancedSectionKt$AdvancedSection$7$4(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                Unit unit12 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-2014434202);
            if (AdvancedSection$lambda$41(mutableState3)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$52$lambda$51(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8444getLambda$57666833$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8442getLambda$418126544$app_release(), ComposableLambdaKt.rememberComposableLambda(-778586255, true, new AnonymousClass9(function6, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1139045966, true, new AnonymousClass10(mutableState3), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (AdvancedSection$lambda$35(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState;
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$54$lambda$53(mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    mutableState5 = mutableState;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8443getLambda$465690448$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8446getLambda$826150159$app_release(), ComposableLambdaKt.rememberComposableLambda(-1186609870, true, new AnonymousClass12(onReset, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1547069581, true, new AnonymousClass13(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function6;
            function9 = function4;
            function10 = function7;
            sandboxUsage3 = sandboxUsage2;
        } else {
            if (i12 != 0) {
                sandboxUsage2 = null;
            } else {
                sandboxUsage2 = sandboxUsage;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AdvancedSectionKt.AdvancedSection$lambda$28$lambda$27((WorkspaceUsage) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue11;
            } else {
                function4 = function3;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AdvancedSectionKt.AdvancedSection$lambda$30$lambda$29((WorkspaceUsage) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue10;
            } else {
                function5 = function2;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function0) objRememberedValue9;
            } else {
                function6 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1217737356, i3, -1, "com.wangzan101.mika.settings.ui.AdvancedSection (AdvancedSection.kt:173)");
            }
            if (status instanceof SandboxStatus.Unsupported) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final SandboxUsage sandboxUsage10 = sandboxUsage2;
                    final Function1 function11111 = function4;
                    final Function1 function11112 = function5;
                    final Function0 function11113 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AdvancedSectionKt.AdvancedSection$lambda$33(status, z, z2, onNetworkChange, onReset, sandboxUsage10, function11111, function11112, function11113, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                i10 = 2;
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                i10 = 2;
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i10, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            i11 = i3;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1764421895, true, new AnonymousClass5(z, z2, status, onNetworkChange, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            composerStartRestartGroup.startReplaceGroup(-2014452992);
            if (sandboxUsage2 == null) {
                mutableState4 = mutableState2;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState2;
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$44$lambda$43(mutableState4, (WorkspaceUsage) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState4 = mutableState2;
                }
                Function1 function11114 = (Function1) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$47$lambda$46$lambda$45(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                UsageGroup(sandboxUsage2, function4, function11114, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11 >> 15) & 112) | 3456);
                Unit unit13 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            workspaceUsageAdvancedSection$lambda$38 = AdvancedSection$lambda$38(mutableState4);
            composerStartRestartGroup.startReplaceGroup(-2014448685);
            if (workspaceUsageAdvancedSection$lambda$38 == null) {
                function7 = function5;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$50$lambda$49$lambda$48(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function5;
                DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1175357087$app_release(), ComposableLambdaKt.rememberComposableLambda(1833739966, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1833739966, i13, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:195)");
                        }
                        TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.clearBody(workspaceUsageAdvancedSection$lambda$38), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1802844451, true, new AdvancedSectionKt$AdvancedSection$7$3(function7, workspaceUsageAdvancedSection$lambda$38, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1144461572, true, new AdvancedSectionKt$AdvancedSection$7$4(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                Unit unit14 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-2014434202);
            if (AdvancedSection$lambda$41(mutableState3)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$52$lambda$51(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8444getLambda$57666833$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8442getLambda$418126544$app_release(), ComposableLambdaKt.rememberComposableLambda(-778586255, true, new AnonymousClass9(function6, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1139045966, true, new AnonymousClass10(mutableState3), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (AdvancedSection$lambda$35(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState;
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AdvancedSection$lambda$54$lambda$53(mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    mutableState5 = mutableState;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8443getLambda$465690448$app_release(), ComposableSingletons$AdvancedSectionKt.INSTANCE.m8446getLambda$826150159$app_release(), ComposableLambdaKt.rememberComposableLambda(-1186609870, true, new AnonymousClass12(onReset, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1547069581, true, new AnonymousClass13(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function6;
            function9 = function4;
            function10 = function7;
            sandboxUsage3 = sandboxUsage2;
        }
        scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Function1 function11115 = function10;
            final Function0 function11116 = function8;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdvancedSectionKt.AdvancedSection$lambda$55(status, z, z2, onNetworkChange, onReset, sandboxUsage3, function9, function11115, function11116, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean AdvancedSection$lambda$35(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AdvancedSection$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final WorkspaceUsage AdvancedSection$lambda$38(MutableState<WorkspaceUsage> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AdvancedSection$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AdvancedSection$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$5, reason: invalid class name */
    /* JADX INFO: compiled from: AdvancedSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirming$delegate;
        final /* synthetic */ boolean $isolationIssue;
        final /* synthetic */ boolean $networkAllowed;
        final /* synthetic */ Function1<Boolean, Unit> $onNetworkChange;
        final /* synthetic */ SandboxStatus $status;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(boolean z, boolean z2, SandboxStatus sandboxStatus, Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState) {
            this.$networkAllowed = z;
            this.$isolationIssue = z2;
            this.$status = sandboxStatus;
            this.$onNetworkChange = function1;
            this.$confirming$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Composer composer2;
            long ink3;
            Function0 function0;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1764421895, i, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous> (AdvancedSection.kt:180)");
            }
            ImageVector link = MikaIcons.INSTANCE.getLink();
            String network_title = SandboxCopy.INSTANCE.getNETWORK_TITLE();
            final boolean z = this.$networkAllowed;
            final Function1<Boolean, Unit> function1 = this.$onNetworkChange;
            RowsKt.m9161ListRowkE2Emc(link, network_title, null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(2055709480, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt.AdvancedSection.5.1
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
                        ComposerKt.traceEventStart(2055709480, i2, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:181)");
                    }
                    ControlsKt.MikaSwitch(z, function1, TestTagKt.testTag(Modifier.INSTANCE, "sandbox-network"), false, composer3, 384, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 3078, 3072, 8180);
            String network_explain = SandboxCopy.INSTANCE.getNETWORK_EXPLAIN();
            if (this.$networkAllowed) {
                composer2 = composer;
                composer2.startReplaceGroup(-902632533);
                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getWarn();
            } else {
                composer2 = composer;
                composer2.startReplaceGroup(-902631669);
                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
            }
            composer.endReplaceGroup();
            AdvancedSectionKt.m8416NoteRPmYEkk(network_explain, ink3, composer2, 0);
            composer2.startReplaceGroup(-902631144);
            if (this.$isolationIssue) {
                AdvancedSectionKt.m8416NoteRPmYEkk(SandboxCopy.INSTANCE.getISOLATION_UNAVAILABLE(), MikaTheme.INSTANCE.getColors(composer2, 6).getBad(), composer2, 0);
            }
            composer.endReplaceGroup();
            ImageVector close = MikaIcons.INSTANCE.getClose();
            String strTr = UiTextKt.tr(R.string.sandbox_reset, new Object[0]);
            String strResetSubtitle = SandboxCopy.INSTANCE.resetSubtitle(this.$status);
            long bad = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
            TileTone tileTone = TileTone.Bad;
            composer2.startReplaceGroup(-902622960);
            if (this.$status instanceof SandboxStatus.Installing) {
                function0 = null;
            } else {
                composer2.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$confirming$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdvancedSectionKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                function0 = (Function0) objRememberedValue;
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(close, strTr, strResetSubtitle, false, bad, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 196614, 0, 15816);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            AdvancedSectionKt.AdvancedSection$lambda$36(mutableState, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$47$lambda$44$lambda$43(MutableState mutableState, WorkspaceUsage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$47$lambda$46$lambda$45(MutableState mutableState) {
        AdvancedSection$lambda$42(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$50$lambda$49$lambda$48(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$52$lambda$51(MutableState mutableState) {
        AdvancedSection$lambda$42(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$9, reason: invalid class name */
    /* JADX INFO: compiled from: AdvancedSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $clearingAll$delegate;
        final /* synthetic */ Function0<Unit> $onClearAll;

        AnonymousClass9(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onClearAll = function0;
            this.$clearingAll$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
            AdvancedSectionKt.AdvancedSection$lambda$42(mutableState, false);
            function0.invoke();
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
                ComposerKt.traceEventStart(-778586255, i, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous> (AdvancedSection.kt:205)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onClearAll);
            final Function0<Unit> function0 = this.$onClearAll;
            final MutableState<Boolean> mutableState = this.$clearingAll$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AnonymousClass9.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8445getLambda$765938642$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$10, reason: invalid class name */
    /* JADX INFO: compiled from: AdvancedSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $clearingAll$delegate;

        AnonymousClass10(MutableState<Boolean> mutableState) {
            this.$clearingAll$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            AdvancedSectionKt.AdvancedSection$lambda$42(mutableState, false);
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
                ComposerKt.traceEventStart(-1139045966, i, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous> (AdvancedSection.kt:206)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$clearingAll$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$10$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AnonymousClass10.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8438getLambda$1126398353$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvancedSection$lambda$54$lambda$53(MutableState mutableState) {
        AdvancedSection$lambda$36(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$12, reason: invalid class name */
    /* JADX INFO: compiled from: AdvancedSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirming$delegate;
        final /* synthetic */ Function0<Unit> $onReset;

        AnonymousClass12(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onReset = function0;
            this.$confirming$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
            AdvancedSectionKt.AdvancedSection$lambda$36(mutableState, false);
            function0.invoke();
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
                ComposerKt.traceEventStart(-1186609870, i, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous> (AdvancedSection.kt:215)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onReset);
            final Function0<Unit> function0 = this.$onReset;
            final MutableState<Boolean> mutableState = this.$confirming$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$12$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AnonymousClass12.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8439getLambda$1173962257$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$13, reason: invalid class name */
    /* JADX INFO: compiled from: AdvancedSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirming$delegate;

        AnonymousClass13(MutableState<Boolean> mutableState) {
            this.$confirming$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            AdvancedSectionKt.AdvancedSection$lambda$36(mutableState, false);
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
                ComposerKt.traceEventStart(-1547069581, i, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous> (AdvancedSection.kt:216)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirming$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$13$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt.AnonymousClass13.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.m8440getLambda$1534421968$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Note-RPmYEkk, reason: not valid java name */
    public static final void m8416NoteRPmYEkk(final String str, final long j, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1954228839);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1954228839, i3, -1, "com.wangzan101.mika.settings.ui.Note (AdvancedSection.kt:222)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(60), 0.0f, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10), 2, null), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, (i3 & 14) | 48 | ((i3 << 3) & 896), 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdvancedSectionKt.Note_RPmYEkk$lambda$56(str, j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void UsageGroup(final SandboxUsage sandboxUsage, final Function1<? super WorkspaceUsage, Unit> function1, final Function1<? super WorkspaceUsage, Unit> function2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(56914669);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(sandboxUsage) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(56914669, i2, -1, "com.wangzan101.mika.settings.ui.UsageGroup (AdvancedSection.kt:236)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            RowsKt.GroupLabel(SandboxCopy.INSTANCE.getUSAGE_TITLE(), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1698467002, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt.UsageGroup.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer3, int i4) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1698467002, i4, -1, "com.wangzan101.mika.settings.ui.UsageGroup.<anonymous> (AdvancedSection.kt:240)");
                    }
                    int i5 = 0;
                    for (Object obj : SandboxCopy.INSTANCE.usageRows(sandboxUsage)) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair = (Pair) obj;
                        String str = (String) pair.component1();
                        final long jLongValue = ((Number) pair.component2()).longValue();
                        RowsKt.m9161ListRowkE2Emc(null, str, null, i5 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1712711798, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$UsageGroup$1$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i7) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i7 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1712711798, i7, -1, "com.wangzan101.mika.settings.ui.UsageGroup.<anonymous>.<anonymous>.<anonymous> (AdvancedSection.kt:241)");
                                }
                                RowsKt.RowValue(SandboxCopy.INSTANCE.size(jLongValue), null, composer4, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 6, 3072, 8180);
                        i5 = i6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            composerStartRestartGroup.startReplaceGroup(-1139562838);
            if (sandboxUsage.getWorkspaces().isEmpty()) {
                i3 = 1;
            } else {
                i3 = 1;
                SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(218419455, true, new AnonymousClass2(sandboxUsage, colors, function0, function2, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 54, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            float f = 16;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(SandboxCopy.INSTANCE.getUSAGE_NOTE(), PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(f), 0.0f, 8, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdvancedSectionKt.UsageGroup$lambda$57(sandboxUsage, function1, function2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AdvancedSectionKt$UsageGroup$2, reason: invalid class name */
    /* JADX INFO: compiled from: AdvancedSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ Function1<WorkspaceUsage, Unit> $onClear;
        final /* synthetic */ Function0<Unit> $onClearAll;
        final /* synthetic */ Function1<WorkspaceUsage, Unit> $onOpenTerminal;
        final /* synthetic */ SandboxUsage $u;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(SandboxUsage sandboxUsage, MikaColors mikaColors, Function0<Unit> function0, Function1<? super WorkspaceUsage, Unit> function1, Function1<? super WorkspaceUsage, Unit> function2) {
            this.$u = sandboxUsage;
            this.$c = mikaColors;
            this.$onClearAll = function0;
            this.$onClear = function1;
            this.$onOpenTerminal = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, WorkspaceUsage workspaceUsage) {
            function1.invoke(workspaceUsage);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(218419455, i, -1, "com.wangzan101.mika.settings.ui.UsageGroup.<anonymous> (AdvancedSection.kt:246)");
            }
            composer2.startReplaceGroup(-552299486);
            List<WorkspaceUsage> workspaces = this.$u.getWorkspaces();
            final Function1<WorkspaceUsage, Unit> function1 = this.$onClear;
            Function1<WorkspaceUsage, Unit> function2 = this.$onOpenTerminal;
            MikaColors mikaColors = this.$c;
            int i2 = 0;
            int i3 = 0;
            for (Object obj : workspaces) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final WorkspaceUsage workspaceUsage = (WorkspaceUsage) obj;
                String strWorkspaceTitle = SandboxCopy.INSTANCE.workspaceTitle(workspaceUsage);
                Function0 function0 = null;
                String strTr = workspaceUsage.getBusy() ? UiTextKt.tr(R.string.sandbox_usage_busy, new Object[i2]) : null;
                int i5 = i3 == 0 ? 1 : i2;
                composer2.startReplaceGroup(-552293691);
                if (!workspaceUsage.getBusy()) {
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged = composer2.changed(function1) | composer2.changed(workspaceUsage);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$UsageGroup$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSectionKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, workspaceUsage);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    function0 = (Function0) objRememberedValue;
                    composer.endReplaceGroup();
                }
                Function0 function3 = function0;
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strWorkspaceTitle, strTr, i5, 0L, null, null, null, 0L, function3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(230920841, true, new AdvancedSectionKt$UsageGroup$2$1$2(workspaceUsage, function2, mikaColors), composer2, 54), composer, 6, 3072, 7664);
                composer2 = composer;
                i3 = i4;
                function1 = function1;
                i2 = i2;
                mikaColors = mikaColors;
                function2 = function2;
            }
            composer.endReplaceGroup();
            List<WorkspaceUsage> workspaces2 = this.$u.getWorkspaces();
            if (!(workspaces2 instanceof Collection) || !workspaces2.isEmpty()) {
                Iterator<T> it = workspaces2.iterator();
                while (it.hasNext()) {
                    if (!((WorkspaceUsage) it.next()).getBusy()) {
                        RowsKt.m9161ListRowkE2Emc(null, SandboxCopy.INSTANCE.getCLEAR_ALL(), null, false, this.$c.getBad(), null, null, null, 0L, this.$onClearAll, null, 0, null, null, composer, 6, 0, 15852);
                        break;
                    }
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final SandboxStatus AdvancedSettings$lambda$1(State<? extends SandboxStatus> state) {
        return state.getValue();
    }
}
