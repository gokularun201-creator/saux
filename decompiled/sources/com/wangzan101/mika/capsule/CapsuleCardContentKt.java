package com.wangzan101.mika.capsule;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CapsuleCardContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aª\u0001\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u001b\u0010%\u001a\u0017\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0006\u0012\u0004\u0018\u00010(0&¢\u0006\u0002\b)2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\b\b\u0002\u00100\u001a\u00020\t2\u0014\b\u0002\u00101\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001c0&2\b\b\u0002\u00103\u001a\u0002042\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u000106H\u0007¢\u0006\u0004\b7\u00108\u001aZ\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\"2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=0&2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001c062\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001c062\u0011\u0010@\u001a\r\u0012\u0004\u0012\u00020\u001c06¢\u0006\u0002\b)H\u0007¢\u0006\u0002\u0010A\u001a4\u0010B\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\"2\u001c\u0010D\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0E\u0012\u0006\u0012\u0004\u0018\u00010F0&H\u0080@¢\u0006\u0002\u0010G\u001a4\u0010H\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\"2\u001c\u0010D\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0E\u0012\u0006\u0012\u0004\u0018\u00010F0&H\u0080@¢\u0006\u0002\u0010G\u001a\u0014\u0010!\u001a\u00020U*\u00020U2\u0006\u0010V\u001a\u00020NH\u0000\u001a\r\u0010W\u001a\u00020\tH\u0001¢\u0006\u0002\u0010X\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\"\u0016\u0010\r\u001a\u00020\tX\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0014\u0010\u0017\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012\"\u0014\u0010\u0019\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012\"\u000e\u0010I\u001a\u000204X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u000204X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010K\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010L\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010M\u001a\u00020NX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010O\u001a\u000204X\u0082T¢\u0006\u0002\n\u0000\"\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020R0Q¢\u0006\b\n\u0000\u001a\u0004\bS\u0010T¨\u0006Y²\u0006\u0016\u0010Z\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001c0&X\u008a\u0084\u0002²\u0006\u0010\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c06X\u008a\u0084\u0002²\u0006\u0010\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001c06X\u008a\u0084\u0002²\u0006\u0016\u0010]\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=0&X\u008a\u0084\u0002"}, d2 = {"CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getCardShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "ScreenShape", "getScreenShape", "BubbleShape", "getBubbleShape", "ScreenWidth", "Landroidx/compose/ui/unit/Dp;", "getScreenWidth", "()F", "F", "ZoomWidth", "getZoomWidth", "Title", "Landroidx/compose/ui/text/TextStyle;", "getTitle", "()Landroidx/compose/ui/text/TextStyle;", "Sub", "getSub", "Body", "getBody", "Strong", "getStrong", "Step", "getStep", "CapsuleCard", "", "card", "Lcom/wangzan101/mika/capsule/CardView;", "preview", "Landroid/graphics/Bitmap;", "zoomed", "", "actions", "Lcom/wangzan101/mika/capsule/CardActions;", "elapsed", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "input", "Lcom/wangzan101/mika/capsule/CardInputUi;", "thread", "Lcom/wangzan101/mika/capsule/ChatThread;", "height", "onHandle", "Landroid/graphics/Rect;", "queuedCount", "", "onQueued", "Lkotlin/Function0;", "CapsuleCard-wn8IZOc", "(Lcom/wangzan101/mika/capsule/CardView;Landroid/graphics/Bitmap;ZLcom/wangzan101/mika/capsule/CardActions;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lcom/wangzan101/mika/capsule/CardInputUi;Lcom/wangzan101/mika/capsule/ChatThread;FLkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "OverlayMotion", AbstractCircuitBreaker.PROPERTY_NAME, "origin", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/graphics/TransformOrigin;", "onClosed", "onOpened", "content", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "runOverlayClose", "reduceMotion", "animate", "Lkotlin/coroutines/Continuation;", "", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runOverlayOpen", "CARD_IN_MS", "CARD_OUT_MS", "CLOSE_GRACE_MS", "OPEN_GRACE_MS", "CARD_FROM_SCALE", "", "SETTLE_FRAMES", "LocalCapsuleCardScale", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "getLocalCapsuleCardScale", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/unit/Density;", "factor", "cardWidth", "(Landroidx/compose/runtime/Composer;I)F", "app_release", "report", AppsAfterTask.KEY_CLOSED, "opened", MainScreenWatch.KEY_FROM}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleCardContentKt {
    private static final TextStyle Body;
    private static final RoundedCornerShape BubbleShape;
    private static final float CARD_FROM_SCALE = 0.6f;
    private static final int CARD_IN_MS = 240;
    private static final int CARD_OUT_MS = 180;
    private static final long CLOSE_GRACE_MS = 500;
    private static final ProvidableCompositionLocal<CapsuleCardScale> LocalCapsuleCardScale;
    private static final long OPEN_GRACE_MS = 500;
    private static final int SETTLE_FRAMES = 2;
    private static final TextStyle Step;
    private static final TextStyle Strong;
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(22));
    private static final RoundedCornerShape ScreenShape = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(14));
    private static final float ScreenWidth = Dp.m6302constructorimpl(LocationRequestCompat.QUALITY_LOW_POWER);
    private static final float ZoomWidth = Dp.m6302constructorimpl(300);
    private static final TextStyle Title = new TextStyle(0, TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(19), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (DefaultConstructorMarker) null);
    private static final TextStyle Sub = new TextStyle(0, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleCard_wn8IZOc$lambda$6(CardView cardView, Bitmap bitmap, boolean z, CardActions cardActions, Function3 function3, Modifier modifier, CardInputUi cardInputUi, ChatThread chatThread, float f, Function1 function1, int i, Function0 function0, int i2, int i3, int i4, Composer composer, int i5) {
        m7117CapsuleCardwn8IZOc(cardView, bitmap, z, cardActions, function3, modifier, cardInputUi, chatThread, f, function1, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayMotion$lambda$17(boolean z, Function1 function1, Function0 function0, Function0 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        OverlayMotion(z, function1, function0, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final RoundedCornerShape getCardShape() {
        return CardShape;
    }

    public static final RoundedCornerShape getScreenShape() {
        return ScreenShape;
    }

    public static final RoundedCornerShape getBubbleShape() {
        return BubbleShape;
    }

    public static final float getScreenWidth() {
        return ScreenWidth;
    }

    public static final float getZoomWidth() {
        return ZoomWidth;
    }

    public static final TextStyle getTitle() {
        return Title;
    }

    public static final TextStyle getSub() {
        return Sub;
    }

    public static final TextStyle getBody() {
        return Body;
    }

    public static final TextStyle getStrong() {
        return Strong;
    }

    public static final TextStyle getStep() {
        return Step;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleCard_wn8IZOc$lambda$1$lambda$0(Rect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0131  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:108:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0142  */
    /* JADX WARN: Code duplicated, block: B:113:0x0147  */
    /* JADX WARN: Code duplicated, block: B:115:0x014d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0153  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156  */
    /* JADX WARN: Code duplicated, block: B:120:0x015b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0161  */
    /* JADX WARN: Code duplicated, block: B:124:0x0164  */
    /* JADX WARN: Code duplicated, block: B:126:0x016a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0170  */
    /* JADX WARN: Code duplicated, block: B:129:0x0173  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:153:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:157:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:159:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0206  */
    /* JADX WARN: Code duplicated, block: B:162:0x020a  */
    /* JADX WARN: Code duplicated, block: B:164:0x021c  */
    /* JADX WARN: Code duplicated, block: B:166:0x022a  */
    /* JADX WARN: Code duplicated, block: B:168:0x022e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0230  */
    /* JADX WARN: Code duplicated, block: B:171:0x0234  */
    /* JADX WARN: Code duplicated, block: B:172:0x023e  */
    /* JADX WARN: Code duplicated, block: B:175:0x024f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0275  */
    /* JADX WARN: Code duplicated, block: B:179:0x029b  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:187:0x033a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0346  */
    /* JADX WARN: Code duplicated, block: B:191:0x034a  */
    /* JADX WARN: Code duplicated, block: B:194:0x036f  */
    /* JADX WARN: Code duplicated, block: B:196:0x037d  */
    /* JADX WARN: Code duplicated, block: B:199:0x03a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03be  */
    /* JADX WARN: Code duplicated, block: B:203:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:205:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:207:0x0401  */
    /* JADX WARN: Code duplicated, block: B:208:0x043b  */
    /* JADX WARN: Code duplicated, block: B:210:0x043f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0466  */
    /* JADX WARN: Code duplicated, block: B:214:0x0486  */
    /* JADX WARN: Code duplicated, block: B:218:0x049d  */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x011c  */
    /* JADX INFO: renamed from: CapsuleCard-wn8IZOc, reason: not valid java name */
    public static final void m7117CapsuleCardwn8IZOc(final CardView card, final Bitmap bitmap, final boolean z, final CardActions actions, final Function3<? super Long, ? super Composer, ? super Integer, String> elapsed, Modifier modifier, CardInputUi cardInputUi, ChatThread chatThread, float f, Function1<? super Rect, Unit> function1, int i, Function0<Unit> function0, Composer composer, final int i2, final int i3, final int i4) {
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
        Modifier.Companion companion;
        CardInputUi cardInputUi2;
        ChatThread chatThread2;
        float fM6322getUnspecifiedD9Ej5fM;
        Function1<? super Rect, Unit> function2;
        int i18;
        Function0<Unit> function3;
        Function1<? super Rect, Unit> function4;
        int i19;
        ChatThread chatThread3;
        Modifier modifier2;
        Object objRememberedValue;
        float f2;
        float fM6302constructorimpl;
        final State stateRememberUpdatedState;
        boolean zChanged;
        Object objRememberedValue2;
        Modifier modifierOnGloballyPositioned;
        ComposableLambda composableLambdaRememberComposableLambda;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        Composer composer3;
        final ChatThread chatThread4;
        final int i20;
        final Function0<Unit> function5;
        final float f3;
        final Function1<? super Rect, Unit> function6;
        final CardInputUi cardInputUi3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i21;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(elapsed, "elapsed");
        Composer composerStartRestartGroup = composer.startRestartGroup(1463756601);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = ((i2 & 8) == 0 ? composerStartRestartGroup.changed(card) : composerStartRestartGroup.changedInstance(card) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(bitmap) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i5 |= (i2 & 4096) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 2048 : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(elapsed) ? 16384 : 8192;
        }
        int i22 = i4 & 32;
        if (i22 == 0) {
            if ((196608 & i2) == 0) {
                i5 |= composerStartRestartGroup.changed(modifier) ? 131072 : 65536;
            }
            if ((i2 & 1572864) != 0) {
                if ((i4 & 64) == 0 || !composerStartRestartGroup.changedInstance(cardInputUi)) {
                    i21 = 524288;
                } else {
                    i21 = 1048576;
                }
                i5 |= i21;
            }
            i6 = i4 & 128;
            if (i6 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(chatThread)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i5 |= i7;
            }
            i8 = i4 & 256;
            if (i8 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i5 |= i9;
            }
            i10 = i4 & 512;
            if (i10 != 0) {
                i5 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i5 |= i11;
            }
            i12 = i4 & 1024;
            if (i12 != 0) {
                i13 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i3 | i14;
            } else {
                i13 = i3;
            }
            i15 = i4 & 2048;
            if (i15 != 0) {
                i13 |= 48;
            } else if ((i3 & 48) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i16 = 32;
                } else {
                    i16 = 16;
                }
                i13 |= i16;
            }
            i17 = i13;
            if ((i5 & 306783379) == 306783378 || (i17 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i22 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i4 & 64) != 0) {
                        cardInputUi2 = new CardInputUi(false, null, null, null, 15, null);
                        i5 &= -3670017;
                    } else {
                        cardInputUi2 = cardInputUi;
                    }
                    if (i6 != 0) {
                        chatThread2 = null;
                    } else {
                        chatThread2 = chatThread;
                    }
                    if (i8 != 0) {
                        fM6322getUnspecifiedD9Ej5fM = Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM();
                    } else {
                        fM6322getUnspecifiedD9Ej5fM = f;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$1$lambda$0((Rect) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function2 = (Function1) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function2 = function1;
                    }
                    if (i12 != 0) {
                        i18 = 0;
                    } else {
                        i18 = i;
                    }
                    if (i15 != 0) {
                        i19 = i18;
                        chatThread3 = chatThread2;
                        modifier2 = companion;
                        function3 = null;
                        function4 = function2;
                    } else {
                        function3 = function0;
                        function4 = function2;
                        i19 = i18;
                        chatThread3 = chatThread2;
                        modifier2 = companion;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    modifier2 = modifier;
                    cardInputUi2 = cardInputUi;
                    chatThread3 = chatThread;
                    fM6322getUnspecifiedD9Ej5fM = f;
                    function4 = function1;
                    i19 = i;
                    function3 = function0;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1463756601, i5, i17, "com.wangzan101.mika.capsule.CapsuleCard (CapsuleCardContent.kt:175)");
                }
                CardInput cardInputInput = CapsuleCards.INSTANCE.input(card);
                String strStopKey = CapsuleCards.INSTANCE.stopKey(card);
                composerStartRestartGroup.startReplaceGroup(-2079160091);
                if (Dp.m6307equalsimpl0(fM6322getUnspecifiedD9Ej5fM, Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM())) {
                    ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                    f2 = fM6322getUnspecifiedD9Ej5fM;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localConfiguration);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    fM6302constructorimpl = Dp.m6302constructorimpl(((Configuration) objConsume).screenHeightDp * 0.58f);
                } else {
                    f2 = fM6322getUnspecifiedD9Ej5fM;
                    fM6302constructorimpl = f2;
                }
                composerStartRestartGroup.endReplaceGroup();
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function4, composerStartRestartGroup, (i5 >> 27) & 14);
                Function1<? super Rect, Unit> function7 = function4;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-header");
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$4$lambda$3(stateRememberUpdatedState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierTestTag, (Function1) objRememberedValue2);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1319568177, true, new CapsuleCardContentKt$CapsuleCard$inputRow$1(cardInputInput, cardInputUi2, actions, strStopKey), composerStartRestartGroup, 54);
                Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(modifier2, CapsuleContentKt.getCapsuleShadowRoom());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                CardInputUi cardInputUi4 = cardInputUi2;
                Modifier modifier4 = modifier2;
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
                if (!z && bitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(352014219);
                    CapsuleCardPartsKt.Zoomed(bitmap, actions, composerStartRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 112));
                    composerStartRestartGroup.endReplaceGroup();
                    composer3 = composerStartRestartGroup;
                } else {
                    if (card instanceof CardView.Detail) {
                        composerStartRestartGroup.startReplaceGroup(352016326);
                        int i23 = (i5 & 112) | 1572864;
                        int i24 = i5 >> 3;
                        int i25 = (i24 & 7168) | i23 | (i24 & 896);
                        int i26 = i17 << 21;
                        composer2 = composerStartRestartGroup;
                        CapsuleCardFramesKt.m7130DetailgNPyAyM((CardView.Detail) card, bitmap, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i25 | (29360128 & i26) | (i26 & 234881024), 0);
                        composer2.endReplaceGroup();
                    } else {
                        composer2 = composerStartRestartGroup;
                        if (card instanceof CardView.Chat) {
                            composer2.startReplaceGroup(352020199);
                            int i27 = ((i5 >> 18) & 112) | 1572864;
                            int i28 = i5 >> 3;
                            int i29 = (i28 & 7168) | i27 | (i28 & 896);
                            int i30 = i17 << 21;
                            CapsuleChatCardKt.m7147ChatCardgNPyAyM((CardView.Chat) card, chatThread3, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i29 | (29360128 & i30) | (i30 & 234881024), 0);
                            composer2.endReplaceGroup();
                        } else if (card instanceof CardView.Kept) {
                            composer3 = composer2;
                            composer3.startReplaceGroup(352024062);
                            CapsuleCardFramesKt.m7131KeptCardjt2gSs((CardView.Kept) card, bitmap, actions, fM6302constructorimpl, modifierOnGloballyPositioned, composer3, ((i5 >> 3) & 896) | (i5 & 112));
                            composer3.endReplaceGroup();
                        } else {
                            composer3 = composer2;
                            composer3.startReplaceGroup(-1972104721);
                            composer3.endReplaceGroup();
                        }
                    }
                    composer3 = composer2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                chatThread4 = chatThread3;
                i20 = i19;
                function5 = function3;
                f3 = f2;
                function6 = function7;
                cardInputUi3 = cardInputUi4;
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier;
                cardInputUi3 = cardInputUi;
                chatThread4 = chatThread;
                f3 = f;
                i20 = i;
                function5 = function0;
                composer3 = composerStartRestartGroup;
                function6 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$6(card, bitmap, z, actions, elapsed, modifier3, cardInputUi3, chatThread4, f3, function6, i20, function5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if ((i2 & 1572864) != 0) {
            if ((i4 & 64) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i5 |= i21;
        }
        i6 = i4 & 128;
        if (i6 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(chatThread)) {
                i7 = 8388608;
            } else {
                i7 = 4194304;
            }
            i5 |= i7;
        }
        i8 = i4 & 256;
        if (i8 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (composerStartRestartGroup.changed(f)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i5 |= i9;
        }
        i10 = i4 & 512;
        if (i10 != 0) {
            i5 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i11 = 536870912;
            } else {
                i11 = 268435456;
            }
            i5 |= i11;
        }
        i12 = i4 & 1024;
        if (i12 != 0) {
            i13 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i13 = i3 | i14;
        } else {
            i13 = i3;
        }
        i15 = i4 & 2048;
        if (i15 != 0) {
            i13 |= 48;
        } else if ((i3 & 48) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i13 |= i16;
        }
        i17 = i13;
        if ((i5 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i22 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if ((i4 & 64) != 0) {
                    cardInputUi2 = new CardInputUi(false, null, null, null, 15, null);
                    i5 &= -3670017;
                } else {
                    cardInputUi2 = cardInputUi;
                }
                if (i6 != 0) {
                    chatThread2 = null;
                } else {
                    chatThread2 = chatThread;
                }
                if (i8 != 0) {
                    fM6322getUnspecifiedD9Ej5fM = Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM();
                } else {
                    fM6322getUnspecifiedD9Ej5fM = f;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$1$lambda$0((Rect) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function2 = (Function1) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function2 = function1;
                }
                if (i12 != 0) {
                    i18 = 0;
                } else {
                    i18 = i;
                }
                if (i15 != 0) {
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                    function3 = null;
                    function4 = function2;
                } else {
                    function3 = function0;
                    function4 = function2;
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                }
            } else {
                if (i22 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if ((i4 & 64) != 0) {
                    cardInputUi2 = new CardInputUi(false, null, null, null, 15, null);
                    i5 &= -3670017;
                } else {
                    cardInputUi2 = cardInputUi;
                }
                if (i6 != 0) {
                    chatThread2 = null;
                } else {
                    chatThread2 = chatThread;
                }
                if (i8 != 0) {
                    fM6322getUnspecifiedD9Ej5fM = Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM();
                } else {
                    fM6322getUnspecifiedD9Ej5fM = f;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$1$lambda$0((Rect) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function2 = (Function1) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function2 = function1;
                }
                if (i12 != 0) {
                    i18 = 0;
                } else {
                    i18 = i;
                }
                if (i15 != 0) {
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                    function3 = null;
                    function4 = function2;
                } else {
                    function3 = function0;
                    function4 = function2;
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1463756601, i5, i17, "com.wangzan101.mika.capsule.CapsuleCard (CapsuleCardContent.kt:175)");
            }
            CardInput cardInputInput2 = CapsuleCards.INSTANCE.input(card);
            String strStopKey2 = CapsuleCards.INSTANCE.stopKey(card);
            composerStartRestartGroup.startReplaceGroup(-2079160091);
            if (Dp.m6307equalsimpl0(fM6322getUnspecifiedD9Ej5fM, Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM())) {
                ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                f2 = fM6322getUnspecifiedD9Ej5fM;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localConfiguration2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fM6302constructorimpl = Dp.m6302constructorimpl(((Configuration) objConsume2).screenHeightDp * 0.58f);
            } else {
                f2 = fM6322getUnspecifiedD9Ej5fM;
                fM6302constructorimpl = f2;
            }
            composerStartRestartGroup.endReplaceGroup();
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function4, composerStartRestartGroup, (i5 >> 27) & 14);
            Function1<? super Rect, Unit> function8 = function4;
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "capsule-header");
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$4$lambda$3(stateRememberUpdatedState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$4$lambda$3(stateRememberUpdatedState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierTestTag2, (Function1) objRememberedValue2);
            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1319568177, true, new CapsuleCardContentKt$CapsuleCard$inputRow$1(cardInputInput2, cardInputUi2, actions, strStopKey2), composerStartRestartGroup, 54);
            Modifier modifierM683padding3ABfNKs2 = PaddingKt.m683padding3ABfNKs(modifier2, CapsuleContentKt.getCapsuleShadowRoom());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            CardInputUi cardInputUi5 = cardInputUi2;
            Modifier modifier5 = modifier2;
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
            if (!z) {
                if (card instanceof CardView.Detail) {
                    composerStartRestartGroup.startReplaceGroup(352016326);
                    int i210 = (i5 & 112) | 1572864;
                    int i211 = i5 >> 3;
                    int i212 = (i211 & 7168) | i210 | (i211 & 896);
                    int i213 = i17 << 21;
                    composer2 = composerStartRestartGroup;
                    CapsuleCardFramesKt.m7130DetailgNPyAyM((CardView.Detail) card, bitmap, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i212 | (29360128 & i213) | (i213 & 234881024), 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    if (card instanceof CardView.Chat) {
                        composer2.startReplaceGroup(352020199);
                        int i214 = ((i5 >> 18) & 112) | 1572864;
                        int i215 = i5 >> 3;
                        int i216 = (i215 & 7168) | i214 | (i215 & 896);
                        int i31 = i17 << 21;
                        CapsuleChatCardKt.m7147ChatCardgNPyAyM((CardView.Chat) card, chatThread3, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i216 | (29360128 & i31) | (i31 & 234881024), 0);
                        composer2.endReplaceGroup();
                    } else if (card instanceof CardView.Kept) {
                        composer3 = composer2;
                        composer3.startReplaceGroup(352024062);
                        CapsuleCardFramesKt.m7131KeptCardjt2gSs((CardView.Kept) card, bitmap, actions, fM6302constructorimpl, modifierOnGloballyPositioned, composer3, ((i5 >> 3) & 896) | (i5 & 112));
                        composer3.endReplaceGroup();
                    } else {
                        composer3 = composer2;
                        composer3.startReplaceGroup(-1972104721);
                        composer3.endReplaceGroup();
                    }
                }
                composer3 = composer2;
            } else {
                if (card instanceof CardView.Detail) {
                    composerStartRestartGroup.startReplaceGroup(352016326);
                    int i217 = (i5 & 112) | 1572864;
                    int i218 = i5 >> 3;
                    int i219 = (i218 & 7168) | i217 | (i218 & 896);
                    int i2110 = i17 << 21;
                    composer2 = composerStartRestartGroup;
                    CapsuleCardFramesKt.m7130DetailgNPyAyM((CardView.Detail) card, bitmap, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i219 | (29360128 & i2110) | (i2110 & 234881024), 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    if (card instanceof CardView.Chat) {
                        composer2.startReplaceGroup(352020199);
                        int i2111 = ((i5 >> 18) & 112) | 1572864;
                        int i2112 = i5 >> 3;
                        int i2113 = (i2112 & 7168) | i2111 | (i2112 & 896);
                        int i32 = i17 << 21;
                        CapsuleChatCardKt.m7147ChatCardgNPyAyM((CardView.Chat) card, chatThread3, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i2113 | (29360128 & i32) | (i32 & 234881024), 0);
                        composer2.endReplaceGroup();
                    } else if (card instanceof CardView.Kept) {
                        composer3 = composer2;
                        composer3.startReplaceGroup(352024062);
                        CapsuleCardFramesKt.m7131KeptCardjt2gSs((CardView.Kept) card, bitmap, actions, fM6302constructorimpl, modifierOnGloballyPositioned, composer3, ((i5 >> 3) & 896) | (i5 & 112));
                        composer3.endReplaceGroup();
                    } else {
                        composer3 = composer2;
                        composer3.startReplaceGroup(-1972104721);
                        composer3.endReplaceGroup();
                    }
                }
                composer3 = composer2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            chatThread4 = chatThread3;
            i20 = i19;
            function5 = function3;
            f3 = f2;
            function6 = function8;
            cardInputUi3 = cardInputUi5;
            modifier3 = modifier5;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i22 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if ((i4 & 64) != 0) {
                    cardInputUi2 = new CardInputUi(false, null, null, null, 15, null);
                    i5 &= -3670017;
                } else {
                    cardInputUi2 = cardInputUi;
                }
                if (i6 != 0) {
                    chatThread2 = null;
                } else {
                    chatThread2 = chatThread;
                }
                if (i8 != 0) {
                    fM6322getUnspecifiedD9Ej5fM = Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM();
                } else {
                    fM6322getUnspecifiedD9Ej5fM = f;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$1$lambda$0((Rect) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function2 = (Function1) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function2 = function1;
                }
                if (i12 != 0) {
                    i18 = 0;
                } else {
                    i18 = i;
                }
                if (i15 != 0) {
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                    function3 = null;
                    function4 = function2;
                } else {
                    function3 = function0;
                    function4 = function2;
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                }
            } else {
                if (i22 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if ((i4 & 64) != 0) {
                    cardInputUi2 = new CardInputUi(false, null, null, null, 15, null);
                    i5 &= -3670017;
                } else {
                    cardInputUi2 = cardInputUi;
                }
                if (i6 != 0) {
                    chatThread2 = null;
                } else {
                    chatThread2 = chatThread;
                }
                if (i8 != 0) {
                    fM6322getUnspecifiedD9Ej5fM = Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM();
                } else {
                    fM6322getUnspecifiedD9Ej5fM = f;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$1$lambda$0((Rect) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function2 = (Function1) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function2 = function1;
                }
                if (i12 != 0) {
                    i18 = 0;
                } else {
                    i18 = i;
                }
                if (i15 != 0) {
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                    function3 = null;
                    function4 = function2;
                } else {
                    function3 = function0;
                    function4 = function2;
                    i19 = i18;
                    chatThread3 = chatThread2;
                    modifier2 = companion;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1463756601, i5, i17, "com.wangzan101.mika.capsule.CapsuleCard (CapsuleCardContent.kt:175)");
            }
            CardInput cardInputInput3 = CapsuleCards.INSTANCE.input(card);
            String strStopKey3 = CapsuleCards.INSTANCE.stopKey(card);
            composerStartRestartGroup.startReplaceGroup(-2079160091);
            if (Dp.m6307equalsimpl0(fM6322getUnspecifiedD9Ej5fM, Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM())) {
                ProvidableCompositionLocal<Configuration> localConfiguration3 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                f2 = fM6322getUnspecifiedD9Ej5fM;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localConfiguration3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fM6302constructorimpl = Dp.m6302constructorimpl(((Configuration) objConsume3).screenHeightDp * 0.58f);
            } else {
                f2 = fM6322getUnspecifiedD9Ej5fM;
                fM6302constructorimpl = f2;
            }
            composerStartRestartGroup.endReplaceGroup();
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function4, composerStartRestartGroup, (i5 >> 27) & 14);
            Function1<? super Rect, Unit> function9 = function4;
            Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "capsule-header");
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$4$lambda$3(stateRememberUpdatedState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$4$lambda$3(stateRememberUpdatedState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierTestTag3, (Function1) objRememberedValue2);
            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1319568177, true, new CapsuleCardContentKt$CapsuleCard$inputRow$1(cardInputInput3, cardInputUi2, actions, strStopKey3), composerStartRestartGroup, 54);
            Modifier modifierM683padding3ABfNKs3 = PaddingKt.m683padding3ABfNKs(modifier2, CapsuleContentKt.getCapsuleShadowRoom());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            CardInputUi cardInputUi6 = cardInputUi2;
            Modifier modifier6 = modifier2;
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
            if (!z) {
                if (card instanceof CardView.Detail) {
                    composerStartRestartGroup.startReplaceGroup(352016326);
                    int i2114 = (i5 & 112) | 1572864;
                    int i2115 = i5 >> 3;
                    int i2116 = (i2115 & 7168) | i2114 | (i2115 & 896);
                    int i2117 = i17 << 21;
                    composer2 = composerStartRestartGroup;
                    CapsuleCardFramesKt.m7130DetailgNPyAyM((CardView.Detail) card, bitmap, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i2116 | (29360128 & i2117) | (i2117 & 234881024), 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    if (card instanceof CardView.Chat) {
                        composer2.startReplaceGroup(352020199);
                        int i2118 = ((i5 >> 18) & 112) | 1572864;
                        int i2119 = i5 >> 3;
                        int i21110 = (i2119 & 7168) | i2118 | (i2119 & 896);
                        int i33 = i17 << 21;
                        CapsuleChatCardKt.m7147ChatCardgNPyAyM((CardView.Chat) card, chatThread3, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i21110 | (29360128 & i33) | (i33 & 234881024), 0);
                        composer2.endReplaceGroup();
                    } else if (card instanceof CardView.Kept) {
                        composer3 = composer2;
                        composer3.startReplaceGroup(352024062);
                        CapsuleCardFramesKt.m7131KeptCardjt2gSs((CardView.Kept) card, bitmap, actions, fM6302constructorimpl, modifierOnGloballyPositioned, composer3, ((i5 >> 3) & 896) | (i5 & 112));
                        composer3.endReplaceGroup();
                    } else {
                        composer3 = composer2;
                        composer3.startReplaceGroup(-1972104721);
                        composer3.endReplaceGroup();
                    }
                }
                composer3 = composer2;
            } else {
                if (card instanceof CardView.Detail) {
                    composerStartRestartGroup.startReplaceGroup(352016326);
                    int i21111 = (i5 & 112) | 1572864;
                    int i21112 = i5 >> 3;
                    int i21113 = (i21112 & 7168) | i21111 | (i21112 & 896);
                    int i21114 = i17 << 21;
                    composer2 = composerStartRestartGroup;
                    CapsuleCardFramesKt.m7130DetailgNPyAyM((CardView.Detail) card, bitmap, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i21113 | (29360128 & i21114) | (i21114 & 234881024), 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    if (card instanceof CardView.Chat) {
                        composer2.startReplaceGroup(352020199);
                        int i21115 = ((i5 >> 18) & 112) | 1572864;
                        int i21116 = i5 >> 3;
                        int i21117 = (i21116 & 7168) | i21115 | (i21116 & 896);
                        int i34 = i17 << 21;
                        CapsuleChatCardKt.m7147ChatCardgNPyAyM((CardView.Chat) card, chatThread3, actions, elapsed, fM6302constructorimpl, modifierOnGloballyPositioned, composableLambdaRememberComposableLambda, i19, function3, composer2, i21117 | (29360128 & i34) | (i34 & 234881024), 0);
                        composer2.endReplaceGroup();
                    } else if (card instanceof CardView.Kept) {
                        composer3 = composer2;
                        composer3.startReplaceGroup(352024062);
                        CapsuleCardFramesKt.m7131KeptCardjt2gSs((CardView.Kept) card, bitmap, actions, fM6302constructorimpl, modifierOnGloballyPositioned, composer3, ((i5 >> 3) & 896) | (i5 & 112));
                        composer3.endReplaceGroup();
                    } else {
                        composer3 = composer2;
                        composer3.startReplaceGroup(-1972104721);
                        composer3.endReplaceGroup();
                    }
                }
                composer3 = composer2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            chatThread4 = chatThread3;
            i20 = i19;
            function5 = function3;
            f3 = f2;
            function6 = function9;
            cardInputUi3 = cardInputUi6;
            modifier3 = modifier6;
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardContentKt.CapsuleCard_wn8IZOc$lambda$6(card, bitmap, z, actions, elapsed, modifier3, cardInputUi3, chatThread4, f3, function6, i20, function5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleCard_wn8IZOc$lambda$4$lambda$3(State state, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        androidx.compose.ui.geometry.Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(c);
        CapsuleCard_wn8IZOc$lambda$2(state).invoke(new Rect((int) rectBoundsInWindow.getLeft(), (int) rectBoundsInWindow.getTop(), (int) rectBoundsInWindow.getRight(), (int) rectBoundsInWindow.getBottom()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x023c  */
    /* JADX WARN: Code duplicated, block: B:104:0x024a  */
    /* JADX WARN: Code duplicated, block: B:107:0x028d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0298  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a  */
    /* JADX WARN: Code duplicated, block: B:80:0x013c  */
    /* JADX WARN: Code duplicated, block: B:83:0x015b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0170  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:95:0x0207  */
    /* JADX WARN: Code duplicated, block: B:98:0x0213  */
    /* JADX WARN: Code duplicated, block: B:99:0x0217  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void OverlayMotion(final boolean z, final Function1<? super Size, TransformOrigin> origin, final Function0<Unit> onClosed, Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        int i4;
        int i5;
        Function0<Unit> function2;
        boolean reduceMotion;
        Object objRememberedValue;
        final Animatable animatable;
        State stateRememberUpdatedState;
        State stateRememberUpdatedState2;
        final State stateRememberUpdatedState3;
        int i6;
        boolean z2;
        boolean zChanged;
        CapsuleCardContentKt$OverlayMotion$2$1 capsuleCardContentKt$OverlayMotion$2$1RememberedValue;
        ?? r3;
        boolean zChangedInstance;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        float f;
        Object objRememberedValue3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-54060716);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(origin) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClosed) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
            }
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            i5 = i3;
            if ((i5 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue3;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-54060716, i5, -1, "com.wangzan101.mika.capsule.OverlayMotion (CapsuleCardContent.kt:208)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    if (reduceMotion) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                animatable = (Animatable) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onClosed, composerStartRestartGroup, (i5 >> 6) & 14);
                stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function2, composerStartRestartGroup, (i5 >> 9) & 14);
                stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(origin, composerStartRestartGroup, (i5 >> 3) & 14);
                Boolean boolValueOf = Boolean.valueOf(z);
                Boolean boolValueOf2 = Boolean.valueOf(reduceMotion);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                i6 = i5 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(stateRememberUpdatedState2) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                capsuleCardContentKt$OverlayMotion$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || capsuleCardContentKt$OverlayMotion$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    r3 = 0;
                    capsuleCardContentKt$OverlayMotion$2$1RememberedValue = new CapsuleCardContentKt$OverlayMotion$2$1(z, reduceMotion, animatable, stateRememberUpdatedState2, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(capsuleCardContentKt$OverlayMotion$2$1RememberedValue);
                } else {
                    r3 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) capsuleCardContentKt$OverlayMotion$2$1RememberedValue, composerStartRestartGroup, i6);
                Modifier.Companion companion = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(stateRememberUpdatedState3);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleCardContentKt.OverlayMotion$lambda$15$lambda$14(animatable, stateRememberUpdatedState3, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(companion, (Function1) objRememberedValue2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r3);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierGraphicsLayer);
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
                content.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 12) & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function2;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0<Unit> function3 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleCardContentKt.OverlayMotion$lambda$17(z, origin, onClosed, function3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function1 = function0;
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        i5 = i3;
        if ((i5 & 9363) == 9362) {
            if (i7 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function0) objRememberedValue3;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-54060716, i5, -1, "com.wangzan101.mika.capsule.OverlayMotion (CapsuleCardContent.kt:208)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                if (reduceMotion) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            animatable = (Animatable) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onClosed, composerStartRestartGroup, (i5 >> 6) & 14);
            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function2, composerStartRestartGroup, (i5 >> 9) & 14);
            stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(origin, composerStartRestartGroup, (i5 >> 3) & 14);
            Boolean boolValueOf3 = Boolean.valueOf(z);
            Boolean boolValueOf4 = Boolean.valueOf(reduceMotion);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            i6 = i5 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChanged = z2 | composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(stateRememberUpdatedState2) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            capsuleCardContentKt$OverlayMotion$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                r3 = 0;
                capsuleCardContentKt$OverlayMotion$2$1RememberedValue = new CapsuleCardContentKt$OverlayMotion$2$1(z, reduceMotion, animatable, stateRememberUpdatedState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardContentKt$OverlayMotion$2$1RememberedValue);
            } else {
                r3 = 0;
                capsuleCardContentKt$OverlayMotion$2$1RememberedValue = new CapsuleCardContentKt$OverlayMotion$2$1(z, reduceMotion, animatable, stateRememberUpdatedState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardContentKt$OverlayMotion$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) capsuleCardContentKt$OverlayMotion$2$1RememberedValue, composerStartRestartGroup, i6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(stateRememberUpdatedState3);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.OverlayMotion$lambda$15$lambda$14(animatable, stateRememberUpdatedState3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.OverlayMotion$lambda$15$lambda$14(animatable, stateRememberUpdatedState3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(companion2, (Function1) objRememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r3);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierGraphicsLayer2);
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
            content.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 12) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        } else {
            if (i7 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function0) objRememberedValue3;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-54060716, i5, -1, "com.wangzan101.mika.capsule.OverlayMotion (CapsuleCardContent.kt:208)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                if (reduceMotion) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            animatable = (Animatable) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onClosed, composerStartRestartGroup, (i5 >> 6) & 14);
            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function2, composerStartRestartGroup, (i5 >> 9) & 14);
            stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(origin, composerStartRestartGroup, (i5 >> 3) & 14);
            Boolean boolValueOf5 = Boolean.valueOf(z);
            Boolean boolValueOf6 = Boolean.valueOf(reduceMotion);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            i6 = i5 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChanged = z2 | composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(stateRememberUpdatedState2) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            capsuleCardContentKt$OverlayMotion$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                r3 = 0;
                capsuleCardContentKt$OverlayMotion$2$1RememberedValue = new CapsuleCardContentKt$OverlayMotion$2$1(z, reduceMotion, animatable, stateRememberUpdatedState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardContentKt$OverlayMotion$2$1RememberedValue);
            } else {
                r3 = 0;
                capsuleCardContentKt$OverlayMotion$2$1RememberedValue = new CapsuleCardContentKt$OverlayMotion$2$1(z, reduceMotion, animatable, stateRememberUpdatedState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardContentKt$OverlayMotion$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf5, boolValueOf6, (Function2) capsuleCardContentKt$OverlayMotion$2$1RememberedValue, composerStartRestartGroup, i6);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(stateRememberUpdatedState3);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.OverlayMotion$lambda$15$lambda$14(animatable, stateRememberUpdatedState3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardContentKt.OverlayMotion$lambda$15$lambda$14(animatable, stateRememberUpdatedState3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierGraphicsLayer3 = GraphicsLayerModifierKt.graphicsLayer(companion3, (Function1) objRememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r3);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierGraphicsLayer3);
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
            content.invoke(composerStartRestartGroup, Integer.valueOf((i5 >> 12) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0 function4 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardContentKt.OverlayMotion$lambda$17(z, origin, onClosed, function4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlayMotion$lambda$15$lambda$14(Animatable animatable, State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float fFloatValue = ((Number) animatable.getValue()).floatValue();
        float f = (0.39999998f * fFloatValue) + CARD_FROM_SCALE;
        graphicsLayer.setScaleX(f);
        graphicsLayer.setScaleY(f);
        graphicsLayer.setAlpha(RangesKt.coerceAtMost(fFloatValue * 2.0f, 1.0f));
        graphicsLayer.mo4035setTransformOrigin__ExYCQ(OverlayMotion$lambda$12(state).invoke(Size.m3658boximpl(graphicsLayer.getSize())).getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    public static final Object runOverlayClose(boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        float fCoerceAtMost;
        if (z) {
            return Unit.INSTANCE;
        }
        MotionDurationScale motionDurationScale = (MotionDurationScale) continuation.get$context().get(MotionDurationScale.INSTANCE);
        if (motionDurationScale != null) {
            Float fBoxFloat = Boxing.boxFloat(motionDurationScale.getScaleFactor());
            float fFloatValue = fBoxFloat.floatValue();
            if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
                fBoxFloat = null;
            }
            if (fBoxFloat != null) {
                fCoerceAtMost = RangesKt.coerceAtMost(fBoxFloat.floatValue(), 10.0f);
            } else {
                fCoerceAtMost = 1.0f;
            }
        } else {
            fCoerceAtMost = 1.0f;
        }
        return TimeoutKt.withTimeoutOrNull(((long) (180 * fCoerceAtMost)) + 500, new AnonymousClass2(function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleCardContentKt$runOverlayClose$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleCardContent.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleCardContentKt$runOverlayClose$2", f = "CapsuleCardContent.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $animate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$animate = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$animate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.$animate;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    public static final Object runOverlayOpen(boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        float fCoerceAtMost;
        if (z) {
            return Unit.INSTANCE;
        }
        MotionDurationScale motionDurationScale = (MotionDurationScale) continuation.get$context().get(MotionDurationScale.INSTANCE);
        if (motionDurationScale != null) {
            Float fBoxFloat = Boxing.boxFloat(motionDurationScale.getScaleFactor());
            float fFloatValue = fBoxFloat.floatValue();
            if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
                fBoxFloat = null;
            }
            if (fBoxFloat != null) {
                fCoerceAtMost = RangesKt.coerceAtMost(fBoxFloat.floatValue(), 10.0f);
            } else {
                fCoerceAtMost = 1.0f;
            }
        } else {
            fCoerceAtMost = 1.0f;
        }
        return TimeoutKt.withTimeoutOrNull(((long) (240 * fCoerceAtMost)) + 500, new C11702(function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleCardContentKt$runOverlayOpen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleCardContent.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleCardContentKt$runOverlayOpen$2", f = "CapsuleCardContent.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
    static final class C11702 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $animate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11702(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C11702> continuation) {
            super(2, continuation);
            this.$animate = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11702(this.$animate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11702) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.$animate;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CapsuleCardScale LocalCapsuleCardScale$lambda$20() {
        return CapsuleCardScale.INSTANCE.getDEFAULT();
    }

    public static final ProvidableCompositionLocal<CapsuleCardScale> getLocalCapsuleCardScale() {
        return LocalCapsuleCardScale;
    }

    public static final Density zoomed(Density density, float f) {
        Intrinsics.checkNotNullParameter(density, "<this>");
        return DensityKt.Density(density.getDensity() * f, density.getFontScale() * f);
    }

    public static final float cardWidth(Composer composer, int i) {
        composer.startReplaceGroup(364553904);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(364553904, i, -1, "com.wangzan101.mika.capsule.cardWidth (CapsuleCardContent.kt:294)");
        }
        ProvidableCompositionLocal<CapsuleCardScale> providableCompositionLocal = LocalCapsuleCardScale;
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd(composer);
        float fM7138widthu2uoSUM = ((CapsuleCardScale) objConsume).m7138widthu2uoSUM(((Configuration) objConsume2).screenWidthDp);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return fM7138widthu2uoSUM;
    }

    private static final Function1<Rect, Unit> CapsuleCard_wn8IZOc$lambda$2(State<? extends Function1<? super Rect, Unit>> state) {
        return (Function1) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> OverlayMotion$lambda$10(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> OverlayMotion$lambda$11(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }

    private static final Function1<Size, TransformOrigin> OverlayMotion$lambda$12(State<? extends Function1<? super Size, TransformOrigin>> state) {
        return (Function1) state.getValue();
    }

    static {
        float f = 16;
        BubbleShape = RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(5), Dp.m6302constructorimpl(f));
        TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(13.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(20), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null);
        Body = textStyle;
        Strong = textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
        Step = new TextStyle(0L, TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(18), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null);
        LocalCapsuleCardScale = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CapsuleCardContentKt.LocalCapsuleCardScale$lambda$20();
            }
        });
    }
}
