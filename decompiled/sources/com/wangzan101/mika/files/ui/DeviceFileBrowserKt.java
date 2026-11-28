package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.CheckboxDefaults;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.AttachmentLimits;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.workspace.DeviceFileEntry;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.DeviceDirectoryStore;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.task.AndroidDeviceFiles;
import com.wangzan101.mika.task.DeviceImportRecord;
import com.wangzan101.mika.task.DeviceImportStore;
import com.wangzan101.mika.ui.components.ActivitySizedDialogKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.KeyboardDismissKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a.\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u001c\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0000\u001a+\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0001¢\u0006\u0002\u0010\u0012\u001a\u0085\u0001\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u001526\b\u0002\u0010\u0016\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0018\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00172\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00012\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0004\u0012\u00020\f0\u001f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0001¢\u0006\u0002\u0010 \u001a\u0099\u0001\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u001526\b\u0002\u0010\u0016\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0018\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00172\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00012\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0004\u0012\u00020\f0\u001f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0001¢\u0006\u0002\u0010&\u001a1\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0003¢\u0006\u0002\u0010,\u001aE\u0010-\u001a\u00020\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010/\u001a\u00020)2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f0\u001fH\u0003¢\u0006\u0002\u00102\u001a3\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020)2\u0006\u0010/\u001a\u00020)2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0003¢\u0006\u0002\u00107\u001a\r\u00108\u001a\u00020\fH\u0003¢\u0006\u0002\u00109\u001aW\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010\u00052\u0006\u0010=\u001a\u00020)2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u001f2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0003¢\u0006\u0002\u0010A\u001aO\u0010B\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010E\u001a\u00020)2\u0006\u0010/\u001a\u00020)2\u0006\u0010F\u001a\u00020)2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0003¢\u0006\u0002\u0010G\u001a\r\u0010H\u001a\u00020\fH\u0003¢\u0006\u0002\u00109\u001a-\u0010I\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00012\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020%H\u0003¢\u0006\u0002\u0010M\u001a9\u0010N\u001a\u00020\f2\u0006\u0010O\u001a\u00020#2\u0006\u0010=\u001a\u00020)2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0003¢\u0006\u0002\u0010R¨\u0006S²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0001X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002²\u0006\u0010\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u008a\u008e\u0002²\u0006\u0010\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u008a\u008e\u0002²\u0006\f\u0010U\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020)X\u008a\u008e\u0002²\u0006\u0016\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aX\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020)X\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020)X\u008a\u008e\u0002²\u0006\u0010\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u00020)X\u008a\u008e\u0002"}, d2 = {"crumbsIntoDirectory", "", "Lcom/wangzan101/mika/files/ui/DeviceBreadcrumb;", "currentCrumbs", "currentPath", "", "entry", "Lcom/wangzan101/mika/core/workspace/DeviceFileEntry;", "relativeSubdir", "entryPath", "rootPath", "DeviceFileBrowser", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", TerminalActivity.EXTRA_CONVERSATION, "onClose", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DeviceFileBrowserDialog", "files", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilesPort;", "loadRootDescriptions", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "", "records", "Lcom/wangzan101/mika/task/DeviceImportRecord;", "onAddSelected", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilesPort;Lkotlin/jvm/functions/Function2;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DeviceFileBrowserScreen", "backSignal", "", "safeAreaModifier", "Landroidx/compose/ui/Modifier;", "(Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilesPort;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DeviceBrowserTopBar", "showHistory", "", "onBack", "onToggleHistory", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DeviceBreadcrumbBar", "crumbs", PocketGuardManager.ENABLED, "onSelectRoot", "onSelectIndex", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BreadcrumbChip", "label", "current", "onClick", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BreadcrumbSeparator", "(Landroidx/compose/runtime/Composer;I)V", "DeviceSearchBar", SearchIntents.EXTRA_QUERY, "activeQuery", "loading", "onQueryChange", "onSearch", "onClear", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DeviceEntryRow", "subtitle", "locationHint", UiStates.SELECTED, "divider", "(Lcom/wangzan101/mika/core/workspace/DeviceFileEntry;Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FolderTile", "DeviceImportHistoryBody", "dateFormatter", "Ljava/text/DateFormat;", "modifier", "(Ljava/util/List;Ljava/text/DateFormat;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DeviceBrowserBottomBar", "selectedCount", "onCancel", "onAdd", "(IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "entries", "cursor", "rootDescriptions", "error", "request", "append", "truncated"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceFileBrowserKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbChip$lambda$76(String str, boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        BreadcrumbChip(str, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbSeparator$lambda$77(int i, Composer composer, int i2) {
        BreadcrumbSeparator(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceBreadcrumbBar$lambda$74(List list, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        DeviceBreadcrumbBar(list, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceBrowserBottomBar$lambda$107(int i, boolean z, Function0 function0, Function0 function1, int i2, Composer composer, int i3) {
        DeviceBrowserBottomBar(i, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceBrowserTopBar$lambda$68(boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        DeviceBrowserTopBar(z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceEntryRow$lambda$91(DeviceFileEntry deviceFileEntry, String str, String str2, boolean z, boolean z2, boolean z3, Function0 function0, int i, Composer composer, int i2) {
        DeviceEntryRow(deviceFileEntry, str, str2, z, z2, z3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceFileBrowser$lambda$14(ChatViewModel chatViewModel, String str, Function0 function0, int i, Composer composer, int i2) {
        DeviceFileBrowser(chatViewModel, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceFileBrowserDialog$lambda$21(DeviceFilesPort deviceFilesPort, Function2 function2, List list, Function1 function1, Function0 function0, int i, int i2, Composer composer, int i3) {
        DeviceFileBrowserDialog(deviceFilesPort, function2, list, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceFileBrowserScreen$lambda$65(DeviceFilesPort deviceFilesPort, Function2 function2, List list, int i, Modifier modifier, Function1 function1, Function0 function0, int i2, int i3, Composer composer, int i4) {
        DeviceFileBrowserScreen(deviceFilesPort, function2, list, i, modifier, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceImportHistoryBody$lambda$102(List list, DateFormat dateFormat, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DeviceImportHistoryBody(list, dateFormat, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceSearchBar$lambda$83(String str, String str2, boolean z, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        DeviceSearchBar(str, str2, z, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderTile$lambda$93(int i, Composer composer, int i2) {
        FolderTile(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<DeviceBreadcrumb> crumbsIntoDirectory(List<DeviceBreadcrumb> currentCrumbs, String str, DeviceFileEntry entry) {
        Intrinsics.checkNotNullParameter(currentCrumbs, "currentCrumbs");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (str == null) {
            return CollectionsKt.plus((Collection<? extends DeviceBreadcrumb>) currentCrumbs, new DeviceBreadcrumb(entry.getName(), entry.getPath()));
        }
        String strTrimEnd = StringsKt.trimEnd(str, IOUtils.DIR_SEPARATOR_UNIX);
        if (!StringsKt.startsWith$default(entry.getPath(), strTrimEnd + "/", false, 2, (Object) null)) {
            return CollectionsKt.plus((Collection<? extends DeviceBreadcrumb>) currentCrumbs, new DeviceBreadcrumb(entry.getName(), entry.getPath()));
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trimStart(StringsKt.removePrefix(entry.getPath(), (CharSequence) strTrimEnd), IOUtils.DIR_SEPARATOR_UNIX), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return currentCrumbs;
        }
        List<DeviceBreadcrumb> list = currentCrumbs;
        ArrayList<String> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (String str2 : arrayList3) {
            strTrimEnd = ((Object) strTrimEnd) + "/" + str2;
            arrayList4.add(new DeviceBreadcrumb(str2, strTrimEnd));
        }
        return CollectionsKt.plus((Collection) list, (Iterable) arrayList4);
    }

    public static final String relativeSubdir(String entryPath, String str) {
        Intrinsics.checkNotNullParameter(entryPath, "entryPath");
        if (str == null) {
            return null;
        }
        String strTrimEnd = StringsKt.trimEnd(str, IOUtils.DIR_SEPARATOR_UNIX);
        String strSubstringBeforeLast = StringsKt.substringBeforeLast(entryPath, IOUtils.DIR_SEPARATOR_UNIX, "");
        if (!Intrinsics.areEqual(strSubstringBeforeLast, strTrimEnd) && !StringsKt.startsWith$default(strSubstringBeforeLast, strTrimEnd + "/", false, 2, (Object) null)) {
            return null;
        }
        String strTrimStart = StringsKt.trimStart(StringsKt.removePrefix(strSubstringBeforeLast, (CharSequence) strTrimEnd), IOUtils.DIR_SEPARATOR_UNIX);
        if (strTrimStart.length() > 0) {
            return strTrimStart;
        }
        return null;
    }

    public static final void DeviceFileBrowser(final ChatViewModel vm, final String conversationId, final Function0<Unit> onClose, Composer composer, int i) {
        DeviceImportStore deviceImportStore;
        DeviceDirectoryStore deviceDirectoryStore;
        Composer composer2;
        Composer composer3;
        final int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1410033769);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(conversationId) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClose) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1410033769, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowser (DeviceFileBrowser.kt:124)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context applicationContext = ((Context) objConsume).getApplicationContext();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(applicationContext);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                DeviceDirectoryStore.Companion companion = DeviceDirectoryStore.INSTANCE;
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue = companion.get(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            DeviceDirectoryStore deviceDirectoryStore2 = (DeviceDirectoryStore) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(applicationContext);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                DeviceImportStore.Companion companion2 = DeviceImportStore.INSTANCE;
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue2 = companion2.get(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            DeviceImportStore deviceImportStore2 = (DeviceImportStore) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(applicationContext);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                PhoneServices.Companion companion3 = PhoneServices.INSTANCE;
                Intrinsics.checkNotNull(applicationContext);
                deviceImportStore = deviceImportStore2;
                deviceDirectoryStore = deviceDirectoryStore2;
                AndroidDeviceFiles androidDeviceFiles = new AndroidDeviceFiles(companion3.of(applicationContext).getHub(), new SandboxDirs(applicationContext), new AndroidSandbox(applicationContext, SandboxState.INSTANCE.get(applicationContext), null, 4, null), deviceDirectoryStore, deviceImportStore, WorkspaceResolver.INSTANCE.resolver(applicationContext), null, new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceFileBrowserKt.DeviceFileBrowser$lambda$6$lambda$5(applicationContext);
                    }
                }, 64, null);
                composerStartRestartGroup.updateRememberedValue(androidDeviceFiles);
                objRememberedValue3 = androidDeviceFiles;
            } else {
                deviceImportStore = deviceImportStore2;
                deviceDirectoryStore = deviceDirectoryStore2;
            }
            final AndroidDeviceFiles androidDeviceFiles2 = (AndroidDeviceFiles) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            DeviceImportStore deviceImportStore3 = deviceImportStore;
            boolean zChanged4 = composerStartRestartGroup.changed(deviceImportStore3);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = FlowKt.m11289catch(deviceImportStore3.recordsFlow(), new DeviceFileBrowserKt$DeviceFileBrowser$records$2$1(null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState((Flow) objRememberedValue4, CollectionsKt.emptyList(), null, composerStartRestartGroup, 48, 2);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i5 = i4 & 112;
            boolean zChanged5 = composerStartRestartGroup.changed(applicationContext) | (i5 == 32);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                WorkspaceResolver.Companion companion4 = WorkspaceResolver.INSTANCE;
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue5 = companion4.resolveFor(applicationContext, conversationId).getWire();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            String str = (String) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            AndroidDeviceFiles androidDeviceFiles3 = androidDeviceFiles2;
            composerStartRestartGroup.startReplaceGroup(5004770);
            DeviceDirectoryStore deviceDirectoryStore3 = deviceDirectoryStore;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(deviceDirectoryStore3);
            DeviceFileBrowserKt$DeviceFileBrowser$1$1 deviceFileBrowserKt$DeviceFileBrowser$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || deviceFileBrowserKt$DeviceFileBrowser$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                deviceFileBrowserKt$DeviceFileBrowser$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowser$1$1(deviceDirectoryStore3, null);
                composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowser$1$1RememberedValue);
            }
            Function2 function2 = (Function2) deviceFileBrowserKt$DeviceFileBrowser$1$1RememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            List<DeviceImportRecord> listDeviceFileBrowser$lambda$8 = DeviceFileBrowser$lambda$8(stateCollectAsState);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDeviceFileBrowser$lambda$8) {
                if (Intrinsics.areEqual(((DeviceImportRecord) obj).getWorkspaceId(), str)) {
                    arrayList.add(obj);
                }
            }
            List listAsReversed = CollectionsKt.asReversed(arrayList);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(applicationContext) | composerStartRestartGroup.changedInstance(vm) | (i5 == 32) | composerStartRestartGroup.changedInstance(androidDeviceFiles2) | ((i4 & 896) == 256);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                composer2 = composerStartRestartGroup;
                Function1 function1 = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DeviceFileBrowserKt.DeviceFileBrowser$lambda$13$lambda$12(applicationContext, vm, conversationId, androidDeviceFiles2, onClose, (List) obj2);
                    }
                };
                composer2.updateRememberedValue(function1);
                objRememberedValue6 = function1;
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            composer3 = composer2;
            i2 = i;
            function0 = onClose;
            DeviceFileBrowserDialog(androidDeviceFiles3, function2, listAsReversed, (Function1) objRememberedValue6, onClose, composer2, 57344 & (i4 << 6), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
            i2 = i;
            function0 = onClose;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DeviceFileBrowserKt.DeviceFileBrowser$lambda$14(vm, conversationId, function0, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachmentLimits DeviceFileBrowser$lambda$6$lambda$5(Context context) {
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Intrinsics.checkNotNull(context);
        return companion.get(context).attachmentLimits();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceFileBrowser$lambda$13$lambda$12(Context context, ChatViewModel chatViewModel, String str, AndroidDeviceFiles androidDeviceFiles, Function0 function0, List selectedPaths) {
        Intrinsics.checkNotNullParameter(selectedPaths, "selectedPaths");
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Intrinsics.checkNotNull(context);
        if (companion.get(context).deviceFiles()) {
            chatViewModel.importDeviceAttachments$app_release(str, selectedPaths, new DeviceFileBrowserKt$DeviceFileBrowser$3$1$1(androidDeviceFiles));
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8 A[PHI: r1 r2
  0x00f8: PHI (r1v27 int) = (r1v17 int), (r1v16 int), (r1v28 int) binds: [B:75:0x00ef, B:67:0x00c5, B:68:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r2v15 kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>>, ? extends java.lang.Object>) = 
  (r2v3 kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>>, ? extends java.lang.Object>)
  (r2v2 kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>>, ? extends java.lang.Object>)
  (r2v2 kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>>, ? extends java.lang.Object>)
 binds: [B:75:0x00ef, B:67:0x00c5, B:68:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x0138  */
    /* JADX WARN: Code duplicated, block: B:89:0x0170  */
    /* JADX WARN: Code duplicated, block: B:93:0x017b  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void DeviceFileBrowserDialog(final DeviceFilesPort files, Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function2, List<DeviceImportRecord> list, final Function1<? super List<String>, Unit> onAddSelected, final Function0<Unit> onClose, Composer composer, final int i, final int i2) {
        int i3;
        final Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function3;
        List<DeviceImportRecord> list2;
        int i4;
        int i5;
        Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function4;
        List<DeviceImportRecord> listEmptyList;
        DeviceFileBrowserKt$DeviceFileBrowserDialog$1$1 deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue;
        Object objRememberedValue;
        final MutableIntState mutableIntState;
        Object objRememberedValue2;
        final List<DeviceImportRecord> list3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(onAddSelected, "onAddSelected");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(306272670);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(files) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                function3 = function2;
                int i6 = composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
                i3 |= i6;
            } else {
                function3 = function2;
            }
            i3 |= i6;
        } else {
            function3 = function2;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                list2 = list;
                i3 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onAddSelected)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changedInstance(onClose)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                } else {
                    if ((i2 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserDialog$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i3 &= -113;
                    }
                    if (i7 != 0) {
                        function4 = function3;
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(306272670, i3, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog (DeviceFileBrowser.kt:167)");
                    }
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$20$lambda$19(mutableIntState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    final Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function5 = function4;
                    final List<DeviceImportRecord> list4 = listEmptyList;
                    ActivitySizedDialogKt.ActivitySizedDialog((Function0) objRememberedValue2, false, ComposableLambdaKt.rememberComposableLambda(-519130172, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt.DeviceFileBrowserDialog.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer2, Integer num) {
                            invoke(modifier, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Modifier safeArea, Composer composer2, int i8) {
                            int i9;
                            Intrinsics.checkNotNullParameter(safeArea, "safeArea");
                            if ((i8 & 6) == 0) {
                                i9 = (composer2.changed(safeArea) ? 4 : 2) | i8;
                            } else {
                                i9 = i8;
                            }
                            if ((i9 & 19) == 18 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-519130172, i9, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog.<anonymous> (DeviceFileBrowser.kt:170)");
                            }
                            DeviceFileBrowserKt.DeviceFileBrowserScreen(files, function5, list4, DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$17(mutableIntState), safeArea, onAddSelected, onClose, composer2, (i9 << 12) & 57344, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function4;
                    list3 = listEmptyList;
                }
                function4 = function3;
                listEmptyList = list2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(306272670, i3, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog (DeviceFileBrowser.kt:167)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableIntState = (MutableIntState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$20$lambda$19(mutableIntState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                final Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function6 = function4;
                final List<DeviceImportRecord> list5 = listEmptyList;
                ActivitySizedDialogKt.ActivitySizedDialog((Function0) objRememberedValue2, false, ComposableLambdaKt.rememberComposableLambda(-519130172, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt.DeviceFileBrowserDialog.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer2, Integer num) {
                        invoke(modifier, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Modifier safeArea, Composer composer2, int i8) {
                        int i9;
                        Intrinsics.checkNotNullParameter(safeArea, "safeArea");
                        if ((i8 & 6) == 0) {
                            i9 = (composer2.changed(safeArea) ? 4 : 2) | i8;
                        } else {
                            i9 = i8;
                        }
                        if ((i9 & 19) == 18 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-519130172, i9, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog.<anonymous> (DeviceFileBrowser.kt:170)");
                        }
                        DeviceFileBrowserKt.DeviceFileBrowserScreen(files, function6, list5, DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$17(mutableIntState), safeArea, onAddSelected, onClose, composer2, (i9 << 12) & 57344, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 438, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function4;
                list3 = listEmptyList;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                list3 = list2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$21(files, function3, list3, onAddSelected, onClose, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        list2 = list;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(onAddSelected)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (composerStartRestartGroup.changedInstance(onClose)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if ((i3 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if ((i2 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserDialog$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i3 &= -113;
                }
                if (i7 != 0) {
                    function4 = function3;
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    function4 = function3;
                    listEmptyList = list2;
                }
            } else {
                if ((i2 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserDialog$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i3 &= -113;
                }
                if (i7 != 0) {
                    function4 = function3;
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    function4 = function3;
                    listEmptyList = list2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(306272670, i3, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog (DeviceFileBrowser.kt:167)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$20$lambda$19(mutableIntState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function7 = function4;
            final List<DeviceImportRecord> list6 = listEmptyList;
            ActivitySizedDialogKt.ActivitySizedDialog((Function0) objRememberedValue2, false, ComposableLambdaKt.rememberComposableLambda(-519130172, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt.DeviceFileBrowserDialog.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer2, Integer num) {
                    invoke(modifier, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Modifier safeArea, Composer composer2, int i8) {
                    int i9;
                    Intrinsics.checkNotNullParameter(safeArea, "safeArea");
                    if ((i8 & 6) == 0) {
                        i9 = (composer2.changed(safeArea) ? 4 : 2) | i8;
                    } else {
                        i9 = i8;
                    }
                    if ((i9 & 19) == 18 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-519130172, i9, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog.<anonymous> (DeviceFileBrowser.kt:170)");
                    }
                    DeviceFileBrowserKt.DeviceFileBrowserScreen(files, function7, list6, DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$17(mutableIntState), safeArea, onAddSelected, onClose, composer2, (i9 << 12) & 57344, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function4;
            list3 = listEmptyList;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if ((i2 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserDialog$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i3 &= -113;
                }
                if (i7 != 0) {
                    function4 = function3;
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    function4 = function3;
                    listEmptyList = list2;
                }
            } else {
                if ((i2 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserDialog$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserDialog$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i3 &= -113;
                }
                if (i7 != 0) {
                    function4 = function3;
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    function4 = function3;
                    listEmptyList = list2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(306272670, i3, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog (DeviceFileBrowser.kt:167)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$20$lambda$19(mutableIntState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function8 = function4;
            final List<DeviceImportRecord> list7 = listEmptyList;
            ActivitySizedDialogKt.ActivitySizedDialog((Function0) objRememberedValue2, false, ComposableLambdaKt.rememberComposableLambda(-519130172, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt.DeviceFileBrowserDialog.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer2, Integer num) {
                    invoke(modifier, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Modifier safeArea, Composer composer2, int i8) {
                    int i9;
                    Intrinsics.checkNotNullParameter(safeArea, "safeArea");
                    if ((i8 & 6) == 0) {
                        i9 = (composer2.changed(safeArea) ? 4 : 2) | i8;
                    } else {
                        i9 = i8;
                    }
                    if ((i9 & 19) == 18 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-519130172, i9, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserDialog.<anonymous> (DeviceFileBrowser.kt:170)");
                    }
                    DeviceFileBrowserKt.DeviceFileBrowserScreen(files, function8, list7, DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$17(mutableIntState), safeArea, onAddSelected, onClose, composer2, (i9 << 12) & 57344, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function4;
            list3 = listEmptyList;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.DeviceFileBrowserDialog$lambda$21(files, function3, list3, onAddSelected, onClose, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DeviceFileBrowserDialog$lambda$17(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceFileBrowserDialog$lambda$20$lambda$19(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(DeviceFileBrowserDialog$lambda$17(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0130  */
    /* JADX WARN: Code duplicated, block: B:103:0x0143  */
    /* JADX WARN: Code duplicated, block: B:104:0x0148  */
    /* JADX WARN: Code duplicated, block: B:106:0x014b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x016b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0178  */
    /* JADX WARN: Code duplicated, block: B:116:0x0196  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:130:0x020d  */
    /* JADX WARN: Code duplicated, block: B:133:0x022f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0251  */
    /* JADX WARN: Code duplicated, block: B:139:0x0274  */
    /* JADX WARN: Code duplicated, block: B:140:0x027d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0294  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:152:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:153:0x0306  */
    /* JADX WARN: Code duplicated, block: B:156:0x031d  */
    /* JADX WARN: Code duplicated, block: B:159:0x033a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0349  */
    /* JADX WARN: Code duplicated, block: B:163:0x0361  */
    /* JADX WARN: Code duplicated, block: B:166:0x0380  */
    /* JADX WARN: Code duplicated, block: B:167:0x0382  */
    /* JADX WARN: Code duplicated, block: B:170:0x038b  */
    /* JADX WARN: Code duplicated, block: B:171:0x038d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0396  */
    /* JADX WARN: Code duplicated, block: B:176:0x039e  */
    /* JADX WARN: Code duplicated, block: B:179:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:183:0x0402  */
    /* JADX WARN: Code duplicated, block: B:186:0x0481  */
    /* JADX WARN: Code duplicated, block: B:190:0x0492  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    /* JADX WARN: Code duplicated, block: B:96:0x011d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    public static final void DeviceFileBrowserScreen(final DeviceFilesPort files, Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function2, List<DeviceImportRecord> list, int i, Modifier modifier, final Function1<? super List<String>, Unit> onAddSelected, final Function0<Unit> onClose, Composer composer, final int i2, final int i3) {
        int i4;
        Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function3;
        List<DeviceImportRecord> list2;
        int i5;
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        int i9;
        List<DeviceImportRecord> listEmptyList;
        Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function4;
        List<DeviceImportRecord> list3;
        Modifier modifierImePadding;
        int i10;
        DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1 deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
        Object objRememberedValue;
        MutableState mutableState;
        DeviceBreadcrumb deviceBreadcrumb;
        String path;
        Object objRememberedValue2;
        int i11;
        MutableState mutableState2;
        Object objRememberedValue3;
        MutableState mutableState3;
        Object objRememberedValue4;
        MutableState mutableState4;
        Object objRememberedValue5;
        MutableState mutableState5;
        Object objRememberedValue6;
        MutableState mutableState6;
        Object objRememberedValue7;
        boolean z;
        MutableIntState mutableIntState;
        Object objRememberedValue8;
        MutableState mutableState7;
        Object objRememberedValue9;
        Object objRememberedValue10;
        MutableState mutableState8;
        Object objRememberedValue11;
        int i12;
        MutableState mutableState9;
        Object objRememberedValue12;
        MutableState mutableState10;
        Object objRememberedValue13;
        boolean z2;
        MutableState mutableState11;
        Object objRememberedValue14;
        boolean z3;
        boolean z4;
        boolean z5;
        DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1 deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue;
        boolean zChanged;
        DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1 deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue;
        Composer composer2;
        final List<DeviceImportRecord> list4;
        final int i13;
        final Modifier modifier3;
        final Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(onAddSelected, "onAddSelected");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(1506010852);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(files) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                function3 = function2;
                int i14 = composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
                i4 |= i14;
            } else {
                function3 = function2;
            }
            i4 |= i14;
        } else {
            function3 = function2;
        }
        int i15 = i3 & 4;
        if (i15 == 0) {
            if ((i2 & 384) == 0) {
                list2 = list;
                i4 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    i6 = i;
                    if (composerStartRestartGroup.changed(i6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if ((i3 & 16) == 0) {
                        modifier2 = modifier;
                        int i16 = composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
                        i4 |= i16;
                    } else {
                        modifier2 = modifier;
                    }
                    i4 |= i16;
                } else {
                    modifier2 = modifier;
                }
                if ((i3 & 32) != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onAddSelected)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((i3 & 64) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClose)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                if ((599187 & i4) == 599186 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                        function4 = function3;
                        list3 = list2;
                    } else {
                        if ((i3 & 2) != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                                composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                            }
                            function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                            composerStartRestartGroup.endReplaceGroup();
                            i4 &= -113;
                        }
                        if (i15 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            function4 = function3;
                            list3 = listEmptyList;
                            modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                            i10 = i6;
                        } else {
                            function4 = function3;
                            list3 = listEmptyList;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
                        }
                        MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
                        if (deviceBreadcrumb != null) {
                            path = deviceBreadcrumb.getPath();
                        } else {
                            path = null;
                        }
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            i11 = 2;
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            i11 = 2;
                        }
                        mutableState2 = (MutableState) objRememberedValue2;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        mutableState3 = (MutableState) objRememberedValue3;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        mutableState4 = (MutableState) objRememberedValue4;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        mutableState5 = (MutableState) objRememberedValue5;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        mutableState6 = (MutableState) objRememberedValue6;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            z = false;
                            objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        } else {
                            z = false;
                        }
                        mutableIntState = (MutableIntState) objRememberedValue7;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        mutableState7 = (MutableState) objRememberedValue8;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                        }
                        MutableState mutableState12 = (MutableState) objRememberedValue9;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        mutableState8 = (MutableState) objRememberedValue10;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            i12 = 2;
                            objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        } else {
                            i12 = 2;
                        }
                        mutableState9 = (MutableState) objRememberedValue11;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        }
                        mutableState10 = (MutableState) objRememberedValue12;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            z2 = false;
                            objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                        } else {
                            z2 = false;
                        }
                        mutableState11 = (MutableState) objRememberedValue13;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        DateFormat dateFormat = (DateFormat) objRememberedValue14;
                        composerStartRestartGroup.endReplaceGroup();
                        Integer numValueOf = Integer.valueOf(i10);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((i4 & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((3670016 & i4) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        z5 = z3 | z4;
                        deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z5 || deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
                        Integer numValueOf2 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            composer2 = composerStartRestartGroup;
                            deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                            composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                        } else {
                            composer2 = composerStartRestartGroup;
                        }
                        composer2.endReplaceGroup();
                        String str = path;
                        EffectsKt.LaunchedEffect(str, numValueOf2, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
                        SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat, str, colors, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState12, mutableState5), composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        list4 = list3;
                        i13 = i10;
                        modifier3 = modifierImePadding;
                        function5 = function4;
                    }
                    i10 = i6;
                    modifierImePadding = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
                    }
                    MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
                    if (deviceBreadcrumb != null) {
                        path = deviceBreadcrumb.getPath();
                    } else {
                        path = null;
                    }
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        i11 = 2;
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        i11 = 2;
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        z = false;
                        objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        z = false;
                    }
                    mutableIntState = (MutableIntState) objRememberedValue7;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    MutableState mutableState13 = (MutableState) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    mutableState8 = (MutableState) objRememberedValue10;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        i12 = 2;
                        objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        i12 = 2;
                    }
                    mutableState9 = (MutableState) objRememberedValue11;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    mutableState10 = (MutableState) objRememberedValue12;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        z2 = false;
                        objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        z2 = false;
                    }
                    mutableState11 = (MutableState) objRememberedValue13;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    DateFormat dateFormat2 = (DateFormat) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    Integer numValueOf3 = Integer.valueOf(i10);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((i4 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((3670016 & i4) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    z5 = z3 | z4;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z5) {
                        deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                    } else {
                        deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
                    Integer numValueOf4 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        composer2 = composerStartRestartGroup;
                        deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                        composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                    } else {
                        composer2 = composerStartRestartGroup;
                        deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                        composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    String str2 = path;
                    EffectsKt.LaunchedEffect(str2, numValueOf4, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
                    SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat2, str2, colors2, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState13, mutableState5), composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list4 = list3;
                    i13 = i10;
                    modifier3 = modifierImePadding;
                    function5 = function4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function5 = function3;
                    list4 = list2;
                    i13 = i6;
                    modifier3 = modifier2;
                    composer2 = composerStartRestartGroup;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$65(files, function5, list4, i13, modifier3, onAddSelected, onClose, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            i6 = i;
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                    }
                    i4 |= i16;
                } else {
                    modifier2 = modifier;
                }
                i4 |= i16;
            } else {
                modifier2 = modifier;
            }
            if ((i3 & 32) != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onAddSelected)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((i3 & 64) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(onClose)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            if ((599187 & i4) == 599186) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
                }
                MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
                if (deviceBreadcrumb != null) {
                    path = deviceBreadcrumb.getPath();
                } else {
                    path = null;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    i11 = 2;
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    i11 = 2;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    z = false;
                    objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    z = false;
                }
                mutableIntState = (MutableIntState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                MutableState mutableState14 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState8 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    i12 = 2;
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    i12 = 2;
                }
                mutableState9 = (MutableState) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                mutableState10 = (MutableState) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    z2 = false;
                    objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    z2 = false;
                }
                mutableState11 = (MutableState) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                DateFormat dateFormat3 = (DateFormat) objRememberedValue14;
                composerStartRestartGroup.endReplaceGroup();
                Integer numValueOf5 = Integer.valueOf(i10);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i4 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((3670016 & i4) == 1048576) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                z5 = z3 | z4;
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z5) {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                } else {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
                Integer numValueOf6 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                } else {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                }
                composer2.endReplaceGroup();
                String str3 = path;
                EffectsKt.LaunchedEffect(str3, numValueOf6, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
                SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat3, str3, colors3, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState14, mutableState5), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = list3;
                i13 = i10;
                modifier3 = modifierImePadding;
                function5 = function4;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
                }
                MikaColors colors4 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
                if (deviceBreadcrumb != null) {
                    path = deviceBreadcrumb.getPath();
                } else {
                    path = null;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    i11 = 2;
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    i11 = 2;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    z = false;
                    objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    z = false;
                }
                mutableIntState = (MutableIntState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                MutableState mutableState15 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState8 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    i12 = 2;
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    i12 = 2;
                }
                mutableState9 = (MutableState) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                mutableState10 = (MutableState) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    z2 = false;
                    objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    z2 = false;
                }
                mutableState11 = (MutableState) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                DateFormat dateFormat4 = (DateFormat) objRememberedValue14;
                composerStartRestartGroup.endReplaceGroup();
                Integer numValueOf7 = Integer.valueOf(i10);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i4 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((3670016 & i4) == 1048576) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                z5 = z3 | z4;
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z5) {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                } else {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
                Integer numValueOf8 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                } else {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                }
                composer2.endReplaceGroup();
                String str4 = path;
                EffectsKt.LaunchedEffect(str4, numValueOf8, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
                SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat4, str4, colors4, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState15, mutableState5), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = list3;
                i13 = i10;
                modifier3 = modifierImePadding;
                function5 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$65(files, function5, list4, i13, modifier3, onAddSelected, onClose, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        list2 = list;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                i6 = i;
                if (composerStartRestartGroup.changed(i6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                    }
                    i4 |= i16;
                } else {
                    modifier2 = modifier;
                }
                i4 |= i16;
            } else {
                modifier2 = modifier;
            }
            if ((i3 & 32) != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onAddSelected)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((i3 & 64) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(onClose)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            if ((599187 & i4) == 599186) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
                }
                MikaColors colors5 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
                if (deviceBreadcrumb != null) {
                    path = deviceBreadcrumb.getPath();
                } else {
                    path = null;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    i11 = 2;
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    i11 = 2;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    z = false;
                    objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    z = false;
                }
                mutableIntState = (MutableIntState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                MutableState mutableState16 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState8 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    i12 = 2;
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    i12 = 2;
                }
                mutableState9 = (MutableState) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                mutableState10 = (MutableState) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    z2 = false;
                    objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    z2 = false;
                }
                mutableState11 = (MutableState) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                DateFormat dateFormat5 = (DateFormat) objRememberedValue14;
                composerStartRestartGroup.endReplaceGroup();
                Integer numValueOf9 = Integer.valueOf(i10);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i4 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((3670016 & i4) == 1048576) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                z5 = z3 | z4;
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z5) {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                } else {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
                Integer numValueOf10 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                } else {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                }
                composer2.endReplaceGroup();
                String str5 = path;
                EffectsKt.LaunchedEffect(str5, numValueOf10, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
                SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat5, str5, colors5, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState16, mutableState5), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = list3;
                i13 = i10;
                modifier3 = modifierImePadding;
                function5 = function4;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                            composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                        }
                        function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        i4 &= -113;
                    }
                    if (i15 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        function4 = function3;
                        list3 = listEmptyList;
                        modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                        i10 = i6;
                    } else {
                        function4 = function3;
                        list3 = listEmptyList;
                        i10 = i6;
                        modifierImePadding = modifier2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
                }
                MikaColors colors6 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
                if (deviceBreadcrumb != null) {
                    path = deviceBreadcrumb.getPath();
                } else {
                    path = null;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    i11 = 2;
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    i11 = 2;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    z = false;
                    objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    z = false;
                }
                mutableIntState = (MutableIntState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                MutableState mutableState17 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState8 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    i12 = 2;
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    i12 = 2;
                }
                mutableState9 = (MutableState) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                mutableState10 = (MutableState) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    z2 = false;
                    objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    z2 = false;
                }
                mutableState11 = (MutableState) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                DateFormat dateFormat6 = (DateFormat) objRememberedValue14;
                composerStartRestartGroup.endReplaceGroup();
                Integer numValueOf11 = Integer.valueOf(i10);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i4 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((3670016 & i4) == 1048576) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                z5 = z3 | z4;
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z5) {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                } else {
                    deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
                Integer numValueOf12 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                } else {
                    composer2 = composerStartRestartGroup;
                    deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                    composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
                }
                composer2.endReplaceGroup();
                String str6 = path;
                EffectsKt.LaunchedEffect(str6, numValueOf12, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
                SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat6, str6, colors6, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState17, mutableState5), composer2, 54), composer2, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list4 = list3;
                i13 = i10;
                modifier3 = modifierImePadding;
                function5 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$65(files, function5, list4, i13, modifier3, onAddSelected, onClose, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i6 = i;
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            if ((i3 & 16) == 0) {
                modifier2 = modifier;
                if (composerStartRestartGroup.changed(modifier2)) {
                }
                i4 |= i16;
            } else {
                modifier2 = modifier;
            }
            i4 |= i16;
        } else {
            modifier2 = modifier;
        }
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changedInstance(onAddSelected)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i4 |= i8;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(onClose)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i4 |= i9;
        }
        if ((599187 & i4) == 599186) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if ((i3 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i4 &= -113;
                }
                if (i15 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    function4 = function3;
                    list3 = listEmptyList;
                    modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                    i10 = i6;
                } else {
                    function4 = function3;
                    list3 = listEmptyList;
                    i10 = i6;
                    modifierImePadding = modifier2;
                }
            } else {
                if ((i3 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i4 &= -113;
                }
                if (i15 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    function4 = function3;
                    list3 = listEmptyList;
                    modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                    i10 = i6;
                } else {
                    function4 = function3;
                    list3 = listEmptyList;
                    i10 = i6;
                    modifierImePadding = modifier2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
            }
            MikaColors colors7 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
            if (deviceBreadcrumb != null) {
                path = deviceBreadcrumb.getPath();
            } else {
                path = null;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                i11 = 2;
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                i11 = 2;
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                z = false;
                objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                z = false;
            }
            mutableIntState = (MutableIntState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            MutableState mutableState18 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            mutableState8 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                i12 = 2;
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            } else {
                i12 = 2;
            }
            mutableState9 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            mutableState10 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            } else {
                z2 = false;
            }
            mutableState11 = (MutableState) objRememberedValue13;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            DateFormat dateFormat7 = (DateFormat) objRememberedValue14;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf13 = Integer.valueOf(i10);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((i4 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if ((3670016 & i4) == 1048576) {
                z4 = true;
            } else {
                z4 = z2;
            }
            z5 = z3 | z4;
            deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z5) {
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
            } else {
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf13, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
            Integer numValueOf14 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
            deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                composer2 = composerStartRestartGroup;
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
            } else {
                composer2 = composerStartRestartGroup;
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
            }
            composer2.endReplaceGroup();
            String str7 = path;
            EffectsKt.LaunchedEffect(str7, numValueOf14, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat7, str7, colors7, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState18, mutableState5), composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list4 = list3;
            i13 = i10;
            modifier3 = modifierImePadding;
            function5 = function4;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if ((i3 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i4 &= -113;
                }
                if (i15 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    function4 = function3;
                    list3 = listEmptyList;
                    modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                    i10 = i6;
                } else {
                    function4 = function3;
                    list3 = listEmptyList;
                    i10 = i6;
                    modifierImePadding = modifier2;
                }
            } else {
                if ((i3 & 2) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(null);
                        composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue);
                    }
                    function3 = (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$1$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    i4 &= -113;
                }
                if (i15 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    function4 = function3;
                    list3 = listEmptyList;
                    modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)));
                    i10 = i6;
                } else {
                    function4 = function3;
                    list3 = listEmptyList;
                    i10 = i6;
                    modifierImePadding = modifier2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1506010852, i4, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen (DeviceFileBrowser.kt:191)");
            }
            MikaColors colors8 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            deviceBreadcrumb = (DeviceBreadcrumb) CollectionsKt.lastOrNull((List) DeviceFileBrowserScreen$lambda$24(mutableState));
            if (deviceBreadcrumb != null) {
                path = deviceBreadcrumb.getPath();
            } else {
                path = null;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                i11 = 2;
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                i11 = 2;
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i11, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                z = false;
                objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                z = false;
            }
            mutableIntState = (MutableIntState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            MutableState mutableState19 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            mutableState8 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                i12 = 2;
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            } else {
                i12 = 2;
            }
            mutableState9 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i12, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            mutableState10 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            } else {
                z2 = false;
            }
            mutableState11 = (MutableState) objRememberedValue13;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = DateFormat.getDateTimeInstance(3, 3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            DateFormat dateFormat8 = (DateFormat) objRememberedValue14;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf15 = Integer.valueOf(i10);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((i4 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if ((3670016 & i4) == 1048576) {
                z4 = true;
            } else {
                z4 = z2;
            }
            z5 = z3 | z4;
            deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z5) {
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
            } else {
                deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(i10, onClose, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf15, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceFileBrowserKt$DeviceFileBrowserScreen$2$1RememberedValue, composerStartRestartGroup, (i4 >> 9) & 14);
            Integer numValueOf16 = Integer.valueOf(DeviceFileBrowserScreen$lambda$42(mutableIntState));
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged = composerStartRestartGroup.changed(path) | composerStartRestartGroup.changedInstance(files) | composerStartRestartGroup.changedInstance(function4);
            deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                composer2 = composerStartRestartGroup;
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
            } else {
                composer2 = composerStartRestartGroup;
                deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue = new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(path, files, function4, mutableState4, mutableState6, mutableState10, mutableState2, mutableState3, mutableState11, mutableState7, mutableState5, null);
                composer2.updateRememberedValue(deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue);
            }
            composer2.endReplaceGroup();
            String str8 = path;
            EffectsKt.LaunchedEffect(str8, numValueOf16, (Function2) deviceFileBrowserKt$DeviceFileBrowserScreen$3$1RememberedValue, composer2, z2);
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(748668578, true, new AnonymousClass4(modifierImePadding, onClose, list3, dateFormat8, str8, colors8, onAddSelected, mutableState8, mutableState10, mutableState9, mutableState4, mutableState2, mutableState3, mutableState7, mutableState11, mutableIntState, mutableState, mutableState6, mutableState19, mutableState5), composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list4 = list3;
            i13 = i10;
            modifier3 = modifierImePadding;
            function5 = function4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$65(files, function5, list4, i13, modifier3, onAddSelected, onClose, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<DeviceBreadcrumb> DeviceFileBrowserScreen$lambda$24(MutableState<List<DeviceBreadcrumb>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<DeviceFileEntry> DeviceFileBrowserScreen$lambda$27(MutableState<List<DeviceFileEntry>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceFileBrowserScreen$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceFileBrowserScreen$lambda$33(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> DeviceFileBrowserScreen$lambda$36(MutableState<Map<String, String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceFileBrowserScreen$lambda$39(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$lambda$40(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DeviceFileBrowserScreen$lambda$42(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceFileBrowserScreen$lambda$45(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> DeviceFileBrowserScreen$lambda$48(MutableState<Set<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceFileBrowserScreen$lambda$51(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$lambda$52(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceFileBrowserScreen$lambda$54(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceFileBrowserScreen$lambda$57(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceFileBrowserScreen$lambda$60(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$navigateTo(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<List<DeviceBreadcrumb>> mutableState4, MutableState<List<DeviceFileEntry>> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, List<DeviceBreadcrumb> list) {
        DeviceFileBrowserScreen$lambda$34(mutableState, true);
        mutableState2.setValue(null);
        mutableState3.setValue("");
        mutableState4.setValue(list);
        mutableState5.setValue(CollectionsKt.emptyList());
        mutableState6.setValue(null);
        DeviceFileBrowserScreen$lambda$46(mutableState7, false);
        DeviceFileBrowserScreen$lambda$61(mutableState8, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$clearSearch(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<DeviceFileEntry>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableIntState mutableIntState) {
        mutableState.setValue("");
        if (DeviceFileBrowserScreen$lambda$57(mutableState2) != null) {
            DeviceFileBrowserScreen$lambda$34(mutableState3, true);
            mutableState2.setValue(null);
            mutableState4.setValue(CollectionsKt.emptyList());
            mutableState5.setValue(null);
            DeviceFileBrowserScreen$lambda$46(mutableState6, false);
            DeviceFileBrowserScreen$lambda$61(mutableState7, false);
            mutableIntState.setIntValue(DeviceFileBrowserScreen$lambda$42(mutableIntState) + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$triggerSearch(String str, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<List<DeviceFileEntry>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableIntState mutableIntState) {
        String string = StringsKt.trim((CharSequence) DeviceFileBrowserScreen$lambda$54(mutableState)).toString();
        if (string.length() == 0 || str == null || DeviceFileBrowserScreen$lambda$33(mutableState2)) {
            return;
        }
        DeviceFileBrowserScreen$lambda$34(mutableState2, true);
        mutableState3.setValue(string);
        mutableState4.setValue(CollectionsKt.emptyList());
        mutableState5.setValue(null);
        DeviceFileBrowserScreen$lambda$46(mutableState6, false);
        DeviceFileBrowserScreen$lambda$61(mutableState7, false);
        mutableIntState.setIntValue(DeviceFileBrowserScreen$lambda$42(mutableIntState) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$handleBack(Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<List<DeviceFileEntry>> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableIntState mutableIntState, MutableState<List<DeviceBreadcrumb>> mutableState9) {
        if (DeviceFileBrowserScreen$lambda$51(mutableState)) {
            DeviceFileBrowserScreen$lambda$52(mutableState, false);
            return;
        }
        if (DeviceFileBrowserScreen$lambda$57(mutableState2) != null) {
            DeviceFileBrowserScreen$clearSearch(mutableState3, mutableState2, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableIntState);
        } else if (DeviceFileBrowserScreen$lambda$24(mutableState9).isEmpty()) {
            function0.invoke();
        } else {
            DeviceFileBrowserScreen$navigateTo(mutableState4, mutableState2, mutableState3, mutableState9, mutableState5, mutableState6, mutableState7, mutableState8, CollectionsKt.dropLast(DeviceFileBrowserScreen$lambda$24(mutableState9), 1));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceFileBrowser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $activeQuery$delegate;
        final /* synthetic */ MutableState<Boolean> $append$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<List<DeviceBreadcrumb>> $crumbs$delegate;
        final /* synthetic */ MutableState<String> $cursor$delegate;
        final /* synthetic */ DateFormat $dateFormatter;
        final /* synthetic */ MutableState<List<DeviceFileEntry>> $entries$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ MutableState<Boolean> $loading$delegate;
        final /* synthetic */ Function1<List<String>, Unit> $onAddSelected;
        final /* synthetic */ Function0<Unit> $onClose;
        final /* synthetic */ String $path;
        final /* synthetic */ MutableState<String> $query$delegate;
        final /* synthetic */ List<DeviceImportRecord> $records;
        final /* synthetic */ MutableIntState $request$delegate;
        final /* synthetic */ MutableState<Map<String, String>> $rootDescriptions$delegate;
        final /* synthetic */ Modifier $safeAreaModifier;
        final /* synthetic */ MutableState<Set<String>> $selected$delegate;
        final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
        final /* synthetic */ MutableState<Boolean> $truncated$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Modifier modifier, Function0<Unit> function0, List<DeviceImportRecord> list, DateFormat dateFormat, String str, MikaColors mikaColors, Function1<? super List<String>, Unit> function1, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<List<DeviceFileEntry>> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableIntState mutableIntState, MutableState<List<DeviceBreadcrumb>> mutableState9, MutableState<Boolean> mutableState10, MutableState<Set<String>> mutableState11, MutableState<Map<String, String>> mutableState12) {
            this.$safeAreaModifier = modifier;
            this.$onClose = function0;
            this.$records = list;
            this.$dateFormatter = dateFormat;
            this.$path = str;
            this.$c = mikaColors;
            this.$onAddSelected = function1;
            this.$showHistory$delegate = mutableState;
            this.$activeQuery$delegate = mutableState2;
            this.$query$delegate = mutableState3;
            this.$loading$delegate = mutableState4;
            this.$entries$delegate = mutableState5;
            this.$cursor$delegate = mutableState6;
            this.$append$delegate = mutableState7;
            this.$truncated$delegate = mutableState8;
            this.$request$delegate = mutableIntState;
            this.$crumbs$delegate = mutableState9;
            this.$error$delegate = mutableState10;
            this.$selected$delegate = mutableState11;
            this.$rootDescriptions$delegate = mutableState12;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$2$lambda$1(MutableState mutableState) {
            DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$52(mutableState, !DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$51(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$4$lambda$3(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8) {
            if (!DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$24(mutableState).isEmpty()) {
                DeviceFileBrowserKt.DeviceFileBrowserScreen$navigateTo(mutableState2, mutableState3, mutableState4, mutableState, mutableState5, mutableState6, mutableState7, mutableState8, CollectionsKt.emptyList());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$6$lambda$5(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, int i) {
            if (i < CollectionsKt.getLastIndex(DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$24(mutableState)) || DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$57(mutableState2) != null) {
                DeviceFileBrowserKt.DeviceFileBrowserScreen$navigateTo(mutableState3, mutableState2, mutableState4, mutableState, mutableState5, mutableState6, mutableState7, mutableState8, CollectionsKt.take(DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$24(mutableState), i + 1));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$8$lambda$7(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$55(mutableState, StringsKt.take(it, 255));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$26$lambda$14$lambda$13$lambda$12(MutableState mutableState, MutableIntState mutableIntState) {
            DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$34(mutableState, true);
            DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$43(mutableIntState, DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$42(mutableIntState) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$26$lambda$25$lambda$24(final MutableState mutableState, final String str, final MutableState mutableState2, final MutableState mutableState3, final DateFormat dateFormat, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, MutableIntState mutableIntState, final MikaColors mikaColors, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final List listDeviceFileBrowserScreen$lambda$27 = DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$27(mutableState);
            final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$4$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.AnonymousClass4.invoke$lambda$29$lambda$26$lambda$25$lambda$24$lambda$16(((Integer) obj).intValue(), (DeviceFileEntry) obj2);
                }
            };
            LazyColumn.items(listDeviceFileBrowserScreen$lambda$27.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$4$invoke$lambda$29$lambda$26$lambda$25$lambda$24$$inlined$itemsIndexed$default$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return function2.invoke(Integer.valueOf(i), listDeviceFileBrowserScreen$lambda$27.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$4$invoke$lambda$29$lambda$26$lambda$25$lambda$24$$inlined$itemsIndexed$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    listDeviceFileBrowserScreen$lambda$27.get(i);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$4$invoke$lambda$29$lambda$26$lambda$25$lambda$24$$inlined$itemsIndexed$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
                /* JADX WARN: Code duplicated, block: B:54:0x00de  */
                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    String strSizeLabel;
                    String strJoinToString$default;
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
                    final DeviceFileEntry deviceFileEntry = (DeviceFileEntry) listDeviceFileBrowserScreen$lambda$27.get(i);
                    composer.startReplaceGroup(-1058846967);
                    boolean z = !deviceFileEntry.isDirectory() && DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$48(mutableState2).contains(deviceFileEntry.getPath());
                    if (deviceFileEntry.isDirectory() && str == null) {
                        strJoinToString$default = (String) DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$36(mutableState3).get(deviceFileEntry.getPath());
                        if (strJoinToString$default == null || StringsKt.isBlank(strJoinToString$default)) {
                            strJoinToString$default = null;
                        }
                    } else {
                        String second = !deviceFileEntry.isDirectory() ? FileLibraryPartsKt.fileBadge(deviceFileEntry.getName()).getSecond() : null;
                        Long size = deviceFileEntry.getSize();
                        if (size != null) {
                            size.longValue();
                            if (deviceFileEntry.isDirectory()) {
                                size = null;
                            }
                            if (size != null) {
                                strSizeLabel = ChatViewModel.INSTANCE.sizeLabel(size.longValue());
                            } else {
                                strSizeLabel = null;
                            }
                        } else {
                            strSizeLabel = null;
                        }
                        Long modifiedAt = deviceFileEntry.getModifiedAt();
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{second, strSizeLabel, modifiedAt != null ? dateFormat.format(new Date(modifiedAt.longValue())) : null}), " · ", null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() <= 0) {
                            strJoinToString$default = null;
                        }
                    }
                    String strRelativeSubdir = DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$57(mutableState4) != null ? DeviceFileBrowserKt.relativeSubdir(deviceFileEntry.getPath(), str) : null;
                    boolean z2 = (DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$33(mutableState5) || DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$39(mutableState6)) ? false : true;
                    boolean z3 = i > 0;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChangedInstance = composer.changedInstance(deviceFileEntry) | composer.changed(str) | composer.changed(z);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final String str2 = str;
                        final MutableState mutableState12 = mutableState7;
                        final MutableState mutableState13 = mutableState5;
                        final MutableState mutableState14 = mutableState4;
                        final MutableState mutableState15 = mutableState8;
                        final MutableState mutableState16 = mutableState;
                        final MutableState mutableState17 = mutableState9;
                        final MutableState mutableState18 = mutableState10;
                        final MutableState mutableState19 = mutableState11;
                        final MutableState mutableState20 = mutableState2;
                        final boolean z4 = z;
                        objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$4$1$9$3$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                if (deviceFileEntry.isDirectory()) {
                                    MutableState<Boolean> mutableState21 = mutableState13;
                                    MutableState<String> mutableState22 = mutableState14;
                                    MutableState<String> mutableState23 = mutableState15;
                                    MutableState<List<DeviceBreadcrumb>> mutableState24 = mutableState12;
                                    DeviceFileBrowserKt.DeviceFileBrowserScreen$navigateTo(mutableState21, mutableState22, mutableState23, mutableState24, mutableState16, mutableState17, mutableState18, mutableState19, DeviceFileBrowserKt.crumbsIntoDirectory(DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$24(mutableState24), str2, deviceFileEntry));
                                    return;
                                }
                                MutableState<Set<String>> mutableState25 = mutableState20;
                                mutableState25.setValue(z4 ? SetsKt.minus((Set<? extends String>) DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$48(mutableState25), deviceFileEntry.getPath()) : SetsKt.plus((Set<? extends String>) DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$48(mutableState25), deviceFileEntry.getPath()));
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    DeviceFileBrowserKt.DeviceEntryRow(deviceFileEntry, strJoinToString$default, strRelativeSubdir, z, z2, z3, (Function0) objRememberedValue, composer, 0);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if (DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$30(mutableState9) != null && !DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$33(mutableState5)) {
                LazyListScope.item$default(LazyColumn, "load-more", null, ComposableLambdaKt.composableLambdaInstance(-117317015, true, new DeviceFileBrowserKt$DeviceFileBrowserScreen$4$1$9$3$1$3(mutableState5, mutableState10, mutableIntState)), 2, null);
            }
            if (DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$33(mutableState5)) {
                LazyListScope.item$default(LazyColumn, "loading-more", null, ComposableLambdaKt.composableLambdaInstance(-815576992, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$4$1$9$3$1$4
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
                            ComposerKt.traceEventStart(-815576992, i, -1, "com.wangzan101.mika.files.ui.DeviceFileBrowserScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DeviceFileBrowser.kt:433)");
                        }
                        Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(16), 1, null);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        MikaColors mikaColors2 = mikaColors;
                        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4$default);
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
                        ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(24)), mikaColors2.getAccent(), Dp.m6302constructorimpl(2), 0L, 0, composer, 390, 24);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$29$lambda$26$lambda$25$lambda$24$lambda$16(int i, DeviceFileEntry item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return item.getPath();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$28$lambda$27(Function1 function1, MutableState mutableState) {
            function1.invoke(CollectionsKt.toList(DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$48(mutableState)));
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r41v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final void invoke(androidx.compose.foundation.layout.BoxScope r53, androidx.compose.runtime.Composer r54, int r55) {
            /*
                Method dump skipped, instruction units count: 2417
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.files.ui.DeviceFileBrowserKt.AnonymousClass4.invoke(androidx.compose.foundation.layout.BoxScope, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceBrowserTopBar(final boolean z, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-161750348);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-161750348, i2, -1, "com.wangzan101.mika.files.ui.DeviceBrowserTopBar (DeviceFileBrowser.kt:461)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            float f = 4;
            float f2 = 12;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(60), 0.0f, 2, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 10, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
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
            ControlsKt.BarIconButton(MikaIcons.INSTANCE.getBack(), StringResources_androidKt.stringResource(R.string.back, composerStartRestartGroup, 0), function0, false, false, false, composerStartRestartGroup, ((i2 << 3) & 896) | 6, 56);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_browser_title, composerStartRestartGroup, 0), PaddingKt.m687paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 10, null), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, FileLibraryPartsKt.getLibraryTitleStyle(), composerStartRestartGroup, 0, 1575984, 55288);
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(180), 1, null), MikaShapes.INSTANCE.getChip()), z ? colors.getAccentSoft() : colors.getFill(), null, 2, null), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null), "device-browser-history-toggle"), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(9));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            MikaIcons mikaIcons = MikaIcons.INSTANCE;
            IconKt.m1832Iconww6aTOc(z ? mikaIcons.getFolder() : mikaIcons.getClock(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(17)), z ? colors.getAccent() : colors.getInk2(), composerStartRestartGroup, 432, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(z ? R.string.device_browser_show_files : R.string.device_browser_history, composerStartRestartGroup, 0), (Modifier) null, z ? colors.getAccent() : colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 0, 1575984, 55290);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.DeviceBrowserTopBar$lambda$68(z, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void DeviceBreadcrumbBar(final List<DeviceBreadcrumb> list, final boolean z, final Function0<Unit> function0, final Function1<? super Integer, Unit> function1, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-176955383);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-176955383, i3, -1, "com.wangzan101.mika.files.ui.DeviceBreadcrumbBar (DeviceFileBrowser.kt:507)");
            }
            int i4 = 0;
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            Integer numValueOf = Integer.valueOf(list.size());
            Integer numValueOf2 = Integer.valueOf(scrollStateRememberScrollState.getMaxValue());
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(scrollStateRememberScrollState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function2) new DeviceFileBrowserKt$DeviceBreadcrumbBar$1$1(scrollStateRememberScrollState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), scrollStateRememberScrollState, false, null, false, 14, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(6)), "device-browser-breadcrumbs");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            BreadcrumbChip(StringResources_androidKt.stringResource(R.string.device_browser_roots, composerStartRestartGroup, 0), list.isEmpty(), z && !list.isEmpty(), function0, composerStartRestartGroup, (i3 << 3) & 7168);
            composerStartRestartGroup.startReplaceGroup(-1704217025);
            final int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DeviceBreadcrumb deviceBreadcrumb = (DeviceBreadcrumb) obj;
                BreadcrumbSeparator(composerStartRestartGroup, i4);
                int i7 = i5 == CollectionsKt.getLastIndex(list) ? 1 : i4;
                String name = deviceBreadcrumb.getName();
                int i8 = (z && i7 == 0) ? 1 : i4;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                int i9 = ((i3 & 7168) == 2048 ? 1 : i4) | (composerStartRestartGroup.changed(i5) ? 1 : 0);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (i9 != 0 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceFileBrowserKt.DeviceBreadcrumbBar$lambda$73$lambda$72$lambda$71$lambda$70(function1, i5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                BreadcrumbChip(name, i7, i8, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
                i5 = i6;
                i4 = 0;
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DeviceFileBrowserKt.DeviceBreadcrumbBar$lambda$74(list, z, function0, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceBreadcrumbBar$lambda$73$lambda$72$lambda$71$lambda$70(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    private static final void BreadcrumbChip(final String str, final boolean z, final boolean z2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-628106246);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-628106246, i3, -1, "com.wangzan101.mika.files.ui.BreadcrumbChip (DeviceFileBrowser.kt:545)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getTile());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierThen = modifierClip.then(z ? BackgroundKt.m238backgroundbw27NRU$default(companion, colors.getAccentSoft(), null, 2, null) : companion);
            Modifier.Companion companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
            if (z2) {
                companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null);
            }
            float f = 5;
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(modifierThen.then(companionM271clickableXHw0xAI$default), Dp.m6302constructorimpl(z ? 10 : 8), Dp.m6302constructorimpl(f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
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
            composerStartRestartGroup.startReplaceGroup(1824264582);
            if (z) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), colors.getAccent(), composerStartRestartGroup, 438, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            MikaType mikaType = MikaType.INSTANCE;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, z ? colors.getAccent() : colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, z ? mikaType.getLabel() : mikaType.getCaption(), composerStartRestartGroup, i3 & 14, 3456, 53242);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.BreadcrumbChip$lambda$76(str, z, z2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void BreadcrumbSeparator(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1058019086);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1058019086, i, -1, "com.wangzan101.mika.files.ui.BreadcrumbSeparator (DeviceFileBrowser.kt:570)");
            }
            ControlsKt.m9137DirectionalIconww6aTOc(MikaIcons.INSTANCE.getChevron(), null, PaddingKt.m685paddingVpY3zN4$default(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Dp.m6302constructorimpl(1), 0.0f, 2, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.BreadcrumbSeparator$lambda$77(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceSearchBar(final String str, final String str2, final boolean z, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1188481498);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        int i5 = i2;
        if ((74899 & i5) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1188481498, i5, -1, "com.wangzan101.mika.files.ui.DeviceSearchBar (DeviceFileBrowser.kt:587)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            float f = 16;
            float f2 = 6;
            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            float f3 = 8;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f3));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(BackgroundKt.m237backgroundbw27NRU(KeyboardDismissKt.keepsKeyboard(SizeKt.m714height3ABfNKs(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(40)), composerStartRestartGroup, 0), colors.getFill(), MikaShapes.INSTANCE.getButton()), Dp.m6302constructorimpl(12), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 10, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f3));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getSearch(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18)), colors.getInk3(), composerStartRestartGroup, 438, 0);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment centerStart = Alignment.INSTANCE.getCenterStart();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(centerStart, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1077781053);
            String str3 = str;
            if (str3.length() == 0) {
                i3 = 1;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_browser_search, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1575984, 55290);
            } else {
                i3 = 1;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), "device-browser-search");
            TextStyle body = MikaType.INSTANCE.getBody();
            TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : TextDirection.INSTANCE.m6205getContents_7Xco(), (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor = new SolidColor(colors.getAccent(), null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m5971getSearcheUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i6 = (i5 & 57344) == 16384 ? i3 : 0;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (i6 != 0 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceFileBrowserKt.DeviceSearchBar$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78(function0, (KeyboardActionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(str, function1, modifierTestTag, false, false, textStyleM5813copyp1EtxEg, keyboardOptions, new KeyboardActions(null, null, null, null, (Function1) objRememberedValue, null, 47, null), true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composerStartRestartGroup, (i5 & 14) | 102236544 | ((i5 >> 6) & 112), 0, 48664);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(-1729356519);
            if (str3.length() <= 0 && str2 == null) {
                i4 = 0;
            } else {
                i4 = 0;
                RowsKt.FieldClearButton(StringResources_androidKt.stringResource(R.string.clear, composer2, 0), function2, TestTagKt.testTag(Modifier.INSTANCE, "device-browser-search-clear"), composer2, ((i5 >> 12) & 112) | 384, 0);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (!StringsKt.isBlank(str3) && !Intrinsics.areEqual(StringsKt.trim((CharSequence) str3).toString(), str2)) {
                composer2.startReplaceGroup(-565528297);
                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.device_browser_search, composer2, i4), function0, TestTagKt.testTag(Modifier.INSTANCE, "device-browser-search-submit"), ButtonKind.Primary, ButtonSize.Small, !z, composer2, ((i5 >> 9) & 112) | 28032, 0);
                composer2.endReplaceGroup();
            } else if (str2 != null) {
                composer2.startReplaceGroup(-565147369);
                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.device_browser_show_files, composer2, i4), function2, TestTagKt.testTag(Modifier.INSTANCE, "device-browser-search-reset"), ButtonKind.Tonal, ButtonSize.Small, !z, composer2, ((i5 >> 12) & 112) | 28032, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-564808136);
                composer2.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.DeviceSearchBar$lambda$83(str, str2, z, function1, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceSearchBar$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceEntryRow(final DeviceFileEntry deviceFileEntry, final String str, final String str2, final boolean z, final boolean z2, final boolean z3, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        int i3;
        Modifier modifier;
        int i4;
        Modifier modifierM941toggleableXHw0xAI;
        Composer composer2;
        Composer composer3;
        Composer composer4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-322842338);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(deviceFileEntry) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 1048576 : 524288;
        }
        int i5 = i2;
        if ((599187 & i5) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-322842338, i5, -1, "com.wangzan101.mika.files.ui.DeviceEntryRow (DeviceFileBrowser.kt:658)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            RoundedCornerShape chip = MikaShapes.INSTANCE.getChip();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            composerStartRestartGroup.startReplaceGroup(-770009029);
            if (z3 && !z) {
                BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(70), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 10, null), Dp.m6302constructorimpl((float) 0.5d)), colors.getHair(), null, 2, null), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), chip);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierThen = modifierClip.then(z ? BackgroundKt.m238backgroundbw27NRU$default(companion, colors.getAccentSoft(), null, 2, null) : companion);
            composerStartRestartGroup.startReplaceGroup(-769998158);
            if (deviceFileEntry.isDirectory()) {
                i3 = i5;
                i4 = 4;
                modifierM941toggleableXHw0xAI = ClickableKt.m271clickableXHw0xAI$default(Modifier.INSTANCE, z2, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 2, null);
                modifier = modifierThen;
            } else {
                i3 = i5;
                modifier = modifierThen;
                i4 = 4;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5598getCheckboxo7Vup1c());
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean z4 = (i3 & 3670016) == 1048576;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceFileBrowserKt.DeviceEntryRow$lambda$90$lambda$85$lambda$84(function0, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                modifierM941toggleableXHw0xAI = ToggleableKt.m941toggleableXHw0xAI(companion2, z, z2, roleM5590boximpl, (Function1) objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(modifier.then(modifierM941toggleableXHw0xAI), "device-browser-row");
            float f = 10;
            float f2 = i4;
            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(modifierTestTag, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR0);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, r4);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (deviceFileEntry.isDirectory()) {
                composerStartRestartGroup.startReplaceGroup(678288306);
                FolderTile(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(678338278);
                FileLibraryPartsKt.FileTypeTile(deviceFileEntry.getName(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(12), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 10, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, r4);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(deviceFileEntry.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, 0, 1575984, 55290);
            composerStartRestartGroup.startReplaceGroup(490968631);
            String str3 = str;
            if (str3 == null || str3.length() == 0) {
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(3), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, ((i3 >> 3) & 14) | 48, 1575984, 55288);
            }
            composer2.endReplaceGroup();
            Composer composer5 = composer2;
            composer5.startReplaceGroup(490978687);
            String str4 = str2;
            if (str4 == null || str4.length() == 0) {
                composer3 = composer5;
            } else {
                composer3 = composer5;
                TextKt.m2375Text4IGK_g(str2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, ((i3 >> 6) & 14) | 48, 1575984, 55288);
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (deviceFileEntry.isDirectory()) {
                Composer composer6 = composer3;
                composer6.startReplaceGroup(679336540);
                Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(40)), Dp.m6302constructorimpl(48));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer6, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer6, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer6.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer6, modifierM714height3ABfNKs);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer6, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer6.startReusableNode();
                if (composer6.getInserting()) {
                    composer6.createNode(constructor4);
                } else {
                    composer6.useNode();
                }
                Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer6);
                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer6, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                RowsKt.RowChevron(composer6, 0);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                composer6.endReplaceGroup();
                composer4 = composer6;
            } else {
                Composer composer7 = composer3;
                composer7.startReplaceGroup(679523656);
                float f3 = 48;
                Modifier modifierM730sizeVpY3zN4 = SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(f3));
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer7, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer7, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer7.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer7, modifierM730sizeVpY3zN4);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer7.startReusableNode();
                if (composer7.getInserting()) {
                    composer7.createNode(constructor5);
                } else {
                    composer7.useNode();
                }
                Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer7);
                Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer7, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                composer4 = composer7;
                CheckboxKt.Checkbox(z, null, TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(23)), "device-browser-check"), z2, CheckboxDefaults.INSTANCE.m1530colors5tl4gsc(colors.getAccent(), colors.getInk3(), colors.getOnAccent(), Color.m3841copywmQWz5c$default(colors.getAccent(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), Color.m3841copywmQWz5c$default(colors.getInk3(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), 0L, composer7, CheckboxDefaults.$stable << 18, 32), null, composer4, ((i3 >> 9) & 14) | 432 | ((i3 >> 3) & 7168), 32);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer4 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.DeviceEntryRow$lambda$91(deviceFileEntry, str, str2, z, z2, z3, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceEntryRow$lambda$90$lambda$85$lambda$84(Function0 function0, boolean z) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void FolderTile(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-59231976);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-59231976, i, -1, "com.wangzan101.mika.files.ui.FolderTile (DeviceFileBrowser.kt:727)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(48), Dp.m6302constructorimpl(54)), MikaShapes.INSTANCE.getChip()), colors.getFill(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM238backgroundbw27NRU$default);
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
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(24)), colors.getInk(), composerStartRestartGroup, 438, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.FolderTile$lambda$93(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x0111  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:63:0x0228  */
    /* JADX WARN: Code duplicated, block: B:65:0x0230  */
    /* JADX WARN: Code duplicated, block: B:69:0x0263  */
    /* JADX WARN: Code duplicated, block: B:72:0x026c  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void DeviceImportHistoryBody(final List<DeviceImportRecord> list, final DateFormat dateFormat, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        final MikaColors colors;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ColumnScopeInstance columnScopeInstance;
        Modifier modifier4;
        boolean zChangedInstance;
        Object objRememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-315326971);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(dateFormat) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-315326971, i3, -1, "com.wangzan101.mika.files.ui.DeviceImportHistoryBody (DeviceFileBrowser.kt:742)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                columnScopeInstance = ColumnScopeInstance.INSTANCE;
                modifier4 = modifier3;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_browser_history_hint, composerStartRestartGroup, 0), PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65528);
                BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl((float) 0.5d)), colors.getHair(), null, 2, null), composerStartRestartGroup, 0);
                if (list.isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(809379589);
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.file_library_empty, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(809521631);
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), "device-browser-history-list");
                    float f = 6;
                    PaddingValues paddingValuesM679PaddingValuesa9UjIt4 = PaddingKt.m679PaddingValuesa9UjIt4(Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12));
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(dateFormat) | composerStartRestartGroup.changed(colors);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99(list, dateFormat, colors, (LazyListScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierTestTag, null, paddingValuesM679PaddingValuesa9UjIt4, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 0, 250);
                    composerStartRestartGroup.endReplaceGroup();
                }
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
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier5 = modifier4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$102(list, dateFormat, modifier5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-315326971, i3, -1, "com.wangzan101.mika.files.ui.DeviceImportHistoryBody (DeviceFileBrowser.kt:742)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            columnScopeInstance = ColumnScopeInstance.INSTANCE;
            modifier4 = modifier3;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_browser_history_hint, composerStartRestartGroup, 0), PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65528);
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl((float) 0.5d)), colors.getHair(), null, 2, null), composerStartRestartGroup, 0);
            if (list.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(809379589);
                PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.file_library_empty, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(809521631);
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), "device-browser-history-list");
                float f2 = 6;
                PaddingValues paddingValuesM679PaddingValuesa9UjIt5 = PaddingKt.m679PaddingValuesa9UjIt4(Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(12));
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(dateFormat) | composerStartRestartGroup.changed(colors);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99(list, dateFormat, colors, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99(list, dateFormat, colors, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierTestTag2, null, paddingValuesM679PaddingValuesa9UjIt5, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 0, 250);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-315326971, i3, -1, "com.wangzan101.mika.files.ui.DeviceImportHistoryBody (DeviceFileBrowser.kt:742)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            columnScopeInstance = ColumnScopeInstance.INSTANCE;
            modifier4 = modifier3;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_browser_history_hint, composerStartRestartGroup, 0), PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8)), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65528);
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl((float) 0.5d)), colors.getHair(), null, 2, null), composerStartRestartGroup, 0);
            if (list.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(809379589);
                PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.file_library_empty, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(809521631);
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), "device-browser-history-list");
                float f3 = 6;
                PaddingValues paddingValuesM679PaddingValuesa9UjIt6 = PaddingKt.m679PaddingValuesa9UjIt4(Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(12));
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(dateFormat) | composerStartRestartGroup.changed(colors);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99(list, dateFormat, colors, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99(list, dateFormat, colors, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierTestTag3, null, paddingValuesM679PaddingValuesa9UjIt6, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 0, 250);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$102(list, dateFormat, modifier6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99(final List list, final DateFormat dateFormat, final MikaColors mikaColors, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DeviceFileBrowserKt.DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99$lambda$94(((Integer) obj).intValue(), (DeviceImportRecord) obj2);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99$$inlined$itemsIndexed$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function2.invoke(Integer.valueOf(i), list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99$$inlined$itemsIndexed$default$3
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
                DeviceImportRecord deviceImportRecord = (DeviceImportRecord) list.get(i);
                composer.startReplaceGroup(213016050);
                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(deviceImportRecord.getSourcePath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{ChatViewModel.INSTANCE.sizeLabel(deviceImportRecord.getSize()), dateFormat.format(new Date(deviceImportRecord.getImportedAt()))}), " · ", null, null, 0, null, null, 62, null);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                composer.startReplaceGroup(-746260141);
                if (i > 0) {
                    BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(70), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 10, null), Dp.m6302constructorimpl((float) 0.5d)), mikaColors.getHair(), null, 2, null), composer, 0);
                }
                composer.endReplaceGroup();
                float f = 10;
                float f2 = 12;
                Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM686paddingqDBjuR0);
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
                FileLibraryPartsKt.FileTypeTile(strSubstringAfterLast$default, composer, 0);
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null);
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(strSubstringAfterLast$default, (Modifier) null, mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer, 0, 1575984, 55290);
                TextKt.m2375Text4IGK_g(strJoinToString$default, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(3), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1575984, 55288);
                TextKt.m2375Text4IGK_g(deviceImportRecord.getWorkspacePath(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1575984, 55288);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object DeviceImportHistoryBody$lambda$101$lambda$100$lambda$99$lambda$94(int i, DeviceImportRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        return record.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceBrowserBottomBar(final int i, final boolean z, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1594249209);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1594249209, i3, -1, "com.wangzan101.mika.files.ui.DeviceBrowserBottomBar (DeviceFileBrowser.kt:796)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            boolean z2 = i > 0 && !z;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl((float) 0.5d)), colors.getHair(), null, 2, null), composerStartRestartGroup, 0);
            float f = 16;
            float f2 = 10;
            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR0);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f3 = 48;
            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f3)), MikaShapes.INSTANCE.getButton()), colors.getFill(), null, 2, null), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), "device-browser-cancel"), Dp.m6302constructorimpl(20), 0.0f, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_browser_cancel, composerStartRestartGroup, 0), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, 0, 1572864, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f3)), MikaShapes.INSTANCE.getButton()), z2 ? colors.getAccent() : Color.m3841copywmQWz5c$default(colors.getAccent(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), z2, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 2, null), "device-browser-add"), Dp.m6302constructorimpl(14), 0.0f, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center2, centerVertically2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getListPlus(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18)), z2 ? colors.getOnAccent() : Color.m3841copywmQWz5c$default(colors.getOnAccent(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), composerStartRestartGroup, 438, 0);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_browser_add, new Object[]{Integer.valueOf(i)}, composerStartRestartGroup, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(7), 0.0f, 0.0f, 0.0f, 14, null), z2 ? colors.getOnAccent() : Color.m3841copywmQWz5c$default(colors.getOnAccent(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, 48, 1575984, 55288);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceFileBrowserKt.DeviceBrowserBottomBar$lambda$107(i, z, function0, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<DeviceImportRecord> DeviceFileBrowser$lambda$8(State<? extends List<DeviceImportRecord>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$lambda$43(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceFileBrowserScreen$lambda$55(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
