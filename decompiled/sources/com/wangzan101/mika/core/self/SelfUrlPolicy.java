package com.wangzan101.mika.core.self;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SelfUrlPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/self/SelfUrlPolicy;", "", "<init>", "()V", "MAX_URL", "", "SCHEME", "Lkotlin/text/Regex;", "check", "", ImagesContract.URL, "host", "hostOf", "input", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfUrlPolicy {
    public static final int MAX_URL = 2048;
    public static final SelfUrlPolicy INSTANCE = new SelfUrlPolicy();
    private static final Regex SCHEME = new Regex("^([A-Za-z][A-Za-z0-9+.-]*):");

    private SelfUrlPolicy() {
    }

    public final String check(String url) {
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        String string = StringsKt.trim((CharSequence) url).toString();
        if (string.length() > 2048) {
            return "the URL is longer than 2048 characters";
        }
        String str2 = string;
        if (str2.length() == 0) {
            return "the URL is empty";
        }
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (CharsKt.isWhitespace(cCharAt) || Character.isISOControl(cCharAt)) {
                return "the URL must not contain spaces or control characters";
            }
        }
        MatchResult matchResultFind$default = Regex.find$default(SCHEME, str2, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
            return "the URL must start with http:// or https://";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return "the URL must start with http:// or https://";
        }
        if (!Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTPS)) {
            return "only http/https URLs can be opened, not " + lowerCase + ":";
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter(string, "://", ""), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null);
        if (strSubstringBefore$default.length() == 0) {
            return "the URL has no domain";
        }
        if (StringsKt.contains$default((CharSequence) strSubstringBefore$default, '@', false, 2, (Object) null)) {
            return "URLs with a username or password are not allowed";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0045  */
    public final String host(String url) {
        Object objM9749constructorimpl;
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            SelfUrlPolicy selfUrlPolicy = this;
            String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter(StringsKt.trim((CharSequence) url).toString(), "://", ""), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null);
            if (strSubstringBefore$default.length() == 0 || StringsKt.contains$default((CharSequence) strSubstringBefore$default, '@', false, 2, (Object) null)) {
                strRemovePrefix = null;
            } else {
                String lowerCase = StringsKt.trimEnd(StringsKt.trim((CharSequence) (StringsKt.startsWith$default(strSubstringBefore$default, "[", false, 2, (Object) null) ? StringsKt.substringBefore$default(strSubstringBefore$default, AbstractJsonLexerKt.END_LIST, (String) null, 2, (Object) null) + "]" : StringsKt.substringBefore$default(strSubstringBefore$default, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null))).toString(), '.').toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
                if (strRemovePrefix.length() <= 0) {
                    strRemovePrefix = null;
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(strRemovePrefix);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final String hostOf(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String string = StringsKt.trim((CharSequence) input).toString();
        if (!StringsKt.contains$default((CharSequence) string, (CharSequence) "://", false, 2, (Object) null)) {
            string = "https://" + string;
        }
        return host(string);
    }
}
