package com.wangzan101.mika.settings;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ModelOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderConnection;", "", "<init>", "()V", "keyOf", "", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", "name", "displayName", "c", "Lcom/wangzan101/mika/settings/ProviderConfig;", "nameForUrl", "normalizeUrl", ImagesContract.URL, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderConnection {
    public static final int $stable = 0;
    public static final ProviderConnection INSTANCE = new ProviderConnection();

    private ProviderConnection() {
    }

    public final String keyOf(ProviderConfig.Kind kind, String baseUrl, String name) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        return kind.name() + "|" + normalizeUrl(baseUrl) + "|" + StringsKt.trim((CharSequence) name).toString();
    }

    public final String displayName(ProviderConfig c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String name = c.getName();
        if (StringsKt.isBlank(name)) {
            name = INSTANCE.nameForUrl(c.getBaseUrl());
        }
        return name;
    }

    public final String nameForUrl(String baseUrl) {
        String label;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(baseUrl);
        if (providerPresetForBaseUrl != null && (label = providerPresetForBaseUrl.getLabel()) != null) {
            return label;
        }
        String str = baseUrl;
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) str).toString());
        return httpUrl != null ? httpUrl.host() : StringsKt.trim((CharSequence) str).toString();
    }

    public final String normalizeUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.trimEnd(StringsKt.trim((CharSequence) url).toString(), IOUtils.DIR_SEPARATOR_UNIX);
    }
}
