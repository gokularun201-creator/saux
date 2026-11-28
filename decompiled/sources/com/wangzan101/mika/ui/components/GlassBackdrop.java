package com.wangzan101.mika.ui.components;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Surfaces.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/ui/components/GlassBackdrop;", "", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "<init>", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "getLayer$app_release", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "<set-?>", "Landroidx/compose/ui/geometry/Offset;", "origin", "getOrigin-F1C5BW0$app_release", "()J", "setOrigin-k-4lQ0M$app_release", "(J)V", "origin$delegate", "Landroidx/compose/runtime/MutableState;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlassBackdrop {
    public static final int $stable = 0;
    private final GraphicsLayer layer;

    /* JADX INFO: renamed from: origin$delegate, reason: from kotlin metadata */
    private final MutableState origin;

    public GlassBackdrop(GraphicsLayer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.layer = layer;
        this.origin = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
    }

    /* JADX INFO: renamed from: getLayer$app_release, reason: from getter */
    public final GraphicsLayer getLayer() {
        return this.layer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getOrigin-F1C5BW0$app_release, reason: not valid java name */
    public final long m9142getOriginF1C5BW0$app_release() {
        return ((Offset) this.origin.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: setOrigin-k-4lQ0M$app_release, reason: not valid java name */
    public final void m9143setOrigink4lQ0M$app_release(long j) {
        this.origin.setValue(Offset.m3590boximpl(j));
    }
}
