package com.wangzan101.mika.capsule;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: CapsuleContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/capsule/Morph;", "", "<init>", "()V", "width", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "getWidth", "()Landroidx/compose/animation/core/Animatable;", "<set-?>", "", "target", "getTarget", "()I", "setTarget", "(I)V", "target$delegate", "Landroidx/compose/runtime/MutableIntState;", "hold", "getHold", "setHold", "hold$delegate", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class Morph {
    private final Animatable<Float, AnimationVector1D> width = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: target$delegate, reason: from kotlin metadata */
    private final MutableIntState target = SnapshotIntStateKt.mutableIntStateOf(0);

    /* JADX INFO: renamed from: hold$delegate, reason: from kotlin metadata */
    private final MutableIntState hold = SnapshotIntStateKt.mutableIntStateOf(0);

    public final Animatable<Float, AnimationVector1D> getWidth() {
        return this.width;
    }

    public final int getTarget() {
        return this.target.getIntValue();
    }

    public final void setTarget(int i) {
        this.target.setIntValue(i);
    }

    public final int getHold() {
        return this.hold.getIntValue();
    }

    public final void setHold(int i) {
        this.hold.setIntValue(i);
    }
}
