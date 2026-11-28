package com.wangzan101.mika.ui;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MarkdownTextKt$TableBlock$2$2$1 implements MeasurePolicy {
    final /* synthetic */ int $cols;

    MarkdownTextKt$TableBlock$2$2$1(int i) {
        this.$cols = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$6(List list, int i, List list2, int[] iArr, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int i2 = 0;
        int iIntValue = 0;
        for (Object obj : CollectionsKt.chunked(list, i)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int i4 = 0;
            int i5 = 0;
            for (Object obj2 : (List) obj) {
                int i6 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Placeable.PlacementScope.place$default(layout, (Placeable) obj2, i5, iIntValue, 0.0f, 4, null);
                i5 += iArr[i4];
                i4 = i6;
            }
            iIntValue += ((Number) list2.get(i2)).intValue();
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo40measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long j) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        int i = Layout.mo369roundToPx0680j_4(Dp.m6302constructorimpl(240));
        int i2 = Layout.mo369roundToPx0680j_4(Dp.m6302constructorimpl(48));
        int i3 = this.$cols;
        final int[] iArr = new int[i3];
        List<? extends Measurable> list = measurables;
        int i4 = 0;
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int i7 = i5 % i3;
            iArr[i7] = Math.max(iArr[i7], RangesKt.coerceIn(((Measurable) obj).maxIntrinsicWidth(Integer.MAX_VALUE), i2, i));
            i5 = i6;
        }
        List listChunked = CollectionsKt.chunked(list, this.$cols);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            Iterator it2 = CollectionsKt.withIndex((List) it.next()).iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            IndexedValue indexedValue = (IndexedValue) it2.next();
            int iMinIntrinsicHeight = ((Measurable) indexedValue.component2()).minIntrinsicHeight(iArr[indexedValue.getIndex()]);
            while (it2.hasNext()) {
                IndexedValue indexedValue2 = (IndexedValue) it2.next();
                int iMinIntrinsicHeight2 = ((Measurable) indexedValue2.component2()).minIntrinsicHeight(iArr[indexedValue2.getIndex()]);
                if (iMinIntrinsicHeight < iMinIntrinsicHeight2) {
                    iMinIntrinsicHeight = iMinIntrinsicHeight2;
                }
            }
            arrayList.add(Integer.valueOf(iMinIntrinsicHeight));
        }
        final ArrayList arrayList2 = arrayList;
        int i8 = this.$cols;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object obj2 : list) {
            int i9 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(((Measurable) obj2).mo5178measureBRTryo0(Constraints.INSTANCE.m6265fixedJhjzzOo(iArr[i4 % i8], ((Number) arrayList2.get(i4 / i8)).intValue())));
            i4 = i9;
        }
        final ArrayList arrayList4 = arrayList3;
        int iSum = ArraysKt.sum(iArr);
        int iSumOfInt = CollectionsKt.sumOfInt(arrayList2);
        final int i10 = this.$cols;
        return MeasureScope.layout$default(Layout, iSum, iSumOfInt, null, new Function1() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$TableBlock$2$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return MarkdownTextKt$TableBlock$2$2$1.measure_3p2s80s$lambda$6(arrayList4, i10, arrayList2, iArr, (Placeable.PlacementScope) obj3);
            }
        }, 4, null);
    }
}
