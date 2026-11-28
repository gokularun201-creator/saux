package com.wangzan101.mika.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenState;
import java.io.IOException;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: WebBarrier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u001b\u001a\u0004\u0018\u00010\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001d\u001a\u00020\tH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\tJ\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebBarrier;", "", "<init>", "()V", "RISK_STATUS", "", "", "RISK_WORDS", "", "", "CAPTCHA_HOSTS", "CAPTCHA_PATHS", "Lkotlin/Pair;", "CAPTCHA_HOST_WORDS", "INTERSTITIAL_WORDS", "INTERSTITIAL_TITLES", "INTERSTITIAL_CUES", "INTERSTITIAL_MAX_CHARS", "INTERSTITIAL_MAX_TEXTS", "API_RISK_WORDS", "API_MESSAGE_KEYS", "API_MESSAGE_MAX", "UNSUPPORTED_WORDS", "classify", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "f", "Lcom/wangzan101/mika/core/cap/web/WebFacts;", "interstitial", "texts", "compact", "apiRisk", "body", "captchaFrame", "", ImagesContract.URL, "pageHost", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebBarrier {
    private static final Set<String> API_MESSAGE_KEYS;
    private static final int API_MESSAGE_MAX = 200;
    private static final List<String> API_RISK_WORDS;
    private static final List<String> INTERSTITIAL_CUES;
    private static final int INTERSTITIAL_MAX_CHARS = 800;
    private static final int INTERSTITIAL_MAX_TEXTS = 40;
    private static final List<String> INTERSTITIAL_TITLES;
    private static final List<String> INTERSTITIAL_WORDS;
    private static final List<String> UNSUPPORTED_WORDS;
    public static final WebBarrier INSTANCE = new WebBarrier();
    private static final Set<Integer> RISK_STATUS = SetsKt.setOf((Object[]) new Integer[]{403, 429, 503});
    private static final List<String> RISK_WORDS = CollectionsKt.listOf((Object[]) new String[]{"访问受限", "频繁", "异常", "blocked", "too many requests"});
    private static final List<String> CAPTCHA_HOSTS = CollectionsKt.listOf((Object[]) new String[]{"recaptcha.net", "hcaptcha.com", "challenges.cloudflare.com", "geetest.com", "arkoselabs.com", "funcaptcha.com"});
    private static final List<Pair<String, String>> CAPTCHA_PATHS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("google.com", "/recaptcha"), TuplesKt.to("gstatic.com", "/recaptcha")});
    private static final List<String> CAPTCHA_HOST_WORDS = CollectionsKt.listOf("captcha");

    private WebBarrier() {
    }

    static {
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"访问异常", "异常访问", "访问行为异常", "访问存在异常", "环境异常", "环境存在异常", "存在安全风险", "当前访问存在风险", "操作频繁", "操作过于频繁", "访问过于频繁", "请求过于频繁", "访问频繁", "unusualtraffic", "unusualactivity", "suspiciousactivity", "automatedqueries", "automatedrequests", "checkingyourbrowser", "accesstemporarilyrestricted", "requestwasblocked", "requesthasbeenblocked"});
        INTERSTITIAL_WORDS = listListOf;
        INTERSTITIAL_TITLES = CollectionsKt.listOf((Object[]) new String[]{"安全提示", "安全检查", "安全警告", "securitycheck", "securitynotice", "securityverification"});
        INTERSTITIAL_CUES = CollectionsKt.listOf((Object[]) new String[]{"异常", "验证", "频繁", "风险", "unusual", "verify", "suspicious", "robot", "automated"});
        API_RISK_WORDS = CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.listOf((Object[]) new String[]{"环境存在风险", "账号存在风险", "请求异常", "访问受限", "abnormal", "riskcontrol", "toomanyrequests", "ratelimit"}));
        API_MESSAGE_KEYS = SetsKt.setOf((Object[]) new String[]{"message", NotificationCompat.CATEGORY_MESSAGE, "errmsg", "errormsg", "error_msg", "errormessage", "error", "tip", "tips", "toast", HelperHandoff.KEY_REASON});
        UNSUPPORTED_WORDS = CollectionsKt.listOf((Object[]) new String[]{"请在浏览器中打开", "当前浏览器不支持", "不支持此浏览器", "请下载app继续", "browserisnotsupported", "browsernotsupported"});
    }

    public final ScreenCheck classify(WebFacts f) throws IOException {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(f, "f");
        ScreenCheck screenCheckClassify = ScreenDiagnosis.INSTANCE.classify(f.getBase());
        if (screenCheckClassify.getState() == ScreenState.NEEDS_HUMAN) {
            return screenCheckClassify;
        }
        String lowerCase = CollectionsKt.joinToString$default(f.getBase().getTexts(), StringUtils.LF, null, null, 0, null, null, 62, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        String currentApp = f.getBase().getCurrentApp();
        if (currentApp == null) {
            currentApp = f.getHost();
        }
        String str2 = currentApp;
        Object obj = null;
        if (CollectionsKt.contains(RISK_STATUS, f.getHttpStatus())) {
            Iterator<T> it = RISK_WORDS.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!StringsKt.contains$default((CharSequence) str, (CharSequence) next2, false, 2, (Object) null));
            String str3 = (String) next2;
            if (str3 != null) {
                return new ScreenCheck(ScreenState.NEEDS_HUMAN, str2, true, "access_blocked", "HTTP " + f.getHttpStatus() + " with text: " + str3);
            }
        }
        Iterator<T> it2 = f.getFrameUrls().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!INSTANCE.captchaFrame((String) next, f.getHost()));
        String str4 = (String) next;
        if (str4 != null) {
            return new ScreenCheck(ScreenState.NEEDS_HUMAN, str2, true, "captcha", "verification frame from " + WebUrlPolicy.INSTANCE.host(str4));
        }
        String strInterstitial = interstitial(f.getBase().getTexts(), string);
        if (strInterstitial != null) {
            return new ScreenCheck(ScreenState.NEEDS_HUMAN, str2, true, "access_blocked", "risk-control page: \"" + strInterstitial + "\"");
        }
        for (Object obj2 : UNSUPPORTED_WORDS) {
            if (StringsKt.contains$default((CharSequence) string, (CharSequence) obj2, false, 2, (Object) null)) {
                obj = obj2;
                break;
            }
        }
        String str5 = (String) obj;
        return str5 != null ? new ScreenCheck(ScreenState.NORMAL, str2, false, ScreenDiagnosis.UNSUPPORTED_BROWSER, "the site refuses this embedded browser (\"" + str5 + "\"): switch route to the app if it is installed, or end_not_done") : screenCheckClassify;
    }

    private final String interstitial(List<String> texts, String compact) {
        Object next;
        Object next2;
        Object next3;
        if (texts.size() > 40 || compact.length() > 800) {
            return null;
        }
        Iterator<T> it = INTERSTITIAL_WORDS.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.contains$default((CharSequence) compact, (CharSequence) next, false, 2, (Object) null));
        String str = (String) next;
        if (str != null) {
            return str;
        }
        Iterator<T> it2 = INTERSTITIAL_TITLES.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!StringsKt.contains$default((CharSequence) compact, (CharSequence) next2, false, 2, (Object) null));
        String str2 = (String) next2;
        if (str2 == null) {
            return null;
        }
        Iterator<T> it3 = INTERSTITIAL_CUES.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!StringsKt.contains$default((CharSequence) compact, (CharSequence) next3, false, 2, (Object) null));
        String str3 = (String) next3;
        if (str3 != null) {
            return str2 + " … " + str3;
        }
        return null;
    }

    public final String apiRisk(String body) throws IOException {
        String string;
        Object objM9749constructorimpl;
        String content;
        if (body != null && (string = StringsKt.trim((CharSequence) body).toString()) != null) {
            if (!StringsKt.startsWith$default(string, "{", false, 2, (Object) null)) {
                string = null;
            }
            if (string != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    WebBarrier webBarrier = this;
                    JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(string);
                    objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject == null) {
                    return null;
                }
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    String key = entry.getKey();
                    JsonElement value = entry.getValue();
                    Set<String> set = API_MESSAGE_KEYS;
                    String lowerCase = key.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (set.contains(lowerCase)) {
                        JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
                        if (jsonPrimitive == null) {
                            continue;
                        } else {
                            if (!jsonPrimitive.getIsString()) {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null) {
                                String lowerCase2 = content.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                String str = lowerCase2;
                                StringBuilder sb = new StringBuilder();
                                for (int i = 0; i < str.length(); i++) {
                                    char cCharAt = str.charAt(i);
                                    if (!CharsKt.isWhitespace(cCharAt)) {
                                        sb.append(cCharAt);
                                    }
                                }
                                String string2 = sb.toString();
                                if (string2.length() <= 200) {
                                    List<String> list = API_RISK_WORDS;
                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                        Iterator<T> it = list.iterator();
                                        while (it.hasNext()) {
                                            if (StringsKt.contains$default((CharSequence) string2, (CharSequence) it.next(), false, 2, (Object) null)) {
                                                return StringsKt.take(StringsKt.trim((CharSequence) content).toString(), 200);
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[LOOP:0: B:49:0x00d6->B:59:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private final boolean captchaFrame(String url, String pageHost) {
        Object objM9749constructorimpl;
        List<Pair<String, String>> list;
        Iterator<T> it;
        String str;
        List<String> list2;
        Iterator<T> it2;
        String strHost = WebUrlPolicy.INSTANCE.host(url);
        if (strHost == null) {
            return false;
        }
        if (pageHost != null) {
            String lowerCase = pageHost.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(strHost, StringsKt.removePrefix(lowerCase, (CharSequence) "www."))) {
                return false;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebBarrier webBarrier = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()).getRawPath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str2 = (String) objM9749constructorimpl;
        if (str2 == null) {
            str2 = "";
        }
        List<String> list3 = CAPTCHA_HOSTS;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            list = CAPTCHA_PATHS;
            if (!(list instanceof Collection)) {
                it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    str = (String) pair.component1();
                    String str3 = (String) pair.component2();
                    if (captchaFrame$under(strHost, str)) {
                    }
                }
                list2 = CAPTCHA_HOST_WORDS;
                if (!(list2 instanceof Collection)) {
                }
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) strHost, (CharSequence) it2.next(), false, 2, (Object) null)) {
                    }
                }
                return false;
            }
            it = list.iterator();
            while (it.hasNext()) {
                Pair pair2 = (Pair) it.next();
                str = (String) pair2.component1();
                String str4 = (String) pair2.component2();
                if (captchaFrame$under(strHost, str)) {
                }
            }
            list2 = CAPTCHA_HOST_WORDS;
            if (!(list2 instanceof Collection)) {
            }
            it2 = list2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains$default((CharSequence) strHost, (CharSequence) it2.next(), false, 2, (Object) null)) {
                }
            }
            return false;
        }
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (captchaFrame$under(strHost, (String) it3.next())) {
            }
        }
        list = CAPTCHA_PATHS;
        if (!(list instanceof Collection) && list.isEmpty()) {
            list2 = CAPTCHA_HOST_WORDS;
            if (!(list2 instanceof Collection)) {
            }
            it2 = list2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains$default((CharSequence) strHost, (CharSequence) it2.next(), false, 2, (Object) null)) {
                }
            }
            return false;
        }
        it = list.iterator();
        while (it.hasNext()) {
            Pair pair3 = (Pair) it.next();
            str = (String) pair3.component1();
            String str5 = (String) pair3.component2();
            if (captchaFrame$under(strHost, str) || !StringsKt.startsWith$default(str2, str5, false, 2, (Object) null)) {
            }
        }
        list2 = CAPTCHA_HOST_WORDS;
        if (!(list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        it2 = list2.iterator();
        while (it2.hasNext()) {
            if (StringsKt.contains$default((CharSequence) strHost, (CharSequence) it2.next(), false, 2, (Object) null)) {
            }
        }
        return false;
        return true;
    }

    private static final boolean captchaFrame$under(String str, String str2) {
        return Intrinsics.areEqual(str, str2) || StringsKt.endsWith$default(str, new StringBuilder(".").append(str2).toString(), false, 2, (Object) null);
    }
}
