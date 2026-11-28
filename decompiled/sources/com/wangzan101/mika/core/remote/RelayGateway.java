package com.wangzan101.mika.core.remote;

import androidx.core.view.MotionEventCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.mcp.McpRpc;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.serialization.json.Json;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Http2Stream;
import okio.BufferedSource;

/* JADX INFO: compiled from: RelayGateway.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ \u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/remote/RelayGateway;", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/HttpUrl;Lokhttp3/OkHttpClient;)V", "getUrl", "()Lokhttp3/HttpUrl;", "pair", "Lcom/wangzan101/mika/core/remote/RelayPairing;", "code", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unpair", "", "deviceToken", "exchange", "request", "Lokhttp3/Request;", "acceptRevoked", "", "(Lokhttp3/Request;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Failure", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelayGateway {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OkHttpClient http;
    private final HttpUrl url;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RelayGateway$pair$1, reason: invalid class name */
    /* JADX INFO: compiled from: RelayGateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.remote.RelayGateway", f = "RelayGateway.kt", i = {}, l = {MotionEventCompat.AXIS_RELATIVE_Y}, m = "pair", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RelayGateway.this.pair(null, this);
        }
    }

    /* JADX INFO: compiled from: RelayGateway.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/remote/RelayGateway$Failure;", "Ljava/io/IOException;", "unauthorized", "", "<init>", "(Z)V", "getUnauthorized", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure extends IOException {
        private final boolean unauthorized;

        public Failure() {
            this(false, 1, null);
        }

        public Failure(boolean z) {
            super("Remote gateway request failed");
            this.unauthorized = z;
        }

        public /* synthetic */ Failure(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getUnauthorized() {
            return this.unauthorized;
        }
    }

    public RelayGateway(HttpUrl url, OkHttpClient http) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(http, "http");
        this.url = url;
        this.http = http;
    }

    public final HttpUrl getUrl() {
        return this.url;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pair(String str, Continuation<? super RelayPairing> continuation) throws Failure {
        AnonymousClass1 anonymousClass1;
        Object objM9749constructorimpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objExchange$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(objExchange$default);
            int length = str.length();
            if (8 > length || length >= 65) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Request.Builder builderUrl = new Request.Builder().url(this.url.newBuilder().encodedPath("/pair").build());
            RequestBody.Companion companion = RequestBody.INSTANCE;
            Json.Companion companion2 = Json.INSTANCE;
            PairRequest pairRequest = new PairRequest(str);
            companion2.getSerializersModule();
            Request requestBuild = builderUrl.post(companion.create(companion2.encodeToString(PairRequest.INSTANCE.serializer(), pairRequest), MediaType.INSTANCE.get("application/json"))).build();
            anonymousClass2.label = 1;
            objExchange$default = exchange$default(this, requestBuild, false, anonymousClass2, 2, null);
            if (objExchange$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objExchange$default);
        }
        String str2 = (String) objExchange$default;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            RelayGateway relayGateway = this;
            Json.Companion companion4 = Json.INSTANCE;
            companion4.getSerializersModule();
            objM9749constructorimpl = Result.m9749constructorimpl((PairResponse) companion4.decodeFromString(PairResponse.INSTANCE.serializer(), str2));
        } catch (Throwable th) {
            Result.Companion companion5 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            throw new Failure(z, i2, defaultConstructorMarker);
        }
        PairResponse pairResponse = (PairResponse) objM9749constructorimpl;
        if (!new Regex("[A-Za-z0-9_-]{43}").matches(pairResponse.getDeviceToken()) || !Intrinsics.areEqual(pairResponse.getMcpUrl(), this.url.newBuilder().encodedPath(McpRpc.PATH).build().getUrl())) {
            throw new Failure(z, i2, defaultConstructorMarker);
        }
        return new RelayPairing(this.url.getUrl(), pairResponse.getDeviceToken());
    }

    public final Object unpair(String str, Continuation<? super Unit> continuation) {
        Object objExchange = exchange(Request.Builder.delete$default(new Request.Builder().url(this.url.newBuilder().encodedPath("/device").build()).header("Authorization", "Bearer " + str), null, 1, null).build(), true, continuation);
        return objExchange == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExchange : Unit.INSTANCE;
    }

    static /* synthetic */ Object exchange$default(RelayGateway relayGateway, Request request, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return relayGateway.exchange(request, z, continuation);
    }

    /* JADX INFO: compiled from: RelayGateway.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/remote/RelayGateway$Companion;", "", "<init>", "()V", "parse", "Lokhttp3/HttpUrl;", "raw", "", "allowLoopbackHttp", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ HttpUrl parse$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.parse(str, z);
        }

        public final HttpUrl parse(String raw, boolean allowLoopbackHttp) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            HttpUrl httpUrl = HttpUrl.INSTANCE.get(StringsKt.trim((CharSequence) raw).toString());
            if (httpUrl.username().length() != 0 || httpUrl.password().length() != 0 || httpUrl.query() != null || httpUrl.fragment() != null || !Intrinsics.areEqual(httpUrl.encodedPath(), "/")) {
                throw new IllegalArgumentException("Use an HTTPS gateway origin".toString());
            }
            if (httpUrl.getIsHttps() || (allowLoopbackHttp && SetsKt.setOf((Object[]) new String[]{"127.0.0.1", "::1"}).contains(httpUrl.host()) && Intrinsics.areEqual(httpUrl.scheme(), ProxyConfig.MATCH_HTTP))) {
                return httpUrl;
            }
            throw new IllegalArgumentException("Use HTTPS".toString());
        }

        public final OkHttpClient http() {
            OkHttpClient.Builder builderFollowSslRedirects = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false);
            Duration durationOfSeconds = Duration.ofSeconds(20L);
            Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
            return builderFollowSslRedirects.callTimeout(durationOfSeconds).build();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object exchange(Request request, final boolean z, Continuation<? super String> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Call callNewCall = this.http.newCall(request);
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.core.remote.RelayGateway$exchange$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                callNewCall.cancel();
            }
        });
        callNewCall.enqueue(new Callback() { // from class: com.wangzan101.mika.core.remote.RelayGateway$exchange$2$2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(new RelayGateway.Failure(false, 1, null))));
                }
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003e A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:18:0x0049  */
            /* JADX WARN: Code duplicated, block: B:21:0x0051 A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:23:0x0057 A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:24:0x005c  */
            /* JADX WARN: Code duplicated, block: B:32:0x0070 A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:33:0x0075  */
            /* JADX WARN: Code duplicated, block: B:35:0x0078  */
            /* JADX WARN: Code duplicated, block: B:36:0x0079  */
            /* JADX WARN: Code duplicated, block: B:39:0x0082 A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:41:0x0088 A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:42:0x0095 A[Catch: Exception -> 0x00c2, all -> 0x00ec, TryCatch #2 {Exception -> 0x00c2, blocks: (B:6:0x001c, B:8:0x0022, B:10:0x0028, B:13:0x0038, B:15:0x003e, B:17:0x0044, B:21:0x0051, B:23:0x0057, B:26:0x005f, B:29:0x0068, B:30:0x006d, B:32:0x0070, B:37:0x007a, B:39:0x0082, B:41:0x0088, B:42:0x0095, B:43:0x009a, B:44:0x009b, B:45:0x00c1), top: B:65:0x001c, outer: #0 }] */
            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                ResponseBody responseBodyBody;
                long contentLength;
                ResponseBody responseBodyBody2;
                BufferedSource bodySource;
                String utf8;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = response;
                boolean z2 = z;
                CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                try {
                    Response response3 = response2;
                    String str = "";
                    boolean z3 = false;
                    int i = 1;
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    if (z2) {
                        try {
                            if (response3.code() == 401) {
                                if (cancellableContinuation.isActive()) {
                                    Result.Companion companion = Result.INSTANCE;
                                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(""));
                                }
                                CloseableKt.closeFinally(response2, null);
                                return;
                            }
                            if (response3.isSuccessful()) {
                                responseBodyBody = response3.body();
                                if (responseBodyBody != null) {
                                    contentLength = responseBodyBody.getContentLength();
                                } else {
                                    contentLength = 0;
                                }
                                if (contentLength <= Http2Stream.EMIT_BUFFER_SIZE) {
                                    responseBodyBody2 = response3.body();
                                    if (responseBodyBody2 != null) {
                                        bodySource = responseBodyBody2.getBodySource();
                                    } else {
                                        bodySource = null;
                                    }
                                    if (bodySource != null && bodySource.request(16385L)) {
                                        throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                    }
                                    if (bodySource != null) {
                                        utf8 = bodySource.readUtf8();
                                    } else {
                                        utf8 = null;
                                    }
                                    if (utf8 == null) {
                                        str = utf8;
                                    }
                                    if (str.length() <= 16384) {
                                        throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                    }
                                    if (cancellableContinuation.isActive()) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        cancellableContinuation.resumeWith(Result.m9749constructorimpl(str));
                                    }
                                }
                            }
                            throw new RelayGateway.Failure(CollectionsKt.listOf((Object[]) new Integer[]{401, 403}).contains(Integer.valueOf(response3.code())));
                        } catch (Exception e) {
                            if (cancellableContinuation.isActive()) {
                                CancellableContinuation<String> cancellableContinuation2 = cancellableContinuation;
                                Result.Companion companion3 = Result.INSTANCE;
                                cancellableContinuation2.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(e instanceof RelayGateway.Failure ? (RelayGateway.Failure) e : new RelayGateway.Failure(z3, i, defaultConstructorMarker))));
                            }
                        }
                    } else {
                        if (response3.isSuccessful()) {
                            responseBodyBody = response3.body();
                            if (responseBodyBody != null) {
                                contentLength = responseBodyBody.getContentLength();
                            } else {
                                contentLength = 0;
                            }
                            if (contentLength <= Http2Stream.EMIT_BUFFER_SIZE) {
                                responseBodyBody2 = response3.body();
                                if (responseBodyBody2 != null) {
                                    bodySource = responseBodyBody2.getBodySource();
                                } else {
                                    bodySource = null;
                                }
                                if (bodySource != null) {
                                    throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                }
                                if (bodySource != null) {
                                    utf8 = bodySource.readUtf8();
                                } else {
                                    utf8 = null;
                                }
                                if (utf8 == null) {
                                    str = utf8;
                                }
                                if (str.length() <= 16384) {
                                    throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                }
                                if (cancellableContinuation.isActive()) {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(str));
                                }
                            }
                        }
                        throw new RelayGateway.Failure(CollectionsKt.listOf((Object[]) new Integer[]{401, 403}).contains(Integer.valueOf(response3.code())));
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(response2, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(response2, th);
                        throw th2;
                    }
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
