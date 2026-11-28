package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.proactive.LearnRunner;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelSetupSignIn.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/SignInPage;", "", "<init>", "()V", "html", "", TerminalActivity.EXTRA_TITLE, "text", "back", "backUrl", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignInPage {
    public static final int $stable = 0;
    public static final SignInPage INSTANCE = new SignInPage();

    private SignInPage() {
    }

    private static final String html$esc(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), LearnRunner.MERGE_INTO, "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null);
    }

    public final String html(String title, String text, String back, String backUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(back, "back");
        Intrinsics.checkNotNullParameter(backUrl, "backUrl");
        return "<!doctype html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><title>" + html$esc(title) + "</title><style>body{font-family:sans-serif;margin:0;padding:48px 24px;text-align:center;color:#1d1d1f;background:#fff}p{font-size:17px;line-height:1.5}a{display:inline-block;margin-top:16px;padding:12px 28px;border-radius:999px;background:#1d1d1f;color:#fff;text-decoration:none;font-size:16px}</style></head><body><p>" + html$esc(text) + "</p><a href=\"" + html$esc(backUrl) + "\">" + html$esc(back) + "</a></body></html>";
    }
}
