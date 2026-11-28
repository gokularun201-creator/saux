package com.wangzan101.mika.core.cap.wechat;

import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.Arrays;
import java.util.Base64;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u001e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J0\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J&\u0010&\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J8\u0010+\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010,\u001a\u00020'2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010-JR\u0010.\u001a\u0002H/\"\u0006\b\u0000\u00100\u0018\u0001\"\u0006\b\u0001\u0010/\u0018\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u0002H02\f\u00103\u001a\b\u0012\u0004\u0012\u0002H0042\f\u00105\u001a\b\u0012\u0004\u0012\u0002H/06H\u0082\b¢\u0006\u0002\u00107J)\u00108\u001a\u0002H0\"\u0004\b\u0000\u001002\u0006\u00109\u001a\u00020\u001a2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002H006H\u0002¢\u0006\u0002\u0010;J4\u0010<\u001a\u0002H0\"\u0004\b\u0000\u001002\u0006\u00109\u001a\u00020\u001a2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002H0062\b\b\u0002\u0010=\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010>J)\u0010?\u001a\u0002H0\"\u0004\b\u0000\u001002\u0006\u0010@\u001a\u00020A2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002H006H\u0002¢\u0006\u0002\u0010BJ\u0018\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0002J\u0014\u0010F\u001a\u00020G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u0005H\u0002J\b\u0010K\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatApi;", "", "client", "Lokhttp3/OkHttpClient;", "channelVersion", "", "defaultBaseUrl", "cdnBaseUrl", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "mediaClient", "images", "Lcom/wangzan101/mika/core/cap/wechat/WechatImageTransfer;", "startLogin", "Lcom/wangzan101/mika/core/cap/wechat/WechatQrStart;", "pollLogin", "Lcom/wangzan101/mika/core/cap/wechat/WechatQrStatus;", "qrcode", "updates", "Lcom/wangzan101/mika/core/cap/wechat/WechatUpdates;", "account", "Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;", "cursor", "updatesCancellable", "(Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatesRequest", "Lokhttp3/Request;", "sendText", "", "peerId", "clientId", "text", "contextToken", "downloadImage", "Lcom/wangzan101/mika/core/cap/wechat/WechatDownloadedImage;", "image", "Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "(Lcom/wangzan101/mika/core/cap/wechat/WechatImage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadImage", "Lcom/wangzan101/mika/core/cap/wechat/WechatUploadedImage;", "bytes", "", "(Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendImage", "uploaded", "(Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/wechat/WechatUploadedImage;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "post", "R", ExifInterface.GPS_DIRECTION_TRUE, "path", "body", "bodySerializer", "Lkotlinx/serialization/SerializationStrategy;", "responseSerializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "execute", "request", "serializer", "(Lokhttp3/Request;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "executeCancellable", ProxyConfig.MATCH_HTTP, "(Lokhttp3/Request;Lkotlinx/serialization/DeserializationStrategy;Lokhttp3/OkHttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decode", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "endpoint", "Lokhttp3/HttpUrl;", "base", "headers", "Lokhttp3/Headers;", HelperHandoff.KEY_TOKEN, "encodeVersion", "version", "randomUin", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatApi {
    private final String channelVersion;
    private final OkHttpClient client;
    private final String defaultBaseUrl;
    private final WechatImageTransfer images;
    private final OkHttpClient mediaClient;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.wechat.WechatApi$uploadImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.wechat.WechatApi", f = "WechatApi.kt", i = {0, 0, 1}, l = {217, 222, 223}, m = "uploadImage", n = {"account", "peerId", "prepared"}, s = {"L$0", "L$1", "L$0"})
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
            return WechatApi.this.uploadImage(null, null, null, this);
        }
    }

    public WechatApi(OkHttpClient client, String channelVersion, String defaultBaseUrl, String cdnBaseUrl) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(channelVersion, "channelVersion");
        Intrinsics.checkNotNullParameter(defaultBaseUrl, "defaultBaseUrl");
        Intrinsics.checkNotNullParameter(cdnBaseUrl, "cdnBaseUrl");
        this.client = client;
        this.channelVersion = channelVersion;
        this.defaultBaseUrl = defaultBaseUrl;
        OkHttpClient okHttpClientBuild = client.newBuilder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).callTimeout(60L, TimeUnit.SECONDS).build();
        this.mediaClient = okHttpClientBuild;
        this.images = new WechatImageTransfer(okHttpClientBuild, cdnBaseUrl);
    }

    public /* synthetic */ WechatApi(OkHttpClient okHttpClient, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, str, (i & 4) != 0 ? "https://ilinkai.weixin.qq.com" : str2, (i & 8) != 0 ? WechatImages.CDN_BASE_URL : str3);
    }

    public final WechatQrStart startLogin() {
        return (WechatQrStart) execute(new Request.Builder().url(endpoint(this.defaultBaseUrl, "get_bot_qrcode").newBuilder().addQueryParameter("bot_type", ExifInterface.GPS_MEASUREMENT_3D).build()).headers(headers$default(this, null, 1, null)).post(RequestBody.Companion.create$default(RequestBody.INSTANCE, new byte[0], (MediaType) null, 0, 0, 6, (Object) null)).build(), WechatQrStart.INSTANCE.serializer());
    }

    public final WechatQrStatus pollLogin(String qrcode) {
        Intrinsics.checkNotNullParameter(qrcode, "qrcode");
        return (WechatQrStatus) execute(new Request.Builder().url(endpoint(this.defaultBaseUrl, "get_qrcode_status").newBuilder().addQueryParameter("qrcode", qrcode).build()).headers(headers$default(this, null, 1, null)).get().build(), WechatQrStatus.INSTANCE.serializer());
    }

    public final WechatUpdates updates(WechatAccount account, String cursor) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return (WechatUpdates) execute(updatesRequest(account, cursor), WechatUpdates.INSTANCE.serializer());
    }

    public final Object updatesCancellable(WechatAccount wechatAccount, String str, Continuation<? super WechatUpdates> continuation) {
        return executeCancellable$default(this, updatesRequest(wechatAccount, str), WechatUpdates.INSTANCE.serializer(), null, continuation, 4, null);
    }

    private final Request updatesRequest(WechatAccount account, String cursor) {
        return new Request.Builder().url(endpoint(account.getBaseUrl(), "getupdates")).headers(headers(account.getToken())).post(RequestBody.INSTANCE.create(WechatApiKt.json.encodeToString(UpdatesRequest.INSTANCE.serializer(), new UpdatesRequest(cursor, new WechatBaseInfo(this.channelVersion))), WechatApiKt.jsonBody)).build();
    }

    public final void sendText(WechatAccount account, String peerId, String clientId, String text, String contextToken) throws IOException {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(text, "text");
        String str = null;
        String str2 = "";
        long j = 0;
        int i = 2;
        int i2 = 2;
        String str3 = null;
        SendRequest sendRequest = new SendRequest(new WechatMessage(str, str2, peerId, clientId, j, i, i2, CollectionsKt.listOf(new WechatItem(1, new WechatText(text), (WechatImage) null, (WechatReference) null, (String) null, 28, (DefaultConstructorMarker) null)), contextToken, str3, 529, (DefaultConstructorMarker) null), new WechatBaseInfo(this.channelVersion));
        KSerializer<SendRequest> kSerializerSerializer = SendRequest.INSTANCE.serializer();
        execute(new Request.Builder().url(endpoint(account.getBaseUrl(), "sendmessage")).headers(headers(account.getToken())).post(RequestBody.INSTANCE.create(WechatApiKt.json.encodeToString(kSerializerSerializer, sendRequest), WechatApiKt.jsonBody)).build(), WechatQrStart.INSTANCE.serializer());
    }

    public final Object downloadImage(WechatImage wechatImage, Continuation<? super WechatDownloadedImage> continuation) {
        return this.images.download(wechatImage, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object uploadImage(WechatAccount wechatAccount, String str, byte[] bArr, Continuation<? super WechatUploadedImage> continuation) {
        AnonymousClass1 anonymousClass1;
        WechatAccount wechatAccount2;
        String str2;
        PreparedWechatImage preparedWechatImage;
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
        Object objPrepare$core = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                String str3 = (String) anonymousClass1.L$1;
                WechatAccount wechatAccount3 = (WechatAccount) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objPrepare$core);
                str2 = str3;
                wechatAccount2 = wechatAccount3;
            } else if (i == 2) {
                preparedWechatImage = (PreparedWechatImage) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objPrepare$core);
                WechatImageTransfer wechatImageTransfer = this.images;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                objPrepare$core = wechatImageTransfer.upload(preparedWechatImage, (WechatUploadResponse) objPrepare$core, anonymousClass1);
                if (objPrepare$core == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPrepare$core);
            }
            return objPrepare$core;
        }
        ResultKt.throwOnFailure(objPrepare$core);
        WechatImages wechatImages = WechatImages.INSTANCE;
        wechatAccount2 = wechatAccount;
        anonymousClass1.L$0 = wechatAccount2;
        anonymousClass1.L$1 = str;
        anonymousClass1.label = 1;
        objPrepare$core = wechatImages.prepare$core(bArr, anonymousClass1);
        if (objPrepare$core == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        PreparedWechatImage preparedWechatImage2 = (PreparedWechatImage) objPrepare$core;
        Request requestBuild = new Request.Builder().url(endpoint(wechatAccount2.getBaseUrl(), "getuploadurl")).headers(headers(wechatAccount2.getToken())).post(RequestBody.INSTANCE.create(WechatApiKt.json.encodeToString(WechatUploadRequest.INSTANCE.serializer(), new WechatUploadRequest(preparedWechatImage2.getFileKey(), 1, str2, preparedWechatImage2.getPlainSize(), preparedWechatImage2.getMd5(), preparedWechatImage2.getEncrypted().length, true, preparedWechatImage2.getKeyHex(), new WechatBaseInfo(this.channelVersion))), WechatApiKt.jsonBody)).build();
        KSerializer<WechatUploadResponse> kSerializerSerializer = WechatUploadResponse.INSTANCE.serializer();
        OkHttpClient okHttpClient = this.mediaClient;
        anonymousClass1.L$0 = preparedWechatImage2;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        Object objExecuteCancellable = executeCancellable(requestBuild, kSerializerSerializer, okHttpClient, anonymousClass1);
        if (objExecuteCancellable == coroutine_suspended) {
            return coroutine_suspended;
        }
        preparedWechatImage = preparedWechatImage2;
        objPrepare$core = objExecuteCancellable;
        WechatImageTransfer wechatImageTransfer2 = this.images;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 3;
        objPrepare$core = wechatImageTransfer2.upload(preparedWechatImage, (WechatUploadResponse) objPrepare$core, anonymousClass1);
        if (objPrepare$core == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objPrepare$core;
    }

    public final Object sendImage(WechatAccount wechatAccount, String str, String str2, WechatUploadedImage wechatUploadedImage, String str3, Continuation<? super Unit> continuation) {
        Object objExecuteCancellable = executeCancellable(new Request.Builder().url(endpoint(wechatAccount.getBaseUrl(), "sendmessage")).headers(headers(wechatAccount.getToken())).post(RequestBody.INSTANCE.create(WechatApiKt.json.encodeToString(SendRequest.INSTANCE.serializer(), new SendRequest(new WechatMessage((String) null, "", str, str2, 0L, 2, 2, CollectionsKt.listOf(new WechatItem(2, (WechatText) null, wechatUploadedImage.getImage(), (WechatReference) null, (String) null, 26, (DefaultConstructorMarker) null)), str3, (String) null, 529, (DefaultConstructorMarker) null), new WechatBaseInfo(this.channelVersion))), WechatApiKt.jsonBody)).build(), WechatQrStart.INSTANCE.serializer(), this.mediaClient, continuation);
        return objExecuteCancellable == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteCancellable : Unit.INSTANCE;
    }

    private final /* synthetic */ <T, R> R post(WechatAccount account, String path, T body, SerializationStrategy<? super T> bodySerializer, DeserializationStrategy<? extends R> responseSerializer) {
        return (R) execute(new Request.Builder().url(endpoint(account.getBaseUrl(), path)).headers(headers(account.getToken())).post(RequestBody.INSTANCE.create(WechatApiKt.json.encodeToString(bodySerializer, body), WechatApiKt.jsonBody)).build(), responseSerializer);
    }

    private final <T> T execute(Request request, DeserializationStrategy<? extends T> serializer) throws IOException {
        Response responseExecute = this.client.newCall(request).execute();
        try {
            T t = (T) decode(responseExecute, serializer);
            CloseableKt.closeFinally(responseExecute, null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    static /* synthetic */ Object executeCancellable$default(WechatApi wechatApi, Request request, DeserializationStrategy deserializationStrategy, OkHttpClient okHttpClient, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            okHttpClient = wechatApi.client;
        }
        return wechatApi.executeCancellable(request, deserializationStrategy, okHttpClient, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object executeCancellable(Request request, final DeserializationStrategy<? extends T> deserializationStrategy, OkHttpClient okHttpClient, Continuation<? super T> continuation) {
        return WechatImagesKt.awaitWechatResponse(okHttpClient, request, new Function1() { // from class: com.wangzan101.mika.core.cap.wechat.WechatApi$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatApi.executeCancellable$lambda$1(this.f$0, deserializationStrategy, (Response) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object executeCancellable$lambda$1(WechatApi wechatApi, DeserializationStrategy deserializationStrategy, Response it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return wechatApi.decode(it, deserializationStrategy);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T decode(Response response, DeserializationStrategy<? extends T> serializer) throws IOException {
        Pair pair;
        ResponseBody responseBodyBody = response.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (strString == null) {
            strString = "";
        }
        if (!response.isSuccessful()) {
            throw new WechatHttpException(response.code());
        }
        if (!StringsKt.isBlank(strString)) {
            T t = (T) WechatApiKt.json.decodeFromString(serializer, strString);
            if (t instanceof WechatQrStart) {
                WechatQrStart wechatQrStart = (WechatQrStart) t;
                pair = TuplesKt.to(Integer.valueOf(wechatQrStart.getRet()), wechatQrStart.getErrmsg());
            } else if (t instanceof WechatQrStatus) {
                WechatQrStatus wechatQrStatus = (WechatQrStatus) t;
                pair = TuplesKt.to(Integer.valueOf(wechatQrStatus.getRet()), wechatQrStatus.getErrmsg());
            } else if (t instanceof WechatUpdates) {
                WechatUpdates wechatUpdates = (WechatUpdates) t;
                pair = TuplesKt.to(Integer.valueOf(wechatUpdates.getRet()), wechatUpdates.getErrmsg());
            } else if (t instanceof WechatUploadResponse) {
                WechatUploadResponse wechatUploadResponse = (WechatUploadResponse) t;
                pair = TuplesKt.to(Integer.valueOf(wechatUploadResponse.getRet()), wechatUploadResponse.getErrmsg());
            } else {
                pair = TuplesKt.to(0, null);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            String str = (String) pair.component2();
            if (iIntValue == 0) {
                return t;
            }
            if (str == null) {
                str = "WeChat API error " + iIntValue;
            }
            throw new WechatApiException(iIntValue, str);
        }
        throw new IOException("WeChat returned an empty response");
    }

    private final HttpUrl endpoint(String base, String path) {
        return HttpUrl.INSTANCE.get(StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX)).newBuilder().addPathSegments("ilink/bot/" + path).build();
    }

    private final Headers headers(String token) {
        Headers.Builder builder = new Headers.Builder();
        builder.add("iLink-App-Id", "bot");
        builder.add("iLink-App-ClientVersion", encodeVersion(this.channelVersion));
        if (token != null) {
            builder.add("AuthorizationType", "ilink_bot_token");
            builder.add("Authorization", "Bearer " + token);
            builder.add("X-WECHAT-UIN", randomUin());
        }
        return builder.build();
    }

    static /* synthetic */ Headers headers$default(WechatApi wechatApi, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return wechatApi.headers(str);
    }

    private final String encodeVersion(String version) throws IOException {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = version;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String strTake = StringsKt.take(sb.toString(), 8);
        if (strTake.length() == 0) {
            strTake = "1";
        }
        String str2 = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf((int) Long.parseLong(strTake))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final String randomUin() {
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bArr = new byte[4];
        Random.INSTANCE.nextBytes(bArr);
        String strEncodeToString = encoder.encodeToString(bArr);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
