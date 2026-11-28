package com.wangzan101.mika.calls;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: VolcRealtimeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\t\b\u0016¢\u0006\u0004\b\t\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\fJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeClient;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "endpoint", "", "connectTimeoutMs", "", "closeTimeoutMs", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;JJ)V", "()V", "(Ljava/lang/String;)V", "client", "connect", "Lcom/wangzan101/mika/calls/VolcRealtimeSession;", "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "config", "Lcom/wangzan101/mika/calls/VolcRealtimeConfig;", "(Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;Lcom/wangzan101/mika/calls/VolcRealtimeConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolcRealtimeClient {
    public static final int INPUT_CHUNK_BYTES = 640;
    public static final int INPUT_SAMPLE_RATE = 16000;
    public static final int OUTPUT_SAMPLE_RATE = 24000;
    private final OkHttpClient client;
    private final long closeTimeoutMs;
    private final long connectTimeoutMs;
    private final String endpoint;
    public static final int $stable = 8;
    private static final OkHttpClient defaultHttp = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS).pingInterval(15, TimeUnit.SECONDS).build();

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.VolcRealtimeClient$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.VolcRealtimeClient", f = "VolcRealtimeClient.kt", i = {0}, l = {122}, m = "connect", n = {"session"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VolcRealtimeClient.this.connect(null, null, this);
        }
    }

    public VolcRealtimeClient(OkHttpClient http, String endpoint, long j, long j2) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.endpoint = endpoint;
        this.connectTimeoutMs = j;
        this.closeTimeoutMs = j2;
        this.client = http.newBuilder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).build();
    }

    public /* synthetic */ VolcRealtimeClient(OkHttpClient okHttpClient, String str, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, str, (i & 4) != 0 ? 10000L : j, (i & 8) != 0 ? 3000L : j2);
    }

    public VolcRealtimeClient() {
        this(defaultHttp, VolcRealtimeProtocol.ENDPOINT, 0L, 0L, 12, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VolcRealtimeClient(String endpoint) {
        this(defaultHttp, endpoint, 0L, 0L, 12, null);
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:51:0x011e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object connect(VolcRealtimeCredentials volcRealtimeCredentials, VolcRealtimeConfig volcRealtimeConfig, Continuation<? super VolcRealtimeSession> continuation) throws VolcRealtimeException {
        AnonymousClass1 anonymousClass1;
        Request requestBuild;
        VolcRealtimeSession volcRealtimeSession;
        VolcRealtimeException volcRealtimeException;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (volcRealtimeConfig.getProtocol() == CallVoiceProtocol.OPENAI_REALTIME) {
                if (StringsKt.isBlank(this.endpoint)) {
                    throw new IllegalArgumentException("OpenAI Realtime endpoint must not be blank.");
                }
                if (!volcRealtimeCredentials.getValid() || StringsKt.isBlank(volcRealtimeCredentials.getApiKey())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                String httpEndpoint = this.endpoint.startsWith("wss://") ? "https://" + this.endpoint.substring(6) : this.endpoint;
                HttpUrl parsedEndpoint = HttpUrl.parse(httpEndpoint);
                HttpUrl realtimeUrl = (parsedEndpoint != null ? parsedEndpoint.newBuilder() : new HttpUrl.Builder().scheme(ProxyConfig.MATCH_HTTPS).host("api.openai.com").addPathSegments("v1/realtime"))
                        .setQueryParameter(ProviderStore.USE_MODEL, volcRealtimeConfig.getModel())
                        .build();
                requestBuild = new Request.Builder()
                        .url(realtimeUrl)
                        .header("Authorization", "Bearer " + volcRealtimeCredentials.getApiKey())
                        .header("OpenAI-Beta", "realtime=v1")
                        .build();
            } else {
                Request.Builder builderUrl = new Request.Builder().url(this.endpoint);
                volcRealtimeCredentials.applyHeaders$app_release(builderUrl);
                requestBuild = builderUrl.build();
            }
            VolcRealtimeSession volcRealtimeSession2 = new VolcRealtimeSession(volcRealtimeConfig, this.closeTimeoutMs);
            try {
                volcRealtimeSession2.attach$app_release(this.client.newWebSocket(requestBuild, volcRealtimeSession2.getListener()));
                long j = this.connectTimeoutMs;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(volcRealtimeSession2, null);
                anonymousClass1.L$0 = volcRealtimeSession2;
                anonymousClass1.label = 1;
                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass2, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithTimeoutOrNull;
                volcRealtimeSession = volcRealtimeSession2;
            } catch (CancellationException e) {
                e = e;
                volcRealtimeSession = volcRealtimeSession2;
                volcRealtimeSession.abort$app_release(new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, null, 2, null));
                throw e;
            } catch (Exception e2) {
                e = e2;
                volcRealtimeSession = volcRealtimeSession2;
                if (e instanceof VolcRealtimeException) {
                    volcRealtimeException = (VolcRealtimeException) e;
                } else {
                    volcRealtimeException = null;
                }
                if (volcRealtimeException == null) {
                    volcRealtimeException = new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, null, 2, null);
                }
                volcRealtimeSession.abort$app_release(volcRealtimeException);
                throw volcRealtimeException;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            volcRealtimeSession = (VolcRealtimeSession) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException e3) {
                e = e3;
                volcRealtimeSession.abort$app_release(new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, null, 2, null));
                throw e;
            } catch (Exception e4) {
                e = e4;
                if (e instanceof VolcRealtimeException) {
                    volcRealtimeException = (VolcRealtimeException) e;
                } else {
                    volcRealtimeException = null;
                }
                if (volcRealtimeException == null) {
                    volcRealtimeException = new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, null, 2, null);
                }
                volcRealtimeSession.abort$app_release(volcRealtimeException);
                throw volcRealtimeException;
            }
        }
        VolcRealtimeSession volcRealtimeSession3 = (VolcRealtimeSession) obj;
        if (volcRealtimeSession3 != null) {
            return volcRealtimeSession3;
        }
        throw new VolcRealtimeException(VolcRealtimeException.Kind.TIMEOUT, null, 2, null);
    }

    public static /* synthetic */ Object connect$default(VolcRealtimeClient volcRealtimeClient, VolcRealtimeCredentials volcRealtimeCredentials, VolcRealtimeConfig volcRealtimeConfig, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            volcRealtimeConfig = new VolcRealtimeConfig(null, null, null, false, false, null, null, 127, null);
        }
        return volcRealtimeClient.connect(volcRealtimeCredentials, volcRealtimeConfig, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.VolcRealtimeClient$connect$2, reason: invalid class name */
    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/VolcRealtimeSession;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.VolcRealtimeClient$connect$2", f = "VolcRealtimeClient.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VolcRealtimeSession>, Object> {
        final /* synthetic */ VolcRealtimeSession $session;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(VolcRealtimeSession volcRealtimeSession, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$session = volcRealtimeSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$session, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VolcRealtimeSession> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$session.awaitReady$app_release(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return this.$session;
        }
    }
}
