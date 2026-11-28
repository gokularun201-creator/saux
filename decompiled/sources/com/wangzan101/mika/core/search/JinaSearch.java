package com.wangzan101.mika.core.search;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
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
import okhttp3.Response;

/* JADX INFO: compiled from: JinaSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/search/JinaSearch;", "Lcom/wangzan101/mika/core/search/WebSearch;", VoiceVendors.F_API_KEY, "", "client", "Lokhttp3/OkHttpClient;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;)V", "key", "search", "Lcom/wangzan101/mika/core/search/WebSearchResult;", SearchIntents.EXTRA_QUERY, "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noResults", "response", "Lokhttp3/Response;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JinaSearch implements WebSearch {
    private static final long MAX_ERROR_BODY = 16384;
    private static final int NO_RESULTS_STATUS = 42206;
    public static final String URL = "https://s.jina.ai/";
    private final OkHttpClient client;
    private final String key;
    private final HttpUrl url;

    public JinaSearch(String apiKey, OkHttpClient client, HttpUrl url) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(url, "url");
        this.client = client;
        this.url = url;
        this.key = StringsKt.trim((CharSequence) apiKey).toString();
    }

    public /* synthetic */ JinaSearch(String str, OkHttpClient okHttpClient, HttpUrl httpUrl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient, (i & 4) != 0 ? HttpUrl.INSTANCE.get(URL) : httpUrl);
    }

    @Override // com.wangzan101.mika.core.search.WebSearch
    public Object search(String str, int i, Continuation<? super WebSearchResult> continuation) {
        final int iCoerceIn = RangesKt.coerceIn(i, 1, 10);
        Request.Builder builderHeader = new Request.Builder().url(this.url).header("Authorization", "Bearer " + this.key).header("X-Respond-With", "no-content");
        SearchHttp searchHttp = SearchHttp.INSTANCE;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "q", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "num", Boxing.boxInt(iCoerceIn));
        Unit unit = Unit.INSTANCE;
        return SearchHttp.INSTANCE.call(this.client, builderHeader.post(searchHttp.json(jsonObjectBuilder.build())).build(), new AnonymousClass2(this), new Function1() { // from class: com.wangzan101.mika.core.search.JinaSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JinaSearch.search$lambda$1(this.f$0, iCoerceIn, (JsonObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.search.JinaSearch$search$2, reason: invalid class name */
    /* JADX INFO: compiled from: JinaSearch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Response, WebSearchResult> {
        AnonymousClass2(Object obj) {
            super(1, obj, JinaSearch.class, "noResults", "noResults(Lokhttp3/Response;)Lcom/wangzan101/mika/core/search/WebSearchResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final WebSearchResult invoke(Response p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((JinaSearch) this.receiver).noResults(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$1(JinaSearch jinaSearch, int i, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return jinaSearch.parse(root, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebSearchResult noResults(Response response) {
        Object objM9749constructorimpl;
        if (response.code() != 422) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            JinaSearch jinaSearch = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(response.peekBody(16384L).string());
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        if (jsonObject == null) {
            return null;
        }
        Object obj = jsonObject.get((Object) NotificationCompat.CATEGORY_STATUS);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        Integer intOrNull = jsonPrimitive != null ? JsonElementKt.getIntOrNull(jsonPrimitive) : null;
        Object obj2 = jsonObject.get((Object) "message");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        if ((intOrNull != null && intOrNull.intValue() == NO_RESULTS_STATUS) || StringsKt.startsWith(contentOrNull, "No search results", true)) {
            return new WebSearchResult.Success(CollectionsKt.emptyList());
        }
        return null;
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        WebSearchHit webSearchHitHit;
        Object obj = root.get(McpCategory.DATA);
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return new WebSearchResult.Failure("invalid_response", "The Jina search response has no data array.", null, 4, null);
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
                String strText3 = SearchHttp.INSTANCE.text(jsonObject, "description");
                if (StringsKt.isBlank(strText3)) {
                    strText3 = SearchHttp.INSTANCE.text(jsonObject, "content");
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
