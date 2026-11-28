package com.wangzan101.mika.cap.phone.a11y;

import android.view.WindowManager;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"place", "", "Landroid/view/WindowManager$LayoutParams;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/cap/phone/a11y/OverlayPlacement;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OverlayHostKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void place(WindowManager.LayoutParams layoutParams, OverlayPlacement overlayPlacement) {
        layoutParams.gravity = overlayPlacement.getGravity();
        layoutParams.x = overlayPlacement.getX();
        layoutParams.y = overlayPlacement.getY();
    }
}
