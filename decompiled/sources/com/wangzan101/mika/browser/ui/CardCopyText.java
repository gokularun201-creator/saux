package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: BrowserPageAsk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/browser/ui/CardCopyText;", "", "<init>", "()V", "NEW_CHAT", "", "getNEW_CHAT", "()Ljava/lang/String;", "CONTINUE_LAST", "getCONTINUE_LAST", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CardCopyText {
    public static final CardCopyText INSTANCE = new CardCopyText();

    private CardCopyText() {
    }

    public final String getNEW_CHAT() {
        return UiTextKt.tr(R.string.chat_new, new Object[0]);
    }

    public final String getCONTINUE_LAST() {
        return UiTextKt.tr(R.string.card_continue_last, new Object[0]);
    }
}
