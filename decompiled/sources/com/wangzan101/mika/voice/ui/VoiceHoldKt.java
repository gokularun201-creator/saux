package com.wangzan101.mika.voice.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.RenderEffectKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.ui.BrowserScreenKt;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.chat.ui.ChatTurnKt;
import com.wangzan101.mika.chat.ui.ComposerMode;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.tool.LinkPolicy;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechServiceTarget;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a7\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\u0010 \u001aE\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00160)2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0016\u0018\u00010)H\u0001¢\u0006\u0002\u0010+\u001a\u0017\u0010,\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010%H\u0001¢\u0006\u0002\u0010.\u001a'\u0010/\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010-\u001a\u00020%2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001601H\u0001¢\u0006\u0002\u00102\u001a/\u00103\u001a\u00020\u00162\u0006\u0010-\u001a\u00020%2\u0006\u00104\u001a\u00020#2\u0006\u00105\u001a\u0002062\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\u00107\u001a/\u00108\u001a\u00020\u00162\u0006\u00109\u001a\u00020\u00102\u0006\u0010:\u001a\u0002062\u0006\u00105\u001a\u0002062\u0006\u0010;\u001a\u00020<H\u0001¢\u0006\u0004\b=\u0010>\u001a7\u0010@\u001a\u00020\u00162\u0006\u0010-\u001a\u00020%2\u0006\u00104\u001a\u00020#2\u0006\u0010A\u001a\u00020\u00182\b\u0010B\u001a\u0004\u0018\u00010C2\u0006\u00105\u001a\u000206H\u0001¢\u0006\u0002\u0010D\u001a\u001f\u0010E\u001a\u00020\u00162\u0006\u0010F\u001a\u0002062\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0003¢\u0006\u0002\u0010G\u001aC\u0010H\u001a\u00020\u00162\u0006\u0010I\u001a\u00020J2\u0006\u0010A\u001a\u00020\u00182\u0006\u0010K\u001a\u00020\u00182\b\u0010B\u001a\u0004\u0018\u00010C2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160)H\u0003¢\u0006\u0002\u0010M\u001a\u0015\u0010N\u001a\u00020\u00162\u0006\u0010I\u001a\u00020JH\u0003¢\u0006\u0002\u0010O\u001a\u001f\u0010P\u001a\u00020<2\u0006\u0010I\u001a\u00020J2\u0006\u0010Q\u001a\u00020<H\u0003¢\u0006\u0004\bR\u0010S\u001a\u0015\u0010T\u001a\u00020\u00162\u0006\u0010U\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010V\u001a\u0017\u0010W\u001a\u00020\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\u0010X\u001a\u001f\u0010Y\u001a\u00020\u00162\u0006\u0010Z\u001a\u00020[2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\u0010\\\u001a!\u0010]\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010^\u001a\u0002062\u0006\u00105\u001a\u000206H\u0001¢\u0006\u0002\u0010_\u001a#\u0010`\u001a\u00020\u00162\u0006\u0010-\u001a\u00020%2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u001601H\u0001¢\u0006\u0002\u0010b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0010\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010?\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010d\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010e\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010f\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010g\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010h\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010i\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010j\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010k\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006l²\u0006\n\u00104\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u0010m\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010n\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2 = {"HOLD_MS", "", "MIN_TOTAL_MS", "MAX_MS", "COUNTDOWN_MS", "CancelLift", "Landroidx/compose/ui/unit/Dp;", "F", "SendLift", "voiceAim", "Lcom/wangzan101/mika/voice/ui/VoiceAim;", "finger", "Landroidx/compose/ui/geometry/Offset;", "card", "Landroidx/compose/ui/geometry/Rect;", "upPx", "", "cancelLiftPx", "sendLiftPx", "voiceAim-ULxng0E", "(JLandroidx/compose/ui/geometry/Rect;FFF)Lcom/wangzan101/mika/voice/ui/VoiceAim;", "HeardText", "", "stable", "", "tail", "style", "Landroidx/compose/ui/text/TextStyle;", "maxLines", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "IdleState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "rememberVoiceHold", "Lcom/wangzan101/mika/voice/ui/VoiceHold;", "voice", "Lcom/wangzan101/mika/voice/VoiceSource;", "onText", "Lkotlin/Function1;", "onSend", "(Lcom/wangzan101/mika/voice/VoiceSource;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lcom/wangzan101/mika/voice/ui/VoiceHold;", "voiceState", "vh", "(Lcom/wangzan101/mika/voice/ui/VoiceHold;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/voice/HoldToTalk$State;", "holdToTalk", "onTap", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/wangzan101/mika/voice/ui/VoiceHold;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "VoiceBarCover", "state", "reduceMotion", "", "(Lcom/wangzan101/mika/voice/ui/VoiceHold;Lcom/wangzan101/mika/voice/HoldToTalk$State;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VoiceWave", "level", "flat", "color", "Landroidx/compose/ui/graphics/Color;", "VoiceWave-Bx497Mc", "(FZZJLandroidx/compose/runtime/Composer;I)V", "WAVE_BARS", "VoiceFloat", TerminalActivity.EXTRA_TITLE, "backdrop", "Lcom/wangzan101/mika/ui/components/GlassBackdrop;", "(Lcom/wangzan101/mika/voice/ui/VoiceHold;Lcom/wangzan101/mika/voice/HoldToTalk$State;Ljava/lang/String;Lcom/wangzan101/mika/ui/components/GlassBackdrop;ZLandroidx/compose/runtime/Composer;I)V", "CancelHint", "armed", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ListenCard", "s", "Lcom/wangzan101/mika/voice/HoldToTalk$State$Listening;", "engine", "onPlaced", "(Lcom/wangzan101/mika/voice/HoldToTalk$State$Listening;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/ui/components/GlassBackdrop;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RecDot", "(Lcom/wangzan101/mika/voice/HoldToTalk$State$Listening;Landroidx/compose/runtime/Composer;I)V", "aimTone", ConversationCall.END_IDLE, "aimTone-RPmYEkk", "(Lcom/wangzan101/mika/voice/HoldToTalk$State$Listening;JLandroidx/compose/runtime/Composer;I)J", "VoiceToast", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "VoiceConverting", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VoicePlaceholder", "mode", "Lcom/wangzan101/mika/chat/ui/ComposerMode;", "(Lcom/wangzan101/mika/chat/ui/ComposerMode;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "voiceDim", "on", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "VoiceSheetHost", "onPickSpeech", "(Lcom/wangzan101/mika/voice/ui/VoiceHold;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BarLabel", "HintText", "HeadText", "ChipText", "TimeText", "ListenText", "FootText", "ToastText", "SheetBody", "app_release", "loud", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceHoldKt {
    private static final TextStyle BarLabel;
    private static final long COUNTDOWN_MS = 10000;
    private static final TextStyle ChipText;
    private static final TextStyle FootText;
    private static final long HOLD_MS = 300;
    private static final TextStyle HeadText;
    private static final TextStyle HintText;
    private static final TextStyle ListenText;
    private static final long MAX_MS = 60000;
    private static final long MIN_TOTAL_MS = 500;
    private static final TextStyle SheetBody;
    private static final TextStyle TimeText;
    private static final TextStyle ToastText;
    private static final int WAVE_BARS = 14;
    private static final float CancelLift = Dp.m6302constructorimpl(80);
    private static final float SendLift = Dp.m6302constructorimpl(32);
    private static final MutableStateFlow<HoldToTalk.State> IdleState = StateFlowKt.MutableStateFlow(HoldToTalk.State.Idle.INSTANCE);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CancelHint$lambda$40(boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        CancelHint(z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeardText$lambda$0(String str, String str2, TextStyle textStyle, int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        HeardText(str, str2, textStyle, i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListenCard$lambda$43(HoldToTalk.State.Listening listening, String str, String str2, GlassBackdrop glassBackdrop, Function1 function1, int i, Composer composer, int i2) {
        ListenCard(listening, str, str2, glassBackdrop, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecDot$lambda$46(HoldToTalk.State.Listening listening, int i, Composer composer, int i2) {
        RecDot(listening, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceBarCover$lambda$22(VoiceHold voiceHold, HoldToTalk.State state, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VoiceBarCover(voiceHold, state, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceBarCover$lambda$24(VoiceHold voiceHold, HoldToTalk.State state, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VoiceBarCover(voiceHold, state, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceConverting$lambda$49(Modifier modifier, int i, int i2, Composer composer, int i3) {
        VoiceConverting(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceFloat$lambda$38(VoiceHold voiceHold, HoldToTalk.State state, String str, GlassBackdrop glassBackdrop, boolean z, int i, Composer composer, int i2) {
        VoiceFloat(voiceHold, state, str, glassBackdrop, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePlaceholder$lambda$51(ComposerMode composerMode, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VoicePlaceholder(composerMode, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSheetHost$lambda$55(VoiceHold voiceHold, Function0 function0, int i, Composer composer, int i2) {
        VoiceSheetHost(voiceHold, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSheetHost$lambda$62(VoiceHold voiceHold, Function0 function0, int i, Composer composer, int i2) {
        VoiceSheetHost(voiceHold, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceToast$lambda$47(String str, int i, Composer composer, int i2) {
        VoiceToast(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceWave_Bx497Mc$lambda$28(float f, boolean z, boolean z2, long j, int i, Composer composer, int i2) {
        m9386VoiceWaveBx497Mc(f, z, z2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: voiceAim-ULxng0E, reason: not valid java name */
    public static final VoiceAim m9388voiceAimULxng0E(long j, Rect card, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (card.isEmpty()) {
            return f > f2 ? VoiceAim.Cancel : VoiceAim.Fill;
        }
        if (Offset.m3602getYimpl(j) < card.getTop()) {
            return VoiceAim.Cancel;
        }
        return (Offset.m3602getYimpl(j) > card.getBottom() || f <= f3) ? VoiceAim.Fill : VoiceAim.Send;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x0106  */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void HeardText(final String stable, final String tail, final TextStyle style, final int i, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        Modifier modifier3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(stable, "stable");
        Intrinsics.checkNotNullParameter(tail, "tail");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1730602509);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(stable) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(tail) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(style) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            i5 = i4;
            if ((i5 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1730602509, i5, -1, "com.wangzan101.mika.voice.ui.HeardText (VoiceHold.kt:172)");
                }
                int i7 = ((i5 >> 12) & 14) | 3072;
                BoxWithConstraintsKt.BoxWithConstraints(modifier3, null, false, ComposableLambdaKt.rememberComposableLambda(1485349213, true, new AnonymousClass1(stable, tail, style, i, TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6)), composerStartRestartGroup, 54), composerStartRestartGroup, i7, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceHoldKt.HeardText$lambda$0(stable, tail, style, i, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        modifier2 = modifier;
        i5 = i4;
        if ((i5 & 9363) == 9362) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1730602509, i5, -1, "com.wangzan101.mika.voice.ui.HeardText (VoiceHold.kt:172)");
            }
            int i8 = ((i5 >> 12) & 14) | 3072;
            BoxWithConstraintsKt.BoxWithConstraints(modifier3, null, false, ComposableLambdaKt.rememberComposableLambda(1485349213, true, new AnonymousClass1(stable, tail, style, i, TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6)), composerStartRestartGroup, 54), composerStartRestartGroup, i8, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1730602509, i5, -1, "com.wangzan101.mika.voice.ui.HeardText (VoiceHold.kt:172)");
            }
            int i9 = ((i5 >> 12) & 14) | 3072;
            BoxWithConstraintsKt.BoxWithConstraints(modifier3, null, false, ComposableLambdaKt.rememberComposableLambda(1485349213, true, new AnonymousClass1(stable, tail, style, i, TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6)), composerStartRestartGroup, 54), composerStartRestartGroup, i9, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.HeardText$lambda$0(stable, tail, style, i, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceHoldKt$HeardText$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ int $maxLines;
        final /* synthetic */ TextMeasurer $measurer;
        final /* synthetic */ String $stable;
        final /* synthetic */ TextStyle $style;
        final /* synthetic */ String $tail;

        AnonymousClass1(String str, String str2, TextStyle textStyle, int i, TextMeasurer textMeasurer, MikaColors mikaColors) {
            this.$stable = str;
            this.$tail = str2;
            this.$style = textStyle;
            this.$maxLines = i;
            this.$measurer = textMeasurer;
            this.$c = mikaColors;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$1$lambda$0(TextMeasurer textMeasurer, TextStyle textStyle, int i, int i2, String st, String tl) {
            Intrinsics.checkNotNullParameter(st, "st");
            Intrinsics.checkNotNullParameter(tl, "tl");
            return TextMeasurer.m5763measurexDpz5zY$default(textMeasurer, new AnnotatedString(new StringBuilder().append(st).append(tl).toString(), null, null, 6, null), textStyle, 0, false, 0, null, ConstraintsKt.Constraints$default(0, RangesKt.coerceAtLeast(i, 1), 0, 0, 13, null), null, null, null, false, 1980, null).getLineCount() <= i2;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1485349213, i2, -1, "com.wangzan101.mika.voice.ui.HeardText.<anonymous> (VoiceHold.kt:176)");
            }
            final int iM6255getMaxWidthimpl = Constraints.m6255getMaxWidthimpl(BoxWithConstraints.mo590getConstraintsmsEJaDk());
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$stable) | composer.changed(this.$tail) | composer.changed(iM6255getMaxWidthimpl) | composer.changed(this.$style) | composer.changed(this.$maxLines);
            String str = this.$stable;
            String str2 = this.$tail;
            final TextMeasurer textMeasurer = this.$measurer;
            final TextStyle textStyle = this.$style;
            final int i3 = this.$maxLines;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = VoiceCopy.INSTANCE.fitHeard(str, str2, new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$HeardText$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(VoiceHoldKt.AnonymousClass1.invoke$lambda$1$lambda$0(textMeasurer, textStyle, iM6255getMaxWidthimpl, i3, (String) obj, (String) obj2));
                    }
                });
                composer.updateRememberedValue(objRememberedValue);
            }
            Pair pair = (Pair) objRememberedValue;
            composer.endReplaceGroup();
            String str3 = (String) pair.component1();
            String str4 = (String) pair.component2();
            MikaColors mikaColors = this.$c;
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(new SpanStyle(mikaColors.getInk(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
            try {
                builder.append(str3);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                int iPushStyle2 = builder.pushStyle(new SpanStyle(mikaColors.getInk2(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
                try {
                    builder.append(str4);
                    Unit unit2 = Unit.INSTANCE;
                    builder.pop(iPushStyle2);
                    TextKt.m2376TextIbK3jfQ(builder.toAnnotatedString(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, this.$maxLines, 0, null, null, this.$style, composer, 48, 48, 120828);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } catch (Throwable th) {
                    builder.pop(iPushStyle2);
                    throw th;
                }
            } catch (Throwable th2) {
                builder.pop(iPushStyle);
                throw th2;
            }
        }
    }

    public static final VoiceHold rememberVoiceHold(com.wangzan101.mika.voice.VoiceSource voiceSource, Function1<? super String, Unit> onText, Function1<? super String, Unit> function1, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(onText, "onText");
        composer.startReplaceGroup(131203220);
        Function1<? super String, Unit> function2 = (i2 & 4) != 0 ? null : function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(131203220, i, -1, "com.wangzan101.mika.voice.ui.rememberVoiceHold (VoiceHold.kt:372)");
        }
        composer.startReplaceGroup(5004770);
        int i3 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && composer.changed(voiceSource)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            SpeechEngineSpec speechEngineSpecSpec = voiceSource != null ? voiceSource.spec() : null;
            objRememberedValue = Boolean.valueOf(voiceSource == null || ((speechEngineSpecSpec instanceof SpeechEngineSpec.Unavailable) && ((SpeechEngineSpec.Unavailable) speechEngineSpecSpec).getWhy() == SpeechEngineSpec.Why.Off));
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
        composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, -954367824, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue2 = compositionScopedCoroutineScopeCanceller;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue2).getCoroutineScope();
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = ((i3 > 4 && composer.changed(voiceSource)) || (i & 6) == 4) | composer.changed(zBooleanValue);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (zBooleanValue || voiceSource == null) ? null : new VoiceHold(voiceSource, coroutineScope);
            composer.updateRememberedValue(objRememberedValue3);
        }
        final VoiceHold voiceHold = (VoiceHold) objRememberedValue3;
        composer.endReplaceGroup();
        if (voiceHold == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(localHapticFeedback);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final HapticFeedback hapticFeedback = (HapticFeedback) objConsume2;
        ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance = composer.changedInstance(context);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceHoldKt.rememberVoiceHold$lambda$4$lambda$3(context, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue4, composer, 0);
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance2 = composer.changedInstance(hapticFeedback);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceHoldKt.rememberVoiceHold$lambda$6$lambda$5(hapticFeedback);
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        composer.endReplaceGroup();
        voiceHold.setHaptic$app_release((Function0) objRememberedValue5);
        voiceHold.setCanSend$app_release(function2 != null);
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance3 = composer.changedInstance(context) | composer.changed(voiceHold) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(VoiceHoldKt.rememberVoiceHold$lambda$8$lambda$7(context, voiceHold, managedActivityResultLauncherRememberLauncherForActivityResult));
                }
            };
            composer.updateRememberedValue(objRememberedValue6);
        }
        composer.endReplaceGroup();
        voiceHold.setEnsureMic$app_release((Function0) objRememberedValue6);
        State stateCollectAsState = SnapshotStateKt.collectAsState(voiceHold.getHold().getState(), null, composer, 0, 1);
        HoldToTalk.State stateRememberVoiceHold$lambda$9 = rememberVoiceHold$lambda$9(stateCollectAsState);
        composer.startReplaceGroup(-1224400529);
        boolean zChanged2 = composer.changed(stateCollectAsState) | ((((i & 896) ^ 384) > 256 && composer.changed(function2)) || (i & 384) == 256);
        if ((((i & 112) ^ 48) <= 32 || !composer.changed(onText)) && (i & 48) != 32) {
            z = false;
        }
        boolean zChanged3 = zChanged2 | z | composer.changed(voiceHold);
        Object objRememberedValue7 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue7 = (Function2) new VoiceHoldKt$rememberVoiceHold$3$1(function2, onText, voiceHold, stateCollectAsState, null);
            composer.updateRememberedValue(objRememberedValue7);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(stateRememberVoiceHold$lambda$9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composer, 0);
        boolean z3 = rememberVoiceHold$lambda$9(stateCollectAsState) instanceof HoldToTalk.State.Listening;
        Boolean boolValueOf = Boolean.valueOf(z3);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged4 = composer.changed(z3) | composer.changed(voiceHold);
        Object objRememberedValue8 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue8 = (Function2) new VoiceHoldKt$rememberVoiceHold$4$1(z3, voiceHold, null);
            composer.updateRememberedValue(objRememberedValue8);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composer, 0);
        String toast = voiceHold.getToast();
        composer.startReplaceGroup(5004770);
        boolean zChanged5 = composer.changed(voiceHold);
        Object objRememberedValue9 = composer.rememberedValue();
        if (zChanged5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue9 = (Function2) new VoiceHoldKt$rememberVoiceHold$5$1(voiceHold, null);
            composer.updateRememberedValue(objRememberedValue9);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(toast, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue9, composer, 0);
        composer.startReplaceGroup(5004770);
        boolean zChanged6 = composer.changed(voiceHold);
        Object objRememberedValue10 = composer.rememberedValue();
        if (zChanged6 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceHoldKt.rememberVoiceHold$lambda$15$lambda$14(voiceHold, (LifecycleStartStopEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue10);
        }
        composer.endReplaceGroup();
        LifecycleEffectKt.LifecycleStartEffect(voiceHold, (LifecycleOwner) null, (Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult>) objRememberedValue10, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return voiceHold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberVoiceHold$lambda$4$lambda$3(Context context, boolean z) {
        MicPermission.INSTANCE.record(context, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberVoiceHold$lambda$6$lambda$5(HapticFeedback hapticFeedback) {
        hapticFeedback.mo4570performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m4578getLongPress5zf0vsI());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberVoiceHold$lambda$8$lambda$7(Context context, VoiceHold voiceHold, ManagedActivityResultLauncher managedActivityResultLauncher) {
        if (context.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        Activity activityFindActivity = BrowserScreenKt.findActivity(context);
        if (!MicPermission.INSTANCE.denied(context) || activityFindActivity == null || ActivityCompat.shouldShowRequestPermissionRationale(activityFindActivity, "android.permission.RECORD_AUDIO")) {
            managedActivityResultLauncher.launch("android.permission.RECORD_AUDIO");
        } else {
            voiceHold.setSheet(VoiceSheet.Permission.INSTANCE);
        }
        return false;
    }

    public static final HoldToTalk.State voiceState(VoiceHold voiceHold, Composer composer, int i) {
        MutableStateFlow<HoldToTalk.State> state;
        HoldToTalk hold;
        composer.startReplaceGroup(-1338175405);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1338175405, i, -1, "com.wangzan101.mika.voice.ui.voiceState (VoiceHold.kt:441)");
        }
        if (voiceHold == null || (hold = voiceHold.getHold()) == null || (state = hold.getState()) == null) {
            state = IdleState;
        }
        HoldToTalk.State state2 = (HoldToTalk.State) SnapshotStateKt.collectAsState(state, null, composer, 0, 1).getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return state2;
    }

    public static final Modifier holdToTalk(Modifier modifier, VoiceHold vh, Function0<Unit> onTap, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(onTap, "onTap");
        composer.startReplaceGroup(-1819208075);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1819208075, i, -1, "com.wangzan101.mika.voice.ui.holdToTalk (VoiceHold.kt:448)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Density density = (Density) objConsume;
        float fMo375toPx0680j_4 = density.mo375toPx0680j_4(CancelLift);
        float fMo375toPx0680j_5 = density.mo375toPx0680j_4(SendLift);
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        Object obj = objRememberedValue;
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            Offset[] offsetArr = {Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0())};
            composer.updateRememberedValue(offsetArr);
            obj = offsetArr;
        }
        final Offset[] offsetArr2 = (Offset[]) obj;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance = composer.changedInstance(offsetArr2);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VoiceHoldKt.holdToTalk$lambda$20$lambda$19(offsetArr2, (LayoutCoordinates) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) objRememberedValue2);
        Object[] objArr = {vh, Float.valueOf(fMo375toPx0680j_4), Float.valueOf(fMo375toPx0680j_5)};
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance2 = ((((i & 896) ^ 384) > 256 && composer.changed(onTap)) || (i & 384) == 256) | ((((i & 112) ^ 48) > 32 && composer.changed(vh)) || (i & 48) == 32) | composer.changedInstance(offsetArr2) | composer.changed(fMo375toPx0680j_4) | composer.changed(fMo375toPx0680j_5);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (Function2) new VoiceHoldKt$holdToTalk$2$1(onTap, vh, offsetArr2, fMo375toPx0680j_4, fMo375toPx0680j_5, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierOnGloballyPositioned, objArr, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierPointerInput;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit holdToTalk$lambda$20$lambda$19(Offset[] offsetArr, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        offsetArr[0] = Offset.m3590boximpl(LayoutCoordinatesKt.positionInRoot(it));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0280  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x025c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0277  */
    public static final void VoiceBarCover(final VoiceHold vh, final HoldToTalk.State state, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        HoldToTalk.State.Listening listening;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String strStringResource;
        final Modifier modifier5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-245418091);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(vh) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(state) : composerStartRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-245418091, i3, -1, "com.wangzan101.mika.voice.ui.VoiceBarCover (VoiceHold.kt:515)");
                }
                if (state instanceof HoldToTalk.State.Listening) {
                    listening = (HoldToTalk.State.Listening) state;
                } else {
                    listening = null;
                }
                if (vh.getHolding() || listening == null) {
                    modifier4 = modifier3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VoiceHoldKt.VoiceBarCover$lambda$22(vh, state, z, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (listening.getCancelArmed()) {
                    composerStartRestartGroup.startReplaceGroup(376425538);
                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_release_cancel, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (listening.getSendArmed()) {
                    composerStartRestartGroup.startReplaceGroup(376427744);
                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_release_send, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (listening.getLive()) {
                    composerStartRestartGroup.startReplaceGroup(376429728);
                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_release_fill, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(376431651);
                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_release_convert, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                String str = strStringResource;
                Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.getCircleShape()), m9387aimToneRPmYEkk(listening, colors.getAccent(), composerStartRestartGroup, 0), null, 2, null), "voice-bar");
                Arrangement.Horizontal horizontalM564spacedByD5KLDUw = Arrangement.INSTANCE.m564spacedByD5KLDUw(Dp.m6302constructorimpl(12), Alignment.INSTANCE.getCenterHorizontally());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM564spacedByD5KLDUw, centerVertically, composerStartRestartGroup, 54);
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
                m9386VoiceWaveBx497Mc(listening.getLevel(), listening.getCancelArmed(), z, colors.getOnAccent(), composerStartRestartGroup, i3 & 896);
                modifier5 = modifier3;
                TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getOnAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, BarLabel, composerStartRestartGroup, 0, 1575936, 57338);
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
                modifier5 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceHoldKt.VoiceBarCover$lambda$24(vh, state, z, modifier5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) == 1170) {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-245418091, i3, -1, "com.wangzan101.mika.voice.ui.VoiceBarCover (VoiceHold.kt:515)");
            }
            if (state instanceof HoldToTalk.State.Listening) {
                listening = (HoldToTalk.State.Listening) state;
            } else {
                listening = null;
            }
            if (vh.getHolding()) {
            }
            modifier4 = modifier3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceHoldKt.VoiceBarCover$lambda$22(vh, state, z, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        if (i4 != 0) {
            modifier3 = Modifier.INSTANCE;
        } else {
            modifier3 = modifier2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-245418091, i3, -1, "com.wangzan101.mika.voice.ui.VoiceBarCover (VoiceHold.kt:515)");
        }
        if (state instanceof HoldToTalk.State.Listening) {
            listening = (HoldToTalk.State.Listening) state;
        } else {
            listening = null;
        }
        if (vh.getHolding()) {
        }
        modifier4 = modifier3;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoiceBarCover$lambda$22(vh, state, z, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
            return;
        }
        return;
        scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoiceBarCover$lambda$24(vh, state, z, modifier5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: VoiceWave-Bx497Mc, reason: not valid java name */
    public static final void m9386VoiceWaveBx497Mc(final float f, final boolean z, final boolean z2, final long j, Composer composer, final int i) {
        int i2;
        float fFloatValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(2116413796);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changed(f) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2116413796, i3, -1, "com.wangzan101.mika.voice.ui.VoiceWave (VoiceHold.kt:537)");
            }
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 0.0f : RangesKt.coerceIn(f, 0.0f, 1.0f), z2 ? AnimationSpecKt.snap$default(0, 1, null) : AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, "wave-level", null, composerStartRestartGroup, 3072, 20);
            composerStartRestartGroup.startReplaceGroup(-1940831759);
            if (z2 || z) {
                i2 = 0;
                fFloatValue = 0.0f;
            } else {
                i2 = 0;
                fFloatValue = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("wave", composerStartRestartGroup, 6, 0), 0.0f, 6.2831855f, AnimationSpecKt.m141infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1000, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Restart, 0L, 4, null), "wave-phase", composerStartRestartGroup, InfiniteTransition.$stable | 24624 | (InfiniteRepeatableSpec.$stable << 9), 0).getValue().floatValue();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22));
            float f2 = 3;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i2);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs);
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
            composerStartRestartGroup.startReplaceGroup(1914109578);
            for (int i4 = i2; i4 < 14; i4++) {
                float f3 = i4;
                BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m714height3ABfNKs(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), Dp.m6302constructorimpl(z ? 4.0f : ((((Math.abs((float) Math.sin(1.7f * f3)) * 14.0f) + 8.0f) - 5.0f) * ((VoiceWave_Bx497Mc$lambda$25(stateAnimateFloatAsState) * 0.75f) + 0.25f) * (z2 ? 1.0f : (((float) Math.sin((f3 * 0.9f) + fFloatValue)) * 0.45f) + 0.55f)) + 5.0f)), j, MikaShapes.INSTANCE.getMicro()), composerStartRestartGroup, i2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoiceWave_Bx497Mc$lambda$28(f, z, z2, j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void VoiceFloat(final VoiceHold vh, final HoldToTalk.State state, final String title, final GlassBackdrop glassBackdrop, final boolean z, Composer composer, final int i) {
        int i2;
        int i3;
        int i4;
        EnterTransition enterTransitionPlus;
        Composer composer2;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(title, "title");
        Composer composerStartRestartGroup = composer.startRestartGroup(-701604163);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(vh) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(state) : composerStartRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(title) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(glassBackdrop) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((i2 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-701604163, i2, -1, "com.wangzan101.mika.voice.ui.VoiceFloat (VoiceHold.kt:560)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final int iMo369roundToPx0680j_4 = ((Density) objConsume).mo369roundToPx0680j_4(Dp.m6302constructorimpl(12));
            HoldToTalk.State.Listening listening = state instanceof HoldToTalk.State.Listening ? (HoldToTalk.State.Listening) state : null;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new HoldToTalk.State.Listening[1];
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            HoldToTalk.State.Listening[] listeningArr = (HoldToTalk.State.Listening[]) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (listening != null) {
                listeningArr[0] = listening;
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(iMo369roundToPx0680j_4);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function3() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VoiceHoldKt.VoiceFloat$lambda$33$lambda$32(iMo369roundToPx0680j_4, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierLayout = LayoutModifierKt.layout(modifierFillMaxWidth$default, (Function3) objRememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierLayout);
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
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            final boolean z2 = listening != null && listening.getCancelArmed();
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, vh.getHolding() && listening != null, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(z ? 0 : 200, 0, null, 6, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(z ? 0 : 150, 0, null, 6, null), 0.0f, 2, null), (String) null, ComposableLambdaKt.rememberComposableLambda(789154961, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$VoiceFloat$2$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                    invoke(animatedVisibilityScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer3, int i5) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(789154961, i5, -1, "com.wangzan101.mika.voice.ui.VoiceFloat.<anonymous>.<anonymous>.<anonymous> (VoiceHold.kt:575)");
                    }
                    VoiceHoldKt.CancelHint(z2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(14), 7, null), composer3, 48, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 18);
            boolean z3 = listening != null;
            composerStartRestartGroup.startReplaceGroup(431500381);
            if (z) {
                i4 = 0;
                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.snap$default(0, 1, null), 0.0f, 2, null);
                i3 = 6;
            } else {
                i3 = 6;
                i4 = 0;
                EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, null, 6, null), 0.0f, 2, null);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(200, 0, null, 6, null);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(VoiceHoldKt.VoiceFloat$lambda$37$lambda$36$lambda$35$lambda$34(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(tweenSpecTween$default, (Function1) objRememberedValue3)).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(200, 0, null, 6, null), 0.98f, 0L, 4, null));
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z3, (Modifier) null, enterTransitionPlus, EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(z ? i4 : 150, i4, null, i3, null), 0.0f, 2, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1854944568, true, new VoiceHoldKt$VoiceFloat$2$1$3(listeningArr, title, vh, glassBackdrop), composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 18);
            String toast = vh.getToast();
            composer2.startReplaceGroup(431513426);
            if (toast != null && listening == null) {
                VoiceToast(toast, composer2, 0);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoiceFloat$lambda$38(vh, state, title, glassBackdrop, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult VoiceFloat$lambda$33$lambda$32(final int i, MeasureScope layout, Measurable m, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(m, "m");
        final Placeable placeableMo5178measureBRTryo0 = m.mo5178measureBRTryo0(Constraints.m6246copyZbe2FdA$default(constraints.getValue(), 0, 0, 0, Integer.MAX_VALUE, 3, null));
        return MeasureScope.layout$default(layout, Constraints.m6255getMaxWidthimpl(constraints.getValue()), 0, null, new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceHoldKt.VoiceFloat$lambda$33$lambda$32$lambda$31(placeableMo5178measureBRTryo0, i, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceFloat$lambda$33$lambda$32$lambda$31(Placeable placeable, int i, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, placeable, 0, (-placeable.getHeight()) - i, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int VoiceFloat$lambda$37$lambda$36$lambda$35$lambda$34(int i) {
        return i / 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:51:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x015a  */
    /* JADX WARN: Code duplicated, block: B:55:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0186  */
    /* JADX WARN: Code duplicated, block: B:59:0x0189  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void CancelHint(final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        MikaColors colors;
        long surface;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        long ink2;
        int i4;
        final Modifier modifier4;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1636478968);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1636478968, i3, -1, "com.wangzan101.mika.voice.ui.CancelHint (VoiceHold.kt:593)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                RoundedCornerShape card = MikaShapes.INSTANCE.getCard();
                Modifier modifierFloatShadow = SurfacesKt.floatShadow(modifier3, colors, card);
                if (z) {
                    surface = colors.getBad();
                } else {
                    surface = colors.getSurface();
                }
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(modifierFloatShadow, surface, card), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(7)), "voice-cancel-hint");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                if (z) {
                    ink2 = colors.getOnAccent();
                } else {
                    ink2 = colors.getInk2();
                }
                long j = ink2;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getUp(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(15)), j, composerStartRestartGroup, 438, 0);
                if (z) {
                    i4 = R.string.voice_release_cancel;
                } else {
                    i4 = R.string.voice_slide_send_cancel;
                }
                modifier4 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, HintText, composer2, 0, 1572864, 65530);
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
                modifier4 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceHoldKt.CancelHint$lambda$40(z, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) == 18) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1636478968, i3, -1, "com.wangzan101.mika.voice.ui.CancelHint (VoiceHold.kt:593)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            RoundedCornerShape card2 = MikaShapes.INSTANCE.getCard();
            Modifier modifierFloatShadow2 = SurfacesKt.floatShadow(modifier3, colors, card2);
            if (z) {
                surface = colors.getBad();
            } else {
                surface = colors.getSurface();
            }
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(modifierFloatShadow2, surface, card2), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(7)), "voice-cancel-hint");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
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
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            if (z) {
                ink2 = colors.getOnAccent();
            } else {
                ink2 = colors.getInk2();
            }
            long j2 = ink2;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getUp(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(15)), j2, composerStartRestartGroup, 438, 0);
            if (z) {
                i4 = R.string.voice_release_cancel;
            } else {
                i4 = R.string.voice_slide_send_cancel;
            }
            modifier4 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, HintText, composer2, 0, 1572864, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1636478968, i3, -1, "com.wangzan101.mika.voice.ui.CancelHint (VoiceHold.kt:593)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            RoundedCornerShape card3 = MikaShapes.INSTANCE.getCard();
            Modifier modifierFloatShadow3 = SurfacesKt.floatShadow(modifier3, colors, card3);
            if (z) {
                surface = colors.getBad();
            } else {
                surface = colors.getSurface();
            }
            Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(modifierFloatShadow3, surface, card3), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(7)), "voice-cancel-hint");
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically3, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag3);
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
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            if (z) {
                ink2 = colors.getOnAccent();
            } else {
                ink2 = colors.getInk2();
            }
            long j3 = ink2;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getUp(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(15)), j3, composerStartRestartGroup, 438, 0);
            if (z) {
                i4 = R.string.voice_release_cancel;
            } else {
                i4 = R.string.voice_slide_send_cancel;
            }
            modifier4 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), (Modifier) null, j3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, HintText, composer2, 0, 1572864, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.CancelHint$lambda$40(z, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ListenCard(final HoldToTalk.State.Listening listening, final String str, final String str2, final GlassBackdrop glassBackdrop, final Function1<? super Rect, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1111786895);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(listening) ? 4 : 2) | i;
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
            i2 |= composerStartRestartGroup.changed(glassBackdrop) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i2 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1111786895, i2, -1, "com.wangzan101.mika.voice.ui.ListenCard (VoiceHold.kt:616)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            RoundedCornerShape roundedCornerShapeM966RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9228getBubbleD9Ej5fM());
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "voice-listen");
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (57344 & i2) == 16384;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceHoldKt.ListenCard$lambda$42$lambda$41(function1, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierTestTag, (Function1) objRememberedValue);
            composerStartRestartGroup.startReplaceGroup(-1019638285);
            Modifier.Companion companionM249borderxT4_qwU = (listening.getCancelArmed() || listening.getSendArmed()) ? BorderKt.m249borderxT4_qwU(Modifier.INSTANCE, Dp.m6302constructorimpl((float) 1.5d), m9387aimToneRPmYEkk(listening, colors.getAccent(), composerStartRestartGroup, i2 & 14), roundedCornerShapeM966RoundedCornerShape0680j_4) : Modifier.INSTANCE;
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GlassBar(modifierOnGloballyPositioned.then(companionM249borderxT4_qwU), glassBackdrop, roundedCornerShapeM966RoundedCornerShape0680j_4, ComposableLambdaKt.rememberComposableLambda(680112576, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt.ListenCard.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope GlassBar, Composer composer2, int i3) {
                    int i4;
                    TextStyle textStyleM5813copyp1EtxEg;
                    Composer composer3;
                    String strCountdown;
                    Intrinsics.checkNotNullParameter(GlassBar, "$this$GlassBar");
                    if ((i3 & 6) == 0) {
                        i4 = i3 | (composer2.changed(GlassBar) ? 4 : 2);
                    } else {
                        i4 = i3;
                    }
                    if ((i4 & 19) == 18 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(680112576, i4, -1, "com.wangzan101.mika.voice.ui.ListenCard.<anonymous> (VoiceHold.kt:624)");
                    }
                    float f = 10;
                    float f2 = 8;
                    Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(RowScope.weight$default(GlassBar, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(6));
                    HoldToTalk.State.Listening listening2 = listening;
                    MikaColors mikaColors = colors;
                    String str3 = str;
                    String str4 = str2;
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
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer2, 54);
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
                    VoiceHoldKt.RecDot(listening2, composer2, 0);
                    TextKt.m2375Text4IGK_g(str3, rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, VoiceHoldKt.HeadText, composer2, 0, 1575984, 55288);
                    composer2.startReplaceGroup(1268314072);
                    if (str4.length() > 0) {
                        TextKt.m2375Text4IGK_g(str4, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, mikaColors.getFill(), MikaShapes.INSTANCE.getTile()), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(2)), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, VoiceHoldKt.ChipText, composer2, 0, 1575936, 57336);
                    }
                    composer2.endReplaceGroup();
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                    TextKt.m2375Text4IGK_g(ChatCopy.INSTANCE.clock(listening2.getElapsedMs()), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, VoiceHoldKt.TimeText, composer2, 0, 1572864, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String str5 = listening2.getStable() + listening2.getTail();
                    if (listening2.getCancelArmed()) {
                        TextStyle textStyle = VoiceHoldKt.ListenText;
                        textStyleM5813copyp1EtxEg = textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : TextDecoration.INSTANCE.getLineThrough(), (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
                    } else {
                        textStyleM5813copyp1EtxEg = VoiceHoldKt.ListenText;
                    }
                    TextStyle textStyle2 = textStyleM5813copyp1EtxEg;
                    Modifier modifierAlpha = AlphaKt.alpha(SizeKt.m716heightInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(54), 0.0f, 2, null), listening2.getCancelArmed() ? 0.4f : 1.0f);
                    if (str5.length() == 0) {
                        composer2.startReplaceGroup(-1596094398);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(listening2.getLive() ? R.string.voice_say_now : R.string.voice_recording, composer2, 0), modifierAlpha, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 6, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer2, 0, 3120, 55288);
                        composer2.endReplaceGroup();
                        composer3 = composer2;
                    } else {
                        composer3 = composer2;
                        composer3.startReplaceGroup(-1595830030);
                        VoiceHoldKt.HeardText(listening2.getStable(), listening2.getTail(), textStyle2, 6, modifierAlpha, composer2, 3072, 0);
                        composer2.endReplaceGroup();
                    }
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM687paddingqDBjuR0$default);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(listening2.getLive() ? R.string.voice_foot_live : R.string.voice_foot_convert, composer3, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, VoiceHoldKt.FootText, composer2, 0, 1575984, 55288);
                    composer2.startReplaceGroup(-1575899657);
                    if (!listening2.getUnlimited() && (strCountdown = VoiceCopy.INSTANCE.countdown(listening2.getElapsedMs())) != null) {
                        TextKt.m2375Text4IGK_g(strCountdown, (Modifier) null, mikaColors.getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, VoiceHoldKt.FootText, composer2, 0, 1572864, 65530);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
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
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 112) | 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.ListenCard$lambda$43(listening, str, str2, glassBackdrop, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListenCard$lambda$42$lambda$41(Function1 function1, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(LayoutCoordinatesKt.boundsInRoot(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v14 ??, still in use, count: 1, list:
          (r1v14 ?? I:java.lang.Object) from 0x00e6: INVOKE (r12v1 ?? I:androidx.compose.runtime.Composer), (r1v14 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1121)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void RecDot(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v14 ??, still in use, count: 1, list:
          (r1v14 ?? I:java.lang.Object) from 0x00e6: INVOKE (r12v1 ?? I:androidx.compose.runtime.Composer), (r1v14 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1121)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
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
    public static final Unit RecDot$lambda$45$lambda$44(float f, long j, long j2, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        if (f > 0.0f) {
            DrawScope.m4379drawCircleVaOC9Bg$default(drawBehind, j, (Size.m3669getMinDimensionimpl(drawBehind.mo4398getSizeNHjbRc()) / 2) + (drawBehind.mo375toPx0680j_4(Dp.m6302constructorimpl(5)) * f), 0L, 0.0f, null, null, 0, 124, null);
        }
        DrawScope.m4379drawCircleVaOC9Bg$default(drawBehind, j2, 0.0f, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: aimTone-RPmYEkk, reason: not valid java name */
    private static final long m9387aimToneRPmYEkk(HoldToTalk.State.Listening listening, long j, Composer composer, int i) {
        composer.startReplaceGroup(-688413148);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-688413148, i, -1, "com.wangzan101.mika.voice.ui.aimTone (VoiceHold.kt:680)");
        }
        MikaColors colors = MikaTheme.INSTANCE.getColors(composer, 6);
        if (listening.getCancelArmed()) {
            j = colors.getBad();
        } else if (listening.getSendArmed()) {
            j = colors.getOk();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return j;
    }

    private static final void VoiceToast(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-513165606);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-513165606, i2, -1, "com.wangzan101.mika.voice.ui.VoiceToast (VoiceHold.kt:691)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, Color.m3841copywmQWz5c$default(colors.getInk(), 0.88f, 0.0f, 0.0f, 0.0f, 14, null), MikaShapes.INSTANCE.getCard()), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(9)), "voice-toast"), colors.getBg(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, ToastText, composer2, i2 & 14, 1575936, 57336);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoiceToast$lambda$47(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void VoiceConverting(Modifier modifier, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-469509648);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i3 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-469509648, i3, -1, "com.wangzan101.mika.voice.ui.VoiceConverting (VoiceHold.kt:702)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierTestTag = TestTagKt.testTag(modifier3, "voice-converting");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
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
            ChatTurnKt.m7349Spinner9z6LAg8(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), !MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6), colors.getAccentSoft(), colors.getAccent(), composerStartRestartGroup, 6);
            Modifier modifier4 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_converting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575936, 57338);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoiceConverting$lambda$49(modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0182  */
    /* JADX WARN: Code duplicated, block: B:53:0x018b  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void VoicePlaceholder(final ComposerMode mode, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Modifier modifier4;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(1211522763);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mode.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1211522763, i3, -1, "com.wangzan101.mika.voice.ui.VoicePlaceholder (VoiceHold.kt:712)");
                }
                MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                modifier4 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(ChatCopy.INSTANCE.voicePlaceholder(mode), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575984, 55290);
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
                modifier4 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceHoldKt.VoicePlaceholder$lambda$51(mode, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) == 18) {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1211522763, i3, -1, "com.wangzan101.mika.voice.ui.VoicePlaceholder (VoiceHold.kt:712)");
            }
            MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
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
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            modifier4 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(ChatCopy.INSTANCE.voicePlaceholder(mode), (Modifier) null, colors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575984, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
                ComposerKt.traceEventStart(1211522763, i3, -1, "com.wangzan101.mika.voice.ui.VoicePlaceholder (VoiceHold.kt:712)");
            }
            MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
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
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            modifier4 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(ChatCopy.INSTANCE.voicePlaceholder(mode), (Modifier) null, colors3.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 0, 1575984, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoicePlaceholder$lambda$51(mode, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Modifier voiceDim(Modifier modifier, boolean z, boolean z2, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        composer.startReplaceGroup(402751596);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(402751596, i, -1, "com.wangzan101.mika.voice.ui.voiceDim (VoiceHold.kt:721)");
        }
        final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.0f, z2 ? AnimationSpecKt.snap$default(0, 1, null) : AnimationSpecKt.tween$default(250, 0, null, 6, null), 0.0f, "voice-dim", null, composer, 3072, 20);
        if (voiceDim$lambda$52(stateAnimateFloatAsState) == 0.0f) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return modifier;
        }
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(stateAnimateFloatAsState);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceHoldKt.voiceDim$lambda$54$lambda$53(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) objRememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierGraphicsLayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit voiceDim$lambda$54$lambda$53(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(1.0f - (voiceDim$lambda$52(state) * 0.55f));
        if (SurfacesKt.getGlassBlurSupported()) {
            float f = graphicsLayer.mo375toPx0680j_4(Dp.m6302constructorimpl((float) 1.5d)) * voiceDim$lambda$52(state);
            graphicsLayer.setRenderEffect(f >= 0.5f ? RenderEffectKt.m4150BlurEffect3YTHUZs(f, f, TileMode.INSTANCE.m4215getClamp3opZhB0()) : null);
        }
        return Unit.INSTANCE;
    }

    public static final void VoiceSheetHost(final VoiceHold vh, final Function0<Unit> onPickSpeech, Composer composer, final int i) {
        int i2;
        String strStringResource;
        Function0<Unit> function0;
        String str;
        String str2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(onPickSpeech, "onPickSpeech");
        Composer composerStartRestartGroup = composer.startRestartGroup(227363196);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(vh) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onPickSpeech) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(227363196, i2, -1, "com.wangzan101.mika.voice.ui.VoiceSheetHost (VoiceHold.kt:736)");
            }
            VoiceSheet sheet = vh.getSheet();
            if (sheet == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceHoldKt.VoiceSheetHost$lambda$55(vh, onPickSpeech, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            if (sheet instanceof VoiceSheet.Unavailable) {
                composerStartRestartGroup.startReplaceGroup(213921160);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_unavailable_title, composerStartRestartGroup, 0);
                String strUnavailable = VoiceCopy.INSTANCE.unavailable(((VoiceSheet.Unavailable) sheet).getWhy());
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_go_pick, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                str2 = strUnavailable;
                strStringResource = strStringResource2;
                function0 = onPickSpeech;
                str = strStringResource3;
            } else if (sheet instanceof VoiceSheet.ServicePermission) {
                composerStartRestartGroup.startReplaceGroup(214205151);
                final SpeechServiceTarget service = ((VoiceSheet.ServicePermission) sheet).getService();
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.voice_service_permission_title, composerStartRestartGroup, 0);
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.voice_service_permission_body, new Object[]{service.getLabel()}, composerStartRestartGroup, 0);
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.voice_permission_open, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(service) | ((i2 & 14) == 4);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceHoldKt.VoiceSheetHost$lambda$57$lambda$56(context, service, vh);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function0 = (Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
                str2 = strStringResource5;
                strStringResource = strStringResource4;
                str = strStringResource6;
            } else {
                if (!Intrinsics.areEqual(sheet, VoiceSheet.Permission.INSTANCE) && !Intrinsics.areEqual(sheet, VoiceSheet.MicBlocked.INSTANCE)) {
                    composerStartRestartGroup.startReplaceGroup(-547288627);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(215118969);
                boolean zAreEqual = Intrinsics.areEqual(sheet, VoiceSheet.MicBlocked.INSTANCE);
                strStringResource = StringResources_androidKt.stringResource(zAreEqual ? R.string.voice_mic_blocked_title : R.string.voice_permission_title, composerStartRestartGroup, 0);
                String strStringResource7 = StringResources_androidKt.stringResource(zAreEqual ? R.string.voice_mic_blocked_body : R.string.voice_permission_body, composerStartRestartGroup, 0);
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.voice_permission_open, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceHoldKt.VoiceSheetHost$lambda$59$lambda$58(context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                function0 = (Function0) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
                str = strStringResource8;
                str2 = strStringResource7;
            }
            SheetState sheetStateRememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2);
            long surface = colors.getSurface();
            RoundedCornerShape sheetTop = MikaShapes.INSTANCE.getSheetTop();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceHoldKt.VoiceSheetHost$lambda$61$lambda$60(vh);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ModalBottomSheetKt.m1924ModalBottomSheetdYc4hso((Function0) objRememberedValue3, null, sheetStateRememberModalBottomSheetState, 0.0f, sheetTop, surface, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1654197441, true, new AnonymousClass4(colors, strStringResource, str2, vh, str, function0), composerStartRestartGroup, 54), composer2, CpioConstants.C_ISBLK, 384, 4042);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceHoldKt.VoiceSheetHost$lambda$62(vh, onPickSpeech, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSheetHost$lambda$57$lambda$56(Context context, SpeechServiceTarget speechServiceTarget, VoiceHold voiceHold) {
        try {
            context.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.fromParts(MainScreenWatch.KEY_PACKAGE, speechServiceTarget.getPackageName(), null)).addFlags(268435456));
        } catch (RuntimeException unused) {
            voiceHold.setToast(UiTextKt.tr(R.string.voice_service_settings_failed, speechServiceTarget.getLabel()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSheetHost$lambda$59$lambda$58(Context context) {
        context.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.fromParts(MainScreenWatch.KEY_PACKAGE, context.getPackageName(), null)).addFlags(268435456));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSheetHost$lambda$61$lambda$60(VoiceHold voiceHold) {
        voiceHold.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceHoldKt$VoiceSheetHost$4, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $action;
        final /* synthetic */ String $body;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ Function0<Unit> $go;
        final /* synthetic */ String $title;
        final /* synthetic */ VoiceHold $vh;

        AnonymousClass4(MikaColors mikaColors, String str, String str2, VoiceHold voiceHold, String str3, Function0<Unit> function0) {
            this.$c = mikaColors;
            this.$title = str;
            this.$body = str2;
            this.$vh = voiceHold;
            this.$action = str3;
            this.$go = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$1$lambda$0(VoiceHold voiceHold) {
            voiceHold.setSheet(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(VoiceHold voiceHold, Function0 function0) {
            voiceHold.setSheet(null);
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1654197441, i, -1, "com.wangzan101.mika.voice.ui.VoiceSheetHost.<anonymous> (VoiceHold.kt:788)");
            }
            float f = 20;
            float f2 = 18;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2), 2, null), "voice-sheet");
            MikaColors mikaColors = this.$c;
            String str = this.$title;
            String str2 = this.$body;
            final VoiceHold voiceHold = this.$vh;
            String str3 = this.$action;
            final Function0<Unit> function0 = this.$go;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
            TextKt.m2375Text4IGK_g(str, (Modifier) null, mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer, 0, 1572864, 65530);
            TextKt.m2375Text4IGK_g(str2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, VoiceHoldKt.SheetBody, composer, 48, 1572864, 65528);
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
            String strStringResource = StringResources_androidKt.stringResource(R.string.ok_got_it, composer, 0);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(voiceHold);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$VoiceSheetHost$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceHoldKt.AnonymousClass4.invoke$lambda$5$lambda$4$lambda$1$lambda$0(voiceHold);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ButtonKind.Tonal, ButtonSize.Medium, false, composer, 27648, 32);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(voiceHold) | composer.changed(function0);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$VoiceSheetHost$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceHoldKt.AnonymousClass4.invoke$lambda$5$lambda$4$lambda$3$lambda$2(voiceHold, function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(str3, (Function0) objRememberedValue2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), null, ButtonSize.Medium, false, composer, CpioConstants.C_ISBLK, 40);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HoldToTalk.State rememberVoiceHold$lambda$9(State<? extends HoldToTalk.State> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleStopOrDisposeEffectResult rememberVoiceHold$lambda$15$lambda$14(final VoiceHold voiceHold, final LifecycleStartStopEffectScope LifecycleStartEffect) {
        Intrinsics.checkNotNullParameter(LifecycleStartEffect, "$this$LifecycleStartEffect");
        return new LifecycleStopOrDisposeEffectResult() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$rememberVoiceHold$lambda$15$lambda$14$$inlined$onStopOrDispose$1
            @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
            public void runStopOrDisposeEffect() {
                LifecycleStartStopEffectScope lifecycleStartStopEffectScope = LifecycleStartEffect;
                voiceHold.abort();
            }
        };
    }

    private static final float VoiceWave_Bx497Mc$lambda$25(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float voiceDim$lambda$52(State<Float> state) {
        return state.getValue().floatValue();
    }

    static {
        TextStyle value = MikaType.INSTANCE.getValue();
        BarLabel = value.m5813copyp1EtxEg((16777183 & 1) != 0 ? value.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? value.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? value.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? value.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? value.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? value.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? value.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? value.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? value.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? value.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? value.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? value.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? value.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? value.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? value.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? value.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? value.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? value.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? value.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? value.platformStyle : null, (16777183 & 1048576) != 0 ? value.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? value.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? value.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? value.paragraphStyle.getTextMotion() : null);
        HintText = MikaType.INSTANCE.getLabel();
        HeadText = MikaType.INSTANCE.getHint();
        ChipText = MikaType.INSTANCE.getMicro();
        TextStyle hint = MikaType.INSTANCE.getHint();
        TimeText = hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : "tnum", (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null);
        ListenText = MikaType.INSTANCE.getTitle();
        FootText = MikaType.INSTANCE.getHint();
        ToastText = MikaType.INSTANCE.getCaption();
        SheetBody = MikaType.INSTANCE.getBody();
    }
}
