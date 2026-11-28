package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserPageAsk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/browser/ui/PageAskCopy;", "", "<init>", "()V", "HINT", "", "getHINT", "()Ljava/lang/String;", "FROM_PAGE", "getFROM_PAGE", "OPEN_CHAT", "getOPEN_CHAT", "MENU", "getMENU", "SELECTION", "getSELECTION", "DROP_SELECTION", "getDROP_SELECTION", "PAUSED", "getPAUSED", "PAUSED_CARD", "getPAUSED_CARD", "PAUSED_HINT", "getPAUSED_HINT", "EXPAND", "getEXPAND", "WEB", "getWEB", "APP", "getAPP", "HANDLING", "getHANDLING", "continuing", TerminalActivity.EXTRA_TITLE, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageAskCopy {
    public static final int $stable = 0;
    public static final PageAskCopy INSTANCE = new PageAskCopy();

    private PageAskCopy() {
    }

    public final String getHINT() {
        return UiTextKt.tr(R.string.browser_ask_hint, new Object[0]);
    }

    public final String getFROM_PAGE() {
        return UiTextKt.tr(R.string.browser_ask_from_page, new Object[0]);
    }

    public final String getOPEN_CHAT() {
        return UiTextKt.tr(R.string.browser_ask_open_chat, new Object[0]);
    }

    public final String getMENU() {
        return UiTextKt.tr(R.string.browser_ask_menu, new Object[0]);
    }

    public final String getSELECTION() {
        return UiTextKt.tr(R.string.browser_ask_selection, new Object[0]);
    }

    public final String getDROP_SELECTION() {
        return UiTextKt.tr(R.string.browser_ask_drop_selection, new Object[0]);
    }

    public final String getPAUSED() {
        return UiTextKt.tr(R.string.browser_ask_paused, new Object[0]);
    }

    public final String getPAUSED_CARD() {
        return UiTextKt.tr(R.string.browser_ask_paused_card, new Object[0]);
    }

    public final String getPAUSED_HINT() {
        return UiTextKt.tr(R.string.browser_ask_paused_hint, new Object[0]);
    }

    public final String getEXPAND() {
        return UiTextKt.tr(R.string.browser_ask_expand, new Object[0]);
    }

    public final String getWEB() {
        return UiTextKt.tr(R.string.browser_ask_web, new Object[0]);
    }

    public final String getAPP() {
        return UiTextKt.tr(R.string.browser_ask_app, new Object[0]);
    }

    public final String getHANDLING() {
        return UiTextKt.tr(R.string.browser_ask_handling, new Object[0]);
    }

    public final String continuing(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return UiTextKt.tr(R.string.browser_ask_continuing, title);
    }
}
