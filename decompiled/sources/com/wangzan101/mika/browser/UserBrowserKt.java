package com.wangzan101.mika.browser;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0004"}, d2 = {"findMatchIndex", "", "active", "matches", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UserBrowserKt {
    public static final int findMatchIndex(int i, int i2) {
        if (i2 > 0) {
            return RangesKt.coerceIn(i + 1, 1, i2);
        }
        return 0;
    }
}
