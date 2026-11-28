package com.wangzan101.mika.core.search;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: YouSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/search/YouSearch;", "Lcom/wangzan101/mika/core/search/WebSearch;", VoiceVendors.F_API_KEY, "", "client", "Lokhttp3/OkHttpClient;", "keylessUrl", "Lokhttp3/HttpUrl;", "keyedUrl", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)V", "key", "search", "Lcom/wangzan101/mika/core/search/WebSearchResult;", SearchIntents.EXTRA_QUERY, "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class YouSearch implements WebSearch {
    public static final String KEYED_URL = "https://ydc-index.io/v1/search";
    public static final String KEYLESS_URL = "https://api.you.com/v1/agents/search";
    private final OkHttpClient client;
    private final String key;
    private final HttpUrl keyedUrl;
    private final HttpUrl keylessUrl;

    public YouSearch() {
        this(null, null, null, null, 15, null);
    }

    public YouSearch(String str, OkHttpClient client, HttpUrl keylessUrl, HttpUrl keyedUrl) {
        String string;
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(keylessUrl, "keylessUrl");
        Intrinsics.checkNotNullParameter(keyedUrl, "keyedUrl");
        this.client = client;
        this.keylessUrl = keylessUrl;
        this.keyedUrl = keyedUrl;
        String str2 = null;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null && string.length() > 0) {
            str2 = string;
        }
        this.key = str2;
    }

    public /* synthetic */ YouSearch(String str, OkHttpClient okHttpClient, HttpUrl httpUrl, HttpUrl httpUrl2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient, (i & 4) != 0 ? HttpUrl.INSTANCE.get(KEYLESS_URL) : httpUrl, (i & 8) != 0 ? HttpUrl.INSTANCE.get(KEYED_URL) : httpUrl2);
    }

    @Override // com.wangzan101.mika.core.search.WebSearch
    public Object search(String str, int i, Continuation<? super WebSearchResult> continuation) {
        Request.Builder builderPost;
        final int iCoerceIn = RangesKt.coerceIn(i, 1, 10);
        if (this.key == null) {
            builderPost = new Request.Builder().url(this.keylessUrl.newBuilder().addQueryParameter(SearchIntents.EXTRA_QUERY, str).addQueryParameter("count", String.valueOf(iCoerceIn)).build()).get();
        } else {
            Request.Builder builderHeader = new Request.Builder().url(this.keyedUrl).header("X-API-Key", this.key);
            SearchHttp searchHttp = SearchHttp.INSTANCE;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, SearchIntents.EXTRA_QUERY, str);
            JsonElementBuildersKt.put(jsonObjectBuilder, "count", Boxing.boxInt(iCoerceIn));
            Unit unit = Unit.INSTANCE;
            builderPost = builderHeader.post(searchHttp.json(jsonObjectBuilder.build()));
        }
        return SearchHttp.call$default(SearchHttp.INSTANCE, this.client, builderPost.build(), null, new Function1() { // from class: com.wangzan101.mika.core.search.YouSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return YouSearch.search$lambda$1(this.f$0, iCoerceIn, (JsonObject) obj);
            }
        }, continuation, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$1(YouSearch youSearch, int i, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return youSearch.parse(root, i);
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        ArrayList arrayListEmptyList;
        WebSearchHit webSearchHitHit;
        Object obj = root.get("results");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            return new WebSearchResult.Failure("invalid_response", "The search service response has no results object.", null, 4, null);
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "web");
        if (jsonElement == null || Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            return new WebSearchResult.Success(CollectionsKt.emptyList());
        }
        if (!(jsonElement instanceof JsonArray)) {
            return new WebSearchResult.Failure("invalid_response", "The search service response has a results.web that is not an array.", null, 4, null);
        }
        List<JsonElement> listTake = CollectionsKt.take((JsonArray) jsonElement, count);
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement2 : listTake) {
            JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject2 == null) {
                webSearchHitHit = null;
            } else {
                Object obj2 = jsonObject2.get((Object) "snippets");
                JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                if (jsonArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (JsonElement jsonElement3 : jsonArray) {
                        JsonPrimitive jsonPrimitive = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                        if (contentOrNull != null) {
                            arrayList2.add(contentOrNull);
                        }
                    }
                    arrayListEmptyList = arrayList2;
                } else {
                    arrayListEmptyList = null;
                }
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                String strText = SearchHttp.INSTANCE.text(jsonObject2, "description");
                if (StringsKt.isBlank(strText) && (strText = (String) CollectionsKt.firstOrNull(arrayListEmptyList)) == null) {
                    strText = "";
                }
                webSearchHitHit = SearchHttp.INSTANCE.hit(SearchHttp.INSTANCE.text(jsonObject2, TerminalActivity.EXTRA_TITLE), SearchHttp.INSTANCE.text(jsonObject2, ImagesContract.URL), strText);
            }
            if (webSearchHitHit != null) {
                arrayList.add(webSearchHitHit);
            }
        }
        return new WebSearchResult.Success(arrayList);
    }
}
