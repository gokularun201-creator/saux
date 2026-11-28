package com.wangzan101.mika.ui.components;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: Scrollbar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a9\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\"\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"lazyListScrollbar", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "color", "Landroidx/compose/ui/graphics/Color;", "width", "Landroidx/compose/ui/unit/Dp;", "edge", "lazyListScrollbar-qBIQl6Q", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;JFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "IDLE_MS", "", "THUMB_ALPHA", "", "MIN_THUMB", "F", "app_release", "shown", "", "alpha"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScrollbarKt {
    private static final long IDLE_MS = 900;
    private static final float MIN_THUMB = Dp.m6302constructorimpl(24);
    private static final float THUMB_ALPHA = 0.55f;

    /* JADX INFO: renamed from: lazyListScrollbar-qBIQl6Q, reason: not valid java name */
    public static final Modifier m9165lazyListScrollbarqBIQl6Q(Modifier lazyListScrollbar, final LazyListState state, long j, float f, float f2, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(lazyListScrollbar, "$this$lazyListScrollbar");
        Intrinsics.checkNotNullParameter(state, "state");
        composer.startReplaceGroup(864317233);
        long ink3 = (i2 & 2) != 0 ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : j;
        float fM6302constructorimpl = (i2 & 4) != 0 ? Dp.m6302constructorimpl(3) : f;
        float fM6302constructorimpl2 = (i2 & 8) != 0 ? Dp.m6302constructorimpl(2) : f2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(864317233, i, -1, "com.wangzan101.mika.ui.components.lazyListScrollbar (Scrollbar.kt:33)");
        }
        boolean zIsScrollInProgress = state.isScrollInProgress();
        int totalItemsCount = state.getLayoutInfo().getTotalItemsCount();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        boolean z = true;
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceGroup();
        Boolean boolValueOf = Boolean.valueOf(zIsScrollInProgress);
        Integer numValueOf = Integer.valueOf(totalItemsCount);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(zIsScrollInProgress);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = (Function2) new ScrollbarKt$lazyListScrollbar$1$1(zIsScrollInProgress, mutableState, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(boolValueOf, numValueOf, (Function2) objRememberedValue2, composer, 0);
        final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(lazyListScrollbar_qBIQl6Q$lambda$1(mutableState) ? THUMB_ALPHA : 0.0f, AnimationSpecKt.tween$default(lazyListScrollbar_qBIQl6Q$lambda$1(mutableState) ? 120 : 400, 0, null, 6, null), 0.0f, "scrollbar", null, composer, 3072, 20);
        composer.startReplaceGroup(-1224400529);
        boolean zChanged2 = composer.changed(stateAnimateFloatAsState) | ((((i & 112) ^ 48) > 32 && composer.changed(state)) || (i & 48) == 32) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(fM6302constructorimpl)) || (i & 3072) == 2048) | ((((i & 896) ^ 384) > 256 && composer.changed(ink3)) || (i & 384) == 256);
        if ((((57344 & i) ^ CpioConstants.C_ISBLK) <= 16384 || !composer.changed(fM6302constructorimpl2)) && (i & CpioConstants.C_ISBLK) != 16384) {
            z = false;
        }
        boolean z2 = zChanged2 | z;
        Object objRememberedValue3 = composer.rememberedValue();
        if (z2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            final float f3 = fM6302constructorimpl;
            final long j2 = ink3;
            final float f4 = fM6302constructorimpl2;
            Object obj = new Function1() { // from class: com.wangzan101.mika.ui.components.ScrollbarKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ScrollbarKt.lazyListScrollbar_qBIQl6Q$lambda$7$lambda$6(state, f3, j2, f4, stateAnimateFloatAsState, (ContentDrawScope) obj2);
                }
            };
            composer.updateRememberedValue(obj);
            objRememberedValue3 = obj;
        }
        composer.endReplaceGroup();
        Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent(lazyListScrollbar, (Function1) objRememberedValue3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierDrawWithContent;
    }

    private static final boolean lazyListScrollbar_qBIQl6Q$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lazyListScrollbar_qBIQl6Q$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lazyListScrollbar_qBIQl6Q$lambda$7$lambda$6(LazyListState lazyListState, float f, long j, float f2, State state, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        if (lazyListScrollbar_qBIQl6Q$lambda$4(state) <= 0.0f) {
            return Unit.INSTANCE;
        }
        LazyListLayoutInfo layoutInfo = lazyListState.getLayoutInfo();
        List<LazyListItemInfo> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        if (visibleItemsInfo.isEmpty()) {
            return Unit.INSTANCE;
        }
        float viewportEndOffset = layoutInfo.getViewportEndOffset() - layoutInfo.getViewportStartOffset();
        Iterator<T> it = visibleItemsInfo.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((LazyListItemInfo) it.next()).getSize();
        }
        float size2 = size / visibleItemsInfo.size();
        float totalItemsCount = layoutInfo.getTotalItemsCount() * size2;
        if (viewportEndOffset <= 0.0f || totalItemsCount <= viewportEndOffset + 1.0f) {
            return Unit.INSTANCE;
        }
        float f3 = drawWithContent.mo375toPx0680j_4(f);
        float fCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((viewportEndOffset * viewportEndOffset) / totalItemsCount, drawWithContent.mo375toPx0680j_4(MIN_THUMB)), viewportEndOffset);
        DrawScope.m4394drawRoundRectuAw5IA$default(drawWithContent, j, OffsetKt.Offset((Size.m3670getWidthimpl(drawWithContent.mo4398getSizeNHjbRc()) - f3) - drawWithContent.mo375toPx0680j_4(f2), RangesKt.coerceIn(((lazyListState.getFirstVisibleItemIndex() * size2) + lazyListState.getFirstVisibleItemScrollOffset()) / (totalItemsCount - viewportEndOffset), 0.0f, 1.0f) * (viewportEndOffset - fCoerceAtMost)), SizeKt.Size(f3, fCoerceAtMost), CornerRadiusKt.CornerRadius$default(f3 / 2, 0.0f, 2, null), null, lazyListScrollbar_qBIQl6Q$lambda$4(state), null, 0, 208, null);
        return Unit.INSTANCE;
    }

    private static final float lazyListScrollbar_qBIQl6Q$lambda$4(State<Float> state) {
        return state.getValue().floatValue();
    }
}
