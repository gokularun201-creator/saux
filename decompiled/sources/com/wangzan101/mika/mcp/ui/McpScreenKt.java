package com.wangzan101.mika.mcp.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.mcp.McpUsb;
import com.wangzan101.mika.core.remote.RelayState;
import com.wangzan101.mika.core.remote.RemoteActivity;
import com.wangzan101.mika.device.ui.DeviceAccessSectionKt;
import com.wangzan101.mika.mcp.McpRuntime;
import com.wangzan101.mika.mcp.McpServerState;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.McpSettings;
import com.wangzan101.mika.settings.RelayConfig;
import com.wangzan101.mika.settings.ui.RelaySectionKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: McpScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a±\u0001\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00142\u001b\b\u0002\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0002\u0010\u0016\u001a7\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001b\u001a\u0015\u0010\u001c\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u001d\u001a!\u0010\u001e\u001a\u00020\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u001f\u001a)\u0010 \u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010!\u001aE\u0010\"\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010#\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010$\u001a?\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0002\u0010+\u001a\u001f\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00112\b\b\u0002\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\u00100\u001a\u0010\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u000203H\u0002\u001a\u0018\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u0002062\u0006\u0010-\u001a\u00020\u0011H\u0002¨\u00067²\u0006\n\u00108\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u0084\u0002²\u0006\n\u0010<\u001a\u00020=X\u008a\u0084\u0002²\u0006\n\u0010>\u001a\u00020?X\u008a\u0084\u0002²\u0006\u0010\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110AX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020CX\u008a\u008e\u0002²\u0006\f\u0010D\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010G\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\f\u0010L\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"McpScreen", "", "runtime", "Lcom/wangzan101/mika/mcp/McpRuntime;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/mcp/McpRuntime;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ComputerAccessPage", "ui", "Lcom/wangzan101/mika/mcp/ui/ComputerAccessUi;", "onUsbEnabled", "Lkotlin/Function1;", "", "onNetworkEnabled", "onPortChange", "", "onCopy", "", "onRegenerate", "deviceSettings", "Landroidx/compose/runtime/Composable;", "relayGuide", "(Lcom/wangzan101/mika/mcp/ui/ComputerAccessUi;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "PortDialog", "current", "onPick", "onDismiss", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ConnectionStatus", "(Lcom/wangzan101/mika/mcp/ui/ComputerAccessUi;Landroidx/compose/runtime/Composer;I)V", "CliInstallGuide", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "McpUsbGuide", "(Lcom/wangzan101/mika/mcp/ui/ComputerAccessUi;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "NetworkGuide", "mcp", "(Lcom/wangzan101/mika/mcp/ui/ComputerAccessUi;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "GuideStep", TerminalActivity.EXTRA_TITLE, "body", "button", "onClick", "command", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "CommandText", "text", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "clock", "ms", "", "copy", "context", "Landroid/content/Context;", "app_release", PocketGuardManager.ENABLED, "usbOn", "relayConfig", "Lcom/wangzan101/mika/settings/RelayConfig;", "relayState", "Lcom/wangzan101/mika/core/remote/RelayState;", "state", "Lcom/wangzan101/mika/mcp/McpServerState;", "addresses", "", MainScreenWatch.KEY_ACTIVITY, "Lcom/wangzan101/mika/core/remote/RemoteActivity;", HelperHandoff.KEY_TOKEN, "confirmRegenerate", "historyEnabled", "client", "advanced", "editingPort", NotificationCompat.CATEGORY_TRANSPORT, "custom", "selectedAddress", "preview"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CliInstallGuide$lambda$51(Function1 function1, int i, Composer composer, int i2) {
        CliInstallGuide(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommandText$lambda$73(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        CommandText(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComputerAccessPage$lambda$41(ComputerAccessUi computerAccessUi, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function5, Function2 function6, Function3 function7, int i, int i2, Composer composer, int i3) {
        ComputerAccessPage(computerAccessUi, function0, function1, function2, function3, function4, function5, function6, function7, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionStatus$lambda$48(ComputerAccessUi computerAccessUi, int i, Composer composer, int i2) {
        ConnectionStatus(computerAccessUi, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GuideStep$lambda$72(String str, String str2, String str3, Function0 function0, String str4, int i, int i2, Composer composer, int i3) {
        GuideStep(str, str2, str3, function0, str4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpScreen$lambda$28(McpRuntime mcpRuntime, Function0 function0, int i, Composer composer, int i2) {
        McpScreen(mcpRuntime, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpUsbGuide$lambda$58(ComputerAccessUi computerAccessUi, Function1 function1, int i, Composer composer, int i2) {
        McpUsbGuide(computerAccessUi, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkGuide$lambda$67(ComputerAccessUi computerAccessUi, boolean z, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        NetworkGuide(computerAccessUi, z, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkGuide$lambda$70(ComputerAccessUi computerAccessUi, boolean z, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        NetworkGuide(computerAccessUi, z, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkGuide$lambda$71(ComputerAccessUi computerAccessUi, boolean z, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        NetworkGuide(computerAccessUi, z, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortDialog$lambda$46(int i, Function1 function1, Function0 function0, int i2, Composer composer, int i3) {
        PortDialog(i, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void McpScreen(final McpRuntime runtime, Function0<Unit> onBack, Composer composer, int i) {
        int i2;
        MutableState mutableState;
        State state;
        final MutableState mutableState2;
        int i3;
        Composer composer2;
        final int i4;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(452228865);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i5 = i2;
        if ((i5 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            i4 = i;
            function0 = onBack;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(452228865, i5, -1, "com.wangzan101.mika.mcp.ui.McpScreen (McpScreen.kt:64)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            State stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getSettings().getEnabled(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getUsb().getEnabled(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getRelaySettings().getConfig(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(runtime.getRelayState(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = runtime.usbCommand();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            String str = (String) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState5 = SnapshotStateKt.collectAsState(runtime.getState(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new RemoteActivity(0, null, 3, null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = {Boolean.valueOf(McpScreen$lambda$0(stateCollectAsState)), Boolean.valueOf(McpScreen$lambda$1(stateCollectAsState2)), Boolean.valueOf(McpScreen$lambda$2(stateCollectAsState3).getEnabled()), Boolean.valueOf(McpScreen$lambda$2(stateCollectAsState3).getPaired())};
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changed(stateCollectAsState2);
            McpScreenKt$McpScreen$1$1 mcpScreenKt$McpScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || mcpScreenKt$McpScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState5;
                state = stateCollectAsState2;
                mutableState2 = mutableState6;
                i3 = 0;
                mcpScreenKt$McpScreen$1$1RememberedValue = new McpScreenKt$McpScreen$1$1(runtime, stateCollectAsState, stateCollectAsState3, mutableState, mutableState3, state, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(mcpScreenKt$McpScreen$1$1RememberedValue);
            } else {
                mutableState2 = mutableState6;
                mutableState = mutableState5;
                state = stateCollectAsState2;
                i3 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mcpScreenKt$McpScreen$1$1RememberedValue, composerStartRestartGroup, i3);
            McpServerState mcpServerStateMcpScreen$lambda$5 = McpScreen$lambda$5(stateCollectAsState5);
            boolean zMcpScreen$lambda$0 = McpScreen$lambda$0(stateCollectAsState);
            boolean zMcpScreen$lambda$1 = McpScreen$lambda$1(state);
            McpServerState mcpServerStateMcpScreen$lambda$6 = McpScreen$lambda$5(stateCollectAsState5);
            McpServerState.Listening listening = mcpServerStateMcpScreen$lambda$6 instanceof McpServerState.Listening ? (McpServerState.Listening) mcpServerStateMcpScreen$lambda$6 : null;
            ComputerAccessUi computerAccessUi = new ComputerAccessUi(mcpServerStateMcpScreen$lambda$5, zMcpScreen$lambda$0, zMcpScreen$lambda$1, listening != null ? listening.getPort() : runtime.getSettings().getPortValue(), McpScreen$lambda$10(mutableState4), McpScreen$lambda$7(mutableState3), McpScreen$lambda$13(mutableState), str, McpScreen$lambda$2(stateCollectAsState3).getEnabled(), McpScreen$lambda$3(stateCollectAsState4));
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
            McpScreenKt$McpScreen$2$1 mcpScreenKt$McpScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || mcpScreenKt$McpScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mcpScreenKt$McpScreen$2$1RememberedValue = new McpScreenKt$McpScreen$2$1(runtime);
                composerStartRestartGroup.updateRememberedValue(mcpScreenKt$McpScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function1 function1 = (Function1) ((KFunction) mcpScreenKt$McpScreen$2$1RememberedValue);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime);
            McpScreenKt$McpScreen$3$1 mcpScreenKt$McpScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || mcpScreenKt$McpScreen$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mcpScreenKt$McpScreen$3$1RememberedValue = new McpScreenKt$McpScreen$3$1(runtime);
                composerStartRestartGroup.updateRememberedValue(mcpScreenKt$McpScreen$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function1 function2 = (Function1) ((KFunction) mcpScreenKt$McpScreen$3$1RememberedValue);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(runtime);
            McpScreenKt$McpScreen$4$1 mcpScreenKt$McpScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || mcpScreenKt$McpScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mcpScreenKt$McpScreen$4$1RememberedValue = new McpScreenKt$McpScreen$4$1(runtime);
                composerStartRestartGroup.updateRememberedValue(mcpScreenKt$McpScreen$4$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function1 function3 = (Function1) ((KFunction) mcpScreenKt$McpScreen$4$1RememberedValue);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpScreenKt.McpScreen$lambda$23$lambda$22(context, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            Function1 function4 = (Function1) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.McpScreen$lambda$25$lambda$24(mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            i4 = i;
            function0 = onBack;
            final MutableState mutableState7 = mutableState2;
            ComputerAccessPage(computerAccessUi, onBack, function1, function2, function3, function4, (Function0) objRememberedValue7, ComposableLambdaKt.rememberComposableLambda(-1857782241, true, new AnonymousClass7(runtime), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1174690896, true, new AnonymousClass8(runtime, context), composerStartRestartGroup, 54), composer2, (i5 & 112) | 114819072, 0);
            if (McpScreen$lambda$16(mutableState7)) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.McpScreen$lambda$27$lambda$26(mutableState7);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$McpScreenKt.INSTANCE.m8053getLambda$1247682627$app_release(), ComposableSingletons$McpScreenKt.INSTANCE.getLambda$733479452$app_release(), ComposableLambdaKt.rememberComposableLambda(-1580325765, true, new AnonymousClass10(runtime, mutableState7, mutableState), composer2, 54), ComposableLambdaKt.rememberComposableLambda(400836314, true, new AnonymousClass11(mutableState7), composer2, 54), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.McpScreen$lambda$28(runtime, function0, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<String> McpScreen$lambda$7(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    private static final RemoteActivity McpScreen$lambda$10(MutableState<RemoteActivity> mutableState) {
        return mutableState.getValue();
    }

    private static final String McpScreen$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean McpScreen$lambda$16(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ McpRuntime $runtime;

        AnonymousClass7(McpRuntime mcpRuntime) {
            this.$runtime = mcpRuntime;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$7$1, reason: invalid class name */
        /* JADX INFO: compiled from: McpScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<Boolean> $historyEnabled$delegate;
            final /* synthetic */ McpRuntime $runtime;

            AnonymousClass1(McpRuntime mcpRuntime, State<Boolean> state) {
                this.$runtime = mcpRuntime;
                this.$historyEnabled$delegate = state;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2112315732, i, -1, "com.wangzan101.mika.mcp.ui.McpScreen.<anonymous>.<anonymous> (McpScreen.kt:95)");
                }
                ImageVector desktop = MikaIcons.INSTANCE.getDesktop();
                String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_history_title, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_history_detail, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$runtime) | composer.changed(this.$historyEnabled$delegate);
                final McpRuntime mcpRuntime = this.$runtime;
                final State<Boolean> state = this.$historyEnabled$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$7$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.AnonymousClass7.AnonymousClass1.invoke$lambda$1$lambda$0(mcpRuntime, state);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final McpRuntime mcpRuntime2 = this.$runtime;
                final State<Boolean> state2 = this.$historyEnabled$delegate;
                RowsKt.m9161ListRowkE2Emc(desktop, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strStringResource2, ComposableLambdaKt.rememberComposableLambda(-1351084053, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.McpScreen.7.1.2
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
                            ComposerKt.traceEventStart(-1351084053, i2, -1, "com.wangzan101.mika.mcp.ui.McpScreen.<anonymous>.<anonymous>.<anonymous> (McpScreen.kt:97)");
                        }
                        boolean zInvoke$lambda$0 = AnonymousClass7.invoke$lambda$0(state2);
                        McpSettings settings = mcpRuntime2.getSettings();
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer2.changedInstance(settings);
                        McpScreenKt$McpScreen$7$1$2$1$1 mcpScreenKt$McpScreen$7$1$2$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance2 || mcpScreenKt$McpScreen$7$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            mcpScreenKt$McpScreen$7$1$2$1$1RememberedValue = new McpScreenKt$McpScreen$7$1$2$1$1(settings);
                            composer2.updateRememberedValue(mcpScreenKt$McpScreen$7$1$2$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(zInvoke$lambda$0, (Function1) ((KFunction) mcpScreenKt$McpScreen$7$1$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "computer-history"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 3572);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(McpRuntime mcpRuntime, State state) {
                mcpRuntime.getSettings().setHistoryEnabled(!AnonymousClass7.invoke$lambda$0(state));
                return Unit.INSTANCE;
            }
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1857782241, i, -1, "com.wangzan101.mika.mcp.ui.McpScreen.<anonymous> (McpScreen.kt:93)");
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2112315732, true, new AnonymousClass1(this.$runtime, SnapshotStateKt.collectAsState(this.$runtime.getSettings().getHistoryEnabled(), null, composer, 0, 1)), composer, 54), composer, 48, 1);
            DeviceAccessSectionKt.DeviceAccessSection(this.$runtime.getDevice().getSettings(), false, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$0(State<Boolean> state) {
            return state.getValue().booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpScreen$lambda$23$lambda$22(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        copy(context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpScreen$lambda$25$lambda$24(MutableState mutableState) {
        McpScreen$lambda$17(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function3<Boolean, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ McpRuntime $runtime;

        AnonymousClass8(McpRuntime mcpRuntime, Context context) {
            this.$runtime = mcpRuntime;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            McpScreenKt.copy(context, it);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
            invoke(bool.booleanValue(), composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Composer composer, int i) {
            if ((i & 6) == 0) {
                i |= composer.changed(z) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1174690896, i, -1, "com.wangzan101.mika.mcp.ui.McpScreen.<anonymous> (McpScreen.kt:102)");
            }
            McpRuntime mcpRuntime = this.$runtime;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(this.$context);
            final Context context = this.$context;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(context, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RelaySectionKt.RelaySection(mcpRuntime, z, (Function1) objRememberedValue, composer, (i << 3) & 112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpScreen$lambda$27$lambda$26(MutableState mutableState) {
        McpScreen$lambda$17(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRegenerate$delegate;
        final /* synthetic */ McpRuntime $runtime;
        final /* synthetic */ MutableState<String> $token$delegate;

        AnonymousClass10(McpRuntime mcpRuntime, MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
            this.$runtime = mcpRuntime;
            this.$confirmRegenerate$delegate = mutableState;
            this.$token$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(McpRuntime mcpRuntime, MutableState mutableState, MutableState mutableState2) {
            McpScreenKt.McpScreen$lambda$17(mutableState, false);
            McpScreenKt.McpScreen$lambda$14(mutableState2, mcpRuntime.regenerateToken());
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
                ComposerKt.traceEventStart(-1580325765, i, -1, "com.wangzan101.mika.mcp.ui.McpScreen.<anonymous> (McpScreen.kt:108)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$runtime);
            final McpRuntime mcpRuntime = this.$runtime;
            final MutableState<Boolean> mutableState = this.$confirmRegenerate$delegate;
            final MutableState<String> mutableState2 = this.$token$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$10$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.AnonymousClass10.invoke$lambda$1$lambda$0(mcpRuntime, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$McpScreenKt.INSTANCE.m8056getLambda$55477794$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$11, reason: invalid class name */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRegenerate$delegate;

        AnonymousClass11(MutableState<Boolean> mutableState) {
            this.$confirmRegenerate$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            McpScreenKt.McpScreen$lambda$17(mutableState, false);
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
                ComposerKt.traceEventStart(400836314, i, -1, "com.wangzan101.mika.mcp.ui.McpScreen.<anonymous> (McpScreen.kt:109)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmRegenerate$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$McpScreen$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.AnonymousClass11.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$McpScreenKt.INSTANCE.getLambda$1925684285$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136  */
    /* JADX WARN: Code duplicated, block: B:102:0x0139  */
    /* JADX WARN: Code duplicated, block: B:103:0x013c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x0160  */
    /* JADX WARN: Code duplicated, block: B:112:0x0185  */
    /* JADX WARN: Code duplicated, block: B:115:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:121:0x022e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0239  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    public static final void ComputerAccessPage(final ComputerAccessUi ui, final Function0<Unit> onBack, final Function1<? super Boolean, Unit> onUsbEnabled, final Function1<? super Boolean, Unit> onNetworkEnabled, final Function1<? super Integer, Unit> onPortChange, final Function1<? super String, Unit> onCopy, final Function0<Unit> onRegenerate, final Function2<? super Composer, ? super Integer, Unit> deviceSettings, Function3<? super Boolean, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Function3<? super Boolean, ? super Composer, ? super Integer, Unit> function4;
        Function3<? super Boolean, ? super Composer, ? super Integer, Unit> function5;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        Composer composer2;
        final Function3<? super Boolean, ? super Composer, ? super Integer, Unit> function6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onUsbEnabled, "onUsbEnabled");
        Intrinsics.checkNotNullParameter(onNetworkEnabled, "onNetworkEnabled");
        Intrinsics.checkNotNullParameter(onPortChange, "onPortChange");
        Intrinsics.checkNotNullParameter(onCopy, "onCopy");
        Intrinsics.checkNotNullParameter(onRegenerate, "onRegenerate");
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Composer composerStartRestartGroup = composer.startRestartGroup(751922865);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onUsbEnabled) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onNetworkEnabled) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPortChange) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCopy) ? 131072 : 65536;
        }
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onRegenerate) ? 1048576 : 524288;
        }
        if ((i2 & 128) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(deviceSettings) ? 8388608 : 4194304;
        }
        int i4 = i2 & 256;
        if (i4 == 0) {
            if ((100663296 & i) == 0) {
                function4 = function3;
                i3 |= composerStartRestartGroup.changedInstance(function4) ? 67108864 : 33554432;
            }
            if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(751922865, i3, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage (McpScreen.kt:138)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MutableState mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.mcp_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1259973240, true, new AnonymousClass1(ui, function5, onCopy, onNetworkEnabled, onPortChange, deviceSettings, mutableState, (MutableState) objRememberedValue4, mutableState2, onUsbEnabled, mutableState3, onRegenerate), composer2, 54), composer2, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function6 = function4;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return McpScreenKt.ComputerAccessPage$lambda$41(ui, onBack, onUsbEnabled, onNetworkEnabled, onPortChange, onCopy, onRegenerate, deviceSettings, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        function4 = function3;
        if ((i3 & 38347923) == 38347922) {
            if (i4 != 0) {
                function5 = null;
            } else {
                function5 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(751922865, i3, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage (McpScreen.kt:138)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.mcp_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1259973240, true, new AnonymousClass1(ui, function5, onCopy, onNetworkEnabled, onPortChange, deviceSettings, mutableState4, (MutableState) objRememberedValue4, mutableState5, onUsbEnabled, mutableState6, onRegenerate), composer2, 54), composer2, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function5;
        } else {
            if (i4 != 0) {
                function5 = null;
            } else {
                function5 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(751922865, i3, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage (McpScreen.kt:138)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.mcp_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1259973240, true, new AnonymousClass1(ui, function5, onCopy, onNetworkEnabled, onPortChange, deviceSettings, mutableState7, (MutableState) objRememberedValue4, mutableState8, onUsbEnabled, mutableState9, onRegenerate), composer2, 54), composer2, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.ComputerAccessPage$lambda$41(ui, onBack, onUsbEnabled, onNetworkEnabled, onPortChange, onCopy, onRegenerate, deviceSettings, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ComputerAccessPage$lambda$30(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComputerAccessPage$lambda$31(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComputerAccessPage$lambda$33(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComputerAccessPage$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComputerAccessPage$lambda$36(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComputerAccessPage$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $advanced$delegate;
        final /* synthetic */ MutableState<Integer> $client$delegate;
        final /* synthetic */ Function2<Composer, Integer, Unit> $deviceSettings;
        final /* synthetic */ MutableState<Boolean> $editingPort$delegate;
        final /* synthetic */ Function1<String, Unit> $onCopy;
        final /* synthetic */ Function1<Boolean, Unit> $onNetworkEnabled;
        final /* synthetic */ Function1<Integer, Unit> $onPortChange;
        final /* synthetic */ Function0<Unit> $onRegenerate;
        final /* synthetic */ Function1<Boolean, Unit> $onUsbEnabled;
        final /* synthetic */ Function3<Boolean, Composer, Integer, Unit> $relayGuide;
        final /* synthetic */ MutableState<Integer> $transport$delegate;
        final /* synthetic */ ComputerAccessUi $ui;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(ComputerAccessUi computerAccessUi, Function3<? super Boolean, ? super Composer, ? super Integer, Unit> function3, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function2, Function1<? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, MutableState<Integer> mutableState, MutableState<Integer> mutableState2, MutableState<Boolean> mutableState3, Function1<? super Boolean, Unit> function6, MutableState<Boolean> mutableState4, Function0<Unit> function0) {
            this.$ui = computerAccessUi;
            this.$relayGuide = function3;
            this.$onCopy = function1;
            this.$onNetworkEnabled = function2;
            this.$onPortChange = function4;
            this.$deviceSettings = function5;
            this.$client$delegate = mutableState;
            this.$transport$delegate = mutableState2;
            this.$advanced$delegate = mutableState3;
            this.$onUsbEnabled = function6;
            this.$editingPort$delegate = mutableState4;
            this.$onRegenerate = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, int i) {
            McpScreenKt.ComputerAccessPage$lambda$31(mutableState, i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, int i) {
            McpScreenKt.ComputerAccessPage$lambda$40(mutableState, i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Function1 function1) {
            function1.invoke("mika connect");
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: McpScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $advanced$delegate;

            AnonymousClass4(MutableState<Boolean> mutableState) {
                this.$advanced$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                McpScreenKt.ComputerAccessPage$lambda$34(mutableState, !McpScreenKt.ComputerAccessPage$lambda$33(mutableState));
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1236572747, i, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage.<anonymous>.<anonymous> (McpScreen.kt:164)");
                }
                ImageVector gear = MikaIcons.INSTANCE.getGear();
                String strStringResource = StringResources_androidKt.stringResource(McpScreenKt.ComputerAccessPage$lambda$33(this.$advanced$delegate) ? R.string.mcp_advanced_hide : R.string.mcp_advanced, composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$advanced$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.AnonymousClass1.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(gear, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 805309446, 0, 15860);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: McpScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $editingPort$delegate;
            final /* synthetic */ Function1<Boolean, Unit> $onNetworkEnabled;
            final /* synthetic */ Function1<Boolean, Unit> $onUsbEnabled;
            final /* synthetic */ ComputerAccessUi $ui;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass5(ComputerAccessUi computerAccessUi, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function2, MutableState<Boolean> mutableState) {
                this.$ui = computerAccessUi;
                this.$onUsbEnabled = function1;
                this.$onNetworkEnabled = function2;
                this.$editingPort$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, ComputerAccessUi computerAccessUi) {
                function1.invoke(Boolean.valueOf(!computerAccessUi.getUsbEnabled()));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(Function1 function1, ComputerAccessUi computerAccessUi) {
                function1.invoke(Boolean.valueOf(!computerAccessUi.getNetworkEnabled()));
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1376842211, i, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage.<anonymous>.<anonymous> (McpScreen.kt:168)");
                }
                ImageVector link = MikaIcons.INSTANCE.getLink();
                String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_usb_title, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(this.$ui.getUsbEnabled() ? R.string.mcp_usb_on : R.string.mcp_usb_off_sub, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onUsbEnabled) | composer.changedInstance(this.$ui);
                final Function1<Boolean, Unit> function1 = this.$onUsbEnabled;
                final ComputerAccessUi computerAccessUi = this.$ui;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.AnonymousClass1.AnonymousClass5.invoke$lambda$1$lambda$0(function1, computerAccessUi);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final ComputerAccessUi computerAccessUi2 = this.$ui;
                final Function1<Boolean, Unit> function2 = this.$onUsbEnabled;
                RowsKt.m9161ListRowkE2Emc(link, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1538488702, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.ComputerAccessPage.1.5.2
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
                            ComposerKt.traceEventStart(1538488702, i2, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage.<anonymous>.<anonymous>.<anonymous> (McpScreen.kt:171)");
                        }
                        ControlsKt.MikaSwitch(computerAccessUi2.getUsbEnabled(), function2, TestTagKt.testTag(Modifier.INSTANCE, "mcp-usb"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 7664);
                ImageVector desktop = MikaIcons.INSTANCE.getDesktop();
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.mcp_network_title, composer, 0);
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.mcp_network_scope, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(this.$onNetworkEnabled) | composer.changedInstance(this.$ui);
                final Function1<Boolean, Unit> function3 = this.$onNetworkEnabled;
                final ComputerAccessUi computerAccessUi3 = this.$ui;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$5$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.AnonymousClass1.AnonymousClass5.invoke$lambda$3$lambda$2(function3, computerAccessUi3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                final ComputerAccessUi computerAccessUi4 = this.$ui;
                final Function1<Boolean, Unit> function4 = this.$onNetworkEnabled;
                RowsKt.m9161ListRowkE2Emc(desktop, strStringResource3, strStringResource4, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(920924903, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.ComputerAccessPage.1.5.4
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
                            ComposerKt.traceEventStart(920924903, i2, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage.<anonymous>.<anonymous>.<anonymous> (McpScreen.kt:175)");
                        }
                        ControlsKt.MikaSwitch(computerAccessUi4.getNetworkEnabled(), function4, TestTagKt.testTag(Modifier.INSTANCE, "mcp-enabled"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 7672);
                ImageVector link2 = MikaIcons.INSTANCE.getLink();
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.mcp_port_title, composer, 0);
                String strValueOf = String.valueOf(this.$ui.getPort());
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$editingPort$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$5$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.AnonymousClass1.AnonymousClass5.invoke$lambda$5$lambda$4(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(link2, strStringResource5, strValueOf, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, null, composer, 805306374, 0, 15864);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
                McpScreenKt.ComputerAccessPage$lambda$37(mutableState, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(Function1 function1, MutableState mutableState, int i) {
            function1.invoke(Integer.valueOf(i));
            McpScreenKt.ComputerAccessPage$lambda$37(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(MutableState mutableState) {
            McpScreenKt.ComputerAccessPage$lambda$37(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1259973240, i, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage.<anonymous> (McpScreen.kt:144)");
            }
            McpScreenKt.ConnectionStatus(this.$ui, composer, 0);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.mcp_choose_client, composer, 0), null, composer, 0, 2);
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"CLI / Skill", "MCP"});
            int iComputerAccessPage$lambda$30 = McpScreenKt.ComputerAccessPage$lambda$30(this.$client$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<Integer> mutableState = this.$client$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            float f = 12;
            ControlsKt.SegmentedControl(listListOf, iComputerAccessPage$lambda$30, (Function1) objRememberedValue, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), CollectionsKt.listOf((Object[]) new String[]{"computer-cli", "computer-mcp"}), composer, 28038, 0);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.mcp_choose_transport, composer, 0), null, composer, 0, 2);
            boolean z = this.$relayGuide != null;
            List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.mcp_transport_usb, composer, 0), StringResources_androidKt.stringResource(R.string.mcp_transport_network, composer, 0)});
            composer.startReplaceGroup(-346477205);
            List listListOf3 = z ? CollectionsKt.listOf(StringResources_androidKt.stringResource(R.string.relay_transport, composer, 0)) : CollectionsKt.emptyList();
            composer.endReplaceGroup();
            List listPlus = CollectionsKt.plus((Collection) listListOf2, (Iterable) listListOf3);
            int iComputerAccessPage$lambda$39 = McpScreenKt.ComputerAccessPage$lambda$39(this.$transport$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<Integer> mutableState2 = this.$transport$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpScreenKt.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState2, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            composer.endReplaceGroup();
            ControlsKt.SegmentedControl(listPlus, iComputerAccessPage$lambda$39, function1, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{"computer-usb", "computer-network"}), (Iterable) (z ? CollectionsKt.listOf("computer-remote") : CollectionsKt.emptyList())), composer, 3456, 0);
            composer.startReplaceGroup(-346467776);
            if (McpScreenKt.ComputerAccessPage$lambda$30(this.$client$delegate) == 0) {
                McpScreenKt.CliInstallGuide(this.$onCopy, composer, 0);
            }
            composer.endReplaceGroup();
            if (McpScreenKt.ComputerAccessPage$lambda$39(this.$transport$delegate) == 2) {
                composer.startReplaceGroup(2144497399);
                Function3<Boolean, Composer, Integer, Unit> function3 = this.$relayGuide;
                if (function3 != null) {
                    function3.invoke(Boolean.valueOf(McpScreenKt.ComputerAccessPage$lambda$30(this.$client$delegate) == 1), composer, 0);
                    Unit unit = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            } else if (McpScreenKt.ComputerAccessPage$lambda$39(this.$transport$delegate) == 1) {
                composer.startReplaceGroup(-346463019);
                McpScreenKt.NetworkGuide(this.$ui, McpScreenKt.ComputerAccessPage$lambda$30(this.$client$delegate) == 1, this.$onNetworkEnabled, this.$onCopy, composer, 0);
                composer.endReplaceGroup();
            } else if (McpScreenKt.ComputerAccessPage$lambda$30(this.$client$delegate) == 0) {
                composer.startReplaceGroup(-346460022);
                String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_cli_connect, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_cli_connect_sub, composer, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.mcp_copy_command, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$onCopy);
                final Function1<String, Unit> function2 = this.$onCopy;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.AnonymousClass1.invoke$lambda$5$lambda$4(function2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                McpScreenKt.GuideStep(strStringResource, strStringResource2, strStringResource3, (Function0) objRememberedValue3, "mika connect", composer, CpioConstants.C_ISBLK, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-346452817);
                McpScreenKt.McpUsbGuide(this.$ui, this.$onCopy, composer, 0);
                composer.endReplaceGroup();
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1236572747, true, new AnonymousClass4(this.$advanced$delegate), composer, 54), composer, 48, 1);
            if (McpScreenKt.ComputerAccessPage$lambda$33(this.$advanced$delegate)) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1376842211, true, new AnonymousClass5(this.$ui, this.$onUsbEnabled, this.$onNetworkEnabled, this.$editingPort$delegate), composer, 54), composer, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_port_detail, new Object[]{Integer.valueOf(this.$ui.getPort())}, composer, 0), null, 0L, composer, 0, 6);
                composer.startReplaceGroup(-346410209);
                if (McpScreenKt.ComputerAccessPage$lambda$36(this.$editingPort$delegate)) {
                    int port = this.$ui.getPort();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged2 = composer.changed(this.$onPortChange);
                    final Function1<Integer, Unit> function4 = this.$onPortChange;
                    final MutableState<Boolean> mutableState3 = this.$editingPort$delegate;
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return McpScreenKt.AnonymousClass1.invoke$lambda$7$lambda$6(function4, mutableState3, ((Integer) obj).intValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    Function1 function5 = (Function1) objRememberedValue4;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    final MutableState<Boolean> mutableState4 = this.$editingPort$delegate;
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return McpScreenKt.AnonymousClass1.invoke$lambda$9$lambda$8(mutableState4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    composer.endReplaceGroup();
                    McpScreenKt.PortDialog(port, function5, (Function0) objRememberedValue5, composer, 384);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-346404980);
                if (this.$ui.getNetworkEnabled() || this.$ui.getRelayEnabled()) {
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.mcp_token, composer, 0), null, composer, 0, 2);
                    final ComputerAccessUi computerAccessUi = this.$ui;
                    final Function1<String, Unit> function6 = this.$onCopy;
                    final Function0<Unit> function0 = this.$onRegenerate;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(244340463, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.ComputerAccessPage.1.8
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$8$2, reason: invalid class name */
                        /* JADX INFO: compiled from: McpScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ Function1<String, Unit> $onCopy;
                            final /* synthetic */ Function0<Unit> $onRegenerate;
                            final /* synthetic */ ComputerAccessUi $ui;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(ComputerAccessUi computerAccessUi, Function1<? super String, Unit> function1, Function0<Unit> function0) {
                                this.$ui = computerAccessUi;
                                this.$onCopy = function1;
                                this.$onRegenerate = function0;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(ComputerAccessUi computerAccessUi, Function1 function1) {
                                String token = computerAccessUi.getToken();
                                if (token != null) {
                                    function1.invoke(token);
                                }
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1724272130, i, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage.<anonymous>.<anonymous>.<anonymous> (McpScreen.kt:190)");
                                }
                                String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_copy, composer, 0);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changed(this.$onCopy);
                                final ComputerAccessUi computerAccessUi = this.$ui;
                                final Function1<String, Unit> function1 = this.$onCopy;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$ComputerAccessPage$1$8$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return McpScreenKt.AnonymousClass1.AnonymousClass8.AnonymousClass2.invoke$lambda$1$lambda$0(computerAccessUi, function1);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                Function0 function0 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                ControlsKt.MikaButton(strStringResource, function0, null, null, ButtonSize.Small, this.$ui.getToken() != null, composer, CpioConstants.C_ISBLK, 12);
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_regenerate, composer, 0), this.$onRegenerate, null, ButtonKind.Tonal, ButtonSize.Small, false, composer, 27648, 36);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:17:0x0063  */
                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i2) {
                            String str;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(244340463, i2, -1, "com.wangzan101.mika.mcp.ui.ComputerAccessPage.<anonymous>.<anonymous> (McpScreen.kt:188)");
                            }
                            ImageVector key = MikaIcons.INSTANCE.getKey();
                            String token = computerAccessUi.getToken();
                            if (token != null) {
                                String str2 = StringsKt.take(token, 6) + "…" + StringsKt.takeLast(token, 4);
                                if (str2 == null) {
                                    str = "…";
                                } else {
                                    str = str2;
                                }
                            } else {
                                str = "…";
                            }
                            RowsKt.m9161ListRowkE2Emc(key, str, null, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16372);
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-1724272130, true, new AnonymousClass2(computerAccessUi, function6, function0), composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 48, 1);
                }
                composer.endReplaceGroup();
                this.$deviceSettings.invoke(composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ComputerAccessPage$lambda$39(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComputerAccessPage$lambda$40(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PortDialog(final int i, final Function1<? super Integer, Unit> function1, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2128741602);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2128741602, i3, -1, "com.wangzan101.mika.mcp.ui.PortDialog (McpScreen.kt:202)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Integer num = null;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(i != 8765 ? String.valueOf(i) : "", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Integer intOrNull = StringsKt.toIntOrNull(PortDialog$lambda$43(mutableState));
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                IntRange port_range = McpSettings.INSTANCE.getPORT_RANGE();
                int first = port_range.getFirst();
                if (iIntValue <= port_range.getLast() && first <= iIntValue) {
                    num = intOrNull;
                }
            }
            DialogKt.MikaDialog(function0, null, ComposableSingletons$McpScreenKt.INSTANCE.m8055getLambda$1982818475$app_release(), ComposableLambdaKt.rememberComposableLambda(-901010188, true, new C15431(i, function1, num, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(180798099, true, new AnonymousClass2(num, function1), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1262606386, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.PortDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                    invoke(composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    if ((i4 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1262606386, i4, -1, "com.wangzan101.mika.mcp.ui.PortDialog.<anonymous> (McpScreen.kt:230)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$McpScreenKt.INSTANCE.m8054getLambda$1826769963$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i3 >> 6) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.PortDialog$lambda$46(i, function1, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PortDialog$lambda$43(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$PortDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C15431 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int $current;
        final /* synthetic */ MutableState<String> $custom$delegate;
        final /* synthetic */ Function1<Integer, Unit> $onPick;
        final /* synthetic */ Integer $value;

        /* JADX WARN: Multi-variable type inference failed */
        C15431(int i, Function1<? super Integer, Unit> function1, Integer num, MutableState<String> mutableState) {
            this.$current = i;
            this.$onPick = function1;
            this.$value = num;
            this.$custom$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(Integer.valueOf(McpSettings.DEFAULT_PORT));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            final MutableState<String> mutableState;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-901010188, i, -1, "com.wangzan101.mika.mcp.ui.PortDialog.<anonymous> (McpScreen.kt:209)");
            }
            int i2 = this.$current;
            final Function1<Integer, Unit> function1 = this.$onPick;
            Integer num = this.$value;
            MutableState<String> mutableState2 = this.$custom$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            float f = 8;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_port_dialog_sub, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_port_default, new Object[]{Integer.valueOf(McpSettings.DEFAULT_PORT)}, composer, 0);
            boolean z = i2 == 8765;
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$PortDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.C15431.invoke$lambda$4$lambda$1$lambda$0(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.RadioRow(strStringResource, z, (Function0) objRememberedValue, null, true, false, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 2024);
            String strPortDialog$lambda$43 = McpScreenKt.PortDialog$lambda$43(mutableState2);
            boolean z2 = McpScreenKt.PortDialog$lambda$43(mutableState2).length() > 0 && num == null;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null);
            composer.startReplaceGroup(5004770);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState2;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$PortDialog$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpScreenKt.C15431.invoke$lambda$4$lambda$3$lambda$2(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState = mutableState2;
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strPortDialog$lambda$43, (Function1<? super String, Unit>) objRememberedValue2, modifierM687paddingqDBjuR0$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$McpScreenKt.INSTANCE.getLambda$531925236$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, z2, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12779520, 876472);
            composer.startReplaceGroup(-656353827);
            if (McpScreenKt.PortDialog$lambda$43(mutableState).length() > 0 && num == null) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_port_invalid, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState mutableState, String it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = it;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            McpScreenKt.PortDialog$lambda$44(mutableState, StringsKt.take(sb.toString(), 5));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$PortDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<Integer, Unit> $onPick;
        final /* synthetic */ Integer $value;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Integer num, Function1<? super Integer, Unit> function1) {
            this.$value = num;
            this.$onPick = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Integer num, Function1 function1) {
            if (num != null) {
                function1.invoke(num);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(180798099, i, -1, "com.wangzan101.mika.mcp.ui.PortDialog.<anonymous> (McpScreen.kt:228)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$value) | composer.changed(this.$onPick);
            final Integer num = this.$value;
            final Function1<Integer, Unit> function1 = this.$onPick;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$PortDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(num, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            ButtonKt.TextButton(function0, null, this.$value != null, null, null, null, null, null, null, ComposableSingletons$McpScreenKt.INSTANCE.getLambda$1386389046$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConnectionStatus(final ComputerAccessUi computerAccessUi, Composer composer, final int i) {
        int i2;
        final String strStringResource;
        final String strStringResource2;
        final TileTone tileTone;
        Composer composerStartRestartGroup = composer.startRestartGroup(806520708);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(computerAccessUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(806520708, i2, -1, "com.wangzan101.mika.mcp.ui.ConnectionStatus (McpScreen.kt:235)");
            }
            boolean z = computerAccessUi.getNetworkEnabled() || computerAccessUi.getUsbEnabled() || computerAccessUi.getRelayEnabled();
            final boolean z2 = z && ((computerAccessUi.getServer() instanceof McpServerState.Listening) || computerAccessUi.getRelayState() == RelayState.Online) && computerAccessUi.getActivity().getLastRequestAtMs() != null;
            boolean z3 = (!computerAccessUi.getRelayEnabled() || computerAccessUi.getNetworkEnabled() || computerAccessUi.getUsbEnabled()) ? false : true;
            McpServerState server = computerAccessUi.getServer();
            McpServerState.Failed failed = null;
            McpServerState.Failed failed2 = server instanceof McpServerState.Failed ? (McpServerState.Failed) server : null;
            if (failed2 != null && (!z3 || computerAccessUi.getRelayState() == RelayState.Off)) {
                failed = failed2;
            }
            if (!z) {
                composerStartRestartGroup.startReplaceGroup(1972304587);
                strStringResource = StringResources_androidKt.stringResource(R.string.mcp_access_off, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (failed != null) {
                composerStartRestartGroup.startReplaceGroup(1972306744);
                strStringResource = StringResources_androidKt.stringResource(R.string.mcp_failed, new Object[]{failed.getMessage()}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z3 && computerAccessUi.getRelayState() == RelayState.Incompatible) {
                composerStartRestartGroup.startReplaceGroup(1972310511);
                strStringResource = StringResources_androidKt.stringResource(R.string.relay_incompatible, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z3 && computerAccessUi.getRelayState() == RelayState.Unauthorized) {
                composerStartRestartGroup.startReplaceGroup(1972313999);
                strStringResource = StringResources_androidKt.stringResource(R.string.relay_unauthorized, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z3 && computerAccessUi.getRelayState() == RelayState.Offline) {
                composerStartRestartGroup.startReplaceGroup(1972317322);
                strStringResource = StringResources_androidKt.stringResource(R.string.relay_offline, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z3 && computerAccessUi.getRelayState() != RelayState.Online) {
                composerStartRestartGroup.startReplaceGroup(1972320461);
                strStringResource = StringResources_androidKt.stringResource(R.string.relay_connecting, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if ((computerAccessUi.getServer() instanceof McpServerState.Off) && !z3) {
                composerStartRestartGroup.startReplaceGroup(1972323625);
                strStringResource = StringResources_androidKt.stringResource(R.string.mcp_starting, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z2) {
                composerStartRestartGroup.startReplaceGroup(1972325489);
                strStringResource = StringResources_androidKt.stringResource(R.string.mcp_request_received, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1972327464);
                strStringResource = StringResources_androidKt.stringResource(R.string.mcp_waiting, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(1972329875);
                int i3 = R.string.mcp_last_request;
                Long lastRequestAtMs = computerAccessUi.getActivity().getLastRequestAtMs();
                Intrinsics.checkNotNull(lastRequestAtMs);
                strStringResource2 = StringResources_androidKt.stringResource(i3, new Object[]{clock(lastRequestAtMs.longValue())}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1972332813);
                strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_follow_steps, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (failed == null || !z) {
                tileTone = z2 ? TileTone.Ok : TileTone.Neutral;
            } else {
                tileTone = TileTone.Bad;
            }
            SurfacesKt.GroupCard(TestTagKt.testTag(Modifier.INSTANCE, "computer-status"), ComposableLambdaKt.rememberComposableLambda(-270945449, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.ConnectionStatus.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-270945449, i4, -1, "com.wangzan101.mika.mcp.ui.ConnectionStatus.<anonymous> (McpScreen.kt:256)");
                    }
                    RowsKt.m9161ListRowkE2Emc(z2 ? MikaIcons.INSTANCE.getCheck() : MikaIcons.INSTANCE.getDesktop(), strStringResource, strStringResource2, true, 0L, tileTone, null, null, 0L, null, null, 0, null, null, composer2, 3072, 0, 16336);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.ConnectionStatus$lambda$48(computerAccessUi, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CliInstallGuide(final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(311253835);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(311253835, i2, -1, "com.wangzan101.mika.mcp.ui.CliInstallGuide (McpScreen.kt:261)");
            }
            final String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_cli_install_prompt, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_cli_install, composerStartRestartGroup, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.mcp_cli_install_sub, composerStartRestartGroup, 0);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.mcp_copy_install, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(strStringResource) | ((i2 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.CliInstallGuide$lambda$50$lambda$49(function1, strStringResource);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            GuideStep(strStringResource2, strStringResource3, strStringResource4, (Function0) objRememberedValue, null, composerStartRestartGroup, 0, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.CliInstallGuide$lambda$51(function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CliInstallGuide$lambda$50$lambda$49(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpUsbGuide(final ComputerAccessUi computerAccessUi, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-359106613);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(computerAccessUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-359106613, i2, -1, "com.wangzan101.mika.mcp.ui.McpUsbGuide (McpScreen.kt:268)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_usb_start, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_usb_start_sub, composerStartRestartGroup, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.mcp_copy_command, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i3 = i2 & 112;
            boolean zChangedInstance = (i3 == 32) | composerStartRestartGroup.changedInstance(computerAccessUi);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.McpUsbGuide$lambda$53$lambda$52(function1, computerAccessUi);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            GuideStep(strStringResource, strStringResource2, strStringResource3, (Function0) objRememberedValue, computerAccessUi.getUsbCommand(), composerStartRestartGroup, 0, 0);
            final String strForward = McpUsb.INSTANCE.forward(computerAccessUi.getPort());
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.mcp_usb_forward, composerStartRestartGroup, 0);
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.mcp_usb_forward_sub, composerStartRestartGroup, 0);
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.mcp_copy_command, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = (i3 == 32) | composerStartRestartGroup.changed(strForward);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.McpUsbGuide$lambda$55$lambda$54(function1, strForward);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            GuideStep(strStringResource4, strStringResource5, strStringResource6, (Function0) objRememberedValue2, strForward, composerStartRestartGroup, 0, 0);
            final String strStringResource7 = StringResources_androidKt.stringResource(R.string.mcp_usb_client_instructions, new Object[]{Integer.valueOf(computerAccessUi.getPort())}, composerStartRestartGroup, 0);
            String strStringResource8 = StringResources_androidKt.stringResource(R.string.mcp_usb_client, composerStartRestartGroup, 0);
            String strStringResource9 = StringResources_androidKt.stringResource(R.string.mcp_usb_client_sub, composerStartRestartGroup, 0);
            String strStringResource10 = StringResources_androidKt.stringResource(R.string.mcp_copy_instructions, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged2 = composerStartRestartGroup.changed(strStringResource7) | (i3 == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpScreenKt.McpUsbGuide$lambda$57$lambda$56(function1, strStringResource7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            GuideStep(strStringResource8, strStringResource9, strStringResource10, (Function0) objRememberedValue3, null, composerStartRestartGroup, 0, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.McpUsbGuide$lambda$58(computerAccessUi, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpUsbGuide$lambda$53$lambda$52(Function1 function1, ComputerAccessUi computerAccessUi) {
        function1.invoke(computerAccessUi.getUsbCommand());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpUsbGuide$lambda$55$lambda$54(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpUsbGuide$lambda$57$lambda$56(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:70:0x013e  */
    public static final void NetworkGuide(final ComputerAccessUi computerAccessUi, final boolean z, final Function1<? super Boolean, Unit> function1, final Function1<? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(834725372);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(computerAccessUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(834725372, i2, -1, "com.wangzan101.mika.mcp.ui.NetworkGuide (McpScreen.kt:280)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-987793103);
            if (!computerAccessUi.getNetworkEnabled()) {
                String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_network_enable, composerStartRestartGroup, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_network_scope, composerStartRestartGroup, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.mcp_network_enable_action, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean z2 = (i2 & 896) == 256;
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpScreenKt.NetworkGuide$lambda$66$lambda$65(function1);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                GuideStep(strStringResource, strStringResource2, strStringResource3, (Function0) objRememberedValue3, null, composerStartRestartGroup, 0, 16);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return McpScreenKt.NetworkGuide$lambda$67(computerAccessUi, z, function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            String strNetworkGuide$lambda$60 = NetworkGuide$lambda$60(mutableState);
            if (strNetworkGuide$lambda$60 == null) {
                strNetworkGuide$lambda$60 = (String) CollectionsKt.firstOrNull((List) computerAccessUi.getAddresses());
            } else {
                if (!computerAccessUi.getAddresses().contains(strNetworkGuide$lambda$60)) {
                    strNetworkGuide$lambda$60 = null;
                }
                if (strNetworkGuide$lambda$60 == null) {
                    strNetworkGuide$lambda$60 = (String) CollectionsKt.firstOrNull((List) computerAccessUi.getAddresses());
                }
            }
            final String str = strNetworkGuide$lambda$60;
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(z ? R.string.mcp_network_address_step : R.string.mcp_address, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-582580017, true, new AnonymousClass3(computerAccessUi, z, str, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_address_foot, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(-987765049);
            if (!z) {
                final String str2 = str != null ? "mika connect --url http://" + str + ":" + computerAccessUi.getPort() + " --token-file /path/to/token" : null;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1480724129, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.NetworkGuide.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$NetworkGuide$4$2, reason: invalid class name */
                    /* JADX INFO: compiled from: McpScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ String $command;
                        final /* synthetic */ Function1<String, Unit> $onCopy;
                        final /* synthetic */ ComputerAccessUi $ui;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(String str, ComputerAccessUi computerAccessUi, Function1<? super String, Unit> function1) {
                            this.$command = str;
                            this.$ui = computerAccessUi;
                            this.$onCopy = function1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(String str, Function1 function1) {
                            if (str != null) {
                                function1.invoke(str);
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(ComputerAccessUi computerAccessUi, Function1 function1) {
                            String token = computerAccessUi.getToken();
                            if (token != null) {
                                function1.invoke(token);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(10368816, i, -1, "com.wangzan101.mika.mcp.ui.NetworkGuide.<anonymous>.<anonymous> (McpScreen.kt:304)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_copy_command, composer, 0);
                            ButtonSize buttonSize = ButtonSize.Small;
                            boolean z = (this.$command == null || this.$ui.getToken() == null || !(this.$ui.getServer() instanceof McpServerState.Listening)) ? false : true;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "computer-copy-cli-network");
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$command) | composer.changed(this.$onCopy);
                            final String str = this.$command;
                            final Function1<String, Unit> function1 = this.$onCopy;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$NetworkGuide$4$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return McpScreenKt.AnonymousClass4.AnonymousClass2.invoke$lambda$1$lambda$0(str, function1);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, modifierTestTag, null, buttonSize, z, composer, 24960, 8);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_copy_token, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changed(this.$onCopy);
                            final ComputerAccessUi computerAccessUi = this.$ui;
                            final Function1<String, Unit> function2 = this.$onCopy;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$NetworkGuide$4$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return McpScreenKt.AnonymousClass4.AnonymousClass2.invoke$lambda$3$lambda$2(computerAccessUi, function2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            Function0 function0 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            ControlsKt.MikaButton(strStringResource2, function0, null, ButtonKind.Tonal, ButtonSize.Small, this.$ui.getToken() != null, composer, 27648, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1480724129, i3, -1, "com.wangzan101.mika.mcp.ui.NetworkGuide.<anonymous> (McpScreen.kt:301)");
                        }
                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getCode(), StringResources_androidKt.stringResource(R.string.mcp_cli_connect, composer2, 0), null, true, 0L, null, null, null, 0L, null, null, 0, StringResources_androidKt.stringResource(R.string.mcp_cli_network_sub, composer2, 0), null, composer2, 3078, 0, 12276);
                        String str3 = str2;
                        composer2.startReplaceGroup(1341718392);
                        if (str3 != null) {
                            McpScreenKt.CommandText(str3, null, composer2, 0, 2);
                            Unit unit = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(10368816, true, new AnonymousClass2(str2, computerAccessUi, function2), composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_cli_connection_check, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return McpScreenKt.NetworkGuide$lambda$70(computerAccessUi, z, function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1848858106, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.NetworkGuide.6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$NetworkGuide$6$1, reason: invalid class name */
                /* JADX INFO: compiled from: McpScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ String $address;
                    final /* synthetic */ boolean $canCopy;
                    final /* synthetic */ Function1<String, Unit> $onCopy;
                    final /* synthetic */ MutableState<Boolean> $preview$delegate;
                    final /* synthetic */ ComputerAccessUi $ui;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(boolean z, Function1<? super String, Unit> function1, String str, ComputerAccessUi computerAccessUi, MutableState<Boolean> mutableState) {
                        this.$canCopy = z;
                        this.$onCopy = function1;
                        this.$address = str;
                        this.$ui = computerAccessUi;
                        this.$preview$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, String str, ComputerAccessUi computerAccessUi) {
                        if (z) {
                            McpRuntime.Companion companion = McpRuntime.INSTANCE;
                            McpRuntime.Companion companion2 = McpRuntime.INSTANCE;
                            Intrinsics.checkNotNull(str);
                            String strUrl = companion2.url(str, computerAccessUi.getPort());
                            String token = computerAccessUi.getToken();
                            Intrinsics.checkNotNull(token);
                            function1.invoke(companion.clientConfig(strUrl, token));
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
                        McpScreenKt.NetworkGuide$lambda$64(mutableState, !McpScreenKt.NetworkGuide$lambda$63(mutableState));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(536373589, i, -1, "com.wangzan101.mika.mcp.ui.NetworkGuide.<anonymous>.<anonymous> (McpScreen.kt:318)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_copy_config, composer, 0);
                        ButtonSize buttonSize = ButtonSize.Small;
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "computer-copy-config");
                        composer.startReplaceGroup(-1224400529);
                        boolean zChanged = composer.changed(this.$canCopy) | composer.changed(this.$onCopy) | composer.changed(this.$address) | composer.changedInstance(this.$ui);
                        final boolean z = this.$canCopy;
                        final Function1<String, Unit> function1 = this.$onCopy;
                        final String str = this.$address;
                        final ComputerAccessUi computerAccessUi = this.$ui;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$NetworkGuide$6$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return McpScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$1$lambda$0(z, function1, str, computerAccessUi);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, modifierTestTag, null, buttonSize, this.$canCopy, composer, 24960, 8);
                        String strStringResource2 = StringResources_androidKt.stringResource(McpScreenKt.NetworkGuide$lambda$63(this.$preview$delegate) ? R.string.mcp_hide_preview : R.string.mcp_show_preview, composer, 0);
                        composer.startReplaceGroup(5004770);
                        final MutableState<Boolean> mutableState = this.$preview$delegate;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$NetworkGuide$6$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return McpScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue2, null, ButtonKind.Text, ButtonSize.Small, false, composer, 27696, 36);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX WARN: Code duplicated, block: B:25:0x00b7  */
                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    String strUrl;
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1848858106, i3, -1, "com.wangzan101.mika.mcp.ui.NetworkGuide.<anonymous> (McpScreen.kt:315)");
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getCode(), StringResources_androidKt.stringResource(R.string.mcp_network_config_step, composer2, 0), null, true, 0L, null, null, null, 0L, null, null, 0, StringResources_androidKt.stringResource(R.string.mcp_network_config_sub, composer2, 0), null, composer2, 3078, 0, 12276);
                    PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(536373589, true, new AnonymousClass1((str == null || computerAccessUi.getToken() == null || !(computerAccessUi.getServer() instanceof McpServerState.Listening)) ? false : true, function2, str, computerAccessUi, mutableState2), composer2, 54), composer2, 48, 1);
                    if (McpScreenKt.NetworkGuide$lambda$63(mutableState2)) {
                        McpRuntime.Companion companion = McpRuntime.INSTANCE;
                        String str3 = str;
                        if (str3 != null) {
                            strUrl = McpRuntime.INSTANCE.url(str3, computerAccessUi.getPort());
                            if (strUrl == null) {
                                strUrl = "<address>";
                            }
                        } else {
                            strUrl = "<address>";
                        }
                        McpScreenKt.CommandText(companion.clientConfig(strUrl, "<token>"), TestTagKt.testTag(Modifier.INSTANCE, "computer-config-preview"), composer2, 48, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_network_verify, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.NetworkGuide$lambda$71(computerAccessUi, z, function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String NetworkGuide$lambda$60(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean NetworkGuide$lambda$63(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkGuide$lambda$64(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkGuide$lambda$66$lambda$65(Function1 function1) {
        function1.invoke(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpScreenKt$NetworkGuide$3, reason: invalid class name */
    /* JADX INFO: compiled from: McpScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $address;
        final /* synthetic */ boolean $mcp;
        final /* synthetic */ MutableState<String> $selectedAddress$delegate;
        final /* synthetic */ ComputerAccessUi $ui;

        AnonymousClass3(ComputerAccessUi computerAccessUi, boolean z, String str, MutableState<String> mutableState) {
            this.$ui = computerAccessUi;
            this.$mcp = z;
            this.$address = str;
            this.$selectedAddress$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(String str, MutableState mutableState) {
            McpScreenKt.NetworkGuide$lambda$61(mutableState, str);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Failed to calculate best type for var: r0v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v2 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v5 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r17v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: char
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 5 more
            */
        public final void invoke(androidx.compose.foundation.layout.ColumnScope r25, androidx.compose.runtime.Composer r26, int r27) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.mcp.ui.McpScreenKt.AnonymousClass3.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void GuideStep(final String str, final String str2, final String str3, final Function0<Unit> function0, String str4, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        String str5;
        int i7;
        String str6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-171348615);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                if ((i & 384) == 0) {
                    if (composerStartRestartGroup.changed(str3)) {
                        i4 = 256;
                    } else {
                        i4 = 128;
                    }
                    i3 |= i4;
                }
                if ((i2 & 8) != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & CpioConstants.C_ISBLK) == 0) {
                        str5 = str4;
                        if (composerStartRestartGroup.changed(str5)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i6 != 0) {
                            str6 = null;
                        } else {
                            str6 = str5;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                        }
                        final String str7 = str6;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                invoke(columnScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                                }
                                RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                                composer2.startReplaceGroup(-13164395);
                                String str8 = str7;
                                if (str8 != null) {
                                    McpScreenKt.CommandText(str8, null, composer2, 0, 2);
                                }
                                composer2.endReplaceGroup();
                                final String str9 = str3;
                                final Function0<Unit> function1 = function0;
                                PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                            ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                        }
                                        ControlsKt.MikaButton(str9, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer2, 54), composer2, 48, 1);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str5 = str6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str8 = str5;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= CpioConstants.C_ISBLK;
                str5 = str4;
                if ((i3 & 9363) == 9362) {
                    if (i6 != 0) {
                        str6 = null;
                    } else {
                        str6 = str5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                    }
                    final String str9 = str6;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                            composer2.startReplaceGroup(-13164395);
                            String str10 = str9;
                            if (str10 != null) {
                                McpScreenKt.CommandText(str10, null, composer2, 0, 2);
                            }
                            composer2.endReplaceGroup();
                            final String str11 = str3;
                            final Function0<Unit> function1 = function0;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                        ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                    }
                                    ControlsKt.MikaButton(str11, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str6;
                } else {
                    if (i6 != 0) {
                        str6 = null;
                    } else {
                        str6 = str5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                    }
                    final String str10 = str6;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                            composer2.startReplaceGroup(-13164395);
                            String str11 = str10;
                            if (str11 != null) {
                                McpScreenKt.CommandText(str11, null, composer2, 0, 2);
                            }
                            composer2.endReplaceGroup();
                            final String str12 = str3;
                            final Function0<Unit> function1 = function0;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                        ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                    }
                                    ControlsKt.MikaButton(str12, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str11 = str5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    str5 = str4;
                    if (composerStartRestartGroup.changed(str5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    if (i6 != 0) {
                        str6 = null;
                    } else {
                        str6 = str5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                    }
                    final String str12 = str6;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                            composer2.startReplaceGroup(-13164395);
                            String str13 = str12;
                            if (str13 != null) {
                                McpScreenKt.CommandText(str13, null, composer2, 0, 2);
                            }
                            composer2.endReplaceGroup();
                            final String str14 = str3;
                            final Function0<Unit> function1 = function0;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                        ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                    }
                                    ControlsKt.MikaButton(str14, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str6;
                } else {
                    if (i6 != 0) {
                        str6 = null;
                    } else {
                        str6 = str5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                    }
                    final String str13 = str6;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                            composer2.startReplaceGroup(-13164395);
                            String str14 = str13;
                            if (str14 != null) {
                                McpScreenKt.CommandText(str14, null, composer2, 0, 2);
                            }
                            composer2.endReplaceGroup();
                            final String str15 = str3;
                            final Function0<Unit> function1 = function0;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                        ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                    }
                                    ControlsKt.MikaButton(str15, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str14 = str5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            str5 = str4;
            if ((i3 & 9363) == 9362) {
                if (i6 != 0) {
                    str6 = null;
                } else {
                    str6 = str5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                }
                final String str15 = str6;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                        }
                        RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                        composer2.startReplaceGroup(-13164395);
                        String str16 = str15;
                        if (str16 != null) {
                            McpScreenKt.CommandText(str16, null, composer2, 0, 2);
                        }
                        composer2.endReplaceGroup();
                        final String str17 = str3;
                        final Function0<Unit> function1 = function0;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                    ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                }
                                ControlsKt.MikaButton(str17, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str6;
            } else {
                if (i6 != 0) {
                    str6 = null;
                } else {
                    str6 = str5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                }
                final String str16 = str6;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                        }
                        RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                        composer2.startReplaceGroup(-13164395);
                        String str17 = str16;
                        if (str17 != null) {
                            McpScreenKt.CommandText(str17, null, composer2, 0, 2);
                        }
                        composer2.endReplaceGroup();
                        final String str18 = str3;
                        final Function0<Unit> function1 = function0;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                    ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                }
                                ControlsKt.MikaButton(str18, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str17 = str5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str17, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        if ((i2 & 4) != 0) {
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changed(str3)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    str5 = str4;
                    if (composerStartRestartGroup.changed(str5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    if (i6 != 0) {
                        str6 = null;
                    } else {
                        str6 = str5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                    }
                    final String str18 = str6;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                            composer2.startReplaceGroup(-13164395);
                            String str19 = str18;
                            if (str19 != null) {
                                McpScreenKt.CommandText(str19, null, composer2, 0, 2);
                            }
                            composer2.endReplaceGroup();
                            final String str110 = str3;
                            final Function0<Unit> function1 = function0;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                        ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                    }
                                    ControlsKt.MikaButton(str110, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str6;
                } else {
                    if (i6 != 0) {
                        str6 = null;
                    } else {
                        str6 = str5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                    }
                    final String str19 = str6;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                            }
                            RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                            composer2.startReplaceGroup(-13164395);
                            String str110 = str19;
                            if (str110 != null) {
                                McpScreenKt.CommandText(str110, null, composer2, 0, 2);
                            }
                            composer2.endReplaceGroup();
                            final String str111 = str3;
                            final Function0<Unit> function1 = function0;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                        ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                    }
                                    ControlsKt.MikaButton(str111, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str110 = str5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str110, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            str5 = str4;
            if ((i3 & 9363) == 9362) {
                if (i6 != 0) {
                    str6 = null;
                } else {
                    str6 = str5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                }
                final String str111 = str6;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                        }
                        RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                        composer2.startReplaceGroup(-13164395);
                        String str112 = str111;
                        if (str112 != null) {
                            McpScreenKt.CommandText(str112, null, composer2, 0, 2);
                        }
                        composer2.endReplaceGroup();
                        final String str113 = str3;
                        final Function0<Unit> function1 = function0;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                    ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                }
                                ControlsKt.MikaButton(str113, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str6;
            } else {
                if (i6 != 0) {
                    str6 = null;
                } else {
                    str6 = str5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                }
                final String str112 = str6;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                        }
                        RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                        composer2.startReplaceGroup(-13164395);
                        String str113 = str112;
                        if (str113 != null) {
                            McpScreenKt.CommandText(str113, null, composer2, 0, 2);
                        }
                        composer2.endReplaceGroup();
                        final String str114 = str3;
                        final Function0<Unit> function1 = function0;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                    ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                }
                                ControlsKt.MikaButton(str114, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str113 = str5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str113, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                str5 = str4;
                if (composerStartRestartGroup.changed(str5)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) == 9362) {
                if (i6 != 0) {
                    str6 = null;
                } else {
                    str6 = str5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                }
                final String str114 = str6;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                        }
                        RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                        composer2.startReplaceGroup(-13164395);
                        String str115 = str114;
                        if (str115 != null) {
                            McpScreenKt.CommandText(str115, null, composer2, 0, 2);
                        }
                        composer2.endReplaceGroup();
                        final String str116 = str3;
                        final Function0<Unit> function1 = function0;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                    ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                }
                                ControlsKt.MikaButton(str116, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str6;
            } else {
                if (i6 != 0) {
                    str6 = null;
                } else {
                    str6 = str5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
                }
                final String str115 = str6;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                        }
                        RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                        composer2.startReplaceGroup(-13164395);
                        String str116 = str115;
                        if (str116 != null) {
                            McpScreenKt.CommandText(str116, null, composer2, 0, 2);
                        }
                        composer2.endReplaceGroup();
                        final String str117 = str3;
                        final Function0<Unit> function1 = function0;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                    ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                                }
                                ControlsKt.MikaButton(str117, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str116 = str5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str116, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        str5 = str4;
        if ((i3 & 9363) == 9362) {
            if (i6 != 0) {
                str6 = null;
            } else {
                str6 = str5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
            }
            final String str117 = str6;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i8 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                    }
                    RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                    composer2.startReplaceGroup(-13164395);
                    String str118 = str117;
                    if (str118 != null) {
                        McpScreenKt.CommandText(str118, null, composer2, 0, 2);
                    }
                    composer2.endReplaceGroup();
                    final String str119 = str3;
                    final Function0<Unit> function1 = function0;
                    PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                            }
                            ControlsKt.MikaButton(str119, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str6;
        } else {
            if (i6 != 0) {
                str6 = null;
            } else {
                str6 = str5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-171348615, i3, -1, "com.wangzan101.mika.mcp.ui.GuideStep (McpScreen.kt:334)");
            }
            final String str118 = str6;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134091764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i8) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i8 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-134091764, i8, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous> (McpScreen.kt:336)");
                    }
                    RowsKt.m9161ListRowkE2Emc(null, str, str2, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 3078, 0, 16368);
                    composer2.startReplaceGroup(-13164395);
                    String str119 = str118;
                    if (str119 != null) {
                        McpScreenKt.CommandText(str119, null, composer2, 0, 2);
                    }
                    composer2.endReplaceGroup();
                    final String str1110 = str3;
                    final Function0<Unit> function1 = function0;
                    PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-19994149, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt.GuideStep.1.1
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
                                ComposerKt.traceEventStart(-19994149, i9, -1, "com.wangzan101.mika.mcp.ui.GuideStep.<anonymous>.<anonymous> (McpScreen.kt:338)");
                            }
                            ControlsKt.MikaButton(str1110, function1, null, null, ButtonSize.Small, false, composer3, CpioConstants.C_ISBLK, 44);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str119 = str5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.GuideStep$lambda$72(str, str2, str3, function0, str119, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00df  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void CommandText(final String text, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        Modifier modifier3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(-519590757);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-519590757, i4, -1, "com.wangzan101.mika.mcp.ui.CommandText (McpScreen.kt:343)");
                }
                Modifier modifier4 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(text, PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, i4 & 14, 1572864, 65464);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return McpScreenKt.CommandText$lambda$73(text, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 19) == 18) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-519590757, i4, -1, "com.wangzan101.mika.mcp.ui.CommandText (McpScreen.kt:343)");
            }
            Modifier modifier5 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, i4 & 14, 1572864, 65464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-519590757, i4, -1, "com.wangzan101.mika.mcp.ui.CommandText (McpScreen.kt:343)");
            }
            Modifier modifier6 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, i4 & 14, 1572864, 65464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier6;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpScreenKt.CommandText$lambda$73(text, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String clock(long j) {
        String str = DateTimeFormatter.ofPattern("HH:mm:ss").format(Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copy(Context context, String str) {
        ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("Mika", str));
        Toast.makeText(context, context.getString(R.string.mcp_copied), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpScreen$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean McpScreen$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RelayConfig McpScreen$lambda$2(State<RelayConfig> state) {
        return state.getValue();
    }

    private static final RelayState McpScreen$lambda$3(State<? extends RelayState> state) {
        return state.getValue();
    }

    private static final McpServerState McpScreen$lambda$5(State<? extends McpServerState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpScreen$lambda$14(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PortDialog$lambda$44(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NetworkGuide$lambda$61(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
