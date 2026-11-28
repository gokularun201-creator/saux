package com.wangzan101.mika.cap.phone.display;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameMath.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fJ0\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/cap/phone/display/FrameMath;", "", "<init>", "()V", "GRID_W", "", "GRID_H", "CELL_SAMPLES", "CELL_DELTA", "MIN_CELLS", "PAGE_SHARE", "", "BLACK_SAMPLES", "BLACK_LEVEL", "lumaGrid", "", "width", "height", "pixel", "Lkotlin/Function2;", "differs", "", "a", "b", "pageChanged", "isBlack", "luma", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameMath {
    public static final int $stable = 0;
    private static final int BLACK_LEVEL = 8;
    private static final int BLACK_SAMPLES = 24;
    private static final int CELL_DELTA = 16;
    private static final int CELL_SAMPLES = 4;
    public static final int GRID_H = 24;
    public static final int GRID_W = 12;
    public static final FrameMath INSTANCE = new FrameMath();
    private static final int MIN_CELLS = 3;
    private static final double PAGE_SHARE = 0.25d;

    private FrameMath() {
    }

    public final int[] lumaGrid(int width, int height, Function2<? super Integer, ? super Integer, Integer> pixel) {
        Intrinsics.checkNotNullParameter(pixel, "pixel");
        int[] iArr = new int[288];
        int i = 12;
        int i2 = width / 12;
        int i3 = height / 24;
        if (i2 != 0 && i3 != 0) {
            int i4 = 0;
            while (i4 < 24) {
                int i5 = 0;
                while (i5 < i) {
                    long jLuma = 0;
                    for (int i6 = 0; i6 < 4; i6++) {
                        int i7 = 0;
                        while (i7 < 4) {
                            jLuma += (long) luma(pixel.invoke(Integer.valueOf((i5 * i2) + ((i7 * i2) / 4)), Integer.valueOf((i4 * i3) + ((i6 * i3) / 4))).intValue());
                            i7++;
                            i2 = i2;
                        }
                    }
                    iArr[(i4 * 12) + i5] = (int) (jLuma / ((long) 16));
                    i5++;
                    i2 = i2;
                    i = 12;
                }
                i4++;
                i = 12;
            }
        }
        return iArr;
    }

    public final boolean differs(int[] a, int[] b) {
        int i;
        if (a == null || b == null || a.length != b.length) {
            return false;
        }
        Iterable indices = ArraysKt.getIndices(a);
        if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
            i = 0;
        } else {
            Iterator it = indices.iterator();
            i = 0;
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if ((Math.abs(a[iNextInt] - b[iNextInt]) > 16) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i >= 3;
    }

    public final boolean pageChanged(int[] a, int[] b) {
        int i;
        if (a == null || b == null || a.length != b.length) {
            return false;
        }
        Iterable indices = ArraysKt.getIndices(a);
        if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
            i = 0;
        } else {
            Iterator it = indices.iterator();
            i = 0;
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (Math.abs(a[iNextInt] - b[iNextInt]) > 16 && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return ((double) i) >= ((double) a.length) * 0.25d;
    }

    public final boolean isBlack(int width, int height, Function2<? super Integer, ? super Integer, Integer> pixel) {
        Intrinsics.checkNotNullParameter(pixel, "pixel");
        if (width <= 1 || height <= 1) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < 24; i2++) {
            for (int i3 = 0; i3 < 24; i3++) {
                int iIntValue = pixel.invoke(Integer.valueOf(((width - 1) * i3) / 23), Integer.valueOf(((height - 1) * i2) / 23)).intValue();
                if (((iIntValue >> 16) & 255) <= 8 && ((iIntValue >> 8) & 255) <= 8 && (iIntValue & 255) <= 8) {
                    i++;
                }
            }
        }
        return i * 1000 >= 573120;
    }

    private final int luma(int p) {
        return (((((p >> 16) & 255) * 3) + (((p >> 8) & 255) * 6)) + (p & 255)) / 10;
    }
}
