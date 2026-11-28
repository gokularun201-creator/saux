package com.wangzan101.mika.core.search;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: SearxngSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/search/SearxngSearch;", "Lcom/wangzan101/mika/core/search/WebSearch;", "base", "Lokhttp3/HttpUrl;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/HttpUrl;Lokhttp3/OkHttpClient;)V", "search", "Lcom/wangzan101/mika/core/search/WebSearchResult;", SearchIntents.EXTRA_QUERY, "", "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearxngSearch implements WebSearch {
    private final HttpUrl base;
    private final OkHttpClient client;

    public SearxngSearch(HttpUrl base, OkHttpClient client) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(client, "client");
        this.base = base;
        this.client = client;
    }

    public /* synthetic */ SearxngSearch(HttpUrl httpUrl, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpUrl, (i & 2) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient);
    }

    @Override // com.wangzan101.mika.core.search.WebSearch
    public Object search(String str, int i, Continuation<? super WebSearchResult> continuation) {
        String strPrevious;
        final int iCoerceIn = RangesKt.coerceIn(i, 1, 10);
        List<String> listPathSegments = this.base.pathSegments();
        ListIterator<String> listIterator = listPathSegments.listIterator(listPathSegments.size());
        do {
            if (!listIterator.hasPrevious()) {
                strPrevious = null;
                break;
            }
            strPrevious = listIterator.previous();
        } while (strPrevious.length() <= 0);
        return SearchHttp.INSTANCE.call(this.client, new Request.Builder().url((Intrinsics.areEqual(strPrevious, "search") ? this.base.newBuilder() : this.base.newBuilder().addPathSegment("search")).addQueryParameter("q", str).addQueryParameter("format", "json").build()).get().build(), new Function1() { // from class: com.wangzan101.mika.core.search.SearxngSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearxngSearch.search$lambda$1((Response) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.search.SearxngSearch$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearxngSearch.search$lambda$2(this.f$0, iCoerceIn, (JsonObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$1(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.code() == 403) {
            return new WebSearchResult.Failure("json_disabled", "The SearXNG instance refused JSON output (HTTP 403); its owner must add json to search.formats in settings.yml. Use the browser meanwhile.", null, 4, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$2(SearxngSearch searxngSearch, int i, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return searxngSearch.parse(root, i);
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        Object obj = root.get("results");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return new WebSearchResult.Failure("invalid_response", "The SearXNG response has no results array.", null, 4, null);
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            WebSearchHit webSearchHitHit = jsonObject == null ? null : SearchHttp.INSTANCE.hit(SearchHttp.INSTANCE.text(jsonObject, TerminalActivity.EXTRA_TITLE), SearchHttp.INSTANCE.text(jsonObject, ImagesContract.URL), SearchHttp.INSTANCE.text(jsonObject, "content"));
            if (webSearchHitHit != null) {
                arrayList.add(webSearchHitHit);
            }
        }
        return new WebSearchResult.Success(CollectionsKt.take(arrayList, count));
    }
}
