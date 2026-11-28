package com.wangzan101.mika.core.model;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.net.ProxyFailure;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: HttpSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J0\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0018\u00010\u0015R\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0014H\u0082H¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\u0019J,\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0018\u00010\u0015R\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001cJ2\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0014H\u0086@¢\u0006\u0002\u0010!J@\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0018\u00010\u0015R\u00020\u00162\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0014H\u0082@¢\u0006\u0002\u0010#J#\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010*R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/model/HttpSupport;", "", "<init>", "()V", "execute", "Lcom/wangzan101/mika/core/model/RawResponse;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "req", "Lokhttp3/Request;", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireProxyAccepted", "", "raw", "networkError", "Lcom/wangzan101/mika/core/model/ModelError;", "e", "Ljava/io/IOException;", "observe", "send", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/run/trace/TraceCall$Attempt;", "Lcom/wangzan101/mika/core/run/trace/TraceCall;", "(Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countAttempt", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRaw", "attempt", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lcom/wangzan101/mika/core/run/trace/TraceCall$Attempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stream", "onEvent", "", "", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamRaw", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lcom/wangzan101/mika/core/run/trace/TraceCall$Attempt;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RETRY_AFTER_BODY", "Lkotlin/text/Regex;", "retryAfterMs", "", "header", "body", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpSupport {
    public static final HttpSupport INSTANCE = new HttpSupport();
    private static final Regex RETRY_AFTER_BODY = new Regex("(?:try again in|retry after|wait|retry in)\\s+(\\d+(?:\\.\\d+)?)\\s*(?:s|sec|second)", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.HttpSupport$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.HttpSupport", f = "HttpSupport.kt", i = {3, 3}, l = {31, 31, 31, 31}, m = "execute", n = {"call$iv", "attempt$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpSupport.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.HttpSupport$executeRaw$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.HttpSupport", f = "HttpSupport.kt", i = {0, 0, 0, 1, 1, 1}, l = {63, 166}, m = "executeRaw", n = {ProxyConfig.MATCH_HTTP, "req", "attempt", ProxyConfig.MATCH_HTTP, "req", "attempt"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C13821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13821(Continuation<? super C13821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpSupport.this.executeRaw(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.HttpSupport$stream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.HttpSupport", f = "HttpSupport.kt", i = {3, 3}, l = {95, 95, 95, 95}, m = "stream", n = {"call$iv", "attempt$iv"}, s = {"L$0", "L$1"})
    static final class C13831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13831(Continuation<? super C13831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpSupport.this.stream(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.HttpSupport$streamRaw$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.HttpSupport", f = "HttpSupport.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {98, 166}, m = "streamRaw", n = {ProxyConfig.MATCH_HTTP, "req", "attempt", "onEvent", ProxyConfig.MATCH_HTTP, "req", "attempt", "onEvent"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C13841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13841(Continuation<? super C13841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpSupport.this.streamRaw(null, null, null, null, this);
        }
    }

    private HttpSupport() {
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object execute(OkHttpClient okHttpClient, Request request, Continuation<? super RawResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        TraceCall traceCall;
        TraceCall.Attempt attempt;
        RawResponse rawResponseCopy$default;
        int status;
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
        Object objExecuteRaw = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExecuteRaw);
            InferenceRequest inferenceRequest = (InferenceRequest) request.tag(InferenceRequest.class);
            if (inferenceRequest == null) {
                HttpSupport httpSupport = INSTANCE;
                anonymousClass1.label = 1;
                objExecuteRaw = httpSupport.executeRaw(okHttpClient, request, null, anonymousClass1);
                if (objExecuteRaw == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                TraceCall traceCall2 = (TraceCall) anonymousClass1.getContext().get(TraceCall.INSTANCE);
                if (traceCall2 == null) {
                    HttpSupport httpSupport2 = INSTANCE;
                    anonymousClass1.label = 2;
                    objExecuteRaw = httpSupport2.executeRaw(okHttpClient, request, null, anonymousClass1);
                    if (objExecuteRaw == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    TraceCall.Attempt attemptSending = traceCall2.sending(inferenceRequest);
                    if (attemptSending == null) {
                        HttpSupport httpSupport3 = INSTANCE;
                        anonymousClass1.label = 3;
                        objExecuteRaw = httpSupport3.executeRaw(okHttpClient, request, null, anonymousClass1);
                        if (objExecuteRaw == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        HttpSupport httpSupport4 = INSTANCE;
                        anonymousClass1.L$0 = traceCall2;
                        anonymousClass1.L$1 = attemptSending;
                        anonymousClass1.label = 4;
                        Object objExecuteRaw2 = httpSupport4.executeRaw(okHttpClient, request, attemptSending, anonymousClass1);
                        if (objExecuteRaw2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        traceCall = traceCall2;
                        objExecuteRaw = objExecuteRaw2;
                        attempt = attemptSending;
                        RawResponse rawResponse = (RawResponse) objExecuteRaw;
                        status = rawResponse.getStatus();
                        if (200 <= status) {
                            traceCall.finish("error", null);
                            rawResponseCopy$default = rawResponse;
                        } else {
                            traceCall.finish("error", null);
                            rawResponseCopy$default = rawResponse;
                        }
                    }
                }
            }
            rawResponseCopy$default = (RawResponse) objExecuteRaw;
        } else if (i == 1 || i == 2 || i == 3) {
            ResultKt.throwOnFailure(objExecuteRaw);
            rawResponseCopy$default = (RawResponse) objExecuteRaw;
        } else {
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            attempt = (TraceCall.Attempt) anonymousClass1.L$1;
            traceCall = (TraceCall) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExecuteRaw);
            RawResponse rawResponse2 = (RawResponse) objExecuteRaw;
            status = rawResponse2.getStatus();
            if (200 <= status || status >= 300) {
                traceCall.finish("error", null);
            } else if (rawResponse2.getBody().length() > 0) {
                attempt.packet(rawResponse2.getBody());
                rawResponseCopy$default = RawResponse.copy$default(rawResponse2, 0, null, null, new AnonymousClass2(attempt), 7, null);
            }
            rawResponseCopy$default = rawResponse2;
        }
        requireProxyAccepted(rawResponseCopy$default);
        return rawResponseCopy$default;
    }

    private final void requireProxyAccepted(RawResponse raw) throws ModelError.Proxy {
        if (raw.getStatus() == 407) {
            throw new ModelError.Proxy(ProxyFailure.AuthFailed, null, 2, null);
        }
    }

    public final ModelError networkError(OkHttpClient http, Request req, IOException e) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(e, "e");
        ProxyFailure proxyFailureFailure = NetProxy.INSTANCE.failure(http, req.url(), e);
        return proxyFailureFailure != null ? new ModelError.Proxy(proxyFailureFailure, e) : new ModelError.Network(e);
    }

    private final Object observe(Request request, Function1<? super TraceCall.Attempt, RawResponse> function1, Continuation<? super RawResponse> continuation) {
        InferenceRequest inferenceRequest = (InferenceRequest) request.tag(InferenceRequest.class);
        Continuation continuation2 = null;
        if (inferenceRequest == null) {
            return function1.invoke(null);
        }
        InlineMarker.mark(3);
        continuation2.getContext();
        throw null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.HttpSupport$observe$2, reason: invalid class name */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, TraceCall.Attempt.class, "packet", "packet(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TraceCall.Attempt) this.receiver).packet(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object countAttempt(Request request, Continuation<? super Unit> continuation) {
        ModelHttpAttempts modelHttpAttempts;
        if (request.tag(InferenceRequest.class) != null && (modelHttpAttempts = (ModelHttpAttempts) continuation.getContext().get(ModelHttpAttempts.INSTANCE)) != null) {
            modelHttpAttempts.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object executeRaw(final OkHttpClient okHttpClient, final Request request, final TraceCall.Attempt attempt, Continuation<? super RawResponse> continuation) {
        C13821 c13821;
        if (continuation instanceof C13821) {
            c13821 = (C13821) continuation;
            if ((c13821.label & Integer.MIN_VALUE) != 0) {
                c13821.label -= Integer.MIN_VALUE;
            } else {
                c13821 = new C13821(continuation);
            }
        } else {
            c13821 = new C13821(continuation);
        }
        Object result = c13821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13821.label;
        if (i != 0) {
            if (i == 1) {
                attempt = (TraceCall.Attempt) c13821.L$2;
                request = (Request) c13821.L$1;
                okHttpClient = (OkHttpClient) c13821.L$0;
                ResultKt.throwOnFailure(result);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(result);
            }
        }
        ResultKt.throwOnFailure(result);
        c13821.L$0 = okHttpClient;
        c13821.L$1 = request;
        c13821.L$2 = attempt;
        c13821.label = 1;
        if (countAttempt(request, c13821) == coroutine_suspended) {
            return coroutine_suspended;
        }
        c13821.L$0 = okHttpClient;
        c13821.L$1 = request;
        c13821.L$2 = attempt;
        c13821.label = 2;
        C13821 c13822 = c13821;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(c13822), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Call callNewCall = okHttpClient.newCall(request);
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.core.model.HttpSupport$executeRaw$2$1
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
        callNewCall.enqueue(new Callback() { // from class: com.wangzan101.mika.core.model.HttpSupport$executeRaw$2$2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<RawResponse> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(HttpSupport.INSTANCE.networkError(okHttpClient, request, e))));
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = response;
                TraceCall.Attempt attempt2 = attempt;
                CancellableContinuation<RawResponse> cancellableContinuation = cancellableContinuationImpl2;
                try {
                    Response response3 = response2;
                    if (attempt2 != null) {
                        attempt2.httpStatus(response3.code());
                    }
                    try {
                        int iCode = response3.code();
                        String strHeader$default = Response.header$default(response3, "retry-after", null, 2, null);
                        ResponseBody responseBodyBody = response3.body();
                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (strString == null) {
                            strString = "";
                        }
                        RawResponse rawResponse = new RawResponse(iCode, strHeader$default, strString, null, 8, null);
                        if (cancellableContinuation.isActive()) {
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m9749constructorimpl(rawResponse));
                        }
                    } catch (IOException e) {
                        if (cancellableContinuation.isActive()) {
                            Result.Companion companion2 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(new ModelError.Network(e))));
                        }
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
        result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(c13822);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object stream(OkHttpClient okHttpClient, Request request, Function1<? super String, Boolean> function1, Continuation<? super RawResponse> continuation) throws ModelError.Proxy {
        C13831 c13831;
        TraceCall traceCall;
        TraceCall.Attempt attempt;
        RawResponse rawResponseCopy$default;
        int status;
        if (continuation instanceof C13831) {
            c13831 = (C13831) continuation;
            if ((c13831.label & Integer.MIN_VALUE) != 0) {
                c13831.label -= Integer.MIN_VALUE;
            } else {
                c13831 = new C13831(continuation);
            }
        } else {
            c13831 = new C13831(continuation);
        }
        C13831 c13832 = c13831;
        Object objStreamRaw = c13832.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13832.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objStreamRaw);
            InferenceRequest inferenceRequest = (InferenceRequest) request.tag(InferenceRequest.class);
            if (inferenceRequest == null) {
                HttpSupport httpSupport = INSTANCE;
                c13832.label = 1;
                objStreamRaw = httpSupport.streamRaw(okHttpClient, request, null, function1, c13832);
                if (objStreamRaw == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                TraceCall traceCall2 = (TraceCall) c13832.getContext().get(TraceCall.INSTANCE);
                if (traceCall2 == null) {
                    HttpSupport httpSupport2 = INSTANCE;
                    c13832.label = 2;
                    objStreamRaw = httpSupport2.streamRaw(okHttpClient, request, null, function1, c13832);
                    if (objStreamRaw == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    TraceCall.Attempt attemptSending = traceCall2.sending(inferenceRequest);
                    if (attemptSending == null) {
                        HttpSupport httpSupport3 = INSTANCE;
                        c13832.label = 3;
                        objStreamRaw = httpSupport3.streamRaw(okHttpClient, request, null, function1, c13832);
                        if (objStreamRaw == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        HttpSupport httpSupport4 = INSTANCE;
                        c13832.L$0 = traceCall2;
                        c13832.L$1 = attemptSending;
                        c13832.label = 4;
                        Object objStreamRaw2 = httpSupport4.streamRaw(okHttpClient, request, attemptSending, function1, c13832);
                        if (objStreamRaw2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        traceCall = traceCall2;
                        objStreamRaw = objStreamRaw2;
                        attempt = attemptSending;
                        RawResponse rawResponse = (RawResponse) objStreamRaw;
                        status = rawResponse.getStatus();
                        if (200 <= status) {
                            traceCall.finish("error", null);
                            rawResponseCopy$default = rawResponse;
                        } else {
                            traceCall.finish("error", null);
                            rawResponseCopy$default = rawResponse;
                        }
                    }
                }
            }
            rawResponseCopy$default = (RawResponse) objStreamRaw;
        } else if (i == 1 || i == 2 || i == 3) {
            ResultKt.throwOnFailure(objStreamRaw);
            rawResponseCopy$default = (RawResponse) objStreamRaw;
        } else {
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            attempt = (TraceCall.Attempt) c13832.L$1;
            traceCall = (TraceCall) c13832.L$0;
            ResultKt.throwOnFailure(objStreamRaw);
            RawResponse rawResponse2 = (RawResponse) objStreamRaw;
            status = rawResponse2.getStatus();
            if (200 <= status || status >= 300) {
                traceCall.finish("error", null);
            } else if (rawResponse2.getBody().length() > 0) {
                attempt.packet(rawResponse2.getBody());
                rawResponseCopy$default = RawResponse.copy$default(rawResponse2, 0, null, null, new AnonymousClass2(attempt), 7, null);
            }
            rawResponseCopy$default = rawResponse2;
        }
        requireProxyAccepted(rawResponseCopy$default);
        return rawResponseCopy$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object streamRaw(OkHttpClient okHttpClient, Request request, TraceCall.Attempt attempt, Function1<? super String, Boolean> function1, Continuation<? super RawResponse> continuation) {
        C13841 c13841;
        OkHttpClient okHttpClient2;
        TraceCall.Attempt attempt2;
        Function1<? super String, Boolean> function2;
        Request request2 = request;
        if (continuation instanceof C13841) {
            c13841 = (C13841) continuation;
            if ((c13841.label & Integer.MIN_VALUE) != 0) {
                c13841.label -= Integer.MIN_VALUE;
            } else {
                c13841 = new C13841(continuation);
            }
        } else {
            c13841 = new C13841(continuation);
        }
        Object result = c13841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13841.label;
        if (i != 0) {
            if (i == 1) {
                function2 = (Function1) c13841.L$3;
                TraceCall.Attempt attempt3 = (TraceCall.Attempt) c13841.L$2;
                Request request3 = (Request) c13841.L$1;
                OkHttpClient okHttpClient3 = (OkHttpClient) c13841.L$0;
                ResultKt.throwOnFailure(result);
                okHttpClient2 = okHttpClient3;
                attempt2 = attempt3;
                request2 = request3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(result);
            }
        }
        ResultKt.throwOnFailure(result);
        okHttpClient2 = okHttpClient;
        c13841.L$0 = okHttpClient2;
        c13841.L$1 = request2;
        attempt2 = attempt;
        c13841.L$2 = attempt2;
        c13841.L$3 = function1;
        c13841.label = 1;
        if (countAttempt(request, c13841) == coroutine_suspended) {
            return coroutine_suspended;
        }
        function2 = function1;
        c13841.L$0 = okHttpClient2;
        c13841.L$1 = request2;
        c13841.L$2 = attempt2;
        c13841.L$3 = function2;
        c13841.label = 2;
        C13841 c13842 = c13841;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(c13842), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Call callNewCall = okHttpClient2.newCall(request2);
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.core.model.HttpSupport$streamRaw$2$1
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
        final OkHttpClient okHttpClient4 = okHttpClient2;
        final Request request4 = request2;
        final TraceCall.Attempt attempt4 = attempt2;
        final Function1<? super String, Boolean> function3 = function2;
        callNewCall.enqueue(new Callback() { // from class: com.wangzan101.mika.core.model.HttpSupport$streamRaw$2$2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<RawResponse> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(HttpSupport.INSTANCE.networkError(okHttpClient4, request4, e))));
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                BufferedSource source;
                boolean z;
                String utf8Line;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = response;
                TraceCall.Attempt attempt5 = attempt4;
                CancellableContinuation<RawResponse> cancellableContinuation = cancellableContinuationImpl2;
                Function1<String, Boolean> function4 = function3;
                try {
                    Response response3 = response2;
                    if (attempt5 != null) {
                        attempt5.httpStatus(response3.code());
                    }
                    Object obj = null;
                    try {
                        int iCode = response3.code();
                        String str = "";
                        if (200 > iCode || iCode >= 300) {
                            int iCode2 = response3.code();
                            String strHeader$default = Response.header$default(response3, "retry-after", null, 2, null);
                            ResponseBody responseBodyBody = response3.body();
                            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                            RawResponse rawResponse = new RawResponse(iCode2, strHeader$default, strString == null ? "" : strString, null, 8, null);
                            if (cancellableContinuation.isActive()) {
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m9749constructorimpl(rawResponse));
                            }
                            CloseableKt.closeFinally(response2, null);
                            return;
                        }
                        String strHeader$default2 = Response.header$default(response3, "Content-Type", null, 2, null);
                        if (strHeader$default2 != null && StringsKt.contains((CharSequence) strHeader$default2, (CharSequence) "application/json", true)) {
                            if (cancellableContinuation.isActive()) {
                                CancellableContinuation<RawResponse> cancellableContinuation2 = cancellableContinuation;
                                int iCode3 = response3.code();
                                String strHeader$default3 = Response.header$default(response3, "retry-after", null, 2, null);
                                ResponseBody responseBodyBody2 = response3.body();
                                String strString2 = responseBodyBody2 != null ? responseBodyBody2.string() : null;
                                RawResponse rawResponse2 = new RawResponse(iCode3, strHeader$default3, strString2 == null ? "" : strString2, null, 8, null);
                                Result.Companion companion2 = Result.INSTANCE;
                                cancellableContinuation2.resumeWith(Result.m9749constructorimpl(rawResponse2));
                            }
                            CloseableKt.closeFinally(response2, null);
                            return;
                        }
                        ResponseBody responseBodyBody3 = response3.body();
                        if (responseBodyBody3 == null || (source = responseBodyBody3.getSource()) == null) {
                            throw new ModelError.BadResponse("流式响应没有内容", null, 2, null);
                        }
                        ArrayList arrayList = new ArrayList();
                        Ref.IntRef intRef = new Ref.IntRef();
                        while (true) {
                            z = false;
                            if (!cancellableContinuation.isActive() || (utf8Line = source.readUtf8Line()) == null) {
                                break;
                                break;
                            } else if (utf8Line.length() == 0) {
                                if (onResponse$lambda$0$dispatch(arrayList, intRef, attempt5, function4)) {
                                    break;
                                }
                            } else if (StringsKt.startsWith$default(utf8Line, "data:", false, 2, obj)) {
                                arrayList.add(StringsKt.removePrefix(StringsKt.removePrefix(utf8Line, (CharSequence) "data:"), (CharSequence) StringUtils.SPACE));
                                obj = null;
                            }
                        }
                        if (cancellableContinuation.isActive()) {
                            onResponse$lambda$0$dispatch(arrayList, intRef, attempt5, function4);
                            String strHeader$default4 = Response.header$default(response3, "Content-Type", null, 2, null);
                            if (strHeader$default4 != null && StringsKt.contains((CharSequence) strHeader$default4, (CharSequence) "event-stream", true)) {
                                z = true;
                            }
                            if (intRef.element == 0 && !z) {
                                String strHeader$default5 = Response.header$default(response3, "Content-Type", null, 2, null);
                                if (strHeader$default5 != null) {
                                    str = strHeader$default5;
                                }
                                throw new ModelError.BadResponse("返回的不是流式内容(Content-Type: " + str + ")", null, 2, null);
                            }
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m9749constructorimpl(new RawResponse(response3.code(), Response.header$default(response3, "retry-after", null, 2, null), "", null, 8, null)));
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(response2, null);
                    } catch (Exception e) {
                        e = e;
                        if (cancellableContinuation.isActive()) {
                            CancellableContinuation<RawResponse> cancellableContinuation3 = cancellableContinuation;
                            Result.Companion companion4 = Result.INSTANCE;
                            if (e instanceof IOException) {
                                e = new ModelError.Network(e);
                            }
                            cancellableContinuation3.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(e)));
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(response2, th);
                        throw th2;
                    }
                }
            }

            private static final boolean onResponse$lambda$0$dispatch(List<String> list, Ref.IntRef intRef, TraceCall.Attempt attempt5, Function1<? super String, Boolean> function4) {
                if (list.isEmpty()) {
                    return false;
                }
                intRef.element++;
                String strJoinToString$default = CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, null, 62, null);
                if (attempt5 != null) {
                    attempt5.packet(strJoinToString$default);
                }
                boolean zBooleanValue = function4.invoke(strJoinToString$default).booleanValue();
                list.clear();
                return zBooleanValue;
            }
        });
        result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(c13842);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    public static /* synthetic */ Long retryAfterMs$default(HttpSupport httpSupport, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return httpSupport.retryAfterMs(str, str2);
    }

    public final Long retryAfterMs(String header, String body) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String str;
        Double doubleOrNull;
        String string;
        Double doubleOrNull2;
        if (header != null && (string = StringsKt.trim((CharSequence) header).toString()) != null && (doubleOrNull2 = StringsKt.toDoubleOrNull(string)) != null) {
            return Long.valueOf((long) (doubleOrNull2.doubleValue() * ((double) 1000)));
        }
        if (body == null || (matchResultFind$default = Regex.find$default(RETRY_AFTER_BODY, body, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null || (doubleOrNull = StringsKt.toDoubleOrNull(str)) == null) {
            return null;
        }
        return Long.valueOf((long) (doubleOrNull.doubleValue() * ((double) 1000)));
    }
}
