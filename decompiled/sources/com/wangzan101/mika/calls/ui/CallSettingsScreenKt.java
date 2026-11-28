package com.wangzan101.mika.calls.ui;

import android.content.Context;
import android.content.res.Resources;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallAudioMode;
import com.wangzan101.mika.calls.CallAutoAnswerStage;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallDirection;
import com.wangzan101.mika.calls.CallPhase;
import com.wangzan101.mika.calls.CallRecord;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallRuntimeState;
import com.wangzan101.mika.calls.CallSim;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.calls.CallTranscriptLine;
import com.wangzan101.mika.calls.CallVoiceStage;
import com.wangzan101.mika.calls.IncomingCallType;
import com.wangzan101.mika.calls.IncomingScope;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.ColorsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaSpace;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u008f\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0011\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0002\u0010\u0016\u001a)\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001d\u001a\u00020\u001eH\u0003¢\u0006\u0002\u0010\u001f\u001a\u0015\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\u0010#\u001a\u00ad\u0001\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\"2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\b\b\u0002\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052,\b\u0002\u00101\u001a&\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"03\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u000102H\u0001¢\u0006\u0002\u00105\u001a%\u00106\u001a\u00020\u00012\b\u00107\u001a\u0004\u0018\u00010\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020:09H\u0001¢\u0006\u0002\u0010;\u001aÃ\u0001\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020>2\u0006\u0010%\u001a\u00020&2\u0006\u0010?\u001a\u00020\b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A092\u0006\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\b2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010L\u001a\u00ad\u0001\u0010M\u001a\u00020\u00012\u0006\u0010=\u001a\u00020>2\u0006\u0010%\u001a\u00020&2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A092\u0006\u0010N\u001a\u00020\b2\u0006\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\b2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\u0010U\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00010\u001b2\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001bH\u0003¢\u0006\u0002\u0010W\u001a\u0010\u0010X\u001a\u00020\f2\u0006\u0010Y\u001a\u00020\fH\u0000\u001a\u001d\u0010Z\u001a\u00020\f2\u0006\u0010=\u001a\u00020>2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010[\u001a\u0015\u0010\\\u001a\u00020\f2\u0006\u0010=\u001a\u00020>H\u0003¢\u0006\u0002\u0010]\u001aS\u0010^\u001a\u00020\u00012\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\f2\u0006\u0010b\u001a\u00020\b2\u0006\u0010c\u001a\u00020\f2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\f2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010g\u001a\u0015\u0010h\u001a\u00020\u00012\u0006\u0010b\u001a\u00020\bH\u0001¢\u0006\u0002\u0010i\u001a5\u0010j\u001a\u00020\u00012\u0006\u0010k\u001a\u00020\f2\u0006\u0010l\u001a\u00020\b2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\u0010m\u001a\u0015\u0010n\u001a\u00020\f2\u0006\u0010o\u001a\u00020pH\u0001¢\u0006\u0002\u0010q\u001a\u0015\u0010r\u001a\u00020\f2\u0006\u0010s\u001a\u00020tH\u0003¢\u0006\u0002\u0010u\u001aG\u0010v\u001a\u00020\u00012\u0006\u0010=\u001a\u00020>2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\"\u0010x\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020>\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b03\u0012\u0006\u0012\u0004\u0018\u0001040yH\u0003¢\u0006\u0002\u0010z¨\u0006{²\u0006\n\u0010|\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010}\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010~\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020>X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002²\u0006\u0011\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u000109X\u008a\u0084\u0002²\u0006\u000b\u0010\u0081\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0082\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0083\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0084\u0001\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u000b\u0010\u0085\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\u000b\u0010\u0086\u0001\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\u000b\u0010\u0087\u0001\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010~\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u000b\u0010\u0089\u0001\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u001b\u0010\u008b\u0001\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030\u008d\u0001\u0018\u00010\u008c\u0001X\u008a\u008e\u0002²\u0006\u000e\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u0090\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0091\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0092\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0093\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\r\u0010\u0094\u0001\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\n\u0010b\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0095\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0096\u0001\u001a\u00020\fX\u008a\u008e\u0002²\u0006\u000b\u0010\u0097\u0001\u001a\u00020\fX\u008a\u008e\u0002²\u0006\u000b\u0010\u0098\u0001\u001a\u00020\fX\u008a\u008e\u0002²\u0006\u000b\u0010\u0081\u0001\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u000b\u0010\u0099\u0001\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"CallSettingsScreen", "", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "onInstructions", "Lkotlin/Function0;", "onBack", "standalone", "", "onHelperSetup", "onAbout", "initialHistoryCallId", "", "updateAvailable", "focusRequest", "", "onOpenVoiceCatalog", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ZILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CallSettingsWorkspace", "taskDraft", "Lcom/wangzan101/mika/calls/ui/CallTaskDraft;", "onVoiceProfiles", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/ui/CallTaskDraft;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZILjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "CallWorkspaceTabs", UiStates.SELECTED, "Lcom/wangzan101/mika/calls/ui/CallWorkspaceTab;", "onSelect", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/calls/ui/CallWorkspaceTab;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "callTabColors", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "(Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/ui/theme/MikaColors;", "CallFeedback", "result", "Lcom/wangzan101/mika/calls/CallActionResult;", "(Lcom/wangzan101/mika/calls/CallActionResult;Landroidx/compose/runtime/Composer;I)V", "CurrentCallCard", "state", "Lcom/wangzan101/mika/calls/CallRuntimeState;", "feedback", "canAnswer", "canControl", "modifier", "Landroidx/compose/ui/Modifier;", "onAnswer", "onHangup", "onTakeover", "onCancelAuto", "onTranscript", "onSendDtmf", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/wangzan101/mika/calls/CallRuntimeState;Lcom/wangzan101/mika/calls/CallActionResult;ZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "LiveCallTranscript", "callId", "lines", "", "Lcom/wangzan101/mika/calls/CallTranscriptLine;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "CallReceivePage", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "ready", "missing", "Lcom/wangzan101/mika/calls/ui/CallSetupStep;", "controlsEnabled", "canStartStandby", "standbyNeedsSetup", "onSetup", "onToggle", "onRules", "onBypass", "onProfile", "onResume", "onStartStandby", "(Lcom/wangzan101/mika/calls/CallConfig;Lcom/wangzan101/mika/calls/CallRuntimeState;ZLjava/util/List;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CallPreferencesPage", "voiceNeedsChange", "canConfigure", "voiceSummary", "stopBusy", "onStop", "onChecklist", "onAudio", "onDefaultSim", "onSummaryEnabled", "(Lcom/wangzan101/mika/calls/CallConfig;Lcom/wangzan101/mika/calls/CallRuntimeState;Ljava/util/List;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "callVoiceShort", ShellService.KEY_COPY_SUMMARY, "autoAnswerSummary", "(Lcom/wangzan101/mika/calls/CallConfig;Lcom/wangzan101/mika/calls/CallRuntimeState;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "rulesSummary", "(Lcom/wangzan101/mika/calls/CallConfig;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "CallFoldRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", TerminalActivity.EXTRA_TITLE, UiStates.EXPANDED, "testTag", "subtitle", "value", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CallExpandIcon", "(ZLandroidx/compose/runtime/Composer;I)V", "CallPrimaryButton", "text", PocketGuardManager.ENABLED, "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "directionLabel", "direction", "Lcom/wangzan101/mika/calls/CallDirection;", "(Lcom/wangzan101/mika/calls/CallDirection;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "phaseLabel", "phase", "Lcom/wangzan101/mika/calls/CallPhase;", "(Lcom/wangzan101/mika/calls/CallPhase;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "CallProfileDialog", "onDismiss", "onSave", "Lkotlin/Function2;", "(Lcom/wangzan101/mika/calls/CallConfig;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_release", "instructionsOpen", "voiceProfilesOpen", "handledFocusRequest", "history", "Lcom/wangzan101/mika/calls/CallRecord;", "busy", "controlBusy", "settingsBusy", "lastAction", "lastActionWasLockedDial", "tab", "liveNavigation", "handledLiveNavigation", "taskNavigation", "handledTaskNavigation", "pendingReuse", "Lkotlin/Pair;", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "dialog", "Lcom/wangzan101/mika/calls/ui/CallDialog;", "audioOpen", "settingsOpen", "checklistOpen", "showActiveTask", "keypadCallId", "simOpen", "greeting", PageDialog.PROMPT, "seconds", "error"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallSettingsScreenKt {

    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[CallDialog.values().length];
            try {
                iArr[CallDialog.Rules.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallDialog.Bypass.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallDialog.Profile.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CallAutoAnswerStage.values().length];
            try {
                iArr2[CallAutoAnswerStage.COUNTDOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CallAutoAnswerStage.PREPARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CallAutoAnswerStage.ANSWERING.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CallAutoAnswerStage.OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CallAutoAnswerStage.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CallAutoAnswerStage.STANDBY.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CallAutoAnswerStage.BUSY.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CallAutoAnswerStage.PAUSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[CallPhase.values().length];
            try {
                iArr3[CallPhase.DIALING.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[CallPhase.RINGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[CallPhase.CONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[CallPhase.ACTIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[CallPhase.HOLDING.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[CallPhase.DISCONNECTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[CallPhase.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[CallPhase.IDLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallExpandIcon$lambda$171(boolean z, int i, Composer composer, int i2) {
        CallExpandIcon(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFeedback$lambda$128(CallActionResult callActionResult, int i, Composer composer, int i2) {
        CallFeedback(callActionResult, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFoldRow$lambda$170(ImageVector imageVector, String str, boolean z, String str2, String str3, String str4, Function0 function0, int i, int i2, Composer composer, int i3) {
        CallFoldRow(imageVector, str, z, str2, str3, str4, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallPreferencesPage$lambda$158(CallConfig callConfig, CallRuntimeState callRuntimeState, List list, boolean z, boolean z2, String str, boolean z3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, int i, int i2, Composer composer, int i3) {
        CallPreferencesPage(callConfig, callRuntimeState, list, z, z2, str, z3, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallPrimaryButton$lambda$172(String str, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        CallPrimaryButton(str, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallProfileDialog$lambda$194(CallConfig callConfig, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        CallProfileDialog(callConfig, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallReceivePage$lambda$153(CallConfig callConfig, CallRuntimeState callRuntimeState, boolean z, List list, boolean z2, boolean z3, boolean z4, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, int i, int i2, Composer composer, int i3) {
        CallReceivePage(callConfig, callRuntimeState, z, list, z2, z3, z4, function0, function1, function2, function3, function4, function5, function6, function7, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsScreen$lambda$23(CallRuntime callRuntime, Function0 function0, Function0 function1, boolean z, Function0 function2, Function0 function3, String str, boolean z2, int i, Function0 function4, int i2, int i3, Composer composer, int i4) {
        CallSettingsScreen(callRuntime, function0, function1, z, function2, function3, str, z2, i, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$102(CallRuntime callRuntime, CallTaskDraft callTaskDraft, Function0 function0, Function0 function1, Function0 function2, boolean z, Function0 function3, Function0 function4, boolean z2, int i, String str, int i2, int i3, Composer composer, int i4) {
        CallSettingsWorkspace(callRuntime, callTaskDraft, function0, function1, function2, z, function3, function4, z2, i, str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$109(CallRuntime callRuntime, CallTaskDraft callTaskDraft, Function0 function0, Function0 function1, Function0 function2, boolean z, Function0 function3, Function0 function4, boolean z2, int i, String str, int i2, int i3, Composer composer, int i4) {
        CallSettingsWorkspace(callRuntime, callTaskDraft, function0, function1, function2, z, function3, function4, z2, i, str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$114(CallRuntime callRuntime, CallTaskDraft callTaskDraft, Function0 function0, Function0 function1, Function0 function2, boolean z, Function0 function3, Function0 function4, boolean z2, int i, String str, int i2, int i3, Composer composer, int i4) {
        CallSettingsWorkspace(callRuntime, callTaskDraft, function0, function1, function2, z, function3, function4, z2, i, str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$124(CallRuntime callRuntime, CallTaskDraft callTaskDraft, Function0 function0, Function0 function1, Function0 function2, boolean z, Function0 function3, Function0 function4, boolean z2, int i, String str, int i2, int i3, Composer composer, int i4) {
        CallSettingsWorkspace(callRuntime, callTaskDraft, function0, function1, function2, z, function3, function4, z2, i, str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallWorkspaceTabs$lambda$125(CallWorkspaceTab callWorkspaceTab, Function1 function1, int i, Composer composer, int i2) {
        CallWorkspaceTabs(callWorkspaceTab, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentCallCard$lambda$142(CallRuntimeState callRuntimeState, CallActionResult callActionResult, boolean z, boolean z2, Modifier modifier, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function3 function5, int i, int i2, int i3, Composer composer, int i4) {
        CurrentCallCard(callRuntimeState, callActionResult, z, z2, modifier, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveCallTranscript$lambda$152(String str, List list, int i, Composer composer, int i2) {
        LiveCallTranscript(str, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$CallPreferencesPage(CallConfig callConfig, CallRuntimeState callRuntimeState, List list, boolean z, boolean z2, String str, boolean z3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Composer composer, int i, int i2) {
        CallPreferencesPage(callConfig, callRuntimeState, list, z, z2, str, z3, function0, function1, function2, function3, function4, function5, composer, i, i2);
    }

    public static final /* synthetic */ CallConfig access$CallSettingsWorkspace$lambda$24(State state) {
        return CallSettingsWorkspace$lambda$24(state);
    }

    public static final /* synthetic */ CallRuntimeState access$CallSettingsWorkspace$lambda$25(State state) {
        return CallSettingsWorkspace$lambda$25(state);
    }

    public static final /* synthetic */ boolean access$CallSettingsWorkspace$lambda$31(MutableState mutableState) {
        return CallSettingsWorkspace$lambda$31(mutableState);
    }

    public static final /* synthetic */ boolean access$CallSettingsWorkspace$lambda$34(MutableState mutableState) {
        return CallSettingsWorkspace$lambda$34(mutableState);
    }

    public static final /* synthetic */ CallActionResult access$CallSettingsWorkspace$lambda$43(MutableState mutableState) {
        return CallSettingsWorkspace$lambda$43(mutableState);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0158  */
    /* JADX WARN: Code duplicated, block: B:115:0x015b  */
    /* JADX WARN: Code duplicated, block: B:116:0x015e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0163  */
    /* JADX WARN: Code duplicated, block: B:120:0x0166  */
    /* JADX WARN: Code duplicated, block: B:123:0x016d  */
    /* JADX WARN: Code duplicated, block: B:125:0x017c  */
    /* JADX WARN: Code duplicated, block: B:127:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0190  */
    /* JADX WARN: Code duplicated, block: B:131:0x019f  */
    /* JADX WARN: Code duplicated, block: B:133:0x01af  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:154:0x0209  */
    /* JADX WARN: Code duplicated, block: B:157:0x0241  */
    /* JADX WARN: Code duplicated, block: B:160:0x0279  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:170:0x030b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0313  */
    /* JADX WARN: Code duplicated, block: B:175:0x033d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0346  */
    /* JADX WARN: Code duplicated, block: B:182:0x035c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0364  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:191:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    public static final void CallSettingsScreen(final CallRuntime runtime, Function0<Unit> function0, final Function0<Unit> onBack, boolean z, Function0<Unit> function1, Function0<Unit> function2, String str, boolean z2, int i, Function0<Unit> function3, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Function0<Unit> function4;
        boolean z3;
        Function0<Unit> function5;
        Function0<Unit> function6;
        String str2;
        boolean z4;
        int i20;
        Function0<Unit> function7;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        final MutableState mutableState2;
        Object objRememberedValue3;
        MutableIntState mutableIntState;
        Object objRememberedValue4;
        boolean z5;
        boolean zChanged;
        CallSettingsScreenKt$CallSettingsScreen$4$1 callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue;
        boolean z6;
        boolean zChanged2;
        Object objRememberedValue5;
        Composer composer2;
        final boolean z7;
        final Function0<Unit> function8;
        final Function0<Unit> function9;
        final String str3;
        final boolean z8;
        final int i21;
        final Function0<Unit> function10;
        Object objRememberedValue6;
        Object objRememberedValue7;
        Object objRememberedValue8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-658699968);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i22 = i3 & 2;
        if (i22 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
            }
            if ((i3 & 4) != 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(onBack)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    i10 = i3 & 32;
                    if (i10 != 0) {
                        if ((196608 & i2) == 0) {
                            if (composerStartRestartGroup.changedInstance(function2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i4 |= i11;
                        }
                        i12 = i3 & 64;
                        if (i12 != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(str)) {
                                i13 = 1048576;
                            } else {
                                i13 = 524288;
                            }
                            i4 |= i13;
                        }
                        i14 = i3 & 128;
                        if (i14 != 0) {
                            i4 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i4 |= i15;
                        }
                        i16 = i3 & 256;
                        if (i16 != 0) {
                            i4 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(i)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i4 |= i17;
                        }
                        i18 = i3 & 512;
                        if (i18 != 0) {
                            i4 |= LZMA2Options.DICT_SIZE_MAX;
                        } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i4 |= i19;
                        }
                        if ((i4 & 306783379) != 306783378 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            function4 = function0;
                            z7 = z;
                            function8 = function1;
                            function9 = function2;
                            str3 = str;
                            z8 = z2;
                            i21 = i;
                            function10 = function3;
                            composer2 = composerStartRestartGroup;
                        } else {
                            if (i22 != 0) {
                                function4 = null;
                            } else {
                                function4 = function0;
                            }
                            if (i6 != 0) {
                                z3 = false;
                            } else {
                                z3 = z;
                            }
                            if (i8 != 0) {
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                function5 = (Function0) objRememberedValue8;
                            } else {
                                function5 = function1;
                            }
                            if (i10 != 0) {
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                function6 = (Function0) objRememberedValue7;
                            } else {
                                function6 = function2;
                            }
                            if (i12 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (i14 != 0) {
                                z4 = false;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i20 = 0;
                            } else {
                                i20 = i;
                            }
                            if (i18 != 0) {
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                function7 = (Function0) objRememberedValue6;
                            } else {
                                function7 = function3;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                            }
                            Object[] objArr = new Object[0];
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                            Object[] objArr2 = new Object[0];
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                            Object[] objArr3 = new Object[0];
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                            SaveableStateHolder saveableStateHolderRememberSaveableStateHolder = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                            Object[] objArr4 = new Object[0];
                            Saver<CallTaskDraft, Object> saver = CallTaskDraft.INSTANCE.getSaver();
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            CallTaskDraft callTaskDraft = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) saver, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                            Integer numValueOf = Integer.valueOf(i20);
                            composerStartRestartGroup.startReplaceGroup(-1224400529);
                            if ((234881024 & i4) == 67108864) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                                composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                            if (!CallSettingsScreen$lambda$12(mutableState2) || CallSettingsScreen$lambda$8(mutableState)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                            composer2 = composerStartRestartGroup;
                            SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder, callTaskDraft, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z7 = z3;
                            function8 = function5;
                            function9 = function6;
                            str3 = str2;
                            z8 = z4;
                            i21 = i20;
                            function10 = function7;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final Function0<Unit> function11 = function4;
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function11, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i4 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    i16 = i3 & 256;
                    if (i16 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i4 |= i17;
                    }
                    i18 = i3 & 512;
                    if (i18 != 0) {
                        i4 |= LZMA2Options.DICT_SIZE_MAX;
                    } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i4 |= i19;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr5 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr6 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr7 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr7, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder2 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr8 = new Object[0];
                        Saver<CallTaskDraft, Object> saver2 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft2 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr8, (Saver) saver2, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf2 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder2, callTaskDraft2, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    } else {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr9 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr10 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr11 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder3 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr12 = new Object[0];
                        Saver<CallTaskDraft, Object> saver3 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft3 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr12, (Saver) saver3, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf3 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder3, callTaskDraft3, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function0 function12 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function12, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                i10 = i3 & 32;
                if (i10 != 0) {
                    if ((196608 & i2) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i4 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    i16 = i3 & 256;
                    if (i16 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i4 |= i17;
                    }
                    i18 = i3 & 512;
                    if (i18 != 0) {
                        i4 |= LZMA2Options.DICT_SIZE_MAX;
                    } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i4 |= i19;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr13 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr13, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr14 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr14, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr15 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr15, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder4 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr16 = new Object[0];
                        Saver<CallTaskDraft, Object> saver4 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft4 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr16, (Saver) saver4, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf4 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder4, callTaskDraft4, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    } else {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr17 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr17, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr18 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr18, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr19 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr19, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder5 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr110 = new Object[0];
                        Saver<CallTaskDraft, Object> saver5 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft5 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr110, (Saver) saver5, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf5 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder5, callTaskDraft5, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function0 function13 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function13, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 256;
                if (i16 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 512;
                if (i18 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i4 |= i19;
                }
                if ((i4 & 306783379) != 306783378) {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr111 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr112 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr112, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr113 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr113, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder6 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr114 = new Object[0];
                    Saver<CallTaskDraft, Object> saver6 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft6 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr114, (Saver) saver6, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf6 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder6, callTaskDraft6, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                } else {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr115 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr115, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr116 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr116, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr117 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr117, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder7 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr118 = new Object[0];
                    Saver<CallTaskDraft, Object> saver7 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft7 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr118, (Saver) saver7, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf7 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder7, callTaskDraft7, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0 function14 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function14, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    if ((196608 & i2) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i4 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    i16 = i3 & 256;
                    if (i16 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i4 |= i17;
                    }
                    i18 = i3 & 512;
                    if (i18 != 0) {
                        i4 |= LZMA2Options.DICT_SIZE_MAX;
                    } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i4 |= i19;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr119 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr119, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1110 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1110, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1111 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1111, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder8 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr1112 = new Object[0];
                        Saver<CallTaskDraft, Object> saver8 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft8 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1112, (Saver) saver8, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf8 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder8, callTaskDraft8, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    } else {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr1113 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1113, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1114 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1114, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1115 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1115, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder9 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr1116 = new Object[0];
                        Saver<CallTaskDraft, Object> saver9 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft9 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1116, (Saver) saver9, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf9 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder9, callTaskDraft9, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function0 function15 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function15, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 256;
                if (i16 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 512;
                if (i18 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i4 |= i19;
                }
                if ((i4 & 306783379) != 306783378) {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr1117 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1117, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr1118 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1118, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr1119 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1119, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder10 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr11110 = new Object[0];
                    Saver<CallTaskDraft, Object> saver10 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft10 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11110, (Saver) saver10, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf10 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf10, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder10, callTaskDraft10, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                } else {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr11111 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11112 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11112, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11113 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11113, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder11 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr11114 = new Object[0];
                    Saver<CallTaskDraft, Object> saver11 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft11 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11114, (Saver) saver11, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf11 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder11, callTaskDraft11, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0 function16 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function16, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 256;
                if (i16 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 512;
                if (i18 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i4 |= i19;
                }
                if ((i4 & 306783379) != 306783378) {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr11115 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11115, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11116 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11116, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11117 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11117, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder12 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr11118 = new Object[0];
                    Saver<CallTaskDraft, Object> saver12 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft12 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11118, (Saver) saver12, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf12 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf12, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder12, callTaskDraft12, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                } else {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr11119 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11119, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr111110 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111110, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr111111 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111111, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder13 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr111112 = new Object[0];
                    Saver<CallTaskDraft, Object> saver13 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft13 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr111112, (Saver) saver13, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf13 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf13, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder13, callTaskDraft13, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0 function17 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function17, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            i16 = i3 & 256;
            if (i16 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i4 |= i17;
            }
            i18 = i3 & 512;
            if (i18 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i4 |= i19;
            }
            if ((i4 & 306783379) != 306783378) {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr111113 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111113, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr111114 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111114, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr111115 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111115, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder14 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr111116 = new Object[0];
                Saver<CallTaskDraft, Object> saver14 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft14 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr111116, (Saver) saver14, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf14 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf14, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder14, callTaskDraft14, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            } else {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr111117 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111117, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr111118 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111118, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr111119 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111119, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder15 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr1111110 = new Object[0];
                Saver<CallTaskDraft, Object> saver15 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft15 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1111110, (Saver) saver15, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf15 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf15, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder15, callTaskDraft15, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function18 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function18, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(onBack)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    if ((196608 & i2) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i4 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    i16 = i3 & 256;
                    if (i16 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i4 |= i17;
                    }
                    i18 = i3 & 512;
                    if (i18 != 0) {
                        i4 |= LZMA2Options.DICT_SIZE_MAX;
                    } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i4 |= i19;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr1111111 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1111112 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111112, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1111113 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1111113, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder16 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr1111114 = new Object[0];
                        Saver<CallTaskDraft, Object> saver16 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft16 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1111114, (Saver) saver16, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf16 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf16, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder16, callTaskDraft16, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    } else {
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function0;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function0) objRememberedValue8;
                        } else {
                            function5 = function1;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function0) objRememberedValue7;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i20 = 0;
                        } else {
                            i20 = i;
                        }
                        if (i18 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function7 = (Function0) objRememberedValue6;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                        }
                        Object[] objArr1111115 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111115, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1111116 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111116, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        Object[] objArr1111117 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1111117, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                        SaveableStateHolder saveableStateHolderRememberSaveableStateHolder17 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                        Object[] objArr1111118 = new Object[0];
                        Saver<CallTaskDraft, Object> saver17 = CallTaskDraft.INSTANCE.getSaver();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CallTaskDraft callTaskDraft17 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1111118, (Saver) saver17, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                        Integer numValueOf17 = Integer.valueOf(i20);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((234881024 & i4) == 67108864) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        } else {
                            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(numValueOf17, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                        if (CallSettingsScreen$lambda$12(mutableState2)) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder17, callTaskDraft17, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z7 = z3;
                        function8 = function5;
                        function9 = function6;
                        str3 = str2;
                        z8 = z4;
                        i21 = i20;
                        function10 = function7;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function0 function19 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function19, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 256;
                if (i16 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 512;
                if (i18 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i4 |= i19;
                }
                if ((i4 & 306783379) != 306783378) {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr1111119 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111119, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11111110 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111110, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11111111 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11111111, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder18 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr11111112 = new Object[0];
                    Saver<CallTaskDraft, Object> saver18 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft18 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11111112, (Saver) saver18, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf18 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf18, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder18, callTaskDraft18, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                } else {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr11111113 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111113, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11111114 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111114, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11111115 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11111115, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder19 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr11111116 = new Object[0];
                    Saver<CallTaskDraft, Object> saver19 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft19 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11111116, (Saver) saver19, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf19 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf19, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder19, callTaskDraft19, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0 function110 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function110, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 256;
                if (i16 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 512;
                if (i18 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i4 |= i19;
                }
                if ((i4 & 306783379) != 306783378) {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr11111117 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111117, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11111118 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111118, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr11111119 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11111119, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder110 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr111111110 = new Object[0];
                    Saver<CallTaskDraft, Object> saver110 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft110 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr111111110, (Saver) saver110, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf110 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf110, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder110, callTaskDraft110, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                } else {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr111111111 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111111, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr111111112 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111112, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr111111113 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111111113, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder111 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr111111114 = new Object[0];
                    Saver<CallTaskDraft, Object> saver111 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft111 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr111111114, (Saver) saver111, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf111 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf111, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder111, callTaskDraft111, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0 function111 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function111, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            i16 = i3 & 256;
            if (i16 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i4 |= i17;
            }
            i18 = i3 & 512;
            if (i18 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i4 |= i19;
            }
            if ((i4 & 306783379) != 306783378) {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr111111115 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111115, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr111111116 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111116, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr111111117 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111111117, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder112 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr111111118 = new Object[0];
                Saver<CallTaskDraft, Object> saver112 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft112 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr111111118, (Saver) saver112, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf112 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf112, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder112, callTaskDraft112, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            } else {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr111111119 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111119, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr1111111110 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111110, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr1111111111 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1111111111, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder113 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr1111111112 = new Object[0];
                Saver<CallTaskDraft, Object> saver113 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft113 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1111111112, (Saver) saver113, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf113 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf113, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder113, callTaskDraft113, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function112 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function112, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 256;
                if (i16 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 512;
                if (i18 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i4 |= i19;
                }
                if ((i4 & 306783379) != 306783378) {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr1111111113 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111113, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr1111111114 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111114, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr1111111115 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1111111115, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder114 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr1111111116 = new Object[0];
                    Saver<CallTaskDraft, Object> saver114 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft114 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1111111116, (Saver) saver114, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf114 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf114, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder114, callTaskDraft114, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                } else {
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function0;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue8;
                    } else {
                        function5 = function1;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i20 = 0;
                    } else {
                        i20 = i;
                    }
                    if (i18 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                    }
                    Object[] objArr1111111117 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111117, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr1111111118 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111118, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr1111111119 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1111111119, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    SaveableStateHolder saveableStateHolderRememberSaveableStateHolder115 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                    Object[] objArr11111111110 = new Object[0];
                    Saver<CallTaskDraft, Object> saver115 = CallTaskDraft.INSTANCE.getSaver();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CallTaskDraft callTaskDraft115 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11111111110, (Saver) saver115, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                    Integer numValueOf115 = Integer.valueOf(i20);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((234881024 & i4) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    } else {
                        callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf115, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                    if (CallSettingsScreen$lambda$12(mutableState2)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder115, callTaskDraft115, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z3;
                    function8 = function5;
                    function9 = function6;
                    str3 = str2;
                    z8 = z4;
                    i21 = i20;
                    function10 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0 function113 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function113, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            i16 = i3 & 256;
            if (i16 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i4 |= i17;
            }
            i18 = i3 & 512;
            if (i18 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i4 |= i19;
            }
            if ((i4 & 306783379) != 306783378) {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr11111111111 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111111111, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr11111111112 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111111112, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr11111111113 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11111111113, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder116 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr11111111114 = new Object[0];
                Saver<CallTaskDraft, Object> saver116 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft116 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11111111114, (Saver) saver116, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf116 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf116, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder116, callTaskDraft116, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            } else {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr11111111115 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111111115, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr11111111116 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111111116, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr11111111117 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr11111111117, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder117 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr11111111118 = new Object[0];
                Saver<CallTaskDraft, Object> saver117 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft117 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr11111111118, (Saver) saver117, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf117 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf117, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder117, callTaskDraft117, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function114 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function114, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        i10 = i3 & 32;
        if (i10 != 0) {
            if ((196608 & i2) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            i16 = i3 & 256;
            if (i16 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i4 |= i17;
            }
            i18 = i3 & 512;
            if (i18 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i4 |= i19;
            }
            if ((i4 & 306783379) != 306783378) {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr11111111119 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11111111119, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr111111111110 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111111110, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr111111111111 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111111111111, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder118 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr111111111112 = new Object[0];
                Saver<CallTaskDraft, Object> saver118 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft118 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr111111111112, (Saver) saver118, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf118 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf118, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder118, callTaskDraft118, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            } else {
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function0;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue8;
                } else {
                    function5 = function1;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i20 = 0;
                } else {
                    i20 = i;
                }
                if (i18 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
                }
                Object[] objArr111111111113 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111111113, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr111111111114 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111111114, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr111111111115 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111111111115, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder119 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                Object[] objArr111111111116 = new Object[0];
                Saver<CallTaskDraft, Object> saver119 = CallTaskDraft.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CallTaskDraft callTaskDraft119 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr111111111116, (Saver) saver119, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
                Integer numValueOf119 = Integer.valueOf(i20);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((234881024 & i4) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                } else {
                    callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf119, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
                if (CallSettingsScreen$lambda$12(mutableState2)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder119, callTaskDraft119, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z3;
                function8 = function5;
                function9 = function6;
                str3 = str2;
                z8 = z4;
                i21 = i20;
                function10 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function115 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function115, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i12 = i3 & 64;
        if (i12 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changed(str)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i4 |= i13;
        }
        i14 = i3 & 128;
        if (i14 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changed(z2)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i4 |= i15;
        }
        i16 = i3 & 256;
        if (i16 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i4 |= i17;
        }
        i18 = i3 & 512;
        if (i18 != 0) {
            i4 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i19 = 536870912;
            } else {
                i19 = 268435456;
            }
            i4 |= i19;
        }
        if ((i4 & 306783379) != 306783378) {
            if (i22 != 0) {
                function4 = null;
            } else {
                function4 = function0;
            }
            if (i6 != 0) {
                z3 = false;
            } else {
                z3 = z;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function0) objRememberedValue8;
            } else {
                function5 = function1;
            }
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function0) objRememberedValue7;
            } else {
                function6 = function2;
            }
            if (i12 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i14 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            if (i16 != 0) {
                i20 = 0;
            } else {
                i20 = i;
            }
            if (i18 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = (Function0) objRememberedValue6;
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
            }
            Object[] objArr111111111117 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111111117, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr111111111118 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111111111118, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr111111111119 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr111111111119, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            SaveableStateHolder saveableStateHolderRememberSaveableStateHolder1110 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
            Object[] objArr1111111111110 = new Object[0];
            Saver<CallTaskDraft, Object> saver1110 = CallTaskDraft.INSTANCE.getSaver();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            CallTaskDraft callTaskDraft1110 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1111111111110, (Saver) saver1110, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
            Integer numValueOf1110 = Integer.valueOf(i20);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((234881024 & i4) == 67108864) {
                z5 = true;
            } else {
                z5 = false;
            }
            zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
            } else {
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf1110, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
            if (CallSettingsScreen$lambda$12(mutableState2)) {
                z6 = true;
            } else {
                z6 = true;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
            composer2 = composerStartRestartGroup;
            SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder1110, callTaskDraft1110, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z7 = z3;
            function8 = function5;
            function9 = function6;
            str3 = str2;
            z8 = z4;
            i21 = i20;
            function10 = function7;
        } else {
            if (i22 != 0) {
                function4 = null;
            } else {
                function4 = function0;
            }
            if (i6 != 0) {
                z3 = false;
            } else {
                z3 = z;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function0) objRememberedValue8;
            } else {
                function5 = function1;
            }
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function0) objRememberedValue7;
            } else {
                function6 = function2;
            }
            if (i12 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i14 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            if (i16 != 0) {
                i20 = 0;
            } else {
                i20 = i;
            }
            if (i18 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = (Function0) objRememberedValue6;
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-658699968, i4, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen (CallSettingsScreen.kt:56)");
            }
            Object[] objArr1111111111111 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$7$lambda$6();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111111111, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr1111111111112 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$11$lambda$10();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1111111111112, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr1111111111113 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$15$lambda$14();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr1111111111113, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            SaveableStateHolder saveableStateHolderRememberSaveableStateHolder1111 = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
            Object[] objArr1111111111114 = new Object[0];
            Saver<CallTaskDraft, Object> saver1111 = CallTaskDraft.INSTANCE.getSaver();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$19$lambda$18();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            CallTaskDraft callTaskDraft1111 = (CallTaskDraft) RememberSaveableKt.m3428rememberSaveable(objArr1111111111114, (Saver) saver1111, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 4);
            Integer numValueOf1111 = Integer.valueOf(i20);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((234881024 & i4) == 67108864) {
                z5 = true;
            } else {
                z5 = false;
            }
            zChanged = z5 | composerStartRestartGroup.changed(mutableIntState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2);
            callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
            } else {
                callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue = new CallSettingsScreenKt$CallSettingsScreen$4$1(i20, mutableIntState, mutableState, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf1111, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callSettingsScreenKt$CallSettingsScreen$4$1RememberedValue, composerStartRestartGroup, (i4 >> 24) & 14);
            if (CallSettingsScreen$lambda$12(mutableState2)) {
                z6 = true;
            } else {
                z6 = true;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallSettingsScreen$lambda$22$lambda$21(mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
            composer2 = composerStartRestartGroup;
            SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(1630612306, true, new AnonymousClass6(runtime, mutableState2, function7, mutableState, saveableStateHolderRememberSaveableStateHolder1111, callTaskDraft1111, onBack, function4, z3, function5, function6, z4, i20, str2), composer2, 54), composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z7 = z3;
            function8 = function5;
            function9 = function6;
            str3 = str2;
            z8 = z4;
            i21 = i20;
            function10 = function7;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0 function116 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallSettingsScreen$lambda$23(runtime, function116, onBack, z7, function8, function9, str3, z8, i21, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallSettingsScreen$lambda$7$lambda$6() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallSettingsScreen$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsScreen$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallSettingsScreen$lambda$11$lambda$10() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallSettingsScreen$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState CallSettingsScreen$lambda$15$lambda$14() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CallSettingsScreen$lambda$16(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallTaskDraft CallSettingsScreen$lambda$19$lambda$18() {
        return new CallTaskDraft();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsScreen$lambda$22$lambda$21(MutableState mutableState, MutableState mutableState2) {
        CallSettingsScreen$lambda$13(mutableState, false);
        CallSettingsScreen$lambda$9(mutableState2, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int $focusRequest;
        final /* synthetic */ String $initialHistoryCallId;
        final /* synthetic */ MutableState<Boolean> $instructionsOpen$delegate;
        final /* synthetic */ Function0<Unit> $onAbout;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function0<Unit> $onHelperSetup;
        final /* synthetic */ Function0<Unit> $onInstructions;
        final /* synthetic */ Function0<Unit> $onOpenVoiceCatalog;
        final /* synthetic */ CallRuntime $runtime;
        final /* synthetic */ boolean $standalone;
        final /* synthetic */ CallTaskDraft $taskDraft;
        final /* synthetic */ boolean $updateAvailable;
        final /* synthetic */ MutableState<Boolean> $voiceProfilesOpen$delegate;
        final /* synthetic */ SaveableStateHolder $workspaceState;

        AnonymousClass6(CallRuntime callRuntime, MutableState<Boolean> mutableState, Function0<Unit> function0, MutableState<Boolean> mutableState2, SaveableStateHolder saveableStateHolder, CallTaskDraft callTaskDraft, Function0<Unit> function1, Function0<Unit> function2, boolean z, Function0<Unit> function3, Function0<Unit> function4, boolean z2, int i, String str) {
            this.$runtime = callRuntime;
            this.$voiceProfilesOpen$delegate = mutableState;
            this.$onOpenVoiceCatalog = function0;
            this.$instructionsOpen$delegate = mutableState2;
            this.$workspaceState = saveableStateHolder;
            this.$taskDraft = callTaskDraft;
            this.$onBack = function1;
            this.$onInstructions = function2;
            this.$standalone = z;
            this.$onHelperSetup = function3;
            this.$onAbout = function4;
            this.$updateAvailable = z2;
            this.$focusRequest = i;
            this.$initialHistoryCallId = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            CallSettingsScreenKt.CallSettingsScreen$lambda$13(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
            CallSettingsScreenKt.CallSettingsScreen$lambda$13(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsScreen$6$4, reason: invalid class name */
        /* JADX INFO: compiled from: CallSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ int $focusRequest;
            final /* synthetic */ String $initialHistoryCallId;
            final /* synthetic */ MutableState<Boolean> $instructionsOpen$delegate;
            final /* synthetic */ Function0<Unit> $onAbout;
            final /* synthetic */ Function0<Unit> $onBack;
            final /* synthetic */ Function0<Unit> $onHelperSetup;
            final /* synthetic */ Function0<Unit> $onInstructions;
            final /* synthetic */ CallRuntime $runtime;
            final /* synthetic */ boolean $standalone;
            final /* synthetic */ CallTaskDraft $taskDraft;
            final /* synthetic */ boolean $updateAvailable;
            final /* synthetic */ MutableState<Boolean> $voiceProfilesOpen$delegate;

            AnonymousClass4(CallRuntime callRuntime, CallTaskDraft callTaskDraft, Function0<Unit> function0, Function0<Unit> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, boolean z, Function0<Unit> function2, Function0<Unit> function3, boolean z2, int i, String str) {
                this.$runtime = callRuntime;
                this.$taskDraft = callTaskDraft;
                this.$onBack = function0;
                this.$onInstructions = function1;
                this.$instructionsOpen$delegate = mutableState;
                this.$voiceProfilesOpen$delegate = mutableState2;
                this.$standalone = z;
                this.$onHelperSetup = function2;
                this.$onAbout = function3;
                this.$updateAvailable = z2;
                this.$focusRequest = i;
                this.$initialHistoryCallId = str;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                CallSettingsScreenKt.CallSettingsScreen$lambda$9(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2035791378, i, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen.<anonymous>.<anonymous> (CallSettingsScreen.kt:83)");
                }
                CallRuntime callRuntime = this.$runtime;
                CallTaskDraft callTaskDraft = this.$taskDraft;
                Function0<Unit> function0 = this.$onBack;
                Function0<Unit> function1 = this.$onInstructions;
                composer.startReplaceGroup(-2109570625);
                if (function1 == null) {
                    composer.startReplaceGroup(5004770);
                    boolean zChanged = composer.changed(this.$instructionsOpen$delegate);
                    final MutableState<Boolean> mutableState = this.$instructionsOpen$delegate;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsScreen$6$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    function1 = (Function0) objRememberedValue;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$voiceProfilesOpen$delegate);
                final MutableState<Boolean> mutableState2 = this.$voiceProfilesOpen$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsScreen$6$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$3$lambda$2(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                CallSettingsScreenKt.CallSettingsWorkspace(callRuntime, callTaskDraft, function0, function1, (Function0) objRememberedValue2, this.$standalone, this.$onHelperSetup, this.$onAbout, this.$updateAvailable, this.$focusRequest, this.$initialHistoryCallId, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
                CallSettingsScreenKt.CallSettingsScreen$lambda$13(mutableState, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
            CallSettingsScreenKt.CallSettingsScreen$lambda$9(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1630612306, i, -1, "com.wangzan101.mika.calls.ui.CallSettingsScreen.<anonymous> (CallSettingsScreen.kt:75)");
            }
            if (CallSettingsScreenKt.CallSettingsScreen$lambda$12(this.$voiceProfilesOpen$delegate) && this.$runtime.getRealtimeMigrated()) {
                composer.startReplaceGroup(-644633106);
                CallRuntime callRuntime = this.$runtime;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$voiceProfilesOpen$delegate);
                final MutableState<Boolean> mutableState = this.$voiceProfilesOpen$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsScreen$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                CallVoiceSetupKt.CallVoiceScreen(callRuntime, (Function0) objRememberedValue, this.$onOpenVoiceCatalog, composer, 0);
                composer.endReplaceGroup();
            } else if (CallSettingsScreenKt.CallSettingsScreen$lambda$12(this.$voiceProfilesOpen$delegate)) {
                composer.startReplaceGroup(-644628240);
                CallRuntime callRuntime2 = this.$runtime;
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$voiceProfilesOpen$delegate);
                final MutableState<Boolean> mutableState2 = this.$voiceProfilesOpen$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsScreen$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.AnonymousClass6.invoke$lambda$3$lambda$2(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                CallVoiceProfilesScreenKt.CallVoiceProfilesScreen(callRuntime2, (Function0) objRememberedValue2, composer, 0);
                composer.endReplaceGroup();
            } else if (CallSettingsScreenKt.CallSettingsScreen$lambda$8(this.$instructionsOpen$delegate)) {
                composer.startReplaceGroup(-644625330);
                CallRuntime callRuntime3 = this.$runtime;
                composer.startReplaceGroup(5004770);
                boolean zChanged3 = composer.changed(this.$instructionsOpen$delegate);
                final MutableState<Boolean> mutableState3 = this.$instructionsOpen$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsScreen$6$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.AnonymousClass6.invoke$lambda$5$lambda$4(mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                CallInstructionsScreenKt.CallInstructionsScreen(callRuntime3, (Function0) objRememberedValue3, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-644622151);
                this.$workspaceState.SaveableStateProvider("call-workspace", ComposableLambdaKt.rememberComposableLambda(2035791378, true, new AnonymousClass4(this.$runtime, this.$taskDraft, this.$onBack, this.$onInstructions, this.$instructionsOpen$delegate, this.$voiceProfilesOpen$delegate, this.$standalone, this.$onHelperSetup, this.$onAbout, this.$updateAvailable, this.$focusRequest, this.$initialHistoryCallId), composer, 54), composer, 54);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to calculate best type for var: r3v42 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v42 ??, new type: int[]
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
    /* JADX WARN: Failed to calculate best type for var: r3v42 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v42 ??, new type: int[]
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v77 ??, new type: int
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
    public static final void CallSettingsWorkspace(com.wangzan101.mika.calls.CallRuntime r61, com.wangzan101.mika.calls.ui.CallTaskDraft r62, kotlin.jvm.functions.Function0<kotlin.Unit> r63, kotlin.jvm.functions.Function0<kotlin.Unit> r64, kotlin.jvm.functions.Function0<kotlin.Unit> r65, boolean r66, kotlin.jvm.functions.Function0<kotlin.Unit> r67, kotlin.jvm.functions.Function0<kotlin.Unit> r68, boolean r69, int r70, java.lang.String r71, androidx.compose.runtime.Composer r72, int r73, int r74) {
        /*
            Method dump skipped, instruction units count: 3073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallSettingsWorkspace(com.wangzan101.mika.calls.CallRuntime, com.wangzan101.mika.calls.ui.CallTaskDraft, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, int, java.lang.String, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallSettingsWorkspace$lambda$28(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallSettingsWorkspace$lambda$31(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallSettingsWorkspace$lambda$34(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CallSettingsWorkspace$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CallSettingsWorkspace$lambda$37(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallSettingsWorkspace$lambda$40(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CallSettingsWorkspace$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallActionResult CallSettingsWorkspace$lambda$43(MutableState<CallActionResult> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallSettingsWorkspace$lambda$46$lambda$45(String str) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str != null ? CallWorkspaceTab.History : CallWorkspaceTab.Receive, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallWorkspaceTab CallSettingsWorkspace$lambda$47(MutableState<CallWorkspaceTab> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CallSettingsWorkspace$lambda$51(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CallSettingsWorkspace$lambda$54(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState CallSettingsWorkspace$lambda$57$lambda$56() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CallSettingsWorkspace$lambda$58(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState CallSettingsWorkspace$lambda$61$lambda$60() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CallSettingsWorkspace$lambda$62(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState CallSettingsWorkspace$lambda$65$lambda$64() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CallSettingsWorkspace$lambda$66(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final Pair<String, CallTaskBrief> CallSettingsWorkspace$lambda$69(MutableState<Pair<String, CallTaskBrief>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallSettingsWorkspace$lambda$72$lambda$71() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final CallDialog CallSettingsWorkspace$lambda$73(MutableState<CallDialog> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallSettingsWorkspace$lambda$76$lambda$75() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean CallSettingsWorkspace$lambda$77(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$lambda$78(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallSettingsWorkspace$lambda$80$lambda$79() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean CallSettingsWorkspace$lambda$81(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$lambda$82(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallSettingsWorkspace$lambda$84$lambda$83() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean CallSettingsWorkspace$lambda$85(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$lambda$86(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$88$lambda$87(String str, MutableState mutableState) {
        mutableState.setValue(new CallActionResult(false, str));
        return Unit.INSTANCE;
    }

    static /* synthetic */ void CallSettingsWorkspace$perform$default(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        CallSettingsWorkspace$perform(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$perform(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableIntState mutableIntState, MutableState<Boolean> mutableState3, MutableState<CallActionResult> mutableState4, String str, boolean z, boolean z2, Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1) {
        boolean zCallSettingsWorkspace$lambda$31;
        if (z) {
            zCallSettingsWorkspace$lambda$31 = CallSettingsWorkspace$lambda$31(mutableState);
        } else {
            zCallSettingsWorkspace$lambda$31 = CallSettingsWorkspace$lambda$28(mutableState2) || CallSettingsWorkspace$lambda$31(mutableState);
        }
        if (zCallSettingsWorkspace$lambda$31) {
            return;
        }
        if (z) {
            CallSettingsWorkspace$lambda$32(mutableState, true);
        } else {
            CallSettingsWorkspace$lambda$29(mutableState2, true);
        }
        mutableIntState.setIntValue(CallSettingsWorkspace$lambda$37(mutableIntState) + 1);
        int iCallSettingsWorkspace$lambda$37 = CallSettingsWorkspace$lambda$37(mutableIntState);
        CallSettingsWorkspace$lambda$41(mutableState3, z2);
        mutableState4.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallSettingsScreenKt$CallSettingsWorkspace$perform$1(function1, iCallSettingsWorkspace$lambda$37, str, z, mutableIntState, mutableState4, mutableState, mutableState2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object CallSettingsWorkspace$save(String str, MutableState<Boolean> mutableState, CallRuntime callRuntime, MutableState<CallActionResult> mutableState2, Function1<? super CallConfig, CallConfig> function1, Continuation<? super Boolean> continuation) {
        CallSettingsScreenKt$CallSettingsWorkspace$save$1 callSettingsScreenKt$CallSettingsWorkspace$save$1;
        if (continuation instanceof CallSettingsScreenKt$CallSettingsWorkspace$save$1) {
            callSettingsScreenKt$CallSettingsWorkspace$save$1 = (CallSettingsScreenKt$CallSettingsWorkspace$save$1) continuation;
            if ((callSettingsScreenKt$CallSettingsWorkspace$save$1.label & Integer.MIN_VALUE) != 0) {
                callSettingsScreenKt$CallSettingsWorkspace$save$1.label -= Integer.MIN_VALUE;
            } else {
                callSettingsScreenKt$CallSettingsWorkspace$save$1 = new CallSettingsScreenKt$CallSettingsWorkspace$save$1(continuation);
            }
        } else {
            callSettingsScreenKt$CallSettingsWorkspace$save$1 = new CallSettingsScreenKt$CallSettingsWorkspace$save$1(continuation);
        }
        Object obj = callSettingsScreenKt$CallSettingsWorkspace$save$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = callSettingsScreenKt$CallSettingsWorkspace$save$1.label;
        boolean z = true;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (CallSettingsWorkspace$lambda$34(mutableState)) {
                        return Boxing.boxBoolean(false);
                    }
                    CallSettingsWorkspace$lambda$35(mutableState, true);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    CallSettingsScreenKt$CallSettingsWorkspace$save$2 callSettingsScreenKt$CallSettingsWorkspace$save$2 = new CallSettingsScreenKt$CallSettingsWorkspace$save$2(callRuntime, function1, null);
                    callSettingsScreenKt$CallSettingsWorkspace$save$1.L$0 = str;
                    callSettingsScreenKt$CallSettingsWorkspace$save$1.L$1 = mutableState;
                    callSettingsScreenKt$CallSettingsWorkspace$save$1.L$2 = mutableState2;
                    callSettingsScreenKt$CallSettingsWorkspace$save$1.label = 1;
                    Object objWithContext = BuildersKt.withContext(io2, callSettingsScreenKt$CallSettingsWorkspace$save$2, callSettingsScreenKt$CallSettingsWorkspace$save$1);
                    str = objWithContext;
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState2 = (MutableState) callSettingsScreenKt$CallSettingsWorkspace$save$1.L$2;
                    mutableState = (MutableState) callSettingsScreenKt$CallSettingsWorkspace$save$1.L$1;
                    String str2 = (String) callSettingsScreenKt$CallSettingsWorkspace$save$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str2;
                }
                CallSettingsWorkspace$lambda$35(mutableState, false);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                mutableState2.setValue(new CallActionResult(false, str));
                CallSettingsWorkspace$lambda$35(mutableState, false);
                z = false;
            }
            return Boxing.boxBoolean(z);
        } catch (Throwable th) {
            CallSettingsWorkspace$lambda$35(mutableState, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$91$lambda$90(CallRuntime callRuntime, String str, MutableState mutableState, MutableState mutableState2, CoroutineScope coroutineScope, MutableState mutableState3, MutableState mutableState4, MutableIntState mutableIntState, MutableState mutableState5) {
        CallSettingsWorkspace$perform$default(coroutineScope, mutableState3, mutableState4, mutableIntState, mutableState5, mutableState2, str, false, false, new CallSettingsScreenKt$CallSettingsWorkspace$prepare$1$1$1(callRuntime, str, mutableState, mutableState2, null), 384, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$93$lambda$92(CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str) {
        CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, false, false, new CallSettingsScreenKt$CallSettingsWorkspace$startStandby$1$1$1(callRuntime, null), 384, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$reuse(CallTaskDraft callTaskDraft, MutableState<CallWorkspaceTab> mutableState, MutableIntState mutableIntState, String str, CallTaskBrief callTaskBrief) {
        callTaskDraft.fill(str, callTaskBrief);
        mutableState.setValue(CallWorkspaceTab.Task);
        mutableIntState.setIntValue(CallSettingsWorkspace$lambda$62(mutableIntState) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$95$lambda$94(MutableState mutableState) {
        CallSettingsWorkspace$lambda$78(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$97$lambda$96(CoroutineScope coroutineScope, String str, MutableState mutableState, CallRuntime callRuntime, MutableState mutableState2, CallAudioMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallSettingsScreenKt$CallSettingsWorkspace$4$1$1(mode, str, mutableState, callRuntime, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$99$lambda$98(CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str, boolean z) {
        CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, false, false, new CallSettingsScreenKt$CallSettingsWorkspace$5$1$1(callRuntime, z, null), 384, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$101$lambda$100(MutableState mutableState) {
        CallSettingsWorkspace$lambda$78(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$104$lambda$103(MutableState mutableState) {
        CallSettingsWorkspace$lambda$86(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$106$lambda$105(MutableState mutableState) {
        CallSettingsWorkspace$lambda$86(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$108$lambda$107(MutableState mutableState) {
        CallSettingsWorkspace$lambda$78(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$14, reason: invalid class name */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $audioOpen$delegate;
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ boolean $canConfigure;
        final /* synthetic */ MutableState<Boolean> $checklistOpen$delegate;
        final /* synthetic */ State<CallConfig> $config$delegate;
        final /* synthetic */ MutableState<Boolean> $controlBusy$delegate;
        final /* synthetic */ String $failureText;
        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
        final /* synthetic */ boolean $idle;
        final /* synthetic */ MutableIntState $lastAction$delegate;
        final /* synthetic */ MutableState<Boolean> $lastActionWasLockedDial$delegate;
        final /* synthetic */ List<CallSetupStep> $missing;
        final /* synthetic */ Function0<Unit> $onVoiceProfiles;
        final /* synthetic */ CallRuntime $runtime;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $settingsBusy$delegate;
        final /* synthetic */ State<CallRuntimeState> $state$delegate;
        final /* synthetic */ String $voiceSummary;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass14(List<? extends CallSetupStep> list, boolean z, String str, CoroutineScope coroutineScope, String str2, CallRuntime callRuntime, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<CallActionResult> mutableState3, boolean z2, State<CallConfig> state, State<CallRuntimeState> state2, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableIntState mutableIntState, MutableState<Boolean> mutableState7) {
            this.$missing = list;
            this.$canConfigure = z;
            this.$voiceSummary = str;
            this.$scope = coroutineScope;
            this.$failureText = str2;
            this.$runtime = callRuntime;
            this.$onVoiceProfiles = function0;
            this.$checklistOpen$delegate = mutableState;
            this.$audioOpen$delegate = mutableState2;
            this.$feedback$delegate = mutableState3;
            this.$idle = z2;
            this.$config$delegate = state;
            this.$state$delegate = state2;
            this.$controlBusy$delegate = mutableState4;
            this.$settingsBusy$delegate = mutableState5;
            this.$busy$delegate = mutableState6;
            this.$lastAction$delegate = mutableIntState;
            this.$lastActionWasLockedDial$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v23 ??, still in use, count: 1, list:
              (r2v23 ?? I:java.lang.Object) from 0x01ae: INVOKE (r26v0 ?? I:androidx.compose.runtime.Composer), (r2v23 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:890)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v23 ??, still in use, count: 1, list:
              (r2v23 ?? I:java.lang.Object) from 0x01ae: INVOKE (r26v0 ?? I:androidx.compose.runtime.Composer), (r2v23 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:890)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str) {
            CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, true, false, new CallSettingsScreenKt$CallSettingsWorkspace$14$3$1$1(callRuntime, null), 256, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$86(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(MutableState mutableState) {
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$78(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(CoroutineScope coroutineScope, String str, MutableState mutableState, CallRuntime callRuntime, MutableState mutableState2, String str2) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallSettingsScreenKt$CallSettingsWorkspace$14$6$1$1(str2, str, mutableState, callRuntime, mutableState2, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(CoroutineScope coroutineScope, String str, MutableState mutableState, CallRuntime callRuntime, MutableState mutableState2, boolean z) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallSettingsScreenKt$CallSettingsWorkspace$14$7$1$1(z, str, mutableState, callRuntime, mutableState2, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$111$lambda$110(MutableState mutableState) {
        CallSettingsWorkspace$lambda$82(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$113$lambda$112(MutableState mutableState) {
        CallSettingsWorkspace$lambda$82(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$16, reason: invalid class name */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass16 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ boolean $canConfigure;
        final /* synthetic */ boolean $canStartStandby;
        final /* synthetic */ MutableState<Boolean> $checklistOpen$delegate;
        final /* synthetic */ State<CallConfig> $config$delegate;
        final /* synthetic */ MutableState<Boolean> $controlBusy$delegate;
        final /* synthetic */ CallDeviceControls $device;
        final /* synthetic */ MutableState<CallDialog> $dialog$delegate;
        final /* synthetic */ String $failureText;
        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
        final /* synthetic */ MutableIntState $handledLiveNavigation$delegate;
        final /* synthetic */ MutableIntState $handledTaskNavigation$delegate;
        final /* synthetic */ State<List<CallRecord>> $history$delegate;
        final /* synthetic */ boolean $idle;
        final /* synthetic */ String $initialHistoryCallId;
        final /* synthetic */ MutableIntState $lastAction$delegate;
        final /* synthetic */ MutableState<Boolean> $lastActionWasLockedDial$delegate;
        final /* synthetic */ MutableIntState $liveNavigation$delegate;
        final /* synthetic */ List<CallSetupStep> $missing;
        final /* synthetic */ Function0<Unit> $onAbout;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function0<Unit> $onInstructions;
        final /* synthetic */ Function0<Unit> $onVoiceProfiles;
        final /* synthetic */ String $pendingLockedDial;
        final /* synthetic */ MutableState<Pair<String, CallTaskBrief>> $pendingReuse$delegate;
        final /* synthetic */ boolean $ready;
        final /* synthetic */ CallRuntime $runtime;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $settingsBusy$delegate;
        final /* synthetic */ MutableState<Boolean> $settingsOpen$delegate;
        final /* synthetic */ boolean $standalone;
        final /* synthetic */ Function0<Unit> $startStandby;
        final /* synthetic */ State<CallRuntimeState> $state$delegate;
        final /* synthetic */ MutableState<CallWorkspaceTab> $tab$delegate;
        final /* synthetic */ SaveableStateHolder $tabStates;
        final /* synthetic */ CallTaskDraft $taskDraft;
        final /* synthetic */ MutableIntState $taskNavigation$delegate;
        final /* synthetic */ boolean $updateAvailable;
        final /* synthetic */ String $voiceSummary;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass16(boolean z, MutableState<Boolean> mutableState, Function0<Unit> function0, boolean z2, boolean z3, CoroutineScope coroutineScope, String str, CallRuntime callRuntime, MutableState<CallWorkspaceTab> mutableState2, String str2, SaveableStateHolder saveableStateHolder, Function0<Unit> function1, boolean z4, State<CallRuntimeState> state, MutableState<CallActionResult> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableIntState mutableIntState, MutableState<Boolean> mutableState6, MutableIntState mutableIntState2, MutableIntState mutableIntState3, MutableIntState mutableIntState4, MutableIntState mutableIntState5, CallDeviceControls callDeviceControls, MutableState<CallDialog> mutableState7, List<? extends CallSetupStep> list, boolean z5, MutableState<Boolean> mutableState8, Function0<Unit> function2, Function0<Unit> function3, CallTaskDraft callTaskDraft, String str3, Function0<Unit> function4, String str4, State<CallConfig> state2, MutableState<Boolean> mutableState9, boolean z6, State<? extends List<CallRecord>> state3, MutableState<Pair<String, CallTaskBrief>> mutableState10) {
            this.$standalone = z;
            this.$settingsOpen$delegate = mutableState;
            this.$onBack = function0;
            this.$idle = z2;
            this.$ready = z3;
            this.$scope = coroutineScope;
            this.$failureText = str;
            this.$runtime = callRuntime;
            this.$tab$delegate = mutableState2;
            this.$pendingLockedDial = str2;
            this.$tabStates = saveableStateHolder;
            this.$onAbout = function1;
            this.$updateAvailable = z4;
            this.$state$delegate = state;
            this.$feedback$delegate = mutableState3;
            this.$busy$delegate = mutableState4;
            this.$controlBusy$delegate = mutableState5;
            this.$lastAction$delegate = mutableIntState;
            this.$lastActionWasLockedDial$delegate = mutableState6;
            this.$liveNavigation$delegate = mutableIntState2;
            this.$taskNavigation$delegate = mutableIntState3;
            this.$handledTaskNavigation$delegate = mutableIntState4;
            this.$handledLiveNavigation$delegate = mutableIntState5;
            this.$device = callDeviceControls;
            this.$dialog$delegate = mutableState7;
            this.$missing = list;
            this.$canStartStandby = z5;
            this.$checklistOpen$delegate = mutableState8;
            this.$startStandby = function2;
            this.$onInstructions = function3;
            this.$taskDraft = callTaskDraft;
            this.$voiceSummary = str3;
            this.$onVoiceProfiles = function4;
            this.$initialHistoryCallId = str4;
            this.$config$delegate = state2;
            this.$settingsBusy$delegate = mutableState9;
            this.$canConfigure = z6;
            this.$history$delegate = state3;
            this.$pendingReuse$delegate = mutableState10;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$1$lambda$0(MutableState mutableState) {
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$82(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$4$lambda$3(String str, CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str2) {
            if (str != null) {
                CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str2, false, false, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$4$1$1$1(callRuntime, str, null), 384, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$7$lambda$6(String str, CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str2) {
            if (str != null) {
                CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str2, true, false, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$5$1$1$1(callRuntime, str, null), 256, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$9$lambda$8(String str, CallRuntime callRuntime, String str2, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4) {
            if (str != null) {
                CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str2, true, false, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$6$1$1(callRuntime, str, str2, null), 256, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$12$lambda$11(String str, CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str2) {
            if (str != null) {
                CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str2, true, false, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$7$1$1$1(callRuntime, str, null), 256, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$14$lambda$13(MutableState mutableState, MutableIntState mutableIntState) {
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$48(mutableState, CallWorkspaceTab.Receive);
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$52(mutableIntState, CallSettingsScreenKt.CallSettingsWorkspace$lambda$51(mutableIntState) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$17$lambda$16(CallRuntime callRuntime, String str, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str2) {
            CallSettingsScreenKt.CallSettingsWorkspace$perform(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str2, true, true, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$10$1$1(callRuntime, str, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$19$lambda$18(MutableState mutableState, CallWorkspaceTab it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$48(mutableState, it);
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final void invoke(androidx.compose.foundation.layout.BoxScope r66, androidx.compose.runtime.Composer r67, int r68) {
            /*
                Method dump skipped, instruction units count: 1484
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.AnonymousClass16.invoke(androidx.compose.foundation.layout.BoxScope, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$117$lambda$116$lambda$115(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$119$lambda$118(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallSettingsWorkspace$lambda$122$lambda$121(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallWorkspaceTabs(final CallWorkspaceTab callWorkspaceTab, final Function1<? super CallWorkspaceTab, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1040969539);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(callWorkspaceTab.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040969539, i2, -1, "com.wangzan101.mika.calls.ui.CallWorkspaceTabs (CallSettingsScreen.kt:407)");
            }
            CompositionLocalKt.CompositionLocalProvider(ColorsKt.getLocalMikaColors().provides(callTabColors(composerStartRestartGroup, 0)), ComposableLambdaKt.rememberComposableLambda(1792910339, true, new C08851(callWorkspaceTab, function1), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallWorkspaceTabs$lambda$125(callWorkspaceTab, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallWorkspaceTabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08851 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<CallWorkspaceTab, Unit> $onSelect;
        final /* synthetic */ CallWorkspaceTab $selected;

        /* JADX WARN: Multi-variable type inference failed */
        C08851(CallWorkspaceTab callWorkspaceTab, Function1<? super CallWorkspaceTab, Unit> function1) {
            this.$selected = callWorkspaceTab;
            this.$onSelect = function1;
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
                ComposerKt.traceEventStart(1792910339, i, -1, "com.wangzan101.mika.calls.ui.CallWorkspaceTabs.<anonymous> (CallSettingsScreen.kt:410)");
            }
            composer.startReplaceGroup(704952195);
            EnumEntries<CallWorkspaceTab> entries = CallWorkspaceTab.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<CallWorkspaceTab> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(StringResources_androidKt.stringResource(it.next().getLabel(), composer, 0));
            }
            ArrayList arrayList2 = arrayList;
            composer.endReplaceGroup();
            int iOrdinal = this.$selected.ordinal();
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$onSelect);
            final Function1<CallWorkspaceTab, Unit> function1 = this.$onSelect;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallWorkspaceTabs$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.C08851.invoke$lambda$2$lambda$1(function1, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function2 = (Function1) objRememberedValue;
            composer.endReplaceGroup();
            float f = 4;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, MikaSpace.INSTANCE.m9246getPageD9Ej5fM(), 0.0f, 2, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 5, null);
            EnumEntries<CallWorkspaceTab> entries2 = CallWorkspaceTab.getEntries();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
            Iterator<CallWorkspaceTab> it2 = entries2.iterator();
            while (it2.hasNext()) {
                String lowerCase = it2.next().name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList3.add("call-tab-" + lowerCase);
            }
            ControlsKt.SegmentedControl(arrayList2, iOrdinal, function2, modifierM687paddingqDBjuR0$default, arrayList3, composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 function1, int i) {
            function1.invoke(CallWorkspaceTab.getEntries().get(i));
            return Unit.INSTANCE;
        }
    }

    private static final MikaColors callTabColors(Composer composer, int i) {
        composer.startReplaceGroup(30715230);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(30715230, i, -1, "com.wangzan101.mika.calls.ui.callTabColors (CallSettingsScreen.kt:421)");
        }
        MikaColors darkColors = MikaTheme.INSTANCE.getColors(composer, 6).getIsDark() ? ColorsKt.getDarkColors() : ColorsKt.getLightColors();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return darkColors;
    }

    public static final void CallFeedback(final CallActionResult result, Composer composer, final int i) {
        int i2;
        long error;
        Intrinsics.checkNotNullParameter(result, "result");
        Composer composerStartRestartGroup = composer.startRestartGroup(1053805255);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(result) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1053805255, i2, -1, "com.wangzan101.mika.calls.ui.CallFeedback (CallSettingsScreen.kt:425)");
            }
            String message = result.getMessage();
            Modifier.Companion companion = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.CallFeedback$lambda$127$lambda$126((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue, 1, null);
            if (result.getOk()) {
                composerStartRestartGroup.startReplaceGroup(-905425269);
                error = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
            } else {
                composerStartRestartGroup.startReplaceGroup(-905424116);
                error = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(message, modifierSemantics$default, error, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallFeedback$lambda$128(result, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFeedback$lambda$127$lambda$126(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m5615setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m5589getPolite0phEisY());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r2v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v16 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r2v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v16 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r2v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v17 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r2v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v21 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r3v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v21 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r3v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v22 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r3v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v26 ??, new type: boolean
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v16 ??, new type: boolean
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
    public static final void CurrentCallCard(com.wangzan101.mika.calls.CallRuntimeState r43, com.wangzan101.mika.calls.CallActionResult r44, boolean r45, boolean r46, androidx.compose.ui.Modifier r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, kotlin.jvm.functions.Function0<kotlin.Unit> r52, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super kotlin.coroutines.Continuation<? super com.wangzan101.mika.calls.CallActionResult>, ? extends java.lang.Object> r53, androidx.compose.runtime.Composer r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instruction units count: 1273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CurrentCallCard(com.wangzan101.mika.calls.CallRuntimeState, com.wangzan101.mika.calls.CallActionResult, boolean, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CurrentCallCard$lambda$130$lambda$129() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean CurrentCallCard$lambda$131(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CurrentCallCard$lambda$132(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentCallCard$lambda$134$lambda$133(MutableState mutableState) {
        CurrentCallCard$lambda$132(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08862 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showActiveTask$delegate;

        C08862(MutableState<Boolean> mutableState) {
            this.$showActiveTask$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            CallSettingsScreenKt.CurrentCallCard$lambda$132(mutableState, false);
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
                ComposerKt.traceEventStart(1140985986, i, -1, "com.wangzan101.mika.calls.ui.CurrentCallCard.<anonymous> (CallSettingsScreen.kt:459)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$showActiveTask$delegate);
            final MutableState<Boolean> mutableState = this.$showActiveTask$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.C08862.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6989getLambda$1978083009$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CurrentCallCard$lambda$136(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentCallCard$lambda$140$lambda$139(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$6, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08886 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $canAnswer;
        final /* synthetic */ boolean $canControl;
        final /* synthetic */ boolean $canUseKeypad;
        final /* synthetic */ boolean $cancelAuto;
        final /* synthetic */ boolean $cancelManual;
        final /* synthetic */ CallActionResult $feedback;
        final /* synthetic */ MutableState<String> $keypadCallId$delegate;
        final /* synthetic */ Function0<Unit> $onAnswer;
        final /* synthetic */ Function0<Unit> $onCancelAuto;
        final /* synthetic */ Function0<Unit> $onHangup;
        final /* synthetic */ Function0<Unit> $onTakeover;
        final /* synthetic */ Function0<Unit> $onTranscript;
        final /* synthetic */ String $phase;
        final /* synthetic */ boolean $ringing;
        final /* synthetic */ MutableState<Boolean> $showActiveTask$delegate;
        final /* synthetic */ boolean $showTakeover;
        final /* synthetic */ CallRuntimeState $state;

        C08886(CallRuntimeState callRuntimeState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, CallActionResult callActionResult, Function0<Unit> function0, String str, boolean z6, Function0<Unit> function1, Function0<Unit> function2, boolean z7, Function0<Unit> function3, Function0<Unit> function4, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$state = callRuntimeState;
            this.$ringing = z;
            this.$showTakeover = z2;
            this.$cancelAuto = z3;
            this.$canUseKeypad = z4;
            this.$canControl = z5;
            this.$feedback = callActionResult;
            this.$onTranscript = function0;
            this.$phase = str;
            this.$cancelManual = z6;
            this.$onTakeover = function1;
            this.$onAnswer = function2;
            this.$canAnswer = z7;
            this.$onCancelAuto = function3;
            this.$onHangup = function4;
            this.$keypadCallId$delegate = mutableState;
            this.$showActiveTask$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$11$lambda$10(CallRuntimeState callRuntimeState, MutableState mutableState) {
            CallSettingsScreenKt.CurrentCallCard$lambda$137(mutableState, callRuntimeState.getCallId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$14$lambda$13$lambda$12(MutableState mutableState) {
            CallSettingsScreenKt.CurrentCallCard$lambda$132(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16$lambda$15(SemanticsPropertyReceiver semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            SemanticsPropertiesKt.m5615setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m5589getPolite0phEisY());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MikaCard, Composer composer, int i) {
            int i2;
            int i3;
            CallTranscriptLine callTranscriptLinePrevious;
            String str;
            String str2;
            String str3;
            Triple triple;
            Object obj;
            int i4;
            final boolean z;
            final CallRuntimeState callRuntimeState;
            long error;
            CallVoiceStage voiceStage;
            Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(900939604, i, -1, "com.wangzan101.mika.calls.ui.CurrentCallCard.<anonymous> (CallSettingsScreen.kt:486)");
            }
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(8));
            float f = 4;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            CallRuntimeState callRuntimeState2 = this.$state;
            boolean z2 = this.$ringing;
            boolean z3 = this.$showTakeover;
            boolean z4 = this.$cancelAuto;
            boolean z5 = this.$canUseKeypad;
            boolean z6 = this.$canControl;
            CallActionResult callActionResult = this.$feedback;
            Function0<Unit> function0 = this.$onTranscript;
            String str4 = this.$phase;
            boolean z7 = this.$cancelManual;
            Function0<Unit> function1 = this.$onTakeover;
            Function0<Unit> function2 = this.$onAnswer;
            boolean z8 = this.$canAnswer;
            Function0<Unit> function3 = this.$onCancelAuto;
            Function0<Unit> function4 = this.$onHangup;
            final MutableState<String> mutableState = this.$keypadCallId$delegate;
            final MutableState<Boolean> mutableState2 = this.$showActiveTask$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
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
            RowsKt.m9159IconTilegKt5lHk(MikaIcons.INSTANCE.getPhone(), (callRuntimeState2.getAiActive() || z4) ? TileTone.Accent : TileTone.Neutral, null, composer, 6, 4);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
            boolean z9 = z8;
            TextKt.m2375Text4IGK_g(str4, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), composer, 0, 3120, 55294);
            String number = callRuntimeState2.getNumber();
            String strStringResource = number != null ? "\u2066" + number + "\u2069" : null;
            composer.startReplaceGroup(444155145);
            if (strStringResource == null) {
                i2 = 0;
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_unknown_number, composer, 0);
                if (callRuntimeState2.getDirection() != CallDirection.INCOMING) {
                    strStringResource = null;
                }
            } else {
                i2 = 0;
            }
            composer.endReplaceGroup();
            CallDirection direction = callRuntimeState2.getDirection();
            composer.startReplaceGroup(444162014);
            String strDirectionLabel = direction == null ? null : CallSettingsScreenKt.directionLabel(direction, composer, i2);
            composer.endReplaceGroup();
            String[] strArr = new String[2];
            strArr[i2] = strDirectionLabel;
            strArr[1] = strStringResource;
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
            composer.startReplaceGroup(444166464);
            if (!StringsKt.isBlank(strJoinToString$default)) {
                TextKt.m2375Text4IGK_g(strJoinToString$default, (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 3120, 55290);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(-1214104770);
            if (callRuntimeState2.getAiActive() || !callRuntimeState2.getLiveTranscript().isEmpty()) {
                IconButtonKt.IconButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "call-current-transcript"), false, null, null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6985getLambda$1695269054$app_release(), composer, 196656, 28);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(-1303447870);
            if (!callRuntimeState2.getAiActive() || (voiceStage = callRuntimeState2.getVoiceStage()) == null) {
                i3 = 0;
            } else {
                i3 = 0;
                CallSetupChecklistKt.CallVoiceStageRow(voiceStage, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(46), 0.0f, 0.0f, 0.0f, 14, null), composer, 48, 0);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            List<CallTranscriptLine> liveTranscript = callRuntimeState2.getLiveTranscript();
            ListIterator<CallTranscriptLine> listIterator = liveTranscript.listIterator(liveTranscript.size());
            do {
                if (!listIterator.hasPrevious()) {
                    callTranscriptLinePrevious = null;
                    break;
                }
                callTranscriptLinePrevious = listIterator.previous();
            } while (StringsKt.isBlank(callTranscriptLinePrevious.getText()));
            CallTranscriptLine callTranscriptLine = callTranscriptLinePrevious;
            composer.startReplaceGroup(-1303441741);
            if (callTranscriptLine == null) {
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                str2 = "C101@5126L9:Row.kt#2w3rfo";
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            } else {
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-current-latest");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically2, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, i3);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor4);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str2 = "C101@5126L9:Row.kt#2w3rfo";
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(CallHistorySectionKt.callTranscriptSpeakerLabel(callTranscriptLine.getRole()), composer, i3), SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(80), 1, null), MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 48, 3120, 55288);
                TextKt.m2375Text4IGK_g(callTranscriptLine.getText(), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), MikaTheme.INSTANCE.getColors(composer, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 3120, 55288);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1303415634);
            if (z2 || z3 || z4 || callRuntimeState2.getCanHangUp()) {
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5));
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically3, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str);
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str3);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor5);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, str2);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                composer.startReplaceGroup(-41499399);
                if (z2 || z3) {
                    if (z7) {
                        triple = new Triple(Integer.valueOf(R.string.calls_cancel_ai_answer), function1, "call-cancel-ai-answer");
                    } else {
                        triple = z3 ? new Triple(Integer.valueOf(R.string.calls_takeover), function1, "call-takeover") : new Triple(Integer.valueOf(R.string.calls_answer), function2, "call-answer");
                    }
                    final Triple triple2 = triple;
                    Function0 function5 = (Function0) triple2.getSecond();
                    if (z7 || z3) {
                        z9 = z6;
                    }
                    obj = null;
                    ButtonKt.Button(function5, TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.25f, false, 2, null), Dp.m6302constructorimpl(48), 0.0f, 2, null), (String) triple2.getThird()), z9, MikaShapes.INSTANCE.getButton(), ButtonDefaults.INSTANCE.m1490buttonColorsro_MJ88(MikaTheme.INSTANCE.getColors(composer, 6).getAccent(), MikaTheme.INSTANCE.getColors(composer, 6).getOnAccent(), 0L, 0L, composer, ButtonDefaults.$stable << 12, 12), null, null, PaddingKt.m677PaddingValuesYgX7TsA(Dp.m6302constructorimpl(7), Dp.m6302constructorimpl(6)), null, ComposableLambdaKt.rememberComposableLambda(-1836688067, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$6$1$5$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope Button, Composer composer2, int i5) {
                            Intrinsics.checkNotNullParameter(Button, "$this$Button");
                            if ((i5 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1836688067, i5, -1, "com.wangzan101.mika.calls.ui.CurrentCallCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallSettingsScreen.kt:530)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(triple2.getFirst().intValue(), composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 130558);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 817892352, 352);
                } else {
                    obj = null;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-41466074);
                if (z4) {
                    float f2 = 6;
                    i4 = 2;
                    ButtonKt.OutlinedButton(function3, TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.25f, false, 2, null), Dp.m6302constructorimpl(48), 0.0f, 2, obj), "call-cancel-auto"), z6, null, null, null, null, PaddingKt.m677PaddingValuesYgX7TsA(Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f2)), null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6986getLambda$1756531356$app_release(), composer, 817889280, 376);
                } else {
                    i4 = 2;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-41453084);
                if (callRuntimeState2.getCanHangUp()) {
                    z = z6;
                    ButtonKt.TextButton(function4, TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 0.85f, false, 2, null), Dp.m6302constructorimpl(48), 0.0f, i4, obj), "call-hangup"), z, null, null, null, null, PaddingKt.m677PaddingValuesYgX7TsA(Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(6)), null, ComposableLambdaKt.rememberComposableLambda(-1006833320, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$6$1$5$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer2, int i5) {
                            long ink3;
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i5 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1006833320, i5, -1, "com.wangzan101.mika.calls.ui.CurrentCallCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallSettingsScreen.kt:539)");
                            }
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_hangup, composer2, 0);
                            int iM6191getCentere0LSkKk = TextAlign.INSTANCE.m6191getCentere0LSkKk();
                            if (z) {
                                composer2.startReplaceGroup(-1199174115);
                                ink3 = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError();
                            } else {
                                composer2.startReplaceGroup(-1199173220);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                            }
                            composer2.endReplaceGroup();
                            TextKt.m2375Text4IGK_g(strStringResource2, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(iM6191getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 130554);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 817889280, 376);
                } else {
                    z = z6;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            } else {
                z = z6;
                obj = null;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1303346016);
            if (z5) {
                boolean z10 = z && !callRuntimeState2.getDtmfBusy();
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "call-dtmf-open");
                composer.startReplaceGroup(-1633490746);
                callRuntimeState = callRuntimeState2;
                boolean zChangedInstance = composer.changedInstance(callRuntimeState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.C08886.invoke$lambda$18$lambda$11$lambda$10(callRuntimeState, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag2, z10, null, null, null, null, null, null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6983getLambda$148555698$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            } else {
                callRuntimeState = callRuntimeState2;
            }
            composer.endReplaceGroup();
            final CallTaskBrief activeTask = callRuntimeState.getActiveTask();
            composer.startReplaceGroup(-1303336729);
            if (activeTask != null) {
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(mutableState2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.C08886.invoke$lambda$18$lambda$14$lambda$13$lambda$12(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "call-active-task"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-754785192, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$6$1$7$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer2, int i5) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i5 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-754785192, i5, -1, "com.wangzan101.mika.calls.ui.CurrentCallCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallSettingsScreen.kt:549)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_brief, composer2, 0) + ": " + activeTask.getGoal(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 3120, 120830);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1303326464);
            if (callActionResult != null) {
                String message = callActionResult.getMessage();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CurrentCallCard$6$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CallSettingsScreenKt.C08886.invoke$lambda$18$lambda$17$lambda$16$lambda$15((SemanticsPropertyReceiver) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(companion2, false, (Function1) objRememberedValue3, 1, obj);
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
                int iM6241getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
                if (callActionResult.getOk()) {
                    composer.startReplaceGroup(1656196872);
                    error = MikaTheme.INSTANCE.getColors(composer, 6).getInk3();
                } else {
                    composer.startReplaceGroup(1656198025);
                    error = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError();
                }
                composer.endReplaceGroup();
                TextKt.m2375Text4IGK_g(message, modifierSemantics$default, error, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ8, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, composer, 0, 3120, 55288);
                Unit unit7 = Unit.INSTANCE;
                Unit unit8 = Unit.INSTANCE;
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

    public static final void LiveCallTranscript(final String str, final List<CallTranscriptLine> lines, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(lines, "lines");
        Composer composerStartRestartGroup = composer.startRestartGroup(712974512);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(lines) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(712974512, i2, -1, "com.wangzan101.mika.calls.ui.LiveCallTranscript (CallSettingsScreen.kt:562)");
            }
            Object[] objArr = {str};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.LiveCallTranscript$lambda$144$lambda$143();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_live_transcript, composerStartRestartGroup, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), composerStartRestartGroup, 0, 0, 65532);
            composerStartRestartGroup.startReplaceGroup(318134501);
            if (lines.size() > 3) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda56
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.LiveCallTranscript$lambda$149$lambda$148$lambda$147(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-500459156, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$LiveCallTranscript$1$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                        invoke(rowScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer3, int i3) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i3 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-500459156, i3, -1, "com.wangzan101.mika.calls.ui.LiveCallTranscript.<anonymous>.<anonymous> (CallSettingsScreen.kt:567)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(CallSettingsScreenKt.LiveCallTranscript$lambda$145(mutableState) ? R.string.calls_collapse : R.string.calls_expand, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, LZMA2Options.DICT_SIZE_MAX, 510);
            }
            r15.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(r15);
            r15.endNode();
            ComposerKt.sourceInformationMarkerEnd(r15);
            ComposerKt.sourceInformationMarkerEnd(r15);
            ComposerKt.sourceInformationMarkerEnd(r15);
            if (lines.isEmpty()) {
                r15.startReplaceGroup(1611001862);
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_live_waiting, r15, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(r15, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(r15, MaterialTheme.$stable).getBodySmall(), r15, 0, 0, 65530);
                r15.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = r15;
                composer2.startReplaceGroup(-2026237424);
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-live-transcript");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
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
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composer2.startReplaceGroup(-16012566);
                Iterator<T> it = (LiveCallTranscript$lambda$145(mutableState) ? lines : CollectionsKt.takeLast(lines, 3)).iterator();
                while (it.hasNext()) {
                    CallHistorySectionKt.CallTranscriptText((CallTranscriptLine) it.next(), composer2, 0);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.LiveCallTranscript$lambda$152(str, lines, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState LiveCallTranscript$lambda$144$lambda$143() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LiveCallTranscript$lambda$145(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LiveCallTranscript$lambda$146(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveCallTranscript$lambda$149$lambda$148$lambda$147(MutableState mutableState) {
        LiveCallTranscript$lambda$146(mutableState, !LiveCallTranscript$lambda$145(mutableState));
        return Unit.INSTANCE;
    }

    public static final void CallReceivePage(final CallConfig config, final CallRuntimeState state, final boolean z, final List<? extends CallSetupStep> missing, final boolean z2, final boolean z3, final boolean z4, final Function0<Unit> onSetup, final Function1<? super Boolean, Unit> onToggle, final Function0<Unit> onRules, final Function0<Unit> onBypass, final Function0<Unit> function0, final Function0<Unit> onResume, final Function0<Unit> onInstructions, final Function0<Unit> onStartStandby, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(missing, "missing");
        Intrinsics.checkNotNullParameter(onSetup, "onSetup");
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        Intrinsics.checkNotNullParameter(onRules, "onRules");
        Intrinsics.checkNotNullParameter(onBypass, "onBypass");
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        Intrinsics.checkNotNullParameter(onInstructions, "onInstructions");
        Intrinsics.checkNotNullParameter(onStartStandby, "onStartStandby");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1909299251);
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changedInstance(config) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(missing) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changed(z3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changed(z4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSetup) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onToggle) ? 67108864 : 33554432;
        }
        if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onRules) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(onBypass) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onResume) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onInstructions) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onStartStandby) ? 16384 : 8192;
        }
        int i6 = i4;
        if ((i5 & 306783379) != 306783378 || (i6 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1909299251, i5, i6, "com.wangzan101.mika.calls.ui.CallReceivePage (CallSettingsScreen.kt:586)");
            }
            composerStartRestartGroup.startReplaceGroup(-885529752);
            if (missing.isEmpty()) {
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                CallSetupChecklistKt.CallReadyCard(missing, config, false, onSetup, composer2, ((i5 >> 9) & 14) | 384 | ((i5 << 3) & 112) | ((i5 >> 12) & 7168));
            }
            composer2.endReplaceGroup();
            Composer composer4 = composer2;
            composer4.startReplaceGroup(-885526481);
            if (state.getAiActive() || !state.getLiveTranscript().isEmpty()) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1356458702, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num) {
                        invoke(columnScope, composer5, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer5, int i7) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i7 & 17) == 16 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1356458702, i7, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous> (CallSettingsScreen.kt:591)");
                        }
                        Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
                        CallRuntimeState callRuntimeState = state;
                        ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer5, 6);
                        ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer5.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer5, modifierM683padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer5.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer5.startReusableNode();
                        if (composer5.getInserting()) {
                            composer5.createNode(constructor);
                        } else {
                            composer5.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer5);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        CallSettingsScreenKt.LiveCallTranscript(callRuntimeState.getCallId(), callRuntimeState.getLiveTranscript(), composer5, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer4, 54), composer4, 48, 1);
            }
            composer4.endReplaceGroup();
            final String strStringResource = StringResources_androidKt.stringResource(R.string.calls_auto_answer, composer4, 0);
            boolean z5 = z && config.getAudioVerified() && state.getPhase() == CallPhase.IDLE && config.getHasIncomingSelection();
            final boolean z6 = state.getAutoAnswerStage() == CallAutoAnswerStage.PAUSED;
            final boolean z7 = z5;
            composer3 = composer4;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-18155552, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.2

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallReceivePage$2$WhenMappings */
                /* JADX INFO: compiled from: CallSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[CallAutoAnswerStage.values().length];
                        try {
                            iArr[CallAutoAnswerStage.STANDBY.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[CallAutoAnswerStage.PAUSED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[CallAutoAnswerStage.BLOCKED.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num) {
                    invoke(columnScope, composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallReceivePage$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: CallSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $autoLabel;
                    final /* synthetic */ boolean $canTurnOn;
                    final /* synthetic */ CallConfig $config;
                    final /* synthetic */ boolean $controlsEnabled;
                    final /* synthetic */ Function1<Boolean, Unit> $onToggle;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(CallConfig callConfig, Function1<? super Boolean, Unit> function1, String str, boolean z, boolean z2) {
                        this.$config = callConfig;
                        this.$onToggle = function1;
                        this.$autoLabel = str;
                        this.$controlsEnabled = z;
                        this.$canTurnOn = z2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1581484929, i, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous>.<anonymous> (CallSettingsScreen.kt:609)");
                        }
                        boolean autoAnswer = this.$config.getAutoAnswer();
                        Function1<Boolean, Unit> function1 = this.$onToggle;
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-auto-answer");
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(this.$autoLabel);
                        final String str = this.$autoLabel;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallReceivePage$2$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CallSettingsScreenKt.C08822.AnonymousClass1.invoke$lambda$1$lambda$0(str, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.MikaSwitch(autoAnswer, function1, SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null), this.$controlsEnabled && (this.$config.getAutoAnswer() || this.$canTurnOn), composer, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(String str, SemanticsPropertyReceiver semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        SemanticsPropertiesKt.setContentDescription(semantics, str);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope GroupCard, Composer composer5, int i7) {
                    TileTone tileTone;
                    boolean z8;
                    boolean z9;
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i7 & 17) == 16 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-18155552, i7, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous> (CallSettingsScreen.kt:601)");
                    }
                    ImageVector bell = MikaIcons.INSTANCE.getBell();
                    String str = strStringResource;
                    String strAutoAnswerSummary = CallSettingsScreenKt.autoAnswerSummary(config, state, composer5, 0);
                    int i8 = WhenMappings.$EnumSwitchMapping$0[state.getAutoAnswerStage().ordinal()];
                    if (i8 != 1) {
                        tileTone = (i8 == 2 || i8 == 3) ? TileTone.Warn : TileTone.Neutral;
                    } else {
                        tileTone = TileTone.Ok;
                    }
                    RowsKt.m9161ListRowkE2Emc(bell, str, strAutoAnswerSummary, true, 0L, tileTone, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1581484929, true, new AnonymousClass1(config, onToggle, strStringResource, z2, z7), composer5, 54), composer5, 3078, 3072, 8144);
                    composer5.startReplaceGroup(-267594889);
                    if (z6) {
                        z8 = false;
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.calls_auto_resume, composer5, 0), null, false, MikaTheme.INSTANCE.getColors(composer5, 6).getAccent(), null, null, null, 0L, z2 ? onResume : null, TestTagKt.testTag(Modifier.INSTANCE, "call-resume-auto"), 0, null, null, composer5, 6, 6, 14828);
                    } else {
                        z8 = false;
                    }
                    composer5.endReplaceGroup();
                    boolean z10 = (state.getBackgroundStandbyRunning() || state.getBackgroundStandbyStarting()) ? z8 : true;
                    if (config.getAutoAnswer() && z10 && ((z9 = z3) || z4)) {
                        CallConfig callConfig = config;
                        CallRuntimeState callRuntimeState = state;
                        Function0<Unit> function1 = onStartStandby;
                        Function0<Unit> function2 = onSetup;
                        if (!z4) {
                            function2 = null;
                        }
                        CallDeviceReadinessKt.CallBackgroundStandbyRow(callConfig, callRuntimeState, z9, function1, function2, composer5, 0, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer3, 54), composer3, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_rules, composer3, 0), null, composer3, 0, 2);
            SurfacesKt.GroupCard(TestTagKt.testTag(Modifier.INSTANCE, "call-incoming-rules"), ComposableLambdaKt.rememberComposableLambda(-16579241, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num) {
                    invoke(columnScope, composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer5, int i7) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i7 & 17) == 16 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-16579241, i7, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous> (CallSettingsScreen.kt:626)");
                    }
                    ImageVector person = MikaIcons.INSTANCE.getPerson();
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_rule_scope, composer5, 0);
                    Function0<Unit> function1 = onRules;
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-rules-scope");
                    final CallConfig callConfig = config;
                    RowsKt.m9161ListRowkE2Emc(person, strStringResource2, null, true, 0L, null, null, null, 0L, function1, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(-360368968, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.3.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer6, Integer num) {
                            invoke(rowScope, composer6, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer6, int i8) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i8 & 17) == 16 && composer6.getSkipping()) {
                                composer6.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-360368968, i8, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous>.<anonymous> (CallSettingsScreen.kt:627)");
                            }
                            RowsKt.RowValue(CallSettingsScreenKt.rulesSummary(callConfig, composer6, 0), null, composer6, 0, 2);
                            RowsKt.RowChevron(composer6, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer5, 54), composer5, 3078, 3078, 6644);
                    ImageVector clock = MikaIcons.INSTANCE.getClock();
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_rule_delay, composer5, 0);
                    Function0<Unit> function2 = onRules;
                    Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "call-rules-delay");
                    final CallConfig callConfig2 = config;
                    RowsKt.m9161ListRowkE2Emc(clock, strStringResource3, null, false, 0L, null, null, null, 0L, function2, modifierTestTag2, 0, null, ComposableLambdaKt.rememberComposableLambda(2045628961, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.3.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer6, Integer num) {
                            invoke(rowScope, composer6, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer6, int i8) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i8 & 17) == 16 && composer6.getSkipping()) {
                                composer6.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2045628961, i8, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous>.<anonymous> (CallSettingsScreen.kt:630)");
                            }
                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.calls_seconds_value, new Object[]{Integer.valueOf(callConfig2.getAutoAnswerDelaySeconds())}, composer6, 0), null, composer6, 0, 2);
                            RowsKt.RowChevron(composer6, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer5, 54), composer5, 6, 3078, 6652);
                    ImageVector heart = MikaIcons.INSTANCE.getHeart();
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_bypass_title, composer5, 0);
                    Function0<Unit> function3 = onBypass;
                    Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "call-rules-important");
                    final CallConfig callConfig3 = config;
                    RowsKt.m9161ListRowkE2Emc(heart, strStringResource4, null, false, 0L, null, null, null, 0L, function3, modifierTestTag3, 0, null, ComposableLambdaKt.rememberComposableLambda(-2115751424, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.3.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer6, Integer num) {
                            invoke(rowScope, composer6, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer6, int i8) {
                            String strStringResource5;
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i8 & 17) == 16 && composer6.getSkipping()) {
                                composer6.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2115751424, i8, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous>.<anonymous> (CallSettingsScreen.kt:634)");
                            }
                            if (callConfig3.getBypassIncomingNumbers().isEmpty()) {
                                composer6.startReplaceGroup(-1717585271);
                                strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_none_added, composer6, 0);
                                composer6.endReplaceGroup();
                            } else {
                                composer6.startReplaceGroup(-1717583217);
                                strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_numbers_count, new Object[]{Integer.valueOf(callConfig3.getBypassIncomingNumbers().size())}, composer6, 0);
                                composer6.endReplaceGroup();
                            }
                            RowsKt.RowValue(strStringResource5, null, composer6, 0, 2);
                            RowsKt.RowChevron(composer6, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer5, 54), composer5, 6, 3078, 6652);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer3, 54), composer3, 54, 0);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_how_to_talk, composer3, 0), null, composer3, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2146722968, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num) {
                    invoke(columnScope, composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer5, int i7) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i7 & 17) == 16 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2146722968, i7, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous> (CallSettingsScreen.kt:642)");
                    }
                    ImageVector message = MikaIcons.INSTANCE.getMessage();
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_greeting, composer5, 0);
                    Function0<Unit> function1 = function0;
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-settings-profile");
                    final CallConfig callConfig = config;
                    RowsKt.m9161ListRowkE2Emc(message, strStringResource2, null, true, 0L, null, null, null, 0L, function1, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(1802933241, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallReceivePage.4.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer6, Integer num) {
                            invoke(rowScope, composer6, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer6, int i8) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i8 & 17) == 16 && composer6.getSkipping()) {
                                composer6.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1802933241, i8, -1, "com.wangzan101.mika.calls.ui.CallReceivePage.<anonymous>.<anonymous> (CallSettingsScreen.kt:644)");
                            }
                            RowsKt.RowValue(StringResources_androidKt.stringResource(StringsKt.isBlank(callConfig.getGreeting()) ? R.string.calls_not_set : R.string.calls_is_set, composer6, 0), null, composer6, 0, 2);
                            RowsKt.RowChevron(composer6, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer5, 54), composer5, 3078, 3078, 6644);
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getDoc(), StringResources_androidKt.stringResource(R.string.calls_instructions_entry, composer5, 0), null, false, 0L, null, null, null, 0L, onInstructions, TestTagKt.testTag(Modifier.INSTANCE, "call-instructions"), 0, null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6992getLambda$86036126$app_release(), composer5, 6, 3078, 6652);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer3, 54), composer3, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_privacy_note, composer3, 0), null, 0L, composer3, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallReceivePage$lambda$153(config, state, z, missing, z2, z3, z4, onSetup, onToggle, onRules, onBypass, function0, onResume, onInstructions, onStartStandby, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallPreferencesPage(final CallConfig callConfig, final CallRuntimeState callRuntimeState, final List<? extends CallSetupStep> list, final boolean z, final boolean z2, final String str, final boolean z3, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function1<? super String, Unit> function4, final Function1<? super Boolean, Unit> function5, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(792663320);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(callConfig) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(callRuntimeState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(function3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function5) ? 256 : 128;
        }
        int i5 = i4;
        if ((i3 & 306783379) != 306783378 || (i5 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(792663320, i3, i5, "com.wangzan101.mika.calls.ui.CallPreferencesPage (CallSettingsScreen.kt:660)");
            }
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallPreferencesPage$lambda$155$lambda$154();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_settings_sound, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1971228507, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPreferencesPage.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer3, int i6) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i6 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1971228507, i6, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous> (CallSettingsScreen.kt:664)");
                    }
                    ImageVector mic = MikaIcons.INSTANCE.getMic();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.calls_voice_title, composer3, 0);
                    Function0<Unit> function6 = function1;
                    if (!z2) {
                        function6 = null;
                    }
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-settings-voice");
                    final boolean z4 = z;
                    final String str2 = str;
                    RowsKt.m9161ListRowkE2Emc(mic, strStringResource, null, true, 0L, null, null, null, 0L, function6, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(217957092, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPreferencesPage.1.2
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
                                ComposerKt.traceEventStart(217957092, i7, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous>.<anonymous> (CallSettingsScreen.kt:666)");
                            }
                            if (z4) {
                                composer4.startReplaceGroup(-996630864);
                                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.calls_voice_needs_change, composer4, 0), PillTone.Warn, null, composer4, 48, 4);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-996627894);
                                RowsKt.RowValue(CallSettingsScreenKt.callVoiceShort(str2), null, composer4, 0, 2);
                                composer4.endReplaceGroup();
                            }
                            RowsKt.RowChevron(composer4, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 3078, 3078, 6644);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_settings_this_phone, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            composer2 = composerStartRestartGroup;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(313838158, true, new AnonymousClass2(list, function2, function3, callConfig, callRuntimeState, mutableState, function4, z2), composer2, 54), composer2, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.calls_settings_records, composer2, 0), null, composer2, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-171107091, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPreferencesPage.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer3, int i6) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i6 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-171107091, i6, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous> (CallSettingsScreen.kt:709)");
                    }
                    ImageVector spark = MikaIcons.INSTANCE.getSpark();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.calls_summary_enable, composer3, 0);
                    Modifier modifierM941toggleableXHw0xAI = ToggleableKt.m941toggleableXHw0xAI(Modifier.INSTANCE, callConfig.getSummaryEnabled(), z2, Role.m5590boximpl(Role.INSTANCE.m5602getSwitcho7Vup1c()), function5);
                    final CallConfig callConfig2 = callConfig;
                    final boolean z4 = z2;
                    RowsKt.m9161ListRowkE2Emc(spark, strStringResource, null, true, 0L, null, null, null, 0L, null, modifierM941toggleableXHw0xAI, 0, null, ComposableLambdaKt.rememberComposableLambda(-897721492, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPreferencesPage.3.1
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
                                ComposerKt.traceEventStart(-897721492, i7, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous>.<anonymous> (CallSettingsScreen.kt:712)");
                            }
                            ControlsKt.MikaSwitch(callConfig2.getSummaryEnabled(), null, TestTagKt.testTag(Modifier.INSTANCE, "call-summary-enabled"), z4, composer4, 432, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 3078, 3072, 7156);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_summary_cloud_consent, composer2, 0), null, 0L, composer2, 0, 6);
            if (callConfig.getEnabled()) {
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), composer2, 6);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-32272214, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPreferencesPage.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer3, int i6) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i6 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-32272214, i6, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous> (CallSettingsScreen.kt:721)");
                        }
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), !z3, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 2, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), "call-disable");
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierTestTag);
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
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_disable_short, composer3, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer3, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyLarge(), composer3, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_disable_sub, composer2, 0), null, 0L, composer2, 0, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallPreferencesPage$lambda$158(callConfig, callRuntimeState, list, z, z2, str, z3, function0, function1, function2, function3, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallPreferencesPage$lambda$155$lambda$154() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallPreferencesPage$lambda$156(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallPreferencesPage$lambda$157(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallPreferencesPage$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $canConfigure;
        final /* synthetic */ CallConfig $config;
        final /* synthetic */ List<CallSetupStep> $missing;
        final /* synthetic */ Function0<Unit> $onAudio;
        final /* synthetic */ Function0<Unit> $onChecklist;
        final /* synthetic */ Function1<String, Unit> $onDefaultSim;
        final /* synthetic */ MutableState<Boolean> $simOpen$delegate;
        final /* synthetic */ CallRuntimeState $state;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends CallSetupStep> list, Function0<Unit> function0, Function0<Unit> function1, CallConfig callConfig, CallRuntimeState callRuntimeState, MutableState<Boolean> mutableState, Function1<? super String, Unit> function2, boolean z) {
            this.$missing = list;
            this.$onChecklist = function0;
            this.$onAudio = function1;
            this.$config = callConfig;
            this.$state = callRuntimeState;
            this.$simOpen$delegate = mutableState;
            this.$onDefaultSim = function2;
            this.$canConfigure = z;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState) {
            CallSettingsScreenKt.CallPreferencesPage$lambda$157(mutableState, !CallSettingsScreenKt.CallPreferencesPage$lambda$156(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(Function1 function1) {
            function1.invoke(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(Function1 function1, CallSim callSim) {
            function1.invoke(callSim.getId());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Object next;
            Composer composer2;
            int i2;
            String strStringResource;
            boolean z;
            String strStringResource2;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(313838158, i, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous> (CallSettingsScreen.kt:674)");
            }
            ImageVector check = MikaIcons.INSTANCE.getCheck();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_checklist_title, composer, 0);
            TileTone tileTone = this.$missing.isEmpty() ? TileTone.Ok : TileTone.Warn;
            Function0<Unit> function0 = this.$onChecklist;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-settings-checklist");
            final List<CallSetupStep> list = this.$missing;
            RowsKt.m9161ListRowkE2Emc(check, strStringResource3, null, true, 0L, tileTone, null, null, 0L, function0, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(-412776243, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPreferencesPage.2.1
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
                        ComposerKt.traceEventStart(-412776243, i3, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous>.<anonymous> (CallSettingsScreen.kt:677)");
                    }
                    if (list.isEmpty()) {
                        composer3.startReplaceGroup(-1540977052);
                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.calls_checklist_done, composer3, 0), null, composer3, 0, 2);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-1540974686);
                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.calls_checklist_left, new Object[]{Integer.valueOf(list.size())}, composer3, 0), ValueTone.Warn, composer3, 48, 0);
                        composer3.endReplaceGroup();
                    }
                    RowsKt.RowChevron(composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 3078, 3078, 6612);
            ImageVector sound = MikaIcons.INSTANCE.getSound();
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_audio_title, composer, 0);
            Function0<Unit> function1 = this.$onAudio;
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "call-settings-audio");
            final CallConfig callConfig = this.$config;
            RowsKt.m9161ListRowkE2Emc(sound, strStringResource4, null, false, 0L, null, null, null, 0L, function1, modifierTestTag2, 0, null, ComposableLambdaKt.rememberComposableLambda(181856324, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPreferencesPage.2.2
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
                        ComposerKt.traceEventStart(181856324, i3, -1, "com.wangzan101.mika.calls.ui.CallPreferencesPage.<anonymous>.<anonymous> (CallSettingsScreen.kt:683)");
                    }
                    if (callConfig.getAudioVerified()) {
                        composer3.startReplaceGroup(-1329730435);
                        RowsKt.RowValue(StringsKt.substringBefore$default(CallVoiceSetupKt.callAudioSummary(callConfig, composer3, 0), " · ", (String) null, 2, (Object) null), null, composer3, 0, 2);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-1329728022);
                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.calls_not_confirmed, composer3, 0), ValueTone.Warn, composer3, 48, 0);
                        composer3.endReplaceGroup();
                    }
                    RowsKt.RowChevron(composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 6, 3078, 6652);
            String defaultOutgoingSimId = this.$config.getDefaultOutgoingSimId();
            Iterator<T> it = this.$state.getSimOptions().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CallSim) next).getId(), defaultOutgoingSimId));
            CallSim callSim = (CallSim) next;
            if (callSim != null) {
                composer2 = composer;
                composer2.startReplaceGroup(950793162);
                i2 = 0;
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_sim_preferred, new Object[]{callSim.getLabel()}, composer2, 0);
                composer.endReplaceGroup();
            } else {
                composer2 = composer;
                i2 = 0;
                if (defaultOutgoingSimId != null) {
                    composer2.startReplaceGroup(950796156);
                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_sim_unavailable, composer2, 0);
                    composer.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(950798302);
                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_sim_ask_each_time, composer2, 0);
                    composer.endReplaceGroup();
                }
            }
            String str = strStringResource;
            ImageVector phone = MikaIcons.INSTANCE.getPhone();
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_default_sim_settings, composer2, i2);
            boolean zCallPreferencesPage$lambda$156 = CallSettingsScreenKt.CallPreferencesPage$lambda$156(this.$simOpen$delegate);
            composer2.startReplaceGroup(5004770);
            boolean zChanged = composer2.changed(this.$simOpen$delegate);
            final MutableState<Boolean> mutableState = this.$simOpen$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallPreferencesPage$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1(mutableState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            CallSettingsScreenKt.CallFoldRow(phone, strStringResource5, zCallPreferencesPage$lambda$156, "call-settings-sim", null, str, (Function0) objRememberedValue, composer, 3078, 16);
            if (CallSettingsScreenKt.CallPreferencesPage$lambda$156(this.$simOpen$delegate)) {
                DividerKt.m1754HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_sim_ask_each_time, composer2, i2);
                boolean z2 = defaultOutgoingSimId == null ? 1 : i2;
                composer2.startReplaceGroup(5004770);
                boolean zChanged2 = composer2.changed(this.$onDefaultSim);
                final Function1<String, Unit> function2 = this.$onDefaultSim;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallPreferencesPage$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallSettingsScreenKt.AnonymousClass2.invoke$lambda$4$lambda$3(function2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                String str2 = defaultOutgoingSimId;
                RowsKt.RadioRow(strStringResource6, z2, (Function0) objRememberedValue2, null, true, this.$canConfigure, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 1992);
                List<CallSim> simOptions = this.$state.getSimOptions();
                final Function1<String, Unit> function3 = this.$onDefaultSim;
                boolean z3 = this.$canConfigure;
                for (final CallSim callSim2 : simOptions) {
                    String label = callSim2.getLabel();
                    String str3 = str2;
                    boolean zAreEqual = Intrinsics.areEqual(str3, callSim2.getId());
                    composer.startReplaceGroup(950819377);
                    if (callSim2.isDefault()) {
                        z = false;
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_default, composer, 0);
                    } else {
                        z = false;
                        strStringResource2 = null;
                    }
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged3 = composer.changed(function3) | composer.changed(callSim2);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallPreferencesPage$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallSettingsScreenKt.AnonymousClass2.invoke$lambda$7$lambda$6$lambda$5(function3, callSim2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(label, zAreEqual, (Function0) objRememberedValue3, strStringResource2, false, z3, null, null, null, null, null, composer, 0, 0, 2000);
                    z3 = z3;
                    str2 = str3;
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final String callVoiceShort(String summary) {
        Intrinsics.checkNotNullParameter(summary, "summary");
        return StringsKt.substringBefore$default(summary, " · ", (String) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String autoAnswerSummary(CallConfig callConfig, CallRuntimeState callRuntimeState, Composer composer, int i) {
        String strStringResource;
        int i2;
        composer.startReplaceGroup(211625686);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(211625686, i, -1, "com.wangzan101.mika.calls.ui.autoAnswerSummary (CallSettingsScreen.kt:735)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[callRuntimeState.getAutoAnswerStage().ordinal()]) {
            case 1:
            case 2:
            case 3:
                composer.startReplaceGroup(1508859363);
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_answer_pending, composer, 0);
                composer.endReplaceGroup();
                break;
            case 4:
                composer.startReplaceGroup(1508826610);
                if (callConfig.getEnabled()) {
                    i2 = !callRuntimeState.getManualReady() ? R.string.calls_needs_setup : R.string.calls_auto_off_short;
                } else {
                    i2 = R.string.calls_system_default;
                }
                strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
                composer.endReplaceGroup();
                break;
            case 5:
                composer.startReplaceGroup(-470796639);
                strStringResource = callRuntimeState.getAutoAnswerBlockedReason();
                if (strStringResource == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_needs_setup, composer, 0);
                }
                composer.endReplaceGroup();
                break;
            case 6:
                composer.startReplaceGroup(1508837191);
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_auto_standby_short, composer, 0);
                composer.endReplaceGroup();
                break;
            case 7:
                composer.startReplaceGroup(1508839806);
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_auto_busy, composer, 0);
                composer.endReplaceGroup();
                break;
            case 8:
                composer.startReplaceGroup(-470519840);
                Long autoAnswerPausedUntilMs = callConfig.getAutoAnswerPausedUntilMs();
                if (autoAnswerPausedUntilMs == null) {
                    composer.startReplaceGroup(1508844768);
                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_auto_paused, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-470389330);
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composer.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Locale locale = ((Context) objConsume).getResources().getConfiguration().getLocales().get(0);
                    composer.startReplaceGroup(5004770);
                    boolean zChanged = composer.changed(locale);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = DateFormat.getTimeInstance(3, locale);
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_auto_paused_until, new Object[]{((DateFormat) objRememberedValue).format(new Date(autoAnswerPausedUntilMs.longValue()))}, composer, 0);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(1508825575);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rulesSummary(CallConfig callConfig, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(-772940367);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-772940367, i, -1, "com.wangzan101.mika.calls.ui.rulesSummary (CallSettingsScreen.kt:758)");
        }
        if (callConfig.getIncomingScope() == IncomingScope.STRANGERS) {
            composer.startReplaceGroup(233653701);
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_scope_strangers_short, composer, 0);
            composer.endReplaceGroup();
        } else if (callConfig.getIncomingScope() == IncomingScope.ALL) {
            composer.startReplaceGroup(233656959);
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_scope_all_short, composer, 0);
            composer.endReplaceGroup();
        } else if (callConfig.getIncomingScope() == IncomingScope.TYPES) {
            composer.startReplaceGroup(-1346465538);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Resources resources = ((Context) objConsume).getResources();
            List listSortedWith = CollectionsKt.sortedWith(callConfig.getAllowedCallTypes(), new Comparator() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$rulesSummary$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((IncomingCallType) t).ordinal()), Integer.valueOf(((IncomingCallType) t2).ordinal()));
                }
            });
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(resources);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.rulesSummary$lambda$162$lambda$161(resources, (IncomingCallType) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            String strJoinToString$default = CollectionsKt.joinToString$default(listSortedWith, str, null, null, 0, null, (Function1) objRememberedValue, 30, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = resources.getString(R.string.calls_pick_types);
                Intrinsics.checkNotNullExpressionValue(strJoinToString$default, "getString(...)");
            }
            strStringResource = strJoinToString$default;
            composer.endReplaceGroup();
        } else if (callConfig.getAllowedIncomingNumbers().isEmpty()) {
            composer.startReplaceGroup(233669413);
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_allowlist_empty_short, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(233671524);
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_list_count_short, new Object[]{Integer.valueOf(callConfig.getAllowedIncomingNumbers().size())}, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence rulesSummary$lambda$162$lambda$161(Resources resources, IncomingCallType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String string = resources.getString(it.getTitle());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:103:0x01da  */
    /* JADX WARN: Code duplicated, block: B:104:0x01de  */
    /* JADX WARN: Code duplicated, block: B:107:0x0203  */
    /* JADX WARN: Code duplicated, block: B:109:0x0211  */
    /* JADX WARN: Code duplicated, block: B:112:0x0295  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:125:0x0344  */
    /* JADX WARN: Code duplicated, block: B:129:0x039f  */
    /* JADX WARN: Code duplicated, block: B:132:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0149  */
    /* JADX WARN: Code duplicated, block: B:97:0x0151  */
    public static final void CallFoldRow(final ImageVector icon, final String title, final boolean z, final String testTag, String str, String str2, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        String str4;
        int i5;
        int i6;
        int i7;
        String str5;
        int i8;
        final String strStringResource;
        boolean zChanged;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        String str6;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1810427652);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(title) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(testTag) ? 2048 : 1024;
        }
        int i9 = i2 & 16;
        if (i9 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                str3 = str;
                i3 |= composerStartRestartGroup.changed(str3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    str4 = str2;
                    if (composerStartRestartGroup.changed(str4)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i3 |= i6;
                }
                i7 = i3;
                if ((599187 & i7) == 599186 || !composerStartRestartGroup.getSkipping()) {
                    if (i9 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1810427652, i7, -1, "com.wangzan101.mika.calls.ui.CallFoldRow (CallSettingsScreen.kt:774)");
                    }
                    if (z) {
                        i8 = R.string.calls_collapse;
                    } else {
                        i8 = R.string.calls_expand;
                    }
                    strStringResource = StringResources_androidKt.stringResource(i8, composerStartRestartGroup, 0);
                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), testTag), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strStringResource);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default, false, (Function1) objRememberedValue, 1, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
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
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    RowsKt.m9159IconTilegKt5lHk(icon, null, null, composerStartRestartGroup, i7 & 14, 6);
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    str6 = str4;
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composer2, (i7 >> 3) & 14, 0, 65534);
                    composer2.startReplaceGroup(279494717);
                    if (str5 != null) {
                        TextKt.m2375Text4IGK_g(str5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.startReplaceGroup(-26466068);
                    if (str6 != null) {
                        RowsKt.RowValue(str6, null, composer2, 0, 2);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    CallExpandIcon(z, composer2, (i7 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str4 = str6;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    str5 = str3;
                    composer2 = composerStartRestartGroup;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str7 = str5;
                    final String str8 = str4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$170(icon, title, z, testTag, str7, str8, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            str4 = str2;
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i3 |= i6;
            }
            i7 = i3;
            if ((599187 & i7) == 599186) {
                if (i9 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1810427652, i7, -1, "com.wangzan101.mika.calls.ui.CallFoldRow (CallSettingsScreen.kt:774)");
                }
                if (z) {
                    i8 = R.string.calls_collapse;
                } else {
                    i8 = R.string.calls_expand;
                }
                strStringResource = StringResources_androidKt.stringResource(i8, composerStartRestartGroup, 0);
                Modifier modifierM271clickableXHw0xAI$default2 = ClickableKt.m271clickableXHw0xAI$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), testTag), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strStringResource);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default2, false, (Function1) objRememberedValue, 1, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN5);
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
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                RowsKt.m9159IconTilegKt5lHk(icon, null, null, composerStartRestartGroup, i7 & 14, 6);
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                str6 = str4;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composer2, (i7 >> 3) & 14, 0, 65534);
                composer2.startReplaceGroup(279494717);
                if (str5 != null) {
                    TextKt.m2375Text4IGK_g(str5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.startReplaceGroup(-26466068);
                if (str6 != null) {
                    RowsKt.RowValue(str6, null, composer2, 0, 2);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                CallExpandIcon(z, composer2, (i7 >> 6) & 14);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str4 = str6;
            } else {
                if (i9 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1810427652, i7, -1, "com.wangzan101.mika.calls.ui.CallFoldRow (CallSettingsScreen.kt:774)");
                }
                if (z) {
                    i8 = R.string.calls_collapse;
                } else {
                    i8 = R.string.calls_expand;
                }
                strStringResource = StringResources_androidKt.stringResource(i8, composerStartRestartGroup, 0);
                Modifier modifierM271clickableXHw0xAI$default3 = ClickableKt.m271clickableXHw0xAI$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), testTag), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strStringResource);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM684paddingVpY3zN6 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default3, false, (Function1) objRememberedValue, 1, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically3, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN6);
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
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                RowsKt.m9159IconTilegKt5lHk(icon, null, null, composerStartRestartGroup, i7 & 14, 6);
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                str6 = str4;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composer2, (i7 >> 3) & 14, 0, 65534);
                composer2.startReplaceGroup(279494717);
                if (str5 != null) {
                    TextKt.m2375Text4IGK_g(str5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.startReplaceGroup(-26466068);
                if (str6 != null) {
                    RowsKt.RowValue(str6, null, composer2, 0, 2);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                CallExpandIcon(z, composer2, (i7 >> 6) & 14);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str4 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str9 = str5;
                final String str10 = str4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSettingsScreenKt.CallFoldRow$lambda$170(icon, title, z, testTag, str9, str10, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        str3 = str;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                str4 = str2;
                if (composerStartRestartGroup.changed(str4)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i3 |= i6;
            }
            i7 = i3;
            if ((599187 & i7) == 599186) {
                if (i9 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1810427652, i7, -1, "com.wangzan101.mika.calls.ui.CallFoldRow (CallSettingsScreen.kt:774)");
                }
                if (z) {
                    i8 = R.string.calls_collapse;
                } else {
                    i8 = R.string.calls_expand;
                }
                strStringResource = StringResources_androidKt.stringResource(i8, composerStartRestartGroup, 0);
                Modifier modifierM271clickableXHw0xAI$default4 = ClickableKt.m271clickableXHw0xAI$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), testTag), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strStringResource);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM684paddingVpY3zN7 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default4, false, (Function1) objRememberedValue, 1, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically4, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN7);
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
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                RowsKt.m9159IconTilegKt5lHk(icon, null, null, composerStartRestartGroup, i7 & 14, 6);
                Modifier modifierWeight$default4 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                str6 = str4;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composer2, (i7 >> 3) & 14, 0, 65534);
                composer2.startReplaceGroup(279494717);
                if (str5 != null) {
                    TextKt.m2375Text4IGK_g(str5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                    Unit unit13 = Unit.INSTANCE;
                    Unit unit14 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.startReplaceGroup(-26466068);
                if (str6 != null) {
                    RowsKt.RowValue(str6, null, composer2, 0, 2);
                    Unit unit15 = Unit.INSTANCE;
                    Unit unit16 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                CallExpandIcon(z, composer2, (i7 >> 6) & 14);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str4 = str6;
            } else {
                if (i9 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1810427652, i7, -1, "com.wangzan101.mika.calls.ui.CallFoldRow (CallSettingsScreen.kt:774)");
                }
                if (z) {
                    i8 = R.string.calls_collapse;
                } else {
                    i8 = R.string.calls_expand;
                }
                strStringResource = StringResources_androidKt.stringResource(i8, composerStartRestartGroup, 0);
                Modifier modifierM271clickableXHw0xAI$default5 = ClickableKt.m271clickableXHw0xAI$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), testTag), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strStringResource);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM684paddingVpY3zN8 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default5, false, (Function1) objRememberedValue, 1, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
                Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, centerVertically5, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN8);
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
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                RowsKt.m9159IconTilegKt5lHk(icon, null, null, composerStartRestartGroup, i7 & 14, 6);
                Modifier modifierWeight$default5 = RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                str6 = str4;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composer2, (i7 >> 3) & 14, 0, 65534);
                composer2.startReplaceGroup(279494717);
                if (str5 != null) {
                    TextKt.m2375Text4IGK_g(str5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                    Unit unit17 = Unit.INSTANCE;
                    Unit unit18 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.startReplaceGroup(-26466068);
                if (str6 != null) {
                    RowsKt.RowValue(str6, null, composer2, 0, 2);
                    Unit unit19 = Unit.INSTANCE;
                    Unit unit110 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                CallExpandIcon(z, composer2, (i7 >> 6) & 14);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str4 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str11 = str5;
                final String str12 = str4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSettingsScreenKt.CallFoldRow$lambda$170(icon, title, z, testTag, str11, str12, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        str4 = str2;
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(onClick)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            i3 |= i6;
        }
        i7 = i3;
        if ((599187 & i7) == 599186) {
            if (i9 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i4 != 0) {
                str4 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1810427652, i7, -1, "com.wangzan101.mika.calls.ui.CallFoldRow (CallSettingsScreen.kt:774)");
            }
            if (z) {
                i8 = R.string.calls_collapse;
            } else {
                i8 = R.string.calls_expand;
            }
            strStringResource = StringResources_androidKt.stringResource(i8, composerStartRestartGroup, 0);
            Modifier modifierM271clickableXHw0xAI$default6 = ClickableKt.m271clickableXHw0xAI$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), testTag), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(strStringResource);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM684paddingVpY3zN9 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default6, false, (Function1) objRememberedValue, 1, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_9 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_9, centerVertically6, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN9);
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
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
            RowsKt.m9159IconTilegKt5lHk(icon, null, null, composerStartRestartGroup, i7 & 14, 6);
            Modifier modifierWeight$default6 = RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default6);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            str6 = str4;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composer2, (i7 >> 3) & 14, 0, 65534);
            composer2.startReplaceGroup(279494717);
            if (str5 != null) {
                TextKt.m2375Text4IGK_g(str5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                Unit unit111 = Unit.INSTANCE;
                Unit unit112 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.startReplaceGroup(-26466068);
            if (str6 != null) {
                RowsKt.RowValue(str6, null, composer2, 0, 2);
                Unit unit113 = Unit.INSTANCE;
                Unit unit114 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            CallExpandIcon(z, composer2, (i7 >> 6) & 14);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str4 = str6;
        } else {
            if (i9 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i4 != 0) {
                str4 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1810427652, i7, -1, "com.wangzan101.mika.calls.ui.CallFoldRow (CallSettingsScreen.kt:774)");
            }
            if (z) {
                i8 = R.string.calls_collapse;
            } else {
                i8 = R.string.calls_expand;
            }
            strStringResource = StringResources_androidKt.stringResource(i8, composerStartRestartGroup, 0);
            Modifier modifierM271clickableXHw0xAI$default7 = ClickableKt.m271clickableXHw0xAI$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), testTag), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(strStringResource);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.CallFoldRow$lambda$165$lambda$164(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM684paddingVpY3zN10 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default7, false, (Function1) objRememberedValue, 1, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10));
            Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_10 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_10, centerVertically7, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN10);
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
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
            RowsKt.m9159IconTilegKt5lHk(icon, null, null, composerStartRestartGroup, i7 & 14, 6);
            Modifier modifierWeight$default7 = RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default7);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            str6 = str4;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composer2, (i7 >> 3) & 14, 0, 65534);
            composer2.startReplaceGroup(279494717);
            if (str5 != null) {
                TextKt.m2375Text4IGK_g(str5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                Unit unit115 = Unit.INSTANCE;
                Unit unit116 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.startReplaceGroup(-26466068);
            if (str6 != null) {
                RowsKt.RowValue(str6, null, composer2, 0, 2);
                Unit unit117 = Unit.INSTANCE;
                Unit unit118 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            CallExpandIcon(z, composer2, (i7 >> 6) & 14);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str4 = str6;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str13 = str5;
            final String str14 = str4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallFoldRow$lambda$170(icon, title, z, testTag, str13, str14, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFoldRow$lambda$165$lambda$164(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setStateDescription(semantics, str);
        return Unit.INSTANCE;
    }

    public static final void CallExpandIcon(final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1052715376);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1052715376, i2, -1, "com.wangzan101.mika.calls.ui.CallExpandIcon (CallSettingsScreen.kt:793)");
            }
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getChevron(), (String) null, RotateKt.rotate(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), z ? -90.0f : 90.0f), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallExpandIcon$lambda$171(z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x012f  */
    /* JADX WARN: Code duplicated, block: B:62:0x013a  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void CallPrimaryButton(final String text, final boolean z, final Function0<Unit> onClick, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-603272251);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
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
            i3 |= composerStartRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-603272251, i4, -1, "com.wangzan101.mika.calls.ui.CallPrimaryButton (CallSettingsScreen.kt:800)");
                }
                Modifier modifier5 = modifier3;
                composer2 = composerStartRestartGroup;
                ButtonKt.Button(onClick, SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(48), 0.0f, 2, null), z, MikaShapes.INSTANCE.getButton(), ButtonDefaults.INSTANCE.m1490buttonColorsro_MJ88(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getOnAccent(), 0L, 0L, composerStartRestartGroup, ButtonDefaults.$stable << 12, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1071036971, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPrimaryButton.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                        invoke(rowScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope Button, Composer composer3, int i6) {
                        Intrinsics.checkNotNullParameter(Button, "$this$Button");
                        if ((i6 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071036971, i6, -1, "com.wangzan101.mika.calls.ui.CallPrimaryButton.<anonymous> (CallSettingsScreen.kt:805)");
                        }
                        TextKt.m2375Text4IGK_g(text, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i4 >> 6) & 14) | 805309440 | ((i4 << 3) & 896), 480);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallSettingsScreenKt.CallPrimaryButton$lambda$172(text, z, onClick, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 1171) == 1170) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-603272251, i4, -1, "com.wangzan101.mika.calls.ui.CallPrimaryButton (CallSettingsScreen.kt:800)");
            }
            Modifier modifier6 = modifier3;
            composer2 = composerStartRestartGroup;
            ButtonKt.Button(onClick, SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(48), 0.0f, 2, null), z, MikaShapes.INSTANCE.getButton(), ButtonDefaults.INSTANCE.m1490buttonColorsro_MJ88(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getOnAccent(), 0L, 0L, composerStartRestartGroup, ButtonDefaults.$stable << 12, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1071036971, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPrimaryButton.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer3, int i6) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    if ((i6 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071036971, i6, -1, "com.wangzan101.mika.calls.ui.CallPrimaryButton.<anonymous> (CallSettingsScreen.kt:805)");
                    }
                    TextKt.m2375Text4IGK_g(text, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i4 >> 6) & 14) | 805309440 | ((i4 << 3) & 896), 480);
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
                ComposerKt.traceEventStart(-603272251, i4, -1, "com.wangzan101.mika.calls.ui.CallPrimaryButton (CallSettingsScreen.kt:800)");
            }
            Modifier modifier7 = modifier3;
            composer2 = composerStartRestartGroup;
            ButtonKt.Button(onClick, SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(48), 0.0f, 2, null), z, MikaShapes.INSTANCE.getButton(), ButtonDefaults.INSTANCE.m1490buttonColorsro_MJ88(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getOnAccent(), 0L, 0L, composerStartRestartGroup, ButtonDefaults.$stable << 12, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1071036971, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallPrimaryButton.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer3, int i6) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    if ((i6 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071036971, i6, -1, "com.wangzan101.mika.calls.ui.CallPrimaryButton.<anonymous> (CallSettingsScreen.kt:805)");
                    }
                    TextKt.m2375Text4IGK_g(text, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i4 >> 6) & 14) | 805309440 | ((i4 << 3) & 896), 480);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallPrimaryButton$lambda$172(text, z, onClick, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String directionLabel(CallDirection direction, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        composer.startReplaceGroup(-1018782144);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1018782144, i, -1, "com.wangzan101.mika.calls.ui.directionLabel (CallSettingsScreen.kt:809)");
        }
        String strStringResource = StringResources_androidKt.stringResource(direction == CallDirection.INCOMING ? R.string.calls_direction_in : R.string.calls_direction_out, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    private static final String phaseLabel(CallPhase callPhase, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-1393502144);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1393502144, i, -1, "com.wangzan101.mika.calls.ui.phaseLabel (CallSettingsScreen.kt:814)");
        }
        switch (WhenMappings.$EnumSwitchMapping$2[callPhase.ordinal()]) {
            case 1:
                i2 = R.string.calls_dialing;
                break;
            case 2:
                i2 = R.string.calls_ringing;
                break;
            case 3:
                i2 = R.string.calls_connecting;
                break;
            case 4:
                i2 = R.string.calls_connected;
                break;
            case 5:
                i2 = R.string.calls_holding;
                break;
            case 6:
                i2 = R.string.calls_disconnecting;
                break;
            case 7:
                i2 = R.string.calls_system_active;
                break;
            case 8:
                i2 = R.string.calls_no_current;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    private static final void CallProfileDialog(final CallConfig callConfig, final Function0<Unit> function0, final Function2<? super CallConfig, ? super Continuation<? super Boolean>, ? extends Object> function2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int iIntValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(-684877803);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(callConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-684877803, i3, -1, "com.wangzan101.mika.calls.ui.CallProfileDialog (CallSettingsScreen.kt:826)");
            }
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(callConfig);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallProfileDialog$lambda$174$lambda$173(callConfig);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(callConfig);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallProfileDialog$lambda$178$lambda$177(callConfig);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(callConfig);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallProfileDialog$lambda$182$lambda$181(callConfig);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue6 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue6).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Integer intOrNull = StringsKt.toIntOrNull(CallProfileDialog$lambda$183(mutableState3));
            if (intOrNull == null || ((iIntValue = intOrNull.intValue()) != 0 && (15 > iIntValue || iIntValue >= 601))) {
                intOrNull = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.CallProfileDialog$lambda$193$lambda$192(function0, mutableState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue7, ComposableLambdaKt.rememberComposableLambda(-839145379, true, new C08782(intOrNull, coroutineScope, function2, mutableState, mutableState2, callConfig, function0, mutableState4, mutableState5), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-412590881, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt.CallProfileDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-412590881, i4, -1, "com.wangzan101.mika.calls.ui.CallProfileDialog.<anonymous> (CallSettingsScreen.kt:863)");
                    }
                    ButtonKt.TextButton(function0, null, !CallSettingsScreenKt.CallProfileDialog$lambda$186(mutableState4), null, null, null, null, null, null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.getLambda$1592639900$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 506);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.getLambda$13963617$app_release(), ComposableLambdaKt.rememberComposableLambda(-1920242782, true, new C08804(mutableState, mutableState2, mutableState3, mutableState4, mutableState5), composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallSettingsScreenKt.CallProfileDialog$lambda$194(callConfig, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallProfileDialog$lambda$174$lambda$173(CallConfig callConfig) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callConfig.getGreeting(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallProfileDialog$lambda$175(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallProfileDialog$lambda$178$lambda$177(CallConfig callConfig) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callConfig.getSystemPrompt(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallProfileDialog$lambda$179(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallProfileDialog$lambda$182$lambda$181(CallConfig callConfig) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(callConfig.getMaxCallSeconds()), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallProfileDialog$lambda$183(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallProfileDialog$lambda$186(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallProfileDialog$lambda$187(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallProfileDialog$lambda$189(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallProfileDialog$lambda$190(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallProfileDialog$lambda$193$lambda$192(Function0 function0, MutableState mutableState) {
        if (!CallProfileDialog$lambda$186(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallProfileDialog$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08804 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ MutableState<String> $greeting$delegate;
        final /* synthetic */ MutableState<String> $prompt$delegate;
        final /* synthetic */ MutableState<String> $seconds$delegate;

        C08804(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
            this.$greeting$delegate = mutableState;
            this.$prompt$delegate = mutableState2;
            this.$seconds$delegate = mutableState3;
            this.$busy$delegate = mutableState4;
            this.$error$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallSettingsScreenKt.CallProfileDialog$lambda$176(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallSettingsScreenKt.CallProfileDialog$lambda$180(mutableState, it);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1920242782, i, -1, "com.wangzan101.mika.calls.ui.CallProfileDialog.<anonymous> (CallSettingsScreen.kt:838)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(440), 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            final MutableState<String> mutableState = this.$greeting$delegate;
            final MutableState<String> mutableState2 = this.$prompt$delegate;
            final MutableState<String> mutableState3 = this.$seconds$delegate;
            MutableState<Boolean> mutableState4 = this.$busy$delegate;
            MutableState<Boolean> mutableState5 = this.$error$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            String strCallProfileDialog$lambda$175 = CallSettingsScreenKt.CallProfileDialog$lambda$175(mutableState);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z = !CallSettingsScreenKt.CallProfileDialog$lambda$186(mutableState4);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallProfileDialog$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.C08804.invoke$lambda$6$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallProfileDialog$lambda$175, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6991getLambda$777121886$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallSettingsScreenKt.INSTANCE.getLambda$1609642927$app_release(), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, composer, 1573248, 100663680, 782256);
            String strCallProfileDialog$lambda$179 = CallSettingsScreenKt.CallProfileDialog$lambda$179(mutableState2);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z2 = !CallSettingsScreenKt.CallProfileDialog$lambda$186(mutableState4);
            composer.startReplaceGroup(5004770);
            boolean zChanged2 = composer.changed(mutableState2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallProfileDialog$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.C08804.invoke$lambda$6$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallProfileDialog$lambda$179, (Function1<? super String, Unit>) objRememberedValue2, modifierFillMaxWidth$default2, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6984getLambda$1582333351$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 5, 0, composer, 1573248, 100663296, 786352);
            String strCallProfileDialog$lambda$183 = CallSettingsScreenKt.CallProfileDialog$lambda$183(mutableState3);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z3 = !CallSettingsScreenKt.CallProfileDialog$lambda$186(mutableState4);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            composer.startReplaceGroup(5004770);
            boolean zChanged3 = composer.changed(mutableState3);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallProfileDialog$4$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallSettingsScreenKt.C08804.invoke$lambda$6$lambda$5$lambda$4(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallProfileDialog$lambda$183, (Function1<? super String, Unit>) objRememberedValue3, modifierFillMaxWidth$default3, z3, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6982getLambda$110054758$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12779520, 884656);
            composer.startReplaceGroup(816520638);
            if (CallSettingsScreenKt.CallProfileDialog$lambda$189(mutableState5)) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_action_failed, composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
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
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState mutableState, String it) throws IOException {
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
            CallSettingsScreenKt.CallProfileDialog$lambda$184(mutableState, StringsKt.take(sb.toString(), 3));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallProfileDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08782 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ CallConfig $config;
        final /* synthetic */ Integer $duration;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ MutableState<String> $greeting$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function2<CallConfig, Continuation<? super Boolean>, Object> $onSave;
        final /* synthetic */ MutableState<String> $prompt$delegate;
        final /* synthetic */ CoroutineScope $scope;

        /* JADX WARN: Multi-variable type inference failed */
        C08782(Integer num, CoroutineScope coroutineScope, Function2<? super CallConfig, ? super Continuation<? super Boolean>, ? extends Object> function2, MutableState<String> mutableState, MutableState<String> mutableState2, CallConfig callConfig, Function0<Unit> function0, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
            this.$duration = num;
            this.$scope = coroutineScope;
            this.$onSave = function2;
            this.$greeting$delegate = mutableState;
            this.$prompt$delegate = mutableState2;
            this.$config = callConfig;
            this.$onDismiss = function0;
            this.$busy$delegate = mutableState3;
            this.$error$delegate = mutableState4;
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
                ComposerKt.traceEventStart(-839145379, i, -1, "com.wangzan101.mika.calls.ui.CallProfileDialog.<anonymous> (CallSettingsScreen.kt:852)");
            }
            boolean z = (this.$duration == null || CallSettingsScreenKt.CallProfileDialog$lambda$186(this.$busy$delegate)) ? false : true;
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$duration) | composer.changedInstance(this.$scope) | composer.changedInstance(this.$onSave) | composer.changed(this.$greeting$delegate) | composer.changed(this.$prompt$delegate) | composer.changedInstance(this.$config) | composer.changed(this.$onDismiss);
            final Integer num = this.$duration;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$busy$delegate;
            final Function2<CallConfig, Continuation<? super Boolean>, Object> function2 = this.$onSave;
            final CallConfig callConfig = this.$config;
            final Function0<Unit> function0 = this.$onDismiss;
            final MutableState<String> mutableState2 = this.$greeting$delegate;
            final MutableState<String> mutableState3 = this.$prompt$delegate;
            final MutableState<Boolean> mutableState4 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallProfileDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallSettingsScreenKt.C08782.invoke$lambda$1$lambda$0(num, coroutineScope, mutableState, function2, callConfig, function0, mutableState2, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, z, null, null, null, null, null, null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.getLambda$1166085402$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Integer num, CoroutineScope coroutineScope, MutableState mutableState, Function2 function2, CallConfig callConfig, Function0 function0, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            if (num != null) {
                int iIntValue = num.intValue();
                CallSettingsScreenKt.CallProfileDialog$lambda$187(mutableState, true);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallSettingsScreenKt$CallProfileDialog$2$1$1$1(function2, callConfig, iIntValue, function0, mutableState2, mutableState3, mutableState4, mutableState, null), 3, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallConfig CallSettingsWorkspace$lambda$24(State<CallConfig> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallRuntimeState CallSettingsWorkspace$lambda$25(State<CallRuntimeState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<CallRecord> CallSettingsWorkspace$lambda$26(State<? extends List<CallRecord>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$lambda$48(MutableState<CallWorkspaceTab> mutableState, CallWorkspaceTab callWorkspaceTab) {
        mutableState.setValue(callWorkspaceTab);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallSettingsWorkspace$lambda$52(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CurrentCallCard$lambda$137(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallProfileDialog$lambda$176(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallProfileDialog$lambda$180(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallProfileDialog$lambda$184(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
