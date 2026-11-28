package com.wangzan101.mika.selfcheck;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidSelfCheck$runScreenOffStages$frameReadable$1$black$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
    AndroidSelfCheck$runScreenOffStages$frameReadable$1$black$1(Object obj) {
        super(2, obj, Bitmap.class, "getPixel", "getPixel(II)I", 0);
    }

    public final Integer invoke(int i, int i2) {
        return Integer.valueOf(((Bitmap) this.receiver).getPixel(i, i2));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }
}
