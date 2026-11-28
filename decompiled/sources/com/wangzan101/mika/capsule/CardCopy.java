package com.wangzan101.mika.capsule;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: CapsuleCardContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\"\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010&\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/capsule/CardCopy;", "", "<init>", "()V", "STOP", "", "getSTOP", "()Ljava/lang/String;", "TAKE_OVER", "getTAKE_OVER", "RESUME", "getRESUME", "APPROVE_ONCE_ONLY", "getAPPROVE_ONCE_ONLY", "DECLINE", "getDECLINE", "SEE_PROCESS", "getSEE_PROCESS", "BACK_TO_MIKA", "getBACK_TO_MIKA", "SEND", "getSEND", "NEW_CHAT", "getNEW_CHAT", "CONTINUE_LAST", "getCONTINUE_LAST", "COLLAPSE", "getCOLLAPSE", "SCREEN", "getSCREEN", "SCREEN_LABEL", "getSCREEN_LABEL", "ZOOMED", "getZOOMED", "ZOOM_HINT", "getZOOM_HINT", "HIDE_CAPSULE", "getHIDE_CAPSULE", "hiddenHint", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardCopy {
    public static final int $stable = 0;
    public static final CardCopy INSTANCE = new CardCopy();

    private CardCopy() {
    }

    public final String getSTOP() {
        return UiTextKt.tr(R.string.chat_stop, new Object[0]);
    }

    public final String getTAKE_OVER() {
        return UiTextKt.tr(R.string.action_take_over, new Object[0]);
    }

    public final String getRESUME() {
        return UiTextKt.tr(R.string.chat_continue, new Object[0]);
    }

    public final String getAPPROVE_ONCE_ONLY() {
        return UiTextKt.tr(R.string.card_approve_once, new Object[0]);
    }

    public final String getDECLINE() {
        return UiTextKt.tr(R.string.action_decline, new Object[0]);
    }

    public final String getSEE_PROCESS() {
        return UiTextKt.tr(R.string.card_see_process, new Object[0]);
    }

    public final String getBACK_TO_MIKA() {
        return UiTextKt.tr(R.string.card_back_to_mika, new Object[0]);
    }

    public final String getSEND() {
        return UiTextKt.tr(R.string.chat_send, new Object[0]);
    }

    public final String getNEW_CHAT() {
        return UiTextKt.tr(R.string.chat_new, new Object[0]);
    }

    public final String getCONTINUE_LAST() {
        return UiTextKt.tr(R.string.card_continue_last, new Object[0]);
    }

    public final String getCOLLAPSE() {
        return UiTextKt.tr(R.string.collapse, new Object[0]);
    }

    public final String getSCREEN() {
        return UiTextKt.tr(R.string.card_screen, new Object[0]);
    }

    public final String getSCREEN_LABEL() {
        return UiTextKt.tr(R.string.card_screen_label, new Object[0]);
    }

    public final String getZOOMED() {
        return UiTextKt.tr(R.string.card_zoomed, new Object[0]);
    }

    public final String getZOOM_HINT() {
        return UiTextKt.tr(R.string.card_zoom_hint, new Object[0]);
    }

    public final String getHIDE_CAPSULE() {
        return UiTextKt.tr(R.string.capsule_hide, new Object[0]);
    }

    public final String hiddenHint() {
        return UiTextKt.tr(R.string.capsule_hidden_hint, UiTextKt.tr(R.string.settings_title, new Object[0]), UiTextKt.tr(R.string.capsule_settings_title, new Object[0]));
    }
}
