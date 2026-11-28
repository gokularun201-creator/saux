package com.wangzan101.mika.core.screen.visual;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FrameGrid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/screen/visual/FrameDiff;", "", "<init>", "()V", "compare", "Lcom/wangzan101/mika/core/screen/visual/FrameChange;", "before", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "after", "roi", "", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameDiff {
    public static final FrameDiff INSTANCE = new FrameDiff();

    private FrameDiff() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FrameChange compare$default(FrameDiff frameDiff, FrameGrid frameGrid, FrameGrid frameGrid2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        return frameDiff.compare(frameGrid, frameGrid2, list);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00a0  */
    public final FrameChange compare(FrameGrid before, FrameGrid after, List<Integer> roi) {
        int[] iArr;
        if (before == null || after == null || before.getCols() != after.getCols() || before.getRows() != after.getRows()) {
            return null;
        }
        int cols = before.getCols();
        int rows = before.getRows();
        if (roi == null) {
            iArr = null;
        } else {
            List<Integer> list = roi.size() == 4 ? roi : null;
            if (list != null) {
                int i = cols - 1;
                int iCoerceIn = RangesKt.coerceIn((int) ((((double) (list.get(0).intValue() * cols)) / 1000.0d) - 0.5d), 0, i);
                int i2 = rows - 1;
                int iCoerceIn2 = RangesKt.coerceIn((int) ((((double) (list.get(1).intValue() * rows)) / 1000.0d) - 0.5d), 0, i2);
                iArr = new int[]{iCoerceIn, iCoerceIn2, RangesKt.coerceIn((int) ((((double) (list.get(2).intValue() * cols)) / 1000.0d) + 0.5d), iCoerceIn, i), RangesKt.coerceIn((int) ((((double) (list.get(3).intValue() * rows)) / 1000.0d) + 0.5d), iCoerceIn2, i2)};
            } else {
                iArr = null;
            }
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < rows) {
            int i7 = cols;
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = (i3 * i7) + i8;
                boolean z = Math.abs(before.getLuma()[i9] - after.getLuma()[i9]) > 16;
                if (z) {
                    i4++;
                }
                if (iArr != null) {
                    int i10 = iArr[0];
                    if (i8 <= iArr[2] && i10 <= i8) {
                        int i11 = iArr[1];
                        if (i3 <= iArr[3] && i11 <= i3) {
                            i6++;
                            if (z) {
                                i5++;
                            }
                        }
                    }
                }
            }
            i3++;
            cols = i7;
        }
        return new FrameChange(((double) i4) / ((double) (rows * cols)), iArr != null ? Double.valueOf(((double) i5) / ((double) RangesKt.coerceAtLeast(i6, 1))) : null);
    }
}
