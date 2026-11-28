package com.wangzan101.mika.cap.phone.a11y;

import androidx.autofill.HintConstants;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.UnseenField;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContextPastePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\n¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ContextPastePolicy;", "", "<init>", "()V", "canProbe", "", PocketGuardManager.ENABLED, HintConstants.AUTOFILL_HINT_PASSWORD, "inList", InterfacesKt.DESCRIBED_ROLE, "", "canRetry", HelperHandoff.KEY_REASON, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextPastePolicy {
    public static final int $stable = 0;
    public static final ContextPastePolicy INSTANCE = new ContextPastePolicy();

    private ContextPastePolicy() {
    }

    public final boolean canProbe(boolean enabled, boolean password, boolean inList, String role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return (!enabled || password || inList || StringsKt.endsWith$default(role, "Button", false, 2, (Object) null)) ? false : true;
    }

    public final boolean canRetry(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return Intrinsics.areEqual(reason, AndroidScreen.INPUT_NOT_SENT) || Intrinsics.areEqual(reason, UnseenField.POINT_NOT_TYPED);
    }
}
