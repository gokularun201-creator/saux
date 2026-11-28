package com.wangzan101.mika.voice.vendors;

import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.Closeable;
import java.io.IOException;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.time.TimeZones;

/* JADX INFO: compiled from: VendorHttp.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0013J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u001fJ%\u0010 \u001a\u0004\u0018\u00010!*\u00020!2\u0012\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010#\"\u00020\u0001¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010!J\u0013\u0010&\u001a\u0004\u0018\u00010'*\u0004\u0018\u00010!¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170*2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010+\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010,\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u0015J\u000e\u00100\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u0015J\u000e\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020'J*\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00152\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u00106\u001a\u00020'H\u0086@¢\u0006\u0002\u00107R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u00069"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/VendorHttp;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "bytes", "", "request", "Lokhttp3/Request;", ProxyConfig.MATCH_HTTP, "(Lokhttp3/Request;Lokhttp3/OkHttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "text", "", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "statusError", "Lcom/wangzan101/mika/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "", "body", "execute", "Lokhttp3/Response;", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "path", "Lkotlinx/serialization/json/JsonElement;", "keys", "", "(Lkotlinx/serialization/json/JsonElement;[Ljava/lang/Object;)Lkotlinx/serialization/json/JsonElement;", "string", "long", "", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Long;", "jsonObjects", "", "hex", "sha256Hex", "hmac", "key", McpCategory.DATA, "hexToBytes", "rfc1123", "epochMs", "openSocket", "Lcom/wangzan101/mika/voice/vendors/VendorHttp$Socket;", ImagesContract.URL, "timeoutMs", "(Ljava/lang/String;Lokhttp3/OkHttpClient;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Socket", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendorHttp {
    public static final VendorHttp INSTANCE = new VendorHttp();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorHttp$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return VendorHttp.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: client$delegate, reason: from kotlin metadata */
    private static final Lazy client = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.voice.vendors.VendorHttp$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VendorHttp.client_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorHttp$bytes$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorHttp", f = "VendorHttp.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "bytes", n = {}, s = {})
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
            return VendorHttp.this.bytes(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorHttp$jsonObject$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorHttp", f = "VendorHttp.kt", i = {}, l = {51}, m = "jsonObject", n = {}, s = {})
    static final class C18361 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18361(Continuation<? super C18361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorHttp.this.jsonObject(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorHttp$openSocket$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorHttp", f = "VendorHttp.kt", i = {0, 0}, l = {150}, m = "openSocket", n = {"frames", "ws"}, s = {"L$0", "L$1"})
    static final class C18371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C18371(Continuation<? super C18371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorHttp.this.openSocket(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorHttp$text$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorHttp", f = "VendorHttp.kt", i = {}, l = {48}, m = "text", n = {}, s = {})
    static final class C18381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18381(Continuation<? super C18381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorHttp.this.text(null, null, this);
        }
    }

    private VendorHttp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setLenient(true);
        return Unit.INSTANCE;
    }

    public final Json getJson() {
        return json;
    }

    public final OkHttpClient getClient() {
        return (OkHttpClient) client.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient client_delegate$lambda$1() {
        return ProviderStore.INSTANCE.getModelHttp().newBuilder().readTimeout(60L, TimeUnit.SECONDS).build();
    }

    public static /* synthetic */ Object bytes$default(VendorHttp vendorHttp, Request request, OkHttpClient okHttpClient, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            okHttpClient = vendorHttp.getClient();
        }
        return vendorHttp.bytes(request, okHttpClient, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object bytes(Request request, OkHttpClient okHttpClient, Continuation<? super byte[]> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        byte[] bArrBytes;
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
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExecute);
            anonymousClass1.label = 1;
            objExecute = execute(okHttpClient, request, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objExecute);
        }
        Closeable closeable = (Closeable) objExecute;
        try {
            Response response = (Response) closeable;
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null || (bArrBytes = responseBodyBody.bytes()) == null) {
                bArrBytes = new byte[0];
            }
            if (response.isSuccessful()) {
                CloseableKt.closeFinally(closeable, null);
                return bArrBytes;
            }
            throw INSTANCE.statusError(response.code(), new String(bArrBytes, Charsets.UTF_8));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(closeable, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object text$default(VendorHttp vendorHttp, Request request, OkHttpClient okHttpClient, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            okHttpClient = vendorHttp.getClient();
        }
        return vendorHttp.text(request, okHttpClient, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object text(Request request, OkHttpClient okHttpClient, Continuation<? super String> continuation) throws IOException {
        C18381 c18381;
        if (continuation instanceof C18381) {
            c18381 = (C18381) continuation;
            if ((c18381.label & Integer.MIN_VALUE) != 0) {
                c18381.label -= Integer.MIN_VALUE;
            } else {
                c18381 = new C18381(continuation);
            }
        } else {
            c18381 = new C18381(continuation);
        }
        Object objBytes = c18381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBytes);
            c18381.label = 1;
            objBytes = bytes(request, okHttpClient, c18381);
            if (objBytes == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objBytes);
        }
        return new String((byte[]) objBytes, Charsets.UTF_8);
    }

    public static /* synthetic */ Object jsonObject$default(VendorHttp vendorHttp, Request request, OkHttpClient okHttpClient, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            okHttpClient = vendorHttp.getClient();
        }
        return vendorHttp.jsonObject(request, okHttpClient, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object jsonObject(Request request, OkHttpClient okHttpClient, Continuation<? super JsonObject> continuation) throws Throwable {
        C18361 c18361;
        Object objM9749constructorimpl;
        Json json2;
        if (continuation instanceof C18361) {
            c18361 = (C18361) continuation;
            if ((c18361.label & Integer.MIN_VALUE) != 0) {
                c18361.label -= Integer.MIN_VALUE;
            } else {
                c18361 = new C18361(continuation);
            }
        } else {
            c18361 = new C18361(continuation);
        }
        Object obj = c18361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18361.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                VendorHttp vendorHttp = this;
                Json json3 = json;
                c18361.L$0 = json3;
                c18361.label = 1;
                Object objText = text(request, okHttpClient, c18361);
                if (objText == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objText;
                json2 = json3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                json2 = (Json) c18361.L$0;
                ResultKt.throwOnFailure(obj);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(JsonElementKt.getJsonObject(json2.parseToJsonElement((String) obj)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl == null) {
            return objM9749constructorimpl;
        }
        if (thM9752exceptionOrNullimpl instanceof ModelError) {
            throw thM9752exceptionOrNullimpl;
        }
        throw new ModelError.BadResponse("response is not JSON", thM9752exceptionOrNullimpl);
    }

    public final ModelError statusError(int status, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        if (status == 401 || status == 403) {
            return new ModelError.Auth();
        }
        if (status == 429) {
            return new ModelError.RateLimited(null);
        }
        return new ModelError.Server(status, StringsKt.take(body, 300));
    }

    public final String string(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: renamed from: long, reason: not valid java name */
    public final Long m9418long(JsonElement jsonElement) {
        String contentOrNull;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.toLongOrNull(contentOrNull);
    }

    public final List<JsonObject> jsonObjects(String text) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        String str = text;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        int i4 = -1;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i5 = i2 + 1;
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z = false;
                }
            } else if (cCharAt == '\"') {
                z = true;
            } else if (cCharAt == '{') {
                if (i3 != 0) {
                    i2 = i4;
                }
                i3++;
                i4 = i2;
            } else if (cCharAt == '}' && i3 > 0 && (i3 = i3 - 1) == 0 && i4 >= 0) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Json json2 = json;
                    String strSubstring = text.substring(i4, i5);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    objM9749constructorimpl = Result.m9749constructorimpl(JsonElementKt.getJsonObject(json2.parseToJsonElement(strSubstring)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    arrayList.add(jsonObject);
                }
                i4 = -1;
            }
            i++;
            i2 = i5;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hex$lambda$10(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String hex(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return ArraysKt.joinToString$default(bytes, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorHttp$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorHttp.hex$lambda$10(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final String sha256Hex(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return hex(bArrDigest);
    }

    public final byte[] hmac(byte[] key, String data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(key, "HmacSHA256"));
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public final byte[] hexToBytes(String hex) throws ModelError.BadResponse {
        Intrinsics.checkNotNullParameter(hex, "hex");
        String string = StringsKt.trim((CharSequence) hex).toString();
        if (string.length() % 2 == 0) {
            String str = string;
            for (int i = 0; i < str.length(); i++) {
                if (StringsKt.contains$default((CharSequence) "0123456789abcdefABCDEF", str.charAt(i), false, 2, (Object) null)) {
                }
            }
            int length = string.length() / 2;
            byte[] bArr = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                String strSubstring = string.substring(i3, i3 + 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                bArr[i2] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            }
            return bArr;
        }
        throw new ModelError.BadResponse("audio is not hex", null, 2, null);
    }

    public final String rfc1123(long epochMs) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
        String str = simpleDateFormat.format(Long.valueOf(epochMs));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: VendorHttp.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/VendorHttp$Socket;", "", "ws", "Lokhttp3/WebSocket;", "frames", "Lkotlinx/coroutines/channels/Channel;", "", "<init>", "(Lokhttp3/WebSocket;Lkotlinx/coroutines/channels/Channel;)V", "getWs", "()Lokhttp3/WebSocket;", "getFrames", "()Lkotlinx/coroutines/channels/Channel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Socket {
        public static final int $stable = 8;
        private final Channel<String> frames;
        private final WebSocket ws;

        public Socket(WebSocket ws, Channel<String> frames) {
            Intrinsics.checkNotNullParameter(ws, "ws");
            Intrinsics.checkNotNullParameter(frames, "frames");
            this.ws = ws;
            this.frames = frames;
        }

        public final Channel<String> getFrames() {
            return this.frames;
        }

        public final WebSocket getWs() {
            return this.ws;
        }
    }

    public static /* synthetic */ Object openSocket$default(VendorHttp vendorHttp, String str, OkHttpClient okHttpClient, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            okHttpClient = vendorHttp.getClient();
        }
        OkHttpClient okHttpClient2 = okHttpClient;
        if ((i & 4) != 0) {
            j = 10000;
        }
        return vendorHttp.openSocket(str, okHttpClient2, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [okhttp3.WebSocket] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v5, types: [okhttp3.WebSocket] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object openSocket(String str, OkHttpClient okHttpClient, long j, Continuation<? super Socket> continuation) {
        C18371 c18371;
        Channel channel;
        if (continuation instanceof C18371) {
            c18371 = (C18371) continuation;
            if ((c18371.label & Integer.MIN_VALUE) != 0) {
                c18371.label -= Integer.MIN_VALUE;
            } else {
                c18371 = new C18371(continuation);
            }
        } else {
            c18371 = new C18371(continuation);
        }
        Object obj = c18371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18371.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                WebSocket webSocketNewWebSocket = okHttpClient.newWebSocket(new Request.Builder().url((String) str).build(), new WebSocketListener() { // from class: com.wangzan101.mika.voice.vendors.VendorHttp$openSocket$ws$1
                    @Override // okhttp3.WebSocketListener
                    public void onOpen(WebSocket webSocket, Response response) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(response, "response");
                        completableDeferredCompletableDeferred$default.complete(webSocket);
                    }

                    @Override // okhttp3.WebSocketListener
                    public void onMessage(WebSocket webSocket, String text) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(text, "text");
                        channelChannel$default.mo11252trySendJP2dKIU(text);
                    }

                    @Override // okhttp3.WebSocketListener
                    public void onClosing(WebSocket webSocket, int code, String reason) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        webSocket.close(1000, null);
                        SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
                    }

                    @Override // okhttp3.WebSocketListener
                    public void onClosed(WebSocket webSocket, int code, String reason) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
                    }

                    @Override // okhttp3.WebSocketListener
                    public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                        ModelError.Network network;
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(t, "t");
                        if (response == null || (network = VendorHttp.INSTANCE.statusError(response.code(), "")) == null) {
                            network = new ModelError.Network(t);
                        }
                        ModelError modelError = network;
                        completableDeferredCompletableDeferred$default.completeExceptionally(modelError);
                        channelChannel$default.close(modelError);
                    }
                });
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(completableDeferredCompletableDeferred$default, null);
                c18371.L$0 = channelChannel$default;
                c18371.L$1 = webSocketNewWebSocket;
                c18371.label = 1;
                Object objWithTimeout = TimeoutKt.withTimeout(j, anonymousClass2, c18371);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                channel = channelChannel$default;
                obj = objWithTimeout;
                str = webSocketNewWebSocket;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                WebSocket webSocket = (WebSocket) c18371.L$1;
                channel = (Channel) c18371.L$0;
                ResultKt.throwOnFailure(obj);
                str = webSocket;
            }
            return new Socket(str, channel);
        } catch (Throwable th) {
            str.cancel();
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorHttp$openSocket$2, reason: invalid class name */
    /* JADX INFO: compiled from: VendorHttp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lokhttp3/WebSocket;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorHttp$openSocket$2", f = "VendorHttp.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebSocket>, Object> {
        final /* synthetic */ CompletableDeferred<WebSocket> $opened;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CompletableDeferred<WebSocket> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$opened = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$opened, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebSocket> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$opened.await(this);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execute(OkHttpClient okHttpClient, Request request, Continuation<? super Response> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Call callNewCall = okHttpClient.newCall(request);
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.voice.vendors.VendorHttp$execute$2$1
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
        callNewCall.enqueue(new Callback() { // from class: com.wangzan101.mika.voice.vendors.VendorHttp$execute$2$2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<Response> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(new ModelError.Network(e))));
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!cancellableContinuationImpl2.isActive()) {
                    response.close();
                    return;
                }
                CancellableContinuation<Response> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m9749constructorimpl(response));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    public final JsonElement path(JsonElement jsonElement, Object... keys) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        for (Object obj : keys) {
            if (obj instanceof Integer) {
                JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
                if (jsonArray != null) {
                    jsonElement = (JsonElement) CollectionsKt.getOrNull(jsonArray, ((Number) obj).intValue());
                } else {
                    jsonElement = null;
                }
            } else {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) obj.toString());
                } else {
                    jsonElement = null;
                }
            }
        }
        return jsonElement;
    }
}
