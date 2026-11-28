package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.settings.AppAccessStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareChoice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"applyShareChoice", "", "choice", "", "pkg", "", "store", "Lcom/wangzan101/mika/settings/AppAccessStore;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShareChoiceKt {
    public static final boolean applyShareChoice(int i, String pkg, AppAccessStore store) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(store, "store");
        if (i == 1) {
            store.setShareAllowed(pkg, true);
            return true;
        }
        if (i != 2) {
            return false;
        }
        store.setBlocked(pkg, false);
        return true;
    }
}
