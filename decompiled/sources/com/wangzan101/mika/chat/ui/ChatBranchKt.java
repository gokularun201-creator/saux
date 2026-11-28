package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatBranch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a&\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a&\u0010\b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u001f\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\r\u001a-\u0010\u000e\u001a\u0004\u0018\u00010\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u000f\u001a-\u0010\u0014\u001a\u0004\u0018\u00010\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u000f\u001a\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u000bH\u0000\"\u0018\u0010\u0010\u001a\u00020\u0001*\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"canBranchAt", "", "exchanges", "", "Lcom/wangzan101/mika/chat/ui/Exchange;", "turn", "", "blocked", "canRetryAt", "turnOf", "key", "", "prefix", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "branchableTurn", "(Ljava/util/List;Ljava/lang/String;Z)Ljava/lang/Integer;", "branchable", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "getBranchable", "(Lcom/wangzan101/mika/chat/ui/ExchangeStatus;)Z", "retryableTurn", "retryText", "raw", "needsReattach", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatBranchKt {
    public static final boolean canBranchAt(List<Exchange> exchanges, int i, boolean z) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        return !z && i >= 0 && i < exchanges.size() && getBranchable(exchanges.get(i).getStatus());
    }

    public static final boolean canRetryAt(List<Exchange> exchanges, int i, boolean z) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        return canBranchAt(exchanges, i, z) && !StringsKt.isBlank(exchanges.get(i).getGoal());
    }

    private static final Integer turnOf(String str, String str2) {
        if (StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
            return StringsKt.toIntOrNull(StringsKt.removePrefix(str, (CharSequence) str2));
        }
        return null;
    }

    public static final Integer branchableTurn(List<Exchange> exchanges, String key, boolean z) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(key, "key");
        Integer numTurnOf = turnOf(key, "r");
        if (numTurnOf == null || !canBranchAt(exchanges, numTurnOf.intValue(), z)) {
            return null;
        }
        return numTurnOf;
    }

    public static final boolean getBranchable(ExchangeStatus exchangeStatus) {
        Intrinsics.checkNotNullParameter(exchangeStatus, "<this>");
        return (exchangeStatus instanceof ExchangeStatus.Done) || (exchangeStatus instanceof ExchangeStatus.Failed) || (exchangeStatus instanceof ExchangeStatus.Cancelled);
    }

    public static final Integer retryableTurn(List<Exchange> exchanges, String key, boolean z) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(key, "key");
        Integer numTurnOf = turnOf(key, "u");
        if (numTurnOf == null || !canRetryAt(exchanges, numTurnOf.intValue(), z)) {
            return null;
        }
        return numTurnOf;
    }

    public static final String retryText(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return StringsKt.trim((CharSequence) UserScreenMessage.INSTANCE.parse(AttachmentMessage.INSTANCE.parse(QuoteMessage.INSTANCE.words(AttachedPage.INSTANCE.words(raw))).getWords()).getWords()).toString();
    }

    public static final boolean needsReattach(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        AttachmentMessage.Parsed parsed = AttachmentMessage.INSTANCE.parse(QuoteMessage.INSTANCE.words(AttachedPage.INSTANCE.words(raw)));
        return parsed.getHasAttachments() || UserScreenMessage.INSTANCE.parse(parsed.getWords()).getHasScreen();
    }
}
