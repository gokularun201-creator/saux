package com.wangzan101.mika.capsule;

import com.wangzan101.mika.core.screen.uistate.UiStates;
import kotlin.Metadata;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¨\u0006\u0006"}, d2 = {"capsuleWindowVisibility", "Lcom/wangzan101/mika/capsule/CapsuleWindowVisibility;", UiStates.EXPANDED, "", "cardOut", "closing", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleControllerKt {
    public static final CapsuleWindowVisibility capsuleWindowVisibility(boolean z, boolean z2, boolean z3) {
        return new CapsuleWindowVisibility((z && z2 && !z3) ? false : true, z);
    }
}
