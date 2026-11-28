package com.wangzan101.mika.ui.theme;

import androidx.compose.ui.graphics.Color;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SkinAccent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J0\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/ui/theme/SkinAccent;", "", "<init>", "()V", "MIN_SHARE", "", "BUCKETS", "", "hue", "", "pixels", "", "([I)Ljava/lang/Float;", "tone", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "dark", "", "hueOf", "r", "g", "b", "hi", "lo", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkinAccent {
    public static final int $stable = 0;
    private static final int BUCKETS = 36;
    public static final SkinAccent INSTANCE = new SkinAccent();
    private static final double MIN_SHARE = 0.05d;

    private final float hueOf(float r, float g, float b, float hi, float lo) {
        float f;
        float f2 = hi - lo;
        if (f2 == 0.0f) {
            return 0.0f;
        }
        if (hi == r) {
            f = (((g - b) / f2) % 6.0f) * 60.0f;
        } else {
            f = hi == g ? (((b - r) / f2) + 2.0f) * 60.0f : (((r - g) / f2) + 4.0f) * 60.0f;
        }
        return (f + 360.0f) % 360.0f;
    }

    private SkinAccent() {
    }

    public final Float hue(int[] pixels) {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        double[] dArr = new double[36];
        int[] iArr = new int[36];
        int i = 0;
        for (int i2 : pixels) {
            if (((i2 >>> 24) & 255) >= 128) {
                i++;
                float f = ((i2 >> 16) & 255) / 255.0f;
                float f2 = ((i2 >> 8) & 255) / 255.0f;
                float f3 = (i2 & 255) / 255.0f;
                float fMax = Math.max(f, Math.max(f2, f3));
                float fMin = Math.min(f, Math.min(f2, f3));
                float f4 = fMax != 0.0f ? (fMax - fMin) / fMax : 0.0f;
                if (f4 >= 0.25f && fMax >= 0.2f) {
                    int iCoerceIn = RangesKt.coerceIn((int) (hueOf(f, f2, f3, fMax, fMin) / 10.0f), 0, 35);
                    dArr[iCoerceIn] = dArr[iCoerceIn] + ((double) (f4 * fMax));
                    iArr[iCoerceIn] = iArr[iCoerceIn] + 1;
                }
            }
        }
        if (i == 0) {
            return null;
        }
        Iterator<Integer> it = RangesKt.until(0, 36).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        IntIterator intIterator = (IntIterator) it;
        int iNextInt = intIterator.nextInt();
        if (it.hasNext()) {
            double d = dArr[hue$at(iNextInt - 1)] + dArr[iNextInt] + dArr[hue$at(iNextInt + 1)];
            do {
                int iNextInt2 = intIterator.nextInt();
                double d2 = dArr[hue$at(iNextInt2 - 1)] + dArr[iNextInt2] + dArr[hue$at(iNextInt2 + 1)];
                if (Double.compare(d, d2) < 0) {
                    iNextInt = iNextInt2;
                    d = d2;
                }
            } while (it.hasNext());
        }
        if (((double) ((iArr[hue$at(iNextInt - 1)] + iArr[iNextInt]) + iArr[hue$at(iNextInt + 1)])) / ((double) i) < MIN_SHARE) {
            return null;
        }
        double d3 = 0.0d;
        double d4 = 0.0d;
        for (int i3 = -1; i3 < 2; i3++) {
            int i4 = iNextInt + i3;
            double d5 = (((double) i4) + 0.5d) * 10.0d;
            double d6 = dArr[hue$at(i4)];
            d3 += d5 * d6;
            d4 += d6;
        }
        double d7 = TaskReportViewModel.TRANSITION_MS;
        return Float.valueOf((float) ((((d3 / d4) % d7) + d7) % d7));
    }

    private static final int hue$at(int i) {
        return (i + 36) % 36;
    }

    public final Pair<Color, Color> tone(float hue, boolean dark) {
        MikaColors darkColors = dark ? ColorsKt.getDarkColors() : ColorsKt.getLightColors();
        double dM9253contrastOWjLjI = SkinAccentKt.m9253contrastOWjLjI(darkColors.getAccent(), darkColors.getOnAccent());
        for (float f = dark ? 0.7f : 0.6f; f >= 0.15f; f -= 0.01f) {
            long jM3866hslJlNiLsg$default = Color.Companion.m3866hslJlNiLsg$default(Color.INSTANCE, hue, 0.7f, f, 0.0f, null, 24, null);
            if (SkinAccentKt.m9253contrastOWjLjI(jM3866hslJlNiLsg$default, Color.INSTANCE.m3879getWhite0d7_KjU()) >= dM9253contrastOWjLjI && SkinAccentKt.m9253contrastOWjLjI(jM3866hslJlNiLsg$default, darkColors.getBg()) >= 3.0d) {
                return TuplesKt.to(Color.m3832boximpl(jM3866hslJlNiLsg$default), Color.m3832boximpl(Color.INSTANCE.m3879getWhite0d7_KjU()));
            }
        }
        return TuplesKt.to(Color.m3832boximpl(darkColors.getAccent()), Color.m3832boximpl(darkColors.getOnAccent()));
    }
}
