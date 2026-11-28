package com.wangzan101.mika.voicecall.ui;

import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VoiceCallBall.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/DotBall;", "", "count", "", "<init>", "(I)V", "dots", "", "Lcom/wangzan101/mika/voicecall/ui/Dot;", "[Lcom/wangzan101/mika/voicecall/ui/Dot;", "webPairs", "", "sx", "", "sy", "sr", "sd", "sz", "order", "weights", "lastT", "", "smoothLevel", "orbitTiltX", "orbitTiltY", "orbitSpeed", "draw", "", "scope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shape", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallShape;", "level", "t", "static", "", "dotRadius", "near", "Landroidx/compose/ui/graphics/Color;", "far", "draw-56GKwuk", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/wangzan101/mika/voicecall/ui/VoiceCallShape;FFZFJJ)V", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class DotBall {

    @Deprecated
    public static final float BALL_SCALE = 0.82f;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int ORBIT_COUNT = 3;

    @Deprecated
    public static final float TILT_X = 0.32f;

    @Deprecated
    public static final float WAVE_AMP = 0.26f;

    @Deprecated
    public static final float WEB_CHORD2 = 0.09f;
    private final Dot[] dots;
    private final float[] orbitSpeed;
    private final float[] orbitTiltX;
    private final float[] orbitTiltY;
    private final int[] order;
    private final float[] sd;
    private float smoothLevel;
    private final float[] sr;
    private final float[] sx;
    private final float[] sy;
    private final float[] sz;
    private final int[] webPairs;
    private final float[] weights = new float[VoiceCallShape.getEntries().size()];
    private float lastT = -1.0f;

    public DotBall(int i) {
        float fSqrt = (3.0f - ((float) Math.sqrt(5.0f))) * 3.1415927f;
        Dot[] dotArr = new Dot[i];
        for (int i2 = 0; i2 < i; i2++) {
            float f = i2;
            float f2 = 1.0f - (((0.5f + f) * 2.0f) / i);
            float fSqrt2 = (float) Math.sqrt(1.0f - (f2 * f2));
            float f3 = fSqrt * f;
            double d = f3;
            dotArr[i2] = new Dot(((float) Math.cos(d)) * fSqrt2, f2, fSqrt2 * ((float) Math.sin(d)), f3, i2 % 3, ((i2 / 3) * 6.2831855f) / (i / 3));
        }
        this.dots = dotArr;
        ArrayList arrayList = new ArrayList(i * 3);
        int length = dotArr.length;
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 1;
            int length2 = this.dots.length;
            for (int i5 = i4; i5 < length2; i5++) {
                float x = this.dots[i3].getX() - this.dots[i5].getX();
                float y = this.dots[i3].getY() - this.dots[i5].getY();
                float z = this.dots[i3].getZ() - this.dots[i5].getZ();
                if ((x * x) + (y * y) + (z * z) < 0.09f) {
                    arrayList.add(Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i5));
                }
            }
            i3 = i4;
        }
        this.webPairs = CollectionsKt.toIntArray(arrayList);
        this.sx = new float[i];
        this.sy = new float[i];
        this.sr = new float[i];
        this.sd = new float[i];
        this.sz = new float[i];
        int[] iArr = new int[i];
        for (int i6 = 0; i6 < i; i6++) {
            iArr[i6] = i6;
        }
        this.order = iArr;
        this.orbitTiltX = new float[]{0.5f, -0.9f, 1.9f};
        this.orbitTiltY = new float[]{0.0f, 0.7f, -0.5f};
        this.orbitSpeed = new float[]{0.9f, -0.7f, 1.15f};
    }

    /* JADX INFO: renamed from: draw-56GKwuk, reason: not valid java name */
    public final void m9431draw56GKwuk(DrawScope scope, VoiceCallShape shape, float level, float t, boolean z, float dotRadius, long near, long far) {
        float fCoerceAtMost;
        float f = t;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(shape, "shape");
        float fM3669getMinDimensionimpl = Size.m3669getMinDimensionimpl(scope.mo4398getSizeNHjbRc()) / 2.0f;
        float fM3670getWidthimpl = Size.m3670getWidthimpl(scope.mo4398getSizeNHjbRc()) / 2.0f;
        float fM3667getHeightimpl = Size.m3667getHeightimpl(scope.mo4398getSizeNHjbRc()) / 2.0f;
        float f2 = this.lastT;
        float f3 = 0.0f;
        float fCoerceIn = (f2 < 0.0f || z) ? 0.0f : RangesKt.coerceIn(f - f2, 0.0f, 0.05f);
        int length = this.weights.length;
        int i = 0;
        while (i < length) {
            float fCoerceAtMost2 = i == shape.ordinal() ? 1.0f : f3;
            float[] fArr = this.weights;
            if (this.lastT >= f3 && !z) {
                float f4 = fArr[i];
                fCoerceAtMost2 = ((fCoerceAtMost2 - f4) * RangesKt.coerceAtMost(fCoerceIn * 8.0f, 1.0f)) + f4;
            }
            fArr[i] = fCoerceAtMost2;
            i++;
            length = length;
            f3 = 0.0f;
        }
        this.lastT = f;
        if (z) {
            fCoerceAtMost = level;
        } else {
            float f5 = this.smoothLevel;
            fCoerceAtMost = f5 + ((level - f5) * RangesKt.coerceAtMost(fCoerceIn * 18.0f, 1.0f));
        }
        this.smoothLevel = fCoerceAtMost;
        double d = 0.45f * f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        double d2 = 0.32f;
        float fCos2 = (float) Math.cos(d2);
        float fSin2 = (float) Math.sin(d2);
        float[] fArr2 = this.weights;
        float fSin3 = (fArr2[1] * 0.02f * ((float) Math.sin(0.7f * f))) + 1.0f;
        int length2 = this.dots.length;
        int i2 = 0;
        while (i2 < length2) {
            Dot dot = this.dots[i2];
            int i3 = length2;
            int i4 = i2;
            float f6 = fM3670getWidthimpl;
            float f7 = fM3667getHeightimpl;
            float fSin4 = (this.smoothLevel * 0.26f * ((((float) Math.sin((dot.getTheta() * 3.0f) + (3.5f * f))) * 0.65f * ((float) Math.sin((dot.getY() * 2.5f) + (f * 2.0f)))) + 0.35f)) + 1.0f;
            double orbitAngle = dot.getOrbitAngle() + (this.orbitSpeed[dot.getOrbit()] * f);
            float fCos3 = (float) Math.cos(orbitAngle);
            float fSin5 = (float) Math.sin(orbitAngle);
            float fCos4 = (((float) Math.cos(this.orbitTiltX[dot.getOrbit()])) * 0.0f) - (((float) Math.sin(this.orbitTiltX[dot.getOrbit()])) * fSin5);
            float f8 = fSin;
            float fSin6 = (((float) Math.sin(this.orbitTiltX[dot.getOrbit()])) * 0.0f) + (fSin5 * ((float) Math.cos(this.orbitTiltX[dot.getOrbit()])));
            float fCos5 = (((float) Math.cos(this.orbitTiltY[dot.getOrbit()])) * fCos3) + (((float) Math.sin(this.orbitTiltY[dot.getOrbit()])) * fSin6);
            float fSin7 = ((-fCos3) * ((float) Math.sin(this.orbitTiltY[dot.getOrbit()]))) + (fSin6 * ((float) Math.cos(this.orbitTiltY[dot.getOrbit()])));
            float x = ((fArr2[0] + fArr2[1]) * dot.getX()) + (fArr2[2] * dot.getX() * fSin4) + (fArr2[3] * fCos5);
            float y = ((fArr2[0] + fArr2[1]) * dot.getY()) + (fArr2[2] * dot.getY() * fSin4) + (fArr2[3] * fCos4);
            float z2 = ((fArr2[0] + fArr2[1]) * dot.getZ()) + (fArr2[2] * dot.getZ() * fSin4) + (fArr2[3] * fSin7);
            float f9 = (x * fCos) + (z2 * f8);
            float f10 = ((-x) * f8) + (z2 * fCos);
            float f11 = (y * fCos2) - (f10 * fSin2);
            float f12 = (y * fSin2) + (f10 * fCos2);
            float f13 = 3.4f / (3.4f - f12);
            this.sx[i4] = (f9 * fM3669getMinDimensionimpl * f13 * 0.82f * fSin3) + f6;
            this.sy[i4] = f7 + (f11 * fM3669getMinDimensionimpl * f13 * 0.82f * fSin3);
            this.sr[i4] = fM3669getMinDimensionimpl * dotRadius * f13;
            this.sd[i4] = RangesKt.coerceIn((1.3f + f12) / 2.6f, 0.0f, 1.0f);
            this.sz[i4] = f12;
            length2 = i3;
            fM3670getWidthimpl = f6;
            fM3667getHeightimpl = f7;
            fSin = f8;
            i2 = i4 + 1;
            f = t;
        }
        float f14 = 1.0f;
        int i5 = length2;
        for (int i6 = 1; i6 < i5; i6++) {
            int i7 = this.order[i6];
            float f15 = this.sz[i7];
            int i8 = i6 - 1;
            while (i8 >= 0) {
                float[] fArr3 = this.sz;
                int[] iArr = this.order;
                int i9 = iArr[i8];
                if (fArr3[i9] <= f15) {
                    break;
                }
                iArr[i8 + 1] = i9;
                i8--;
            }
            this.order[i8 + 1] = i7;
        }
        float f16 = fArr2[0];
        if (f16 > 0.01f) {
            int length3 = this.webPairs.length / 2;
            int i10 = 0;
            while (i10 < length3) {
                int[] iArr2 = this.webPairs;
                int i11 = i10 * 2;
                int i12 = iArr2[i11];
                int i13 = iArr2[i11 + 1];
                float[] fArr4 = this.sd;
                float f17 = (fArr4[i12] + fArr4[i13]) / 2.0f;
                DrawScope.m4384drawLineNGM6Ib0$default(scope, ColorKt.m3893lerpjxsXWHM(far, near, f17), OffsetKt.Offset(this.sx[i12], this.sy[i12]), OffsetKt.Offset(this.sx[i13], this.sy[i13]), fM3669getMinDimensionimpl * 0.006f, 0, null, f16 * ((f17 * 0.3f) + 0.05f), null, 0, 432, null);
                i10++;
                length3 = length3;
                f14 = 1.0f;
            }
        }
        float f18 = f14;
        for (int i14 = 0; i14 < i5; i14++) {
            int i15 = this.order[i14];
            float f19 = this.sd[i15];
            float fSin8 = (0.62f * f19) + 0.38f;
            if (f16 > 0.01f) {
                fSin8 *= f18 - (((((float) Math.sin((2.4f * t) - (this.dots[i15].getY() * 5.0f))) * 0.3f) + 0.3f) * f16);
            }
            DrawScope.m4379drawCircleVaOC9Bg$default(scope, ColorKt.m3893lerpjxsXWHM(far, near, f19), this.sr[i15], OffsetKt.Offset(this.sx[i15], this.sy[i15]), fSin8, null, null, 0, 112, null);
        }
    }

    /* JADX INFO: compiled from: VoiceCallBall.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/DotBall$Companion;", "", "<init>", "()V", "ORBIT_COUNT", "", "WEB_CHORD2", "", "WAVE_AMP", "TILT_X", "BALL_SCALE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
