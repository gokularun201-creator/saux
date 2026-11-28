package com.wangzan101.mika.voice.vendors;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VendorHttp.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/TencentAuth;", "", "<init>", "()V", "headers", "", "", NotificationCompat.CATEGORY_SERVICE, "action", "version", "payload", VoiceVendors.F_SECRET_ID, VoiceVendors.F_SECRET_KEY, VoiceVendors.F_REGION, "epochSeconds", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TencentAuth {
    public static final int $stable = 0;
    public static final TencentAuth INSTANCE = new TencentAuth();

    private TencentAuth() {
    }

    public final Map<String, String> headers(String service, String action, String version, String payload, String secretId, String secretKey, String region, long epochSeconds) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        String str = service + ".tencentcloudapi.com";
        String str2 = "POST\n/\n\ncontent-type:application/json; charset=utf-8\nhost:" + str + "\n\ncontent-type;host\n" + VendorHttp.INSTANCE.sha256Hex(payload);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str3 = simpleDateFormat.format(Long.valueOf(((long) 1000) * epochSeconds));
        String str4 = str3 + "/" + service + "/tc3_request";
        String str5 = "TC3-HMAC-SHA256\n" + epochSeconds + StringUtils.LF + str4 + StringUtils.LF + VendorHttp.INSTANCE.sha256Hex(str2);
        VendorHttp vendorHttp = VendorHttp.INSTANCE;
        byte[] bytes = ("TC3" + secretKey).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Intrinsics.checkNotNull(str3);
        String strHex = VendorHttp.INSTANCE.hex(VendorHttp.INSTANCE.hmac(VendorHttp.INSTANCE.hmac(VendorHttp.INSTANCE.hmac(vendorHttp.hmac(bytes, str3), service), "tc3_request"), str5));
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("Authorization", "TC3-HMAC-SHA256 Credential=" + secretId + "/" + str4 + ", SignedHeaders=content-type;host, Signature=" + strHex);
        mapCreateMapBuilder.put("Content-Type", "application/json; charset=utf-8");
        mapCreateMapBuilder.put("Host", str);
        mapCreateMapBuilder.put("X-TC-Action", action);
        mapCreateMapBuilder.put("X-TC-Timestamp", String.valueOf(epochSeconds));
        mapCreateMapBuilder.put("X-TC-Version", version);
        if (region != null) {
            mapCreateMapBuilder.put("X-TC-Region", region);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }
}
