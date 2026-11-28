package com.wangzan101.mika.cap.phone.display;

import kotlin.Metadata;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PhoneViewport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¨\u0006\u0006"}, d2 = {"phoneViewport", "Lcom/wangzan101/mika/cap/phone/display/PhoneViewport;", "width", "", "height", "deviceDpi", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneViewportKt {
    public static final PhoneViewport phoneViewport(int i, int i2, int i3) {
        if (i <= 0 || i2 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        float fMin = Math.min(1.0f, 2048.0f / Math.max(i, i2));
        int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(i * fMin), 1);
        return new PhoneViewport(iCoerceAtLeast, RangesKt.coerceAtLeast(MathKt.roundToInt(i2 * fMin), 1), RangesKt.coerceIn(MathKt.roundToInt(Math.min(i3 * fMin, (iCoerceAtLeast * 160.0f) / 320.0f)), 72, 1000));
    }
}
