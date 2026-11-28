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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: DeepSeekSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/search/DeepSeekSearch;", "Lcom/wangzan101/mika/core/search/WebSearch;", VoiceVendors.F_API_KEY, "", "client", "Lokhttp3/OkHttpClient;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;)V", "key", "search", "Lcom/wangzan101/mika/core/search/WebSearchResult;", SearchIntents.EXTRA_QUERY, "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepSeekSearch implements WebSearch {
    public static final String URL = "https://api.deepseek.com/v1/tools/search";
    private final OkHttpClient client;
    private final String key;
    private final HttpUrl url;

    public DeepSeekSearch(String apiKey, OkHttpClient client, HttpUrl url) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(url, "url");
        this.client = client;
        this.url = url;
        this.key = StringsKt.trim((CharSequence) apiKey).toString();
    }

    public /* synthetic */ DeepSeekSearch(String str, OkHttpClient okHttpClient, HttpUrl httpUrl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient, (i & 4) != 0 ? HttpUrl.INSTANCE.get(URL) : httpUrl);
    }

    @Override // com.wangzan101.mika.core.search.WebSearch
    public Object search(String str, int i, Continuation<? super WebSearchResult> continuation) {
        final int iCoerceIn = RangesKt.coerceIn(i, 1, 10);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, SearchIntents.EXTRA_QUERY, str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "count", Boxing.boxInt(iCoerceIn));
        JsonElementBuildersKt.put(jsonObjectBuilder, "need_content", Boxing.boxBoolean(false));
        return SearchHttp.call$default(SearchHttp.INSTANCE, this.client, new Request.Builder().url(this.url).header("Authorization", "Bearer " + this.key).post(SearchHttp.INSTANCE.json(jsonObjectBuilder.build())).build(), null, new Function1() { // from class: com.wangzan101.mika.core.search.DeepSeekSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeepSeekSearch.search$lambda$1(this.f$0, iCoerceIn, (JsonObject) obj);
            }
        }, continuation, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$1(DeepSeekSearch deepSeekSearch, int i, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return deepSeekSearch.parse(root, i);
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        WebSearchHit webSearchHitHit;
        Object obj = root.get("results");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return new WebSearchResult.Failure("invalid_response", "The DeepSeek response has no results array.", null, 4, null);
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject == null) {
                webSearchHitHit = null;
            } else {
                SearchHttp searchHttp = SearchHttp.INSTANCE;
                String strText = SearchHttp.INSTANCE.text(jsonObject, TerminalActivity.EXTRA_TITLE);
                String strText2 = SearchHttp.INSTANCE.text(jsonObject, ImagesContract.URL);
                String strText3 = SearchHttp.INSTANCE.text(jsonObject, "snippet");
                if (StringsKt.isBlank(strText3)) {
                    strText3 = SearchHttp.INSTANCE.text(jsonObject, ShellService.KEY_COPY_SUMMARY);
                }
                webSearchHitHit = searchHttp.hit(strText, strText2, strText3);
            }
            if (webSearchHitHit != null) {
                arrayList.add(webSearchHitHit);
            }
        }
        return new WebSearchResult.Success(CollectionsKt.take(arrayList, count));
    }
}
