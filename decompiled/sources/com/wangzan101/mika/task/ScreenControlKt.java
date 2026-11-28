package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: ScreenControl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001aD\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¨\u0006\t"}, d2 = {"controlPoint", "Lkotlin/Pair;", "", "x", "y", "previewWidth", "previewHeight", "inputWidth", "inputHeight", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenControlKt {
    public static final Pair<Integer, Integer> controlPoint(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 <= 0 || i4 <= 0 || i5 <= 0 || i6 <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i < 0 || i >= i3 || i2 < 0 || i2 >= i4) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return TuplesKt.to(Integer.valueOf((int) ((((long) i) * ((long) i5)) / ((long) i3))), Integer.valueOf((int) ((((long) i2) * ((long) i6)) / ((long) i4))));
    }
}
