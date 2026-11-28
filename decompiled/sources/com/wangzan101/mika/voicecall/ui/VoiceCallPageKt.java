package com.wangzan101.mika.voicecall.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.capsule.CapsulePreviewKt;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.MarkdownModel;
import com.wangzan101.mika.ui.MarkdownTextKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaSize;
import com.wangzan101.mika.ui.theme.MikaSpace;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voicecall.RouteDevice;
import com.wangzan101.mika.voicecall.VoiceCallCopyKt;
import com.wangzan101.mika.voicecall.VoiceCallFeedItem;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import com.wangzan101.mika.voicecall.VoiceCallState;
import com.wangzan101.mika.voicecall.VoiceCallTurn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VoiceCallPage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001an\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u0011\u001a-\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010\u001a\u001a$\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0018H\u0002\u001a\u0015\u0010!\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\"\u001a\u0017\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010%\u001a \u0010&\u001a\u00020\u00012\u0011\u0010'\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b(H\u0003¢\u0006\u0002\u0010)\u001a\u000e\u0010*\u001a\u0004\u0018\u00010+*\u00020,H\u0002\u001a`\u0010-\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b(2\b\u0010/\u001a\u0004\u0018\u00010\r2\u0006\u00100\u001a\u00020\u001d2\u001c\u0010'\u001a\u0018\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b(¢\u0006\u0002\b2H\u0003¢\u0006\u0004\b3\u00104\u001a¡\u0001\u00105\u001a\u00020\u00012\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\n2\b\u00108\u001a\u0004\u0018\u00010$2\b\u00109\u001a\u0004\u0018\u00010\r2\b\u0010:\u001a\u0004\u0018\u00010\r2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0=2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00072\u001c\b\u0002\u0010?\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\u001cH\u0003¢\u0006\u0002\u0010@\u001a#\u0010A\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\r2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010D\u001a\u0015\u0010E\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\rH\u0003¢\u0006\u0002\u0010F\u001a\u001f\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0003¢\u0006\u0004\bL\u0010M\u001a9\u0010N\u001a\u00020\u00012\u0006\u0010H\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u00182\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010Q\u001a\u0015\u0010R\u001a\u00020\u00012\u0006\u0010H\u001a\u00020\bH\u0003¢\u0006\u0002\u0010S\u001a#\u0010T\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\r2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010D\u001a{\u0010U\u001a\u00020\u00012\u0006\u0010V\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010W\u001a\u00020\u00182\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00182\u0006\u0010[\u001a\u00020\r2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010`\u001aC\u0010a\u001a\u00020\u00012\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u00182\u0006\u0010f\u001a\u00020\u00182\u0006\u0010g\u001a\u00020\r2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010h\u001a+\u0010i\u001a\u00020\u00012\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010j\u001a\u00020kH\u0003¢\u0006\u0002\u0010l\u001a)\u0010m\u001a\u00020\u00012\u0006\u0010X\u001a\u00020Y2\u0006\u0010n\u001a\u00020\u001d2\b\b\u0002\u0010j\u001a\u00020kH\u0003¢\u0006\u0004\bo\u0010p\u001a-\u0010u\u001a\u00020\u00012\u0006\u0010d\u001a\u00020\r2\b\b\u0002\u0010j\u001a\u00020k2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010v\u001aM\u0010w\u001a\u00020\u00012\u0006\u0010x\u001a\u00020y2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010}\u001a\u0011\u0010~\u001a\u00020r2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0002\u001a3\u0010\u0086\u0001\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\n2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0=H\u0003¢\u0006\u0003\u0010\u0087\u0001\"\u000e\u0010q\u001a\u00020rX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010s\u001a\u00020tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000f\u0010\u0081\u0001\u001a\u00020YX\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0082\u0001\u001a\u00020rX\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0083\u0001\u001a\u00020KX\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0084\u0001\"\u000f\u0010\u0085\u0001\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0088\u0001\u001a\u00020KX\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0084\u0001¨\u0006\u0089\u0001²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020YX\u008a\u0084\u0002²\u0006\u000b\u0010\u008b\u0001\u001a\u00020YX\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\u0010\u00106\u001a\b\u0012\u0004\u0012\u0002070\nX\u008a\u0084\u0002²\u0006\u0010\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0=X\u008a\u0084\u0002²\u0006\f\u0010\u008c\u0001\u001a\u00030\u008d\u0001X\u008a\u0084\u0002²\u0006\n\u0010[\u001a\u00020\rX\u008a\u0084\u0002²\u0006\u000b\u0010\u008e\u0001\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\rX\u008a\u008e\u0002²\u0006\u000b\u0010\u008f\u0001\u001a\u00020$X\u008a\u008e\u0002²\u0006\u000e\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001X\u008a\u0084\u0002"}, d2 = {"VoiceCallPage", "", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "onCollapse", "Lkotlin/Function0;", "onOpenTask", "Lkotlin/Function1;", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Task;", "calls", "", "Lcom/wangzan101/mika/chat/ConversationCall;", "onOpenRecord", "", "Lkotlin/ParameterName;", "name", "callId", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "statusLine", "state", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "turn", "Lcom/wangzan101/mika/voicecall/VoiceCallTurn;", "muted", "", "busy", "(Lcom/wangzan101/mika/voicecall/VoiceCallState;Lcom/wangzan101/mika/voicecall/VoiceCallTurn;ZZLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "ballColors", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "failed", "rememberCallClock", "(Lcom/wangzan101/mika/voicecall/VoiceCallState;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "rememberStartedAt", "", "(Lcom/wangzan101/mika/voicecall/VoiceCallState;Landroidx/compose/runtime/Composer;I)Ljava/lang/Long;", "CallDialog", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "dialogWindow", "Landroid/view/Window;", "Landroid/view/View;", "CallPage", "header", NotificationCompat.CATEGORY_STATUS, "statusColor", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "CallPage-ww6aTOc", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ljava/lang/String;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "CallFeed", "items", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem;", "startedAt", "failedText", "endedText", "onRetry", "screens", "", "onWatch", "lastCall", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/Pair;Landroidx/compose/runtime/Composer;II)V", "LastCallLink", "text", "onClick", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SystemPill", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "SaidBubble", "item", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Said;", "max", "Landroidx/compose/ui/unit/Dp;", "SaidBubble-ziNgDLE", "(Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Said;FLandroidx/compose/runtime/Composer;I)V", "TaskCard", "hasScreen", "onOpen", "(Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Task;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TaskSteps", "(Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Task;Landroidx/compose/runtime/Composer;I)V", "FailedCard", "CallDock", "active", "speakerOn", "level", "", "mikaSpeaking", "clock", "onMute", "onSpeaker", "onSend", "onHangup", "(ZZZFZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RoundToggle", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "on", PocketGuardManager.ENABLED, "tag", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TypeLine", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "LevelBars", "color", "LevelBars-3IgeMak", "(FJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "BAR_COUNT", "", "LINE_BREAKS", "Lkotlin/text/Regex;", "PillButton", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "VoiceCallGate", "stage", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallGateStage;", "onRequestPermission", "onOpenSettings", "onGoConfigure", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallGateStage;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "phaseText", "phase", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "PARTIAL_ALPHA", "VISIBLE_STEPS", "STEPS_WINDOW_FALLBACK", "F", "SCREEN_LINGER_MS", "WatchedScreen", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;Ljava/util/List;Ljava/util/Set;Landroidx/compose/runtime/Composer;I)V", "SCREEN_PANEL_HEIGHT", "app_release", "micLevel", "speakerLevel", "device", "Lcom/wangzan101/mika/voicecall/RouteDevice;", "typing", "timeNanos", "frame", "Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallPageKt {
    private static final int BAR_COUNT = 28;
    private static final float PARTIAL_ALPHA = 0.6f;
    private static final long SCREEN_LINGER_MS = 2000;
    private static final int VISIBLE_STEPS = 2;
    private static final Regex LINE_BREAKS = new Regex("\\s*\\n+\\s*");
    private static final float STEPS_WINDOW_FALLBACK = Dp.m6302constructorimpl(64);
    private static final float SCREEN_PANEL_HEIGHT = Dp.m6302constructorimpl(260);

    /* JADX INFO: compiled from: VoiceCallPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeskTaskPhase.values().length];
            try {
                iArr[DeskTaskPhase.Running.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeskTaskPhase.Queued.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeskTaskPhase.NeedsYou.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeskTaskPhase.Done.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeskTaskPhase.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeskTaskPhase.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallDialog$lambda$23(Function2 function2, int i, Composer composer, int i2) {
        CallDialog(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallDock$lambda$78(boolean z, boolean z2, boolean z3, float f, boolean z4, String str, Function0 function0, Function0 function1, Function1 function2, Function0 function3, int i, Composer composer, int i2) {
        CallDock(z, z2, z3, f, z4, str, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFeed$lambda$39(List list, Long l, String str, String str2, Function0 function0, Set set, Function1 function1, Function1 function2, Pair pair, int i, int i2, Composer composer, int i3) {
        CallFeed(list, l, str, str2, function0, set, function1, function2, pair, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallPage_ww6aTOc$lambda$33(Function0 function0, Function2 function2, String str, long j, Function3 function3, int i, Composer composer, int i2) {
        m9460CallPageww6aTOc(function0, function2, str, j, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FailedCard$lambda$69(String str, Function0 function0, int i, Composer composer, int i2) {
        FailedCard(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LastCallLink$lambda$41(String str, Function0 function0, int i, Composer composer, int i2) {
        LastCallLink(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LevelBars_3IgeMak$lambda$99(float f, long j, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m9461LevelBars3IgeMak(f, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillButton$lambda$101(String str, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        PillButton(str, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoundToggle$lambda$80(ImageVector imageVector, String str, boolean z, boolean z2, String str2, Function0 function0, int i, Composer composer, int i2) {
        RoundToggle(imageVector, str, z, z2, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SaidBubble_ziNgDLE$lambda$45(VoiceCallFeedItem.Said said, float f, int i, Composer composer, int i2) {
        m9462SaidBubbleziNgDLE(said, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SystemPill$lambda$43(String str, int i, Composer composer, int i2) {
        SystemPill(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskCard$lambda$50(VoiceCallFeedItem.Task task, boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        TaskCard(task, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskSteps$lambda$51(VoiceCallFeedItem.Task task, int i, Composer composer, int i2) {
        TaskSteps(task, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskSteps$lambda$66(VoiceCallFeedItem.Task task, int i, Composer composer, int i2) {
        TaskSteps(task, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypeLine$lambda$91(Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TypeLine(function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallGate$lambda$102(VoiceCallGateStage voiceCallGateStage, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        VoiceCallGate(voiceCallGateStage, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallPage$lambda$15(VoiceCallHolder voiceCallHolder, Function0 function0, Function1 function1, List list, Function1 function2, int i, int i2, Composer composer, int i3) {
        VoiceCallPage(voiceCallHolder, function0, function1, list, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WatchedScreen$lambda$103(VoiceCallHolder voiceCallHolder, List list, Set set, int i, Composer composer, int i2) {
        WatchedScreen(voiceCallHolder, list, set, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WatchedScreen$lambda$106(VoiceCallHolder voiceCallHolder, List list, Set set, int i, Composer composer, int i2) {
        WatchedScreen(voiceCallHolder, list, set, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WatchedScreen$lambda$116(VoiceCallHolder voiceCallHolder, List list, Set set, int i, Composer composer, int i2) {
        WatchedScreen(voiceCallHolder, list, set, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallPage$lambda$1$lambda$0(VoiceCallFeedItem.Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallPage$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x026b  */
    /* JADX WARN: Code duplicated, block: B:103:0x026d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0275  */
    /* JADX WARN: Code duplicated, block: B:106:0x027a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0281  */
    /* JADX WARN: Code duplicated, block: B:112:0x028d  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:125:0x0303  */
    /* JADX WARN: Code duplicated, block: B:127:0x030a  */
    /* JADX WARN: Code duplicated, block: B:129:0x030e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0313  */
    /* JADX WARN: Code duplicated, block: B:133:0x037e  */
    /* JADX WARN: Code duplicated, block: B:137:0x038d  */
    /* JADX WARN: Code duplicated, block: B:139:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:84:0x0137  */
    /* JADX WARN: Code duplicated, block: B:90:0x0199  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dc  */
    public static final void VoiceCallPage(final VoiceCallHolder call, final Function0<Unit> onCollapse, Function1<? super VoiceCallFeedItem.Task, Unit> function1, List<ConversationCall> list, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        final Function1<? super VoiceCallFeedItem.Task, Unit> function3;
        int i4;
        List<ConversationCall> list2;
        int i5;
        int i6;
        Function1<? super String, Unit> function4;
        int i7;
        int i8;
        Function1<? super VoiceCallFeedItem.Task, Unit> function5;
        List<ConversationCall> listEmptyList;
        Function1<? super String, Unit> function6;
        ListIterator<ConversationCall> listIterator;
        ConversationCall conversationCallPrevious;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        State stateCollectAsState;
        State stateCollectAsState2;
        State stateCollectAsState3;
        State stateCollectAsState4;
        State stateCollectAsState5;
        boolean z;
        final float fVoiceCallPage$lambda$14$lambda$8;
        VoiceCallShape voiceCallShape;
        MikaColors colors;
        VoiceCallState voiceCallStateVoiceCallPage$lambda$14$lambda$5;
        long ink3;
        Composer composer2;
        final Function1<? super String, Unit> function7;
        final List<ConversationCall> list3;
        Object objRememberedValue;
        Object objRememberedValue2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(onCollapse, "onCollapse");
        Composer composerStartRestartGroup = composer.startRestartGroup(-242481039);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(call) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCollapse) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    list2 = list;
                    if (composerStartRestartGroup.changedInstance(list2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & CpioConstants.C_ISBLK) == 0) {
                        function4 = function2;
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i3;
                    if ((i8 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i9 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function1) objRememberedValue2;
                        } else {
                            function5 = function3;
                        }
                        if (i4 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function1) objRememberedValue;
                        } else {
                            function6 = function4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                        }
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Context context = (Context) objConsume;
                        listIterator = listEmptyList.listIterator(listEmptyList.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                conversationCallPrevious = null;
                                break;
                            }
                            conversationCallPrevious = listIterator.previous();
                        } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                        ConversationCall conversationCall = conversationCallPrevious;
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        VoiceCallSession session = call.getSession();
                        stateCollectAsState = SnapshotStateKt.collectAsState(session.getState(), null, composerStartRestartGroup, 0, 1);
                        stateCollectAsState2 = SnapshotStateKt.collectAsState(session.getTurn(), null, composerStartRestartGroup, 0, 1);
                        stateCollectAsState3 = SnapshotStateKt.collectAsState(session.getMuted(), null, composerStartRestartGroup, 0, 1);
                        stateCollectAsState4 = SnapshotStateKt.collectAsState(session.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                        stateCollectAsState5 = SnapshotStateKt.collectAsState(session.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                        State stateCollectAsState6 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                        State stateCollectAsState7 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                        State stateCollectAsState8 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                        State stateCollectAsState9 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                        String strRememberCallClock = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                        Long lRememberStartedAt = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                        z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                        if (!z) {
                            fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                        } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                            fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                        } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                            fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                        } else {
                            fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                        }
                        if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting) || (VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.MicCheck)) {
                            voiceCallShape = VoiceCallShape.Web;
                        } else if (VoiceCallPage$lambda$14$lambda$10(stateCollectAsState6)) {
                            voiceCallShape = VoiceCallShape.Orbits;
                        } else if (fVoiceCallPage$lambda$14$lambda$8 > 0.04f) {
                            voiceCallShape = VoiceCallShape.Wave;
                        } else {
                            voiceCallShape = VoiceCallShape.Globe;
                        }
                        final VoiceCallShape voiceCallShape2 = voiceCallShape;
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        final Pair<Color, Color> pairBallColors = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                        float f = fVoiceCallPage$lambda$14$lambda$8;
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i10) {
                                if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                                }
                                VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape2, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors.getFirst().m3852unboximpl(), pairBallColors.getSecond().m3852unboximpl(), composer3, 28032, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        String strStatusLine = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState6), composerStartRestartGroup, 0);
                        voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                        if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                            ink3 = colors.getOk();
                        } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                            ink3 = colors.getBad();
                        } else {
                            ink3 = colors.getInk3();
                        }
                        long j = ink3;
                        List<ConversationCall> list4 = listEmptyList;
                        VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$2 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f, strRememberCallClock, session, stateCollectAsState3, stateCollectAsState9, stateCollectAsState7, stateCollectAsState8, lRememberStartedAt, function5, conversationCall, voiceCallShape2, pairBallColors, stateCollectAsState, context, function6, stateCollectAsState2);
                        composer2 = composerStartRestartGroup;
                        m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda, strStatusLine, j, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$2, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function3 = function5;
                        function7 = function6;
                        list3 = list4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        list3 = list2;
                        function7 = function4;
                        composer2 = composerStartRestartGroup;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= CpioConstants.C_ISBLK;
                function4 = function2;
                i8 = i3;
                if ((i8 & 9363) == 9362) {
                    if (i9 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                    }
                    ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context2 = (Context) objConsume2;
                    listIterator = listEmptyList.listIterator(listEmptyList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            conversationCallPrevious = null;
                            break;
                        }
                        conversationCallPrevious = listIterator.previous();
                    } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                    ConversationCall conversationCall2 = conversationCallPrevious;
                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default2);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    VoiceCallSession session2 = call.getSession();
                    stateCollectAsState = SnapshotStateKt.collectAsState(session2.getState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(session2.getTurn(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(session2.getMuted(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState4 = SnapshotStateKt.collectAsState(session2.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState5 = SnapshotStateKt.collectAsState(session2.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState10 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState11 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState12 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState13 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                    String strRememberCallClock2 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    Long lRememberStartedAt2 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                    if (!z) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                    } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                    }
                    if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                        voiceCallShape = VoiceCallShape.Web;
                    } else {
                        voiceCallShape = VoiceCallShape.Web;
                    }
                    final VoiceCallShape voiceCallShape3 = voiceCallShape;
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    final Pair<Color, Color> pairBallColors2 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                    float f2 = fVoiceCallPage$lambda$14$lambda$8;
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                            }
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape3, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors2.getFirst().m3852unboximpl(), pairBallColors2.getSecond().m3852unboximpl(), composer3, 28032, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    String strStatusLine2 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState10), composerStartRestartGroup, 0);
                    voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                    if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                        ink3 = colors.getOk();
                    } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                        ink3 = colors.getBad();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    long j2 = ink3;
                    List<ConversationCall> list5 = listEmptyList;
                    VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$3 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f2, strRememberCallClock2, session2, stateCollectAsState3, stateCollectAsState13, stateCollectAsState11, stateCollectAsState12, lRememberStartedAt2, function5, conversationCall2, voiceCallShape3, pairBallColors2, stateCollectAsState, context2, function6, stateCollectAsState2);
                    composer2 = composerStartRestartGroup;
                    m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda2, strStatusLine2, j2, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$3, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function5;
                    function7 = function6;
                    list3 = list5;
                } else {
                    if (i9 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                    }
                    ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context3 = (Context) objConsume3;
                    listIterator = listEmptyList.listIterator(listEmptyList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            conversationCallPrevious = null;
                            break;
                        }
                        conversationCallPrevious = listIterator.previous();
                    } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                    ConversationCall conversationCall3 = conversationCallPrevious;
                    Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default3);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    VoiceCallSession session3 = call.getSession();
                    stateCollectAsState = SnapshotStateKt.collectAsState(session3.getState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(session3.getTurn(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(session3.getMuted(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState4 = SnapshotStateKt.collectAsState(session3.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState5 = SnapshotStateKt.collectAsState(session3.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState14 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState15 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState16 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState17 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                    String strRememberCallClock3 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    Long lRememberStartedAt3 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                    if (!z) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                    } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                    }
                    if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                        voiceCallShape = VoiceCallShape.Web;
                    } else {
                        voiceCallShape = VoiceCallShape.Web;
                    }
                    final VoiceCallShape voiceCallShape4 = voiceCallShape;
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    final Pair<Color, Color> pairBallColors3 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                    float f3 = fVoiceCallPage$lambda$14$lambda$8;
                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                            }
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape4, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors3.getFirst().m3852unboximpl(), pairBallColors3.getSecond().m3852unboximpl(), composer3, 28032, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    String strStatusLine3 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState14), composerStartRestartGroup, 0);
                    voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                    if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                        ink3 = colors.getOk();
                    } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                        ink3 = colors.getBad();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    long j3 = ink3;
                    List<ConversationCall> list6 = listEmptyList;
                    VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$4 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f3, strRememberCallClock3, session3, stateCollectAsState3, stateCollectAsState17, stateCollectAsState15, stateCollectAsState16, lRememberStartedAt3, function5, conversationCall3, voiceCallShape4, pairBallColors3, stateCollectAsState, context3, function6, stateCollectAsState2);
                    composer2 = composerStartRestartGroup;
                    m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda3, strStatusLine3, j3, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$4, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function5;
                    function7 = function6;
                    list3 = list6;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            list2 = list;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    function4 = function2;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 9363) == 9362) {
                    if (i9 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                    }
                    ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context4 = (Context) objConsume4;
                    listIterator = listEmptyList.listIterator(listEmptyList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            conversationCallPrevious = null;
                            break;
                        }
                        conversationCallPrevious = listIterator.previous();
                    } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                    ConversationCall conversationCall4 = conversationCallPrevious;
                    Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default4);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    VoiceCallSession session4 = call.getSession();
                    stateCollectAsState = SnapshotStateKt.collectAsState(session4.getState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(session4.getTurn(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(session4.getMuted(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState4 = SnapshotStateKt.collectAsState(session4.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState5 = SnapshotStateKt.collectAsState(session4.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState18 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState19 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState110 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState111 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                    String strRememberCallClock4 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    Long lRememberStartedAt4 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                    if (!z) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                    } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                    }
                    if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                        voiceCallShape = VoiceCallShape.Web;
                    } else {
                        voiceCallShape = VoiceCallShape.Web;
                    }
                    final VoiceCallShape voiceCallShape5 = voiceCallShape;
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    final Pair<Color, Color> pairBallColors4 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                    float f4 = fVoiceCallPage$lambda$14$lambda$8;
                    ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                            }
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape5, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors4.getFirst().m3852unboximpl(), pairBallColors4.getSecond().m3852unboximpl(), composer3, 28032, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    String strStatusLine4 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState18), composerStartRestartGroup, 0);
                    voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                    if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                        ink3 = colors.getOk();
                    } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                        ink3 = colors.getBad();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    long j4 = ink3;
                    List<ConversationCall> list7 = listEmptyList;
                    VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$5 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f4, strRememberCallClock4, session4, stateCollectAsState3, stateCollectAsState111, stateCollectAsState19, stateCollectAsState110, lRememberStartedAt4, function5, conversationCall4, voiceCallShape5, pairBallColors4, stateCollectAsState, context4, function6, stateCollectAsState2);
                    composer2 = composerStartRestartGroup;
                    m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda4, strStatusLine4, j4, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$5, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function5;
                    function7 = function6;
                    list3 = list7;
                } else {
                    if (i9 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                    }
                    ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context5 = (Context) objConsume5;
                    listIterator = listEmptyList.listIterator(listEmptyList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            conversationCallPrevious = null;
                            break;
                        }
                        conversationCallPrevious = listIterator.previous();
                    } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                    ConversationCall conversationCall5 = conversationCallPrevious;
                    Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default5);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    VoiceCallSession session5 = call.getSession();
                    stateCollectAsState = SnapshotStateKt.collectAsState(session5.getState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(session5.getTurn(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(session5.getMuted(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState4 = SnapshotStateKt.collectAsState(session5.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState5 = SnapshotStateKt.collectAsState(session5.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState112 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState113 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState114 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState115 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                    String strRememberCallClock5 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    Long lRememberStartedAt5 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                    if (!z) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                    } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                    }
                    if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                        voiceCallShape = VoiceCallShape.Web;
                    } else {
                        voiceCallShape = VoiceCallShape.Web;
                    }
                    final VoiceCallShape voiceCallShape6 = voiceCallShape;
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    final Pair<Color, Color> pairBallColors5 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                    float f5 = fVoiceCallPage$lambda$14$lambda$8;
                    ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                            }
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape6, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors5.getFirst().m3852unboximpl(), pairBallColors5.getSecond().m3852unboximpl(), composer3, 28032, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    String strStatusLine5 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState112), composerStartRestartGroup, 0);
                    voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                    if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                        ink3 = colors.getOk();
                    } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                        ink3 = colors.getBad();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    long j5 = ink3;
                    List<ConversationCall> list8 = listEmptyList;
                    VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$6 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f5, strRememberCallClock5, session5, stateCollectAsState3, stateCollectAsState115, stateCollectAsState113, stateCollectAsState114, lRememberStartedAt5, function5, conversationCall5, voiceCallShape6, pairBallColors5, stateCollectAsState, context5, function6, stateCollectAsState2);
                    composer2 = composerStartRestartGroup;
                    m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda5, strStatusLine5, j5, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$6, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function5;
                    function7 = function6;
                    list3 = list8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            function4 = function2;
            i8 = i3;
            if ((i8 & 9363) == 9362) {
                if (i9 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                }
                ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localContext6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context6 = (Context) objConsume6;
                listIterator = listEmptyList.listIterator(listEmptyList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        conversationCallPrevious = null;
                        break;
                    }
                    conversationCallPrevious = listIterator.previous();
                } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                ConversationCall conversationCall6 = conversationCallPrevious;
                Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default6);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                VoiceCallSession session6 = call.getSession();
                stateCollectAsState = SnapshotStateKt.collectAsState(session6.getState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(session6.getTurn(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(session6.getMuted(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState4 = SnapshotStateKt.collectAsState(session6.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState5 = SnapshotStateKt.collectAsState(session6.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState116 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState117 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState118 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState119 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                String strRememberCallClock6 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                Long lRememberStartedAt6 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                if (!z) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                }
                if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                    voiceCallShape = VoiceCallShape.Web;
                } else {
                    voiceCallShape = VoiceCallShape.Web;
                }
                final VoiceCallShape voiceCallShape7 = voiceCallShape;
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                final Pair<Color, Color> pairBallColors6 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                float f6 = fVoiceCallPage$lambda$14$lambda$8;
                ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        if ((i10 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                        }
                        VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape7, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors6.getFirst().m3852unboximpl(), pairBallColors6.getSecond().m3852unboximpl(), composer3, 28032, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                String strStatusLine6 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState116), composerStartRestartGroup, 0);
                voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                    ink3 = colors.getOk();
                } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                    ink3 = colors.getBad();
                } else {
                    ink3 = colors.getInk3();
                }
                long j6 = ink3;
                List<ConversationCall> list9 = listEmptyList;
                VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$7 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f6, strRememberCallClock6, session6, stateCollectAsState3, stateCollectAsState119, stateCollectAsState117, stateCollectAsState118, lRememberStartedAt6, function5, conversationCall6, voiceCallShape7, pairBallColors6, stateCollectAsState, context6, function6, stateCollectAsState2);
                composer2 = composerStartRestartGroup;
                m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda6, strStatusLine6, j6, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$7, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function5;
                function7 = function6;
                list3 = list9;
            } else {
                if (i9 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                }
                ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localContext7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context7 = (Context) objConsume7;
                listIterator = listEmptyList.listIterator(listEmptyList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        conversationCallPrevious = null;
                        break;
                    }
                    conversationCallPrevious = listIterator.previous();
                } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                ConversationCall conversationCall7 = conversationCallPrevious;
                Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default7);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                VoiceCallSession session7 = call.getSession();
                stateCollectAsState = SnapshotStateKt.collectAsState(session7.getState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(session7.getTurn(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(session7.getMuted(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState4 = SnapshotStateKt.collectAsState(session7.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState5 = SnapshotStateKt.collectAsState(session7.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState1110 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState1111 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState1112 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState1113 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                String strRememberCallClock7 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                Long lRememberStartedAt7 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                if (!z) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                }
                if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                    voiceCallShape = VoiceCallShape.Web;
                } else {
                    voiceCallShape = VoiceCallShape.Web;
                }
                final VoiceCallShape voiceCallShape8 = voiceCallShape;
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                final Pair<Color, Color> pairBallColors7 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                float f7 = fVoiceCallPage$lambda$14$lambda$8;
                ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        if ((i10 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                        }
                        VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape8, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors7.getFirst().m3852unboximpl(), pairBallColors7.getSecond().m3852unboximpl(), composer3, 28032, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                String strStatusLine7 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState1110), composerStartRestartGroup, 0);
                voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                    ink3 = colors.getOk();
                } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                    ink3 = colors.getBad();
                } else {
                    ink3 = colors.getInk3();
                }
                long j7 = ink3;
                List<ConversationCall> list10 = listEmptyList;
                VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$8 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f7, strRememberCallClock7, session7, stateCollectAsState3, stateCollectAsState1113, stateCollectAsState1111, stateCollectAsState1112, lRememberStartedAt7, function5, conversationCall7, voiceCallShape8, pairBallColors7, stateCollectAsState, context7, function6, stateCollectAsState2);
                composer2 = composerStartRestartGroup;
                m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda7, strStatusLine7, j7, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$8, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function5;
                function7 = function6;
                list3 = list10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                list2 = list;
                if (composerStartRestartGroup.changedInstance(list2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    function4 = function2;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 9363) == 9362) {
                    if (i9 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                    }
                    ProvidableCompositionLocal<Context> localContext8 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(localContext8);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context8 = (Context) objConsume8;
                    listIterator = listEmptyList.listIterator(listEmptyList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            conversationCallPrevious = null;
                            break;
                        }
                        conversationCallPrevious = listIterator.previous();
                    } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                    ConversationCall conversationCall8 = conversationCallPrevious;
                    Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default8);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    VoiceCallSession session8 = call.getSession();
                    stateCollectAsState = SnapshotStateKt.collectAsState(session8.getState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(session8.getTurn(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(session8.getMuted(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState4 = SnapshotStateKt.collectAsState(session8.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState5 = SnapshotStateKt.collectAsState(session8.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState1114 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState1115 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState1116 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState1117 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                    String strRememberCallClock8 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    Long lRememberStartedAt8 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                    if (!z) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                    } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                    }
                    if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                        voiceCallShape = VoiceCallShape.Web;
                    } else {
                        voiceCallShape = VoiceCallShape.Web;
                    }
                    final VoiceCallShape voiceCallShape9 = voiceCallShape;
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    final Pair<Color, Color> pairBallColors8 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                    float f8 = fVoiceCallPage$lambda$14$lambda$8;
                    ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                            }
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape9, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors8.getFirst().m3852unboximpl(), pairBallColors8.getSecond().m3852unboximpl(), composer3, 28032, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    String strStatusLine8 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState1114), composerStartRestartGroup, 0);
                    voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                    if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                        ink3 = colors.getOk();
                    } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                        ink3 = colors.getBad();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    long j8 = ink3;
                    List<ConversationCall> list11 = listEmptyList;
                    VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$9 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f8, strRememberCallClock8, session8, stateCollectAsState3, stateCollectAsState1117, stateCollectAsState1115, stateCollectAsState1116, lRememberStartedAt8, function5, conversationCall8, voiceCallShape9, pairBallColors8, stateCollectAsState, context8, function6, stateCollectAsState2);
                    composer2 = composerStartRestartGroup;
                    m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda8, strStatusLine8, j8, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$9, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function5;
                    function7 = function6;
                    list3 = list11;
                } else {
                    if (i9 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue2;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                    }
                    ProvidableCompositionLocal<Context> localContext9 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume9 = composerStartRestartGroup.consume(localContext9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context9 = (Context) objConsume9;
                    listIterator = listEmptyList.listIterator(listEmptyList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            conversationCallPrevious = null;
                            break;
                        }
                        conversationCallPrevious = listIterator.previous();
                    } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                    ConversationCall conversationCall9 = conversationCallPrevious;
                    Modifier modifierFillMaxSize$default9 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default9);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    VoiceCallSession session9 = call.getSession();
                    stateCollectAsState = SnapshotStateKt.collectAsState(session9.getState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(session9.getTurn(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(session9.getMuted(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState4 = SnapshotStateKt.collectAsState(session9.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState5 = SnapshotStateKt.collectAsState(session9.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState1118 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState1119 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState11110 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState11111 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                    String strRememberCallClock9 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    Long lRememberStartedAt9 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                    z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                    if (!z) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                    } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                        fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                    } else {
                        fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                    }
                    if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                        voiceCallShape = VoiceCallShape.Web;
                    } else {
                        voiceCallShape = VoiceCallShape.Web;
                    }
                    final VoiceCallShape voiceCallShape10 = voiceCallShape;
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    final Pair<Color, Color> pairBallColors9 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                    float f9 = fVoiceCallPage$lambda$14$lambda$8;
                    ComposableLambda composableLambdaRememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                            }
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape10, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors9.getFirst().m3852unboximpl(), pairBallColors9.getSecond().m3852unboximpl(), composer3, 28032, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    String strStatusLine9 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState1118), composerStartRestartGroup, 0);
                    voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                    if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                        ink3 = colors.getOk();
                    } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                        ink3 = colors.getBad();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    long j9 = ink3;
                    List<ConversationCall> list12 = listEmptyList;
                    VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$10 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f9, strRememberCallClock9, session9, stateCollectAsState3, stateCollectAsState11111, stateCollectAsState1119, stateCollectAsState11110, lRememberStartedAt9, function5, conversationCall9, voiceCallShape10, pairBallColors9, stateCollectAsState, context9, function6, stateCollectAsState2);
                    composer2 = composerStartRestartGroup;
                    m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda9, strStatusLine9, j9, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$10, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function5;
                    function7 = function6;
                    list3 = list12;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            function4 = function2;
            i8 = i3;
            if ((i8 & 9363) == 9362) {
                if (i9 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                }
                ProvidableCompositionLocal<Context> localContext10 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localContext10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context10 = (Context) objConsume10;
                listIterator = listEmptyList.listIterator(listEmptyList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        conversationCallPrevious = null;
                        break;
                    }
                    conversationCallPrevious = listIterator.previous();
                } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                ConversationCall conversationCall10 = conversationCallPrevious;
                Modifier modifierFillMaxSize$default10 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default10);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                VoiceCallSession session10 = call.getSession();
                stateCollectAsState = SnapshotStateKt.collectAsState(session10.getState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(session10.getTurn(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(session10.getMuted(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState4 = SnapshotStateKt.collectAsState(session10.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState5 = SnapshotStateKt.collectAsState(session10.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11112 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11113 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11114 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11115 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                String strRememberCallClock10 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                Long lRememberStartedAt10 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                if (!z) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                }
                if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                    voiceCallShape = VoiceCallShape.Web;
                } else {
                    voiceCallShape = VoiceCallShape.Web;
                }
                final VoiceCallShape voiceCallShape11 = voiceCallShape;
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                final Pair<Color, Color> pairBallColors10 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                float f10 = fVoiceCallPage$lambda$14$lambda$8;
                ComposableLambda composableLambdaRememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        if ((i10 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                        }
                        VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape11, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors10.getFirst().m3852unboximpl(), pairBallColors10.getSecond().m3852unboximpl(), composer3, 28032, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                String strStatusLine10 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState11112), composerStartRestartGroup, 0);
                voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                    ink3 = colors.getOk();
                } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                    ink3 = colors.getBad();
                } else {
                    ink3 = colors.getInk3();
                }
                long j10 = ink3;
                List<ConversationCall> list13 = listEmptyList;
                VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$11 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f10, strRememberCallClock10, session10, stateCollectAsState3, stateCollectAsState11115, stateCollectAsState11113, stateCollectAsState11114, lRememberStartedAt10, function5, conversationCall10, voiceCallShape11, pairBallColors10, stateCollectAsState, context10, function6, stateCollectAsState2);
                composer2 = composerStartRestartGroup;
                m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda10, strStatusLine10, j10, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$11, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function5;
                function7 = function6;
                list3 = list13;
            } else {
                if (i9 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                }
                ProvidableCompositionLocal<Context> localContext11 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(localContext11);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context11 = (Context) objConsume11;
                listIterator = listEmptyList.listIterator(listEmptyList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        conversationCallPrevious = null;
                        break;
                    }
                    conversationCallPrevious = listIterator.previous();
                } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                ConversationCall conversationCall11 = conversationCallPrevious;
                Modifier modifierFillMaxSize$default11 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default11);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                VoiceCallSession session11 = call.getSession();
                stateCollectAsState = SnapshotStateKt.collectAsState(session11.getState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(session11.getTurn(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(session11.getMuted(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState4 = SnapshotStateKt.collectAsState(session11.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState5 = SnapshotStateKt.collectAsState(session11.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11116 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11117 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11118 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11119 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                String strRememberCallClock11 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                Long lRememberStartedAt11 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                if (!z) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                }
                if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                    voiceCallShape = VoiceCallShape.Web;
                } else {
                    voiceCallShape = VoiceCallShape.Web;
                }
                final VoiceCallShape voiceCallShape12 = voiceCallShape;
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                final Pair<Color, Color> pairBallColors11 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                float f11 = fVoiceCallPage$lambda$14$lambda$8;
                ComposableLambda composableLambdaRememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        if ((i10 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                        }
                        VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape12, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors11.getFirst().m3852unboximpl(), pairBallColors11.getSecond().m3852unboximpl(), composer3, 28032, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                String strStatusLine11 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState11116), composerStartRestartGroup, 0);
                voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                    ink3 = colors.getOk();
                } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                    ink3 = colors.getBad();
                } else {
                    ink3 = colors.getInk3();
                }
                long j11 = ink3;
                List<ConversationCall> list14 = listEmptyList;
                VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$12 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f11, strRememberCallClock11, session11, stateCollectAsState3, stateCollectAsState11119, stateCollectAsState11117, stateCollectAsState11118, lRememberStartedAt11, function5, conversationCall11, voiceCallShape12, pairBallColors11, stateCollectAsState, context11, function6, stateCollectAsState2);
                composer2 = composerStartRestartGroup;
                m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda11, strStatusLine11, j11, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$12, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function5;
                function7 = function6;
                list3 = list14;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        list2 = list;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                function4 = function2;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((i8 & 9363) == 9362) {
                if (i9 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                }
                ProvidableCompositionLocal<Context> localContext12 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(localContext12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context12 = (Context) objConsume12;
                listIterator = listEmptyList.listIterator(listEmptyList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        conversationCallPrevious = null;
                        break;
                    }
                    conversationCallPrevious = listIterator.previous();
                } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                ConversationCall conversationCall12 = conversationCallPrevious;
                Modifier modifierFillMaxSize$default12 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default12);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                VoiceCallSession session12 = call.getSession();
                stateCollectAsState = SnapshotStateKt.collectAsState(session12.getState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(session12.getTurn(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(session12.getMuted(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState4 = SnapshotStateKt.collectAsState(session12.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState5 = SnapshotStateKt.collectAsState(session12.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111110 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111111 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111112 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111113 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                String strRememberCallClock12 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                Long lRememberStartedAt12 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                if (!z) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                }
                if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                    voiceCallShape = VoiceCallShape.Web;
                } else {
                    voiceCallShape = VoiceCallShape.Web;
                }
                final VoiceCallShape voiceCallShape13 = voiceCallShape;
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                final Pair<Color, Color> pairBallColors12 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                float f12 = fVoiceCallPage$lambda$14$lambda$8;
                ComposableLambda composableLambdaRememberComposableLambda12 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        if ((i10 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                        }
                        VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape13, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors12.getFirst().m3852unboximpl(), pairBallColors12.getSecond().m3852unboximpl(), composer3, 28032, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                String strStatusLine12 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState111110), composerStartRestartGroup, 0);
                voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                    ink3 = colors.getOk();
                } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                    ink3 = colors.getBad();
                } else {
                    ink3 = colors.getInk3();
                }
                long j12 = ink3;
                List<ConversationCall> list15 = listEmptyList;
                VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$13 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f12, strRememberCallClock12, session12, stateCollectAsState3, stateCollectAsState111113, stateCollectAsState111111, stateCollectAsState111112, lRememberStartedAt12, function5, conversationCall12, voiceCallShape13, pairBallColors12, stateCollectAsState, context12, function6, stateCollectAsState2);
                composer2 = composerStartRestartGroup;
                m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda12, strStatusLine12, j12, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$13, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function5;
                function7 = function6;
                list3 = list15;
            } else {
                if (i9 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue2;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
                }
                ProvidableCompositionLocal<Context> localContext13 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume13 = composerStartRestartGroup.consume(localContext13);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context13 = (Context) objConsume13;
                listIterator = listEmptyList.listIterator(listEmptyList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        conversationCallPrevious = null;
                        break;
                    }
                    conversationCallPrevious = listIterator.previous();
                } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
                ConversationCall conversationCall13 = conversationCallPrevious;
                Modifier modifierFillMaxSize$default13 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default13);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                VoiceCallSession session13 = call.getSession();
                stateCollectAsState = SnapshotStateKt.collectAsState(session13.getState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(session13.getTurn(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(session13.getMuted(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState4 = SnapshotStateKt.collectAsState(session13.getMicLevel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState5 = SnapshotStateKt.collectAsState(session13.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111114 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111115 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111116 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState111117 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
                String strRememberCallClock13 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                Long lRememberStartedAt13 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
                z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
                if (!z) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
                } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                    fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
                } else {
                    fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
                }
                if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                    voiceCallShape = VoiceCallShape.Web;
                } else {
                    voiceCallShape = VoiceCallShape.Web;
                }
                final VoiceCallShape voiceCallShape14 = voiceCallShape;
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                final Pair<Color, Color> pairBallColors13 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
                float f13 = fVoiceCallPage$lambda$14$lambda$8;
                ComposableLambda composableLambdaRememberComposableLambda13 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        if ((i10 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                        }
                        VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape14, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors13.getFirst().m3852unboximpl(), pairBallColors13.getSecond().m3852unboximpl(), composer3, 28032, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                String strStatusLine13 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState111114), composerStartRestartGroup, 0);
                voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
                if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                    ink3 = colors.getOk();
                } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                    ink3 = colors.getBad();
                } else {
                    ink3 = colors.getInk3();
                }
                long j13 = ink3;
                List<ConversationCall> list16 = listEmptyList;
                VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$14 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f13, strRememberCallClock13, session13, stateCollectAsState3, stateCollectAsState111117, stateCollectAsState111115, stateCollectAsState111116, lRememberStartedAt13, function5, conversationCall13, voiceCallShape14, pairBallColors13, stateCollectAsState, context13, function6, stateCollectAsState2);
                composer2 = composerStartRestartGroup;
                m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda13, strStatusLine13, j13, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$14, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function5;
                function7 = function6;
                list3 = list16;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        function4 = function2;
        i8 = i3;
        if ((i8 & 9363) == 9362) {
            if (i9 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue2;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function1) objRememberedValue;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
            }
            ProvidableCompositionLocal<Context> localContext14 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(localContext14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context14 = (Context) objConsume14;
            listIterator = listEmptyList.listIterator(listEmptyList.size());
            do {
                if (!listIterator.hasPrevious()) {
                    conversationCallPrevious = null;
                    break;
                }
                conversationCallPrevious = listIterator.previous();
            } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
            ConversationCall conversationCall14 = conversationCallPrevious;
            Modifier modifierFillMaxSize$default14 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default14);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
            VoiceCallSession session14 = call.getSession();
            stateCollectAsState = SnapshotStateKt.collectAsState(session14.getState(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(session14.getTurn(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(session14.getMuted(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState4 = SnapshotStateKt.collectAsState(session14.getMicLevel(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState5 = SnapshotStateKt.collectAsState(session14.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState111118 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState111119 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState1111110 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState1111111 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
            String strRememberCallClock14 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
            Long lRememberStartedAt14 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
            z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
            if (!z) {
                fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
            } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
            } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
            } else {
                fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
            }
            if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                voiceCallShape = VoiceCallShape.Web;
            } else {
                voiceCallShape = VoiceCallShape.Web;
            }
            final VoiceCallShape voiceCallShape15 = voiceCallShape;
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            final Pair<Color, Color> pairBallColors14 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
            float f14 = fVoiceCallPage$lambda$14$lambda$8;
            ComposableLambda composableLambdaRememberComposableLambda14 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                    }
                    VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape15, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors14.getFirst().m3852unboximpl(), pairBallColors14.getSecond().m3852unboximpl(), composer3, 28032, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            String strStatusLine14 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState111118), composerStartRestartGroup, 0);
            voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
            if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                ink3 = colors.getOk();
            } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                ink3 = colors.getBad();
            } else {
                ink3 = colors.getInk3();
            }
            long j14 = ink3;
            List<ConversationCall> list17 = listEmptyList;
            VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$15 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f14, strRememberCallClock14, session14, stateCollectAsState3, stateCollectAsState1111111, stateCollectAsState111119, stateCollectAsState1111110, lRememberStartedAt14, function5, conversationCall14, voiceCallShape15, pairBallColors14, stateCollectAsState, context14, function6, stateCollectAsState2);
            composer2 = composerStartRestartGroup;
            m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda14, strStatusLine14, j14, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$15, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function5;
            function7 = function6;
            list3 = list17;
        } else {
            if (i9 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.VoiceCallPage$lambda$1$lambda$0((VoiceCallFeedItem.Task) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue2;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.VoiceCallPage$lambda$3$lambda$2((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function1) objRememberedValue;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242481039, i8, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage (VoiceCallPage.kt:129)");
            }
            ProvidableCompositionLocal<Context> localContext15 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume15 = composerStartRestartGroup.consume(localContext15);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context15 = (Context) objConsume15;
            listIterator = listEmptyList.listIterator(listEmptyList.size());
            do {
                if (!listIterator.hasPrevious()) {
                    conversationCallPrevious = null;
                    break;
                }
                conversationCallPrevious = listIterator.previous();
            } while (Intrinsics.areEqual(conversationCallPrevious.getId(), call.getCallId()));
            ConversationCall conversationCall15 = conversationCallPrevious;
            Modifier modifierFillMaxSize$default15 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default15);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
            VoiceCallSession session15 = call.getSession();
            stateCollectAsState = SnapshotStateKt.collectAsState(session15.getState(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(session15.getTurn(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(session15.getMuted(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState4 = SnapshotStateKt.collectAsState(session15.getMicLevel(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState5 = SnapshotStateKt.collectAsState(session15.getSpeakerLevel(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState1111112 = SnapshotStateKt.collectAsState(call.getBusy(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState1111113 = SnapshotStateKt.collectAsState(call.getFeed().getItems(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState1111114 = SnapshotStateKt.collectAsState(call.getScreens(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState1111115 = SnapshotStateKt.collectAsState(call.getAudioRoute().getRoute(), null, composerStartRestartGroup, 0, 1);
            String strRememberCallClock15 = rememberCallClock(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
            Long lRememberStartedAt15 = rememberStartedAt(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), composerStartRestartGroup, 0);
            z = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Active;
            if (!z) {
                fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
            } else if (VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2) == VoiceCallTurn.Speaking) {
                fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$9(stateCollectAsState5);
            } else if (VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3)) {
                fVoiceCallPage$lambda$14$lambda$8 = 0.0f;
            } else {
                fVoiceCallPage$lambda$14$lambda$8 = VoiceCallPage$lambda$14$lambda$8(stateCollectAsState4);
            }
            if (!(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Connecting)) {
                voiceCallShape = VoiceCallShape.Web;
            } else {
                voiceCallShape = VoiceCallShape.Web;
            }
            final VoiceCallShape voiceCallShape16 = voiceCallShape;
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            final Pair<Color, Color> pairBallColors15 = ballColors(colors, VoiceCallPage$lambda$14$lambda$5(stateCollectAsState) instanceof VoiceCallState.Failed);
            float f15 = fVoiceCallPage$lambda$14$lambda$8;
            ComposableLambda composableLambdaRememberComposableLambda15 = ComposableLambdaKt.rememberComposableLambda(364112880, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(364112880, i10, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:163)");
                    }
                    VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape16, fVoiceCallPage$lambda$14$lambda$8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors15.getFirst().m3852unboximpl(), pairBallColors15.getSecond().m3852unboximpl(), composer3, 28032, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            String strStatusLine15 = statusLine(VoiceCallPage$lambda$14$lambda$5(stateCollectAsState), VoiceCallPage$lambda$14$lambda$6(stateCollectAsState2), VoiceCallPage$lambda$14$lambda$7(stateCollectAsState3), VoiceCallPage$lambda$14$lambda$10(stateCollectAsState1111112), composerStartRestartGroup, 0);
            voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPage$lambda$14$lambda$5(stateCollectAsState);
            if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Active) {
                ink3 = colors.getOk();
            } else if (voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed) {
                ink3 = colors.getBad();
            } else {
                ink3 = colors.getInk3();
            }
            long j15 = ink3;
            List<ConversationCall> list18 = listEmptyList;
            VoiceCallPageKt$VoiceCallPage$3$2 voiceCallPageKt$VoiceCallPage$3$16 = new VoiceCallPageKt$VoiceCallPage$3$2(call, onCollapse, z, f15, strRememberCallClock15, session15, stateCollectAsState3, stateCollectAsState1111115, stateCollectAsState1111113, stateCollectAsState1111114, lRememberStartedAt15, function5, conversationCall15, voiceCallShape16, pairBallColors15, stateCollectAsState, context15, function6, stateCollectAsState2);
            composer2 = composerStartRestartGroup;
            m9460CallPageww6aTOc(onCollapse, composableLambdaRememberComposableLambda15, strStatusLine15, j15, ComposableLambdaKt.rememberComposableLambda(2137310909, true, voiceCallPageKt$VoiceCallPage$3$16, composer2, 54), composer2, ((i8 >> 3) & 14) | 24624);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function5;
            function7 = function6;
            list3 = list18;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.VoiceCallPage$lambda$15(call, onCollapse, function3, list3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String statusLine(VoiceCallState voiceCallState, VoiceCallTurn voiceCallTurn, boolean z, boolean z2, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(-1760110727);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1760110727, i, -1, "com.wangzan101.mika.voicecall.ui.statusLine (VoiceCallPage.kt:215)");
        }
        if (!(voiceCallState instanceof VoiceCallState.Active)) {
            composer.startReplaceGroup(750711315);
            composer.endReplaceGroup();
            strStringResource = VoiceCallCopyKt.voiceCallStatusText(voiceCallState);
        } else if (z) {
            composer.startReplaceGroup(750712616);
            strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_status_muted, composer, 0);
            composer.endReplaceGroup();
        } else if (voiceCallTurn == VoiceCallTurn.Speaking) {
            composer.startReplaceGroup(750715371);
            strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_status_speaking, composer, 0);
            composer.endReplaceGroup();
        } else if (z2) {
            composer.startReplaceGroup(750718698);
            strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_status_working, composer, 0);
            composer.endReplaceGroup();
        } else if (voiceCallTurn == VoiceCallTurn.Thinking) {
            composer.startReplaceGroup(750721515);
            strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_status_thinking, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(750723532);
            strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_status_listening, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Color, Color> ballColors(MikaColors mikaColors, boolean z) {
        long bad = z ? mikaColors.getBad() : mikaColors.getAccent();
        return mikaColors.getIsDark() ? TuplesKt.to(Color.m3832boximpl(ColorKt.m3893lerpjxsXWHM(bad, Color.INSTANCE.m3879getWhite0d7_KjU(), 0.45f)), Color.m3832boximpl(ColorKt.m3893lerpjxsXWHM(mikaColors.getBg(), bad, 0.35f))) : TuplesKt.to(Color.m3832boximpl(bad), Color.m3832boximpl(ColorKt.m3893lerpjxsXWHM(mikaColors.getBg(), bad, 0.22f)));
    }

    private static final void CallDialog(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1597079919);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1597079919, i2, -1, "com.wangzan101.mika.voicecall.ui.CallDialog (VoiceCallPage.kt:257)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            AndroidDialog_androidKt.Dialog((Function0) objRememberedValue, new DialogProperties(false, false, null, false, false, 4, null), ComposableLambdaKt.rememberComposableLambda(-236923592, true, new AnonymousClass2(function2), composerStartRestartGroup, 54), composerStartRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.CallDialog$lambda$23(function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $content;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.$content = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(View view, long j, boolean z) {
            Window windowDialogWindow = VoiceCallPageKt.dialogWindow(view);
            if (windowDialogWindow == null) {
                return Unit.INSTANCE;
            }
            windowDialogWindow.clearFlags(2);
            windowDialogWindow.addFlags(Integer.MIN_VALUE);
            windowDialogWindow.setStatusBarColor(ColorKt.m3896toArgb8_81llA(j));
            windowDialogWindow.setNavigationBarColor(ColorKt.m3896toArgb8_81llA(j));
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(windowDialogWindow, windowDialogWindow.getDecorView());
            insetsController.setAppearanceLightStatusBars(!z);
            insetsController.setAppearanceLightNavigationBars(!z);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-236923592, i, -1, "com.wangzan101.mika.voicecall.ui.CallDialog.<anonymous> (VoiceCallPage.kt:267)");
            }
            final boolean isDark = MikaTheme.INSTANCE.getColors(composer, 6).getIsDark();
            final long bg = MikaTheme.INSTANCE.getColors(composer, 6).getBg();
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final View view = (View) objConsume;
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(view) | composer.changed(bg) | composer.changed(isDark);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt.AnonymousClass2.invoke$lambda$2$lambda$1(view, bg, isDark);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            EffectsKt.SideEffect((Function0) objRememberedValue, composer, 0);
            this.$content.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window dialogWindow(View view) {
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof DialogWindowProvider) {
                return ((DialogWindowProvider) parent).getWindow();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: CallPage-ww6aTOc, reason: not valid java name */
    public static final void m9460CallPageww6aTOc(final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, final String str, final long j, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composer2;
        String str2;
        String str3;
        int i3;
        Composer composer3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-805395614);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192;
        }
        int i4 = i2;
        if ((i4 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-805395614, i4, -1, "com.wangzan101.mika.voicecall.ui.CallPage (VoiceCallPage.kt:307)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), colors.getBg(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m714height3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), MikaSize.INSTANCE.m9245getTopBarD9Ej5fM()), MikaSpace.INSTANCE.m9252getS8D9Ej5fM(), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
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
            Modifier modifierTestTag = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM()), RoundedCornerShapeKt.getCircleShape()), false, StringResources_androidKt.stringResource(R.string.voicecall_collapse, composerStartRestartGroup, 0), null, function0, 5, null), "voicecall-collapse");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            ImageVector chevron = MikaIcons.INSTANCE.getChevron();
            String strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_collapse, composerStartRestartGroup, 0);
            Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9239getIconD9Ej5fM());
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallPageKt.CallPage_ww6aTOc$lambda$32$lambda$30$lambda$26$lambda$25$lambda$24((GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            IconKt.m1832Iconww6aTOc(chevron, strStringResource, GraphicsLayerModifierKt.graphicsLayer(modifierM728size3ABfNKs, (Function1) objRememberedValue), colors.getInk2(), composerStartRestartGroup, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, MikaSpace.INSTANCE.m9251getS4D9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), Dp.m6302constructorimpl(40)), colors.getFill(), RoundedCornerShapeKt.getCircleShape());
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU);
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
            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            function2.invoke(composerStartRestartGroup, Integer.valueOf((i4 >> 3) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MikaSpace.INSTANCE.m9247getS12D9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor5);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voicecall_title, composerStartRestartGroup, 0), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, 0, 1575936, 57338);
            composerStartRestartGroup.startReplaceGroup(1318191708);
            if (str != null) {
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "voicecall-status");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically2, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor6);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(7)), j, RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                i3 = 6;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(str, (Modifier) null, Color.m3843equalsimpl0(j, colors.getBad()) ? colors.getBad() : colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, (i4 >> 6) & 14, 1575984, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                composer2 = composerStartRestartGroup;
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                i3 = 6;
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
            composer3 = composer2;
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(1)), colors.getHair(), null, 2, null), composer3, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer3, 48);
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str3);
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, str2);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor7);
            } else {
                composer3.useNode();
            }
            Composer composerM3335constructorimpl7 = Updater.m3335constructorimpl(composer3);
            Updater.m3342setimpl(composerM3335constructorimpl7, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                composerM3335constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3335constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            Updater.m3342setimpl(composerM3335constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, composer3, Integer.valueOf(i3 | ((i4 >> 9) & 112)));
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.CallPage_ww6aTOc$lambda$33(function0, function2, str, j, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallPage_ww6aTOc$lambda$32$lambda$30$lambda$26$lambda$25$lambda$24(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(90.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFeed$lambda$35$lambda$34(VoiceCallFeedItem.Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFeed$lambda$37$lambda$36(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0123  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:109:0x0140  */
    /* JADX WARN: Code duplicated, block: B:111:0x0150  */
    /* JADX WARN: Code duplicated, block: B:113:0x0154  */
    /* JADX WARN: Code duplicated, block: B:115:0x0163  */
    /* JADX WARN: Code duplicated, block: B:117:0x0173  */
    /* JADX WARN: Code duplicated, block: B:120:0x0178  */
    /* JADX WARN: Code duplicated, block: B:121:0x017b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0183  */
    /* JADX WARN: Code duplicated, block: B:127:0x019a  */
    /* JADX WARN: Code duplicated, block: B:128:0x019d  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:139:0x0238  */
    /* JADX WARN: Code duplicated, block: B:143:0x0249  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:88:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:98:0x010d  */
    public static final void CallFeed(final List<? extends VoiceCallFeedItem> list, final Long l, final String str, final String str2, final Function0<Unit> function0, Set<String> set, Function1<? super VoiceCallFeedItem.Task, Unit> function1, Function1<? super String, Unit> function2, Pair<String, ? extends Function0<Unit>> pair, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        Function1<? super String, Unit> function3;
        int i7;
        int i8;
        int i9;
        Set<String> setEmptySet;
        Function1<? super VoiceCallFeedItem.Task, Unit> function4;
        Function1<? super String, Unit> function5;
        Pair<String, ? extends Function0<Unit>> pair2;
        LazyListState lazyListStateRememberLazyListState;
        Object objLastOrNull;
        VoiceCallFeedItem.Said said;
        String text;
        boolean zChanged;
        VoiceCallPageKt$CallFeed$3$1 voiceCallPageKt$CallFeed$3$1RememberedValue;
        Composer composer2;
        final Set<String> set2;
        final Function1<? super VoiceCallFeedItem.Task, Unit> function6;
        final Function1<? super String, Unit> function7;
        final Pair<String, ? extends Function0<Unit>> pair3;
        Object objRememberedValue;
        Object objRememberedValue2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1814500778);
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
            i3 |= composerStartRestartGroup.changed(l) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        int i10 = i2 & 32;
        if (i10 == 0) {
            if ((196608 & i) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(set) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                    if ((12582912 & i) == 0) {
                        function3 = function2;
                        if (composerStartRestartGroup.changedInstance(function3)) {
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
                        if (composerStartRestartGroup.changed(pair)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                        if (i10 != 0) {
                            setEmptySet = SetsKt.emptySet();
                        } else {
                            setEmptySet = set;
                        }
                        if (i4 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function4 = (Function1) objRememberedValue2;
                        } else {
                            function4 = function1;
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function5 = (Function1) objRememberedValue;
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            pair2 = null;
                        } else {
                            pair2 = pair;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                        }
                        lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                        objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                        if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                            said = (VoiceCallFeedItem.Said) objLastOrNull;
                        } else {
                            said = null;
                        }
                        if (said != null) {
                            text = said.getText();
                        } else {
                            text = null;
                        }
                        Object[] objArr = {Integer.valueOf(list.size()), text, str, str2};
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                        voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || voiceCallPageKt$CallFeed$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                            composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        set2 = setEmptySet;
                        function6 = function4;
                        function7 = function5;
                        pair3 = pair2;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        set2 = set;
                        pair3 = pair;
                        function7 = function3;
                        composer2 = composerStartRestartGroup;
                        function6 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                function3 = function2;
                i8 = i2 & 256;
                if (i8 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(pair)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i10 != 0) {
                        setEmptySet = SetsKt.emptySet();
                    } else {
                        setEmptySet = set;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        pair2 = null;
                    } else {
                        pair2 = pair;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                    }
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                    if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                        said = (VoiceCallFeedItem.Said) objLastOrNull;
                    } else {
                        said = null;
                    }
                    if (said != null) {
                        text = said.getText();
                    } else {
                        text = null;
                    }
                    Object[] objArr2 = {Integer.valueOf(list.size()), text, str, str2};
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                    voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    } else {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(objArr2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume2, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    set2 = setEmptySet;
                    function6 = function4;
                    function7 = function5;
                    pair3 = pair2;
                } else {
                    if (i10 != 0) {
                        setEmptySet = SetsKt.emptySet();
                    } else {
                        setEmptySet = set;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        pair2 = null;
                    } else {
                        pair2 = pair;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                    }
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                    if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                        said = (VoiceCallFeedItem.Said) objLastOrNull;
                    } else {
                        said = null;
                    }
                    if (said != null) {
                        text = said.getText();
                    } else {
                        text = null;
                    }
                    Object[] objArr3 = {Integer.valueOf(list.size()), text, str, str2};
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                    voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    } else {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(objArr3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume3, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    set2 = setEmptySet;
                    function6 = function4;
                    function7 = function5;
                    pair3 = pair2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            i6 = i2 & 128;
            if (i6 != 0) {
                if ((12582912 & i) == 0) {
                    function3 = function2;
                    if (composerStartRestartGroup.changedInstance(function3)) {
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
                    if (composerStartRestartGroup.changed(pair)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i10 != 0) {
                        setEmptySet = SetsKt.emptySet();
                    } else {
                        setEmptySet = set;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        pair2 = null;
                    } else {
                        pair2 = pair;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                    }
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                    if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                        said = (VoiceCallFeedItem.Said) objLastOrNull;
                    } else {
                        said = null;
                    }
                    if (said != null) {
                        text = said.getText();
                    } else {
                        text = null;
                    }
                    Object[] objArr4 = {Integer.valueOf(list.size()), text, str, str2};
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                    voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    } else {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(objArr4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume4, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    set2 = setEmptySet;
                    function6 = function4;
                    function7 = function5;
                    pair3 = pair2;
                } else {
                    if (i10 != 0) {
                        setEmptySet = SetsKt.emptySet();
                    } else {
                        setEmptySet = set;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        pair2 = null;
                    } else {
                        pair2 = pair;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                    }
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                    if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                        said = (VoiceCallFeedItem.Said) objLastOrNull;
                    } else {
                        said = null;
                    }
                    if (said != null) {
                        text = said.getText();
                    } else {
                        text = null;
                    }
                    Object[] objArr5 = {Integer.valueOf(list.size()), text, str, str2};
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                    voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    } else {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(objArr5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume5, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    set2 = setEmptySet;
                    function6 = function4;
                    function7 = function5;
                    pair3 = pair2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            function3 = function2;
            i8 = i2 & 256;
            if (i8 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(pair)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i10 != 0) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    setEmptySet = set;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    pair2 = null;
                } else {
                    pair2 = pair;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                    said = (VoiceCallFeedItem.Said) objLastOrNull;
                } else {
                    said = null;
                }
                if (said != null) {
                    text = said.getText();
                } else {
                    text = null;
                }
                Object[] objArr6 = {Integer.valueOf(list.size()), text, str, str2};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                } else {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localContext6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume6, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                set2 = setEmptySet;
                function6 = function4;
                function7 = function5;
                pair3 = pair2;
            } else {
                if (i10 != 0) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    setEmptySet = set;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    pair2 = null;
                } else {
                    pair2 = pair;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                    said = (VoiceCallFeedItem.Said) objLastOrNull;
                } else {
                    said = null;
                }
                if (said != null) {
                    text = said.getText();
                } else {
                    text = null;
                }
                Object[] objArr7 = {Integer.valueOf(list.size()), text, str, str2};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                } else {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localContext7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume7, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                set2 = setEmptySet;
                function6 = function4;
                function7 = function5;
                pair3 = pair2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                if ((12582912 & i) == 0) {
                    function3 = function2;
                    if (composerStartRestartGroup.changedInstance(function3)) {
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
                    if (composerStartRestartGroup.changed(pair)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i10 != 0) {
                        setEmptySet = SetsKt.emptySet();
                    } else {
                        setEmptySet = set;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        pair2 = null;
                    } else {
                        pair2 = pair;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                    }
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                    if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                        said = (VoiceCallFeedItem.Said) objLastOrNull;
                    } else {
                        said = null;
                    }
                    if (said != null) {
                        text = said.getText();
                    } else {
                        text = null;
                    }
                    Object[] objArr8 = {Integer.valueOf(list.size()), text, str, str2};
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                    voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    } else {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(objArr8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<Context> localContext8 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(localContext8);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume8, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    set2 = setEmptySet;
                    function6 = function4;
                    function7 = function5;
                    pair3 = pair2;
                } else {
                    if (i10 != 0) {
                        setEmptySet = SetsKt.emptySet();
                    } else {
                        setEmptySet = set;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        pair2 = null;
                    } else {
                        pair2 = pair;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                    }
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                    if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                        said = (VoiceCallFeedItem.Said) objLastOrNull;
                    } else {
                        said = null;
                    }
                    if (said != null) {
                        text = said.getText();
                    } else {
                        text = null;
                    }
                    Object[] objArr9 = {Integer.valueOf(list.size()), text, str, str2};
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                    voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    } else {
                        voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(objArr9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<Context> localContext9 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume9 = composerStartRestartGroup.consume(localContext9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume9, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    set2 = setEmptySet;
                    function6 = function4;
                    function7 = function5;
                    pair3 = pair2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            function3 = function2;
            i8 = i2 & 256;
            if (i8 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(pair)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i10 != 0) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    setEmptySet = set;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    pair2 = null;
                } else {
                    pair2 = pair;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                    said = (VoiceCallFeedItem.Said) objLastOrNull;
                } else {
                    said = null;
                }
                if (said != null) {
                    text = said.getText();
                } else {
                    text = null;
                }
                Object[] objArr10 = {Integer.valueOf(list.size()), text, str, str2};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                } else {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr10, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext10 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localContext10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume10, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                set2 = setEmptySet;
                function6 = function4;
                function7 = function5;
                pair3 = pair2;
            } else {
                if (i10 != 0) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    setEmptySet = set;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    pair2 = null;
                } else {
                    pair2 = pair;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                    said = (VoiceCallFeedItem.Said) objLastOrNull;
                } else {
                    said = null;
                }
                if (said != null) {
                    text = said.getText();
                } else {
                    text = null;
                }
                Object[] objArr11 = {Integer.valueOf(list.size()), text, str, str2};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                } else {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext11 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(localContext11);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume11, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                set2 = setEmptySet;
                function6 = function4;
                function7 = function5;
                pair3 = pair2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        i6 = i2 & 128;
        if (i6 != 0) {
            if ((12582912 & i) == 0) {
                function3 = function2;
                if (composerStartRestartGroup.changedInstance(function3)) {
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
                if (composerStartRestartGroup.changed(pair)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i10 != 0) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    setEmptySet = set;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    pair2 = null;
                } else {
                    pair2 = pair;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                    said = (VoiceCallFeedItem.Said) objLastOrNull;
                } else {
                    said = null;
                }
                if (said != null) {
                    text = said.getText();
                } else {
                    text = null;
                }
                Object[] objArr12 = {Integer.valueOf(list.size()), text, str, str2};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                } else {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr12, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext12 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(localContext12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume12, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                set2 = setEmptySet;
                function6 = function4;
                function7 = function5;
                pair3 = pair2;
            } else {
                if (i10 != 0) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    setEmptySet = set;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    pair2 = null;
                } else {
                    pair2 = pair;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
                if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                    said = (VoiceCallFeedItem.Said) objLastOrNull;
                } else {
                    said = null;
                }
                if (said != null) {
                    text = said.getText();
                } else {
                    text = null;
                }
                Object[] objArr13 = {Integer.valueOf(list.size()), text, str, str2};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                } else {
                    voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr13, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext13 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume13 = composerStartRestartGroup.consume(localContext13);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume13, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                set2 = setEmptySet;
                function6 = function4;
                function7 = function5;
                pair3 = pair2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        function3 = function2;
        i8 = i2 & 256;
        if (i8 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(pair)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i3 |= i9;
        }
        if ((i3 & 38347923) == 38347922) {
            if (i10 != 0) {
                setEmptySet = SetsKt.emptySet();
            } else {
                setEmptySet = set;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue2;
            } else {
                function4 = function1;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue;
            } else {
                function5 = function3;
            }
            if (i8 != 0) {
                pair2 = null;
            } else {
                pair2 = pair;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
            }
            lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
            if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                said = (VoiceCallFeedItem.Said) objLastOrNull;
            } else {
                said = null;
            }
            if (said != null) {
                text = said.getText();
            } else {
                text = null;
            }
            Object[] objArr14 = {Integer.valueOf(list.size()), text, str, str2};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
            } else {
                voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr14, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Context> localContext14 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(localContext14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume14, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            set2 = setEmptySet;
            function6 = function4;
            function7 = function5;
            pair3 = pair2;
        } else {
            if (i10 != 0) {
                setEmptySet = SetsKt.emptySet();
            } else {
                setEmptySet = set;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.CallFeed$lambda$35$lambda$34((VoiceCallFeedItem.Task) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue2;
            } else {
                function4 = function1;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.CallFeed$lambda$37$lambda$36((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue;
            } else {
                function5 = function3;
            }
            if (i8 != 0) {
                pair2 = null;
            } else {
                pair2 = pair;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1814500778, i3, -1, "com.wangzan101.mika.voicecall.ui.CallFeed (VoiceCallPage.kt:355)");
            }
            lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) list);
            if (objLastOrNull instanceof VoiceCallFeedItem.Said) {
                said = (VoiceCallFeedItem.Said) objLastOrNull;
            } else {
                said = null;
            }
            if (said != null) {
                text = said.getText();
            } else {
                text = null;
            }
            Object[] objArr15 = {Integer.valueOf(list.size()), text, str, str2};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            voiceCallPageKt$CallFeed$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
            } else {
                voiceCallPageKt$CallFeed$3$1RememberedValue = new VoiceCallPageKt$CallFeed$3$1(lazyListStateRememberLazyListState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$CallFeed$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr15, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$CallFeed$3$1RememberedValue, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Context> localContext15 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume15 = composerStartRestartGroup.consume(localContext15);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-711100372, true, new AnonymousClass4(lazyListStateRememberLazyListState, pair2, l, (Context) objConsume15, list, setEmptySet, function4, function5, str, function0, str2), composer2, 54), composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            set2 = setEmptySet;
            function6 = function4;
            function7 = function5;
            pair3 = pair2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.CallFeed$lambda$39(list, l, str, str2, function0, set2, function6, function7, pair3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $endedText;
        final /* synthetic */ String $failedText;
        final /* synthetic */ List<VoiceCallFeedItem> $items;
        final /* synthetic */ Pair<String, Function0<Unit>> $lastCall;
        final /* synthetic */ LazyListState $list;
        final /* synthetic */ Function1<VoiceCallFeedItem.Task, Unit> $onOpenTask;
        final /* synthetic */ Function0<Unit> $onRetry;
        final /* synthetic */ Function1<String, Unit> $onWatch;
        final /* synthetic */ Set<String> $screens;
        final /* synthetic */ Long $startedAt;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(LazyListState lazyListState, Pair<String, ? extends Function0<Unit>> pair, Long l, Context context, List<? extends VoiceCallFeedItem> list, Set<String> set, Function1<? super VoiceCallFeedItem.Task, Unit> function1, Function1<? super String, Unit> function2, String str, Function0<Unit> function0, String str2) {
            this.$list = lazyListState;
            this.$lastCall = pair;
            this.$startedAt = l;
            this.$context = context;
            this.$items = list;
            this.$screens = set;
            this.$onOpenTask = function1;
            this.$onWatch = function2;
            this.$failedText = str;
            this.$onRetry = function0;
            this.$endedText = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v15 ??, still in use, count: 1, list:
              (r6v15 ?? I:java.lang.Object) from 0x0104: INVOKE (r24v0 ?? I:androidx.compose.runtime.Composer), (r6v15 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:857)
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
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v15 ??, still in use, count: 1, list:
              (r6v15 ?? I:java.lang.Object) from 0x0104: INVOKE (r24v0 ?? I:androidx.compose.runtime.Composer), (r6v15 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:857)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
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
        public static final Unit invoke$lambda$5$lambda$4(final Pair pair, final Long l, final List list, final String str, final String str2, final Context context, final float f, final Set set, final Function1 function1, final Function1 function2, final Function0 function0, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            if (pair != null) {
                LazyListScope.item$default(LazyColumn, "last-call", null, ComposableLambdaKt.composableLambdaInstance(-1923302821, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$1$1$1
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
                            ComposerKt.traceEventStart(-1923302821, i, -1, "com.wangzan101.mika.voicecall.ui.CallFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceCallPage.kt:372)");
                        }
                        VoiceCallPageKt.LastCallLink(pair.getFirst(), pair.getSecond(), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            if (l != null) {
                LazyListScope.item$default(LazyColumn, "connected", null, ComposableLambdaKt.composableLambdaInstance(486800146, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$1$1$2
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
                            ComposerKt.traceEventStart(486800146, i, -1, "com.wangzan101.mika.voicecall.ui.CallFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceCallPage.kt:374)");
                        }
                        VoiceCallPageKt.SystemPill(StringResources_androidKt.stringResource(R.string.voicecall_connected_at, new Object[]{DateFormat.getTimeFormat(context).format(l)}, composer, 0), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            final Function1 function3 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceCallPageKt.AnonymousClass4.invoke$lambda$5$lambda$4$lambda$0((VoiceCallFeedItem) obj);
                }
            };
            final VoiceCallPageKt$CallFeed$4$invoke$lambda$5$lambda$4$$inlined$items$default$1 voiceCallPageKt$CallFeed$4$invoke$lambda$5$lambda$4$$inlined$items$default$1 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$invoke$lambda$5$lambda$4$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(VoiceCallFeedItem voiceCallFeedItem) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((VoiceCallFeedItem) obj);
                }
            };
            LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$invoke$lambda$5$lambda$4$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return function3.invoke(list.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$invoke$lambda$5$lambda$4$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return voiceCallPageKt$CallFeed$4$invoke$lambda$5$lambda$4$$inlined$items$default$1.invoke(list.get(i));
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$invoke$lambda$5$lambda$4$$inlined$items$default$4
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
                    ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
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
                        ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    final VoiceCallFeedItem voiceCallFeedItem = (VoiceCallFeedItem) list.get(i);
                    composer.startReplaceGroup(-1781145435);
                    if (voiceCallFeedItem instanceof VoiceCallFeedItem.Said) {
                        composer.startReplaceGroup(-1720022538);
                        VoiceCallPageKt.m9462SaidBubbleziNgDLE((VoiceCallFeedItem.Said) voiceCallFeedItem, f, composer, 0);
                        composer.endReplaceGroup();
                    } else {
                        if (!(voiceCallFeedItem instanceof VoiceCallFeedItem.Task)) {
                            composer.startReplaceGroup(-1720024290);
                            composer.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composer.startReplaceGroup(-1720019968);
                        VoiceCallFeedItem.Task task = (VoiceCallFeedItem.Task) voiceCallFeedItem;
                        boolean z = task.getRunning() && set.contains(task.getTaskId());
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(function1) | composer.changedInstance(voiceCallFeedItem);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            final Function1 function4 = function1;
                            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$1$1$4$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function4.invoke((VoiceCallFeedItem.Task) voiceCallFeedItem);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        Function0 function5 = (Function0) objRememberedValue;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged2 = composer.changed(function2) | composer.changedInstance(voiceCallFeedItem);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function6 = function2;
                            objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$1$1$4$2$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function6.invoke(((VoiceCallFeedItem.Task) voiceCallFeedItem).getTaskId());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        VoiceCallPageKt.TaskCard(task, z, function5, (Function0) objRememberedValue2, composer, 0);
                        composer.endReplaceGroup();
                    }
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if (str != null) {
                LazyListScope.item$default(LazyColumn, "failed", null, ComposableLambdaKt.composableLambdaInstance(-1552663341, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$1$1$5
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
                            ComposerKt.traceEventStart(-1552663341, i, -1, "com.wangzan101.mika.voicecall.ui.CallFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceCallPage.kt:382)");
                        }
                        VoiceCallPageKt.FailedCard(str, function0, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            if (str2 != null) {
                LazyListScope.item$default(LazyColumn, "ended", null, ComposableLambdaKt.composableLambdaInstance(702840468, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$CallFeed$4$1$1$6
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
                            ComposerKt.traceEventStart(702840468, i, -1, "com.wangzan101.mika.voicecall.ui.CallFeed.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceCallPage.kt:383)");
                        }
                        VoiceCallPageKt.SystemPill(str2, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$5$lambda$4$lambda$0(VoiceCallFeedItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Long.valueOf(it.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LastCallLink(final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1417413313);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1417413313, i2, -1, "com.wangzan101.mika.voicecall.ui.LastCallLink (VoiceCallPage.kt:390)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            TextKt.m2375Text4IGK_g(str + " ›", TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getChip()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(4)), "voicecall-last-call"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65528);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.LastCallLink$lambda$41(str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPill(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1310634533);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1310634533, i2, -1, "com.wangzan101.mika.voicecall.ui.SystemPill (VoiceCallPage.kt:403)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            TextKt.m2375Text4IGK_g(str, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), MikaShapes.INSTANCE.getChip()), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(4)), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, i2 & 14, 1572864, 65528);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.SystemPill$lambda$43(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: SaidBubble-ziNgDLE, reason: not valid java name */
    public static final void m9462SaidBubbleziNgDLE(final VoiceCallFeedItem.Said said, final float f, Composer composer, final int i) {
        int i2;
        Composer composer2;
        String text;
        Composer composerStartRestartGroup = composer.startRestartGroup(635740546);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(said) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(635740546, i2, -1, "com.wangzan101.mika.voicecall.ui.SaidBubble (VoiceCallPage.kt:415)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            boolean z = said.getSpeaker() == VoiceCallFeedItem.Speaker.User;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment centerEnd = z ? companion.getCenterEnd() : companion.getCenterStart();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(centerEnd, false);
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
            MikaShapes mikaShapes = MikaShapes.INSTANCE;
            RoundedCornerShape userBubble = z ? mikaShapes.getUserBubble() : mikaShapes.getAnswerBubble();
            Modifier modifierAnimateContentSize$default = AnimationModifierKt.animateContentSize$default(AlphaKt.alpha(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, f, 1, null), said.getPartial() ? PARTIAL_ALPHA : 1.0f), null, null, 3, null);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(2070462997);
                if (said.getPartial()) {
                    text = said.getText() + "…";
                } else {
                    text = said.getText();
                }
                TextKt.m2375Text4IGK_g(text, TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(modifierAnimateContentSize$default, Color.m3841copywmQWz5c$default(colors.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), userBubble), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(10)), "voicecall-said-user"), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1572864, 65528);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(2070804586);
                String text2 = said.getText();
                TextStyle body = MikaType.INSTANCE.getBody();
                RoundedCornerShape roundedCornerShape = userBubble;
                MarkdownTextKt.MarkdownText(text2, body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BorderKt.m249borderxT4_qwU(BackgroundKt.m237backgroundbw27NRU(modifierAnimateContentSize$default, colors.getSurface(), roundedCornerShape), Dp.m6302constructorimpl(1), colors.getHair(), roundedCornerShape), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(10)), "voicecall-said-mika"), said.getPartial(), false, composer2, 0, 16);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.SaidBubble_ziNgDLE$lambda$45(said, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskCard(final VoiceCallFeedItem.Task task, final boolean z, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(986962358);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(task) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(986962358, i2, -1, "com.wangzan101.mika.voicecall.ui.TaskCard (VoiceCallPage.kt:445)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            float f = 14;
            Modifier modifierTestTag = TestTagKt.testTag(AnimationModifierKt.animateContentSize$default(PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BorderKt.m249borderxT4_qwU(BackgroundKt.m237backgroundbw27NRU(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MikaShapes.INSTANCE.getCard()), colors.getSurface(), MikaShapes.INSTANCE.getCard()), Dp.m6302constructorimpl(1), colors.getHair(), MikaShapes.INSTANCE.getCard()), false, StringResources_androidKt.stringResource(R.string.voicecall_task_open, composerStartRestartGroup, 0), Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12)), null, null, 3, null), "voicecall-task");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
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
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            TextKt.m2375Text4IGK_g(task.getTitle(), RowScopeInstance.INSTANCE.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composerStartRestartGroup, 0, 1575984, 55288);
            float f2 = 8;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(phaseText(task.getPhase()), composerStartRestartGroup, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composerStartRestartGroup, 48, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1567968500);
            if (z) {
                Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m237backgroundbw27NRU(ClipKt.clip(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), MikaShapes.INSTANCE.getChip()), Color.m3841copywmQWz5c$default(colors.getAccent(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), MikaShapes.INSTANCE.getChip()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(3)), "voicecall-task-screen");
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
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
                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getScreens(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), colors.getAccent(), composerStartRestartGroup, 438, 0);
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voicecall_task_screen, composerStartRestartGroup, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 48, 1572864, 65528);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            composerStartRestartGroup.endReplaceGroup();
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getChevron(), (String) null, SizeKt.m728size3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), Dp.m6302constructorimpl(f)), colors.getInk3(), composerStartRestartGroup, 438, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TaskSteps(task, composerStartRestartGroup, i2 & 14);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.TaskCard$lambda$50(task, z, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    private static final void TaskSteps(final VoiceCallFeedItem.Task task, Composer composer, final int i) {
        Dp dpM6300boximpl;
        Composer composer2;
        String str;
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-201652719);
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(task) ? 4 : 2) | i : i;
        if ((i4 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-201652719, i4, -1, "com.wangzan101.mika.voicecall.ui.TaskSteps (VoiceCallPage.kt:483)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            List<String> steps = task.getSteps();
            if (steps.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.TaskSteps$lambda$51(task, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ?? r13 = 0;
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            String taskId = task.getTaskId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(taskId);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateMapOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Density density = (Density) objConsume;
            boolean z = steps.size() > 2;
            if (z) {
                IntRange intRangeUntil = RangesKt.until(steps.size() - 2, steps.size());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    arrayList.add((Integer) snapshotStateMap.get(Integer.valueOf(((IntIterator) it).nextInt())));
                }
                ArrayList<Integer> arrayList2 = arrayList;
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Integer) it2.next()) == null) {
                                dpM6300boximpl = null;
                            }
                        }
                    }
                }
                int iIntValue = 0;
                for (Integer num : arrayList2) {
                    iIntValue += num != null ? num.intValue() : 0;
                }
                dpM6300boximpl = Dp.m6300boximpl(density.mo372toDpu2uoSUM(iIntValue));
            } else {
                dpM6300boximpl = null;
            }
            Integer numValueOf = Integer.valueOf(steps.size());
            Integer numValueOf2 = Integer.valueOf(scrollStateRememberScrollState.getMaxValue());
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(scrollStateRememberScrollState);
            VoiceCallPageKt$TaskSteps$2$1 voiceCallPageKt$TaskSteps$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || voiceCallPageKt$TaskSteps$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                voiceCallPageKt$TaskSteps$2$1RememberedValue = new VoiceCallPageKt$TaskSteps$2$1(scrollStateRememberScrollState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$TaskSteps$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) voiceCallPageKt$TaskSteps$2$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(z ? ScrollKt.verticalScroll$default(Modifier.INSTANCE.then(dpM6300boximpl != null ? SizeKt.m714height3ABfNKs(Modifier.INSTANCE, dpM6300boximpl.m6316unboximpl()) : SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, STEPS_WINDOW_FALLBACK, 1, null)), scrollStateRememberScrollState, false, null, false, 14, null) : Modifier.INSTANCE, 0.0f, 1, 0), "voicecall-task-steps");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            int i5 = -1323940314;
            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = -692256719;
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
            composerStartRestartGroup.startReplaceGroup(669364552);
            final int i7 = 0;
            for (Object obj : steps) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str4 = (String) obj;
                ?? r17 = (task.getRunning() && i7 == CollectionsKt.getLastIndex(steps)) ? 1 : r13;
                Modifier.Companion companion = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged3 = composerStartRestartGroup.changed(snapshotStateMap) | composerStartRestartGroup.changed(i7);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VoiceCallPageKt.TaskSteps$lambda$65$lambda$64$lambda$59$lambda$58(snapshotStateMap, i7, (IntSize) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(OnRemeasuredModifierKt.onSizeChanged(companion, (Function1) objRememberedValue2), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i5, str2);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r13);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i6, str3);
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
                Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, r13);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i5, str2);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r13);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM728size3ABfNKs);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str3);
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
                if (r17 != 0) {
                    composerStartRestartGroup.startReplaceGroup(840014930);
                    str = str3;
                    ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), colors.getAccent(), Dp.m6302constructorimpl(2), 0L, 0, composerStartRestartGroup, 390, 24);
                    composerStartRestartGroup.endReplaceGroup();
                    str2 = str2;
                    i2 = -692256719;
                    i3 = -1323940314;
                } else {
                    str = str3;
                    composerStartRestartGroup.startReplaceGroup(840156848);
                    Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), colors.getOkSoft(), RoundedCornerShapeKt.getCircleShape());
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str2);
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    i2 = -692256719;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str);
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
                    Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    i3 = -1323940314;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getCheck(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(11)), colors.getOk(), composerStartRestartGroup, 438, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged4 = composerStartRestartGroup.changed(str4);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = LINE_BREAKS.replace(MarkdownModel.INSTANCE.toPlainText(str4), StringUtils.SPACE);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                String str5 = (String) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                Composer composer3 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(str5, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 0.0f, 14, null), r17 != 0 ? colors.getInk() : colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 48, 1575984, 55288);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                str2 = str2;
                i7 = i8;
                i6 = i2;
                snapshotStateMap = snapshotStateMap;
                r13 = 0;
                str3 = str;
                i5 = i3;
                composerStartRestartGroup = composer3;
            }
            composer2 = composerStartRestartGroup;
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return VoiceCallPageKt.TaskSteps$lambda$66(task, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskSteps$lambda$65$lambda$64$lambda$59$lambda$58(SnapshotStateMap snapshotStateMap, int i, IntSize intSize) {
        snapshotStateMap.put(Integer.valueOf(i), Integer.valueOf(IntSize.m6471getHeightimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FailedCard(final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-792940446);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-792940446, i3, -1, "com.wangzan101.mika.voicecall.ui.FailedCard (VoiceCallPage.kt:524)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            float f = 8;
            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(BackgroundKt.m237backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), colors.getBadSoft(), MikaShapes.INSTANCE.getCard()), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            TextKt.m2375Text4IGK_g(str, RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, i3 & 14, 1572864, 65528);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getButton()), colors.getBad(), null, 2, null), false, null, null, function0, 7, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f)), "voicecall-retry");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voicecall_retry, composerStartRestartGroup, 0), (Modifier) null, Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 384, 1572864, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.FailedCard$lambda$69(str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallDock(final boolean z, final boolean z2, final boolean z3, final float f, final boolean z4, final String str, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function3, Composer composer, final int i) {
        int i2;
        long ink3;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1744849981);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 536870912 : 268435456;
        }
        int i4 = i2;
        if ((306783379 & i4) != 306783378 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1744849981, i4, -1, "com.wangzan101.mika.voicecall.ui.CallDock (VoiceCallPage.kt:556)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(BorderKt.m249borderxT4_qwU(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m684paddingVpY3zN4(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null))), MikaSpace.INSTANCE.m9247getS12D9Ej5fM(), MikaSpace.INSTANCE.m9252getS8D9Ej5fM()), colors.getSurface(), MikaShapes.INSTANCE.getSheet()), Dp.m6302constructorimpl(1), colors.getHair(), MikaShapes.INSTANCE.getSheet()), MikaSpace.INSTANCE.m9247getS12D9Ej5fM());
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
            if (z4) {
                ink3 = colors.getInk2();
            } else {
                ink3 = z2 ? colors.getInk3() : colors.getAccent();
            }
            m9461LevelBars3IgeMak(f, ink3, SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(30)), composerStartRestartGroup, ((i4 >> 9) & 14) | 384, 0);
            composerStartRestartGroup.startReplaceGroup(-122167451);
            if (CallDock$lambda$71(mutableState) && z) {
                i3 = i4;
                TypeLine(function2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, MikaSpace.INSTANCE.m9252getS8D9Ej5fM(), 0.0f, 0.0f, 13, null), composerStartRestartGroup, ((i3 >> 24) & 14) | 48, 0);
            } else {
                i3 = i4;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, MikaSpace.INSTANCE.m9252getS8D9Ej5fM(), 0.0f, 0.0f, 13, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            MikaIcons mikaIcons = MikaIcons.INSTANCE;
            int i5 = (i3 << 9) & 7168;
            int i6 = i3;
            RoundToggle(z2 ? mikaIcons.getMicOff() : mikaIcons.getMic(), StringResources_androidKt.stringResource(z2 ? R.string.voicecall_unmute : R.string.voicecall_mute, composerStartRestartGroup, 0), z2, z, "voicecall-mute", function0, composerStartRestartGroup, ((i3 << 3) & 896) | CpioConstants.C_ISBLK | i5 | ((i3 >> 3) & 458752));
            SpacerKt.Spacer(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSpace.INSTANCE.m9252getS8D9Ej5fM()), composerStartRestartGroup, 6);
            ImageVector keyboard = MikaIcons.INSTANCE.getKeyboard();
            String strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_keyboard, composerStartRestartGroup, 0);
            boolean z5 = CallDock$lambda$71(mutableState) && z;
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt.CallDock$lambda$77$lambda$76$lambda$74$lambda$73(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            RoundToggle(keyboard, strStringResource, z5, z, "voicecall-keyboard", (Function0) objRememberedValue2, composerStartRestartGroup, i5 | 221190);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            float f2 = 48;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), RoundedCornerShapeKt.getCircleShape()), colors.getBad(), null, 2, null), false, StringResources_androidKt.stringResource(R.string.voicecall_hangup, composerStartRestartGroup, 0), null, function3, 5, null), Dp.m6302constructorimpl(20), 0.0f, 2, null), "voicecall-hangup");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getHangUp(), StringResources_androidKt.stringResource(R.string.voicecall_hangup, composerStartRestartGroup, 0), SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22)), Color.INSTANCE.m3879getWhite0d7_KjU(), composer2, 3462, 0);
            TextKt.m2375Text4IGK_g(str, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), "voicecall-clock"), Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer2, ((i6 >> 15) & 14) | 432, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
            SpacerKt.Spacer(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(Dp.m6302constructorimpl(f2) + MikaSpace.INSTANCE.m9252getS8D9Ej5fM())), composer2, 6);
            RoundToggle(MikaIcons.INSTANCE.getSound(), StringResources_androidKt.stringResource(R.string.voicecall_speaker, composer2, 0), z3, true, "voicecall-speaker", function1, composer2, (i6 & 896) | 27654 | ((i6 >> 6) & 458752));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.CallDock$lambda$78(z, z2, z3, f, z4, str, function0, function1, function2, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CallDock$lambda$71(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CallDock$lambda$72(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallDock$lambda$77$lambda$76$lambda$74$lambda$73(MutableState mutableState) {
        CallDock$lambda$72(mutableState, !CallDock$lambda$71(mutableState));
        return Unit.INSTANCE;
    }

    private static final void RoundToggle(final ImageVector imageVector, final String str, final boolean z, final boolean z2, final String str2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1487360010);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1487360010, i3, -1, "com.wangzan101.mika.voicecall.ui.RoundToggle (VoiceCallPage.kt:604)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierTestTag = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(AlphaKt.alpha(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(48)), z2 ? 1.0f : 0.4f), RoundedCornerShapeKt.getCircleShape()), z ? colors.getInk() : colors.getFill(), null, 2, null), z2, str, null, function0, 4, null), str2);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            IconKt.m1832Iconww6aTOc(imageVector, str, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9239getIconD9Ej5fM()), z ? colors.getBg() : colors.getInk(), composerStartRestartGroup, (i3 & 14) | 384 | (i3 & 112), 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.RoundToggle$lambda$80(imageVector, str, z, z2, str2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:106:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x010d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0142  */
    /* JADX WARN: Code duplicated, block: B:50:0x0150  */
    /* JADX WARN: Code duplicated, block: B:53:0x01be  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x0201  */
    /* JADX WARN: Code duplicated, block: B:65:0x0236  */
    /* JADX WARN: Code duplicated, block: B:66:0x028c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0315  */
    /* JADX WARN: Code duplicated, block: B:70:0x0320  */
    /* JADX WARN: Code duplicated, block: B:73:0x0388  */
    /* JADX WARN: Code duplicated, block: B:74:0x038d  */
    /* JADX WARN: Code duplicated, block: B:78:0x03af  */
    /* JADX WARN: Code duplicated, block: B:81:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:83:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:86:0x0419  */
    /* JADX WARN: Code duplicated, block: B:89:0x0425  */
    /* JADX WARN: Code duplicated, block: B:90:0x0429  */
    /* JADX WARN: Code duplicated, block: B:93:0x044e  */
    /* JADX WARN: Code duplicated, block: B:95:0x045c  */
    /* JADX WARN: Code duplicated, block: B:98:0x049c  */
    /* JADX WARN: Code duplicated, block: B:99:0x04a1  */
    private static final void TypeLine(final Function1<? super String, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        Modifier modifier3;
        MikaColors colors;
        Object objRememberedValue;
        MutableState mutableState;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        String str;
        Composer composer2;
        Composer composer3;
        Object objRememberedValue2;
        final MutableState mutableState2;
        final MutableState mutableState3;
        boolean z;
        boolean zIsBlank;
        long jM3877getTransparent0d7_KjU;
        Composer composer4;
        Object objRememberedValue3;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Composer composerM3335constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        long ink3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1686339794);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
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
                    ComposerKt.traceEventStart(-1686339794, i4, -1, "com.wangzan101.mika.voicecall.ui.TypeLine (VoiceCallPage.kt:619)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                float f = 4;
                Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(BackgroundKt.m237backgroundbw27NRU(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), colors.getFill(), MikaShapes.INSTANCE.getComposer()), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR0);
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
                Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(123702996);
                if (TypeLine$lambda$82(mutableState).length() == 0) {
                    str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voicecall_input_hint, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575936, 57338);
                } else {
                    str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    composer2 = composerStartRestartGroup;
                }
                composer2.endReplaceGroup();
                String strTypeLine$lambda$82 = TypeLine$lambda$82(mutableState);
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "voicecall-input");
                TextStyle body = MikaType.INSTANCE.getBody();
                TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                SolidColor solidColor = new SolidColor(colors.getAccent(), null);
                composer3 = composer2;
                composer3.startReplaceGroup(5004770);
                objRememberedValue2 = composer3.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState;
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallPageKt.TypeLine$lambda$90$lambda$86$lambda$85$lambda$84(mutableState2, (String) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                } else {
                    mutableState2 = mutableState;
                }
                composer3.endReplaceGroup();
                mutableState3 = mutableState2;
                z = true;
                BasicTextFieldKt.BasicTextField(strTypeLine$lambda$82, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag, false, false, textStyleM5813copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer3, 805306800, 0, 48600);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                zIsBlank = StringsKt.isBlank(TypeLine$lambda$82(mutableState3));
                boolean z2 = !zIsBlank;
                Modifier modifierClip = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
                if (zIsBlank) {
                    jM3877getTransparent0d7_KjU = Color.INSTANCE.m3877getTransparent0d7_KjU();
                } else {
                    jM3877getTransparent0d7_KjU = colors.getAccent();
                }
                Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(modifierClip, jM3877getTransparent0d7_KjU, null, 2, null);
                composer4 = composer3;
                String strStringResource = StringResources_androidKt.stringResource(R.string.chat_send, composer4, 0);
                composer4.startReplaceGroup(-1633490746);
                if ((i4 & 14) != 4) {
                    z = false;
                }
                objRememberedValue3 = composer4.rememberedValue();
                if (z || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCallPageKt.TypeLine$lambda$90$lambda$88$lambda$87(function1, mutableState3);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue3);
                }
                composer4.endReplaceGroup();
                Modifier modifierTestTag2 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default, z2, strStringResource, null, (Function0) objRememberedValue3, 4, null), "voicecall-send");
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, str);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierTestTag2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor3);
                } else {
                    composer4.useNode();
                }
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer4);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ImageVector up = MikaIcons.INSTANCE.getUp();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.chat_send, composer4, 0);
                Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18));
                if (zIsBlank) {
                    ink3 = colors.getInk3();
                } else {
                    ink3 = colors.getOnAccent();
                }
                IconKt.m1832Iconww6aTOc(up, strStringResource2, modifierM728size3ABfNKs, ink3, composer4, 390, 0);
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
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer4 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.TypeLine$lambda$91(function1, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                ComposerKt.traceEventStart(-1686339794, i4, -1, "com.wangzan101.mika.voicecall.ui.TypeLine (VoiceCallPage.kt:619)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            float f2 = 4;
            Modifier modifierM686paddingqDBjuR1 = PaddingKt.m686paddingqDBjuR0(BackgroundKt.m237backgroundbw27NRU(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), colors.getFill(), MikaShapes.INSTANCE.getComposer()), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f2));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR1);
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
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifierWeight$default2 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(123702996);
            if (TypeLine$lambda$82(mutableState).length() == 0) {
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voicecall_input_hint, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575936, 57338);
            } else {
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            String strTypeLine$lambda$83 = TypeLine$lambda$82(mutableState);
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "voicecall-input");
            TextStyle body2 = MikaType.INSTANCE.getBody();
            TextStyle textStyleM5813copyp1EtxEg2 = body2.m5813copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor2 = new SolidColor(colors.getAccent(), null);
            composer3 = composer2;
            composer3.startReplaceGroup(5004770);
            objRememberedValue2 = composer3.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallPageKt.TypeLine$lambda$90$lambda$86$lambda$85$lambda$84(mutableState2, (String) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState2 = mutableState;
            }
            composer3.endReplaceGroup();
            mutableState3 = mutableState2;
            z = true;
            BasicTextFieldKt.BasicTextField(strTypeLine$lambda$83, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag3, false, false, textStyleM5813copyp1EtxEg2, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor2, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer3, 805306800, 0, 48600);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            zIsBlank = StringsKt.isBlank(TypeLine$lambda$82(mutableState3));
            boolean z3 = !zIsBlank;
            Modifier modifierClip2 = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
            if (zIsBlank) {
                jM3877getTransparent0d7_KjU = colors.getAccent();
            } else {
                jM3877getTransparent0d7_KjU = Color.INSTANCE.m3877getTransparent0d7_KjU();
            }
            Modifier modifierM238backgroundbw27NRU$default2 = BackgroundKt.m238backgroundbw27NRU$default(modifierClip2, jM3877getTransparent0d7_KjU, null, 2, null);
            composer4 = composer3;
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.chat_send, composer4, 0);
            composer4.startReplaceGroup(-1633490746);
            if ((i4 & 14) != 4) {
                z = false;
            }
            objRememberedValue3 = composer4.rememberedValue();
            if (z) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt.TypeLine$lambda$90$lambda$88$lambda$87(function1, mutableState3);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt.TypeLine$lambda$90$lambda$88$lambda$87(function1, mutableState3);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue3);
            }
            composer4.endReplaceGroup();
            Modifier modifierTestTag4 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default2, z3, strStringResource3, null, (Function0) objRememberedValue3, 4, null), "voicecall-send");
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, str);
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer4, modifierTestTag4);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor3);
            } else {
                composer4.useNode();
            }
            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer4);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting()) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            } else {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ImageVector up2 = MikaIcons.INSTANCE.getUp();
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.chat_send, composer4, 0);
            Modifier modifierM728size3ABfNKs2 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18));
            if (zIsBlank) {
                ink3 = colors.getOnAccent();
            } else {
                ink3 = colors.getInk3();
            }
            IconKt.m1832Iconww6aTOc(up2, strStringResource4, modifierM728size3ABfNKs2, ink3, composer4, 390, 0);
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
            modifier2 = modifier3;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1686339794, i4, -1, "com.wangzan101.mika.voicecall.ui.TypeLine (VoiceCallPage.kt:619)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            float f3 = 4;
            Modifier modifierM686paddingqDBjuR2 = PaddingKt.m686paddingqDBjuR0(BackgroundKt.m237backgroundbw27NRU(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), colors.getFill(), MikaShapes.INSTANCE.getComposer()), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(f3));
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR2);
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
            Modifier modifierWeight$default3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default3);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(123702996);
            if (TypeLine$lambda$82(mutableState).length() == 0) {
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voicecall_input_hint, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575936, 57338);
            } else {
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            String strTypeLine$lambda$84 = TypeLine$lambda$82(mutableState);
            Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "voicecall-input");
            TextStyle body3 = MikaType.INSTANCE.getBody();
            TextStyle textStyleM5813copyp1EtxEg3 = body3.m5813copyp1EtxEg((16777183 & 1) != 0 ? body3.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? body3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body3.platformStyle : null, (16777183 & 1048576) != 0 ? body3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body3.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor3 = new SolidColor(colors.getAccent(), null);
            composer3 = composer2;
            composer3.startReplaceGroup(5004770);
            objRememberedValue2 = composer3.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallPageKt.TypeLine$lambda$90$lambda$86$lambda$85$lambda$84(mutableState2, (String) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState2 = mutableState;
            }
            composer3.endReplaceGroup();
            mutableState3 = mutableState2;
            z = true;
            BasicTextFieldKt.BasicTextField(strTypeLine$lambda$84, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag5, false, false, textStyleM5813copyp1EtxEg3, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer3, 805306800, 0, 48600);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            zIsBlank = StringsKt.isBlank(TypeLine$lambda$82(mutableState3));
            boolean z4 = !zIsBlank;
            Modifier modifierClip3 = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
            if (zIsBlank) {
                jM3877getTransparent0d7_KjU = colors.getAccent();
            } else {
                jM3877getTransparent0d7_KjU = Color.INSTANCE.m3877getTransparent0d7_KjU();
            }
            Modifier modifierM238backgroundbw27NRU$default3 = BackgroundKt.m238backgroundbw27NRU$default(modifierClip3, jM3877getTransparent0d7_KjU, null, 2, null);
            composer4 = composer3;
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.chat_send, composer4, 0);
            composer4.startReplaceGroup(-1633490746);
            if ((i4 & 14) != 4) {
                z = false;
            }
            objRememberedValue3 = composer4.rememberedValue();
            if (z) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt.TypeLine$lambda$90$lambda$88$lambda$87(function1, mutableState3);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt.TypeLine$lambda$90$lambda$88$lambda$87(function1, mutableState3);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue3);
            }
            composer4.endReplaceGroup();
            Modifier modifierTestTag6 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default3, z4, strStringResource5, null, (Function0) objRememberedValue3, 4, null), "voicecall-send");
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, str);
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
            CompositionLocalMap currentCompositionLocalMap9 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer4, modifierTestTag6);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor3);
            } else {
                composer4.useNode();
            }
            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer4);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting()) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            } else {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            ImageVector up3 = MikaIcons.INSTANCE.getUp();
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.chat_send, composer4, 0);
            Modifier modifierM728size3ABfNKs3 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18));
            if (zIsBlank) {
                ink3 = colors.getOnAccent();
            } else {
                ink3 = colors.getInk3();
            }
            IconKt.m1832Iconww6aTOc(up3, strStringResource6, modifierM728size3ABfNKs3, ink3, composer4, 390, 0);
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
            modifier2 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.TypeLine$lambda$91(function1, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String TypeLine$lambda$82(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypeLine$lambda$90$lambda$86$lambda$85$lambda$84(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypeLine$lambda$90$lambda$88$lambda$87(Function1 function1, MutableState mutableState) {
        function1.invoke(TypeLine$lambda$82(mutableState));
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 ??, still in use, count: 1, list:
          (r3v6 ?? I:java.lang.Object) from 0x015b: INVOKE (r1v1 ?? I:androidx.compose.runtime.Composer), (r3v6 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:2153)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    /* JADX INFO: renamed from: LevelBars-3IgeMak, reason: not valid java name */
    private static final void m9461LevelBars3IgeMak(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 ??, still in use, count: 1, list:
          (r3v6 ?? I:java.lang.Object) from 0x015b: INVOKE (r1v1 ?? I:androidx.compose.runtime.Composer), (r3v6 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:2153)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r17v0 ??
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

    private static final long LevelBars_3IgeMak$lambda$93(MutableLongState mutableLongState) {
        return mutableLongState.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LevelBars_3IgeMak$lambda$98$lambda$97(float[] fArr, float f, boolean z, long j, MutableLongState mutableLongState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = fArr[0];
        fArr[0] = f2 + ((f - f2) * 0.3f);
        float fLevelBars_3IgeMak$lambda$93 = LevelBars_3IgeMak$lambda$93(mutableLongState) / 1.0E9f;
        float f3 = 3;
        float f4 = Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(f3));
        float f5 = Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(f3));
        float f6 = 28;
        float f7 = 27;
        float fM3670getWidthimpl = (Size.m3670getWidthimpl(Canvas.mo4398getSizeNHjbRc()) - ((f6 * f4) + (f7 * f5))) / 2.0f;
        float f8 = Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(4));
        int i = 0;
        for (int i2 = 28; i < i2; i2 = i2) {
            float f9 = i;
            float fAbs = 1.0f;
            float fAbs2 = 1.0f - (Math.abs(f9 - (f7 / 2.0f)) / (f6 / 1.6f));
            if (!z) {
                fAbs = (Math.abs((float) Math.sin((1.7f * f9) + (9.0f * fLevelBars_3IgeMak$lambda$93))) * 0.55f) + 0.45f;
            }
            float fCoerceIn = RangesKt.coerceIn((fArr[0] * 2.2f * fAbs2 * fAbs * Size.m3667getHeightimpl(Canvas.mo4398getSizeNHjbRc())) + f8, f8, Size.m3667getHeightimpl(Canvas.mo4398getSizeNHjbRc()));
            DrawScope.m4394drawRoundRectuAw5IA$default(Canvas, j, OffsetKt.Offset(fM3670getWidthimpl + (f9 * (f4 + f5)), (Size.m3667getHeightimpl(Canvas.mo4398getSizeNHjbRc()) - fCoerceIn) / 2.0f), androidx.compose.ui.geometry.SizeKt.Size(f4, fCoerceIn), CornerRadiusKt.CornerRadius$default(f4 / 2.0f, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
            i++;
            f4 = f4;
            f8 = f8;
            f7 = f7;
            f6 = f6;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:57:0x0140  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void PillButton(final String str, Modifier modifier, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier.Companion companion;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1818122279);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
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
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1818122279, i3, -1, "com.wangzan101.mika.voicecall.ui.PillButton (VoiceCallPage.kt:686)");
                }
                MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(companion, MikaShapes.INSTANCE.getButton()), colors.getAccent(), null, 2, null), false, null, null, function0, 7, null), Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier modifier3 = companion;
                TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getOnAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, i3 & 14, 1572864, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier4 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallPageKt.PillButton$lambda$101(str, modifier4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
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
        if ((i3 & 147) == 146) {
            if (i5 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1818122279, i3, -1, "com.wangzan101.mika.voicecall.ui.PillButton (VoiceCallPage.kt:686)");
            }
            MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(companion, MikaShapes.INSTANCE.getButton()), colors2.getAccent(), null, 2, null), false, null, null, function0, 7, null), Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            Modifier modifier5 = companion;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors2.getOnAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, i3 & 14, 1572864, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        } else {
            if (i5 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1818122279, i3, -1, "com.wangzan101.mika.voicecall.ui.PillButton (VoiceCallPage.kt:686)");
            }
            MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM684paddingVpY3zN6 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(companion, MikaShapes.INSTANCE.getButton()), colors3.getAccent(), null, 2, null), false, null, null, function0, 7, null), Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            Modifier modifier6 = companion;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors3.getOnAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, i3 & 14, 1572864, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.PillButton$lambda$101(str, modifier7, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void VoiceCallGate(final VoiceCallGateStage stage, final Function0<Unit> onRequestPermission, final Function0<Unit> onOpenSettings, final Function0<Unit> onGoConfigure, final Function0<Unit> onCollapse, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(onRequestPermission, "onRequestPermission");
        Intrinsics.checkNotNullParameter(onOpenSettings, "onOpenSettings");
        Intrinsics.checkNotNullParameter(onGoConfigure, "onGoConfigure");
        Intrinsics.checkNotNullParameter(onCollapse, "onCollapse");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1019578042);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(stage.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onRequestPermission) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenSettings) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onGoConfigure) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCollapse) ? 16384 : 8192;
        }
        if ((i2 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1019578042, i2, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallGate (VoiceCallPage.kt:713)");
            }
            CallDialog(ComposableLambdaKt.rememberComposableLambda(82300499, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt.VoiceCallGate.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(82300499, i3, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallGate.<anonymous> (VoiceCallPage.kt:715)");
                    }
                    final MikaColors colors = MikaTheme.INSTANCE.getColors(composer2, 6);
                    final Pair pairBallColors = VoiceCallPageKt.ballColors(colors, false);
                    Function0<Unit> function0 = onCollapse;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1491611944, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt.VoiceCallGate.1.1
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
                                ComposerKt.traceEventStart(-1491611944, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallGate.<anonymous>.<anonymous> (VoiceCallPage.kt:719)");
                            }
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(VoiceCallShape.Globe, 0.0f, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34)), 110, 0.055f, pairBallColors.getFirst().m3852unboximpl(), pairBallColors.getSecond().m3852unboximpl(), composer3, 28086, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54);
                    long ink3 = colors.getInk3();
                    final VoiceCallGateStage voiceCallGateStage = stage;
                    final Function0<Unit> function1 = onRequestPermission;
                    final Function0<Unit> function2 = onOpenSettings;
                    final Function0<Unit> function3 = onGoConfigure;
                    VoiceCallPageKt.m9460CallPageww6aTOc(function0, composableLambdaRememberComposableLambda, null, ink3, ComposableLambdaKt.rememberComposableLambda(2006621157, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt.VoiceCallGate.1.2

                        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallGate$1$2$WhenMappings */
                        /* JADX INFO: compiled from: VoiceCallPage.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                            static {
                                int[] iArr = new int[VoiceCallGateStage.values().length];
                                try {
                                    iArr[VoiceCallGateStage.NeedPermission.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[VoiceCallGateStage.PermissionDenied.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                try {
                                    iArr[VoiceCallGateStage.NeedCredentials.ordinal()] = 3;
                                } catch (NoSuchFieldError unused3) {
                                }
                                try {
                                    iArr[VoiceCallGateStage.NeedListenSpeak.ordinal()] = 4;
                                } catch (NoSuchFieldError unused4) {
                                }
                                try {
                                    iArr[VoiceCallGateStage.UnsupportedProtocol.ordinal()] = 5;
                                } catch (NoSuchFieldError unused5) {
                                }
                                $EnumSwitchMapping$0 = iArr;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope CallPage, Composer composer3, int i4) {
                            int i5;
                            String strStringResource;
                            String strStringResource2;
                            String strStringResource3;
                            Function0<Unit> function4;
                            Intrinsics.checkNotNullParameter(CallPage, "$this$CallPage");
                            if ((i4 & 6) == 0) {
                                i5 = i4 | (composer3.changed(CallPage) ? 4 : 2);
                            } else {
                                i5 = i4;
                            }
                            if ((i5 & 19) == 18 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2006621157, i5, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallGate.<anonymous>.<anonymous> (VoiceCallPage.kt:723)");
                            }
                            int i6 = WhenMappings.$EnumSwitchMapping$0[voiceCallGateStage.ordinal()];
                            if (i6 == 1) {
                                composer3.startReplaceGroup(1896273013);
                                strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_mic_needed_title, composer3, 0);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.voicecall_mic_needed_body, composer3, 0);
                                strStringResource3 = StringResources_androidKt.stringResource(R.string.voicecall_mic_allow, composer3, 0);
                                function4 = function1;
                                composer3.endReplaceGroup();
                            } else if (i6 == 2) {
                                composer3.startReplaceGroup(1896622104);
                                strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_mic_needed_title, composer3, 0);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.voicecall_mic_denied_body, composer3, 0);
                                strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_permission_open, composer3, 0);
                                function4 = function2;
                                composer3.endReplaceGroup();
                            } else if (i6 == 3) {
                                composer3.startReplaceGroup(1896966886);
                                strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_setup_title, composer3, 0);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.voicecall_setup_body, composer3, 0);
                                strStringResource3 = StringResources_androidKt.stringResource(R.string.voicecall_go_setup, composer3, 0);
                                function4 = function3;
                                composer3.endReplaceGroup();
                            } else if (i6 == 4) {
                                composer3.startReplaceGroup(1897298400);
                                strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_standard_title, composer3, 0);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.voicecall_standard_body, composer3, 0);
                                strStringResource3 = StringResources_androidKt.stringResource(R.string.voicecall_go_setup, composer3, 0);
                                function4 = function3;
                                composer3.endReplaceGroup();
                            } else {
                                if (i6 != 5) {
                                    composer3.startReplaceGroup(-77377962);
                                    composer3.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composer3.startReplaceGroup(1897639648);
                                strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_protocol_title, composer3, 0);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.voicecall_protocol_body, composer3, 0);
                                strStringResource3 = StringResources_androidKt.stringResource(R.string.voicecall_go_setup, composer3, 0);
                                function4 = function3;
                                composer3.endReplaceGroup();
                            }
                            String str = strStringResource;
                            String str2 = strStringResource2;
                            String str3 = strStringResource3;
                            Function0<Unit> function5 = function4;
                            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(CallPage, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null)), Dp.m6302constructorimpl(32), 0.0f, 2, null);
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                            Pair<Color, Color> pair = pairBallColors;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer3, 54);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM685paddingVpY3zN4$default);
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(VoiceCallShape.Globe, 0.0f, AlphaKt.alpha(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(160)), 0.7f), 0, 0.0f, pair.getFirst().m3852unboximpl(), pair.getSecond().m3852unboximpl(), composer3, 438, 24);
                            TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, MikaSpace.INSTANCE.m9250getS24D9Ej5fM(), 0.0f, 0.0f, 13, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer3, 48, 1572864, 65016);
                            TextKt.m2375Text4IGK_g(str2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 48, 1572864, 65016);
                            VoiceCallPageKt.PillButton(str3, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, MikaSpace.INSTANCE.m9249getS20D9Ej5fM(), 0.0f, 0.0f, 13, null), "voicecall-gate-action"), function5, composer3, 48, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 25008);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallPageKt.VoiceCallGate$lambda$102(stage, onRequestPermission, onOpenSettings, onGoConfigure, onCollapse, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int phaseText(DeskTaskPhase deskTaskPhase) {
        switch (WhenMappings.$EnumSwitchMapping$0[deskTaskPhase.ordinal()]) {
            case 1:
            case 2:
                return R.string.voicecall_task_running;
            case 3:
                return R.string.voicecall_see_task_page;
            case 4:
                return R.string.voicecall_task_done;
            case 5:
                return R.string.voicecall_task_failed;
            case 6:
                return R.string.voicecall_task_cancelled;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WatchedScreen(final VoiceCallHolder voiceCallHolder, final List<? extends VoiceCallFeedItem> list, final Set<String> set, Composer composer, final int i) {
        int i2;
        int i3;
        Boolean bool;
        Object next;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1531620104);
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changed(voiceCallHolder) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(set) ? 256 : 128;
        }
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1531620104, i4, -1, "com.wangzan101.mika.voicecall.ui.WatchedScreen (VoiceCallPage.kt:799)");
            }
            String watching = voiceCallHolder.getWatching();
            if (watching == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.WatchedScreen$lambda$103(voiceCallHolder, list, set, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(watching);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (StateFlow) voiceCallHolder.getFrames().invoke(watching);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            StateFlow stateFlow = (StateFlow) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            boolean z = set.contains(watching) && stateFlow != null;
            Boolean boolValueOf = Boolean.valueOf(z);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i5 = i4 & 14;
            boolean zChanged2 = composerStartRestartGroup.changed(z) | composerStartRestartGroup.changedInstance(stateFlow) | (i5 == 4) | composerStartRestartGroup.changed(watching);
            VoiceCallPageKt$WatchedScreen$1$1 voiceCallPageKt$WatchedScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || voiceCallPageKt$WatchedScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                i2 = i5;
                i3 = 0;
                bool = boolValueOf;
                voiceCallPageKt$WatchedScreen$1$1RememberedValue = new VoiceCallPageKt$WatchedScreen$1$1(z, stateFlow, voiceCallHolder, watching, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallPageKt$WatchedScreen$1$1RememberedValue);
            } else {
                bool = boolValueOf;
                i2 = i5;
                i3 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(watching, bool, (Function2) voiceCallPageKt$WatchedScreen$1$1RememberedValue, composerStartRestartGroup, i3);
            if (stateFlow == 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallPageKt.WatchedScreen$lambda$106(voiceCallHolder, list, set, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof VoiceCallFeedItem.Task) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((VoiceCallFeedItem.Task) next).getTaskId(), watching));
            VoiceCallFeedItem.Task task = (VoiceCallFeedItem.Task) next;
            String title = task != null ? task.getTitle() : null;
            if (title == null) {
                title = "";
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(stateFlow);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = CapsulePreviewKt.previewFrames$default(FlowKt.filterNotNull(stateFlow), 0L, VoiceCallPageKt$WatchedScreen$frames$1$1.INSTANCE, 1, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i6 = i3;
            composer2 = composerStartRestartGroup;
            State stateCollectAsState = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, null, null, composerStartRestartGroup, 48, 2);
            Modifier modifierTestTag = TestTagKt.testTag(BorderKt.m249borderxT4_qwU(BackgroundKt.m237backgroundbw27NRU(ClipKt.clip(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MikaSpace.INSTANCE.m9246getPageD9Ej5fM(), MikaSpace.INSTANCE.m9252getS8D9Ej5fM(), MikaSpace.INSTANCE.m9246getPageD9Ej5fM(), 0.0f, 8, null), MikaShapes.INSTANCE.getCard()), colors.getSurface(), MikaShapes.INSTANCE.getCard()), Dp.m6302constructorimpl(1), colors.getHair(), MikaShapes.INSTANCE.getCard()), "voicecall-screen-panel");
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, i6);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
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
            float f = 14;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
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
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getScreens(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), composer2, 438, 0);
            TextKt.m2375Text4IGK_g(title, PaddingKt.m687paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 0, 1575984, 55288);
            Modifier modifierClip = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM()), RoundedCornerShapeKt.getCircleShape());
            String strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_screen_close, composer2, 0);
            composer2.startReplaceGroup(5004770);
            boolean z2 = i2 == 4;
            Object objRememberedValue3 = composer2.rememberedValue();
            if (z2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt.WatchedScreen$lambda$115$lambda$113$lambda$111$lambda$110(voiceCallHolder);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            composer2.endReplaceGroup();
            Modifier modifierTestTag2 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, strStringResource, null, (Function0) objRememberedValue3, 5, null), "voicecall-screen-close");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag2);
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
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), StringResources_androidKt.stringResource(R.string.voicecall_screen_close, composer2, 0), SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), colors.getInk2(), composer2, 390, 0);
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
            float f2 = 8;
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m687paddingqDBjuR0$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), SCREEN_PANEL_HEIGHT), Dp.m6302constructorimpl(f2), 0.0f, Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f2), 2, null), MikaShapes.INSTANCE.getTile()), colors.getFill(), null, 2, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM238backgroundbw27NRU$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            Bitmap bitmapWatchedScreen$lambda$109 = WatchedScreen$lambda$109(stateCollectAsState);
            if (bitmapWatchedScreen$lambda$109 == null) {
                composer2.startReplaceGroup(-1601375151);
                ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), colors.getAccent(), Dp.m6302constructorimpl(2), 0L, 0, composer2, 390, 24);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1601252980);
                ImageKt.m294Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmapWatchedScreen$lambda$109), title, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer2, 24960, 232);
                composer2.endReplaceGroup();
            }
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return VoiceCallPageKt.WatchedScreen$lambda$116(voiceCallHolder, list, set, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WatchedScreen$lambda$115$lambda$113$lambda$111$lambda$110(VoiceCallHolder voiceCallHolder) {
        voiceCallHolder.setWatching(null);
        return Unit.INSTANCE;
    }

    private static final String rememberCallClock(VoiceCallState voiceCallState, Composer composer, int i) {
        composer.startReplaceGroup(893287935);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(893287935, i, -1, "com.wangzan101.mika.voicecall.ui.rememberCallClock (VoiceCallPage.kt:234)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("0:00", null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceGroup();
        Object value = mutableState.getValue();
        VoiceCallState.Active active = voiceCallState instanceof VoiceCallState.Active ? (VoiceCallState.Active) voiceCallState : null;
        Long lValueOf = active != null ? Long.valueOf(active.getStartedAt()) : null;
        composer.startReplaceGroup(-1633490746);
        boolean z = (((i & 14) ^ 6) > 4 && composer.changedInstance(voiceCallState)) || (i & 6) == 4;
        VoiceCallPageKt$rememberCallClock$clock$2$1 voiceCallPageKt$rememberCallClock$clock$2$1RememberedValue = composer.rememberedValue();
        if (z || voiceCallPageKt$rememberCallClock$clock$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            voiceCallPageKt$rememberCallClock$clock$2$1RememberedValue = new VoiceCallPageKt$rememberCallClock$clock$2$1(voiceCallState, mutableState, null);
            composer.updateRememberedValue(voiceCallPageKt$rememberCallClock$clock$2$1RememberedValue);
        }
        composer.endReplaceGroup();
        String strRememberCallClock$lambda$18 = rememberCallClock$lambda$18(SnapshotStateKt.produceState(value, lValueOf, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) voiceCallPageKt$rememberCallClock$clock$2$1RememberedValue, composer, 0));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strRememberCallClock$lambda$18;
    }

    private static final Long rememberStartedAt(VoiceCallState voiceCallState, Composer composer, int i) {
        composer.startReplaceGroup(-2005045584);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2005045584, i, -1, "com.wangzan101.mika.voicecall.ui.rememberStartedAt (VoiceCallPage.kt:249)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceGroup();
        VoiceCallState.Active active = voiceCallState instanceof VoiceCallState.Active ? (VoiceCallState.Active) voiceCallState : null;
        if (active != null) {
            mutableState.setValue(Long.valueOf(active.getStartedAt()));
        }
        Long l = (Long) mutableState.getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCallState VoiceCallPage$lambda$14$lambda$5(State<? extends VoiceCallState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCallTurn VoiceCallPage$lambda$14$lambda$6(State<? extends VoiceCallTurn> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean VoiceCallPage$lambda$14$lambda$7(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final float VoiceCallPage$lambda$14$lambda$8(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float VoiceCallPage$lambda$14$lambda$9(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final boolean VoiceCallPage$lambda$14$lambda$10(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<VoiceCallFeedItem> VoiceCallPage$lambda$14$lambda$11(State<? extends List<? extends VoiceCallFeedItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> VoiceCallPage$lambda$14$lambda$12(State<? extends Set<String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RouteDevice VoiceCallPage$lambda$14$lambda$13(State<? extends RouteDevice> state) {
        return state.getValue();
    }

    private static final String rememberCallClock$lambda$18(State<String> state) {
        return state.getValue();
    }

    private static final Bitmap WatchedScreen$lambda$109(State<Bitmap> state) {
        return state.getValue();
    }
}
