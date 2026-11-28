package com.wangzan101.mika.browser;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SiteLooks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fJ\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005*\u00020\fH\u0002¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/browser/SiteNames;", "", "<init>", "()V", "RANK_DECLARED", "", "RANK_HOME_TITLE", "MAX_LEN", "SEPARATORS", "Lkotlin/text/Regex;", "pick", "Lkotlin/Pair;", "", "declared", TerminalActivity.EXTRA_TITLE, "homePage", "", "SCRIPT", "getSCRIPT", "()Ljava/lang/String;", "parse", "raw", "isHomePage", ImagesContract.URL, "fallback", "host", "initial", "name", "codePointAt0", "(Ljava/lang/String;)Ljava/lang/Integer;", "clean", "s", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteNames {
    public static final int MAX_LEN = 12;
    public static final int RANK_DECLARED = 3;
    public static final int RANK_HOME_TITLE = 2;
    public static final SiteNames INSTANCE = new SiteNames();
    private static final Regex SEPARATORS = new Regex("\\s+[-–—:：]\\s+|\\s*[|｜_·•]\\s*");
    private static final String SCRIPT = "(function(){try{function m(s){var e=document.querySelector(s);return e&&e.content?String(e.content):'';}\nreturn JSON.stringify({site:m('meta[property=\"og:site_name\"]')||m('meta[name=\"application-name\"]')||m('meta[name=\"apple-mobile-web-app-title\"]'),title:String(document.title||'')});}catch(x){return null;}})()";
    public static final int $stable = 8;

    private SiteNames() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public final Pair<String, Integer> pick(String declared, String title, boolean homePage) {
        String strClean;
        String strClean2 = clean(declared);
        if (strClean2 != null) {
            return TuplesKt.to(strClean2, 3);
        }
        if (homePage && title != null) {
            List<String> listSplit = SEPARATORS.split(title, 0);
            if (listSplit != null) {
                Iterator<T> it = listSplit.iterator();
                while (it.hasNext()) {
                    strClean = clean((String) it.next());
                    if (strClean != null) {
                        if (strClean != null) {
                            return TuplesKt.to(strClean, 2);
                        }
                    }
                }
                strClean = null;
                if (strClean != null) {
                    return TuplesKt.to(strClean, 2);
                }
            }
        }
        return null;
    }

    public final String getSCRIPT() {
        return SCRIPT;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    public final Pair<String, String> parse(String raw) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        String content;
        try {
            Result.Companion companion = Result.INSTANCE;
            SiteNames siteNames = this;
            Json.Companion companion2 = Json.INSTANCE;
            if (raw == null) {
                return null;
            }
            JsonElement toJsonElement = companion2.parseToJsonElement(raw);
            JsonPrimitive jsonPrimitive = toJsonElement instanceof JsonPrimitive ? (JsonPrimitive) toJsonElement : null;
            if (jsonPrimitive == null) {
                content = null;
            } else {
                if (!jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    content = jsonPrimitive.getContent();
                } else {
                    content = null;
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(content);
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
            SiteNames siteNames2 = this;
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
        return TuplesKt.to(parse$str(jsonObject, KnowledgeIndex.SITE), parse$str(jsonObject, TerminalActivity.EXTRA_TITLE));
    }

    private static final String parse$str(JsonObject jsonObject, String str) {
        String content;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || StringsKt.isBlank(content)) {
            return null;
        }
        return content;
    }

    public final boolean isHomePage(String url) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            SiteNames siteNames = this;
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
            str = "";
        }
        return str.length() == 0 || Intrinsics.areEqual(str, "/");
    }

    public final String fallback(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String lowerCase = StringsKt.trim((CharSequence) host).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
        String str = strRemovePrefix;
        if (StringsKt.contains$default((CharSequence) str, '.', false, 2, (Object) null) && !StringsKt.startsWith$default(strRemovePrefix, "[", false, 2, (Object) null)) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                    String strRegistrable = WebUrlPolicy.INSTANCE.registrable(strRemovePrefix);
                    return strRegistrable != null ? StringsKt.substringBefore$default(strRegistrable, '.', (String) null, 2, (Object) null) : StringsKt.substringBeforeLast$default(strRemovePrefix, '.', (String) null, 2, (Object) null);
                }
            }
        }
        return strRemovePrefix;
    }

    public final String initial(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer numCodePointAt0 = codePointAt0(StringsKt.trim((CharSequence) name).toString());
        if (numCodePointAt0 == null) {
            return "?";
        }
        char[] chars = Character.toChars(numCodePointAt0.intValue());
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
        String upperCase = new String(chars).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    private final Integer codePointAt0(String str) {
        if (str.length() == 0) {
            return null;
        }
        return Integer.valueOf(str.codePointAt(0));
    }

    private final String clean(String s) {
        String string;
        if (s != null) {
            String strReplace = new Regex("\\s+").replace(s, StringUtils.SPACE);
            if (strReplace != null && (string = StringsKt.trim((CharSequence) strReplace).toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    return string.length() > 12 ? StringsKt.trimEnd((CharSequence) StringsKt.take(string, 12)).toString() : string;
                }
            }
        }
        return null;
    }
}
