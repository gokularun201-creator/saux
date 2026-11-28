package com.wangzan101.mika.capsule;

import android.content.res.Configuration;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import com.wangzan101.mika.settings.SelfConfigImpl;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.LogoKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CapsuleContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a»\u0001\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001b2\b\b\u0002\u0010%\u001a\u00020\u000b2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001b2\b\b\u0002\u0010'\u001a\u00020\t2\b\b\u0002\u0010(\u001a\u00020)2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001b2\b\b\u0002\u0010+\u001a\u00020#H\u0007¢\u0006\u0002\u0010,\u001aS\u0010-\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010.\u001a\u00020)2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)H\u0003¢\u0006\u0002\u00100\u001a%\u00101\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010.\u001a\u00020)2\u0006\u00102\u001a\u00020)H\u0003¢\u0006\u0002\u00103\u001a\u0015\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u000206H\u0003¢\u0006\u0002\u00107\u001a\u0015\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020:H\u0003¢\u0006\u0002\u0010;\u001a\u0015\u0010<\u001a\u00020\u00172\u0006\u00109\u001a\u00020:H\u0003¢\u0006\u0002\u0010;\u001a\u0015\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010?\u001a%\u0010@\u001a\u00020\u00172\u0006\u00105\u001a\u0002062\u0006\u00102\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003¢\u0006\u0002\u0010A\u001a%\u0010B\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00102\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003¢\u0006\u0002\u0010C\u001a\u0015\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020)H\u0003¢\u0006\u0002\u0010G\u001a\u001c\u0010H\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010I\u001a\u00020E2\u0006\u0010.\u001a\u00020)H\u0002\u001a4\u0010J\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010I\u001a\u00020E2\u0006\u0010.\u001a\u00020)2\u0006\u00109\u001a\u00020:2\u0006\u00102\u001a\u00020)2\u0006\u0010%\u001a\u00020\u000bH\u0002\u001a1\u0010K\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH\u0003¢\u0006\u0002\u0010L\u001a\r\u0010M\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010N\u001a$\u0010O\u001a\u00020\u001f*\u00020\u001f2\u0006\u00109\u001a\u00020:2\u0006\u0010P\u001a\u00020Q2\u0006\u00102\u001a\u00020)H\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R²\u0006\n\u0010S\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"CapsuleShadowRoom", "Landroidx/compose/ui/unit/Dp;", "getCapsuleShadowRoom", "()F", "F", "CapsuleHeight", "BarHeight", "LogoSize", "FADE_MS", "", "FLASH_ALPHA", "", "FLASH_MS", "MORPH_MS", "HOLD_SCALE", "HoldRing", "HOLD_MS", "SPIN_MS", "CapsuleText", "Landroidx/compose/ui/text/TextStyle;", "BarDetail", "CountText", "CapsuleContent", "", "view", "Lcom/wangzan101/mika/capsule/CapsuleView$Shown;", "onTap", "Lkotlin/Function0;", "onStop", "onHandBack", "modifier", "Landroidx/compose/ui/Modifier;", "side", "Lcom/wangzan101/mika/capsule/DockSide;", "tapLabel", "", "onSwapSide", "alpha", "onSendScreen", "flash", "holding", "", "onTalk", "talkLabel", "(Lcom/wangzan101/mika/capsule/CapsuleView$Shown;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/wangzan101/mika/capsule/DockSide;Ljava/lang/String;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function0;IZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;III)V", "Capsule", "end", "a11y", "(Lcom/wangzan101/mika/capsule/CapsuleView$Shown;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/Modifier;FIZLandroidx/compose/runtime/Composer;I)V", "PillRow", "need", "(Lcom/wangzan101/mika/capsule/CapsuleView$Shown;ZZLandroidx/compose/runtime/Composer;I)V", TextFieldImplKt.LeadingId, "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "(Lcom/wangzan101/mika/capsule/CapsuleKind;Landroidx/compose/runtime/Composer;I)V", "LiveDot", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "(Lcom/wangzan101/mika/ui/theme/MikaColors;Landroidx/compose/runtime/Composer;I)V", "BreathingDot", "breathe", "still", "(FLandroidx/compose/runtime/Composer;I)F", "Ring", "(Lcom/wangzan101/mika/capsule/CapsuleKind;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Badge", "(Lcom/wangzan101/mika/capsule/CapsuleView$Shown;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "rememberMorph", "Lcom/wangzan101/mika/capsule/Morph;", "animate", "(ZLandroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/capsule/Morph;", "morphLayout", "m", "morphGlass", "TakeoverBar", "(Lcom/wangzan101/mika/capsule/CapsuleView$Shown;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CapsuleLogo", "(Landroidx/compose/runtime/Composer;I)V", "glass", "shape", "Landroidx/compose/ui/graphics/Shape;", "app_release", "widest"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleContentKt {
    private static final int FADE_MS = 400;
    private static final float FLASH_ALPHA = 0.8f;
    private static final int FLASH_MS = 320;
    private static final int HOLD_MS = 180;
    private static final float HOLD_SCALE = 0.06f;
    private static final int MORPH_MS = 260;
    private static final int SPIN_MS = 1200;
    private static final float CapsuleShadowRoom = Dp.m6302constructorimpl(8);
    private static final float CapsuleHeight = Dp.m6302constructorimpl(40);
    private static final float BarHeight = Dp.m6302constructorimpl(48);
    private static final float LogoSize = Dp.m6302constructorimpl(30);
    private static final float HoldRing = Dp.m6302constructorimpl(3);
    private static final TextStyle CapsuleText = new TextStyle(0, TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(18), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (DefaultConstructorMarker) null);
    private static final TextStyle BarDetail = new TextStyle(0, TextUnitKt.getSp(11.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(15), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null);
    private static final TextStyle CountText = new TextStyle(0, TextUnitKt.getSp(10), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(12), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: CapsuleContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CapsuleKind.values().length];
            try {
                iArr[CapsuleKind.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapsuleKind.Failed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CapsuleKind.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Badge$lambda$43(CapsuleView.Shown shown, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        Badge(shown, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Badge$lambda$44(CapsuleView.Shown shown, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        Badge(shown, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Badge$lambda$46(CapsuleView.Shown shown, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        Badge(shown, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreathingDot$lambda$37(MikaColors mikaColors, int i, Composer composer, int i2) {
        BreathingDot(mikaColors, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Capsule$lambda$22(CapsuleView.Shown shown, boolean z, Function0 function0, String str, Modifier modifier, float f, int i, boolean z2, int i2, Composer composer, int i3) {
        Capsule(shown, z, function0, str, modifier, f, i, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleContent$lambda$9(CapsuleView.Shown shown, Function0 function0, Function0 function1, Function0 function2, Modifier modifier, DockSide dockSide, String str, Function0 function3, float f, Function0 function4, int i, boolean z, Function0 function5, String str2, int i2, int i3, int i4, Composer composer, int i5) {
        CapsuleContent(shown, function0, function1, function2, modifier, dockSide, str, function3, f, function4, i, z, function5, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleLogo$lambda$60(int i, Composer composer, int i2) {
        CapsuleLogo(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Leading$lambda$31(CapsuleKind capsuleKind, int i, Composer composer, int i2) {
        Leading(capsuleKind, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveDot$lambda$33(MikaColors mikaColors, int i, Composer composer, int i2) {
        LiveDot(mikaColors, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillRow$lambda$30(CapsuleView.Shown shown, boolean z, boolean z2, int i, Composer composer, int i2) {
        PillRow(shown, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ring$lambda$38(CapsuleKind capsuleKind, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        Ring(capsuleKind, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ring$lambda$41(CapsuleKind capsuleKind, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        Ring(capsuleKind, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TakeoverBar$lambda$59(CapsuleView.Shown shown, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        TakeoverBar(shown, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final float getCapsuleShadowRoom() {
        return CapsuleShadowRoom;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0132  */
    /* JADX WARN: Code duplicated, block: B:103:0x0138  */
    /* JADX WARN: Code duplicated, block: B:105:0x013e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x0149  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0154  */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:116:0x015d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0162  */
    /* JADX WARN: Code duplicated, block: B:121:0x0168  */
    /* JADX WARN: Code duplicated, block: B:122:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0171  */
    /* JADX WARN: Code duplicated, block: B:126:0x0177  */
    /* JADX WARN: Code duplicated, block: B:127:0x017a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0184  */
    /* JADX WARN: Code duplicated, block: B:132:0x0187  */
    /* JADX WARN: Code duplicated, block: B:134:0x018b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0193  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:158:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:167:0x0216 A[PHI: r0 r2 r3 r6 r7 r8 r9 r11 r12 r16
  0x0216: PHI (r0v38 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r0v8 kotlin.jvm.functions.Function0<kotlin.Unit>), (r0v40 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r2v7 int) = (r2v4 int), (r2v8 int) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r3v18 androidx.compose.ui.Modifier) = (r3v6 androidx.compose.ui.Modifier), (r3v20 androidx.compose.ui.Modifier) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r6v34 int) = (r6v26 int), (r6v35 int) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r7v17 float) = (r7v2 float), (r7v18 float) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r8v17 boolean) = (r8v4 boolean), (r8v18 boolean) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r9v24 com.wangzan101.mika.capsule.DockSide) = (r9v20 com.wangzan101.mika.capsule.DockSide), (r9v25 com.wangzan101.mika.capsule.DockSide) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r11v23 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r11v10 kotlin.jvm.functions.Function0<kotlin.Unit>), (r11v24 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r12v6 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r12v2 kotlin.jvm.functions.Function0<kotlin.Unit>), (r12v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]
  0x0216: PHI (r16v10 java.lang.String) = (r16v6 java.lang.String), (r16v11 java.lang.String) binds: [B:196:0x0260, B:166:0x0204] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x021b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0220  */
    /* JADX WARN: Code duplicated, block: B:172:0x0224  */
    /* JADX WARN: Code duplicated, block: B:173:0x0227  */
    /* JADX WARN: Code duplicated, block: B:176:0x022d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0239  */
    /* JADX WARN: Code duplicated, block: B:179:0x023d  */
    /* JADX WARN: Code duplicated, block: B:180:0x023f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0243  */
    /* JADX WARN: Code duplicated, block: B:183:0x0246  */
    /* JADX WARN: Code duplicated, block: B:185:0x024a  */
    /* JADX WARN: Code duplicated, block: B:186:0x024c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0250  */
    /* JADX WARN: Code duplicated, block: B:189:0x0252  */
    /* JADX WARN: Code duplicated, block: B:191:0x0256  */
    /* JADX WARN: Code duplicated, block: B:192:0x0258  */
    /* JADX WARN: Code duplicated, block: B:194:0x025c  */
    /* JADX WARN: Code duplicated, block: B:195:0x025e  */
    /* JADX WARN: Code duplicated, block: B:197:0x0262  */
    /* JADX WARN: Code duplicated, block: B:200:0x026d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0284  */
    /* JADX WARN: Code duplicated, block: B:204:0x0288  */
    /* JADX WARN: Code duplicated, block: B:207:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:208:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:211:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:212:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:215:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:219:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:220:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:223:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:225:0x0306  */
    /* JADX WARN: Code duplicated, block: B:228:0x0364  */
    /* JADX WARN: Code duplicated, block: B:231:0x0370  */
    /* JADX WARN: Code duplicated, block: B:232:0x0374  */
    /* JADX WARN: Code duplicated, block: B:235:0x0399  */
    /* JADX WARN: Code duplicated, block: B:237:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:240:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:243:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:244:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:248:0x0445  */
    /* JADX WARN: Code duplicated, block: B:252:0x045d  */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x010f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0120  */
    /* JADX WARN: Code duplicated, block: B:96:0x0123  */
    public static final void CapsuleContent(final CapsuleView.Shown view, final Function0<Unit> onTap, final Function0<Unit> onStop, final Function0<Unit> onHandBack, Modifier modifier, DockSide dockSide, String str, Function0<Unit> function0, float f, Function0<Unit> function1, int i, boolean z, Function0<Unit> function2, String str2, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int iOrdinal;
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
        int i20;
        int i21;
        int i22;
        Modifier.Companion companion;
        DockSide dockSide2;
        String expand;
        final Function0<Unit> function3;
        float f2;
        final Function0<Unit> function4;
        int i23;
        boolean z2;
        final Function0<Unit> function5;
        final String str3;
        float fFloatValue;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objRememberedValue;
        Modifier modifierSemantics$default;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Modifier modifier2;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean z8;
        final int i24;
        final DockSide dockSide3;
        final Function0<Unit> function6;
        final String str4;
        final Function0<Unit> function7;
        final boolean z9;
        final float f3;
        final String str5;
        final Function0<Unit> function8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onTap, "onTap");
        Intrinsics.checkNotNullParameter(onStop, "onStop");
        Intrinsics.checkNotNullParameter(onHandBack, "onHandBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(699832783);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(view) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onTap) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onStop) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onHandBack) ? 2048 : 1024;
        }
        int i25 = i4 & 16;
        if (i25 == 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                i5 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (dockSide == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = dockSide.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            if ((1572864 & i2) != 0) {
                i5 |= ((i4 & 64) == 0 || !composerStartRestartGroup.changed(str)) ? 524288 : 1048576;
            }
            i8 = i4 & 128;
            if (i8 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
            i10 = i4 & 256;
            if (i10 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i5 |= i11;
            }
            i12 = i4 & 512;
            if (i12 != 0) {
                i5 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i5 |= i13;
            }
            i14 = i4 & 1024;
            if (i14 != 0) {
                i15 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i3 | i16;
            } else {
                i15 = i3;
            }
            i17 = i4 & 2048;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i3 & 48) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i4 & 4096;
            if (i20 != 0) {
                if ((i3 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i21 = 256;
                    } else {
                        i21 = 128;
                    }
                    i19 |= i21;
                }
                i22 = i4 & 8192;
                if (i22 != 0) {
                    if ((i3 & 3072) == 0) {
                        i19 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
                    }
                    if ((i5 & 306783379) == 306783378 || (i19 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                            }
                            companion = modifier;
                            dockSide2 = dockSide;
                            expand = str;
                            function3 = function0;
                            f2 = f;
                            function4 = function1;
                            i23 = i;
                            z2 = z;
                            function5 = function2;
                        } else {
                            if (i25 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                dockSide2 = DockSide.Right;
                            } else {
                                dockSide2 = dockSide;
                            }
                            if ((i4 & 64) != 0) {
                                expand = CapsuleCopy.INSTANCE.getEXPAND();
                                i5 &= -3670017;
                            } else {
                                expand = str;
                            }
                            if (i8 != 0) {
                                function3 = null;
                            } else {
                                function3 = function0;
                            }
                            if (i10 != 0) {
                                f2 = 1.0f;
                            } else {
                                f2 = f;
                            }
                            if (i12 != 0) {
                                function4 = null;
                            } else {
                                function4 = function1;
                            }
                            if (i14 != 0) {
                                i23 = 0;
                            } else {
                                i23 = i;
                            }
                            if (i17 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if (i20 != 0) {
                                function5 = null;
                            } else {
                                function5 = function2;
                            }
                            if (i22 != 0) {
                                str3 = "";
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                            }
                            composerStartRestartGroup.startReplaceGroup(-1770544554);
                            if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                                fFloatValue = f2;
                            } else {
                                fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-1224400529);
                            float f4 = f2;
                            if ((29360128 & i5) == 8388608) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((1879048192 & i5) == 536870912) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            boolean z10 = z4 | z3;
                            if ((i19 & 896) == 256) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            boolean z11 = z10 | z5;
                            if ((i19 & 7168) == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z7 = z11 | z6;
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z7 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            Function0<Unit> function9 = function4;
                            modifierSemantics$default = SemanticsModifierKt.semantics$default(companion2, false, (Function1) objRememberedValue, 1, null);
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            String str6 = str3;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            modifier2 = companion;
                            Function0<Unit> function10 = function5;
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
                            if (view.getKind() == CapsuleKind.HandedOver) {
                                composerStartRestartGroup.startReplaceGroup(660632526);
                                int i26 = i5 >> 3;
                                TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i26 & 112) | (i26 & 896));
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(660634204);
                                if (dockSide2 == DockSide.Right) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                int i27 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                                int i28 = i19 << 18;
                                Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i27 | (3670016 & i28) | (i28 & 29360128));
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
                            i24 = i23;
                            dockSide3 = dockSide2;
                            function6 = function3;
                            str4 = expand;
                            function7 = function9;
                            z9 = z2;
                            f3 = f4;
                            str5 = str6;
                            function8 = function10;
                        }
                        str3 = str2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-1770544554);
                        if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                            fFloatValue = f2;
                        } else {
                            fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        float f5 = f2;
                        if ((29360128 & i5) == 8388608) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((1879048192 & i5) == 536870912) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z12 = z4 | z3;
                        if ((i19 & 896) == 256) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z12 | z5;
                        if ((i19 & 7168) == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z13 | z6;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z7) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Function0<Unit> function11 = function4;
                        modifierSemantics$default = SemanticsModifierKt.semantics$default(companion3, false, (Function1) objRememberedValue, 1, null);
                        Modifier modifierM683padding3ABfNKs2 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        String str7 = str3;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        modifier2 = companion;
                        Function0<Unit> function12 = function5;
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
                        if (view.getKind() == CapsuleKind.HandedOver) {
                            composerStartRestartGroup.startReplaceGroup(660632526);
                            int i29 = i5 >> 3;
                            TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i29 & 112) | (i29 & 896));
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(660634204);
                            if (dockSide2 == DockSide.Right) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            int i210 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                            int i211 = i19 << 18;
                            Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i210 | (3670016 & i211) | (i211 & 29360128));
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
                        i24 = i23;
                        dockSide3 = dockSide2;
                        function6 = function3;
                        str4 = expand;
                        function7 = function11;
                        z9 = z2;
                        f3 = f5;
                        str5 = str7;
                        function8 = function12;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier2 = modifier;
                        dockSide3 = dockSide;
                        str4 = str;
                        function6 = function0;
                        f3 = f;
                        function7 = function1;
                        i24 = i;
                        z9 = z;
                        function8 = function2;
                        str5 = str2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Modifier modifier3 = modifier2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier3, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i19 |= 3072;
                if ((i5 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    } else {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-1770544554);
                    if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                        fFloatValue = f2;
                    } else {
                        fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    float f6 = f2;
                    if ((29360128 & i5) == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((1879048192 & i5) == 536870912) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z14 = z4 | z3;
                    if ((i19 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z15 = z14 | z5;
                    if ((i19 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z15 | z6;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function0<Unit> function13 = function4;
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(companion4, false, (Function1) objRememberedValue, 1, null);
                    Modifier modifierM683padding3ABfNKs3 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    String str8 = str3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    modifier2 = companion;
                    Function0<Unit> function14 = function5;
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
                    if (view.getKind() == CapsuleKind.HandedOver) {
                        composerStartRestartGroup.startReplaceGroup(660632526);
                        int i212 = i5 >> 3;
                        TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i212 & 112) | (i212 & 896));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(660634204);
                        if (dockSide2 == DockSide.Right) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        int i213 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                        int i214 = i19 << 18;
                        Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i213 | (3670016 & i214) | (i214 & 29360128));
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
                    i24 = i23;
                    dockSide3 = dockSide2;
                    function6 = function3;
                    str4 = expand;
                    function7 = function13;
                    z9 = z2;
                    f3 = f6;
                    str5 = str8;
                    function8 = function14;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    } else {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-1770544554);
                    if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                        fFloatValue = f2;
                    } else {
                        fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    float f7 = f2;
                    if ((29360128 & i5) == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((1879048192 & i5) == 536870912) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z16 = z4 | z3;
                    if ((i19 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z17 = z16 | z5;
                    if ((i19 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z17 | z6;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function0<Unit> function15 = function4;
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(companion5, false, (Function1) objRememberedValue, 1, null);
                    Modifier modifierM683padding3ABfNKs4 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    String str9 = str3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    modifier2 = companion;
                    Function0<Unit> function16 = function5;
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
                    if (view.getKind() == CapsuleKind.HandedOver) {
                        composerStartRestartGroup.startReplaceGroup(660632526);
                        int i215 = i5 >> 3;
                        TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i215 & 112) | (i215 & 896));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(660634204);
                        if (dockSide2 == DockSide.Right) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        int i216 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                        int i217 = i19 << 18;
                        Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i216 | (3670016 & i217) | (i217 & 29360128));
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
                    i24 = i23;
                    dockSide3 = dockSide2;
                    function6 = function3;
                    str4 = expand;
                    function7 = function15;
                    z9 = z2;
                    f3 = f7;
                    str5 = str9;
                    function8 = function16;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier4, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i19 |= 384;
            i22 = i4 & 8192;
            if (i22 != 0) {
                if ((i3 & 3072) == 0) {
                    i19 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    } else {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-1770544554);
                    if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                        fFloatValue = f2;
                    } else {
                        fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    float f8 = f2;
                    if ((29360128 & i5) == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((1879048192 & i5) == 536870912) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z18 = z4 | z3;
                    if ((i19 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z19 = z18 | z5;
                    if ((i19 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z19 | z6;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function0<Unit> function17 = function4;
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(companion6, false, (Function1) objRememberedValue, 1, null);
                    Modifier modifierM683padding3ABfNKs5 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    String str10 = str3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    modifier2 = companion;
                    Function0<Unit> function18 = function5;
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
                    if (view.getKind() == CapsuleKind.HandedOver) {
                        composerStartRestartGroup.startReplaceGroup(660632526);
                        int i218 = i5 >> 3;
                        TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i218 & 112) | (i218 & 896));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(660634204);
                        if (dockSide2 == DockSide.Right) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        int i219 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                        int i2110 = i19 << 18;
                        Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i219 | (3670016 & i2110) | (i2110 & 29360128));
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
                    i24 = i23;
                    dockSide3 = dockSide2;
                    function6 = function3;
                    str4 = expand;
                    function7 = function17;
                    z9 = z2;
                    f3 = f8;
                    str5 = str10;
                    function8 = function18;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    } else {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-1770544554);
                    if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                        fFloatValue = f2;
                    } else {
                        fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    float f9 = f2;
                    if ((29360128 & i5) == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((1879048192 & i5) == 536870912) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z110 = z4 | z3;
                    if ((i19 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z111 = z110 | z5;
                    if ((i19 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z111 | z6;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function0<Unit> function19 = function4;
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(companion7, false, (Function1) objRememberedValue, 1, null);
                    Modifier modifierM683padding3ABfNKs6 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    String str11 = str3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    modifier2 = companion;
                    Function0<Unit> function110 = function5;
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
                    if (view.getKind() == CapsuleKind.HandedOver) {
                        composerStartRestartGroup.startReplaceGroup(660632526);
                        int i2111 = i5 >> 3;
                        TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i2111 & 112) | (i2111 & 896));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(660634204);
                        if (dockSide2 == DockSide.Right) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        int i2112 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                        int i2113 = i19 << 18;
                        Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i2112 | (3670016 & i2113) | (i2113 & 29360128));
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
                    i24 = i23;
                    dockSide3 = dockSide2;
                    function6 = function3;
                    str4 = expand;
                    function7 = function19;
                    z9 = z2;
                    f3 = f9;
                    str5 = str11;
                    function8 = function110;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier5 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier5, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i19 |= 3072;
            if ((i5 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                } else {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                }
                composerStartRestartGroup.startReplaceGroup(-1770544554);
                if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                    fFloatValue = f2;
                } else {
                    fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion8 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                float f10 = f2;
                if ((29360128 & i5) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((1879048192 & i5) == 536870912) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z112 = z4 | z3;
                if ((i19 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z113 = z112 | z5;
                if ((i19 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z113 | z6;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Function0<Unit> function111 = function4;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(companion8, false, (Function1) objRememberedValue, 1, null);
                Modifier modifierM683padding3ABfNKs7 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                String str12 = str3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier2 = companion;
                Function0<Unit> function112 = function5;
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
                if (view.getKind() == CapsuleKind.HandedOver) {
                    composerStartRestartGroup.startReplaceGroup(660632526);
                    int i2114 = i5 >> 3;
                    TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i2114 & 112) | (i2114 & 896));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(660634204);
                    if (dockSide2 == DockSide.Right) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    int i2115 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                    int i2116 = i19 << 18;
                    Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i2115 | (3670016 & i2116) | (i2116 & 29360128));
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
                i24 = i23;
                dockSide3 = dockSide2;
                function6 = function3;
                str4 = expand;
                function7 = function111;
                z9 = z2;
                f3 = f10;
                str5 = str12;
                function8 = function112;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                } else {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                }
                composerStartRestartGroup.startReplaceGroup(-1770544554);
                if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                    fFloatValue = f2;
                } else {
                    fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion9 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                float f11 = f2;
                if ((29360128 & i5) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((1879048192 & i5) == 536870912) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z114 = z4 | z3;
                if ((i19 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z115 = z114 | z5;
                if ((i19 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z115 | z6;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Function0<Unit> function113 = function4;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(companion9, false, (Function1) objRememberedValue, 1, null);
                Modifier modifierM683padding3ABfNKs8 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                String str13 = str3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier2 = companion;
                Function0<Unit> function114 = function5;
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
                if (view.getKind() == CapsuleKind.HandedOver) {
                    composerStartRestartGroup.startReplaceGroup(660632526);
                    int i2117 = i5 >> 3;
                    TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i2117 & 112) | (i2117 & 896));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(660634204);
                    if (dockSide2 == DockSide.Right) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    int i2118 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                    int i2119 = i19 << 18;
                    Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i2118 | (3670016 & i2119) | (i2119 & 29360128));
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
                i24 = i23;
                dockSide3 = dockSide2;
                function6 = function3;
                str4 = expand;
                function7 = function113;
                z9 = z2;
                f3 = f11;
                str5 = str13;
                function8 = function114;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier6 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier6, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= CpioConstants.C_ISBLK;
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (dockSide == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = dockSide.ordinal();
            }
            if (composerStartRestartGroup.changed(iOrdinal)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i5 |= i7;
        }
        if ((1572864 & i2) != 0) {
            i5 |= ((i4 & 64) == 0 || !composerStartRestartGroup.changed(str)) ? 524288 : 1048576;
        }
        i8 = i4 & 128;
        if (i8 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i5 |= i9;
        }
        i10 = i4 & 256;
        if (i10 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (composerStartRestartGroup.changed(f)) {
                i11 = 67108864;
            } else {
                i11 = 33554432;
            }
            i5 |= i11;
        }
        i12 = i4 & 512;
        if (i12 != 0) {
            i5 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i5 |= i13;
        }
        i14 = i4 & 1024;
        if (i14 != 0) {
            i15 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i3 | i16;
        } else {
            i15 = i3;
        }
        i17 = i4 & 2048;
        if (i17 != 0) {
            i15 |= 48;
        } else if ((i3 & 48) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i15 |= i18;
        }
        i19 = i15;
        i20 = i4 & 4096;
        if (i20 != 0) {
            if ((i3 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i21 = 256;
                } else {
                    i21 = 128;
                }
                i19 |= i21;
            }
            i22 = i4 & 8192;
            if (i22 != 0) {
                if ((i3 & 3072) == 0) {
                    i19 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    } else {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-1770544554);
                    if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                        fFloatValue = f2;
                    } else {
                        fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    float f12 = f2;
                    if ((29360128 & i5) == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((1879048192 & i5) == 536870912) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z116 = z4 | z3;
                    if ((i19 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z117 = z116 | z5;
                    if ((i19 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z117 | z6;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function0<Unit> function115 = function4;
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(companion10, false, (Function1) objRememberedValue, 1, null);
                    Modifier modifierM683padding3ABfNKs9 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    String str14 = str3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs9);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    modifier2 = companion;
                    Function0<Unit> function116 = function5;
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
                    if (view.getKind() == CapsuleKind.HandedOver) {
                        composerStartRestartGroup.startReplaceGroup(660632526);
                        int i21110 = i5 >> 3;
                        TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i21110 & 112) | (i21110 & 896));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(660634204);
                        if (dockSide2 == DockSide.Right) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        int i21111 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                        int i21112 = i19 << 18;
                        Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i21111 | (3670016 & i21112) | (i21112 & 29360128));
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
                    i24 = i23;
                    dockSide3 = dockSide2;
                    function6 = function3;
                    str4 = expand;
                    function7 = function115;
                    z9 = z2;
                    f3 = f12;
                    str5 = str14;
                    function8 = function116;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    } else {
                        if (i25 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            dockSide2 = DockSide.Right;
                        } else {
                            dockSide2 = dockSide;
                        }
                        if ((i4 & 64) != 0) {
                            expand = CapsuleCopy.INSTANCE.getEXPAND();
                            i5 &= -3670017;
                        } else {
                            expand = str;
                        }
                        if (i8 != 0) {
                            function3 = null;
                        } else {
                            function3 = function0;
                        }
                        if (i10 != 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = f;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        } else {
                            function4 = function1;
                        }
                        if (i14 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i;
                        }
                        if (i17 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i20 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i22 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-1770544554);
                    if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                        fFloatValue = f2;
                    } else {
                        fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    float f13 = f2;
                    if ((29360128 & i5) == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((1879048192 & i5) == 536870912) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z118 = z4 | z3;
                    if ((i19 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z119 = z118 | z5;
                    if ((i19 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z119 | z6;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function0<Unit> function117 = function4;
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(companion11, false, (Function1) objRememberedValue, 1, null);
                    Modifier modifierM683padding3ABfNKs10 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    String str15 = str3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs10);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    modifier2 = companion;
                    Function0<Unit> function118 = function5;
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
                    if (view.getKind() == CapsuleKind.HandedOver) {
                        composerStartRestartGroup.startReplaceGroup(660632526);
                        int i21113 = i5 >> 3;
                        TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i21113 & 112) | (i21113 & 896));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(660634204);
                        if (dockSide2 == DockSide.Right) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        int i21114 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                        int i21115 = i19 << 18;
                        Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i21114 | (3670016 & i21115) | (i21115 & 29360128));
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
                    i24 = i23;
                    dockSide3 = dockSide2;
                    function6 = function3;
                    str4 = expand;
                    function7 = function117;
                    z9 = z2;
                    f3 = f13;
                    str5 = str15;
                    function8 = function118;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier7 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier7, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i19 |= 3072;
            if ((i5 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                } else {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                }
                composerStartRestartGroup.startReplaceGroup(-1770544554);
                if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                    fFloatValue = f2;
                } else {
                    fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion12 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                float f14 = f2;
                if ((29360128 & i5) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((1879048192 & i5) == 536870912) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z1110 = z4 | z3;
                if ((i19 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1111 = z1110 | z5;
                if ((i19 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z1111 | z6;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Function0<Unit> function119 = function4;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(companion12, false, (Function1) objRememberedValue, 1, null);
                Modifier modifierM683padding3ABfNKs11 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                String str16 = str3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs11);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier2 = companion;
                Function0<Unit> function1110 = function5;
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
                if (view.getKind() == CapsuleKind.HandedOver) {
                    composerStartRestartGroup.startReplaceGroup(660632526);
                    int i21116 = i5 >> 3;
                    TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i21116 & 112) | (i21116 & 896));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(660634204);
                    if (dockSide2 == DockSide.Right) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    int i21117 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                    int i21118 = i19 << 18;
                    Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i21117 | (3670016 & i21118) | (i21118 & 29360128));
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
                i24 = i23;
                dockSide3 = dockSide2;
                function6 = function3;
                str4 = expand;
                function7 = function119;
                z9 = z2;
                f3 = f14;
                str5 = str16;
                function8 = function1110;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                } else {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                }
                composerStartRestartGroup.startReplaceGroup(-1770544554);
                if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                    fFloatValue = f2;
                } else {
                    fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion13 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                float f15 = f2;
                if ((29360128 & i5) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((1879048192 & i5) == 536870912) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z1112 = z4 | z3;
                if ((i19 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1113 = z1112 | z5;
                if ((i19 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z1113 | z6;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Function0<Unit> function1111 = function4;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(companion13, false, (Function1) objRememberedValue, 1, null);
                Modifier modifierM683padding3ABfNKs12 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                String str17 = str3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs12);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier2 = companion;
                Function0<Unit> function1112 = function5;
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
                if (view.getKind() == CapsuleKind.HandedOver) {
                    composerStartRestartGroup.startReplaceGroup(660632526);
                    int i21119 = i5 >> 3;
                    TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i21119 & 112) | (i21119 & 896));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(660634204);
                    if (dockSide2 == DockSide.Right) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    int i211110 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                    int i211111 = i19 << 18;
                    Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i211110 | (3670016 & i211111) | (i211111 & 29360128));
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
                i24 = i23;
                dockSide3 = dockSide2;
                function6 = function3;
                str4 = expand;
                function7 = function1111;
                z9 = z2;
                f3 = f15;
                str5 = str17;
                function8 = function1112;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier8 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier8, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i19 |= 384;
        i22 = i4 & 8192;
        if (i22 != 0) {
            if ((i3 & 3072) == 0) {
                i19 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
            }
            if ((i5 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                } else {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                }
                composerStartRestartGroup.startReplaceGroup(-1770544554);
                if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                    fFloatValue = f2;
                } else {
                    fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion14 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                float f16 = f2;
                if ((29360128 & i5) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((1879048192 & i5) == 536870912) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z1114 = z4 | z3;
                if ((i19 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1115 = z1114 | z5;
                if ((i19 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z1115 | z6;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Function0<Unit> function1113 = function4;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(companion14, false, (Function1) objRememberedValue, 1, null);
                Modifier modifierM683padding3ABfNKs13 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                String str18 = str3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs13);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier2 = companion;
                Function0<Unit> function1114 = function5;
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
                if (view.getKind() == CapsuleKind.HandedOver) {
                    composerStartRestartGroup.startReplaceGroup(660632526);
                    int i211112 = i5 >> 3;
                    TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i211112 & 112) | (i211112 & 896));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(660634204);
                    if (dockSide2 == DockSide.Right) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    int i211113 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                    int i211114 = i19 << 18;
                    Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i211113 | (3670016 & i211114) | (i211114 & 29360128));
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
                i24 = i23;
                dockSide3 = dockSide2;
                function6 = function3;
                str4 = expand;
                function7 = function1113;
                z9 = z2;
                f3 = f16;
                str5 = str18;
                function8 = function1114;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                } else {
                    if (i25 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        dockSide2 = DockSide.Right;
                    } else {
                        dockSide2 = dockSide;
                    }
                    if ((i4 & 64) != 0) {
                        expand = CapsuleCopy.INSTANCE.getEXPAND();
                        i5 &= -3670017;
                    } else {
                        expand = str;
                    }
                    if (i8 != 0) {
                        function3 = null;
                    } else {
                        function3 = function0;
                    }
                    if (i10 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = f;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i14 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i;
                    }
                    if (i17 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i20 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i22 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
                }
                composerStartRestartGroup.startReplaceGroup(-1770544554);
                if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                    fFloatValue = f2;
                } else {
                    fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion15 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                float f17 = f2;
                if ((29360128 & i5) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((1879048192 & i5) == 536870912) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z1116 = z4 | z3;
                if ((i19 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1117 = z1116 | z5;
                if ((i19 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z1117 | z6;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Function0<Unit> function1115 = function4;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(companion15, false, (Function1) objRememberedValue, 1, null);
                Modifier modifierM683padding3ABfNKs14 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                String str19 = str3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs14);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier2 = companion;
                Function0<Unit> function1116 = function5;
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
                if (view.getKind() == CapsuleKind.HandedOver) {
                    composerStartRestartGroup.startReplaceGroup(660632526);
                    int i211115 = i5 >> 3;
                    TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i211115 & 112) | (i211115 & 896));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(660634204);
                    if (dockSide2 == DockSide.Right) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    int i211116 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                    int i211117 = i19 << 18;
                    Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i211116 | (3670016 & i211117) | (i211117 & 29360128));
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
                i24 = i23;
                dockSide3 = dockSide2;
                function6 = function3;
                str4 = expand;
                function7 = function1115;
                z9 = z2;
                f3 = f17;
                str5 = str19;
                function8 = function1116;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier9 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier9, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i19 |= 3072;
        if ((i5 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i25 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    dockSide2 = DockSide.Right;
                } else {
                    dockSide2 = dockSide;
                }
                if ((i4 & 64) != 0) {
                    expand = CapsuleCopy.INSTANCE.getEXPAND();
                    i5 &= -3670017;
                } else {
                    expand = str;
                }
                if (i8 != 0) {
                    function3 = null;
                } else {
                    function3 = function0;
                }
                if (i10 != 0) {
                    f2 = 1.0f;
                } else {
                    f2 = f;
                }
                if (i12 != 0) {
                    function4 = null;
                } else {
                    function4 = function1;
                }
                if (i14 != 0) {
                    i23 = 0;
                } else {
                    i23 = i;
                }
                if (i17 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i20 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if (i22 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
            } else {
                if (i25 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    dockSide2 = DockSide.Right;
                } else {
                    dockSide2 = dockSide;
                }
                if ((i4 & 64) != 0) {
                    expand = CapsuleCopy.INSTANCE.getEXPAND();
                    i5 &= -3670017;
                } else {
                    expand = str;
                }
                if (i8 != 0) {
                    function3 = null;
                } else {
                    function3 = function0;
                }
                if (i10 != 0) {
                    f2 = 1.0f;
                } else {
                    f2 = f;
                }
                if (i12 != 0) {
                    function4 = null;
                } else {
                    function4 = function1;
                }
                if (i14 != 0) {
                    i23 = 0;
                } else {
                    i23 = i;
                }
                if (i17 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i20 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if (i22 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
            }
            composerStartRestartGroup.startReplaceGroup(-1770544554);
            if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                fFloatValue = f2;
            } else {
                fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion16 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            float f18 = f2;
            if ((29360128 & i5) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((1879048192 & i5) == 536870912) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z1118 = z4 | z3;
            if ((i19 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z1119 = z1118 | z5;
            if ((i19 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z1119 | z6;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z7) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function0<Unit> function1117 = function4;
            modifierSemantics$default = SemanticsModifierKt.semantics$default(companion16, false, (Function1) objRememberedValue, 1, null);
            Modifier modifierM683padding3ABfNKs15 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            String str110 = str3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs15);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier2 = companion;
            Function0<Unit> function1118 = function5;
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
            if (view.getKind() == CapsuleKind.HandedOver) {
                composerStartRestartGroup.startReplaceGroup(660632526);
                int i211118 = i5 >> 3;
                TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i211118 & 112) | (i211118 & 896));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(660634204);
                if (dockSide2 == DockSide.Right) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                int i211119 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                int i2111110 = i19 << 18;
                Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i211119 | (3670016 & i2111110) | (i2111110 & 29360128));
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
            i24 = i23;
            dockSide3 = dockSide2;
            function6 = function3;
            str4 = expand;
            function7 = function1117;
            z9 = z2;
            f3 = f18;
            str5 = str110;
            function8 = function1118;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i25 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    dockSide2 = DockSide.Right;
                } else {
                    dockSide2 = dockSide;
                }
                if ((i4 & 64) != 0) {
                    expand = CapsuleCopy.INSTANCE.getEXPAND();
                    i5 &= -3670017;
                } else {
                    expand = str;
                }
                if (i8 != 0) {
                    function3 = null;
                } else {
                    function3 = function0;
                }
                if (i10 != 0) {
                    f2 = 1.0f;
                } else {
                    f2 = f;
                }
                if (i12 != 0) {
                    function4 = null;
                } else {
                    function4 = function1;
                }
                if (i14 != 0) {
                    i23 = 0;
                } else {
                    i23 = i;
                }
                if (i17 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i20 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if (i22 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
            } else {
                if (i25 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    dockSide2 = DockSide.Right;
                } else {
                    dockSide2 = dockSide;
                }
                if ((i4 & 64) != 0) {
                    expand = CapsuleCopy.INSTANCE.getEXPAND();
                    i5 &= -3670017;
                } else {
                    expand = str;
                }
                if (i8 != 0) {
                    function3 = null;
                } else {
                    function3 = function0;
                }
                if (i10 != 0) {
                    f2 = 1.0f;
                } else {
                    f2 = f;
                }
                if (i12 != 0) {
                    function4 = null;
                } else {
                    function4 = function1;
                }
                if (i14 != 0) {
                    i23 = 0;
                } else {
                    i23 = i;
                }
                if (i17 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i20 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if (i22 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(699832783, i5, i19, "com.wangzan101.mika.capsule.CapsuleContent (CapsuleContent.kt:149)");
            }
            composerStartRestartGroup.startReplaceGroup(-1770544554);
            if (MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                fFloatValue = f2;
            } else {
                fFloatValue = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0f, "fade", null, composerStartRestartGroup, ((i5 >> 24) & 14) | 3120, 20).getValue().floatValue();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion17 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            float f19 = f2;
            if ((29360128 & i5) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((1879048192 & i5) == 536870912) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z11110 = z4 | z3;
            if ((i19 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11111 = z11110 | z5;
            if ((i19 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z11111 | z6;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z7) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.CapsuleContent$lambda$7$lambda$6(function3, function4, function5, str3, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function0<Unit> function1119 = function4;
            modifierSemantics$default = SemanticsModifierKt.semantics$default(companion17, false, (Function1) objRememberedValue, 1, null);
            Modifier modifierM683padding3ABfNKs16 = PaddingKt.m683padding3ABfNKs(companion, CapsuleShadowRoom);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            String str111 = str3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs16);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier2 = companion;
            Function0<Unit> function11110 = function5;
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
            if (view.getKind() == CapsuleKind.HandedOver) {
                composerStartRestartGroup.startReplaceGroup(660632526);
                int i2111111 = i5 >> 3;
                TakeoverBar(view, onStop, onHandBack, composerStartRestartGroup, (i5 & 14) | (i2111111 & 112) | (i2111111 & 896));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(660634204);
                if (dockSide2 == DockSide.Right) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                int i2111112 = (i5 & 14) | ((i5 << 3) & 896) | ((i5 >> 9) & 7168);
                int i2111113 = i19 << 18;
                Capsule(view, z8, onTap, expand, modifierSemantics$default, fFloatValue, i23, z2, composerStartRestartGroup, i2111112 | (3670016 & i2111113) | (i2111113 & 29360128));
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
            i24 = i23;
            dockSide3 = dockSide2;
            function6 = function3;
            str4 = expand;
            function7 = function1119;
            z9 = z2;
            f3 = f19;
            str5 = str111;
            function8 = function11110;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier10 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.CapsuleContent$lambda$9(view, onTap, onStop, onHandBack, modifier10, dockSide3, str4, function6, f3, function7, i24, z9, function8, str5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleContent$lambda$7$lambda$6(final Function0 function0, final Function0 function1, final Function0 function2, String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        CustomAccessibilityAction[] customAccessibilityActionArr = new CustomAccessibilityAction[3];
        customAccessibilityActionArr[0] = function0 != null ? new CustomAccessibilityAction(CapsuleCopy.INSTANCE.getSWAP_SIDE(), new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CapsuleContentKt.CapsuleContent$lambda$7$lambda$6$lambda$1$lambda$0(function0));
            }
        }) : null;
        customAccessibilityActionArr[1] = function1 != null ? new CustomAccessibilityAction(ScreenCopy.INSTANCE.getSEND_SCREEN(), new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CapsuleContentKt.CapsuleContent$lambda$7$lambda$6$lambda$3$lambda$2(function1));
            }
        }) : null;
        customAccessibilityActionArr[2] = function2 != null ? new CustomAccessibilityAction(str, new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CapsuleContentKt.CapsuleContent$lambda$7$lambda$6$lambda$5$lambda$4(function2));
            }
        }) : null;
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.listOfNotNull((Object[]) customAccessibilityActionArr));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapsuleContent$lambda$7$lambda$6$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapsuleContent$lambda$7$lambda$6$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapsuleContent$lambda$7$lambda$6$lambda$5$lambda$4(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v20 */
    private static final void Capsule(final CapsuleView.Shown shown, final boolean z, final Function0<Unit> function0, final String str, final Modifier modifier, final float f, final int i, final boolean z2, Composer composer, final int i2) {
        int i3;
        float f2;
        final float fFloatValue;
        CapsuleContentKt$Capsule$1$1 capsuleContentKt$Capsule$1$1;
        Composer composer2;
        ?? r15;
        Modifier.Companion companionSemantics$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(287812109);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(shown) ? 4 : 2) | i2;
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
            i3 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 8388608 : 4194304;
        }
        if ((4793491 & i3) != 4793490 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(287812109, i3, -1, "com.wangzan101.mika.capsule.Capsule (CapsuleContent.kt:167)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1709538114);
            if (!MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) {
                f2 = 0.0f;
                fFloatValue = AnimateAsStateKt.animateFloatAsState(z2 ? 1.0f : 0.0f, AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, "hold", null, composerStartRestartGroup, 3120, 20).getValue().floatValue();
            } else if (z2) {
                fFloatValue = 1.0f;
                f2 = 0.0f;
            } else {
                f2 = 0.0f;
                fFloatValue = 0.0f;
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean z3 = shown.getKind().getNeedsYou() || shown.getNeedCount() > 0;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = AnimatableKt.Animatable$default(f2, f2, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Animatable animatable = (Animatable) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            boolean reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            Morph morphRememberMorph = rememberMorph(!reduceMotion, composerStartRestartGroup, 0);
            Integer numValueOf = Integer.valueOf(i);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged = ((3670016 & i3) == 1048576) | composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(animatable);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                capsuleContentKt$Capsule$1$1 = new CapsuleContentKt$Capsule$1$1(i, reduceMotion, animatable, null);
                composerStartRestartGroup.updateRememberedValue(capsuleContentKt$Capsule$1$1);
            } else {
                capsuleContentKt$Capsule$1$1 = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleContentKt$Capsule$1$1, composerStartRestartGroup, (i3 >> 18) & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(fFloatValue);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.Capsule$lambda$13$lambda$12(fFloatValue, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(companion, (Function1) objRememberedValue3);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged3 = composerStartRestartGroup.changed(fFloatValue) | composerStartRestartGroup.changed(colors);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.Capsule$lambda$15$lambda$14(fFloatValue, colors, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierDrawBehind = DrawModifierKt.drawBehind(modifierGraphicsLayer, (Function1) objRememberedValue4);
            Modifier.Companion companionTestTag = Modifier.INSTANCE;
            if (z2) {
                companionTestTag = TestTagKt.testTag(companionTestTag, "capsule-holding");
            }
            Modifier modifierThen = modifierDrawBehind.then(companionTestTag);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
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
            int i4 = i3;
            composer2 = composerStartRestartGroup;
            boolean z4 = z3;
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(morphGlass(TestTagKt.testTag(Modifier.INSTANCE, shown.getPill() ? SelfConfigImpl.KEY_CAPSULE : "capsule-ball"), morphRememberMorph, z, colors, z3, f), false, str, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
            composer2.startReplaceGroup(-1251979050);
            if (shown.getPill()) {
                companionSemantics$default = Modifier.INSTANCE;
                r15 = 0;
            } else {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                composer2.startReplaceGroup(5004770);
                boolean z5 = (i4 & 14) == 4;
                Object objRememberedValue5 = composer2.rememberedValue();
                if (z5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleContentKt.Capsule$lambda$21$lambda$17$lambda$16(shown, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                composer2.endReplaceGroup();
                r15 = 0;
                companionSemantics$default = SemanticsModifierKt.semantics$default(companion2, false, (Function1) objRememberedValue5, 1, null);
            }
            composer2.endReplaceGroup();
            Modifier modifierMorphLayout = morphLayout(modifierM271clickableXHw0xAI$default.then(companionSemantics$default).then(modifier), morphRememberMorph, z);
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r15);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, r15);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierMorphLayout);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            if (shown.getPill()) {
                composer2.startReplaceGroup(522080017);
                PillRow(shown, z, z4, composer2, i4 & WebSocketProtocol.PAYLOAD_SHORT);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(522081425);
                Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, CapsuleHeight);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM728size3ABfNKs);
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
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                CapsuleLogo(composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            }
            composer2.startReplaceGroup(522084699);
            if (((Number) animatable.getValue()).floatValue() > 0.0f) {
                BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(boxScopeInstance2.matchParentSize(Modifier.INSTANCE), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), ((Number) animatable.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composer2, 0);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.startReplaceGroup(-1251961341);
            if (!shown.getPill()) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Alignment.Companion companion4 = Alignment.INSTANCE;
                Modifier modifierM728size3ABfNKs2 = SizeKt.m728size3ABfNKs(boxScopeInstance.align(companion3, z ? companion4.getCenterEnd() : companion4.getCenterStart()), CapsuleHeight);
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM728size3ABfNKs2);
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
                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                Ring(shown.getKind(), z4, boxScopeInstance4.matchParentSize(Modifier.INSTANCE), composer2, 0);
                Badge(shown, z4, OffsetKt.m643offsetVpY3zN4(boxScopeInstance4.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(3), Dp.m6302constructorimpl(-3)), composer2, i4 & 14);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.Capsule$lambda$22(shown, z, function0, str, modifier, f, i, z2, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Capsule$lambda$13$lambda$12(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float f2 = (f * HOLD_SCALE) + 1.0f;
        graphicsLayer.setScaleX(f2);
        graphicsLayer.setScaleY(f2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Capsule$lambda$15$lambda$14(float f, MikaColors mikaColors, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        if (f <= 0.0f) {
            return Unit.INSTANCE;
        }
        float f2 = drawBehind.mo375toPx0680j_4(HoldRing);
        float f3 = 2;
        float fM3667getHeightimpl = (Size.m3667getHeightimpl(drawBehind.mo4398getSizeNHjbRc()) / f3) + (f2 / f3);
        float f4 = (-f2) / f3;
        DrawScope.m4394drawRoundRectuAw5IA$default(drawBehind, Color.m3841copywmQWz5c$default(mikaColors.getAccent(), f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.geometry.OffsetKt.Offset(f4, f4), androidx.compose.ui.geometry.SizeKt.Size(Size.m3670getWidthimpl(drawBehind.mo4398getSizeNHjbRc()) + f2, Size.m3667getHeightimpl(drawBehind.mo4398getSizeNHjbRc()) + f2), CornerRadiusKt.CornerRadius(fM3667getHeightimpl, fM3667getHeightimpl), new Stroke(f2, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 224, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Capsule$lambda$21$lambda$17$lambda$16(CapsuleView.Shown shown, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, CapsuleCopy.INSTANCE.describe(shown));
        return Unit.INSTANCE;
    }

    private static final void PillRow(final CapsuleView.Shown shown, final boolean z, final boolean z2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(756926748);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(shown) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(756926748, i2, -1, "com.wangzan101.mika.capsule.PillRow (CapsuleContent.kt:218)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float fM6302constructorimpl = Dp.m6302constructorimpl(((Configuration) objConsume).screenWidthDp * 0.6f);
            int widthEpoch = shown.getWidthEpoch();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(widthEpoch);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM734widthInVpY3zN4 = SizeKt.m734widthInVpY3zN4(Modifier.INSTANCE, ((Dp) RangesKt.coerceAtMost(Dp.m6300boximpl(((Density) objConsume2).mo372toDpu2uoSUM(PillRow$lambda$24(mutableIntState))), Dp.m6300boximpl(fM6302constructorimpl))).m6316unboximpl(), fM6302constructorimpl);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(mutableIntState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.PillRow$lambda$28$lambda$27(mutableIntState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.m714height3ABfNKs(OnRemeasuredModifierKt.onSizeChanged(modifierM734widthInVpY3zN4, (Function1) objRememberedValue2), CapsuleHeight), Dp.m6302constructorimpl(z ? 13 : 5), 0.0f, Dp.m6302constructorimpl(z ? 5 : 13), 0.0f, 10, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement arrangement = Arrangement.INSTANCE;
            float fM6302constructorimpl2 = Dp.m6302constructorimpl(8);
            Alignment.Companion companion = Alignment.INSTANCE;
            Arrangement.Horizontal horizontalM564spacedByD5KLDUw = arrangement.m564spacedByD5KLDUw(fM6302constructorimpl2, z ? companion.getEnd() : companion.getStart());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM564spacedByD5KLDUw, centerVertically, composerStartRestartGroup, 48);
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
            composerStartRestartGroup.startReplaceGroup(1282613463);
            if (!z) {
                CapsuleLogo(composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Leading(shown.getKind(), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(shown.getText(), rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), z2 ? colors.getWarn() : colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleText, composer2, 0, 1575984, 55288);
            composer2.startReplaceGroup(1282621750);
            if (z) {
                CapsuleLogo(composer2, 0);
            }
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.PillRow$lambda$30(shown, z, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int PillRow$lambda$24(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillRow$lambda$28$lambda$27(MutableIntState mutableIntState, IntSize intSize) {
        if (IntSize.m6472getWidthimpl(intSize.getPackedValue()) > PillRow$lambda$24(mutableIntState)) {
            mutableIntState.setIntValue(IntSize.m6472getWidthimpl(intSize.getPackedValue()));
        }
        return Unit.INSTANCE;
    }

    private static final void Leading(final CapsuleKind capsuleKind, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(840866457);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(capsuleKind.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(840866457, i2, -1, "com.wangzan101.mika.capsule.Leading (CapsuleContent.kt:244)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (capsuleKind.getNeedsYou()) {
                composerStartRestartGroup.startReplaceGroup(618817320);
                BreathingDot(colors, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (capsuleKind == CapsuleKind.Done) {
                composerStartRestartGroup.startReplaceGroup(618819031);
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getCheck(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), colors.getOk(), composerStartRestartGroup, 438, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (capsuleKind == CapsuleKind.Failed) {
                composerStartRestartGroup.startReplaceGroup(618822267);
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getExclaim(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), colors.getInk3(), composerStartRestartGroup, 438, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (capsuleKind == CapsuleKind.Cancelled) {
                composerStartRestartGroup.startReplaceGroup(618825720);
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getStop(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), colors.getInk3(), composerStartRestartGroup, 438, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (capsuleKind == CapsuleKind.KeptPage) {
                composerStartRestartGroup.startReplaceGroup(618828995);
                LiveDot(colors, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(618829853);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.Leading$lambda$31(capsuleKind, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void LiveDot(final MikaColors mikaColors, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1921404541);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mikaColors) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1921404541, i2, -1, "com.wangzan101.mika.capsule.LiveDot (CapsuleContent.kt:258)");
            }
            float f = 14;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), "capsule-live-dot");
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
            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), mikaColors.getOkSoft(), MikaShapes.INSTANCE.getPill()), composerStartRestartGroup, 0);
            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), mikaColors.getOk(), MikaShapes.INSTANCE.getPill()), composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.LiveDot$lambda$33(mikaColors, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void BreathingDot(final MikaColors mikaColors, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(971297021);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mikaColors) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(971297021, i2, -1, "com.wangzan101.mika.capsule.BreathingDot (CapsuleContent.kt:267)");
            }
            final float fBreathe = breathe(0.0f, composerStartRestartGroup, 6);
            float f = 14;
            Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM728size3ABfNKs);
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
            Modifier modifierM728size3ABfNKs2 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f));
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(fBreathe);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.BreathingDot$lambda$36$lambda$35$lambda$34(fBreathe, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(GraphicsLayerModifierKt.graphicsLayer(modifierM728size3ABfNKs2, (Function1) objRememberedValue), mikaColors.getWarnSoft(), MikaShapes.INSTANCE.getPill()), composerStartRestartGroup, 0);
            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), mikaColors.getWarnSolid(), MikaShapes.INSTANCE.getPill()), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.BreathingDot$lambda$37(mikaColors, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreathingDot$lambda$36$lambda$35$lambda$34(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(f);
        return Unit.INSTANCE;
    }

    private static final float breathe(float f, Composer composer, int i) {
        composer.startReplaceGroup(-1063017833);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1063017833, i, -1, "com.wangzan101.mika.capsule.breathe (CapsuleContent.kt:277)");
        }
        if (!MikaTheme.INSTANCE.getReduceMotion(composer, 6)) {
            f = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("breathe", composer, 6, 0), 0.0f, 1.0f, AnimationSpecKt.m141infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(700, 0, null, 6, null), RepeatMode.Reverse, 0L, 4, null), "breathe", composer, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0).getValue().floatValue();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return f;
    }

    private static final void Ring(final CapsuleKind capsuleKind, final boolean z, final Modifier modifier, Composer composer, final int i) {
        int i2;
        long ink3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1197571480);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(capsuleKind.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1197571480, i2, -1, "com.wangzan101.mika.capsule.Ring (CapsuleContent.kt:283)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (z) {
                ink3 = colors.getWarnSolid();
            } else if (capsuleKind == CapsuleKind.Running) {
                ink3 = colors.getAccent();
            } else {
                if (capsuleKind != CapsuleKind.Held) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CapsuleContentKt.Ring$lambda$38(capsuleKind, z, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                ink3 = colors.getInk3();
            }
            final long j = ink3;
            composerStartRestartGroup.startReplaceGroup(-185033385);
            boolean z2 = (capsuleKind != CapsuleKind.Running || z || MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6)) ? false : true;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-185030708);
            float fFloatValue = !z2 ? 0.0f : InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("spin", composerStartRestartGroup, 6, 0), 0.0f, 360.0f, AnimationSpecKt.m141infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1200, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), "spin", composerStartRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0).getValue().floatValue();
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-185024435);
            float fBreathe = z ? (breathe(1.0f, composerStartRestartGroup, 6) * 0.55f) + 0.45f : 1.0f;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(modifier, "capsule-ring");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            final boolean z3 = z2;
            boolean zChanged = composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(colors) | composerStartRestartGroup.changed(j) | composerStartRestartGroup.changed(fFloatValue) | composerStartRestartGroup.changed(fBreathe);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final float f = fFloatValue;
                final float f2 = fBreathe;
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.Ring$lambda$40$lambda$39(z3, colors, j, f, f2, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierTestTag, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.Ring$lambda$41(capsuleKind, z, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Badge(final CapsuleView.Shown shown, final boolean z, final Modifier modifier, Composer composer, final int i) {
        int i2;
        long ink3;
        Pair pair;
        Composer composerStartRestartGroup = composer.startRestartGroup(423935025);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(shown) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(423935025, i2, -1, "com.wangzan101.mika.capsule.Badge (CapsuleContent.kt:314)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-620329452);
            if (shown.getCount() >= 2 || (shown.getKind() == CapsuleKind.Notice && shown.getCount() >= 1)) {
                if (z) {
                    ink3 = colors.getWarnSolid();
                } else {
                    ink3 = shown.getKind() == CapsuleKind.Held ? colors.getInk3() : colors.getAccent();
                }
                float f = 15;
                Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(SizeKt.m732sizeInqDBjuR0$default(PaddingKt.m683padding3ABfNKs(BackgroundKt.m237backgroundbw27NRU(TestTagKt.testTag(modifier, "capsule-count"), colors.getSurface(), MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl((float) 1.5d)), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), 0.0f, 0.0f, 12, null), ink3, MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(3), 0.0f, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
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
                TextKt.m2375Text4IGK_g(String.valueOf(shown.getCount()), (Modifier) null, colors.getOnAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, CountText, composerStartRestartGroup, 0, 1575936, 57338);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleContentKt.Badge$lambda$43(shown, z, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            int i3 = WhenMappings.$EnumSwitchMapping$0[shown.getKind().ordinal()];
            if (i3 == 1) {
                pair = TuplesKt.to(MikaIcons.INSTANCE.getCheck(), Color.m3832boximpl(colors.getOk()));
            } else if (i3 == 2) {
                pair = TuplesKt.to(MikaIcons.INSTANCE.getExclaim(), Color.m3832boximpl(colors.getInk3()));
            } else {
                if (i3 != 3) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CapsuleContentKt.Badge$lambda$44(shown, z, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                pair = TuplesKt.to(MikaIcons.INSTANCE.getStop(), Color.m3832boximpl(colors.getInk3()));
            }
            ImageVector imageVector = (ImageVector) pair.component1();
            Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(PaddingKt.m683padding3ABfNKs(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(TestTagKt.testTag(modifier, "capsule-badge"), Dp.m6302constructorimpl(16)), colors.getSurface(), MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl((float) 1.5d)), ((Color) pair.component2()).m3852unboximpl(), MikaShapes.INSTANCE.getPill());
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(imageVector, (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(9)), colors.getSurface(), composerStartRestartGroup, 432, 0);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.Badge$lambda$46(shown, z, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Modifier morphLayout(Modifier modifier, final Morph morph, final boolean z) {
        return LayoutModifierKt.layout(modifier, new Function3() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CapsuleContentKt.morphLayout$lambda$50(morph, z, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult morphLayout$lambda$50(Morph morph, final boolean z, MeasureScope layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable placeableMo5178measureBRTryo0 = measurable.mo5178measureBRTryo0(Constraints.m6246copyZbe2FdA$default(constraints.getValue(), 0, 0, 0, 0, 14, null));
        if (placeableMo5178measureBRTryo0.getWidth() != morph.getTarget()) {
            morph.setTarget(placeableMo5178measureBRTryo0.getWidth());
        }
        final int iMax = Math.max(morph.getHold(), placeableMo5178measureBRTryo0.getWidth());
        return MeasureScope.layout$default(layout, iMax, placeableMo5178measureBRTryo0.getHeight(), null, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleContentKt.morphLayout$lambda$50$lambda$49(placeableMo5178measureBRTryo0, z, iMax, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit morphLayout$lambda$50$lambda$49(Placeable placeable, boolean z, int i, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, placeable, z ? i - placeable.getWidth() : 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private static final Modifier morphGlass(Modifier modifier, final Morph morph, final boolean z, final MikaColors mikaColors, final boolean z2, final float f) {
        return DrawModifierKt.drawWithContent(GraphicsLayerModifierKt.graphicsLayer(modifier, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleContentKt.morphGlass$lambda$51(f, mikaColors, morph, z, (GraphicsLayerScope) obj);
            }
        }), new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleContentKt.morphGlass$lambda$52(morph, z, mikaColors, z2, (ContentDrawScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit morphGlass$lambda$51(float f, MikaColors mikaColors, Morph morph, boolean z, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(f);
        graphicsLayer.setShadowElevation(graphicsLayer.mo375toPx0680j_4(Dp.m6302constructorimpl(8)));
        graphicsLayer.mo4032setAmbientShadowColor8_81llA(Color.m3841copywmQWz5c$default(mikaColors.getFloatShadow(), 0.25f, 0.0f, 0.0f, 0.0f, 14, null));
        graphicsLayer.mo4034setSpotShadowColor8_81llA(Color.m3841copywmQWz5c$default(mikaColors.getFloatShadow(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null));
        graphicsLayer.setShape(new EdgePill(morph.getWidth().getValue().floatValue(), z, 0.0f, 4, null));
        graphicsLayer.setClip(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit morphGlass$lambda$52(Morph morph, boolean z, MikaColors mikaColors, boolean z2, ContentDrawScope drawWithContent) {
        float fM6302constructorimpl;
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        ContentDrawScope contentDrawScope = drawWithContent;
        Outline outlineMo286createOutlinePq9zytI = new EdgePill(morph.getWidth().getValue().floatValue(), z, 0.0f, 4, null).mo286createOutlinePq9zytI(drawWithContent.mo4398getSizeNHjbRc(), drawWithContent.getLayoutDirection(), contentDrawScope);
        ContentDrawScope contentDrawScope2 = drawWithContent;
        OutlineKt.m4100drawOutlinewDX37Ww(contentDrawScope2, outlineMo286createOutlinePq9zytI, Color.m3841copywmQWz5c$default(mikaColors.getSurface(), 0.95f, 0.0f, 0.0f, 0.0f, 14, null), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4400getDefaultBlendMode0nO6VwU() : 0);
        if (z2) {
            OutlineKt.m4100drawOutlinewDX37Ww(contentDrawScope2, outlineMo286createOutlinePq9zytI, mikaColors.getWarnSoft(), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4400getDefaultBlendMode0nO6VwU() : 0);
        }
        drawWithContent.drawContent();
        if (z2) {
            fM6302constructorimpl = Dp.m6302constructorimpl(1);
        } else {
            fM6302constructorimpl = Dp.m6302constructorimpl((float) 0.5d);
        }
        float f = drawWithContent.mo375toPx0680j_4(fM6302constructorimpl);
        OutlineKt.m4100drawOutlinewDX37Ww(contentDrawScope2, new EdgePill(morph.getWidth().getValue().floatValue(), z, f / 2).mo286createOutlinePq9zytI(drawWithContent.mo4398getSizeNHjbRc(), drawWithContent.getLayoutDirection(), contentDrawScope), z2 ? Color.m3841copywmQWz5c$default(mikaColors.getWarnSolid(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null) : mikaColors.getGlassEdge(), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : new Stroke(f, 0.0f, 0, 0, null, 30, null), (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4400getDefaultBlendMode0nO6VwU() : 0);
        return Unit.INSTANCE;
    }

    private static final void TakeoverBar(final CapsuleView.Shown shown, final Function0<Unit> function0, Function0<Unit> function1, Composer composer, int i) {
        int i2;
        Composer composer2;
        final int i3;
        final Function0<Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-278607213);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(shown) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-278607213, i4, -1, "com.wangzan101.mika.capsule.TakeoverBar (CapsuleContent.kt:417)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m714height3ABfNKs(SizeKt.m735widthInVpY3zN4$default(glass(TestTagKt.testTag(Modifier.INSTANCE, "capsule-bar"), colors, MikaShapes.INSTANCE.getPill(), false), 0.0f, Dp.m6302constructorimpl(RangesKt.coerceAtLeast(((Configuration) objConsume).screenWidthDp - 32, 200)), 1, null), BarHeight), Dp.m6302constructorimpl(6), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            float f = 10;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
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
            CapsuleLogo(composerStartRestartGroup, 0);
            Modifier modifierWeight = rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleContentKt.TakeoverBar$lambda$58$lambda$54$lambda$53((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierWeight, true, (Function1) objRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics);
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
            String text = shown.getText();
            TextStyle textStyle = CapsuleText;
            TextKt.m2375Text4IGK_g(text, (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composerStartRestartGroup, 0, 1575984, 55290);
            String detail = shown.getDetail();
            composerStartRestartGroup.startReplaceGroup(-87551632);
            if (detail != null) {
                TextKt.m2375Text4IGK_g(detail, (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, BarDetail, composerStartRestartGroup, 0, 1575984, 55290);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getPill()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), Dp.m6302constructorimpl(36), 0.0f, 2, null), Dp.m6302constructorimpl(f), 0.0f, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default2);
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
            TextKt.m2375Text4IGK_g(CapsuleCopy.INSTANCE.getSTOP(), (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getNormal(), (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 0, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            i3 = i;
            function2 = function1;
            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.action_hand_back, composerStartRestartGroup, 0), function1, null, null, ButtonSize.Small, false, composer2, ((i4 >> 3) & 112) | CpioConstants.C_ISBLK, 44);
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
            i3 = i;
            function2 = function1;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.TakeoverBar$lambda$59(shown, function0, function2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TakeoverBar$lambda$58$lambda$54$lambda$53(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    private static final void CapsuleLogo(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2027954630);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2027954630, i, -1, "com.wangzan101.mika.capsule.CapsuleLogo (CapsuleContent.kt:447)");
            }
            float f = LogoSize;
            LogoKt.m9147MikaLogoeFhSheU(f, null, Dp.m6302constructorimpl(f / 2), composerStartRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleContentKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleContentKt.CapsuleLogo$lambda$60(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Morph rememberMorph(boolean z, Composer composer, int i) {
        composer.startReplaceGroup(-1776909143);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1776909143, i, -1, "com.wangzan101.mika.capsule.rememberMorph (CapsuleContent.kt:358)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Morph();
            composer.updateRememberedValue(objRememberedValue);
        }
        Morph morph = (Morph) objRememberedValue;
        composer.endReplaceGroup();
        Integer numValueOf = Integer.valueOf(morph.getTarget());
        Boolean boolValueOf = Boolean.valueOf(z);
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(morph) | ((((i & 14) ^ 6) > 4 && composer.changed(z)) || (i & 6) == 4);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = (Function2) new CapsuleContentKt$rememberMorph$1$1(morph, z, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(numValueOf, boolValueOf, (Function2) objRememberedValue2, composer, (i << 3) & 112);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return morph;
    }

    public static final Modifier glass(Modifier modifier, MikaColors c, Shape shape, boolean z) {
        Modifier.Companion companionM238backgroundbw27NRU$default;
        float fM6302constructorimpl;
        long glassEdge;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(ShadowKt.m3505shadows4CzXII(modifier, Dp.m6302constructorimpl(8), shape, false, Color.m3841copywmQWz5c$default(c.getFloatShadow(), 0.25f, 0.0f, 0.0f, 0.0f, 14, null), Color.m3841copywmQWz5c$default(c.getFloatShadow(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null)), shape), Color.m3841copywmQWz5c$default(c.getSurface(), 0.95f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
        Modifier.Companion companion = Modifier.INSTANCE;
        if (z) {
            companionM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(companion, c.getWarnSoft(), null, 2, null);
            fM6302constructorimpl = Dp.m6302constructorimpl(1);
            glassEdge = Color.m3841copywmQWz5c$default(c.getWarnSolid(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            companionM238backgroundbw27NRU$default = companion;
            fM6302constructorimpl = Dp.m6302constructorimpl((float) 0.5d);
            glassEdge = c.getGlassEdge();
        }
        return modifierM238backgroundbw27NRU$default.then(BorderKt.m249borderxT4_qwU(companionM238backgroundbw27NRU$default, fM6302constructorimpl, glassEdge, shape));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ring$lambda$40$lambda$39(boolean z, MikaColors mikaColors, long j, float f, float f2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f3 = 2;
        float f4 = Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(f3));
        float f5 = f4 / f3;
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(f5, f5);
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(Size.m3670getWidthimpl(Canvas.mo4398getSizeNHjbRc()) - f4, Size.m3667getHeightimpl(Canvas.mo4398getSizeNHjbRc()) - f4);
        if (z) {
            DrawScope.m4377drawArcyD3GUKo$default(Canvas, mikaColors.getAccentSoft(), 0.0f, 360.0f, false, jOffset, jSize, 0.0f, new Stroke(f4, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
            DrawScope.m4377drawArcyD3GUKo$default(Canvas, j, f - 90.0f, 100.0f, false, jOffset, jSize, 0.0f, new Stroke(f4, 0.0f, StrokeCap.INSTANCE.m4196getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        } else {
            DrawScope.m4377drawArcyD3GUKo$default(Canvas, Color.m3841copywmQWz5c$default(j, f2, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 360.0f, false, jOffset, jSize, 0.0f, new Stroke(f4, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        }
        return Unit.INSTANCE;
    }
}
