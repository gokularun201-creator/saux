package com.wangzan101.mika.ui.terminal;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.terminal.TerminalHub;
import com.wangzan101.mika.terminal.TerminalSession;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0001¢\u0006\u0002\u0010\u000b\u001a\u007f\u0010\f\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010 \u001a#\u0010!\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\"\u001a7\u0010#\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010&\u001a\u008b\u0001\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u00101\u001a-\u00102\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00052\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u00104\u001a\u00020\u0011H\u0003¢\u0006\u0002\u00105\u001a\u001f\u00106\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u00107\u001a\u0010\u00108\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\"\u0010\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;\"\u0010\u0010<\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;\"\u0010\u0010=\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;¨\u0006>²\u0006\n\u0010?\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\f\u0010\r\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u0084\u0002²\u0006\n\u0010@\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"TerminalRoute", "", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", TerminalActivity.EXTRA_CONVERSATION, "", TerminalActivity.EXTRA_WORKSPACE, "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", TerminalActivity.EXTRA_TITLE, "onDone", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/MikaApp;Ljava/lang/String;Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TerminalScreen", "session", "Lcom/wangzan101/mika/terminal/TerminalSession;", "conversationTitle", "network", "", "taskRunning", "opening", "error", "Lcom/wangzan101/mika/core/workspace/SandboxError;", "phase", "Lcom/wangzan101/mika/terminal/TerminalSession$Phase;", "exitCode", "", "onRetry", "onClose", "onBack", "(Lcom/wangzan101/mika/terminal/TerminalSession;Ljava/lang/String;ZZZLcom/wangzan101/mika/core/workspace/SandboxError;Lcom/wangzan101/mika/terminal/TerminalSession$Phase;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Message", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ErrorBox", "(Lcom/wangzan101/mika/core/workspace/SandboxError;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ResultBanner", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/wangzan101/mika/terminal/TerminalSession$Phase;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ExtraKeys", "onEsc", "onTab", "onCtrlC", "onLeft", "onRight", "onUp", "onDown", "onKeyboard", "onStop", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Key", "onClick", "bad", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "resultText", "(Lcom/wangzan101/mika/terminal/TerminalSession$Phase;Ljava/lang/Integer;)Ljava/lang/String;", "errorText", "ConsoleBg", "Landroidx/compose/ui/graphics/Color;", "J", "ConsoleFg", "ConsoleDim", "app_release", "attempt", "confirmClose"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TerminalScreenKt {
    private static final long ConsoleBg = ColorKt.Color(4279243280L);
    private static final long ConsoleFg = ColorKt.Color(4293454047L);
    private static final long ConsoleDim = ColorKt.Color(4287270790L);

    /* JADX INFO: compiled from: TerminalScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TerminalSession.Phase.values().length];
            try {
                iArr[TerminalSession.Phase.Revoked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TerminalSession.Phase.Exited.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBox$lambda$42(SandboxError sandboxError, Function0 function0, int i, Composer composer, int i2) {
        ErrorBox(sandboxError, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtraKeys$lambda$46(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, int i, Composer composer, int i2) {
        ExtraKeys(function0, function1, function2, function3, function4, function5, function6, function7, function8, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Key$lambda$47(String str, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        Key(str, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Message$lambda$40(String str, int i, Composer composer, int i2) {
        Message(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResultBanner$lambda$44(TerminalSession.Phase phase, Integer num, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ResultBanner(phase, num, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalRoute$lambda$24(MikaApp mikaApp, String str, WorkspaceKey workspaceKey, String str2, Function0 function0, int i, Composer composer, int i2) {
        TerminalRoute(mikaApp, str, workspaceKey, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$38(TerminalSession terminalSession, String str, boolean z, boolean z2, boolean z3, SandboxError sandboxError, TerminalSession.Phase phase, Integer num, Function0 function0, Function0 function1, Function0 function2, int i, int i2, Composer composer, int i3) {
        TerminalScreen(terminalSession, str, z, z2, z3, sandboxError, phase, num, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x010f  */
    public static final void TerminalRoute(final MikaApp app, final String str, final WorkspaceKey workspaceKey, final String str2, final Function0<Unit> onDone, Composer composer, final int i) {
        int i2;
        WorkspaceKey workspaceKeyResolveFor;
        int i3;
        MutableStateFlow phase;
        MutableStateFlow exitCode;
        boolean z;
        Composer composer2;
        TerminalSession terminalSessionSession;
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Composer composerStartRestartGroup = composer.startRestartGroup(-218765811);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(app) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(workspaceKey) : composerStartRestartGroup.changedInstance(workspaceKey) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDone) ? 16384 : 8192;
        }
        int i4 = i2;
        if ((i4 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-218765811, i4, -1, "com.wangzan101.mika.ui.terminal.TerminalRoute (TerminalScreen.kt:62)");
            }
            if (workspaceKey == null) {
                WorkspaceResolver.Companion companion = WorkspaceResolver.INSTANCE;
                MikaApp mikaApp = app;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                workspaceKeyResolveFor = companion.resolveFor(mikaApp, str);
            } else {
                workspaceKeyResolveFor = workspaceKey;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (workspaceKey != null) {
                    terminalSessionSession = app.getTerminals().sessionForWorkspace(workspaceKey);
                } else {
                    TerminalHub terminals = app.getTerminals();
                    if (str == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    terminalSessionSession = terminals.session(str);
                }
                if (terminalSessionSession == null) {
                    terminalSessionSession = null;
                } else {
                    if (!(terminalSessionSession.getPhase().getValue() == TerminalSession.Phase.Running)) {
                        terminalSessionSession = null;
                    }
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(terminalSessionSession, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(TerminalRoute$lambda$5(mutableState) == null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(TerminalRoute$lambda$1(mutableIntState));
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i5 = i4 & 896;
            int i6 = i4 & 112;
            boolean zChangedInstance = (i5 == 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance(workspaceKey))) | composerStartRestartGroup.changedInstance(app) | ((i4 & 7168) == 2048) | (i6 == 32);
            TerminalScreenKt$TerminalRoute$1$1 terminalScreenKt$TerminalRoute$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || terminalScreenKt$TerminalRoute$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                i3 = 256;
                terminalScreenKt$TerminalRoute$1$1RememberedValue = new TerminalScreenKt$TerminalRoute$1$1(workspaceKey, app, str2, str, mutableState, mutableState2, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(terminalScreenKt$TerminalRoute$1$1RememberedValue);
            } else {
                i3 = 256;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(str, workspaceKey, numValueOf, (Function2) terminalScreenKt$TerminalRoute$1$1RememberedValue, composerStartRestartGroup, (i4 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = StateFlowKt.MutableStateFlow(TerminalSession.Phase.Closed);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableStateFlow mutableStateFlow = (MutableStateFlow) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = StateFlowKt.MutableStateFlow(r8);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableStateFlow mutableStateFlow2 = (MutableStateFlow) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            TerminalSession terminalSessionTerminalRoute$lambda$5 = TerminalRoute$lambda$5(mutableState);
            if (terminalSessionTerminalRoute$lambda$5 == null || (phase = terminalSessionTerminalRoute$lambda$5.getPhase()) == null) {
                phase = mutableStateFlow;
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(phase, null, composerStartRestartGroup, 0, 1);
            TerminalSession terminalSessionTerminalRoute$lambda$6 = TerminalRoute$lambda$5(mutableState);
            if (terminalSessionTerminalRoute$lambda$6 == null || (exitCode = terminalSessionTerminalRoute$lambda$6.getExitCode()) == null) {
                exitCode = mutableStateFlow2;
            }
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(exitCode, null, composerStartRestartGroup, 0, 1);
            TerminalSession terminalSessionTerminalRoute$lambda$7 = TerminalRoute$lambda$5(mutableState);
            boolean network = terminalSessionTerminalRoute$lambda$7 != null ? terminalSessionTerminalRoute$lambda$7.getNetwork() : app.getSandboxState().getNetworkAllowed();
            Iterable iterable = (Iterable) SnapshotStateKt.collectAsState(app.getTaskState().getActiveConversations(), null, composerStartRestartGroup, 0, 1).getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    WorkspaceKey workspaceKey2 = workspaceKeyResolveFor;
                    if (Intrinsics.areEqual(WorkspaceResolver.INSTANCE.resolveFor(app, (String) it.next()), workspaceKey2)) {
                        z = true;
                        break;
                    }
                    workspaceKeyResolveFor = workspaceKey2;
                }
            } else {
                z = false;
                break;
            }
            TerminalSession terminalSessionTerminalRoute$lambda$8 = TerminalRoute$lambda$5(mutableState);
            boolean zTerminalRoute$lambda$8 = TerminalRoute$lambda$8(mutableState2);
            SandboxError sandboxErrorTerminalRoute$lambda$11 = TerminalRoute$lambda$11(mutableState3);
            TerminalSession.Phase phaseTerminalRoute$lambda$16 = TerminalRoute$lambda$16(stateCollectAsState);
            Integer numTerminalRoute$lambda$17 = TerminalRoute$lambda$17(stateCollectAsState2);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance2 = (i5 == i3 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance(workspaceKey))) | composerStartRestartGroup.changedInstance(app) | (i6 == 32);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalRoute$lambda$21$lambda$20(mutableState, workspaceKey, app, str, mutableIntState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue7 = function0;
            }
            Function0 function1 = (Function0) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(app) | (i5 == 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance(workspaceKey))) | (i6 == 32) | ((57344 & i4) == 16384);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalRoute$lambda$23$lambda$22(workspaceKey, app, str, onDone);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            TerminalScreen(terminalSessionTerminalRoute$lambda$8, str2, network, z, zTerminalRoute$lambda$8, sandboxErrorTerminalRoute$lambda$11, phaseTerminalRoute$lambda$16, numTerminalRoute$lambda$17, function1, (Function0) objRememberedValue8, onDone, composer2, (i4 >> 6) & 112, (i4 >> 12) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.TerminalRoute$lambda$24(app, str, workspaceKey, str2, onDone, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int TerminalRoute$lambda$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TerminalSession TerminalRoute$lambda$5(MutableState<TerminalSession> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TerminalRoute$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TerminalRoute$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final SandboxError TerminalRoute$lambda$11(MutableState<SandboxError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalRoute$lambda$21$lambda$20(MutableState mutableState, WorkspaceKey workspaceKey, MikaApp mikaApp, String str, MutableIntState mutableIntState) {
        if (TerminalRoute$lambda$5(mutableState) != null) {
            if (workspaceKey != null) {
                mikaApp.getTerminals().closeWorkspace(workspaceKey);
            } else {
                TerminalHub terminals = mikaApp.getTerminals();
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                terminals.close(str);
            }
        }
        mutableState.setValue(null);
        mutableIntState.setIntValue(TerminalRoute$lambda$1(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalRoute$lambda$23$lambda$22(WorkspaceKey workspaceKey, MikaApp mikaApp, String str, Function0 function0) {
        if (workspaceKey != null) {
            mikaApp.getTerminals().closeWorkspace(workspaceKey);
        } else {
            TerminalHub terminals = mikaApp.getTerminals();
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            terminals.close(str);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void TerminalScreen(final TerminalSession terminalSession, final String str, final boolean z, final boolean z2, final boolean z3, final SandboxError sandboxError, final TerminalSession.Phase phase, final Integer num, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        final MutableState mutableState;
        Composer composerStartRestartGroup = composer.startRestartGroup(-842584387);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(terminalSession) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(sandboxError) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(phase.ordinal()) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(num) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 67108864 : 33554432;
        }
        if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 306783379) != 306783378 || (i4 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-842584387, i3, i4, "com.wangzan101.mika.ui.terminal.TerminalScreen (TerminalScreen.kt:137)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            final boolean z4 = phase != TerminalSession.Phase.Running;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(terminalSession);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = terminalSession != null ? TerminalWebViewKt.createTerminalWebView(context, terminalSession) : null;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final TerminalWebViewHandle terminalWebViewHandle = (TerminalWebViewHandle) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(terminalWebViewHandle);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$32$lambda$31(terminalWebViewHandle, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(terminalWebViewHandle, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue3, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged2 = ((i4 & 14) == 4) | composerStartRestartGroup.changed(z4);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$34$lambda$33(z4, function2, mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 1);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(z4, function2, str, z2, colors, z3, sandboxError, terminalSession, terminalWebViewHandle, mutableState2, z, function0, phase, num);
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(1015268219, true, anonymousClass3, composer2, 54), composer2, 48, 1);
            if (TerminalScreen$lambda$26(mutableState2)) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState2;
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$37$lambda$36(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                } else {
                    mutableState = mutableState2;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableSingletons$TerminalScreenKt.INSTANCE.getLambda$1902495353$app_release(), ComposableSingletons$TerminalScreenKt.INSTANCE.getLambda$865484952$app_release(), ComposableLambdaKt.rememberComposableLambda(-171525449, true, new AnonymousClass5(function1, mutableState, colors), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1208535850, true, new AnonymousClass6(mutableState), composer2, 54), null, composer2, 224646, 66);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.TerminalScreen$lambda$38(terminalSession, str, z, z2, z3, sandboxError, phase, num, function0, function1, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TerminalScreen$lambda$26(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TerminalScreen$lambda$27(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$34$lambda$33(boolean z, Function0 function0, MutableState mutableState) {
        if (z) {
            function0.invoke();
        } else {
            TerminalScreen$lambda$27(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TerminalScreen$send(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle, byte[] bArr) {
        if (terminalSession == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            terminalSession.writeBytes(bArr);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (terminalWebViewHandle != null) {
            terminalWebViewHandle.focus();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<Boolean> $confirmClose$delegate;
        final /* synthetic */ String $conversationTitle;
        final /* synthetic */ SandboxError $error;
        final /* synthetic */ Integer $exitCode;
        final /* synthetic */ boolean $finished;
        final /* synthetic */ TerminalWebViewHandle $handle;
        final /* synthetic */ boolean $network;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function0<Unit> $onRetry;
        final /* synthetic */ boolean $opening;
        final /* synthetic */ TerminalSession.Phase $phase;
        final /* synthetic */ TerminalSession $session;
        final /* synthetic */ boolean $taskRunning;

        AnonymousClass3(boolean z, Function0<Unit> function0, String str, boolean z2, MikaColors mikaColors, boolean z3, SandboxError sandboxError, TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle, MutableState<Boolean> mutableState, boolean z4, Function0<Unit> function1, TerminalSession.Phase phase, Integer num) {
            this.$finished = z;
            this.$onBack = function0;
            this.$conversationTitle = str;
            this.$taskRunning = z2;
            this.$c = mikaColors;
            this.$opening = z3;
            this.$error = sandboxError;
            this.$session = terminalSession;
            this.$handle = terminalWebViewHandle;
            this.$confirmClose$delegate = mutableState;
            this.$network = z4;
            this.$onRetry = function1;
            this.$phase = phase;
            this.$exitCode = num;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$1$lambda$0(boolean z, Function0 function0, MutableState mutableState) {
            if (!z) {
                TerminalScreenKt.TerminalScreen$lambda$27(mutableState, true);
            } else {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WebView invoke$lambda$23$lambda$4$lambda$3$lambda$2(TerminalWebViewHandle terminalWebViewHandle, Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return terminalWebViewHandle.getView();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$6$lambda$5(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle) {
            TerminalScreenKt.TerminalScreen$send(terminalSession, terminalWebViewHandle, new byte[]{27});
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$8$lambda$7(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle) {
            TerminalScreenKt.TerminalScreen$send(terminalSession, terminalWebViewHandle, new byte[]{9});
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$10$lambda$9(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle) {
            TerminalScreenKt.TerminalScreen$send(terminalSession, terminalWebViewHandle, new byte[]{3});
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$12$lambda$11(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle) {
            TerminalScreenKt.TerminalScreen$send(terminalSession, terminalWebViewHandle, new byte[]{27, 91, 68});
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$14$lambda$13(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle) {
            TerminalScreenKt.TerminalScreen$send(terminalSession, terminalWebViewHandle, new byte[]{27, 91, 67});
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$16$lambda$15(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle) {
            TerminalScreenKt.TerminalScreen$send(terminalSession, terminalWebViewHandle, new byte[]{27, 91, 65});
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$18$lambda$17(TerminalSession terminalSession, TerminalWebViewHandle terminalWebViewHandle) {
            TerminalScreenKt.TerminalScreen$send(terminalSession, terminalWebViewHandle, new byte[]{27, 91, 66});
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$20$lambda$19(TerminalWebViewHandle terminalWebViewHandle) {
            if (terminalWebViewHandle != null) {
                terminalWebViewHandle.focus();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$22$lambda$21(MutableState mutableState) {
            TerminalScreenKt.TerminalScreen$lambda$27(mutableState, true);
            return Unit.INSTANCE;
        }

        public final void invoke(BoxScope PageBackground, Composer composer, int i) {
            SandboxError sandboxError;
            final TerminalSession terminalSession;
            final TerminalWebViewHandle terminalWebViewHandle;
            Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1015268219, i, -1, "com.wangzan101.mika.ui.terminal.TerminalScreen.<anonymous> (TerminalScreen.kt:162)");
            }
            Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
            final boolean z = this.$finished;
            final Function0<Unit> function0 = this.$onBack;
            String str = this.$conversationTitle;
            boolean z2 = this.$taskRunning;
            MikaColors mikaColors = this.$c;
            boolean z3 = this.$opening;
            SandboxError sandboxError2 = this.$error;
            TerminalSession terminalSession2 = this.$session;
            TerminalWebViewHandle terminalWebViewHandle2 = this.$handle;
            final MutableState<Boolean> mutableState = this.$confirmClose$delegate;
            boolean z4 = this.$network;
            Function0<Unit> function1 = this.$onRetry;
            TerminalSession.Phase phase = this.$phase;
            Integer num = this.$exitCode;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierImePadding);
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
            String strTr = UiTextKt.tr(R.string.terminal_title, new Object[0]);
            ImageVector back = MikaIcons.INSTANCE.getBack();
            String strStringResource = StringResources_androidKt.stringResource(R.string.back, composer, 0);
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(z) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$1$lambda$0(z, function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.m9138TopBar6oU6zVQ(strTr, back, (Function0) objRememberedValue, strStringResource, false, ComposableLambdaKt.rememberComposableLambda(1252830633, true, new TerminalScreenKt$TerminalScreen$3$1$2(z4, mikaColors, terminalWebViewHandle2, z, function0, mutableState), composer, 54), str, 0L, 0L, null, composer, 196656, 912);
            composer.startReplaceGroup(1419382657);
            if (z2) {
                TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_task_running, new Object[0]), PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m3841copywmQWz5c$default(mikaColors.getWarn(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), mikaColors.getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65528);
            }
            composer.endReplaceGroup();
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), TerminalScreenKt.ConsoleBg, null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM238backgroundbw27NRU$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (z3) {
                composer.startReplaceGroup(902632287);
                TerminalScreenKt.Message(UiTextKt.tr(R.string.terminal_preparing, new Object[0]), composer, 0);
                composer.endReplaceGroup();
                terminalWebViewHandle = terminalWebViewHandle2;
                terminalSession = terminalSession2;
                sandboxError = sandboxError2;
            } else {
                sandboxError = sandboxError2;
                if (sandboxError != null) {
                    composer.startReplaceGroup(902634767);
                    TerminalScreenKt.ErrorBox(sandboxError, function1, composer, 0);
                    composer.endReplaceGroup();
                    terminalWebViewHandle = terminalWebViewHandle2;
                    terminalSession = terminalSession2;
                } else {
                    terminalSession = terminalSession2;
                    if (terminalSession == null) {
                        composer.startReplaceGroup(902636833);
                        TerminalScreenKt.Message(UiTextKt.tr(R.string.terminal_unavailable, new Object[0]), composer, 0);
                        composer.endReplaceGroup();
                        terminalWebViewHandle = terminalWebViewHandle2;
                    } else {
                        composer.startReplaceGroup(-2082941579);
                        terminalWebViewHandle = terminalWebViewHandle2;
                        if (terminalWebViewHandle != null) {
                            composer.startReplaceGroup(-2082874712);
                            composer.startMovableGroup(902642722, terminalWebViewHandle);
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance = composer.changedInstance(terminalWebViewHandle);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$4$lambda$3$lambda$2(terminalWebViewHandle, (Context) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            AndroidView_androidKt.AndroidView((Function1) objRememberedValue2, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, composer, 48, 4);
                            composer.endMovableGroup();
                            composer.endReplaceGroup();
                        } else {
                            composer.startReplaceGroup(-2082678327);
                            TerminalScreenKt.Message(UiTextKt.tr(R.string.terminal_unavailable, new Object[0]), composer, 0);
                            composer.endReplaceGroup();
                        }
                        if (z) {
                            TerminalScreenKt.ResultBanner(phase, num, function1, WindowInsetsPadding_androidKt.navigationBarsPadding(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter())), composer, 0, 0);
                        }
                        composer.endReplaceGroup();
                    }
                }
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(1419425372);
            if (!z3 && sandboxError == null && terminalSession != null && !z) {
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = composer.changedInstance(terminalSession) | composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$6$lambda$5(terminalSession, terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function2 = (Function0) objRememberedValue3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance3 = composer.changedInstance(terminalSession) | composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$8$lambda$7(terminalSession, terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function0 function3 = (Function0) objRememberedValue4;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance4 = composer.changedInstance(terminalSession) | composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$10$lambda$9(terminalSession, terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                Function0 function4 = (Function0) objRememberedValue5;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance5 = composer.changedInstance(terminalSession) | composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$12$lambda$11(terminalSession, terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                Function0 function5 = (Function0) objRememberedValue6;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance6 = composer.changedInstance(terminalSession) | composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue7 = composer.rememberedValue();
                if (zChangedInstance6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$14$lambda$13(terminalSession, terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                Function0 function6 = (Function0) objRememberedValue7;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance7 = composer.changedInstance(terminalSession) | composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue8 = composer.rememberedValue();
                if (zChangedInstance7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$16$lambda$15(terminalSession, terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue8);
                }
                Function0 function7 = (Function0) objRememberedValue8;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance8 = composer.changedInstance(terminalSession) | composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue9 = composer.rememberedValue();
                if (zChangedInstance8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$18$lambda$17(terminalSession, terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue9);
                }
                Function0 function8 = (Function0) objRememberedValue9;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance9 = composer.changedInstance(terminalWebViewHandle);
                Object objRememberedValue10 = composer.rememberedValue();
                if (zChangedInstance9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$20$lambda$19(terminalWebViewHandle);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue10);
                }
                Function0 function9 = (Function0) objRememberedValue10;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                Object objRememberedValue11 = composer.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.AnonymousClass3.invoke$lambda$23$lambda$22$lambda$21(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue11);
                }
                composer.endReplaceGroup();
                TerminalScreenKt.ExtraKeys(function2, function3, function4, function5, function6, function7, function8, function9, (Function0) objRememberedValue11, composer, 100663296);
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
    public static final Unit TerminalScreen$lambda$37$lambda$36(MutableState mutableState) {
        TerminalScreen$lambda$27(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<Boolean> $confirmClose$delegate;
        final /* synthetic */ Function0<Unit> $onClose;

        AnonymousClass5(Function0<Unit> function0, MutableState<Boolean> mutableState, MikaColors mikaColors) {
            this.$onClose = function0;
            this.$confirmClose$delegate = mutableState;
            this.$c = mikaColors;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
            TerminalScreenKt.TerminalScreen$lambda$27(mutableState, false);
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-171525449, i, -1, "com.wangzan101.mika.ui.terminal.TerminalScreen.<anonymous> (TerminalScreen.kt:242)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onClose);
            final Function0<Unit> function0 = this.$onClose;
            final MutableState<Boolean> mutableState = this.$confirmClose$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final MikaColors mikaColors = this.$c;
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1343608614, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt.TerminalScreen.5.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1343608614, i2, -1, "com.wangzan101.mika.ui.terminal.TerminalScreen.<anonymous>.<anonymous> (TerminalScreen.kt:242)");
                    }
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_close_confirm, new Object[0]), (Modifier) null, mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmClose$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$confirmClose$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            TerminalScreenKt.TerminalScreen$lambda$27(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1208535850, i, -1, "com.wangzan101.mika.ui.terminal.TerminalScreen.<anonymous> (TerminalScreen.kt:245)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmClose$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$TerminalScreenKt.INSTANCE.getLambda$1914348281$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Message(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1159088515);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1159088515, i2, -1, "com.wangzan101.mika.ui.terminal.Message (TerminalScreen.kt:252)");
            }
            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(24));
            Alignment topStart = Alignment.INSTANCE.getTopStart();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(topStart, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs);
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
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, ConsoleDim, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, (i2 & 14) | 384, 1572864, 65530);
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
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.Message$lambda$40(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ErrorBox(final SandboxError sandboxError, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-439912057);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(sandboxError) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-439912057, i2, -1, "com.wangzan101.mika.ui.terminal.ErrorBox (TerminalScreen.kt:259)");
            }
            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(24));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs);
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
            TextKt.m2375Text4IGK_g(errorText(sandboxError), (Modifier) null, ConsoleFg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 384, 1572864, 65530);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$TerminalScreenKt.INSTANCE.getLambda$1023095162$app_release(), composerStartRestartGroup, ((i2 >> 3) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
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
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.ErrorBox$lambda$42(sandboxError, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x015d  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:71:0x021a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0225  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void ResultBanner(final TerminalSession.Phase phase, final Integer num, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1009139309);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(phase.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(num) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                    if (i5 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1009139309, i3, -1, "com.wangzan101.mika.ui.terminal.ResultBanner (TerminalScreen.kt:268)");
                    }
                    final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Color.m3841copywmQWz5c$default(colors.getSurface(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    Modifier modifier5 = modifier3;
                    TextKt.m2375Text4IGK_g(resultText(phase, num), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-392171442, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$ResultBanner$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                            invoke(rowScope, composer2, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer2, int i7) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i7 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-392171442, i7, -1, "com.wangzan101.mika.ui.terminal.ResultBanner.<anonymous>.<anonymous> (TerminalScreen.kt:275)");
                            }
                            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier4 = modifier5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier4 = modifier2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TerminalScreenKt.ResultBanner$lambda$44(phase, num, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            modifier2 = modifier;
            if ((i3 & 1171) == 1170) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1009139309, i3, -1, "com.wangzan101.mika.ui.terminal.ResultBanner (TerminalScreen.kt:268)");
                }
                final MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Color.m3841copywmQWz5c$default(colors2.getSurface(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifier6 = modifier3;
                TextKt.m2375Text4IGK_g(resultText(phase, num), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors2.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-392171442, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$ResultBanner$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                        invoke(rowScope, composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-392171442, i7, -1, "com.wangzan101.mika.ui.terminal.ResultBanner.<anonymous>.<anonymous> (TerminalScreen.kt:275)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, colors2.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier6;
            } else {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1009139309, i3, -1, "com.wangzan101.mika.ui.terminal.ResultBanner (TerminalScreen.kt:268)");
                }
                final MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN6 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Color.m3841copywmQWz5c$default(colors3.getSurface(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifier7 = modifier3;
                TextKt.m2375Text4IGK_g(resultText(phase, num), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors3.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-392171442, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$ResultBanner$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                        invoke(rowScope, composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-392171442, i7, -1, "com.wangzan101.mika.ui.terminal.ResultBanner.<anonymous>.<anonymous> (TerminalScreen.kt:275)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, colors3.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TerminalScreenKt.ResultBanner$lambda$44(phase, num, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        i5 = i2 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                if (composerStartRestartGroup.changed(modifier2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) == 1170) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1009139309, i3, -1, "com.wangzan101.mika.ui.terminal.ResultBanner (TerminalScreen.kt:268)");
                }
                final MikaColors colors4 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN7 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Color.m3841copywmQWz5c$default(colors4.getSurface(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifier8 = modifier3;
                TextKt.m2375Text4IGK_g(resultText(phase, num), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors4.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-392171442, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$ResultBanner$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                        invoke(rowScope, composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-392171442, i7, -1, "com.wangzan101.mika.ui.terminal.ResultBanner.<anonymous>.<anonymous> (TerminalScreen.kt:275)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, colors4.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier8;
            } else {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1009139309, i3, -1, "com.wangzan101.mika.ui.terminal.ResultBanner (TerminalScreen.kt:268)");
                }
                final MikaColors colors5 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN8 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Color.m3841copywmQWz5c$default(colors5.getSurface(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifier9 = modifier3;
                TextKt.m2375Text4IGK_g(resultText(phase, num), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors5.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-392171442, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$ResultBanner$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                        invoke(rowScope, composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-392171442, i7, -1, "com.wangzan101.mika.ui.terminal.ResultBanner.<anonymous>.<anonymous> (TerminalScreen.kt:275)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, colors5.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier9;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TerminalScreenKt.ResultBanner$lambda$44(phase, num, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) == 1170) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1009139309, i3, -1, "com.wangzan101.mika.ui.terminal.ResultBanner (TerminalScreen.kt:268)");
            }
            final MikaColors colors6 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM684paddingVpY3zN9 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Color.m3841copywmQWz5c$default(colors6.getSurface(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN9);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifier10 = modifier3;
            TextKt.m2375Text4IGK_g(resultText(phase, num), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors6.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-392171442, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$ResultBanner$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                    invoke(rowScope, composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer composer2, int i7) {
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    if ((i7 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-392171442, i7, -1, "com.wangzan101.mika.ui.terminal.ResultBanner.<anonymous>.<anonymous> (TerminalScreen.kt:275)");
                    }
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, colors6.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier10;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1009139309, i3, -1, "com.wangzan101.mika.ui.terminal.ResultBanner (TerminalScreen.kt:268)");
            }
            final MikaColors colors7 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM684paddingVpY3zN10 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Color.m3841copywmQWz5c$default(colors7.getSurface(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
            Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically7, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN10);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifier11 = modifier3;
            TextKt.m2375Text4IGK_g(resultText(phase, num), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors7.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-392171442, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$ResultBanner$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                    invoke(rowScope, composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer composer2, int i7) {
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    if ((i7 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-392171442, i7, -1, "com.wangzan101.mika.ui.terminal.ResultBanner.<anonymous>.<anonymous> (TerminalScreen.kt:275)");
                    }
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.terminal_retry, new Object[0]), (Modifier) null, colors7.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier11;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.ResultBanner$lambda$44(phase, num, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExtraKeys(final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function0<Unit> function5, final Function0<Unit> function6, final Function0<Unit> function7, final Function0<Unit> function8, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(719768329);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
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
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function6) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function7) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function8) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if ((38347923 & i3) != 38347922 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(719768329, i3, -1, "com.wangzan101.mika.ui.terminal.ExtraKeys (TerminalScreen.kt:290)");
            }
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface(), null, 2, null)), Dp.m6302constructorimpl(6), Dp.m6302constructorimpl(4));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(3));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Key("Esc", function0, false, composerStartRestartGroup, ((i3 << 3) & 112) | 6, 4);
            Key("Tab", function1, false, composerStartRestartGroup, (i3 & 112) | 6, 4);
            Key("^C", function2, false, composerStartRestartGroup, ((i3 >> 3) & 112) | 6, 4);
            Key("←", function3, false, composerStartRestartGroup, ((i3 >> 6) & 112) | 6, 4);
            Key("↑", function5, false, composerStartRestartGroup, ((i3 >> 12) & 112) | 6, 4);
            Key("↓", function6, false, composerStartRestartGroup, ((i3 >> 15) & 112) | 6, 4);
            Key("→", function4, false, composerStartRestartGroup, ((i3 >> 9) & 112) | 6, 4);
            Key("⌨", function7, false, composerStartRestartGroup, ((i3 >> 18) & 112) | 6, 4);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            Key(UiTextKt.tr(R.string.terminal_stop, new Object[0]), function8, true, composerStartRestartGroup, ((i3 >> 21) & 112) | 384, 0);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.ExtraKeys$lambda$46(function0, function1, function2, function3, function4, function5, function6, function7, function8, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    private static final void Key(final String str, final Function0<Unit> function0, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        MikaColors colors;
        long ink;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-98524141);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-98524141, i3, -1, "com.wangzan101.mika.ui.terminal.Key (TerminalScreen.kt:311)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), false, null, null, function0, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6));
                    TextStyle caption = MikaType.INSTANCE.getCaption();
                    if (z3) {
                        ink = colors.getBad();
                    } else {
                        ink = colors.getInk();
                    }
                    TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN4, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption, composerStartRestartGroup, i3 & 14, 1572864, 65528);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TerminalScreenKt.Key$lambda$47(str, function0, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i3 & 147) == 146) {
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-98524141, i3, -1, "com.wangzan101.mika.ui.terminal.Key (TerminalScreen.kt:311)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), false, null, null, function0, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6));
                TextStyle caption2 = MikaType.INSTANCE.getCaption();
                if (z3) {
                    ink = colors.getBad();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN5, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2, composerStartRestartGroup, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            } else {
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-98524141, i3, -1, "com.wangzan101.mika.ui.terminal.Key (TerminalScreen.kt:311)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN6 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), false, null, null, function0, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6));
                TextStyle caption3 = MikaType.INSTANCE.getCaption();
                if (z3) {
                    ink = colors.getBad();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN6, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption3, composerStartRestartGroup, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TerminalScreenKt.Key$lambda$47(str, function0, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) == 146) {
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-98524141, i3, -1, "com.wangzan101.mika.ui.terminal.Key (TerminalScreen.kt:311)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN7 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), false, null, null, function0, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6));
                TextStyle caption4 = MikaType.INSTANCE.getCaption();
                if (z3) {
                    ink = colors.getBad();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN7, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption4, composerStartRestartGroup, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            } else {
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-98524141, i3, -1, "com.wangzan101.mika.ui.terminal.Key (TerminalScreen.kt:311)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN8 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), false, null, null, function0, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6));
                TextStyle caption5 = MikaType.INSTANCE.getCaption();
                if (z3) {
                    ink = colors.getBad();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN8, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption5, composerStartRestartGroup, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TerminalScreenKt.Key$lambda$47(str, function0, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-98524141, i3, -1, "com.wangzan101.mika.ui.terminal.Key (TerminalScreen.kt:311)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM684paddingVpY3zN9 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), false, null, null, function0, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6));
            TextStyle caption6 = MikaType.INSTANCE.getCaption();
            if (z3) {
                ink = colors.getBad();
            } else {
                ink = colors.getInk();
            }
            TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN9, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption6, composerStartRestartGroup, i3 & 14, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        } else {
            if (i4 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-98524141, i3, -1, "com.wangzan101.mika.ui.terminal.Key (TerminalScreen.kt:311)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM684paddingVpY3zN10 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), false, null, null, function0, 7, null), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6));
            TextStyle caption7 = MikaType.INSTANCE.getCaption();
            if (z3) {
                ink = colors.getBad();
            } else {
                ink = colors.getInk();
            }
            TextKt.m2375Text4IGK_g(str, modifierM684paddingVpY3zN10, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption7, composerStartRestartGroup, i3 & 14, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.Key$lambda$47(str, function0, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String resultText(TerminalSession.Phase phase, Integer num) {
        int i = WhenMappings.$EnumSwitchMapping$0[phase.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.terminal_revoked, new Object[0]);
        }
        if (i != 2) {
            return UiTextKt.tr(R.string.terminal_closed, new Object[0]);
        }
        if (num != null) {
            String strTr = UiTextKt.tr(R.string.terminal_exited, Integer.valueOf(num.intValue()));
            if (strTr != null) {
                return strTr;
            }
        }
        return UiTextKt.tr(R.string.terminal_closed, new Object[0]);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final String errorText(SandboxError sandboxError) {
        String code = sandboxError.getCode();
        switch (code.hashCode()) {
            case -2115603400:
                if (code.equals("terminal_limit")) {
                    return UiTextKt.tr(R.string.terminal_limit, new Object[0]);
                }
                break;
            case -1523626819:
                if (code.equals("sandbox_unsupported")) {
                    return UiTextKt.tr(R.string.terminal_unsupported, new Object[0]);
                }
                break;
            case -525246576:
                if (code.equals("storage_low")) {
                    return UiTextKt.tr(R.string.terminal_storage_low, new Object[0]);
                }
                break;
            case 1207201905:
                if (code.equals("sandbox_busy")) {
                    return UiTextKt.tr(R.string.terminal_busy, new Object[0]);
                }
                break;
            case 1529589142:
                if (code.equals("sandbox_network_isolation_unavailable")) {
                    return UiTextKt.tr(R.string.sandbox_isolation_unavailable, new Object[0]);
                }
                break;
        }
        String message = sandboxError.getMessage();
        return message == null ? UiTextKt.tr(R.string.terminal_unavailable, new Object[0]) : message;
    }

    private static final TerminalSession.Phase TerminalRoute$lambda$16(State<? extends TerminalSession.Phase> state) {
        return state.getValue();
    }

    private static final Integer TerminalRoute$lambda$17(State<Integer> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TerminalScreen$lambda$32$lambda$31(final TerminalWebViewHandle terminalWebViewHandle, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$lambda$32$lambda$31$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                WebView view;
                TerminalWebViewHandle terminalWebViewHandle2 = terminalWebViewHandle;
                ViewParent parent = (terminalWebViewHandle2 == null || (view = terminalWebViewHandle2.getView()) == null) ? null : view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(terminalWebViewHandle.getView());
                }
                TerminalWebViewHandle terminalWebViewHandle3 = terminalWebViewHandle;
                if (terminalWebViewHandle3 != null) {
                    terminalWebViewHandle3.close$app_release();
                }
            }
        };
    }
}
