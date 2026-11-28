package com.wangzan101.mika.capsule;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleCopy;", "", "<init>", "()V", "STOP", "", "getSTOP", "()Ljava/lang/String;", "EXPAND", "getEXPAND", "TALK", "getTALK", "SWAP_SIDE", "getSWAP_SIDE", "IDLE", "describe", "view", "Lcom/wangzan101/mika/capsule/CapsuleView$Shown;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleCopy {
    public static final int $stable = 0;
    public static final String IDLE = "Mika";
    public static final CapsuleCopy INSTANCE = new CapsuleCopy();

    private CapsuleCopy() {
    }

    public final String getSTOP() {
        return UiTextKt.tr(R.string.capsule_stop, new Object[0]);
    }

    public final String getEXPAND() {
        return UiTextKt.tr(R.string.capsule_expand, new Object[0]);
    }

    public final String getTALK() {
        return UiTextKt.tr(R.string.capsule_talk, new Object[0]);
    }

    public final String getSWAP_SIDE() {
        return UiTextKt.tr(R.string.capsule_swap_side, new Object[0]);
    }

    public final String describe(CapsuleView.Shown view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getKind() == CapsuleKind.Idle) {
            return "Mika";
        }
        if (view.getKind() == CapsuleKind.Notice) {
            return UiTextKt.tr(R.string.notice_hint_capsule_desc, Integer.valueOf(view.getCount()));
        }
        if (view.getKind().getNeedsYou()) {
            return UiTextKt.tr(R.string.capsule_desc_needs, view.getText());
        }
        if (view.getKind() == CapsuleKind.Running) {
            return UiTextKt.tr(R.string.capsule_desc_running, view.getText());
        }
        if (view.getKind() == CapsuleKind.Held || view.getKind() == CapsuleKind.Cancelled) {
            return UiTextKt.tr(R.string.capsule_desc_other, view.getText());
        }
        return "Mika " + view.getText();
    }
}
