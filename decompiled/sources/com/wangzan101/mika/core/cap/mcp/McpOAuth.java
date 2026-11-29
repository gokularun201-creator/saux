package com.wangzan101.mika.core.cap.mcp;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.oauth.Pkce;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SkinSpec;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpOAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001LB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fJ8\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010#J$\u0010$\u001a\u0004\u0018\u00010%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150'2\u0006\u0010\u001a\u001a\u00020\u001bJ\"\u0010(\u001a\u00020\u00152\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150'2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010)\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015J0\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0082@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f002\u0006\u00101\u001a\u00020\u000fH\u0002J\u001e\u00102\u001a\u0004\u0018\u0001032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f00H\u0082@¢\u0006\u0002\u00105J\u0018\u00106\u001a\u0004\u0018\u0001032\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u000fH\u0002J\u0016\u0010:\u001a\u00020,2\u0006\u00109\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010J\u001e\u0010;\u001a\u00020,2\u0006\u00109\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=H\u0082@¢\u0006\u0002\u0010>J&\u0010?\u001a\u00020,2\u0006\u00109\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020EH\u0082@¢\u0006\u0002\u0010FJ\u0012\u0010G\u001a\u0004\u0018\u0001032\u0006\u0010H\u001a\u00020\u0015H\u0002J\u0010\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpOAuth;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "<init>", "(Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function0;)V", "json", "Lkotlinx/serialization/json/Json;", "client", "discover", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuthServer;", "serverUrl", "Lokhttp3/HttpUrl;", "(Lokhttp3/HttpUrl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuthRegistration;", "server", "redirectUri", "", "clientName", "(Lcom/wangzan101/mika/core/cap/mcp/McpOAuthServer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorizeUrl", "registration", "attempt", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuthAttempt;", "resource", "exchange", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuthTokens;", "code", "(Lcom/wangzan101/mika/core/cap/mcp/McpOAuthServer;Lcom/wangzan101/mika/core/cap/mcp/McpOAuthRegistration;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpOAuthAttempt;Lokhttp3/HttpUrl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "tokens", "(Lcom/wangzan101/mika/core/cap/mcp/McpOAuthTokens;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCallbackError", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuthException;", "params", "", "readCode", "newAttempt", "readTokens", "response", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuth$OAuthHttp;", "tokenEndpoint", "(Lcom/wangzan101/mika/core/cap/mcp/McpOAuth$OAuthHttp;Lcom/wangzan101/mika/core/cap/mcp/McpOAuthRegistration;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authServerMetadataUrls", "", "issuer", "fetchMetadata", "Lkotlinx/serialization/json/JsonObject;", "urls", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeResourceMetadata", "requireSafeEndpoint", "", ImagesContract.URL, "get", "postForm", "form", "Lokhttp3/FormBody;", "(Lokhttp3/HttpUrl;Lokhttp3/FormBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postJson", "body", "type", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRaw", "request", "Lokhttp3/Request;", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseObject", "text", "isLoopbackHost", "", "host", "OAuthHttp", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpOAuth {
    private final OkHttpClient client;
    private final OkHttpClient http;
    private final Json json;
    private final Function0<Long> now;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$discover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0, 1, 2, 2}, l = {81, 87, SkinSpec.MAX_SCRIM}, m = "discover", n = {"serverUrl", "serverUrl", "serverUrl", "resourceMetadata"}, s = {"L$0", "L$0", "L$0", "L$1"})
    static final class C12661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12661(Continuation<? super C12661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.discover(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$exchange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0, 0, 0}, l = {163, 163}, m = "exchange", n = {"server", "registration", "resource"}, s = {"L$0", "L$1", "L$2"})
    static final class C12671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12671(Continuation<? super C12671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.exchange(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$fetchMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {}, l = {247}, m = "fetchMetadata", n = {}, s = {})
    static final class C12681 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12681(Continuation<? super C12681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.fetchMetadata(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$probeResourceMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {}, l = {260, 271}, m = "probeResourceMetadata", n = {}, s = {})
    static final class C12691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12691(Continuation<? super C12691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.probeResourceMetadata(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0, 0, 0, 0, 1}, l = {179, 179}, m = "refresh", n = {"tokens", "refresh", "endpoint", "registration", "refresh"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C12701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C12701(Continuation<? super C12701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.refresh(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$register$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {}, l = {122}, m = "register", n = {}, s = {})
    static final class C12711 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12711(Continuation<? super C12711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.register(null, null, null, this);
        }
    }

    public McpOAuth(OkHttpClient http, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(now, "now");
        this.http = http;
        this.now = now;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpOAuth$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpOAuth.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.client = http.newBuilder().callTimeout(20L, TimeUnit.SECONDS).followRedirects(false).followSslRedirects(false).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ McpOAuth(OkHttpClient okHttpClient, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x024a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0262  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object discover(HttpUrl httpUrl, Continuation<? super McpOAuthServer> continuation) throws McpOAuthException {
        C12661 c12661;
        HttpUrl httpUrl2;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonArray jsonArray;
        HttpUrl httpUrlBuild;
        Object objFetchMetadata;
        JsonObject jsonObject2;
        HttpUrl httpUrl3;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonObject jsonObject3;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive2;
        String contentOrNull2;
        HttpUrl httpUrl4;
        JsonPrimitive jsonPrimitive3;
        String contentOrNull3;
        HttpUrl httpUrl5;
        HttpUrl httpUrl6;
        String str;
        String contentOrNull4;
        HttpUrl httpUrl7;
        JsonPrimitive jsonPrimitive4;
        String contentOrNull5;
        HttpUrl httpUrl8;
        if (continuation instanceof C12661) {
            c12661 = (C12661) continuation;
            if ((c12661.label & Integer.MIN_VALUE) != 0) {
                c12661.label -= Integer.MIN_VALUE;
            } else {
                c12661 = new C12661(continuation);
            }
        } else {
            c12661 = new C12661(continuation);
        }
        Object objFetchMetadata2 = c12661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12661.label;
        if (i != 0) {
            if (i == 1) {
                httpUrl2 = (HttpUrl) c12661.L$0;
                ResultKt.throwOnFailure(objFetchMetadata2);
            } else if (i == 2) {
                httpUrl2 = (HttpUrl) c12661.L$0;
                ResultKt.throwOnFailure(objFetchMetadata2);
                jsonObject = (JsonObject) objFetchMetadata2;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) "authorization_servers");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonArray) {
                    jsonArray = (JsonArray) jsonElement;
                } else {
                    jsonArray = null;
                }
                if (jsonArray != null || (jsonElement2 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray)) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (httpUrlBuild = HttpUrl.INSTANCE.parse(contentOrNull)) == null) {
                    httpUrlBuild = httpUrl2.newBuilder().encodedPath("/").query(null).build();
                }
                List<HttpUrl> listAuthServerMetadataUrls = authServerMetadataUrls(httpUrlBuild);
                c12661.L$0 = httpUrl2;
                c12661.L$1 = jsonObject;
                c12661.label = 3;
                objFetchMetadata = fetchMetadata(listAuthServerMetadataUrls, c12661);
                if (objFetchMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonObject2 = jsonObject;
                objFetchMetadata2 = objFetchMetadata;
                httpUrl3 = httpUrl2;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jsonObject2 = (JsonObject) c12661.L$1;
                httpUrl3 = (HttpUrl) c12661.L$0;
                ResultKt.throwOnFailure(objFetchMetadata2);
            }
            jsonObject3 = (JsonObject) objFetchMetadata2;
            if (jsonObject3 != null) {
                throw new McpOAuthException("oauth_server_metadata_missing", null, 2, null);
            }
            jsonElement3 = (JsonElement) jsonObject3.get((Object) "authorization_endpoint");
            if (jsonElement3 != null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null || (httpUrl4 = HttpUrl.INSTANCE.parse(contentOrNull2)) == null) {
                throw new McpOAuthException("oauth_authorization_endpoint_missing", null, 2, null);
            }
            JsonElement jsonElement4 = (JsonElement) jsonObject3.get((Object) "token_endpoint");
            if (jsonElement4 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null || (httpUrl5 = HttpUrl.INSTANCE.parse(contentOrNull3)) == null) {
                throw new McpOAuthException("oauth_token_endpoint_missing", null, 2, null);
            }
            requireSafeEndpoint(httpUrl4);
            requireSafeEndpoint(httpUrl5);
            JsonElement jsonElement5 = (JsonElement) jsonObject3.get((Object) "registration_endpoint");
            if (jsonElement5 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (contentOrNull5 = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null || (httpUrl8 = HttpUrl.INSTANCE.parse(contentOrNull5)) == null) {
                httpUrl6 = null;
            } else {
                requireSafeEndpoint(httpUrl8);
                httpUrl6 = httpUrl8;
            }
            JsonElement jsonElement6 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "resource") : null;
            JsonPrimitive jsonPrimitive5 = jsonElement6 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement6 : null;
            HttpUrl httpUrl9 = (jsonPrimitive5 == null || (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null || (httpUrl7 = HttpUrl.INSTANCE.parse(contentOrNull4)) == null) ? httpUrl3 : httpUrl7;
            JsonElement jsonElement7 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "scopes_supported") : null;
            JsonArray jsonArray2 = jsonElement7 instanceof JsonArray ? (JsonArray) jsonElement7 : null;
            if (jsonArray2 != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<JsonElement> it = jsonArray2.iterator();
                while (it.hasNext()) {
                    String contentOrNull6 = JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(it.next()));
                    if (contentOrNull6 != null) {
                        arrayList.add(contentOrNull6);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!StringsKt.isBlank((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                if (strJoinToString$default == null || strJoinToString$default.length() <= 0) {
                    str = null;
                } else {
                    str = strJoinToString$default;
                }
            } else {
                str = null;
            }
            return new McpOAuthServer(httpUrl4, httpUrl5, httpUrl6, httpUrl9, str);
        }
        ResultKt.throwOnFailure(objFetchMetadata2);
        HttpUrl[] httpUrlArr = new HttpUrl[2];
        httpUrlArr[0] = httpUrl.newBuilder().encodedPath("/.well-known/oauth-protected-resource").query(null).build();
        HttpUrl httpUrlBuild2 = httpUrl.newBuilder().encodedPath("/.well-known/oauth-protected-resource" + httpUrl.encodedPath()).query(null).build();
        if (httpUrl.encodedPath().length() <= 0 || Intrinsics.areEqual(httpUrl.encodedPath(), "/")) {
            httpUrlBuild2 = null;
        }
        httpUrlArr[1] = httpUrlBuild2;
        List<HttpUrl> listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) httpUrlArr);
        httpUrl2 = httpUrl;
        c12661.L$0 = httpUrl2;
        c12661.label = 1;
        objFetchMetadata2 = fetchMetadata(listListOfNotNull, c12661);
        if (objFetchMetadata2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        jsonObject = (JsonObject) objFetchMetadata2;
        if (jsonObject == null) {
            c12661.L$0 = httpUrl2;
            c12661.label = 2;
            objFetchMetadata2 = probeResourceMetadata(httpUrl2, c12661);
            if (objFetchMetadata2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonObject = (JsonObject) objFetchMetadata2;
        }
        if (jsonObject != null) {
            jsonElement = (JsonElement) jsonObject.get((Object) "authorization_servers");
        } else {
            jsonElement = null;
        }
        if (jsonElement instanceof JsonArray) {
            jsonArray = (JsonArray) jsonElement;
        } else {
            jsonArray = null;
        }
        if (jsonArray != null) {
            httpUrlBuild = httpUrl2.newBuilder().encodedPath("/").query(null).build();
        } else {
            httpUrlBuild = httpUrl2.newBuilder().encodedPath("/").query(null).build();
        }
        List<HttpUrl> listAuthServerMetadataUrls2 = authServerMetadataUrls(httpUrlBuild);
        c12661.L$0 = httpUrl2;
        c12661.L$1 = jsonObject;
        c12661.label = 3;
        objFetchMetadata = fetchMetadata(listAuthServerMetadataUrls2, c12661);
        if (objFetchMetadata == coroutine_suspended) {
            return coroutine_suspended;
        }
        jsonObject2 = jsonObject;
        objFetchMetadata2 = objFetchMetadata;
        httpUrl3 = httpUrl2;
        jsonObject3 = (JsonObject) objFetchMetadata2;
        if (jsonObject3 != null) {
            throw new McpOAuthException("oauth_server_metadata_missing", null, 2, null);
        }
        jsonElement3 = (JsonElement) jsonObject3.get((Object) "authorization_endpoint");
        if (jsonElement3 != null) {
        }
        throw new McpOAuthException("oauth_authorization_endpoint_missing", null, 2, null);
    }

    public static /* synthetic */ Object register$default(McpOAuth mcpOAuth, McpOAuthServer mcpOAuthServer, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "Saux";
        }
        return mcpOAuth.register(mcpOAuthServer, str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object register(McpOAuthServer mcpOAuthServer, String str, String str2, Continuation<? super McpOAuthRegistration> continuation) throws McpOAuthException {
        C12711 c12711;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonPrimitive jsonPrimitive2;
        String contentOrNull2;
        if (continuation instanceof C12711) {
            c12711 = (C12711) continuation;
            if ((c12711.label & Integer.MIN_VALUE) != 0) {
                c12711.label -= Integer.MIN_VALUE;
            } else {
                c12711 = new C12711(continuation);
            }
        } else {
            c12711 = new C12711(continuation);
        }
        Object objPostJson = c12711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12711.label;
        String str3 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objPostJson);
            HttpUrl registrationEndpoint = mcpOAuthServer.getRegistrationEndpoint();
            if (registrationEndpoint == null) {
                throw new McpOAuthException("oauth_registration_unsupported", null, 2, null);
            }
            requireSafeEndpoint(registrationEndpoint);
            String string = new JsonObject(MapsKt.mapOf(TuplesKt.to("client_name", JsonElementKt.JsonPrimitive(str2)), TuplesKt.to("redirect_uris", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive(str)))), TuplesKt.to("grant_types", new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive("authorization_code"), JsonElementKt.JsonPrimitive("refresh_token")}))), TuplesKt.to("response_types", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("code")))), TuplesKt.to("token_endpoint_auth_method", JsonElementKt.JsonPrimitive(ProviderStore.USE_NONE)))).toString();
            c12711.label = 1;
            objPostJson = postJson(registrationEndpoint, string, "application/json", c12711);
            if (objPostJson == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPostJson);
        }
        OAuthHttp oAuthHttp = (OAuthHttp) objPostJson;
        int code = oAuthHttp.getCode();
        String body = oAuthHttp.getBody();
        if (200 > code || code >= 300) {
            throw new McpOAuthException("oauth_registration_http_" + code, null, 2, null);
        }
        JsonObject object = parseObject(body);
        if (object == null) {
            throw new McpOAuthException("oauth_registration_invalid", null, 2, null);
        }
        JsonElement jsonElement = (JsonElement) object.get("client_id");
        if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            if (StringsKt.isBlank(contentOrNull)) {
                contentOrNull = null;
            }
            if (contentOrNull != null) {
                JsonElement jsonElement2 = (JsonElement) object.get("client_secret");
                if (jsonElement2 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null && !StringsKt.isBlank(contentOrNull2)) {
                    str3 = contentOrNull2;
                }
                return new McpOAuthRegistration(contentOrNull, str3);
            }
        }
        throw new McpOAuthException("oauth_registration_no_client", null, 2, null);
    }

    public final String authorizeUrl(McpOAuthServer server, McpOAuthRegistration registration, McpOAuthAttempt attempt, HttpUrl resource) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(registration, "registration");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        HttpUrl.Builder builderAddQueryParameter = server.getAuthorizationEndpoint().newBuilder().addQueryParameter("response_type", "code").addQueryParameter("client_id", registration.getClientId()).addQueryParameter("redirect_uri", attempt.getRedirectUri()).addQueryParameter("code_challenge", attempt.getChallenge()).addQueryParameter("code_challenge_method", "S256").addQueryParameter("state", attempt.getState());
        if (resource != null) {
            builderAddQueryParameter.addQueryParameter("resource", resource.getUrl());
        }
        String scope = server.getScope();
        if (scope != null) {
            builderAddQueryParameter.addQueryParameter("scope", scope);
        }
        return builderAddQueryParameter.build().getUrl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object exchange(McpOAuthServer mcpOAuthServer, McpOAuthRegistration mcpOAuthRegistration, String str, McpOAuthAttempt mcpOAuthAttempt, HttpUrl httpUrl, Continuation<? super McpOAuthTokens> continuation) throws McpOAuthException {
        C12671 c12671;
        if (continuation instanceof C12671) {
            c12671 = (C12671) continuation;
            if ((c12671.label & Integer.MIN_VALUE) != 0) {
                c12671.label -= Integer.MIN_VALUE;
            } else {
                c12671 = new C12671(continuation);
            }
        } else {
            c12671 = new C12671(continuation);
        }
        Object objPostForm = c12671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12671.label;
        int i2 = 1;
        Charset charset = null;
        Object[] objArr = 0;
        if (i != 0) {
            if (i == 1) {
                this = (McpOAuth) c12671.L$3;
                httpUrl = (HttpUrl) c12671.L$2;
                mcpOAuthRegistration = (McpOAuthRegistration) c12671.L$1;
                mcpOAuthServer = (McpOAuthServer) c12671.L$0;
                ResultKt.throwOnFailure(objPostForm);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPostForm);
            }
        }
        ResultKt.throwOnFailure(objPostForm);
        FormBody.Builder builderAdd = new FormBody.Builder(charset, i2, objArr == true ? 1 : 0).add("grant_type", "authorization_code").add("code", str).add("redirect_uri", mcpOAuthAttempt.getRedirectUri()).add("client_id", mcpOAuthRegistration.getClientId()).add("code_verifier", mcpOAuthAttempt.getVerifier());
        if (httpUrl != null) {
            builderAdd.add("resource", httpUrl.getUrl());
        }
        FormBody formBodyBuild = builderAdd.build();
        HttpUrl tokenEndpoint = mcpOAuthServer.getTokenEndpoint();
        c12671.L$0 = mcpOAuthServer;
        c12671.L$1 = mcpOAuthRegistration;
        c12671.L$2 = httpUrl;
        c12671.L$3 = this;
        c12671.label = 1;
        objPostForm = postForm(tokenEndpoint, formBodyBuild, c12671);
        if (objPostForm == coroutine_suspended) {
            return coroutine_suspended;
        }
        HttpUrl httpUrl2 = httpUrl;
        HttpUrl tokenEndpoint2 = mcpOAuthServer.getTokenEndpoint();
        c12671.L$0 = null;
        c12671.L$1 = null;
        c12671.L$2 = null;
        c12671.L$3 = null;
        c12671.label = 2;
        objPostForm = this.readTokens((OAuthHttp) objPostForm, mcpOAuthRegistration, tokenEndpoint2, httpUrl2, c12671);
        return objPostForm == coroutine_suspended ? coroutine_suspended : objPostForm;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:45:0x010a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object refresh(McpOAuthTokens mcpOAuthTokens, Continuation<? super McpOAuthTokens> continuation) throws McpOAuthException {
        C12701 c12701;
        McpOAuthRegistration mcpOAuthRegistration;
        HttpUrl httpUrl;
        McpOAuth mcpOAuth;
        String str;
        String refreshToken;
        String str2;
        if (continuation instanceof C12701) {
            c12701 = (C12701) continuation;
            if ((c12701.label & Integer.MIN_VALUE) != 0) {
                c12701.label -= Integer.MIN_VALUE;
            } else {
                c12701 = new C12701(continuation);
            }
        } else {
            c12701 = new C12701(continuation);
        }
        C12701 c12702 = c12701;
        Object tokens = c12702.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12702.label;
        int i2 = 1;
        Charset charset = null;
        Object[] objArr = 0;
        if (i != 0) {
            if (i == 1) {
                McpOAuth mcpOAuth2 = (McpOAuth) c12702.L$4;
                McpOAuthRegistration mcpOAuthRegistration2 = (McpOAuthRegistration) c12702.L$3;
                HttpUrl httpUrl2 = (HttpUrl) c12702.L$2;
                String str3 = (String) c12702.L$1;
                McpOAuthTokens mcpOAuthTokens2 = (McpOAuthTokens) c12702.L$0;
                ResultKt.throwOnFailure(tokens);
                mcpOAuthRegistration = mcpOAuthRegistration2;
                mcpOAuthTokens = mcpOAuthTokens2;
                httpUrl = httpUrl2;
                mcpOAuth = mcpOAuth2;
                str = str3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c12702.L$0;
                ResultKt.throwOnFailure(tokens);
            }
            McpOAuthTokens mcpOAuthTokens3 = (McpOAuthTokens) tokens;
            refreshToken = mcpOAuthTokens3.getRefreshToken();
            if (refreshToken == null) {
                str2 = str;
            } else {
                str2 = refreshToken;
            }
            return McpOAuthTokens.copy$default(mcpOAuthTokens3, null, str2, null, null, null, null, null, 125, null);
        }
        ResultKt.throwOnFailure(tokens);
        String refreshToken2 = mcpOAuthTokens.getRefreshToken();
        if (refreshToken2 != null) {
            if (StringsKt.isBlank(refreshToken2)) {
                refreshToken2 = null;
            }
            if (refreshToken2 != null) {
                HttpUrl httpUrl3 = HttpUrl.INSTANCE.parse(mcpOAuthTokens.getTokenEndpoint());
                if (httpUrl3 == null) {
                    throw new McpOAuthException("oauth_token_endpoint_invalid", null, 2, null);
                }
                requireSafeEndpoint(httpUrl3);
                FormBody.Builder builderAdd = new FormBody.Builder(charset, i2, objArr == true ? 1 : 0).add("grant_type", "refresh_token").add("refresh_token", refreshToken2).add("client_id", mcpOAuthTokens.getClientId());
                String clientSecret = mcpOAuthTokens.getClientSecret();
                if (clientSecret != null) {
                    builderAdd.add("client_secret", clientSecret);
                }
                String resource = mcpOAuthTokens.getResource();
                if (resource != null) {
                    builderAdd.add("resource", resource);
                }
                FormBody formBodyBuild = builderAdd.build();
                mcpOAuthRegistration = new McpOAuthRegistration(mcpOAuthTokens.getClientId(), mcpOAuthTokens.getClientSecret());
                c12702.L$0 = mcpOAuthTokens;
                c12702.L$1 = refreshToken2;
                c12702.L$2 = httpUrl3;
                c12702.L$3 = mcpOAuthRegistration;
                c12702.L$4 = this;
                c12702.label = 1;
                Object objPostForm = postForm(httpUrl3, formBodyBuild, c12702);
                if (objPostForm == coroutine_suspended) {
                    return coroutine_suspended;
                }
                httpUrl = httpUrl3;
                mcpOAuth = this;
                str = refreshToken2;
                tokens = objPostForm;
            }
        }
        throw new McpOAuthException("oauth_refresh_missing", null, 2, null);
        OAuthHttp oAuthHttp = (OAuthHttp) tokens;
        String resource2 = mcpOAuthTokens.getResource();
        HttpUrl httpUrl4 = resource2 != null ? HttpUrl.INSTANCE.parse(resource2) : null;
        c12702.L$0 = str;
        c12702.L$1 = null;
        c12702.L$2 = null;
        c12702.L$3 = null;
        c12702.L$4 = null;
        c12702.label = 2;
        tokens = mcpOAuth.readTokens(oAuthHttp, mcpOAuthRegistration, httpUrl, httpUrl4, c12702);
        if (tokens == coroutine_suspended) {
            return coroutine_suspended;
        }
        McpOAuthTokens mcpOAuthTokens4 = (McpOAuthTokens) tokens;
        refreshToken = mcpOAuthTokens4.getRefreshToken();
        if (refreshToken == null) {
            str2 = str;
        } else {
            str2 = refreshToken;
        }
        return McpOAuthTokens.copy$default(mcpOAuthTokens4, null, str2, null, null, null, null, null, 125, null);
    }

    public final McpOAuthException readCallbackError(Map<String, String> params, McpOAuthAttempt attempt) {
        String strTake;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if (!Intrinsics.areEqual(params.get("state"), attempt.getState())) {
            return new McpOAuthException("oauth_state_mismatch", null, 2, null);
        }
        String str = params.get("code");
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return null;
        }
        String str2 = params.get("error");
        if (str2 == null || (strTake = StringsKt.take(str2, 40)) == null) {
            strTake = "no_code";
        }
        return new McpOAuthException("oauth_denied_" + strTake, null, 2, null);
    }

    public final String readCode(Map<String, String> params, McpOAuthAttempt attempt) throws McpOAuthException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if (!Intrinsics.areEqual(params.get("state"), attempt.getState())) {
            throw new McpOAuthException("oauth_state_mismatch", null, 2, null);
        }
        String str = params.get("code");
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        throw new McpOAuthException("oauth_no_code", null, 2, null);
    }

    public final McpOAuthAttempt newAttempt(String redirectUri) {
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new McpOAuthAttempt(Pkce.INSTANCE.state(), Pkce.verifier$default(Pkce.INSTANCE, 0, 1, null), redirectUri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    public final Object readTokens(OAuthHttp oAuthHttp, McpOAuthRegistration mcpOAuthRegistration, HttpUrl httpUrl, HttpUrl httpUrl2, Continuation<? super McpOAuthTokens> continuation) throws McpOAuthException {
        Object objM9749constructorimpl;
        String str;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        String contentOrNull;
        Long lBoxLong;
        JsonPrimitive jsonPrimitive3;
        String contentOrNull2;
        JsonPrimitive jsonPrimitive4;
        int code = oAuthHttp.getCode();
        if (200 > code || code >= 300) {
            try {
                Result.Companion companion = Result.INSTANCE;
                McpOAuth mcpOAuth = this;
                JsonObject object = parseObject(oAuthHttp.getBody());
                objM9749constructorimpl = Result.m9749constructorimpl((object == null || (jsonElement = (JsonElement) object.get("error")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            String str2 = (String) objM9749constructorimpl;
            int code2 = oAuthHttp.getCode();
            if (str2 == null || (str = "_" + str2) == null) {
                str = "";
            }
            throw new McpOAuthException("oauth_token_http_" + code2 + str, null, 2, null);
        }
        JsonObject object2 = parseObject(oAuthHttp.getBody());
        if (object2 == null) {
            throw new McpOAuthException("oauth_token_invalid", null, 2, null);
        }
        JsonElement jsonElement2 = (JsonElement) object2.get("access_token");
        if (jsonElement2 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
            String str3 = !StringsKt.isBlank(contentOrNull) ? contentOrNull : null;
            if (str3 != null) {
                JsonElement jsonElement3 = (JsonElement) object2.get("expires_in");
                Long longOrNull = (jsonElement3 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? null : JsonElementKt.getLongOrNull(jsonPrimitive4);
                JsonElement jsonElement4 = (JsonElement) object2.get("refresh_token");
                String str4 = (jsonElement4 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null || StringsKt.isBlank(contentOrNull2)) ? null : contentOrNull2;
                if (longOrNull == null) {
                    lBoxLong = null;
                } else {
                    if (longOrNull.longValue() <= 0) {
                        longOrNull = null;
                    }
                    if (longOrNull != null) {
                        lBoxLong = Boxing.boxLong((this.now.invoke().longValue() + (longOrNull.longValue() * ((long) 1000))) - ((long) 30000));
                    } else {
                        lBoxLong = null;
                    }
                }
                return new McpOAuthTokens(str3, str4, lBoxLong, mcpOAuthRegistration.getClientId(), mcpOAuthRegistration.getClientSecret(), httpUrl.getUrl(), httpUrl2 != null ? httpUrl2.getUrl() : null);
            }
        }
        throw new McpOAuthException("oauth_token_missing", null, 2, null);
    }

    private final List<HttpUrl> authServerMetadataUrls(HttpUrl issuer) {
        String strTrimEnd = StringsKt.trimEnd(issuer.encodedPath(), IOUtils.DIR_SEPARATOR_UNIX);
        HttpUrl[] httpUrlArr = new HttpUrl[3];
        httpUrlArr[0] = authServerMetadataUrls$at(issuer, "/.well-known/oauth-authorization-server" + strTrimEnd);
        httpUrlArr[1] = authServerMetadataUrls$at(issuer, "/.well-known/openid-configuration" + strTrimEnd);
        httpUrlArr[2] = strTrimEnd.length() == 0 ? null : authServerMetadataUrls$at(issuer, strTrimEnd + "/.well-known/openid-configuration");
        return CollectionsKt.listOfNotNull((Object[]) httpUrlArr);
    }

    private static final HttpUrl authServerMetadataUrls$at(HttpUrl httpUrl, String str) {
        return httpUrl.newBuilder().encodedPath(str).query(null).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006c -> B:29:0x006f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0044
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetchMetadata(java.util.List<okhttp3.HttpUrl> r6, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonObject> r7) throws com.wangzan101.mika.core.cap.mcp.McpOAuthException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.wangzan101.mika.core.cap.mcp.McpOAuth.C12681
            if (r0 == 0) goto L14
            r0 = r7
            com.wangzan101.mika.core.cap.mcp.McpOAuth$fetchMetadata$1 r0 = (com.wangzan101.mika.core.cap.mcp.McpOAuth.C12681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.wangzan101.mika.core.cap.mcp.McpOAuth$fetchMetadata$1 r0 = new com.wangzan101.mika.core.cap.mcp.McpOAuth$fetchMetadata$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.L$0
            java.util.Iterator r6 = (java.util.Iterator) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.io.IOException -> L3d
            goto L6f
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Iterator r6 = r6.iterator()
        L3d:
            boolean r7 = r6.hasNext()
            r2 = 0
            if (r7 == 0) goto L86
            java.lang.Object r7 = r6.next()
            okhttp3.HttpUrl r7 = (okhttp3.HttpUrl) r7
            boolean r4 = r7.getIsHttps()
            if (r4 != 0) goto L64
            java.lang.String r4 = r7.host()
            boolean r4 = r5.isLoopbackHost(r4)
            if (r4 == 0) goto L5b
            goto L64
        L5b:
            com.wangzan101.mika.core.cap.mcp.McpOAuthException r5 = new com.wangzan101.mika.core.cap.mcp.McpOAuthException
            java.lang.String r6 = "oauth_insecure_endpoint"
            r7 = 2
            r5.<init>(r6, r2, r7, r2)
            throw r5
        L64:
            r0.L$0 = r6     // Catch: java.io.IOException -> L3d
            r0.label = r3     // Catch: java.io.IOException -> L3d
            java.lang.Object r7 = r5.get(r7, r0)     // Catch: java.io.IOException -> L3d
            if (r7 != r1) goto L6f
            return r1
        L6f:
            com.wangzan101.mika.core.cap.mcp.McpOAuth$OAuthHttp r7 = (com.wangzan101.mika.core.cap.mcp.McpOAuth.OAuthHttp) r7     // Catch: java.io.IOException -> L3d
            int r2 = r7.getCode()
            r4 = 200(0xc8, float:2.8E-43)
            if (r4 > r2) goto L3d
            r4 = 300(0x12c, float:4.2E-43)
            if (r2 >= r4) goto L3d
            java.lang.String r6 = r7.getBody()
            kotlinx.serialization.json.JsonObject r5 = r5.parseObject(r6)
            return r5
        L86:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.mcp.McpOAuth.fetchMetadata(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object probeResourceMetadata(HttpUrl httpUrl, Continuation<? super JsonObject> continuation) throws McpOAuthException {
        C12691 c12691;
        String str;
        MatchResult matchResultFind$default;
        if (continuation instanceof C12691) {
            c12691 = (C12691) continuation;
            if ((c12691.label & Integer.MIN_VALUE) != 0) {
                c12691.label -= Integer.MIN_VALUE;
            } else {
                c12691 = new C12691(continuation);
            }
        } else {
            c12691 = new C12691(continuation);
        }
        Object objExecuteRaw = c12691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12691.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objExecuteRaw);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objExecuteRaw);
                }
            }
            ResultKt.throwOnFailure(objExecuteRaw);
            Request requestBuild = new Request.Builder()
                    .url(httpUrl)
                    .header("Accept", "application/json, text/event-stream")
                    .post(okhttp3.RequestBody.create(McpHealthProbe.INITIALIZE_JSON, okhttp3.MediaType.get("application/json")))
                    .build();
            c12691.label = 1;
            objExecuteRaw = executeRaw(requestBuild, c12691);
            if (objExecuteRaw == coroutine_suspended) {
                return coroutine_suspended;
            }
            OAuthHttp oAuthHttp = (OAuthHttp) objExecuteRaw;
            if (oAuthHttp.getCode() != 401 || (str = oAuthHttp.getHeaders().get("WWW-Authenticate")) == null || (matchResultFind$default = Regex.find$default(new Regex("resource_metadata=(?:\"([^\"]+)\"|([^,\\s]+))"), str, 0, 2, null)) == null) {
                return null;
            }
            HttpUrl.Companion companion = HttpUrl.INSTANCE;
            String str2 = matchResultFind$default.getGroupValues().get(1);
            if (str2.length() == 0) {
                str2 = matchResultFind$default.getGroupValues().get(2);
            }
            HttpUrl httpUrl2 = companion.parse(str2);
            if (httpUrl2 == null) {
                return null;
            }
            List<HttpUrl> listListOf = CollectionsKt.listOf(httpUrl2);
            c12691.label = 2;
            objExecuteRaw = fetchMetadata(listListOf, c12691);
            return objExecuteRaw == coroutine_suspended ? coroutine_suspended : objExecuteRaw;
        } catch (IOException unused) {
            return null;
        }
    }

    private final void requireSafeEndpoint(HttpUrl url) throws McpOAuthException {
        if (!url.getIsHttps() && !isLoopbackHost(url.host())) {
            throw new McpOAuthException("oauth_insecure_endpoint", null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object get(HttpUrl httpUrl, Continuation<? super OAuthHttp> continuation) {
        return executeRaw(new Request.Builder().url(httpUrl).header("Accept", "application/json").get().build(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object postForm(HttpUrl httpUrl, FormBody formBody, Continuation<? super OAuthHttp> continuation) {
        return executeRaw(new Request.Builder().url(httpUrl).header("Accept", "application/json").post(formBody).build(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object postJson(HttpUrl httpUrl, String str, String str2, Continuation<? super OAuthHttp> continuation) {
        return executeRaw(new Request.Builder().url(httpUrl).header("Accept", "application/json").post(RequestBody.INSTANCE.create(str, MediaType.INSTANCE.get(str2))).build(), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpOAuth$executeRaw$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuth$OAuthHttp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpOAuth$executeRaw$2", f = "McpOAuth.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OAuthHttp>, Object> {
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return McpOAuth.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OAuthHttp> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Response responseExecute = McpOAuth.this.client.newCall(this.$request).execute();
                try {
                    Response response = responseExecute;
                    int iCode = response.code();
                    ResponseBody responseBodyBody = response.body();
                    String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                    if (strString == null) {
                        strString = "";
                    }
                    OAuthHttp oAuthHttp = new OAuthHttp(iCode, strString, response.headers());
                    CloseableKt.closeFinally(responseExecute, null);
                    return oAuthHttp;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(responseExecute, th);
                        throw th2;
                    }
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeRaw(Request request, Continuation<? super OAuthHttp> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(request, null), continuation);
    }

    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpOAuth$OAuthHttp;", "", "code", "", "body", "", "headers", "Lokhttp3/Headers;", "<init>", "(ILjava/lang/String;Lokhttp3/Headers;)V", "getCode", "()I", "getBody", "()Ljava/lang/String;", "getHeaders", "()Lokhttp3/Headers;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class OAuthHttp {
        private final String body;
        private final int code;
        private final Headers headers;

        public static /* synthetic */ OAuthHttp copy$default(OAuthHttp oAuthHttp, int i, String str, Headers headers, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = oAuthHttp.code;
            }
            if ((i2 & 2) != 0) {
                str = oAuthHttp.body;
            }
            if ((i2 & 4) != 0) {
                headers = oAuthHttp.headers;
            }
            return oAuthHttp.copy(i, str, headers);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Headers getHeaders() {
            return this.headers;
        }

        public final OAuthHttp copy(int code, String body, Headers headers) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new OAuthHttp(code, body, headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OAuthHttp)) {
                return false;
            }
            OAuthHttp oAuthHttp = (OAuthHttp) other;
            return this.code == oAuthHttp.code && Intrinsics.areEqual(this.body, oAuthHttp.body) && Intrinsics.areEqual(this.headers, oAuthHttp.headers);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.code) * 31) + this.body.hashCode()) * 31) + this.headers.hashCode();
        }

        public String toString() {
            return "OAuthHttp(code=" + this.code + ", body=" + this.body + ", headers=" + this.headers + ")";
        }

        public OAuthHttp(int i, String body, Headers headers) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.code = i;
            this.body = body;
            this.headers = headers;
        }

        public final String getBody() {
            return this.body;
        }

        public final int getCode() {
            return this.code;
        }

        public final Headers getHeaders() {
            return this.headers;
        }
    }

    private final JsonObject parseObject(String text) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            McpOAuth mcpOAuth = this;
            JsonElement toJsonElement = this.json.parseToJsonElement(text);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final boolean isLoopbackHost(String host) {
        return Intrinsics.areEqual(host, "localhost") || Intrinsics.areEqual(host, "127.0.0.1") || Intrinsics.areEqual(host, "::1") || Intrinsics.areEqual(host, "[::1]");
    }
}
