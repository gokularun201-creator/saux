package com.wangzan101.mika.ui.theme;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: compiled from: SkinAccent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"contrast", "", "a", "Landroidx/compose/ui/graphics/Color;", "b", "contrast--OWjLjI", "(JJ)D", "luminance", "c", "luminance-8_81llA", "(J)D", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SkinAccentKt {
    /* JADX INFO: renamed from: contrast--OWjLjI, reason: not valid java name */
    public static final double m9253contrastOWjLjI(long j, long j2) {
        double dM9254luminance8_81llA = m9254luminance8_81llA(j);
        double dM9254luminance8_81llA2 = m9254luminance8_81llA(j2);
        return (Math.max(dM9254luminance8_81llA, dM9254luminance8_81llA2) + 0.05d) / (Math.min(dM9254luminance8_81llA, dM9254luminance8_81llA2) + 0.05d);
    }

    private static final double luminance_8_81llA$channel(float f) {
        return f <= 0.03928f ? ((double) f) / 12.92d : Math.pow((((double) f) + 0.055d) / 1.055d, 2.4d);
    }

    /* JADX INFO: renamed from: luminance-8_81llA, reason: not valid java name */
    public static final double m9254luminance8_81llA(long j) {
        return (luminance_8_81llA$channel(Color.m3848getRedimpl(j)) * 0.2126d) + (luminance_8_81llA$channel(Color.m3847getGreenimpl(j)) * 0.7152d) + (luminance_8_81llA$channel(Color.m3845getBlueimpl(j)) * 0.0722d);
    }
}
