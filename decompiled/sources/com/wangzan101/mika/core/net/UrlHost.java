package com.wangzan101.mika.core.net;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: UrlHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/net/UrlHost;", "", "<init>", "()V", "TWO_PART_SUFFIXES", "", "", "PRIVATE_SUFFIXES", "GENERIC_SECOND_LEVEL", "of", ImagesContract.URL, "sameSite", "", "a", "b", "raw", "raw$core", "hostOfAuthority", "authority", "registrable", "host", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlHost {
    public static final UrlHost INSTANCE = new UrlHost();
    private static final Set<String> TWO_PART_SUFFIXES = SetsKt.setOf((Object[]) new String[]{"com.cn", "net.cn", "org.cn", "gov.cn", "edu.cn", "ac.cn", "com.hk", "com.tw", "com.mo", "com.sg", "com.au", "com.br", "co.uk", "org.uk", "ac.uk", "co.jp", "ne.jp", "or.jp", "co.kr", "co.in", "co.nz"});
    private static final Set<String> PRIVATE_SUFFIXES = SetsKt.setOf((Object[]) new String[]{"github.io", "vercel.app", "pages.dev", "netlify.app", "blogspot.com", "herokuapp.com", "amazonaws.com", "workers.dev", "web.app", "appspot.com", "firebaseapp.com"});
    private static final Set<String> GENERIC_SECOND_LEVEL = SetsKt.setOf((Object[]) new String[]{"co", "com", "net", "org", "gov", "edu", "ac", "or", "ne", "go"});

    private UrlHost() {
    }

    public final String of(String url) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(url, "url");
        String strRaw$core = raw$core(url);
        if (strRaw$core == null || (strRemovePrefix = StringsKt.removePrefix(strRaw$core, (CharSequence) "www.")) == null) {
            return null;
        }
        String str = strRemovePrefix;
        return str.length() != 0 ? str : null;
    }

    public final boolean sameSite(String a, String b) {
        String strOf;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        String strOf2 = of(a);
        if (strOf2 == null || (strOf = of(b)) == null) {
            return false;
        }
        if (Intrinsics.areEqual(strOf2, strOf)) {
            return true;
        }
        String strRegistrable = registrable(strOf2);
        if (strRegistrable == null) {
            return false;
        }
        return Intrinsics.areEqual(strRegistrable, registrable(strOf));
    }

    public final String raw$core(String url) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            UrlHost urlHost = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        URI uri = (URI) objM9749constructorimpl;
        if (uri == null) {
            return null;
        }
        String host = uri.getHost();
        if (host == null) {
            String rawAuthority = uri.getRawAuthority();
            host = rawAuthority != null ? hostOfAuthority(rawAuthority) : null;
            if (host == null) {
                return null;
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            UrlHost urlHost2 = this;
            objM9749constructorimpl2 = Result.m9749constructorimpl(IDN.toASCII(StringsKt.trimEnd(host, '.')));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        String str = (String) objM9749constructorimpl2;
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return null;
        }
        String str2 = lowerCase;
        return str2.length() != 0 ? str2 : null;
    }

    private final String hostOfAuthority(String authority) throws UnsupportedEncodingException {
        String strDecode = URLDecoder.decode(StringsKt.substringAfterLast$default(authority, '@', (String) null, 2, (Object) null), "UTF-8");
        Intrinsics.checkNotNull(strDecode);
        if (StringsKt.startsWith$default(strDecode, "[", false, 2, (Object) null)) {
            return StringsKt.substringBefore$default(strDecode, AbstractJsonLexerKt.END_LIST, (String) null, 2, (Object) null) + "]";
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(strDecode, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null);
        return strSubstringBefore$default.length() != 0 ? strSubstringBefore$default : null;
    }

    public final String registrable(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        int i = 2;
        if (!StringsKt.startsWith$default(host, "[", false, 2, (Object) null)) {
            String str = host;
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                    List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 2) {
                        List list = listSplit$default;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (((String) it.next()).length() == 0) {
                                }
                            }
                        }
                        if (!PRIVATE_SUFFIXES.contains(registrable$tail(listSplit$default, 2)) && !TWO_PART_SUFFIXES.contains(registrable$tail(listSplit$default, 2)) && (((String) CollectionsKt.last(listSplit$default)).length() != 2 || listSplit$default.size() < 2 || (((String) listSplit$default.get(listSplit$default.size() - 2)).length() > 3 && !GENERIC_SECOND_LEVEL.contains(listSplit$default.get(listSplit$default.size() - 2))))) {
                            i = 1;
                        }
                        if (listSplit$default.size() <= i) {
                            return null;
                        }
                        return registrable$tail(listSplit$default, i + 1);
                    }
                    return null;
                }
            }
        }
        return null;
    }

    private static final String registrable$tail(List<String> list, int i) {
        return CollectionsKt.joinToString$default(CollectionsKt.takeLast(list, i), ".", null, null, 0, null, null, 62, null);
    }
}
