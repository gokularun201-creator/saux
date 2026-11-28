package com.wangzan101.mika.voice;

import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DoubaoProtocol.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/DoubaoCredentials;", "", VoiceVendors.F_API_KEY, "", VoiceVendors.F_APP_ID, "accessKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "getAppId", "getAccessKey", "valid", "", "getValid", "()Z", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubaoCredentials {
    public static final int $stable = 0;
    private final String accessKey;
    private final String apiKey;
    private final String appId;

    public DoubaoCredentials() {
        this(null, null, null, 7, null);
    }

    public DoubaoCredentials(String apiKey, String appId, String accessKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        this.apiKey = apiKey;
        this.appId = appId;
        this.accessKey = accessKey;
    }

    public /* synthetic */ DoubaoCredentials(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getValid() {
        if (StringsKt.isBlank(this.apiKey)) {
            if (!StringsKt.isBlank(this.appId) && !StringsKt.isBlank(this.accessKey)) {
                return true;
            }
        } else if (StringsKt.isBlank(this.appId) && StringsKt.isBlank(this.accessKey)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "DoubaoCredentials([redacted])";
    }
}
