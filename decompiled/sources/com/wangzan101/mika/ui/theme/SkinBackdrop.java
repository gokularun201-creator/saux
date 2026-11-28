package com.wangzan101.mika.ui.theme;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: SkinImage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*R+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R+\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R+\u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u001f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u000b\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/ui/theme/SkinBackdrop;", "", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "<init>", "(Landroidx/compose/ui/graphics/ImageBitmap;)V", "<set-?>", "getImage", "()Landroidx/compose/ui/graphics/ImageBitmap;", "setImage", "image$delegate", "Landroidx/compose/runtime/MutableState;", "", "focus", "getFocus", "()F", "setFocus", "(F)V", "focus$delegate", "Landroidx/compose/ui/graphics/Color;", "scrim", "getScrim-0d7_KjU", "()J", "setScrim-8_81llA", "(J)V", "scrim$delegate", "Landroidx/compose/ui/geometry/Offset;", "pageOrigin", "getPageOrigin-F1C5BW0", "setPageOrigin-k-4lQ0M", "pageOrigin$delegate", "Landroidx/compose/ui/unit/IntSize;", "pageSize", "getPageSize-YbymL2g", "setPageSize-ozmzZPI", "pageSize$delegate", "draw", "", "scope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "origin", "draw-Uv8p0NA", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;J)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkinBackdrop {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: focus$delegate, reason: from kotlin metadata */
    private final MutableState focus;

    /* JADX INFO: renamed from: image$delegate, reason: from kotlin metadata */
    private final MutableState image;

    /* JADX INFO: renamed from: pageOrigin$delegate, reason: from kotlin metadata */
    private final MutableState pageOrigin;

    /* JADX INFO: renamed from: pageSize$delegate, reason: from kotlin metadata */
    private final MutableState pageSize;

    /* JADX INFO: renamed from: scrim$delegate, reason: from kotlin metadata */
    private final MutableState scrim;

    public SkinBackdrop(ImageBitmap image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(image, null, 2, null);
        this.focus = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
        this.scrim = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3832boximpl(Color.INSTANCE.m3877getTransparent0d7_KjU()), null, 2, null);
        this.pageOrigin = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
        this.pageSize = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m6464boximpl(IntSize.INSTANCE.m6477getZeroYbymL2g()), null, 2, null);
    }

    public final ImageBitmap getImage() {
        return (ImageBitmap) this.image.getValue();
    }

    public final void setImage(ImageBitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(imageBitmap, "<set-?>");
        this.image.setValue(imageBitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float getFocus() {
        return ((Number) this.focus.getValue()).floatValue();
    }

    public final void setFocus(float f) {
        this.focus.setValue(Float.valueOf(f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getScrim-0d7_KjU, reason: not valid java name */
    public final long m9258getScrim0d7_KjU() {
        return ((Color) this.scrim.getValue()).m3852unboximpl();
    }

    /* JADX INFO: renamed from: setScrim-8_81llA, reason: not valid java name */
    public final void m9261setScrim8_81llA(long j) {
        this.scrim.setValue(Color.m3832boximpl(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPageOrigin-F1C5BW0, reason: not valid java name */
    public final long m9256getPageOriginF1C5BW0() {
        return ((Offset) this.pageOrigin.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: setPageOrigin-k-4lQ0M, reason: not valid java name */
    public final void m9259setPageOrigink4lQ0M(long j) {
        this.pageOrigin.setValue(Offset.m3590boximpl(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPageSize-YbymL2g, reason: not valid java name */
    public final long m9257getPageSizeYbymL2g() {
        return ((IntSize) this.pageSize.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: setPageSize-ozmzZPI, reason: not valid java name */
    public final void m9260setPageSizeozmzZPI(long j) {
        this.pageSize.setValue(IntSize.m6464boximpl(j));
    }

    /* JADX INFO: renamed from: draw-Uv8p0NA, reason: not valid java name */
    public final void m9255drawUv8p0NA(DrawScope scope, long origin) {
        DrawContext drawContext;
        long j;
        DrawContext drawContext2;
        Intrinsics.checkNotNullParameter(scope, "scope");
        float fM6472getWidthimpl = IntSize.m6472getWidthimpl(m9257getPageSizeYbymL2g());
        float fM6471getHeightimpl = IntSize.m6471getHeightimpl(m9257getPageSizeYbymL2g());
        float fM3670getWidthimpl = Size.m3670getWidthimpl(scope.mo4398getSizeNHjbRc());
        float fM3667getHeightimpl = Size.m3667getHeightimpl(scope.mo4398getSizeNHjbRc());
        int iM3831getIntersectrtfAjoo = ClipOp.INSTANCE.m3831getIntersectrtfAjoo();
        DrawContext drawContext3 = scope.getDrawContext();
        long jMo4319getSizeNHjbRc = drawContext3.mo4319getSizeNHjbRc();
        drawContext3.getCanvas().save();
        try {
            drawContext3.getTransform().mo4322clipRectN_I0leg(0.0f, 0.0f, fM3670getWidthimpl, fM3667getHeightimpl, iM3831getIntersectrtfAjoo);
            if (fM6472getWidthimpl <= 0.0f || fM6471getHeightimpl <= 0.0f) {
                j = jMo4319getSizeNHjbRc;
                drawContext2 = drawContext3;
            } else {
                try {
                    float fMax = Math.max(fM6472getWidthimpl / getImage().getWidth(), fM6471getHeightimpl / getImage().getHeight());
                    float width = getImage().getWidth() * fMax;
                    float height = getImage().getHeight() * fMax;
                    float fM3601getXimpl = ((fM6472getWidthimpl - width) / 2.0f) - (Offset.m3601getXimpl(origin) - Offset.m3601getXimpl(m9256getPageOriginF1C5BW0()));
                    float focus = (((fM6471getHeightimpl - height) * (getFocus() + 1.0f)) / 2.0f) - (Offset.m3602getYimpl(origin) - Offset.m3602getYimpl(m9256getPageOriginF1C5BW0()));
                    j = jMo4319getSizeNHjbRc;
                    drawContext2 = drawContext3;
                    try {
                        DrawScope.m4381drawImageAZ2fEMs$default(scope, getImage(), IntOffset.INSTANCE.m6440getZeronOccac(), IntSizeKt.IntSize(getImage().getWidth(), getImage().getHeight()), IntOffsetKt.IntOffset(MathKt.roundToInt(fM3601getXimpl), MathKt.roundToInt(focus)), IntSizeKt.IntSize(MathKt.roundToInt(width), MathKt.roundToInt(height)), 0.0f, null, null, 0, FilterQuality.INSTANCE.m3941getHighfv9h1I(), 480, null);
                    } catch (Throwable th) {
                        th = th;
                        drawContext = drawContext2;
                        jMo4319getSizeNHjbRc = j;
                        drawContext.getCanvas().restore();
                        drawContext.mo4320setSizeuvyYCjk(jMo4319getSizeNHjbRc);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    drawContext = drawContext3;
                    drawContext.getCanvas().restore();
                    drawContext.mo4320setSizeuvyYCjk(jMo4319getSizeNHjbRc);
                    throw th;
                }
            }
            DrawScope.m4392drawRectnJ9OG0$default(scope, m9258getScrim0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            drawContext2.getCanvas().restore();
            drawContext2.mo4320setSizeuvyYCjk(j);
        } catch (Throwable th3) {
            th = th3;
            drawContext = drawContext3;
        }
    }
}
