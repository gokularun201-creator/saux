package com.wangzan101.mika.core.search;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: ExaSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/search/ExaSearch;", "Lcom/wangzan101/mika/core/search/WebSearch;", VoiceVendors.F_API_KEY, "", "client", "Lokhttp3/OkHttpClient;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;)V", "key", "search", "Lcom/wangzan101/mika/core/search/WebSearchResult;", SearchIntents.EXTRA_QUERY, "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExaSearch implements WebSearch {
    public static final String URL = "https://api.exa.ai/search";
    private final OkHttpClient client;
    private final String key;
    private final HttpUrl url;

    public ExaSearch(String apiKey, OkHttpClient client, HttpUrl url) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(url, "url");
        this.client = client;
        this.url = url;
        this.key = StringsKt.trim((CharSequence) apiKey).toString();
    }

    public /* synthetic */ ExaSearch(String str, OkHttpClient okHttpClient, HttpUrl httpUrl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient, (i & 4) != 0 ? HttpUrl.INSTANCE.get(URL) : httpUrl);
    }

    @Override // com.wangzan101.mika.core.search.WebSearch
    public Object search(String str, int i, Continuation<? super WebSearchResult> continuation) {
        final int iCoerceIn = RangesKt.coerceIn(i, 1, 10);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, SearchIntents.EXTRA_QUERY, str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "numResults", Boxing.boxInt(iCoerceIn));
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "contents", new Function1() { // from class: com.wangzan101.mika.core.search.ExaSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExaSearch.search$lambda$1$lambda$0((JsonObjectBuilder) obj);
            }
        });
        return SearchHttp.call$default(SearchHttp.INSTANCE, this.client, new Request.Builder().url(this.url).header("Authorization", "Bearer " + this.key).post(SearchHttp.INSTANCE.json(jsonObjectBuilder.build())).build(), null, new Function1() { // from class: com.wangzan101.mika.core.search.ExaSearch$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExaSearch.search$lambda$2(this.f$0, iCoerceIn, (JsonObject) obj);
            }
        }, continuation, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit search$lambda$1$lambda$0(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "highlights", (Boolean) true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$2(ExaSearch exaSearch, int i, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return exaSearch.parse(root, i);
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        ArrayList arrayListEmptyList;
        WebSearchHit webSearchHitHit;
        String contentOrNull;
        Object obj = root.get("results");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return new WebSearchResult.Failure("invalid_response", "The Exa response has no results array.", null, 4, null);
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject == null) {
                webSearchHitHit = null;
            } else {
                Object obj2 = jsonObject.get((Object) "highlights");
                JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                if (jsonArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (JsonElement jsonElement2 : jsonArray2) {
                        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                        String string = (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? null : StringsKt.trim((CharSequence) contentOrNull).toString();
                        if (string != null) {
                            arrayList2.add(string);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        if (((String) obj3).length() > 0) {
                            arrayList3.add(obj3);
                        }
                    }
                    arrayListEmptyList = arrayList3;
                } else {
                    arrayListEmptyList = null;
                }
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayListEmptyList, " … ", null, null, 0, null, null, 62, null);
                if (StringsKt.isBlank(strJoinToString$default)) {
                    String strText = SearchHttp.INSTANCE.text(jsonObject, ShellService.KEY_COPY_SUMMARY);
                    if (StringsKt.isBlank(strText)) {
                        strText = SearchHttp.INSTANCE.text(jsonObject, "text");
                    }
                    strJoinToString$default = strText;
                }
                webSearchHitHit = SearchHttp.INSTANCE.hit(SearchHttp.INSTANCE.text(jsonObject, TerminalActivity.EXTRA_TITLE), SearchHttp.INSTANCE.text(jsonObject, ImagesContract.URL), strJoinToString$default);
            }
            if (webSearchHitHit != null) {
                arrayList.add(webSearchHitHit);
            }
        }
        return new WebSearchResult.Success(CollectionsKt.take(arrayList, count));
    }
}
