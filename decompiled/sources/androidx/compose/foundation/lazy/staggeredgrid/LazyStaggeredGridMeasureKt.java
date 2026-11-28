package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b\u001a5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\n0\u000e¢\u0006\u0002\b\u000fH\u0083\b¢\u0006\u0002\u0010\u0010\u001aR\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0001H\u0083\b\u001a;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001dH\u0002¢\u0006\u0002\u0010$\u001a\u001c\u0010%\u001a\u00020\u0005*\u00020\u00142\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0003H\u0002\u001a7\u0010(\u001a\u00020\u0005\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00122\b\b\u0002\u0010)\u001a\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\b\u001a\u001c\u0010+\u001a\u00020\u0003*\u00020\u00142\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0002\u001a+\u0010.\u001a\u00020\u0005*\u00020/2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\bø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\f\u00102\u001a\u00020\u0003*\u00020 H\u0002\u001a2\u00103\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u001d2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b¢\u0006\u0002\u00104\u001a\u0016\u00105\u001a\u00020\u0003*\u00020 2\b\b\u0002\u00106\u001a\u00020\u0003H\u0000\u001a\u001e\u00107\u001a\u00020\u0003*\u00020 2\u0006\u00108\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a,\u0010;\u001a\u00020<*\u00020\u00142\u0006\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020\u0001H\u0003\u001a\u008c\u0001\u0010A\u001a\u00020<*\u00020\f2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0001ø\u0001\u0000¢\u0006\u0004\bW\u0010X\u001a\u0014\u0010Y\u001a\u00020\u0005*\u00020 2\u0006\u0010Z\u001a\u00020\u0003H\u0002\u001a!\u0010[\u001a\u00020 *\u00020 2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\\"}, d2 = {"DebugLoggingEnabled", "", "Unset", "", "debugLog", "", "message", "Lkotlin/Function0;", "", "withDebugLogging", ExifInterface.GPS_DIRECTION_TRUE, "scope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "calculateExtraItems", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "position", "filter", "Lkotlin/ParameterName;", "name", "itemIndex", "beforeVisibleBounds", "calculateVisibleItems", "measuredItems", "", "Lkotlin/collections/ArrayDeque;", "itemScrollOffsets", "", "mainAxisLayoutSize", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[II)Ljava/util/List;", "debugRender", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "ensureIndicesInRange", "indices", "itemCount", "fastForEach", "reverse", "action", "findPreviousItemIndex", "item", "lane", "forEach", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "forEach-nIS5qE8", "(JLkotlin/jvm/functions/Function1;)V", "indexOfMaxValue", "indexOfMinBy", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "indexOfMinValue", "minBound", "maxInRange", "indexRange", "maxInRange-jy6DScQ", "([IJ)I", "measure", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "initialScrollDelta", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "measureStaggeredGrid", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "reverseLayout", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "measureStaggeredGrid-XtK8cYQ", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "offsetBy", "delta", "transform", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    private static final void debugLog(Function0<String> function0) {
    }

    private static final <T> T withDebugLogging(LazyLayoutMeasureScope lazyLayoutMeasureScope, Function1<? super LazyLayoutMeasureScope, ? extends T> function1) {
        return function1.invoke(lazyLayoutMeasureScope);
    }

    private static final String debugRender(ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr) {
        return "";
    }

    /* JADX INFO: renamed from: measureStaggeredGrid-XtK8cYQ, reason: not valid java name */
    public static final LazyStaggeredGridMeasureResult m894measureStaggeredGridXtK8cYQ(LazyLayoutMeasureScope lazyLayoutMeasureScope, LazyStaggeredGridState lazyStaggeredGridState, List<Integer> list, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyStaggeredGridSlots lazyStaggeredGridSlots, long j, boolean z, boolean z2, long j2, int i, int i2, int i3, int i4, CoroutineScope coroutineScope, GraphicsContext graphicsContext) {
        int i5;
        int iM893maxInRangejy6DScQ;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = new LazyStaggeredGridMeasureContext(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j, z, lazyLayoutMeasureScope, i, j2, i3, i4, z2, i2, coroutineScope, graphicsContext, null);
        int[] iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyStaggeredGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyStaggeredGridItemProvider, lazyStaggeredGridState.getScrollPosition().getIndices());
        int[] scrollOffsets = lazyStaggeredGridState.getScrollPosition().getScrollOffsets();
        if (iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            lazyStaggeredGridMeasureContext.getLaneInfo().reset();
            int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr = new int[laneCount];
            int i6 = 0;
            while (i6 < laneCount) {
                if (i6 >= iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length || (iM893maxInRangejy6DScQ = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release[i6]) == -1) {
                    iM893maxInRangejy6DScQ = i6 == 0 ? 0 : m893maxInRangejy6DScQ(iArr, SpanRange.m904constructorimpl(0, i6)) + 1;
                }
                iArr[i6] = iM893maxInRangejy6DScQ;
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[i6], i6);
                i6++;
            }
            iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = iArr;
        }
        if (scrollOffsets.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            int laneCount2 = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr2 = new int[laneCount2];
            int i7 = 0;
            while (i7 < laneCount2) {
                if (i7 < scrollOffsets.length) {
                    i5 = scrollOffsets[i7];
                } else {
                    i5 = i7 == 0 ? 0 : iArr2[i7 - 1];
                }
                iArr2[i7] = i5;
                i7++;
            }
            scrollOffsets = iArr2;
        }
        return measure(lazyStaggeredGridMeasureContext, Math.round(lazyStaggeredGridState.getScrollToBeConsumed()), iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, scrollOffsets, true);
    }

    /* JADX WARN: Code duplicated, block: B:357:0x077a  */
    private static final LazyStaggeredGridMeasureResult measure(final LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int[] iArr, int[] iArr2, boolean z) {
        int iIndexOf;
        int i2;
        int i3;
        int i4;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5;
        int i5;
        int iM6272constrainWidthK40F9xA;
        int iM6254getMaxHeightimpl;
        int[] iArr6;
        List listEmptyList;
        int iM6271constrainHeightK40F9xA;
        boolean z2;
        boolean z3;
        boolean z4;
        int[] iArr7;
        List<Integer> list;
        int i6;
        boolean z5;
        boolean z6;
        int i7;
        int[] gaps;
        int i8;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
        int i9 = i;
        LazyLayoutMeasureScope measureScope = lazyStaggeredGridMeasureContext.getMeasureScope();
        int itemCount = lazyStaggeredGridMeasureContext.getItemProvider().getItemCount();
        if (itemCount <= 0 || lazyStaggeredGridMeasureContext.getLaneCount() == 0) {
            int iM6257getMinWidthimpl = Constraints.m6257getMinWidthimpl(lazyStaggeredGridMeasureContext.getConstraints());
            int iM6256getMinHeightimpl = Constraints.m6256getMinHeightimpl(lazyStaggeredGridMeasureContext.getConstraints());
            lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation_release().onMeasured(0, iM6257getMinWidthimpl, iM6256getMinHeightimpl, new ArrayList(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider().getKeyIndexMap(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext.getIsVertical(), false, lazyStaggeredGridMeasureContext.getLaneCount(), false, 0, 0, lazyStaggeredGridMeasureContext.getCoroutineScope(), lazyStaggeredGridMeasureContext.getGraphicsContext());
            long jM848getMinSizeToFitDisappearingItemsYbymL2g = lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation_release().m848getMinSizeToFitDisappearingItemsYbymL2g();
            if (!IntSize.m6470equalsimpl0(jM848getMinSizeToFitDisappearingItemsYbymL2g, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
                iM6257getMinWidthimpl = ConstraintsKt.m6272constrainWidthK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), IntSize.m6472getWidthimpl(jM848getMinSizeToFitDisappearingItemsYbymL2g));
                iM6256getMinHeightimpl = ConstraintsKt.m6271constrainHeightK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), IntSize.m6471getHeightimpl(jM848getMinSizeToFitDisappearingItemsYbymL2g));
            }
            return new LazyStaggeredGridMeasureResult(iArr, iArr2, 0.0f, MeasureScope.layout$default(measureScope, iM6257getMinWidthimpl, iM6256getMinHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }
            }, 4, null), false, lazyStaggeredGridMeasureContext.getIsVertical(), false, lazyStaggeredGridMeasureContext.getResolvedSlots(), lazyStaggeredGridMeasureContext.getItemProvider().getSpanProvider(), measureScope, itemCount, CollectionsKt.emptyList(), IntSizeKt.IntSize(Constraints.m6257getMinWidthimpl(lazyStaggeredGridMeasureContext.getConstraints()), Constraints.m6256getMinHeightimpl(lazyStaggeredGridMeasureContext.getConstraints())), -lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), lazyStaggeredGridMeasureContext.getCoroutineScope(), null);
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        String str = "copyOf(this, size)";
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, size)");
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(this, size)");
        ensureIndicesInRange(lazyStaggeredGridMeasureContext2, iArrCopyOf, itemCount);
        offsetBy(iArrCopyOf2, -i9);
        int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[laneCount];
        for (int i10 = 0; i10 < laneCount; i10++) {
            arrayDequeArr[i10] = new ArrayDeque(16);
        }
        offsetBy(iArrCopyOf2, -lazyStaggeredGridMeasureContext.getBeforeContentPadding());
        boolean z7 = false;
        while (true) {
            if (!measure$lambda$41$hasSpaceBeforeFirst(iArrCopyOf, iArrCopyOf2, lazyStaggeredGridMeasureContext2)) {
                iIndexOf = -1;
                break;
            }
            iIndexOf = indexOfMaxValue(iArrCopyOf);
            int i11 = iArrCopyOf[iIndexOf];
            int length = iArrCopyOf2.length;
            for (int i12 = 0; i12 < length; i12++) {
                if (iArrCopyOf[i12] != iArrCopyOf[iIndexOf]) {
                    int i13 = iArrCopyOf2[i12];
                    int i14 = iArrCopyOf2[iIndexOf];
                    if (i13 < i14) {
                        iArrCopyOf2[i12] = i14;
                    }
                }
            }
            int iFindPreviousItemIndex = findPreviousItemIndex(lazyStaggeredGridMeasureContext2, i11, iIndexOf);
            if (iFindPreviousItemIndex < 0) {
                break;
            }
            long jM889getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext2.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iFindPreviousItemIndex, iIndexOf);
            int i15 = (int) (4294967295L & jM889getSpanRangelOCCd4c);
            LazyLayoutMeasureScope lazyLayoutMeasureScope = measureScope;
            int i16 = itemCount;
            int i17 = (int) (jM889getSpanRangelOCCd4c >> 32);
            int i18 = i15 - i17;
            lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iFindPreviousItemIndex, i18 != 1 ? -2 : i17);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(iFindPreviousItemIndex, jM889getSpanRangelOCCd4c);
            int iM893maxInRangejy6DScQ = m893maxInRangejy6DScQ(iArrCopyOf2, jM889getSpanRangelOCCd4c);
            int[] gaps2 = i18 != 1 ? lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iFindPreviousItemIndex) : null;
            while (i17 < i15) {
                iArrCopyOf[i17] = iFindPreviousItemIndex;
                int mainAxisSizeWithSpacings = lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ.getMainAxisSizeWithSpacings() + iM893maxInRangejy6DScQ + (gaps2 == null ? 0 : gaps2[i17]);
                iArrCopyOf2[i17] = mainAxisSizeWithSpacings;
                if (lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + mainAxisSizeWithSpacings <= 0) {
                    z7 = true;
                }
                i17++;
            }
            measureScope = lazyLayoutMeasureScope;
            itemCount = i16;
        }
        int i19 = -lazyStaggeredGridMeasureContext.getBeforeContentPadding();
        int i20 = iArrCopyOf2[0];
        if (i20 < i19) {
            i9 += i20;
            offsetBy(iArrCopyOf2, i19 - i20);
        }
        offsetBy(iArrCopyOf2, lazyStaggeredGridMeasureContext.getBeforeContentPadding());
        int i21 = -1;
        if (iIndexOf == -1) {
            iIndexOf = ArraysKt.indexOf(iArrCopyOf, 0);
        }
        if (iIndexOf != -1 && measure$lambda$41$misalignedStart(iArrCopyOf, lazyStaggeredGridMeasureContext2, iArrCopyOf2, iIndexOf) && z) {
            lazyStaggeredGridMeasureContext.getLaneInfo().reset();
            int length2 = iArrCopyOf.length;
            int[] iArr8 = new int[length2];
            int i22 = 0;
            while (i22 < length2) {
                iArr8[i22] = i21;
                i22++;
                i21 = -1;
            }
            int length3 = iArrCopyOf2.length;
            int[] iArr9 = new int[length3];
            for (int i23 = 0; i23 < length3; i23++) {
                iArr9[i23] = iArrCopyOf2[iIndexOf];
            }
            return measure(lazyStaggeredGridMeasureContext2, i9, iArr8, iArr9, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf3, "copyOf(this, size)");
        int length4 = iArrCopyOf2.length;
        int[] iArr10 = new int[length4];
        for (int i24 = 0; i24 < length4; i24++) {
            iArr10[i24] = -iArrCopyOf2[i24];
        }
        int mainAxisSpacing = i19 + lazyStaggeredGridMeasureContext.getMainAxisSpacing();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), 0);
        boolean z8 = z7;
        int iIndexOfMinValue$default = indexOfMinValue$default(iArrCopyOf3, 0, 1, null);
        int laneCount2 = 0;
        while (iIndexOfMinValue$default != -1 && laneCount2 < lazyStaggeredGridMeasureContext.getLaneCount()) {
            int i25 = iArrCopyOf3[iIndexOfMinValue$default];
            iIndexOfMinValue$default = indexOfMinValue(iArrCopyOf3, i25);
            laneCount2++;
            if (i25 >= 0) {
                int i26 = i9;
                long jM889getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext2.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), i25, iIndexOfMinValue$default);
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(i25, jM889getSpanRangelOCCd4c2);
                int i27 = i19;
                String str2 = str;
                int[] iArr11 = iArrCopyOf;
                int i28 = (int) (jM889getSpanRangelOCCd4c2 & 4294967295L);
                int[] iArr12 = iArrCopyOf2;
                int i29 = laneCount;
                int i30 = (int) (jM889getSpanRangelOCCd4c2 >> 32);
                int i31 = i28 - i30;
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(i25, i31 != 1 ? -2 : i30);
                int iM893maxInRangejy6DScQ2 = m893maxInRangejy6DScQ(iArr10, jM889getSpanRangelOCCd4c2);
                for (int i32 = i30; i32 < i28; i32++) {
                    iArr10[i32] = lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ2.getMainAxisSizeWithSpacings() + iM893maxInRangejy6DScQ2;
                    iArrCopyOf3[i32] = i25;
                    arrayDequeArr[i32].addLast(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ2);
                }
                if (iM893maxInRangejy6DScQ2 >= mainAxisSpacing || iArr10[i30] > mainAxisSpacing) {
                    i8 = 1;
                } else {
                    lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ2.setVisible(false);
                    i8 = 1;
                    z8 = true;
                }
                laneCount2 = i31 != i8 ? lazyStaggeredGridMeasureContext.getLaneCount() : laneCount2;
                i9 = i26;
                str = str2;
                i19 = i27;
                iArrCopyOf = iArr11;
                laneCount = i29;
                iArrCopyOf2 = iArr12;
            }
        }
        int i33 = i9;
        int i34 = i19;
        String str3 = str;
        int[] iArr13 = iArrCopyOf;
        int[] iArr14 = iArrCopyOf2;
        int i35 = laneCount;
        loop9: while (true) {
            int i36 = 0;
            while (true) {
                if (i36 >= length4) {
                    i2 = i35;
                    for (int i37 = 0; i37 < i2; i37++) {
                        if (!arrayDequeArr[i37].isEmpty()) {
                            i3 = itemCount;
                            i4 = 1;
                            break loop9;
                        }
                    }
                    break;
                }
                int i38 = iArr10[i36];
                if (i38 < iCoerceAtLeast || i38 <= 0) {
                    i2 = i35;
                    break;
                }
                i36++;
            }
            i4 = 1;
            int iIndexOfMinValue$default2 = indexOfMinValue$default(iArr10, 0, 1, null);
            int iMaxOrThrow = ArraysKt.maxOrThrow(iArrCopyOf3) + 1;
            i3 = itemCount;
            if (iMaxOrThrow >= i3) {
                break;
            }
            int i39 = iCoerceAtLeast;
            i35 = i2;
            itemCount = i3;
            int i40 = length4;
            int[] iArr15 = iArr10;
            int i41 = i33;
            int[] iArr16 = iArr13;
            int[] iArr17 = iArr14;
            int[] iArr18 = iArrCopyOf3;
            long jM889getSpanRangelOCCd4c3 = lazyStaggeredGridMeasureContext2.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iMaxOrThrow, iIndexOfMinValue$default2);
            int i42 = (int) (jM889getSpanRangelOCCd4c3 & 4294967295L);
            int i43 = (int) (jM889getSpanRangelOCCd4c3 >> 32);
            int i44 = i42 - i43;
            lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iMaxOrThrow, i44 != 1 ? -2 : i43);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ3 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(iMaxOrThrow, jM889getSpanRangelOCCd4c3);
            int iM893maxInRangejy6DScQ3 = m893maxInRangejy6DScQ(iArr15, jM889getSpanRangelOCCd4c3);
            if (i44 != 1) {
                gaps = lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iMaxOrThrow);
                if (gaps == null) {
                    gaps = new int[lazyStaggeredGridMeasureContext.getLaneCount()];
                }
            } else {
                gaps = null;
            }
            for (int i45 = i43; i45 < i42; i45++) {
                if (gaps != null) {
                    gaps[i45] = iM893maxInRangejy6DScQ3 - iArr15[i45];
                }
                iArr18[i45] = iMaxOrThrow;
                iArr15[i45] = iM893maxInRangejy6DScQ3 + lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ3.getMainAxisSizeWithSpacings();
                arrayDequeArr[i45].addLast(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ3);
            }
            lazyStaggeredGridMeasureContext.getLaneInfo().setGaps(iMaxOrThrow, gaps);
            if (iM893maxInRangejy6DScQ3 < mainAxisSpacing && iArr15[i43] <= mainAxisSpacing) {
                lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ3.setVisible(false);
            }
            iCoerceAtLeast = i39;
            iArr14 = iArr17;
            iArr13 = iArr16;
            iArrCopyOf3 = iArr18;
            i33 = i41;
            length4 = i40;
            iArr10 = iArr15;
        }
        int i46 = 0;
        while (i46 < i2) {
            ArrayDeque arrayDeque = arrayDequeArr[i46];
            while (arrayDeque.size() > i4 && !((LazyStaggeredGridMeasuredItem) arrayDeque.first()).getIsVisible()) {
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) arrayDeque.removeFirst();
                int[] gaps3 = lazyStaggeredGridMeasuredItem.getSpan() != i4 ? lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem.getIndex()) : null;
                iArr14[i46] = iArr14[i46] - (lazyStaggeredGridMeasuredItem.getMainAxisSizeWithSpacings() + (gaps3 == null ? 0 : gaps3[i46]));
                i4 = 1;
            }
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) arrayDeque.firstOrNull();
            iArr13[i46] = lazyStaggeredGridMeasuredItem2 != null ? lazyStaggeredGridMeasuredItem2.getIndex() : -1;
            i46++;
            i4 = 1;
        }
        for (int i47 : iArrCopyOf3) {
            if (i47 == i3 - 1) {
                offsetBy(iArr10, -lazyStaggeredGridMeasureContext.getMainAxisSpacing());
                break;
            }
        }
        int i48 = 0;
        while (true) {
            if (i48 < length4) {
                if (iArr10[i48] >= lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                    iCoerceAtLeast = iCoerceAtLeast;
                    i2 = i2;
                    iArrCopyOf3 = iArrCopyOf3;
                    length4 = length4;
                    iArr5 = iArr10;
                    i5 = i33;
                    iArr4 = iArr13;
                    iArr3 = iArr14;
                    break;
                }
                i48++;
            } else {
                int mainAxisAvailableSize = lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() - iArr10[indexOfMaxValue(iArr10)];
                iArr3 = iArr14;
                offsetBy(iArr3, -mainAxisAvailableSize);
                offsetBy(iArr10, mainAxisAvailableSize);
                boolean z9 = false;
                loop26: while (true) {
                    int length5 = iArr3.length;
                    int i49 = 0;
                    while (true) {
                        if (i49 >= length5) {
                            iArr4 = iArr13;
                            break loop26;
                        }
                        if (iArr3[i49] < lazyStaggeredGridMeasureContext.getBeforeContentPadding()) {
                            break;
                        }
                        i49++;
                        i33 = i33;
                    }
                    int iIndexOfMinValue$default3 = indexOfMinValue$default(iArr3, 0, 1, null);
                    int iIndexOfMaxValue = indexOfMaxValue(iArr13);
                    if (iIndexOfMinValue$default3 != iIndexOfMaxValue) {
                        if (iArr3[iIndexOfMinValue$default3] == iArr3[iIndexOfMaxValue]) {
                            iIndexOfMinValue$default3 = iIndexOfMaxValue;
                        } else {
                            z9 = true;
                        }
                    }
                    int i50 = iArr13[iIndexOfMinValue$default3];
                    if (i50 == -1) {
                        i50 = i3;
                    }
                    int iFindPreviousItemIndex2 = findPreviousItemIndex(lazyStaggeredGridMeasureContext2, i50, iIndexOfMinValue$default3);
                    if (iFindPreviousItemIndex2 < 0) {
                        iArr4 = iArr13;
                        if ((!z9 && !measure$lambda$41$misalignedStart(iArr4, lazyStaggeredGridMeasureContext2, iArr3, iIndexOfMinValue$default3)) || !z) {
                            break;
                        }
                        lazyStaggeredGridMeasureContext.getLaneInfo().reset();
                        int length6 = iArr4.length;
                        int[] iArr19 = new int[length6];
                        for (int i51 = 0; i51 < length6; i51++) {
                            iArr19[i51] = -1;
                        }
                        int length7 = iArr3.length;
                        int[] iArr20 = new int[length7];
                        for (int i52 = 0; i52 < length7; i52++) {
                            iArr20[i52] = iArr3[iIndexOfMinValue$default3];
                        }
                        return measure(lazyStaggeredGridMeasureContext2, i33, iArr19, iArr20, false);
                    }
                    int i53 = i33;
                    int[] iArr21 = iArr13;
                    int[] iArr22 = iArrCopyOf3;
                    long jM889getSpanRangelOCCd4c4 = lazyStaggeredGridMeasureContext2.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iFindPreviousItemIndex2, iIndexOfMinValue$default3);
                    int i54 = iCoerceAtLeast;
                    int i55 = i2;
                    int i56 = (int) (jM889getSpanRangelOCCd4c4 & 4294967295L);
                    int i57 = length4;
                    int[] iArr23 = iArr10;
                    int i58 = (int) (jM889getSpanRangelOCCd4c4 >> 32);
                    int i59 = i56 - i58;
                    lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iFindPreviousItemIndex2, i59 != 1 ? -2 : i58);
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ4 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(iFindPreviousItemIndex2, jM889getSpanRangelOCCd4c4);
                    int iM893maxInRangejy6DScQ4 = m893maxInRangejy6DScQ(iArr3, jM889getSpanRangelOCCd4c4);
                    int[] gaps4 = i59 != 1 ? lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iFindPreviousItemIndex2) : null;
                    while (i58 < i56) {
                        if (iArr3[i58] != iM893maxInRangejy6DScQ4) {
                            z9 = true;
                        }
                        arrayDequeArr[i58].addFirst(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ4);
                        iArr21[i58] = iFindPreviousItemIndex2;
                        iArr3[i58] = lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ4.getMainAxisSizeWithSpacings() + iM893maxInRangejy6DScQ4 + (gaps4 == null ? 0 : gaps4[i58]);
                        i58++;
                    }
                    iArrCopyOf3 = iArr22;
                    iCoerceAtLeast = i54;
                    iArr13 = iArr21;
                    length4 = i57;
                    iArr10 = iArr23;
                    i2 = i55;
                    i33 = i53;
                }
                int[] iArr24 = iArr10;
                if (z9 && z) {
                    lazyStaggeredGridMeasureContext.getLaneInfo().reset();
                    return measure(lazyStaggeredGridMeasureContext2, i33, iArr4, iArr3, false);
                }
                int i60 = mainAxisAvailableSize + i33;
                int i61 = iArr3[indexOfMinValue$default(iArr3, 0, 1, null)];
                if (i61 < 0) {
                    i60 += i61;
                    iArr5 = iArr24;
                    offsetBy(iArr5, i61);
                    offsetBy(iArr3, -i61);
                } else {
                    iArr5 = iArr24;
                }
                i5 = i60;
                break;
            }
        }
        float scrollToBeConsumed = (MathKt.getSign(Math.round(lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed())) != MathKt.getSign(i5) || Math.abs(Math.round(lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed())) < Math.abs(i5)) ? lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed() : i5;
        int[] iArrCopyOf4 = Arrays.copyOf(iArr3, iArr3.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf4, str3);
        int length8 = iArrCopyOf4.length;
        for (int i62 = 0; i62 < length8; i62++) {
            iArrCopyOf4[i62] = -iArrCopyOf4[i62];
        }
        int i63 = i2;
        if (lazyStaggeredGridMeasureContext.getBeforeContentPadding() > lazyStaggeredGridMeasureContext.getMainAxisSpacing()) {
            for (int i64 = 0; i64 < i63; i64++) {
                ArrayDeque arrayDeque2 = arrayDequeArr[i64];
                int size = arrayDeque2.size();
                int i65 = 0;
                while (i65 < size) {
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem3 = (LazyStaggeredGridMeasuredItem) arrayDeque2.get(i65);
                    int[] gaps5 = lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem3.getIndex());
                    int mainAxisSizeWithSpacings2 = lazyStaggeredGridMeasuredItem3.getMainAxisSizeWithSpacings() + (gaps5 == null ? 0 : gaps5[i64]);
                    if (i65 == CollectionsKt.getLastIndex(arrayDeque2) || (i7 = iArr3[i64]) == 0 || i7 < mainAxisSizeWithSpacings2) {
                        break;
                    }
                    iArr3[i64] = i7 - mainAxisSizeWithSpacings2;
                    i65++;
                    iArr4[i64] = ((LazyStaggeredGridMeasuredItem) arrayDeque2.get(i65)).getIndex();
                }
            }
        }
        int beforeContentPadding = lazyStaggeredGridMeasureContext.getBeforeContentPadding() + lazyStaggeredGridMeasureContext.getAfterContentPadding();
        if (lazyStaggeredGridMeasureContext.getIsVertical()) {
            iM6272constrainWidthK40F9xA = Constraints.m6255getMaxWidthimpl(lazyStaggeredGridMeasureContext.getConstraints());
        } else {
            iM6272constrainWidthK40F9xA = ConstraintsKt.m6272constrainWidthK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), ArraysKt.maxOrThrow(iArr5) + beforeContentPadding);
        }
        if (lazyStaggeredGridMeasureContext.getIsVertical()) {
            iM6254getMaxHeightimpl = ConstraintsKt.m6271constrainHeightK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), ArraysKt.maxOrThrow(iArr5) + beforeContentPadding);
        } else {
            iM6254getMaxHeightimpl = Constraints.m6254getMaxHeightimpl(lazyStaggeredGridMeasureContext.getConstraints());
        }
        int iMin = (Math.min(lazyStaggeredGridMeasureContext.getIsVertical() ? iM6254getMaxHeightimpl : iM6272constrainWidthK40F9xA, lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) - lazyStaggeredGridMeasureContext.getBeforeContentPadding()) + lazyStaggeredGridMeasureContext.getAfterContentPadding();
        int mainAxisSizeWithSpacings3 = iArrCopyOf4[0];
        List<Integer> pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        int size2 = pinnedItems.size() - 1;
        if (size2 >= 0) {
            ArrayList arrayList = null;
            while (true) {
                int i66 = size2 - 1;
                int iIntValue = pinnedItems.get(size2).intValue();
                List<Integer> list2 = pinnedItems;
                int lane = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(iIntValue);
                iArr6 = iArr4;
                if (lane == -2 || lane == -1) {
                    int i67 = 0;
                    while (true) {
                        if (i67 < i63) {
                            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem4 = (LazyStaggeredGridMeasuredItem) arrayDequeArr[i67].firstOrNull();
                            if ((lazyStaggeredGridMeasuredItem4 != null ? lazyStaggeredGridMeasuredItem4.getIndex() : -1) > iIntValue) {
                                i67++;
                            }
                        }
                    }
                } else {
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem5 = (LazyStaggeredGridMeasuredItem) arrayDequeArr[lane].firstOrNull();
                    z6 = (lazyStaggeredGridMeasuredItem5 != null ? lazyStaggeredGridMeasuredItem5.getIndex() : -1) > iIntValue;
                }
                if (z6) {
                    long jM889getSpanRangelOCCd4c5 = lazyStaggeredGridMeasureContext2.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    ArrayList arrayList2 = arrayList;
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ5 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(iIntValue, jM889getSpanRangelOCCd4c5);
                    mainAxisSizeWithSpacings3 -= lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ5.getMainAxisSizeWithSpacings();
                    lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ5.position(mainAxisSizeWithSpacings3, 0, iMin);
                    arrayList2.add(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ5);
                    arrayList = arrayList2;
                }
                if (i66 < 0) {
                    break;
                }
                pinnedItems = list2;
                iM6254getMaxHeightimpl = iM6254getMaxHeightimpl;
                size2 = i66;
                iArr4 = iArr6;
                i63 = i63;
            }
            listEmptyList = arrayList;
        } else {
            iM6254getMaxHeightimpl = iM6254getMaxHeightimpl;
            iArr6 = iArr4;
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<LazyStaggeredGridMeasuredItem> listCalculateVisibleItems = calculateVisibleItems(lazyStaggeredGridMeasureContext2, arrayDequeArr, iArrCopyOf4, iMin);
        int mainAxisSizeWithSpacings4 = iArrCopyOf4[0];
        List<Integer> pinnedItems2 = lazyStaggeredGridMeasureContext.getPinnedItems();
        int size3 = pinnedItems2.size();
        int i68 = 0;
        ArrayList arrayListEmptyList = null;
        while (i68 < size3) {
            int iIntValue2 = pinnedItems2.get(i68).intValue();
            if (iIntValue2 < i3) {
                int lane2 = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(iIntValue2);
                if (lane2 != -2 && lane2 != -1) {
                    if (iArrCopyOf3[lane2] < iIntValue2) {
                        iArr7 = iArrCopyOf3;
                        list = pinnedItems2;
                    }
                    iArr7 = iArrCopyOf3;
                    list = pinnedItems2;
                    i6 = size3;
                    z5 = false;
                } else {
                    iArr7 = iArrCopyOf3;
                    int length9 = iArr7.length;
                    list = pinnedItems2;
                    int i69 = 0;
                    while (true) {
                        if (i69 < length9) {
                            i6 = size3;
                            if (iArr7[i69] < iIntValue2) {
                                i69++;
                                size3 = i6;
                            } else {
                                z5 = false;
                            }
                        }
                    }
                }
                i6 = size3;
                z5 = true;
            } else {
                iArr7 = iArrCopyOf3;
                list = pinnedItems2;
                i6 = size3;
                z5 = false;
            }
            if (z5) {
                long jM889getSpanRangelOCCd4c6 = lazyStaggeredGridMeasureContext2.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = new ArrayList();
                }
                List list3 = arrayListEmptyList;
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ6 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(iIntValue2, jM889getSpanRangelOCCd4c6);
                lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ6.position(mainAxisSizeWithSpacings4, 0, iMin);
                mainAxisSizeWithSpacings4 += lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ6.getMainAxisSizeWithSpacings();
                list3.add(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ6);
                arrayListEmptyList = list3;
            }
            i68++;
            lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
            pinnedItems2 = list;
            size3 = i6;
            iArrCopyOf3 = iArr7;
        }
        int[] iArr25 = iArrCopyOf3;
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        final ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(listEmptyList);
        arrayList3.addAll(listCalculateVisibleItems);
        arrayList3.addAll(arrayListEmptyList);
        lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation_release().onMeasured((int) scrollToBeConsumed, iM6272constrainWidthK40F9xA, iM6254getMaxHeightimpl, arrayList3, lazyStaggeredGridMeasureContext.getMeasuredItemProvider().getKeyIndexMap(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext.getIsVertical(), false, lazyStaggeredGridMeasureContext.getLaneCount(), false, ArraysKt.minOrThrow(iArr3), ArraysKt.maxOrThrow(iArr5) + beforeContentPadding, lazyStaggeredGridMeasureContext.getCoroutineScope(), lazyStaggeredGridMeasureContext.getGraphicsContext());
        long jM848getMinSizeToFitDisappearingItemsYbymL2g2 = lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation_release().m848getMinSizeToFitDisappearingItemsYbymL2g();
        if (IntSize.m6470equalsimpl0(jM848getMinSizeToFitDisappearingItemsYbymL2g2, IntSize.INSTANCE.m6477getZeroYbymL2g())) {
            iM6271constrainHeightK40F9xA = iM6254getMaxHeightimpl;
        } else {
            int i70 = lazyStaggeredGridMeasureContext.getIsVertical() ? iM6254getMaxHeightimpl : iM6272constrainWidthK40F9xA;
            iM6272constrainWidthK40F9xA = ConstraintsKt.m6272constrainWidthK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), Math.max(iM6272constrainWidthK40F9xA, IntSize.m6472getWidthimpl(jM848getMinSizeToFitDisappearingItemsYbymL2g2)));
            iM6271constrainHeightK40F9xA = ConstraintsKt.m6271constrainHeightK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), Math.max(iM6254getMaxHeightimpl, IntSize.m6471getHeightimpl(jM848getMinSizeToFitDisappearingItemsYbymL2g2)));
            int i71 = lazyStaggeredGridMeasureContext.getIsVertical() ? iM6271constrainHeightK40F9xA : iM6272constrainWidthK40F9xA;
            if (i71 != i70) {
                int size4 = arrayList3.size();
                for (int i72 = 0; i72 < size4; i72++) {
                    ((LazyStaggeredGridMeasuredItem) arrayList3.get(i72)).updateMainAxisLayoutSize(i71);
                }
            }
        }
        int i73 = length4;
        int i74 = 0;
        while (true) {
            if (i74 >= i73) {
                z2 = false;
                break;
            }
            if (iArr5[i74] > lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                z2 = true;
                break;
            }
            i74++;
        }
        if (z2) {
            z3 = true;
        } else {
            int length10 = iArr25.length;
            int i75 = 0;
            while (true) {
                if (i75 >= length10) {
                    z4 = true;
                    break;
                }
                if (!(iArr25[i75] < i3 + (-1))) {
                    z4 = false;
                    break;
                }
                i75++;
            }
            if (z4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return new LazyStaggeredGridMeasureResult(iArr6, iArr3, scrollToBeConsumed, MeasureScope.layout$default(measureScope, iM6272constrainWidthK40F9xA, iM6271constrainHeightK40F9xA, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$33
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope placementScope) {
                List<LazyStaggeredGridMeasuredItem> list4 = arrayList3;
                LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext;
                int size5 = list4.size();
                for (int i76 = 0; i76 < size5; i76++) {
                    list4.get(i76).place(placementScope, lazyStaggeredGridMeasureContext3);
                }
                ObservableScopeInvalidator.m857attachToScopeimpl(lazyStaggeredGridMeasureContext.getState().m902getPlacementScopeInvalidatorzYiylxw$foundation_release());
            }
        }, 4, null), z3, lazyStaggeredGridMeasureContext.getIsVertical(), z8, lazyStaggeredGridMeasureContext.getResolvedSlots(), lazyStaggeredGridMeasureContext.getItemProvider().getSpanProvider(), measureScope, i3, listCalculateVisibleItems, IntSizeKt.IntSize(iM6272constrainWidthK40F9xA, iM6271constrainHeightK40F9xA), i34, iCoerceAtLeast, lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), lazyStaggeredGridMeasureContext.getCoroutineScope(), null);
    }

    private static final boolean measure$lambda$41$hasSpaceBeforeFirst(int[] iArr, int[] iArr2, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (iArr2[i] < Math.max(-lazyStaggeredGridMeasureContext.getMainAxisSpacing(), 0) && i2 > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean measure$lambda$41$misalignedStart(int[] iArr, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int lane = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(0);
        return (lane == 0 || lane == -1 || lane == -2) ? false : true;
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateVisibleItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr, int[] iArr, int i) {
        int size = 0;
        for (ArrayDeque<LazyStaggeredGridMeasuredItem> arrayDeque : arrayDequeArr) {
            size += arrayDeque.size();
        }
        ArrayList arrayList = new ArrayList(size);
        while (true) {
            for (ArrayDeque<LazyStaggeredGridMeasuredItem> arrayDeque2 : arrayDequeArr) {
                if (!arrayDeque2.isEmpty()) {
                    int length = arrayDequeArr.length;
                    int i2 = -1;
                    int i3 = Integer.MAX_VALUE;
                    for (int i4 = 0; i4 < length; i4++) {
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemFirstOrNull = arrayDequeArr[i4].firstOrNull();
                        int index = lazyStaggeredGridMeasuredItemFirstOrNull != null ? lazyStaggeredGridMeasuredItemFirstOrNull.getIndex() : Integer.MAX_VALUE;
                        if (i3 > index) {
                            i2 = i4;
                            i3 = index;
                        }
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemRemoveFirst = arrayDequeArr[i2].removeFirst();
                    if (lazyStaggeredGridMeasuredItemRemoveFirst.getLane() == i2) {
                        long jM904constructorimpl = SpanRange.m904constructorimpl(lazyStaggeredGridMeasuredItemRemoveFirst.getLane(), lazyStaggeredGridMeasuredItemRemoveFirst.getSpan());
                        int iM893maxInRangejy6DScQ = m893maxInRangejy6DScQ(iArr, jM904constructorimpl);
                        lazyStaggeredGridMeasuredItemRemoveFirst.position(iM893maxInRangejy6DScQ, lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions()[i2], i);
                        arrayList.add(lazyStaggeredGridMeasuredItemRemoveFirst);
                        int i5 = (int) (jM904constructorimpl & 4294967295L);
                        for (int i6 = (int) (jM904constructorimpl >> 32); i6 < i5; i6++) {
                            iArr[i6] = lazyStaggeredGridMeasuredItemRemoveFirst.getMainAxisSizeWithSpacings() + iM893maxInRangejy6DScQ;
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateExtraItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, Function1<? super LazyStaggeredGridMeasuredItem, Unit> function1, Function1<? super Integer, Boolean> function2, boolean z) {
        List<Integer> pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        ArrayList arrayList = null;
        if (z) {
            int size = pinnedItems.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    int iIntValue = pinnedItems.get(size).intValue();
                    if (function2.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                        long jM889getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(iIntValue, jM889getSpanRangelOCCd4c);
                        function1.invoke(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ);
                        arrayList.add(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ);
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
        } else {
            int size2 = pinnedItems.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iIntValue2 = pinnedItems.get(i2).intValue();
                if (function2.invoke(Integer.valueOf(iIntValue2)).booleanValue()) {
                    long jM889getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext.m889getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m898getAndMeasurejy6DScQ(iIntValue2, jM889getSpanRangelOCCd4c2);
                    function1.invoke(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ2);
                    arrayList.add(lazyStaggeredGridMeasuredItemM898getAndMeasurejy6DScQ2);
                }
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m892forEachnIS5qE8(long j, Function1<? super Integer, Unit> function1) {
        int i = (int) (j & 4294967295L);
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            function1.invoke(Integer.valueOf(i2));
        }
    }

    private static final void offsetBy(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }

    /* JADX INFO: renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m893maxInRangejy6DScQ(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] iArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MIN_VALUE;
        }
        return indexOfMinValue(iArr, i);
    }

    public static final int indexOfMinValue(int[] iArr, int i) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i + 1;
            int i6 = iArr[i4];
            if (i5 <= i6 && i6 < i3) {
                i2 = i4;
                i3 = i6;
            }
        }
        return i2;
    }

    private static final <T> int indexOfMinBy(T[] tArr, Function1<? super T, Integer> function1) {
        int length = tArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int iIntValue = function1.invoke(tArr[i3]).intValue();
            if (i2 > iIntValue) {
                i = i3;
                i2 = iIntValue;
            }
        }
        return i;
    }

    private static final int indexOfMaxValue(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    private static final int[] transform(int[] iArr, Function1<? super Integer, Integer> function1) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = function1.invoke(Integer.valueOf(iArr[i])).intValue();
        }
        return iArr;
    }

    private static final void ensureIndicesInRange(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr, int i) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            while (true) {
                if (iArr[length] < i && lazyStaggeredGridMeasureContext.getLaneInfo().assignedToLane(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[length], length);
                }
            }
            if (iArr[length] >= 0 && !lazyStaggeredGridMeasureContext.isFullSpan(lazyStaggeredGridMeasureContext.getItemProvider(), iArr[length])) {
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[length], length);
            }
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    private static final int findPreviousItemIndex(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int i2) {
        return lazyStaggeredGridMeasureContext.getLaneInfo().findPreviousItemIndex(i, i2);
    }

    private static final <T> void fastForEach(List<? extends T> list, boolean z, Function1<? super T, Unit> function1) {
        if (z) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i = size - 1;
                function1.invoke(list.get(size));
                if (i < 0) {
                    return;
                } else {
                    size = i;
                }
            }
        } else {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                function1.invoke(list.get(i2));
            }
        }
    }

    static /* synthetic */ void fastForEach$default(List list, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (z) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i2 = size - 1;
                function1.invoke(list.get(size));
                if (i2 < 0) {
                    return;
                } else {
                    size = i2;
                }
            }
        } else {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                function1.invoke(list.get(i3));
            }
        }
    }
}
