package com.wangzan101.mika.takeover;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HandoverActivityCounter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a&\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¨\u0006\u0005"}, d2 = {"stoppedAt", "", TerminalActivity.EXTRA_TITLE, "appLabel", MainScreenWatch.KEY_ACTIVITY, "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HandoverActivityCounterKt {
    public static final String stoppedAt(String str, String str2, String str3) {
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        return ((str == null || Intrinsics.areEqual(str, str2)) && str3 != null) ? str3 : str;
    }
}
