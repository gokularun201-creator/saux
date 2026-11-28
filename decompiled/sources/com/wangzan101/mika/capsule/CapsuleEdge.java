package com.wangzan101.mika.capsule;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleControls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleEdge;", "", "<init>", "()V", "hidden", "", PocketGuardManager.ENABLED, "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "pill", "needs", "", UiStates.EXPANDED, "dragging", "talking", AppsAfterTask.KEY_NOTE, "idleFor", "", "offset", "side", "Lcom/wangzan101/mika/capsule/DockSide;", "area", "Lcom/wangzan101/mika/capsule/DockArea;", "room", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleEdge {
    public static final int $stable = 0;
    public static final CapsuleEdge INSTANCE = new CapsuleEdge();

    private CapsuleEdge() {
    }

    public final boolean hidden(boolean enabled, CapsuleKind kind, boolean pill, int needs, boolean expanded, boolean dragging, boolean talking, boolean note, long idleFor) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return (!enabled || pill || kind.getNeedsYou() || kind == CapsuleKind.HandedOver || needs != 0 || expanded || dragging || talking || note || idleFor < 3000) ? false : true;
    }

    public final int offset(DockSide side, DockArea area, int room) {
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(area, "area");
        return RangesKt.coerceAtLeast((side == DockSide.Left ? area.getEdgeLeft() : area.getWidth() - area.getEdgeRight()) + room, 0);
    }
}
