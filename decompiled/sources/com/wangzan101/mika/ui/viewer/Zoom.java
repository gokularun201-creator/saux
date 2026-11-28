package com.wangzan101.mika.ui.viewer;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0016R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/Zoom;", "", "<init>", "()V", "<set-?>", "", "scale", "getScale", "()F", "setScale", "(F)V", "scale$delegate", "Landroidx/compose/runtime/MutableFloatState;", "Landroidx/compose/ui/geometry/Offset;", "offset", "getOffset-F1C5BW0", "()J", "setOffset-k-4lQ0M", "(J)V", "offset$delegate", "Landroidx/compose/runtime/MutableState;", "apply", "", "factor", "pan", "size", "Landroidx/compose/ui/unit/IntSize;", "apply-e4KHYFI", "(FJJ)V", "toggle", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class Zoom {

    /* JADX INFO: renamed from: scale$delegate, reason: from kotlin metadata */
    private final MutableFloatState scale = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);

    /* JADX INFO: renamed from: offset$delegate, reason: from kotlin metadata */
    private final MutableState offset = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);

    public final float getScale() {
        return this.scale.getFloatValue();
    }

    public final void setScale(float f) {
        this.scale.setFloatValue(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public final long m9280getOffsetF1C5BW0() {
        return ((Offset) this.offset.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: setOffset-k-4lQ0M, reason: not valid java name */
    public final void m9281setOffsetk4lQ0M(long j) {
        this.offset.setValue(Offset.m3590boximpl(j));
    }

    /* JADX INFO: renamed from: apply-e4KHYFI, reason: not valid java name */
    public final void m9279applye4KHYFI(float factor, long pan, long size) {
        setScale(RangesKt.coerceIn(getScale() * factor, 1.0f, 5.0f));
        float scale = ((getScale() - 1.0f) * IntSize.m6472getWidthimpl(size)) / 2.0f;
        float scale2 = ((getScale() - 1.0f) * IntSize.m6471getHeightimpl(size)) / 2.0f;
        m9281setOffsetk4lQ0M(OffsetKt.Offset(RangesKt.coerceIn(Offset.m3601getXimpl(m9280getOffsetF1C5BW0()) + Offset.m3601getXimpl(pan), -scale, scale), RangesKt.coerceIn(Offset.m3602getYimpl(m9280getOffsetF1C5BW0()) + Offset.m3602getYimpl(pan), -scale2, scale2)));
    }

    public final void toggle() {
        setScale(getScale() <= 1.0f ? 2.5f : 1.0f);
        m9281setOffsetk4lQ0M(Offset.INSTANCE.m3617getZeroF1C5BW0());
    }
}
