package com.wangzan101.mika.about;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: UpdateMirrors.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJ\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/about/UpdateMirrors;", "", "<init>", "()V", "MAX", "", "NAME_MAX", "PRESETS", "", "Lcom/wangzan101/mika/about/UpdateMirror;", "getPRESETS", "()Ljava/util/List;", "normalizePrefix", "", "raw", "host", "prefix", "candidates", "officialUrl", "settings", "Lcom/wangzan101/mika/about/MirrorSettings;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateMirrors {
    public static final int MAX = 8;
    public static final int NAME_MAX = 40;
    public static final UpdateMirrors INSTANCE = new UpdateMirrors();
    private static final List<UpdateMirror> PRESETS = CollectionsKt.listOf((Object[]) new UpdateMirror[]{new UpdateMirror("preset-gh-proxy", "GH-Proxy", "https://gh-proxy.com/"), new UpdateMirror("preset-ghfast", "GhFast", "https://ghfast.top/"), new UpdateMirror("preset-ghproxy-net", "GhProxy.net", "https://ghproxy.net/")});
    public static final int $stable = 8;

    private UpdateMirrors() {
    }

    public final List<UpdateMirror> getPRESETS() {
        return PRESETS;
    }

    public final String normalizePrefix(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) raw).toString());
        if (httpUrl != null && httpUrl.getIsHttps() && httpUrl.username().length() <= 0 && httpUrl.password().length() <= 0 && httpUrl.query() == null && httpUrl.fragment() == null && !StringsKt.isBlank(httpUrl.host())) {
            return StringsKt.trimEnd(httpUrl.newBuilder().query(null).fragment(null).build().getUrl(), IOUtils.DIR_SEPARATOR_UNIX) + "/";
        }
        return null;
    }

    public final String host(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(prefix);
        String strHost = httpUrl != null ? httpUrl.host() : null;
        return strHost == null ? "" : strHost;
    }

    public final List<String> candidates(String officialUrl, MirrorSettings settings) {
        Intrinsics.checkNotNullParameter(officialUrl, "officialUrl");
        Intrinsics.checkNotNullParameter(settings, "settings");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (settings.getEnabled()) {
            Iterator<T> it = settings.getMirrors().iterator();
            while (it.hasNext()) {
                listCreateListBuilder.add(((UpdateMirror) it.next()).getPrefix() + officialUrl);
            }
        }
        listCreateListBuilder.add(officialUrl);
        return CollectionsKt.distinct(CollectionsKt.build(listCreateListBuilder));
    }
}
