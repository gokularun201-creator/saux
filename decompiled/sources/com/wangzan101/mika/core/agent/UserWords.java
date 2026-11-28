package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UserWords.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/agent/UserWords;", "", "<init>", "()V", "typed", "", "text", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "said", "saidToDesk", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserWords {
    public static final UserWords INSTANCE = new UserWords();

    private UserWords() {
    }

    public final String typed(String text, ToolDispatcher tools) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tools, "tools");
        return typed(tools.userWords(text));
    }

    public final String said(String text, ToolDispatcher tools) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tools, "tools");
        return said(tools.userWords(text));
    }

    public final String saidToDesk(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return said(AttachedPage.INSTANCE.words(UserScreenMessage.INSTANCE.parse(text).getWords()));
    }

    private final String typed(String text) {
        return AttachmentLines.INSTANCE.words(QuoteMessage.INSTANCE.words(text));
    }

    private final String said(String text) {
        QuoteMessage.Quote quote = QuoteMessage.INSTANCE.parse(text).getQuote();
        String text2 = null;
        if (quote != null) {
            if (quote.getFrom() != QuoteMessage.From.You) {
                quote = null;
            }
            if (quote != null) {
                text2 = quote.getText();
            }
        }
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{text2, typed(text)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
    }
}
