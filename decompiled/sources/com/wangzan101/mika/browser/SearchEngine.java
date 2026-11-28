package com.wangzan101.mika.browser;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: SearchEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00162\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0016B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/browser/SearchEngine;", "Lcom/wangzan101/mika/browser/SearchEngineSpec;", "", "id", "", "nameRes", "", "prefix", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "Bing", "Google", "DuckDuckGo", "Baidu", "displayName", "getDisplayName", "searchUrl", SearchIntents.EXTRA_QUERY, "queryOf", ImagesContract.URL, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SearchEngine implements SearchEngineSpec {
    Bing("bing", R.string.browser_engine_bing, "https://www.bing.com/search?q="),
    Google("google", R.string.browser_engine_google, "https://www.google.com/search?q="),
    DuckDuckGo("duckduckgo", R.string.browser_engine_duckduckgo, "https://duckduckgo.com/?q="),
    Baidu("baidu", R.string.browser_engine_baidu, "https://www.baidu.com/s?wd=");

    private final String id;
    private final int nameRes;
    private final String prefix;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<SearchEngine> getEntries() {
        return $ENTRIES;
    }

    SearchEngine(String str, int i, String str2) {
        this.id = str;
        this.nameRes = i;
        this.prefix = str2;
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String getId() {
        return this.id;
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String getDisplayName() {
        return UiTextKt.tr(this.nameRes, new Object[0]);
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String searchUrl(String query) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(query, "query");
        return this.prefix + URLEncoder.encode(StringsKt.trim((CharSequence) query).toString(), "UTF-8");
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String queryOf(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.startsWith$default(url, this.prefix, false, 2, (Object) null)) {
            return SearchEngineKt.decode(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.removePrefix(url, (CharSequence) this.prefix), Typography.amp, (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null));
        }
        return null;
    }

    /* JADX INFO: compiled from: SearchEngine.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/browser/SearchEngine$Companion;", "", "<init>", "()V", "fromId", "Lcom/wangzan101/mika/browser/SearchEngine;", "id", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SearchEngine fromId(String id) {
            SearchEngine next;
            Iterator<SearchEngine> it = SearchEngine.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getId(), id)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }
}
