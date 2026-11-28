package com.wangzan101.mika.record;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.net.LocalHosts;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: compiled from: OtlpSender.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rJ.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/record/OtlpSender;", "", "<init>", "()V", "protobuf", "Lokhttp3/MediaType;", "client", "Lokhttp3/OkHttpClient;", "localClient", "headerName", "Lkotlin/text/Regex;", "reserved", "", "", "endpoint", "Lokhttp3/HttpUrl;", "text", "validHeader", "", "name", "value", "send", "Lcom/wangzan101/mika/record/OtlpReceipt;", "archive", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "address", "(Lcom/wangzan101/mika/core/run/trace/TraceArchive;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receipt", "response", "Lokhttp3/Response;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OtlpSender {
    public static final int $stable;
    private static final OkHttpClient client;
    private static final Regex headerName;
    private static final OkHttpClient localClient;
    private static final Set<String> reserved;
    public static final OtlpSender INSTANCE = new OtlpSender();
    private static final MediaType protobuf = MediaType.INSTANCE.get("application/x-protobuf");

    private OtlpSender() {
    }

    static {
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).callTimeout(15L, TimeUnit.SECONDS).build();
        client = okHttpClientBuild;
        localClient = okHttpClientBuild.newBuilder().proxy(Proxy.NO_PROXY).dns(new Dns() { // from class: com.wangzan101.mika.record.OtlpSender$localClient$1
            @Override // okhttp3.Dns
            public List<InetAddress> lookup(String hostname) throws UnknownHostException {
                Intrinsics.checkNotNullParameter(hostname, "hostname");
                List<InetAddress> listLookup = Dns.SYSTEM.lookup(hostname);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLookup) {
                    InetAddress inetAddress = (InetAddress) obj;
                    if (!inetAddress.isLoopbackAddress()) {
                        LocalHosts localHosts = LocalHosts.INSTANCE;
                        String hostAddress = inetAddress.getHostAddress();
                        if (hostAddress == null) {
                            hostAddress = "";
                        }
                        if (localHosts.isLocal(StringsKt.substringBefore$default(hostAddress, '%', (String) null, 2, (Object) null))) {
                        }
                    }
                    arrayList.add(obj);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    throw new UnknownHostException("Local address required");
                }
                return arrayList2;
            }
        }).build();
        headerName = new Regex("[!#$%&'*+.^_`|~0-9a-zA-Z-]+");
        reserved = SetsKt.setOf((Object[]) new String[]{"host", "content-length", "content-type", "content-encoding", "transfer-encoding", "connection", "proxy-connection", "proxy-authorization", "accept", "accept-encoding", "te", "trailer", "upgrade", "expect", "cookie"});
        $stable = 8;
    }

    public final HttpUrl endpoint(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) text).toString());
        if (httpUrl != null && httpUrl.username().length() == 0 && httpUrl.password().length() == 0 && httpUrl.fragment() == null && (httpUrl.getIsHttps() || LocalHosts.INSTANCE.isLocal(httpUrl.host()))) {
            return httpUrl;
        }
        return null;
    }

    public final boolean validHeader(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = value;
        if (str.length() != 0) {
            if (!headerName.matches(name)) {
                return false;
            }
            Set<String> set = reserved;
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set.contains(lowerCase) || StringsKt.isBlank(str)) {
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ((' ' > cCharAt || cCharAt >= 127) && cCharAt != '\t') {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.record.OtlpSender$send$2, reason: invalid class name */
    /* JADX INFO: compiled from: OtlpSender.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/record/OtlpReceipt;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.record.OtlpSender$send$2", f = "OtlpSender.kt", i = {0}, l = {111}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_CALL}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OtlpReceipt>, Object> {
        final /* synthetic */ String $address;
        final /* synthetic */ TraceArchive $archive;
        final /* synthetic */ String $name;
        final /* synthetic */ String $value;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, TraceArchive traceArchive, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$address = str;
            this.$name = str2;
            this.$value = str3;
            this.$archive = traceArchive;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$address, this.$name, this.$value, this.$archive, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OtlpReceipt> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HttpUrl httpUrlEndpoint = OtlpSender.INSTANCE.endpoint(this.$address);
                if (httpUrlEndpoint == null) {
                    throw new IllegalArgumentException("Invalid traces endpoint".toString());
                }
                if (!OtlpSender.INSTANCE.validHeader(this.$name, this.$value)) {
                    throw new IllegalArgumentException("Invalid authentication header".toString());
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                this.$archive.save(byteArrayOutputStream, false);
                final byte[] byteArray = byteArrayOutputStream.toByteArray();
                RequestBody requestBody = new RequestBody() { // from class: com.wangzan101.mika.record.OtlpSender$send$2$body$1
                    @Override // okhttp3.RequestBody
                    public boolean isOneShot() {
                        return true;
                    }

                    @Override // okhttp3.RequestBody
                    /* JADX INFO: renamed from: contentType */
                    public MediaType getContentType() {
                        return OtlpSender.protobuf;
                    }

                    @Override // okhttp3.RequestBody
                    public long contentLength() {
                        return byteArray.length;
                    }

                    @Override // okhttp3.RequestBody
                    public void writeTo(BufferedSink sink) throws IOException {
                        Intrinsics.checkNotNullParameter(sink, "sink");
                        byte[] bArr = byteArray;
                        Intrinsics.checkNotNull(bArr);
                        sink.write(bArr);
                    }
                };
                Request.Builder builderHeader = new Request.Builder().url(httpUrlEndpoint).header("Accept", OtlpSender.protobuf.getMediaType());
                String str = this.$value;
                String str2 = this.$name;
                if (str.length() > 0) {
                    builderHeader.header(str2, str);
                }
                final Call callNewCall = (httpUrlEndpoint.getIsHttps() ? OtlpSender.client : OtlpSender.localClient).newCall(builderHeader.post(requestBody).build());
                this.L$0 = callNewCall;
                this.label = 1;
                AnonymousClass2 anonymousClass2 = this;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass2), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.record.OtlpSender$send$2$2$1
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
                callNewCall.enqueue(new Callback() { // from class: com.wangzan101.mika.record.OtlpSender$send$2$2$2
                    @Override // okhttp3.Callback
                    public void onFailure(Call call, IOException e) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(e, "e");
                        if (cancellableContinuationImpl2.isActive()) {
                            CancellableContinuation<OtlpReceipt> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(e)));
                        }
                    }

                    @Override // okhttp3.Callback
                    public void onResponse(Call call, Response response) throws IOException {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        Response response2 = response;
                        CancellableContinuation<OtlpReceipt> cancellableContinuation = cancellableContinuationImpl2;
                        try {
                            try {
                                OtlpReceipt otlpReceiptReceipt = OtlpSender.INSTANCE.receipt(response2);
                                if (cancellableContinuation.isActive()) {
                                    Result.Companion companion = Result.INSTANCE;
                                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(otlpReceiptReceipt));
                                }
                            } catch (IOException e) {
                                if (cancellableContinuation.isActive()) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(e)));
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
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final Object send(TraceArchive traceArchive, String str, String str2, String str3, Continuation<? super OtlpReceipt> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, str3, traceArchive, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OtlpReceipt receipt(Response response) throws IOException {
        if (response.code() != 200) {
            return new OtlpReceipt.HttpError(response.code());
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            throw new IOException("Missing acknowledgement");
        }
        MediaType mediaType = responseBodyBody.get$contentType();
        String strType = mediaType != null ? mediaType.type() : null;
        MediaType mediaType2 = protobuf;
        if (!Intrinsics.areEqual(strType, mediaType2.type()) || !Intrinsics.areEqual(mediaType.subtype(), mediaType2.subtype())) {
            throw new IOException("Invalid acknowledgement type");
        }
        BufferedSource bodySource = responseBodyBody.getBodySource();
        if (bodySource.request(65537L)) {
            throw new IOException("Oversized acknowledgement");
        }
        ExportTraceServiceResponse from = ExportTraceServiceResponse.parseFrom(bodySource.readByteArray());
        long rejectedSpans = from.getPartialSuccess().getRejectedSpans();
        if (rejectedSpans < 0) {
            throw new IOException("Invalid acknowledgement");
        }
        if (rejectedSpans > 0) {
            return new OtlpReceipt.Rejected(rejectedSpans);
        }
        String errorMessage = from.getPartialSuccess().getErrorMessage();
        Intrinsics.checkNotNullExpressionValue(errorMessage, "getErrorMessage(...)");
        return errorMessage.length() > 0 ? OtlpReceipt.AcceptedWithWarning.INSTANCE : OtlpReceipt.Accepted.INSTANCE;
    }
}
