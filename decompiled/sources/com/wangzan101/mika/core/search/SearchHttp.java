package com.wangzan101.mika.core.search;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.JsonHttp;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: compiled from: SearchHttp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJJ\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0011H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0016J \u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/search/SearchHttp;", "", "<init>", "()V", "MAX_SNIPPET_CHARS", "", "json", "Lokhttp3/RequestBody;", "body", "Lkotlinx/serialization/json/JsonObject;", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/search/WebSearchResult;", "client", "Lokhttp3/OkHttpClient;", "request", "Lokhttp3/Request;", "special", "Lkotlin/Function1;", "Lokhttp3/Response;", "parse", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "text", "", "o", "name", "hit", "Lcom/wangzan101/mika/core/search/WebSearchHit;", TerminalActivity.EXTRA_TITLE, ImagesContract.URL, "snippet", "clip", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchHttp {
    public static final SearchHttp INSTANCE = new SearchHttp();
    private static final int MAX_SNIPPET_CHARS = 600;

    private SearchHttp() {
    }

    public final RequestBody json(JsonObject body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return JsonHttp.INSTANCE.json(body);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object call$default(SearchHttp searchHttp, OkHttpClient okHttpClient, Request request, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.search.SearchHttp.call.2
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(Response it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return searchHttp.call(okHttpClient, request, function1, function2, continuation);
    }

    public final Object call(OkHttpClient okHttpClient, Request request, Function1<? super Response, ? extends WebSearchResult> function1, Function1<? super JsonObject, ? extends WebSearchResult> function2, Continuation<? super WebSearchResult> continuation) {
        return JsonHttp.INSTANCE.call(okHttpClient, request, "search", (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? JsonHttp.AnonymousClass2.INSTANCE : function1, new Function1() { // from class: com.wangzan101.mika.core.search.SearchHttp$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchHttp.call$lambda$0((JsonHttp.Failure) obj);
            }
        }, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult call$lambda$0(JsonHttp.Failure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new WebSearchResult.Failure(it.getCode(), it.getMessage(), it.getRetryAfterSeconds());
    }

    public final String text(JsonObject o, String name) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(name, "name");
        return JsonHttp.INSTANCE.text(o, name);
    }

    public final WebSearchHit hit(String title, String url, String snippet) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(snippet, "snippet");
        if (StringsKt.isBlank(url)) {
            return null;
        }
        return new WebSearchHit(title, url, clip(StringsKt.trim((CharSequence) snippet).toString()));
    }

    private final String clip(String s) {
        if (s.codePointCount(0, s.length()) <= 600) {
            return s;
        }
        String strSubstring = s.substring(0, s.offsetByCodePoints(0, 600));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + "…";
    }
}
