package com.wangzan101.mika.core.cap.wechat;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatImageTransfer;", "", "client", "Lokhttp3/OkHttpClient;", "cdnBaseUrl", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;)V", "base", "Lokhttp3/HttpUrl;", "download", "Lcom/wangzan101/mika/core/cap/wechat/WechatDownloadedImage;", "image", "Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "(Lcom/wangzan101/mika/core/cap/wechat/WechatImage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upload", "Lcom/wangzan101/mika/core/cap/wechat/WechatUploadedImage;", "prepared", "Lcom/wangzan101/mika/core/cap/wechat/PreparedWechatImage;", "response", "Lcom/wangzan101/mika/core/cap/wechat/WechatUploadResponse;", "(Lcom/wangzan101/mika/core/cap/wechat/PreparedWechatImage;Lcom/wangzan101/mika/core/cap/wechat/WechatUploadResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trustedUrl", "value", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatImageTransfer {
    private final HttpUrl base;
    private final OkHttpClient client;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.wechat.WechatImageTransfer$download$1, reason: invalid class name */
    /* JADX INFO: compiled from: WechatImages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.wechat.WechatImageTransfer", f = "WechatImages.kt", i = {0}, l = {144}, m = "download", n = {"key"}, s = {"L$0"})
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
            return WechatImageTransfer.this.download(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.wechat.WechatImageTransfer$upload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatImages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.wechat.WechatImageTransfer", f = "WechatImages.kt", i = {0}, l = {177}, m = "upload", n = {"prepared"}, s = {"L$0"})
    static final class C13341 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13341(Continuation<? super C13341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WechatImageTransfer.this.upload(null, null, this);
        }
    }

    public WechatImageTransfer(OkHttpClient client, String cdnBaseUrl) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(cdnBaseUrl, "cdnBaseUrl");
        this.client = client;
        this.base = HttpUrl.INSTANCE.get(StringsKt.trimEnd(cdnBaseUrl, IOUtils.DIR_SEPARATOR_UNIX));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object download(WechatImage wechatImage, Continuation<? super WechatDownloadedImage> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        String encryptQueryParam;
        String str;
        HttpUrl httpUrlTrustedUrl;
        byte[] bArr;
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
        Object objAwaitWechatResponse = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitWechatResponse);
            JobKt.ensureActive(anonymousClass1.get$context());
            WechatCdnMedia media = wechatImage.getMedia();
            if (media == null) {
                throw new IOException("WeChat image has no media reference");
            }
            Long midSize = wechatImage.getMidSize();
            if ((midSize != null ? midSize.longValue() : 0L) > 10485776) {
                throw new IOException("WeChat image exceeds the 10 MiB limit");
            }
            final byte[] bArrKey$core = WechatImages.INSTANCE.key$core(wechatImage);
            String fullUrl = media.getFullUrl();
            if (fullUrl == null) {
                encryptQueryParam = media.getEncryptQueryParam();
                if (encryptQueryParam != null) {
                    str = StringsKt.isBlank(encryptQueryParam) ? null : encryptQueryParam;
                    if (str != null) {
                        httpUrlTrustedUrl = trustedUrl(this.base.newBuilder().addPathSegment("download").addQueryParameter("encrypted_query_param", str).build().getUrl());
                    }
                }
                throw new IOException("WeChat image has no download reference");
            }
            if (StringsKt.isBlank(fullUrl)) {
                fullUrl = null;
            }
            if (fullUrl == null || (httpUrlTrustedUrl = trustedUrl(fullUrl)) == null) {
                encryptQueryParam = media.getEncryptQueryParam();
                if (encryptQueryParam != null) {
                    if (StringsKt.isBlank(encryptQueryParam)) {
                    }
                    if (str != null) {
                        httpUrlTrustedUrl = trustedUrl(this.base.newBuilder().addPathSegment("download").addQueryParameter("encrypted_query_param", str).build().getUrl());
                    }
                }
                throw new IOException("WeChat image has no download reference");
            }
            OkHttpClient okHttpClient = this.client;
            Request requestBuild = new Request.Builder().url(httpUrlTrustedUrl).get().build();
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.cap.wechat.WechatImageTransfer$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WechatImageTransfer.download$lambda$4(bArrKey$core, (Response) obj);
                }
            };
            anonymousClass1.L$0 = bArrKey$core;
            anonymousClass1.label = 1;
            objAwaitWechatResponse = WechatImagesKt.awaitWechatResponse(okHttpClient, requestBuild, function1, anonymousClass1);
            if (objAwaitWechatResponse == coroutine_suspended) {
                return coroutine_suspended;
            }
            bArr = bArrKey$core;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwaitWechatResponse);
        }
        byte[] bArrCrypt$core = (byte[]) objAwaitWechatResponse;
        JobKt.ensureActive(anonymousClass1.get$context());
        WechatImages wechatImages = WechatImages.INSTANCE;
        if (bArr != null) {
            WechatImages wechatImages2 = WechatImages.INSTANCE;
            Intrinsics.checkNotNull(bArrCrypt$core);
            bArrCrypt$core = wechatImages2.crypt$core(2, bArr, bArrCrypt$core);
        }
        Intrinsics.checkNotNull(bArrCrypt$core);
        return wechatImages.validate(bArrCrypt$core);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] download$lambda$4(byte[] bArr, Response response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.code() != 200) {
            throw new WechatHttpException(response.code());
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            throw new IOException("Empty WeChat image response");
        }
        int i = (bArr == null ? 0 : 16) + WechatImages.MAX_BYTES;
        if (responseBodyBody.getContentLength() > i) {
            throw new IOException("WeChat image exceeds the 10 MiB limit");
        }
        InputStream inputStreamByteStream = responseBodyBody.byteStream();
        try {
            InputStream inputStream = inputStreamByteStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[65536];
            int i2 = 0;
            while (true) {
                int i3 = inputStream.read(bArr2);
                if (i3 < 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(inputStreamByteStream, null);
                    return byteArray;
                }
                i2 += i3;
                if (i2 > i) {
                    throw new IOException("WeChat image exceeds the 10 MiB limit");
                }
                byteArrayOutputStream.write(bArr2, 0, i3);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamByteStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object upload(PreparedWechatImage preparedWechatImage, WechatUploadResponse wechatUploadResponse, Continuation<? super WechatUploadedImage> continuation) {
        C13341 c13341;
        String uploadParam;
        String str;
        HttpUrl httpUrlTrustedUrl;
        if (continuation instanceof C13341) {
            c13341 = (C13341) continuation;
            if ((c13341.label & Integer.MIN_VALUE) != 0) {
                c13341.label -= Integer.MIN_VALUE;
            } else {
                c13341 = new C13341(continuation);
            }
        } else {
            c13341 = new C13341(continuation);
        }
        Object objAwaitWechatResponse = c13341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13341.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitWechatResponse);
            JobKt.ensureActive(c13341.get$context());
            String uploadFullUrl = wechatUploadResponse.getUploadFullUrl();
            if (uploadFullUrl == null) {
                uploadParam = wechatUploadResponse.getUploadParam();
                if (uploadParam != null) {
                    str = StringsKt.isBlank(uploadParam) ? null : uploadParam;
                    if (str != null) {
                        httpUrlTrustedUrl = trustedUrl(this.base.newBuilder().addPathSegment("upload").addQueryParameter("encrypted_query_param", str).addQueryParameter("filekey", preparedWechatImage.getFileKey()).build().getUrl());
                    }
                }
                throw new IOException("WeChat did not provide an image upload address");
            }
            if (StringsKt.isBlank(uploadFullUrl)) {
                uploadFullUrl = null;
            }
            if (uploadFullUrl == null || (httpUrlTrustedUrl = trustedUrl(uploadFullUrl)) == null) {
                uploadParam = wechatUploadResponse.getUploadParam();
                if (uploadParam != null) {
                    if (StringsKt.isBlank(uploadParam)) {
                    }
                    if (str != null) {
                        httpUrlTrustedUrl = trustedUrl(this.base.newBuilder().addPathSegment("upload").addQueryParameter("encrypted_query_param", str).addQueryParameter("filekey", preparedWechatImage.getFileKey()).build().getUrl());
                    }
                }
                throw new IOException("WeChat did not provide an image upload address");
            }
            Request requestBuild = new Request.Builder().url(httpUrlTrustedUrl).post(RequestBody.Companion.create$default(RequestBody.INSTANCE, preparedWechatImage.getEncrypted(), MediaType.INSTANCE.get("application/octet-stream"), 0, 0, 6, (Object) null)).build();
            OkHttpClient okHttpClient = this.client;
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.cap.wechat.WechatImageTransfer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WechatImageTransfer.upload$lambda$10((Response) obj);
                }
            };
            c13341.L$0 = preparedWechatImage;
            c13341.label = 1;
            objAwaitWechatResponse = WechatImagesKt.awaitWechatResponse(okHttpClient, requestBuild, function1, c13341);
            if (objAwaitWechatResponse == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            preparedWechatImage = (PreparedWechatImage) c13341.L$0;
            ResultKt.throwOnFailure(objAwaitWechatResponse);
        }
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = preparedWechatImage.getKeyHex().getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new WechatUploadedImage(new WechatImage(new WechatCdnMedia((String) objAwaitWechatResponse, encoder.encodeToString(bytes), Boxing.boxInt(1), (String) null, 8, (DefaultConstructorMarker) null), (String) null, Boxing.boxLong(preparedWechatImage.getEncrypted().length), 2, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String upload$lambda$10(Response uploaded) throws IOException {
        Intrinsics.checkNotNullParameter(uploaded, "uploaded");
        if (uploaded.code() != 200) {
            throw new WechatHttpException(uploaded.code());
        }
        String strHeader$default = Response.header$default(uploaded, "x-encrypted-param", null, 2, null);
        if (strHeader$default != null) {
            String str = StringsKt.isBlank(strHeader$default) ? null : strHeader$default;
            if (str != null) {
                return str;
            }
        }
        throw new IOException("WeChat image upload returned no download reference");
    }

    private final HttpUrl trustedUrl(String value) throws IOException {
        try {
            HttpUrl httpUrl = HttpUrl.INSTANCE.get(value);
            boolean z = Intrinsics.areEqual(httpUrl.scheme(), this.base.scheme()) && Intrinsics.areEqual(httpUrl.host(), this.base.host()) && httpUrl.port() == this.base.port();
            boolean z2 = httpUrl.getIsHttps() && httpUrl.port() == 443 && (Intrinsics.areEqual(httpUrl.host(), "cdn.weixin.qq.com") || StringsKt.endsWith$default(httpUrl.host(), ".cdn.weixin.qq.com", false, 2, (Object) null));
            boolean z3 = z && Intrinsics.areEqual(this.base.scheme(), ProxyConfig.MATCH_HTTP) && SetsKt.setOf((Object[]) new String[]{"127.0.0.1", "::1", "localhost"}).contains(this.base.host());
            if ((z2 || ((z && httpUrl.getIsHttps()) || z3)) && httpUrl.username().length() <= 0 && httpUrl.password().length() <= 0 && httpUrl.fragment() == null) {
                return httpUrl;
            }
            throw new IOException("Untrusted WeChat CDN address");
        } catch (IllegalArgumentException unused) {
            throw new IOException("Invalid WeChat CDN address");
        }
    }
}
