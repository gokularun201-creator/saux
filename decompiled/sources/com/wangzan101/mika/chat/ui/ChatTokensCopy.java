package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.usage.DeepSeekCost;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.UsageCopy;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatTokens.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatTokensCopy;", "", "<init>", "()V", "amount", "", "n", "", "cost", "estimate", "Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatTokensCopy {
    public static final int $stable = 0;
    public static final ChatTokensCopy INSTANCE = new ChatTokensCopy();

    private ChatTokensCopy() {
    }

    public final String amount(long n) {
        return UsageCopy.INSTANCE.tokens(n) + " Token";
    }

    public final String cost(DeepSeekCost estimate) {
        BigDecimal bigDecimalOrNull;
        BigDecimal bigDecimalOrNull2;
        Intrinsics.checkNotNullParameter(estimate, "estimate");
        String minCny = estimate.getMinCny();
        if (minCny == null || (bigDecimalOrNull = StringsKt.toBigDecimalOrNull(minCny)) == null) {
            return UiTextKt.tr(R.string.chat_task_cost_unavailable, new Object[0]);
        }
        String maxCny = estimate.getMaxCny();
        if (maxCny == null || (bigDecimalOrNull2 = StringsKt.toBigDecimalOrNull(maxCny)) == null) {
            return UiTextKt.tr(R.string.chat_task_cost_unavailable, new Object[0]);
        }
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(UiTextKt.uiLocale());
        currencyInstance.setCurrency(Currency.getInstance("CNY"));
        currencyInstance.setMinimumFractionDigits(2);
        currencyInstance.setMaximumFractionDigits(2);
        currencyInstance.setRoundingMode(RoundingMode.HALF_UP);
        String str = currencyInstance.format(bigDecimalOrNull);
        String str2 = currencyInstance.format(bigDecimalOrNull2);
        if (!Intrinsics.areEqual(str, str2)) {
            str = str + "–" + str2;
        }
        String strTr = UiTextKt.tr(R.string.chat_task_cost_estimate, str);
        return estimate.getPartial() ? UiTextKt.tr(R.string.chat_task_cost_partial, strTr) : strTr;
    }
}
