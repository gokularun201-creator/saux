package com.wangzan101.mika.browser;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AddressInput.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ \u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015J \u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\fH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/browser/AddressInput;", "", "<init>", "()V", "SCHEME", "Lkotlin/text/Regex;", "LABEL", "TLD", "IPV4", "IPV6", "PORT", "resolve", "", "input", "engine", "Lcom/wangzan101/mika/browser/SearchEngineSpec;", "search", SearchIntents.EXTRA_QUERY, "searchQuery", ImagesContract.URL, "engines", "", "authority", "Lkotlin/Pair;", "s", "domain", "", "host", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddressInput {
    public static final AddressInput INSTANCE = new AddressInput();
    private static final Regex SCHEME = new Regex("^[A-Za-z][A-Za-z0-9+.-]*://");
    private static final Regex LABEL = new Regex("^[A-Za-z0-9]([A-Za-z0-9-]{0,61}[A-Za-z0-9])?$");
    private static final Regex TLD = new Regex("^([A-Za-z]{2,63}|xn--[A-Za-z0-9-]{1,59})$");
    private static final Regex IPV4 = new Regex("^(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}$");
    private static final Regex IPV6 = new Regex("^\\[[0-9A-Fa-f:.]+]$");
    private static final Regex PORT = new Regex("^\\d{1,5}$");
    public static final int $stable = 8;

    private AddressInput() {
    }

    public static /* synthetic */ String resolve$default(AddressInput addressInput, String str, SearchEngineSpec searchEngineSpec, int i, Object obj) {
        if ((i & 2) != 0) {
            searchEngineSpec = SearchEngine.Bing;
        }
        return addressInput.resolve(str, searchEngineSpec);
    }

    public final String resolve(String input, SearchEngineSpec engine) {
        int i;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(engine, "engine");
        String string = StringsKt.trim((CharSequence) input).toString();
        String str = string;
        if (str.length() == 0) {
            return null;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (CharsKt.isWhitespace(str.charAt(i2))) {
                return search(string, engine);
            }
        }
        if (SCHEME.containsMatchIn(str)) {
            return string;
        }
        Pair<String, String> pairAuthority = authority(string);
        if (pairAuthority == null) {
            return search(string, engine);
        }
        String strComponent1 = pairAuthority.component1();
        String strComponent2 = pairAuthority.component2();
        if (strComponent2 != null && (!PORT.matches(strComponent2) || 1 > (i = Integer.parseInt(strComponent2)) || i >= 65536)) {
            return search(string, engine);
        }
        if (!StringsKt.equals(strComponent1, "localhost", true)) {
            String str2 = strComponent1;
            if (!IPV4.matches(str2) && !IPV6.matches(str2)) {
                return domain(strComponent1) ? "https://" + string : search(string, engine);
            }
        }
        return "http://" + string;
    }

    public static /* synthetic */ String search$default(AddressInput addressInput, String str, SearchEngineSpec searchEngineSpec, int i, Object obj) {
        if ((i & 2) != 0) {
            searchEngineSpec = SearchEngine.Bing;
        }
        return addressInput.search(str, searchEngineSpec);
    }

    public final String search(String query, SearchEngineSpec engine) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(engine, "engine");
        return engine.searchUrl(query);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String searchQuery$default(AddressInput addressInput, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = SearchEngine.getEntries();
        }
        return addressInput.searchQuery(str, list);
    }

    public final String searchQuery(String url, List<? extends SearchEngineSpec> engines) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(engines, "engines");
        Pair<SearchEngineSpec, String> pairMatch = SearchEngineSpec.INSTANCE.match(url, engines);
        if (pairMatch != null) {
            return pairMatch.getSecond();
        }
        return null;
    }

    private final Pair<String, String> authority(String s) {
        String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(s, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null);
        String str = strSubstringBefore$default;
        if (str.length() == 0 || StringsKt.contains$default((CharSequence) str, '@', false, 2, (Object) null)) {
            return null;
        }
        if (StringsKt.startsWith$default(strSubstringBefore$default, "[", false, 2, (Object) null)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, AbstractJsonLexerKt.END_LIST, 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                return null;
            }
            int i = iIndexOf$default + 1;
            String strSubstring = strSubstringBefore$default.substring(i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring.length() > 0 && !StringsKt.startsWith$default(strSubstring, ":", false, 2, (Object) null)) {
                return null;
            }
            String strSubstring2 = strSubstringBefore$default.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strRemovePrefix = StringsKt.removePrefix(strSubstring, (CharSequence) ":");
            return TuplesKt.to(strSubstring2, strRemovePrefix.length() != 0 ? strRemovePrefix : null);
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        if (size == 1) {
            return TuplesKt.to(listSplit$default.get(0), null);
        }
        if (size != 2) {
            return null;
        }
        return TuplesKt.to(listSplit$default.get(0), listSplit$default.get(1));
    }

    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    private final boolean domain(String host) {
        List listSplit$default = StringsKt.split$default((CharSequence) host, new char[]{'.'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return false;
        }
        List list = listSplit$default;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!LABEL.matches((String) it.next())) {
                }
            }
            if (TLD.matches((CharSequence) CollectionsKt.last(listSplit$default))) {
                return true;
            }
        } else if (TLD.matches((CharSequence) CollectionsKt.last(listSplit$default))) {
            return true;
        }
        return false;
    }
}
