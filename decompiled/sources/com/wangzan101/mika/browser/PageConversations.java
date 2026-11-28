package com.wangzan101.mika.browser;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.PageOrigin;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: PageConversations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/browser/PageConversations;", "", "<init>", "()V", "SAME_SITE_MS", "", "pick", "Lcom/wangzan101/mika/chat/ConversationSummary;", McpCategory.ALL, "", ImagesContract.URL, "", MainScreenWatch.KEY_NOW, "origin", "Lcom/wangzan101/mika/chat/PageOrigin;", TerminalActivity.EXTRA_TITLE, "pageKey", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageConversations {
    public static final int $stable = 0;
    public static final PageConversations INSTANCE = new PageConversations();
    public static final long SAME_SITE_MS = 7200000;

    private PageConversations() {
    }

    public final ConversationSummary pick(List<ConversationSummary> all, String url, long now) {
        Object obj;
        Object next;
        PageConversations pageConversations;
        PageOrigin page;
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(url, "url");
        String strPageKey = pageKey(url);
        String strHost = WebUrlPolicy.INSTANCE.host(url);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : all) {
            if (((ConversationSummary) obj2).getPage() != null) {
                arrayList.add(obj2);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.browser.PageConversations$pick$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((ConversationSummary) t2).getUpdatedAt()), Long.valueOf(((ConversationSummary) t).getUpdatedAt()));
            }
        });
        Iterator it = listSortedWith.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            pageConversations = INSTANCE;
            page = ((ConversationSummary) next).getPage();
            Intrinsics.checkNotNull(page);
        } while (!Intrinsics.areEqual(pageConversations.pageKey(page.getUrl()), strPageKey));
        ConversationSummary conversationSummary = (ConversationSummary) next;
        if (conversationSummary != null) {
            return conversationSummary;
        }
        for (Object obj3 : listSortedWith) {
            ConversationSummary conversationSummary2 = (ConversationSummary) obj3;
            if (strHost != null) {
                PageOrigin page2 = conversationSummary2.getPage();
                Intrinsics.checkNotNull(page2);
                if (Intrinsics.areEqual(page2.getHost(), strHost)) {
                    long updatedAt = now - conversationSummary2.getUpdatedAt();
                    if (0 <= updatedAt && updatedAt < 7200001) {
                        obj = obj3;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return (ConversationSummary) obj;
    }

    public final PageOrigin origin(String url, String title) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        String strHost = WebUrlPolicy.INSTANCE.host(url);
        if (strHost == null) {
            return null;
        }
        if (!StringsKt.startsWith(url, ProxyConfig.MATCH_HTTP, true)) {
            strHost = null;
        }
        if (strHost == null) {
            return null;
        }
        return new PageOrigin(url, strHost, StringsKt.trim((CharSequence) title).toString());
    }

    public final String pageKey(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.trimEnd(StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null), IOUtils.DIR_SEPARATOR_UNIX);
    }
}
