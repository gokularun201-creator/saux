package com.wangzan101.mika.cap.web;

import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\"\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebLogin;", "", "cookies", "Landroid/webkit/CookieManager;", "storage", "Landroid/webkit/WebStorage;", "registry", "Lcom/wangzan101/mika/cap/web/SiteRegistry;", "<init>", "(Landroid/webkit/CookieManager;Landroid/webkit/WebStorage;Lcom/wangzan101/mika/cap/web/SiteRegistry;)V", "logout", "", "host", "", "logoutAll", "", "views", "", "Landroid/webkit/WebView;", "database", "Landroid/webkit/WebViewDatabase;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebLogin {
    private final CookieManager cookies;
    private final SiteRegistry registry;
    private final WebStorage storage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WebLogin(CookieManager cookies, WebStorage storage, SiteRegistry siteRegistry) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.cookies = cookies;
        this.storage = storage;
        this.registry = siteRegistry;
    }

    public final int logout(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String strHost = WebUrlPolicy.INSTANCE.host("https://" + StringsKt.trim((CharSequence) host).toString());
        if (strHost == null) {
            return 0;
        }
        int size = 0;
        for (String str : INSTANCE.domainsFor(strHost)) {
            for (String str2 : CollectionsKt.listOf((Object[]) new String[]{ProxyConfig.MATCH_HTTPS, ProxyConfig.MATCH_HTTP})) {
                String str3 = str2 + "://" + str + "/";
                List<String> listCookieNames = INSTANCE.cookieNames(this.cookies.getCookie(str3));
                Iterator<String> it = listCookieNames.iterator();
                while (it.hasNext()) {
                    Iterator<T> it2 = INSTANCE.expiryLines(it.next(), str).iterator();
                    while (it2.hasNext()) {
                        this.cookies.setCookie(str3, (String) it2.next());
                    }
                }
                if (Intrinsics.areEqual(str2, ProxyConfig.MATCH_HTTPS)) {
                    size += listCookieNames.size();
                }
                this.storage.deleteOrigin(str2 + "://" + str);
            }
            this.storage.deleteOrigin("https://www." + str);
        }
        this.cookies.flush();
        SiteRegistry siteRegistry = this.registry;
        if (siteRegistry != null) {
            siteRegistry.remove(strHost);
        }
        return size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logoutAll$default(WebLogin webLogin, List list, WebViewDatabase webViewDatabase, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            webViewDatabase = null;
        }
        webLogin.logoutAll(list, webViewDatabase);
    }

    public final void logoutAll(List<? extends WebView> views, WebViewDatabase database) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(views, "views");
        this.cookies.removeSessionCookies(null);
        this.cookies.removeAllCookies(null);
        this.cookies.flush();
        this.storage.deleteAllData();
        for (WebView webView : views) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebLogin webLogin = this;
                webView.clearCache(true);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (database != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                WebLogin webLogin2 = this;
                database.clearHttpAuthUsernamePassword();
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        SiteRegistry siteRegistry = this.registry;
        if (siteRegistry != null) {
            siteRegistry.clear();
        }
    }

    /* JADX INFO: compiled from: WebLogin.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebLogin$Companion;", "", "<init>", "()V", "domainsFor", "", "", "host", "cookieNames", "header", "expiryLines", "name", "domain", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> domainsFor(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String strRegistrable = WebUrlPolicy.INSTANCE.registrable(host);
            if (strRegistrable == null) {
                return CollectionsKt.listOf(host);
            }
            ArrayList arrayList = new ArrayList();
            while (true) {
                arrayList.add(host);
                if (Intrinsics.areEqual(host, strRegistrable) || !StringsKt.contains$default((CharSequence) host, '.', false, 2, (Object) null)) {
                    break;
                }
                host = StringsKt.substringAfter$default(host, '.', (String) null, 2, (Object) null);
            }
            return arrayList;
        }

        public final List<String> cookieNames(String header) {
            if (header == null) {
                header = "";
            }
            List listSplit$default = StringsKt.split$default((CharSequence) header, new char[]{';'}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) StringsKt.substringBefore$default((String) it.next(), '=', (String) null, 2, (Object) null)).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            return CollectionsKt.distinct(arrayList2);
        }

        public final List<String> expiryLines(String name, String domain) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(domain, "domain");
            return CollectionsKt.listOf((Object[]) new String[]{name + "=; Max-Age=0; Path=/", name + "=; Max-Age=0; Path=/; Domain=." + domain});
        }
    }
}
