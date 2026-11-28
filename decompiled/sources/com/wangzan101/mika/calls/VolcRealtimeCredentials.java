package com.wangzan101.mika.calls;

import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Request;

/* JADX INFO: compiled from: VolcRealtimeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "", VoiceVendors.F_API_KEY, "", VoiceVendors.F_APP_ID, "accessKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiKey$app_release", "()Ljava/lang/String;", "getAppId$app_release", "getAccessKey$app_release", "usesApiKey", "", "valid", "getValid", "()Z", "applyHeaders", "", "builder", "Lokhttp3/Request$Builder;", "applyHeaders$app_release", "isHeaderValue", "value", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolcRealtimeCredentials {
    public static final int $stable = 0;
    private final String accessKey;
    private final String apiKey;
    private final String appId;
    private final boolean usesApiKey;

    public VolcRealtimeCredentials() {
        this(null, null, null, 7, null);
    }

    public VolcRealtimeCredentials(String apiKey, String appId, String accessKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        String string = StringsKt.trim((CharSequence) apiKey).toString();
        this.apiKey = string;
        this.appId = StringsKt.trim((CharSequence) appId).toString();
        this.accessKey = StringsKt.trim((CharSequence) accessKey).toString();
        this.usesApiKey = string.length() > 0;
    }

    public /* synthetic */ VolcRealtimeCredentials(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    /* JADX INFO: renamed from: getApiKey$app_release, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: getAppId$app_release, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: getAccessKey$app_release, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    public final boolean getValid() {
        if (this.usesApiKey) {
            return isHeaderValue(this.apiKey);
        }
        return isHeaderValue(this.appId) && isHeaderValue(this.accessKey);
    }

    public final void applyHeaders$app_release(Request.Builder builder) throws VolcRealtimeException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!getValid()) {
            throw new VolcRealtimeException(VolcRealtimeException.Kind.AUTH, null, 2, null);
        }
        if (this.usesApiKey) {
            builder.header("X-Api-Key", this.apiKey);
            return;
        }
        Request.Builder builderHeader = builder.header("X-Api-App-Id", this.appId).header("X-Api-Access-Key", this.accessKey).header("X-Api-Resource-Id", VolcRealtimeProtocol.RESOURCE).header("X-Api-App-Key", VolcRealtimeProtocol.LEGACY_APP_KEY);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        builderHeader.header("X-Api-Request-Id", string);
    }

    private final boolean isHeaderValue(String value) {
        String str = value;
        if (str.length() <= 0 || value.length() > 1024) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "VolcRealtimeCredentials(redacted)";
    }
}
