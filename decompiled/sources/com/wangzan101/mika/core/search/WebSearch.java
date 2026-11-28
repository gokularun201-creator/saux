package com.wangzan101.mika.core.search;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: WebSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/search/WebSearch;", "", "search", "Lcom/wangzan101/mika/core/search/WebSearchResult;", SearchIntents.EXTRA_QUERY, "", "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebSearch {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MAX_COUNT = 10;

    Object search(String str, int i, Continuation<? super WebSearchResult> continuation);

    /* JADX INFO: compiled from: WebSearch.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/search/WebSearch$Companion;", "", "<init>", "()V", "MAX_COUNT", "", "parseEndpoint", "Lokhttp3/HttpUrl;", "raw", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MAX_COUNT = 10;

        private Companion() {
        }

        public final HttpUrl parseEndpoint(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) raw).toString());
            if (httpUrl == null || !((Intrinsics.areEqual(httpUrl.scheme(), ProxyConfig.MATCH_HTTPS) || Intrinsics.areEqual(httpUrl.scheme(), ProxyConfig.MATCH_HTTP)) && httpUrl.query() == null && httpUrl.fragment() == null && httpUrl.username().length() == 0 && httpUrl.password().length() == 0)) {
                return null;
            }
            return httpUrl;
        }
    }
}
