package com.wangzan101.mika.capsule;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleControls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleFullscreen;", "", "<init>", "()V", "matches", "", "width", "", "height", "statusBarVisible", KnowledgeIndex.APP, "Lcom/wangzan101/mika/capsule/CapsuleAppBounds;", "navigationInset", "leftInset", "topInset", "rightInset", "(IILjava/lang/Boolean;Lcom/wangzan101/mika/capsule/CapsuleAppBounds;IIII)Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleFullscreen {
    public static final int $stable = 0;
    public static final CapsuleFullscreen INSTANCE = new CapsuleFullscreen();

    private CapsuleFullscreen() {
    }

    public final boolean matches(int width, int height, Boolean statusBarVisible, CapsuleAppBounds app, int navigationInset, int leftInset, int topInset, int rightInset) {
        if (!Intrinsics.areEqual((Object) statusBarVisible, (Object) false) || width <= 0 || height <= 0 || app == null) {
            return false;
        }
        int i = width / 2;
        if (app.getLeft() > RangesKt.coerceIn(leftInset, 0, i)) {
            return false;
        }
        int i2 = height / 2;
        return app.getTop() <= RangesKt.coerceIn(topInset, 0, i2) && app.getRight() >= width - RangesKt.coerceIn(rightInset, 0, i) && app.getBottom() >= height - RangesKt.coerceIn(navigationInset, 0, i2);
    }
}
