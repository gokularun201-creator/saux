package com.wangzan101.mika.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaMotion;
import com.wangzan101.mika.ui.theme.MikaSize;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;

/* JADX INFO: compiled from: ScrollToBottom.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a&\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u0003H\u0080@¢\u0006\u0002\u0010\u001e\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"ScrollToBottomButton", "", "visible", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "backdrop", "Lcom/wangzan101/mika/ui/components/GlassBackdrop;", "reduceMotion", "buttonSize", "Landroidx/compose/ui/unit/Dp;", "iconSize", "tag", "", "ScrollToBottomButton-1tP8Re8", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/wangzan101/mika/ui/components/GlassBackdrop;ZFFLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "END_OFFSET", "", "PRE_JUMP_ITEM_GAP", "PRE_JUMP_KEEP_ITEMS", "APPROACH_RATE", "", "RAMP_SECONDS", "scrollListToBottom", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/unit/Density;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScrollToBottomKt {
    private static final float APPROACH_RATE = 8.5f;
    private static final int END_OFFSET = 1000000;
    private static final int PRE_JUMP_ITEM_GAP = 25;
    private static final int PRE_JUMP_KEEP_ITEMS = 10;
    private static final float RAMP_SECONDS = 0.07f;

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.components.ScrollToBottomKt$scrollListToBottom$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollToBottom.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.components.ScrollToBottomKt", f = "ScrollToBottom.kt", i = {1, 1}, l = {86, SkinSpec.MAX_SCRIM, TarConstants.SPARSELEN_GNU}, m = "scrollListToBottom", n = {"listState", "density"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScrollToBottomKt.scrollListToBottom(null, null, false, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScrollToBottomButton_1tP8Re8$lambda$0(boolean z, Function0 function0, Modifier modifier, GlassBackdrop glassBackdrop, boolean z2, float f, float f2, String str, int i, int i2, Composer composer, int i3) {
        m9164ScrollToBottomButton1tP8Re8(z, function0, modifier, glassBackdrop, z2, f, f2, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012d A[PHI: r5 r7 r11 r12 r14 r15
  0x012d: PHI (r5v25 int) = (r5v20 int), (r5v19 int), (r5v26 int) binds: [B:114:0x0162, B:99:0x0127, B:100:0x0129] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r7v7 androidx.compose.ui.Modifier) = (r7v3 androidx.compose.ui.Modifier), (r7v2 androidx.compose.ui.Modifier), (r7v2 androidx.compose.ui.Modifier) binds: [B:114:0x0162, B:99:0x0127, B:100:0x0129] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r11v8 com.wangzan101.mika.ui.components.GlassBackdrop) = 
  (r11v3 com.wangzan101.mika.ui.components.GlassBackdrop)
  (r11v2 com.wangzan101.mika.ui.components.GlassBackdrop)
  (r11v2 com.wangzan101.mika.ui.components.GlassBackdrop)
 binds: [B:114:0x0162, B:99:0x0127, B:100:0x0129] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r12v15 boolean) = (r12v7 boolean), (r12v6 boolean), (r12v6 boolean) binds: [B:114:0x0162, B:99:0x0127, B:100:0x0129] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r14v19 float) = (r14v3 float), (r14v2 float), (r14v2 float) binds: [B:114:0x0162, B:99:0x0127, B:100:0x0129] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r15v16 float) = (r15v3 float), (r15v2 float), (r15v2 float) binds: [B:114:0x0162, B:99:0x0127, B:100:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0137  */
    /* JADX WARN: Code duplicated, block: B:106:0x013e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0143  */
    /* JADX WARN: Code duplicated, block: B:111:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x015a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0164  */
    /* JADX WARN: Code duplicated, block: B:118:0x0171  */
    /* JADX WARN: Code duplicated, block: B:121:0x0186  */
    /* JADX WARN: Code duplicated, block: B:122:0x0196  */
    /* JADX WARN: Code duplicated, block: B:124:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:128:0x0254  */
    /* JADX WARN: Code duplicated, block: B:132:0x0263  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x011b  */
    /* JADX INFO: renamed from: ScrollToBottomButton-1tP8Re8, reason: not valid java name */
    public static final void m9164ScrollToBottomButton1tP8Re8(final boolean z, final Function0<Unit> onClick, Modifier modifier, GlassBackdrop glassBackdrop, boolean z2, float f, float f2, String str, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        GlassBackdrop glassBackdrop2;
        int i5;
        boolean reduceMotion;
        int i6;
        float fM9240getIconButtonD9Ej5fM;
        int i7;
        int i8;
        float fM6302constructorimpl;
        int i9;
        int i10;
        int i11;
        final String str2;
        boolean z3;
        int i12;
        EnterTransition enterTransitionPlus;
        ExitTransition exitTransitionPlus;
        final GlassBackdrop glassBackdrop3;
        final Modifier modifier3;
        final float f3;
        final float f4;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-365581323);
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
            i3 |= composerStartRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        int i13 = i2 & 4;
        if (i13 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    glassBackdrop2 = glassBackdrop;
                    if (composerStartRestartGroup.changed(glassBackdrop2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if ((i2 & 16) == 0) {
                        reduceMotion = z2;
                        int i14 = composerStartRestartGroup.changed(reduceMotion) ? 16384 : 8192;
                        i3 |= i14;
                    } else {
                        reduceMotion = z2;
                    }
                    i3 |= i14;
                } else {
                    reduceMotion = z2;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        fM9240getIconButtonD9Ej5fM = f;
                        if (composerStartRestartGroup.changed(fM9240getIconButtonD9Ej5fM)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                        fM6302constructorimpl = f2;
                    } else {
                        fM6302constructorimpl = f2;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                    }
                    i10 = i2 & 128;
                    if (i10 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(str)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 4793491) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                glassBackdrop2 = null;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                            }
                            if (i6 != 0) {
                                fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                            }
                            if (i8 != 0) {
                                fM6302constructorimpl = Dp.m6302constructorimpl(20);
                            }
                            if (i10 != 0) {
                                str2 = "scroll-to-bottom";
                            }
                            final GlassBackdrop glassBackdrop4 = glassBackdrop2;
                            z3 = reduceMotion;
                            final float f5 = fM6302constructorimpl;
                            i12 = i3;
                            final float f6 = fM9240getIconButtonD9Ej5fM;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                            }
                            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                            if (z3) {
                                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                            } else {
                                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                            }
                            if (z3) {
                                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                            } else {
                                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                            }
                            final String str3 = str2;
                            AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                                    invoke(animatedVisibilityScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                                    }
                                    final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f6), str3);
                                    GlassBackdrop glassBackdrop5 = glassBackdrop4;
                                    RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                                    final Function0<Unit> function0 = onClick;
                                    final float f7 = f5;
                                    final MikaColors mikaColors = colors;
                                    SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop5, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                            invoke(boxScope, composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                            Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                            if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                            }
                                            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                            Alignment center = Alignment.INSTANCE.getCenter();
                                            String str4 = strStringResource;
                                            float f8 = f7;
                                            MikaColors mikaColors2 = mikaColors;
                                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str4, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f8), mikaColors2.getInk(), composer3, 6, 0);
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            ComposerKt.sourceInformationMarkerEnd(composer3);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer2, 54), composer2, 3072, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            glassBackdrop3 = glassBackdrop4;
                            modifier3 = modifier2;
                            f3 = f5;
                            f4 = f6;
                            z4 = z3;
                        }
                        str2 = str;
                        final GlassBackdrop glassBackdrop5 = glassBackdrop2;
                        z3 = reduceMotion;
                        final float f7 = fM6302constructorimpl;
                        i12 = i3;
                        final float f8 = fM9240getIconButtonD9Ej5fM;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                        }
                        final MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        if (z3) {
                            enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                        } else {
                            enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                        }
                        if (z3) {
                            exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                        } else {
                            exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                        }
                        final String str4 = str2;
                        AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                                invoke(animatedVisibilityScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                                }
                                final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f8), str4);
                                GlassBackdrop glassBackdrop6 = glassBackdrop5;
                                RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                                final Function0<Unit> function0 = onClick;
                                final float f9 = f7;
                                final MikaColors mikaColors = colors2;
                                SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop6, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                        invoke(boxScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                        Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                        if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                        }
                                        Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                        Alignment center = Alignment.INSTANCE.getCenter();
                                        String str5 = strStringResource;
                                        float f10 = f9;
                                        MikaColors mikaColors2 = mikaColors;
                                        ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str5, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f10), mikaColors2.getInk(), composer3, 6, 0);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer2, 54), composer2, 3072, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        glassBackdrop3 = glassBackdrop5;
                        modifier3 = modifier2;
                        f3 = f7;
                        f4 = f8;
                        z4 = z3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        str2 = str;
                        modifier3 = modifier2;
                        glassBackdrop3 = glassBackdrop2;
                        z4 = reduceMotion;
                        f3 = fM6302constructorimpl;
                        f4 = fM9240getIconButtonD9Ej5fM;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                fM9240getIconButtonD9Ej5fM = f;
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    fM6302constructorimpl = f2;
                } else {
                    fM6302constructorimpl = f2;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i3 & 4793491) == 4793490) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    }
                    final GlassBackdrop glassBackdrop6 = glassBackdrop2;
                    z3 = reduceMotion;
                    final float f9 = fM6302constructorimpl;
                    i12 = i3;
                    final float f10 = fM9240getIconButtonD9Ej5fM;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                    }
                    final MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (z3) {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                    }
                    if (z3) {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                    }
                    final String str5 = str2;
                    AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                            }
                            final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f10), str5);
                            GlassBackdrop glassBackdrop7 = glassBackdrop6;
                            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                            final Function0<Unit> function0 = onClick;
                            final float f11 = f9;
                            final MikaColors mikaColors = colors3;
                            SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop7, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                    invoke(boxScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                    }
                                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                    Alignment center = Alignment.INSTANCE.getCenter();
                                    String str6 = strStringResource;
                                    float f12 = f11;
                                    MikaColors mikaColors2 = mikaColors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str6, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f12), mikaColors2.getInk(), composer3, 6, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    glassBackdrop3 = glassBackdrop6;
                    modifier3 = modifier2;
                    f3 = f9;
                    f4 = f10;
                    z4 = z3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    }
                    final GlassBackdrop glassBackdrop7 = glassBackdrop2;
                    z3 = reduceMotion;
                    final float f11 = fM6302constructorimpl;
                    i12 = i3;
                    final float f12 = fM9240getIconButtonD9Ej5fM;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                    }
                    final MikaColors colors4 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (z3) {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                    }
                    if (z3) {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                    }
                    final String str6 = str2;
                    AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                            }
                            final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f12), str6);
                            GlassBackdrop glassBackdrop8 = glassBackdrop7;
                            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                            final Function0<Unit> function0 = onClick;
                            final float f13 = f11;
                            final MikaColors mikaColors = colors4;
                            SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop8, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                    invoke(boxScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                    }
                                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                    Alignment center = Alignment.INSTANCE.getCenter();
                                    String str7 = strStringResource;
                                    float f14 = f13;
                                    MikaColors mikaColors2 = mikaColors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str7, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f14), mikaColors2.getInk(), composer3, 6, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    glassBackdrop3 = glassBackdrop7;
                    modifier3 = modifier2;
                    f3 = f11;
                    f4 = f12;
                    z4 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            glassBackdrop2 = glassBackdrop;
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if ((i2 & 16) == 0) {
                    reduceMotion = z2;
                    if (composerStartRestartGroup.changed(reduceMotion)) {
                    }
                    i3 |= i14;
                } else {
                    reduceMotion = z2;
                }
                i3 |= i14;
            } else {
                reduceMotion = z2;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    fM9240getIconButtonD9Ej5fM = f;
                    if (composerStartRestartGroup.changed(fM9240getIconButtonD9Ej5fM)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    fM6302constructorimpl = f2;
                } else {
                    fM6302constructorimpl = f2;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i3 & 4793491) == 4793490) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    }
                    final GlassBackdrop glassBackdrop8 = glassBackdrop2;
                    z3 = reduceMotion;
                    final float f13 = fM6302constructorimpl;
                    i12 = i3;
                    final float f14 = fM9240getIconButtonD9Ej5fM;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                    }
                    final MikaColors colors5 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (z3) {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                    }
                    if (z3) {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                    }
                    final String str7 = str2;
                    AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                            }
                            final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f14), str7);
                            GlassBackdrop glassBackdrop9 = glassBackdrop8;
                            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                            final Function0<Unit> function0 = onClick;
                            final float f15 = f13;
                            final MikaColors mikaColors = colors5;
                            SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop9, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                    invoke(boxScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                    }
                                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                    Alignment center = Alignment.INSTANCE.getCenter();
                                    String str8 = strStringResource;
                                    float f16 = f15;
                                    MikaColors mikaColors2 = mikaColors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str8, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f16), mikaColors2.getInk(), composer3, 6, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    glassBackdrop3 = glassBackdrop8;
                    modifier3 = modifier2;
                    f3 = f13;
                    f4 = f14;
                    z4 = z3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    }
                    final GlassBackdrop glassBackdrop9 = glassBackdrop2;
                    z3 = reduceMotion;
                    final float f15 = fM6302constructorimpl;
                    i12 = i3;
                    final float f16 = fM9240getIconButtonD9Ej5fM;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                    }
                    final MikaColors colors6 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (z3) {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                    }
                    if (z3) {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                    }
                    final String str8 = str2;
                    AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                            }
                            final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f16), str8);
                            GlassBackdrop glassBackdrop10 = glassBackdrop9;
                            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                            final Function0<Unit> function0 = onClick;
                            final float f17 = f15;
                            final MikaColors mikaColors = colors6;
                            SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop10, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                    invoke(boxScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                    }
                                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                    Alignment center = Alignment.INSTANCE.getCenter();
                                    String str9 = strStringResource;
                                    float f18 = f17;
                                    MikaColors mikaColors2 = mikaColors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str9, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f18), mikaColors2.getInk(), composer3, 6, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    glassBackdrop3 = glassBackdrop9;
                    modifier3 = modifier2;
                    f3 = f15;
                    f4 = f16;
                    z4 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            fM9240getIconButtonD9Ej5fM = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                fM6302constructorimpl = f2;
            } else {
                fM6302constructorimpl = f2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 4793491) == 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                }
                final GlassBackdrop glassBackdrop10 = glassBackdrop2;
                z3 = reduceMotion;
                final float f17 = fM6302constructorimpl;
                i12 = i3;
                final float f18 = fM9240getIconButtonD9Ej5fM;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                }
                final MikaColors colors7 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (z3) {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                }
                if (z3) {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                }
                final String str9 = str2;
                AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                        invoke(animatedVisibilityScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                        }
                        final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f18), str9);
                        GlassBackdrop glassBackdrop11 = glassBackdrop10;
                        RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                        final Function0<Unit> function0 = onClick;
                        final float f19 = f17;
                        final MikaColors mikaColors = colors7;
                        SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop11, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                invoke(boxScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                }
                                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                String str10 = strStringResource;
                                float f110 = f19;
                                MikaColors mikaColors2 = mikaColors;
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str10, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f110), mikaColors2.getInk(), composer3, 6, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                glassBackdrop3 = glassBackdrop10;
                modifier3 = modifier2;
                f3 = f17;
                f4 = f18;
                z4 = z3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                }
                final GlassBackdrop glassBackdrop11 = glassBackdrop2;
                z3 = reduceMotion;
                final float f19 = fM6302constructorimpl;
                i12 = i3;
                final float f110 = fM9240getIconButtonD9Ej5fM;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                }
                final MikaColors colors8 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (z3) {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                }
                if (z3) {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                }
                final String str10 = str2;
                AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                        invoke(animatedVisibilityScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                        }
                        final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f110), str10);
                        GlassBackdrop glassBackdrop12 = glassBackdrop11;
                        RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                        final Function0<Unit> function0 = onClick;
                        final float f111 = f19;
                        final MikaColors mikaColors = colors8;
                        SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop12, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                invoke(boxScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                }
                                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                String str11 = strStringResource;
                                float f112 = f111;
                                MikaColors mikaColors2 = mikaColors;
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str11, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f112), mikaColors2.getInk(), composer3, 6, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                glassBackdrop3 = glassBackdrop11;
                modifier3 = modifier2;
                f3 = f19;
                f4 = f110;
                z4 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                glassBackdrop2 = glassBackdrop;
                if (composerStartRestartGroup.changed(glassBackdrop2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if ((i2 & 16) == 0) {
                    reduceMotion = z2;
                    if (composerStartRestartGroup.changed(reduceMotion)) {
                    }
                    i3 |= i14;
                } else {
                    reduceMotion = z2;
                }
                i3 |= i14;
            } else {
                reduceMotion = z2;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    fM9240getIconButtonD9Ej5fM = f;
                    if (composerStartRestartGroup.changed(fM9240getIconButtonD9Ej5fM)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    fM6302constructorimpl = f2;
                } else {
                    fM6302constructorimpl = f2;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i3 & 4793491) == 4793490) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    }
                    final GlassBackdrop glassBackdrop12 = glassBackdrop2;
                    z3 = reduceMotion;
                    final float f111 = fM6302constructorimpl;
                    i12 = i3;
                    final float f112 = fM9240getIconButtonD9Ej5fM;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                    }
                    final MikaColors colors9 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (z3) {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                    }
                    if (z3) {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                    }
                    final String str11 = str2;
                    AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                            }
                            final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f112), str11);
                            GlassBackdrop glassBackdrop13 = glassBackdrop12;
                            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                            final Function0<Unit> function0 = onClick;
                            final float f113 = f111;
                            final MikaColors mikaColors = colors9;
                            SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop13, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                    invoke(boxScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                    }
                                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                    Alignment center = Alignment.INSTANCE.getCenter();
                                    String str12 = strStringResource;
                                    float f114 = f113;
                                    MikaColors mikaColors2 = mikaColors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str12, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f114), mikaColors2.getInk(), composer3, 6, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    glassBackdrop3 = glassBackdrop12;
                    modifier3 = modifier2;
                    f3 = f111;
                    f4 = f112;
                    z4 = z3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            glassBackdrop2 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(20);
                        }
                        if (i10 != 0) {
                            str2 = "scroll-to-bottom";
                        } else {
                            str2 = str;
                        }
                    }
                    final GlassBackdrop glassBackdrop13 = glassBackdrop2;
                    z3 = reduceMotion;
                    final float f113 = fM6302constructorimpl;
                    i12 = i3;
                    final float f114 = fM9240getIconButtonD9Ej5fM;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                    }
                    final MikaColors colors10 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (z3) {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                    }
                    if (z3) {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                    } else {
                        exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                    }
                    final String str12 = str2;
                    AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                            }
                            final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f114), str12);
                            GlassBackdrop glassBackdrop14 = glassBackdrop13;
                            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                            final Function0<Unit> function0 = onClick;
                            final float f115 = f113;
                            final MikaColors mikaColors = colors10;
                            SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop14, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                    invoke(boxScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                    }
                                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                    Alignment center = Alignment.INSTANCE.getCenter();
                                    String str13 = strStringResource;
                                    float f116 = f115;
                                    MikaColors mikaColors2 = mikaColors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str13, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f116), mikaColors2.getInk(), composer3, 6, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    glassBackdrop3 = glassBackdrop13;
                    modifier3 = modifier2;
                    f3 = f113;
                    f4 = f114;
                    z4 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            fM9240getIconButtonD9Ej5fM = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                fM6302constructorimpl = f2;
            } else {
                fM6302constructorimpl = f2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 4793491) == 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                }
                final GlassBackdrop glassBackdrop14 = glassBackdrop2;
                z3 = reduceMotion;
                final float f115 = fM6302constructorimpl;
                i12 = i3;
                final float f116 = fM9240getIconButtonD9Ej5fM;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                }
                final MikaColors colors11 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (z3) {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                }
                if (z3) {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                }
                final String str13 = str2;
                AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                        invoke(animatedVisibilityScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                        }
                        final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f116), str13);
                        GlassBackdrop glassBackdrop15 = glassBackdrop14;
                        RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                        final Function0<Unit> function0 = onClick;
                        final float f117 = f115;
                        final MikaColors mikaColors = colors11;
                        SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop15, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                invoke(boxScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                }
                                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                String str14 = strStringResource;
                                float f118 = f117;
                                MikaColors mikaColors2 = mikaColors;
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str14, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f118), mikaColors2.getInk(), composer3, 6, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                glassBackdrop3 = glassBackdrop14;
                modifier3 = modifier2;
                f3 = f115;
                f4 = f116;
                z4 = z3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                }
                final GlassBackdrop glassBackdrop15 = glassBackdrop2;
                z3 = reduceMotion;
                final float f117 = fM6302constructorimpl;
                i12 = i3;
                final float f118 = fM9240getIconButtonD9Ej5fM;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                }
                final MikaColors colors12 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (z3) {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                }
                if (z3) {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                }
                final String str14 = str2;
                AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                        invoke(animatedVisibilityScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                        }
                        final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f118), str14);
                        GlassBackdrop glassBackdrop16 = glassBackdrop15;
                        RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                        final Function0<Unit> function0 = onClick;
                        final float f119 = f117;
                        final MikaColors mikaColors = colors12;
                        SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop16, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                invoke(boxScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                }
                                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                String str15 = strStringResource;
                                float f1110 = f119;
                                MikaColors mikaColors2 = mikaColors;
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str15, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1110), mikaColors2.getInk(), composer3, 6, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                glassBackdrop3 = glassBackdrop15;
                modifier3 = modifier2;
                f3 = f117;
                f4 = f118;
                z4 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        glassBackdrop2 = glassBackdrop;
        if ((i & CpioConstants.C_ISBLK) == 0) {
            if ((i2 & 16) == 0) {
                reduceMotion = z2;
                if (composerStartRestartGroup.changed(reduceMotion)) {
                }
                i3 |= i14;
            } else {
                reduceMotion = z2;
            }
            i3 |= i14;
        } else {
            reduceMotion = z2;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                fM9240getIconButtonD9Ej5fM = f;
                if (composerStartRestartGroup.changed(fM9240getIconButtonD9Ej5fM)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                fM6302constructorimpl = f2;
            } else {
                fM6302constructorimpl = f2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 4793491) == 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                }
                final GlassBackdrop glassBackdrop16 = glassBackdrop2;
                z3 = reduceMotion;
                final float f119 = fM6302constructorimpl;
                i12 = i3;
                final float f1110 = fM9240getIconButtonD9Ej5fM;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                }
                final MikaColors colors13 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (z3) {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                }
                if (z3) {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                }
                final String str15 = str2;
                AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                        invoke(animatedVisibilityScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                        }
                        final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1110), str15);
                        GlassBackdrop glassBackdrop17 = glassBackdrop16;
                        RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                        final Function0<Unit> function0 = onClick;
                        final float f1111 = f119;
                        final MikaColors mikaColors = colors13;
                        SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop17, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                invoke(boxScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                }
                                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                String str16 = strStringResource;
                                float f1112 = f1111;
                                MikaColors mikaColors2 = mikaColors;
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str16, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1112), mikaColors2.getInk(), composer3, 6, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                glassBackdrop3 = glassBackdrop16;
                modifier3 = modifier2;
                f3 = f119;
                f4 = f1110;
                z4 = z3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        glassBackdrop2 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM6302constructorimpl = Dp.m6302constructorimpl(20);
                    }
                    if (i10 != 0) {
                        str2 = "scroll-to-bottom";
                    } else {
                        str2 = str;
                    }
                }
                final GlassBackdrop glassBackdrop17 = glassBackdrop2;
                z3 = reduceMotion;
                final float f1111 = fM6302constructorimpl;
                i12 = i3;
                final float f1112 = fM9240getIconButtonD9Ej5fM;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
                }
                final MikaColors colors14 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (z3) {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
                }
                if (z3) {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
                } else {
                    exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
                }
                final String str16 = str2;
                AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                        invoke(animatedVisibilityScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                        }
                        final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1112), str16);
                        GlassBackdrop glassBackdrop18 = glassBackdrop17;
                        RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                        final Function0<Unit> function0 = onClick;
                        final float f1113 = f1111;
                        final MikaColors mikaColors = colors14;
                        SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop18, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                                invoke(boxScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                                }
                                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                String str17 = strStringResource;
                                float f1114 = f1113;
                                MikaColors mikaColors2 = mikaColors;
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str17, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1114), mikaColors2.getInk(), composer3, 6, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                glassBackdrop3 = glassBackdrop17;
                modifier3 = modifier2;
                f3 = f1111;
                f4 = f1112;
                z4 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        fM9240getIconButtonD9Ej5fM = f;
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            fM6302constructorimpl = f2;
        } else {
            fM6302constructorimpl = f2;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(fM6302constructorimpl)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
        }
        i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(str)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        if ((i3 & 4793491) == 4793490) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    glassBackdrop2 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                }
                if (i8 != 0) {
                    fM6302constructorimpl = Dp.m6302constructorimpl(20);
                }
                if (i10 != 0) {
                    str2 = "scroll-to-bottom";
                } else {
                    str2 = str;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    glassBackdrop2 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                }
                if (i8 != 0) {
                    fM6302constructorimpl = Dp.m6302constructorimpl(20);
                }
                if (i10 != 0) {
                    str2 = "scroll-to-bottom";
                } else {
                    str2 = str;
                }
            }
            final GlassBackdrop glassBackdrop18 = glassBackdrop2;
            z3 = reduceMotion;
            final float f1113 = fM6302constructorimpl;
            i12 = i3;
            final float f1114 = fM9240getIconButtonD9Ej5fM;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
            }
            final MikaColors colors15 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (z3) {
                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
            } else {
                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
            }
            if (z3) {
                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
            } else {
                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
            }
            final String str17 = str2;
            AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                    invoke(animatedVisibilityScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                    }
                    final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1114), str17);
                    GlassBackdrop glassBackdrop19 = glassBackdrop18;
                    RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                    final Function0<Unit> function0 = onClick;
                    final float f1115 = f1113;
                    final MikaColors mikaColors = colors15;
                    SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop19, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                            invoke(boxScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                            Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                            if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                            }
                            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            String str18 = strStringResource;
                            float f1116 = f1115;
                            MikaColors mikaColors2 = mikaColors;
                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str18, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1116), mikaColors2.getInk(), composer3, 6, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            glassBackdrop3 = glassBackdrop18;
            modifier3 = modifier2;
            f3 = f1113;
            f4 = f1114;
            z4 = z3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    glassBackdrop2 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                }
                if (i8 != 0) {
                    fM6302constructorimpl = Dp.m6302constructorimpl(20);
                }
                if (i10 != 0) {
                    str2 = "scroll-to-bottom";
                } else {
                    str2 = str;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    glassBackdrop2 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    fM9240getIconButtonD9Ej5fM = MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM();
                }
                if (i8 != 0) {
                    fM6302constructorimpl = Dp.m6302constructorimpl(20);
                }
                if (i10 != 0) {
                    str2 = "scroll-to-bottom";
                } else {
                    str2 = str;
                }
            }
            final GlassBackdrop glassBackdrop19 = glassBackdrop2;
            z3 = reduceMotion;
            final float f1115 = fM6302constructorimpl;
            i12 = i3;
            final float f1116 = fM9240getIconButtonD9Ej5fM;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-365581323, i12, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton (ScrollToBottom.kt:45)");
            }
            final MikaColors colors16 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (z3) {
                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null);
            } else {
                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m76scaleInL8ZKhE$default(AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), 0.85f, 0L, 4, null));
            }
            if (z3) {
                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null);
            } else {
                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.m78scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.85f, 0L, 4, null));
            }
            final String str18 = str2;
            AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(981505053, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                    invoke(animatedVisibilityScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i15) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(981505053, i15, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous> (ScrollToBottom.kt:53)");
                    }
                    final String strStringResource = StringResources_androidKt.stringResource(R.string.chat_scroll_to_bottom, composer2, 0);
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1116), str18);
                    GlassBackdrop glassBackdrop110 = glassBackdrop19;
                    RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                    final Function0<Unit> function0 = onClick;
                    final float f1117 = f1115;
                    final MikaColors mikaColors = colors16;
                    SurfacesKt.GlassSurface(modifierTestTag, glassBackdrop110, circleShape, ComposableLambdaKt.rememberComposableLambda(2103607589, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$ScrollToBottomButton$1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                            invoke(boxScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxScope GlassSurface, Composer composer3, int i16) {
                            Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
                            if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2103607589, i16, -1, "com.wangzan101.mika.ui.components.ScrollToBottomButton.<anonymous>.<anonymous> (ScrollToBottom.kt:59)");
                            }
                            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), false, strStringResource, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            String str19 = strStringResource;
                            float f1118 = f1117;
                            MikaColors mikaColors2 = mikaColors;
                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM271clickableXHw0xAI$default);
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
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getDown(), str19, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, f1118), mikaColors2.getInk(), composer3, 6, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i12 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i12 >> 3) & 112), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            glassBackdrop3 = glassBackdrop19;
            modifier3 = modifier2;
            f3 = f1115;
            f4 = f1116;
            z4 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ScrollToBottomKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScrollToBottomKt.ScrollToBottomButton_1tP8Re8$lambda$0(z, onClick, modifier3, glassBackdrop3, z4, f4, f3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object scrollListToBottom(LazyListState lazyListState, Density density, boolean z, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LazyListLayoutInfo layoutInfo = lazyListState.getLayoutInfo();
            int totalItemsCount = layoutInfo.getTotalItemsCount();
            int i2 = totalItemsCount - 1;
            if (i2 < 0 || !lazyListState.getCanScrollForward()) {
                return Unit.INSTANCE;
            }
            if (z) {
                anonymousClass1.label = 1;
                if (lazyListState.scrollToItem(i2, 1000000, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull((List) layoutInfo.getVisibleItemsInfo());
            if (i2 - (lazyListItemInfo != null ? lazyListItemInfo.getIndex() : 0) > 25) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast(totalItemsCount - 11, 0);
                anonymousClass1.L$0 = lazyListState;
                anonymousClass1.L$1 = density;
                anonymousClass1.label = 2;
                if (LazyListState.scrollToItem$default(lazyListState, iCoerceAtLeast, 0, anonymousClass1, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            anonymousClass2 = new AnonymousClass2(lazyListState, density.mo375toPx0680j_4(Dp.m6302constructorimpl(UnixStat.DEFAULT_FILE_PERM)), density.mo375toPx0680j_4(Dp.m6302constructorimpl(9000)), null);
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 3;
            if (ScrollableState.scroll$default(lazyListState, null, anonymousClass2, anonymousClass1, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i == 2) {
                Density density2 = (Density) anonymousClass1.L$1;
                LazyListState lazyListState2 = (LazyListState) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                density = density2;
                lazyListState = lazyListState2;
                anonymousClass2 = new AnonymousClass2(lazyListState, density.mo375toPx0680j_4(Dp.m6302constructorimpl(UnixStat.DEFAULT_FILE_PERM)), density.mo375toPx0680j_4(Dp.m6302constructorimpl(9000)), null);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                if (ScrollableState.scroll$default(lazyListState, null, anonymousClass2, anonymousClass1, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.components.ScrollToBottomKt$scrollListToBottom$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollToBottom.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.components.ScrollToBottomKt$scrollListToBottom$2", f = "ScrollToBottom.kt", i = {0, 1, 1, 1}, l = {97, 100}, m = "invokeSuspend", n = {"$this$scroll", "$this$scroll", "lastNanos", "elapsed"}, s = {"L$0", "L$0", "J$0", "F$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ float $maxSpeedPx;
        final /* synthetic */ float $minSpeedPx;
        float F$0;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LazyListState lazyListState, float f, float f2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$listState = lazyListState;
            this.$minSpeedPx = f;
            this.$maxSpeedPx = f2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invokeSuspend$lambda$0(long j) {
            return j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invokeSuspend$lambda$1(long j) {
            return j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$listState, this.$minSpeedPx, this.$maxSpeedPx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0071 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0097  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:33:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f8 A[LOOP:1: B:35:0x00f2->B:37:0x00f8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:40:0x010f  */
        /* JADX WARN: Code duplicated, block: B:41:0x011f  */
        /* JADX WARN: Code duplicated, block: B:43:0x0122  */
        /* JADX WARN: Code duplicated, block: B:46:0x013c  */
        /* JADX WARN: Code duplicated, block: B:53:0x0174  */
        /* JADX WARN: Code duplicated, block: B:59:0x00be A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006f -> B:19:0x0072). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 389
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.ui.components.ScrollToBottomKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
