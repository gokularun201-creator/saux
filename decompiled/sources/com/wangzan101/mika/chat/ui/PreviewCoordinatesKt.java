package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: PreviewCoordinates.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u001aF\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0000¨\u0006\n"}, d2 = {"previewPoint", "Lkotlin/Pair;", "", "x", "", "y", "viewWidth", "viewHeight", "imageWidth", "imageHeight", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PreviewCoordinatesKt {
    public static final Pair<Integer, Integer> previewPoint(float f, float f2, int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0 && i3 > 0 && i4 > 0 && Math.abs(f) <= Float.MAX_VALUE && Math.abs(f2) <= Float.MAX_VALUE) {
            float f3 = i;
            float f4 = i3;
            float f5 = i2;
            float f6 = i4;
            float fMin = Math.min(f3 / f4, f5 / f6);
            float f7 = (f - ((f3 - (f4 * fMin)) / 2.0f)) / fMin;
            float f8 = (f2 - ((f5 - (f6 * fMin)) / 2.0f)) / fMin;
            if (f7 >= 0.0f && f8 >= 0.0f && f7 < f4 && f8 < f6) {
                return TuplesKt.to(Integer.valueOf((int) f7), Integer.valueOf((int) f8));
            }
        }
        return null;
    }
}
