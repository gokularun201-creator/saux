package com.wangzan101.mika.voice.vendors;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VendorHttp.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/XfyunAuth;", "", "<init>", "()V", ImagesContract.URL, "", "host", "path", VoiceVendors.F_API_KEY, VoiceVendors.F_API_SECRET, "epochMs", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XfyunAuth {
    public static final int $stable = 0;
    public static final XfyunAuth INSTANCE = new XfyunAuth();

    private XfyunAuth() {
    }

    public static /* synthetic */ String url$default(XfyunAuth xfyunAuth, String str, String str2, String str3, String str4, long j, int i, Object obj) {
        if ((i & 16) != 0) {
            j = System.currentTimeMillis();
        }
        return xfyunAuth.url(str, str2, str3, str4, j);
    }

    public final String url(String host, String path, String apiKey, String apiSecret, long epochMs) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(apiSecret, "apiSecret");
        String strRfc1123 = VendorHttp.INSTANCE.rfc1123(epochMs);
        Base64.Encoder encoder = Base64.getEncoder();
        VendorHttp vendorHttp = VendorHttp.INSTANCE;
        byte[] bytes = apiSecret.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = encoder.encodeToString(vendorHttp.hmac(bytes, "host: " + host + "\ndate: " + strRfc1123 + "\nGET " + path + " HTTP/1.1"));
        Base64.Encoder encoder2 = Base64.getEncoder();
        byte[] bytes2 = ("api_key=\"" + apiKey + "\", algorithm=\"hmac-sha256\", headers=\"host date request-line\", signature=\"" + strEncodeToString + "\"").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strEncodeToString2 = encoder2.encodeToString(bytes2);
        Intrinsics.checkNotNull(strEncodeToString2);
        return "wss://" + host + path + "?authorization=" + url$enc(strEncodeToString2) + "&date=" + url$enc(strRfc1123) + "&host=" + url$enc(host);
    }

    private static final String url$enc(String str) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(str, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }
}
