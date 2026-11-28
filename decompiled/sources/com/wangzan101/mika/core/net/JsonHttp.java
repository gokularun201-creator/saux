package com.wangzan101.mika.core.net;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: JsonHttp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJx\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u000f0\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\u000f0\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u000f0\u0017H\u0086@¢\u0006\u0002\u0010\u001cJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\tH\u0002J\u0016\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/net/JsonHttp;", "", "<init>", "()V", "MAX_RESPONSE_CHARS", "", "JSON_TYPE", "Lokhttp3/MediaType;", "USER_AGENT", "", "json", "Lokhttp3/RequestBody;", "body", "Lkotlinx/serialization/json/JsonObject;", NotificationCompat.CATEGORY_CALL, ExifInterface.GPS_DIRECTION_TRUE, "client", "Lokhttp3/OkHttpClient;", "request", "Lokhttp3/Request;", NotificationCompat.CATEGORY_SERVICE, "timeoutSec", "special", "Lkotlin/Function1;", "Lokhttp3/Response;", "failure", "Lcom/wangzan101/mika/core/net/JsonHttp$Failure;", "parse", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failureOf", "response", "text", "o", "name", "Failure", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonHttp {
    public static final JsonHttp INSTANCE = new JsonHttp();
    private static final MediaType JSON_TYPE = MediaType.INSTANCE.get("application/json");
    private static final int MAX_RESPONSE_CHARS = 1000000;
    private static final String USER_AGENT = "Saux (+https://github.com/Arvindvincentz/mika-phone)";

    /* JADX INFO: renamed from: com.wangzan101.mika.core.net.JsonHttp$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: JsonHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.net.JsonHttp", f = "JsonHttp.kt", i = {0, 0}, l = {45}, m = NotificationCompat.CATEGORY_CALL, n = {NotificationCompat.CATEGORY_SERVICE, "failure"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return JsonHttp.this.call(null, null, null, null, null, null, null, this);
        }
    }

    private JsonHttp() {
    }

    /* JADX INFO: compiled from: JsonHttp.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/net/JsonHttp$Failure;", "", "code", "", "message", "retryAfterSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getRetryAfterSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/wangzan101/mika/core/net/JsonHttp$Failure;", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failure {
        private final String code;
        private final String message;
        private final Long retryAfterSeconds;

        public static /* synthetic */ Failure copy$default(Failure failure, String str, String str2, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failure.code;
            }
            if ((i & 2) != 0) {
                str2 = failure.message;
            }
            if ((i & 4) != 0) {
                l = failure.retryAfterSeconds;
            }
            return failure.copy(str, str2, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getRetryAfterSeconds() {
            return this.retryAfterSeconds;
        }

        public final Failure copy(String code, String message, Long retryAfterSeconds) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Failure(code, message, retryAfterSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.code, failure.code) && Intrinsics.areEqual(this.message, failure.message) && Intrinsics.areEqual(this.retryAfterSeconds, failure.retryAfterSeconds);
        }

        public int hashCode() {
            int iHashCode = ((this.code.hashCode() * 31) + this.message.hashCode()) * 31;
            Long l = this.retryAfterSeconds;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            return "Failure(code=" + this.code + ", message=" + this.message + ", retryAfterSeconds=" + this.retryAfterSeconds + ")";
        }

        public Failure(String code, String message, Long l) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = code;
            this.message = message;
            this.retryAfterSeconds = l;
        }

        public /* synthetic */ Failure(String str, String str2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : l);
        }

        public final String getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public final Long getRetryAfterSeconds() {
            return this.retryAfterSeconds;
        }
    }

    public final RequestBody json(JsonObject body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return RequestBody.INSTANCE.create(body.toString(), JSON_TYPE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object call(OkHttpClient okHttpClient, Request request, final String str, Integer num, final Function1<? super Response, ? extends T> function1, final Function1<? super Failure, ? extends T> function2, final Function1<? super JsonObject, ? extends T> function3, Continuation<? super T> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objAwaitBody = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objAwaitBody);
                Call callNewCall = okHttpClient.newCall(request.newBuilder().header("Accept", "application/json").header("User-Agent", USER_AGENT).build());
                Function1 function4 = new Function1() { // from class: com.wangzan101.mika.core.net.JsonHttp$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JsonHttp.call$lambda$3(function1, str, function2, function3, (Response) obj);
                    }
                };
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = function2;
                anonymousClass1.label = 1;
                objAwaitBody = AwaitBodyKt.awaitBody(callNewCall, num, function4, anonymousClass1);
                if (objAwaitBody == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function2 = (Function1) anonymousClass1.L$1;
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwaitBody);
            }
            return objAwaitBody;
        } catch (IOException unused) {
            return function2.invoke(new Failure("offline", "The " + str + " service could not be reached; check the network and proxy.", null, 4, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object call$lambda$3(Function1 function1, String str, Function1 function2, Function1 function3, Response response) throws IOException {
        String string;
        Reader readerCharStream;
        Intrinsics.checkNotNullParameter(response, "response");
        Object objInvoke = function1.invoke(response);
        if (objInvoke != null) {
            return objInvoke;
        }
        Failure failureFailureOf = INSTANCE.failureOf(response, str);
        if (failureFailureOf != null) {
            return function2.invoke(failureFailureOf);
        }
        ResponseBody responseBodyBody = response.body();
        JsonObject jsonObject = null;
        if (responseBodyBody == null || (readerCharStream = responseBodyBody.charStream()) == null) {
            string = null;
        } else {
            Reader reader = readerCharStream;
            try {
                Reader reader2 = reader;
                StringBuilder sb = new StringBuilder();
                char[] cArr = new char[8192];
                while (true) {
                    int i = reader2.read(cArr, 0, Math.min(8192, 1000001 - sb.length()));
                    if (i != -1) {
                        if (sb.length() + i > 1000000) {
                            Object objInvoke2 = function2.invoke(new Failure("invalid_response", "The " + str + " service response is too large.", null, 4, null));
                            CloseableKt.closeFinally(reader, null);
                            return objInvoke2;
                        }
                        sb.append(cArr, 0, i);
                    } else {
                        string = sb.toString();
                        CloseableKt.closeFinally(reader, null);
                        break;
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(reader, th);
                    throw th2;
                }
            }
        }
        if (string == null) {
            string = "";
        }
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(string);
            if (toJsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) toJsonElement;
            }
        } catch (IllegalArgumentException unused) {
        }
        if (jsonObject == null) {
            return function2.invoke(new Failure("invalid_response", "The " + str + " service did not return a JSON object.", null, 4, null));
        }
        return function3.invoke(jsonObject);
    }

    private final Failure failureOf(Response response, String service) {
        Long longOrNull;
        int iCode = response.code();
        Long lValueOf = null;
        if (200 <= iCode && iCode < 300) {
            return null;
        }
        if (iCode == 401 || iCode == 403) {
            return new Failure("authentication_failed", "The " + service + " service rejected the configured API key.", null, 4, null);
        }
        if (iCode == 402) {
            return new Failure("quota_exhausted", "The " + service + " service reports that its quota or credits are exhausted.", null, 4, null);
        }
        if (iCode == 429) {
            String str = "The " + service + " service is rate limiting requests; retry later or use the browser.";
            String strHeader$default = Response.header$default(response, "Retry-After", null, 2, null);
            if (strHeader$default != null && (longOrNull = StringsKt.toLongOrNull(strHeader$default)) != null) {
                lValueOf = Long.valueOf(RangesKt.coerceAtLeast(longOrNull.longValue(), 0L));
            }
            return new Failure("rate_limited", str, lValueOf);
        }
        return new Failure("service_unavailable", "The " + service + " service returned HTTP " + response.code() + ".", null, 4, null);
    }

    public final String text(JsonObject o, String name) {
        String contentOrNull;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(name, "name");
        Object obj = o.get((Object) name);
        String string = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            string = StringsKt.trim((CharSequence) contentOrNull).toString();
        }
        return string == null ? "" : string;
    }
}
