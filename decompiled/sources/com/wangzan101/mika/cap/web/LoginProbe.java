package com.wangzan101.mika.cap.web;

import android.util.Log;
import android.webkit.ValueCallback;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.settings.ProviderStore;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LoginProbe.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\bJ(\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020%0)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n #*\u0004\u0018\u00010\"0\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/cap/web/LoginProbe;", "", "<init>", "()V", "LOGIN_PATH", "Lkotlin/text/Regex;", "LOGOUT_EXACT", "", "", "LOGOUT", "", "NOT_LOGOUT", "SIGN_IN", "ACCOUNT", "LOGOUT_SLACK", "", "classify", "Lcom/wangzan101/mika/cap/web/LoginState;", "s", "Lcom/wangzan101/mika/cap/web/LoginSignals;", "isLogout", "", "t", "loginUrl", ImagesContract.URL, "norm", "parse", "raw", "SCRIPT", "getSCRIPT", "()Ljava/lang/String;", "SCAN_BUDGET", "TAG", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", ProviderStore.PROBE_ID, "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "onResult", "Lkotlin/Function2;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginProbe {
    private static final int LOGOUT_SLACK = 4;
    private static final int SCAN_BUDGET = 4000;
    private static final String TAG = "MikaLoginProbe";
    public static final LoginProbe INSTANCE = new LoginProbe();
    private static final Regex LOGIN_PATH = new Regex("(^|[/_.-])(log-?in|sign-?in|sign_in|logon|passport|sso|oauth|authorize|auth/login|account/login|user/login)([/_.?#-]|$)", RegexOption.IGNORE_CASE);
    private static final Set<String> LOGOUT_EXACT = SetsKt.setOf((Object[]) new String[]{"退出", "注销", "logout", "signout"});
    private static final List<String> LOGOUT = CollectionsKt.listOf((Object[]) new String[]{"退出登录", "退出账号", "安全退出", "注销登录", "log out", "sign out", "log off"});
    private static final List<String> NOT_LOGOUT = CollectionsKt.listOf((Object[]) new String[]{"说明", "帮助", "须知", "协议", "账号注销", "注销账号", "注销账户", "help", "how to", "delete account"});
    private static final List<String> SIGN_IN = CollectionsKt.listOf((Object[]) new String[]{"登录", "登入", "请登录", "立即登录", "登录/注册", "注册/登录", "登录 / 注册", "注册 / 登录", "log in", "login", "sign in", "signin", "sign in / register", "sign up / log in"});
    private static final List<String> ACCOUNT = CollectionsKt.listOf((Object[]) new String[]{"个人中心", "我的账号", "我的账户", "账号设置", "账户设置", "my account", "your account", "account settings"});
    private static final String SCRIPT = "(function(){try{\nvar out={url:location.href,pw:false,account:[],avatars:0},budget=4000;\nfunction vis(e){var r=e.getBoundingClientRect();if(r.width<2||r.height<2)return null;var c=getComputedStyle(e);return c.display!=='none'&&c.visibility!=='hidden'&&+c.opacity>0.05?r:null;}\nfunction top(e,r){return r.top+scrollY<160||!!e.closest('header,nav,[role=banner],[role=navigation]');}\nvar w=document.createTreeWalker(document.body||document.documentElement,NodeFilter.SHOW_ELEMENT),e,n=0;\nwhile((e=w.nextNode())&&n++<budget){var t=e.tagName,r;\nif(t==='INPUT'){var y=(e.getAttribute('type')||'').toLowerCase();if(y==='password'&&!out.pw&&vis(e))out.pw=true;if(y!=='submit'&&y!=='button')continue;}\nif(t==='A'||t==='BUTTON'||t==='INPUT'||e.getAttribute('role')==='button'||e.getAttribute('role')==='link'||e.getAttribute('role')==='menuitem'){\nif(out.account.length>=60)continue;var s=String(e.innerText||e.value||e.getAttribute('aria-label')||e.getAttribute('title')||'').replace(/\\s+/g,' ').trim();\nif(s&&s.length<=24&&(r=vis(e))&&top(e,r))out.account.push(s);continue;}\nif(t==='IMG'&&out.avatars<3){var k=(e.className&&typeof e.className==='string'?e.className:'')+' '+(e.getAttribute('alt')||'')+' '+(e.getAttribute('src')||'');\nif(/avatar|头像/i.test(k)&&(r=vis(e))&&top(e,r)&&!e.closest('article,li,[class*=comment],[class*=list],[class*=feed]'))out.avatars++;}}\nreturn JSON.stringify(out);}catch(x){return null;}})()";
    private static final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.wangzan101.mika.cap.web.LoginProbe$$ExternalSyntheticLambda2
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return LoginProbe.worker$lambda$13(runnable);
        }
    });
    public static final int $stable = 8;

    private LoginProbe() {
    }

    public final LoginState classify(LoginSignals s) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(s, "s");
        List<String> account = s.getAccount();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(account, 10));
        Iterator<T> it = account.iterator();
        while (it.hasNext()) {
            arrayList.add(norm((String) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        boolean z3 = arrayList2 instanceof Collection;
        boolean z4 = true;
        if (!z3 || !arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (isLogout((String) it2.next())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z3 && arrayList2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it3 = arrayList2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    String str = (String) it3.next();
                    List<String> list = ACCOUNT;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it4 = list.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                String str2 = (String) it4.next();
                                if (Intrinsics.areEqual(str, str2) || StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                                    z2 = true;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    z2 = false;
                }
            }
        }
        if (!z3 || !arrayList2.isEmpty()) {
            Iterator it5 = arrayList2.iterator();
            do {
                if (!it5.hasNext()) {
                    z4 = false;
                    break;
                }
            } while (!SIGN_IN.contains((String) it5.next()));
        } else {
            z4 = false;
            break;
        }
        if (loginUrl(s.getUrl())) {
            return LoginState.Unknown;
        }
        if (s.getPasswordVisible() && !z) {
            return LoginState.SignedOut;
        }
        if ((!z && !z2) || z4 || s.getPasswordVisible()) {
            return (!z4 || z || z2 || s.getAvatars() != 0) ? LoginState.Unknown : LoginState.SignedOut;
        }
        return LoginState.SignedIn;
    }

    private final boolean isLogout(String t) {
        List<String> list = NOT_LOGOUT;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) t, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        if (!LOGOUT_EXACT.contains(t)) {
            List<String> list2 = LOGOUT;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (String str : list2) {
                if (Intrinsics.areEqual(t, str) || (StringsKt.startsWith$default(t, str, false, 2, (Object) null) && t.length() <= str.length() + 4)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean loginUrl(String url) {
        Object objM9749constructorimpl;
        if (url == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()).getRawPath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            return false;
        }
        return LOGIN_PATH.containsMatchIn(str);
    }

    private final String norm(String t) {
        String lowerCase = StringsKt.trim((CharSequence) t).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new Regex("\\s+").replace(lowerCase, StringUtils.SPACE);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
    public final LoginSignals parse(String raw) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Integer intOrNull;
        String content;
        try {
            Result.Companion companion = Result.INSTANCE;
            LoginProbe loginProbe = this;
            Json.Companion companion2 = Json.INSTANCE;
            if (raw == null) {
                return null;
            }
            JsonElement toJsonElement = companion2.parseToJsonElement(raw);
            JsonPrimitive jsonPrimitive = toJsonElement instanceof JsonPrimitive ? (JsonPrimitive) toJsonElement : null;
            objM9749constructorimpl = Result.m9749constructorimpl(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion4 = Result.INSTANCE;
            LoginProbe loginProbe2 = this;
            JsonElement toJsonElement2 = Json.INSTANCE.parseToJsonElement(str);
            objM9749constructorimpl2 = Result.m9749constructorimpl(toJsonElement2 instanceof JsonObject ? (JsonObject) toJsonElement2 : null);
        } catch (Throwable th2) {
            Result.Companion companion5 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl2;
        if (jsonObject == null) {
            return null;
        }
        Object obj = jsonObject.get((Object) ImagesContract.URL);
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        Object obj2 = jsonObject.get((Object) "pw");
        JsonPrimitive jsonPrimitive3 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        int iIntValue = 0;
        boolean zAreEqual = jsonPrimitive3 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive3), (Object) true) : false;
        Object obj3 = jsonObject.get((Object) "account");
        Iterable<JsonElement> iterableEmptyList = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : iterableEmptyList) {
            JsonPrimitive jsonPrimitive4 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive4 == null) {
                content = null;
            } else {
                if (!jsonPrimitive4.getIsString()) {
                    jsonPrimitive4 = null;
                }
                if (jsonPrimitive4 != null) {
                    content = jsonPrimitive4.getContent();
                } else {
                    content = null;
                }
            }
            if (content != null) {
                arrayList.add(content);
            }
        }
        ArrayList arrayList2 = arrayList;
        Object obj4 = jsonObject.get((Object) "avatars");
        JsonPrimitive jsonPrimitive5 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        if (jsonPrimitive5 != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive5)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return new LoginSignals(contentOrNull, zAreEqual, arrayList2, iIntValue);
    }

    public final String getSCRIPT() {
        return SCRIPT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread worker$lambda$13(Runnable runnable) {
        Thread thread = new Thread(runnable, "mika-login-probe");
        thread.setDaemon(true);
        return thread;
    }

    public final void probe(WebTab tab, final Function2<? super String, ? super LoginState, Unit> onResult) {
        String url;
        final String strHost;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (tab.getDestroyed() || tab.getCrashed() || tab.getLoading() || (url = tab.getView().getUrl()) == null) {
            return;
        }
        if (!StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
            url = null;
        }
        if (url == null || (strHost = WebUrlPolicy.INSTANCE.host(url)) == null) {
            return;
        }
        tab.getView().evaluateJavascript(SCRIPT, new ValueCallback() { // from class: com.wangzan101.mika.cap.web.LoginProbe$$ExternalSyntheticLambda1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                LoginProbe.probe$lambda$18(strHost, onResult, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$18(final String str, final Function2 function2, final String str2) {
        worker.execute(new Runnable() { // from class: com.wangzan101.mika.cap.web.LoginProbe$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                LoginProbe.probe$lambda$18$lambda$17(str2, str, function2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$18$lambda$17(String str, String str2, Function2 function2) {
        LoginProbe loginProbe = INSTANCE;
        LoginSignals loginSignals = loginProbe.parse(str);
        if (loginSignals == null) {
            return;
        }
        String url = loginSignals.getUrl();
        if (Intrinsics.areEqual(url != null ? WebUrlPolicy.INSTANCE.host(url) : null, str2)) {
            LoginState loginStateClassify = loginProbe.classify(loginSignals);
            Log.i(TAG, "login probe " + str2 + ": " + loginStateClassify);
            function2.invoke(str2, loginStateClassify);
        }
    }
}
