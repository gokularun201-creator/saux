package com.wangzan101.mika.browser;

import androidx.webkit.ProxyConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: BrowserDownloadHttp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0000¨\u0006\u0006"}, d2 = {"browserDownloadClient", "Lokhttp3/OkHttpClient;", ProxyConfig.MATCH_HTTP, "cookies", "Lkotlin/Function1;", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserDownloadHttpKt {
    public static final OkHttpClient browserDownloadClient(OkHttpClient http, final Function1<? super String, String> cookies) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        return http.newBuilder().addNetworkInterceptor(new Interceptor() { // from class: com.wangzan101.mika.browser.BrowserDownloadHttpKt$browserDownloadClient$$inlined$-addNetworkInterceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                String str;
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request request = chain.request();
                HttpUrl httpUrlUrl = chain.call().request().url();
                HttpUrl httpUrlUrl2 = request.url();
                Request.Builder builderRemoveHeader = request.newBuilder().removeHeader("Cookie");
                if (Intrinsics.areEqual(httpUrlUrl2.scheme(), httpUrlUrl.scheme()) && Intrinsics.areEqual(httpUrlUrl2.host(), httpUrlUrl.host()) && httpUrlUrl2.port() == httpUrlUrl.port() && (str = (String) cookies.invoke(httpUrlUrl2.getUrl())) != null) {
                    if (StringsKt.isBlank(str)) {
                        str = null;
                    }
                    if (str != null) {
                        builderRemoveHeader.header("Cookie", str);
                    }
                }
                return chain.proceed(builderRemoveHeader.build());
            }
        }).build();
    }
}
