package com.wangzan101.mika.core.cap.web;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: WebUrlPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J$\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u001a\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebUrlPolicy;", "", "<init>", "()V", "BROWSER_SCHEMES", "", "", "SCHEME_RE", "Lkotlin/text/Regex;", "STORE_PAGES", "", "Lkotlin/Pair;", "checkNavigable", ImagesContract.URL, "external", "Lcom/wangzan101/mika/core/cap/web/ExternalLink;", "host", "sameSite", "", "a", "b", "registrable", "sameOrigin", "origin", "Lkotlin/Triple;", "", "portOf", "authority", "(Ljava/lang/String;)Ljava/lang/Integer;", "validPackage", "raw", "scheme", "queryParam", "name", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebUrlPolicy {
    public static final WebUrlPolicy INSTANCE = new WebUrlPolicy();
    private static final Set<String> BROWSER_SCHEMES = SetsKt.setOf((Object[]) new String[]{ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, "file", "content", "javascript", McpCategory.DATA, "about", "blob"});
    private static final Regex SCHEME_RE = new Regex("^[A-Za-z][A-Za-z0-9+.-]*$");
    private static final List<Pair<String, String>> STORE_PAGES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("play.google.com", "/store/apps"), TuplesKt.to("market.android.com", "/details"), TuplesKt.to("apps.apple.com", "/"), TuplesKt.to("itunes.apple.com", "/")});

    private WebUrlPolicy() {
    }

    public final String checkNavigable(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String string = StringsKt.trim((CharSequence) url).toString();
        if (string.length() == 0) {
            return "the URL is empty";
        }
        String strScheme = scheme(string);
        if (strScheme == null) {
            return "the URL must start with http:// or https://";
        }
        if (external(string) != null) {
            return "this is a link that opens an app, so it is not opened in the browser; when the task needs that app, open it on the phone";
        }
        if (!Intrinsics.areEqual(strScheme, ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(strScheme, ProxyConfig.MATCH_HTTPS)) {
            return "only http/https URLs can be opened, not " + strScheme + ":";
        }
        if (host(string) == null) {
            return "the URL has no domain";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0132  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v7 java.lang.Object, still in use, count: 2, list:
          (r2v7 java.lang.Object) from 0x0115: PHI (r2 I:??) = (r2v4 java.lang.Object), (r2v7 java.lang.Object) binds: [B:59:0x0114, B:79:0x0115] A[DONT_GENERATE, DONT_INLINE]
          (r2v7 java.lang.Object) from 0x010b: CHECK_CAST (java.lang.String) (r2v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final com.wangzan101.mika.core.cap.web.ExternalLink external(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.WebUrlPolicy.external(java.lang.String):com.wangzan101.mika.core.cap.web.ExternalLink");
    }

    public final String host(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return UrlHost.INSTANCE.of(url);
    }

    public final boolean sameSite(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return UrlHost.INSTANCE.sameSite(a, b);
    }

    public final String registrable(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return UrlHost.INSTANCE.registrable(host);
    }

    public final boolean sameOrigin(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Triple<String, String, Integer> tripleOrigin = origin(a);
        if (tripleOrigin == null) {
            return false;
        }
        return Intrinsics.areEqual(tripleOrigin, origin(b));
    }

    private final Triple<String, String, Integer> origin(String url) {
        Object objM9749constructorimpl;
        String scheme;
        String strRaw$core;
        int iIntValue;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebUrlPolicy webUrlPolicy = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        URI uri = (URI) objM9749constructorimpl;
        if (uri != null && (scheme = uri.getScheme()) != null) {
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || (strRaw$core = UrlHost.INSTANCE.raw$core(url)) == null) {
                return null;
            }
            Integer numValueOf = Integer.valueOf(uri.getPort());
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer numPortOf = portOf(uri.getRawAuthority());
                if (numPortOf != null) {
                    iIntValue = numPortOf.intValue();
                } else if (Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTP)) {
                    iIntValue = 80;
                } else {
                    iIntValue = Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTPS) ? 443 : -1;
                }
            }
            return new Triple<>(lowerCase, strRaw$core, Integer.valueOf(iIntValue));
        }
        return null;
    }

    private final Integer portOf(String authority) {
        String strSubstringAfterLast$default;
        String strSubstringAfterLast$default2;
        String strSubstringAfter;
        if (authority == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(authority, '@', (String) null, 2, (Object) null)) == null || (strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strSubstringAfterLast$default, AbstractJsonLexerKt.END_LIST, (String) null, 2, (Object) null)) == null || (strSubstringAfter = StringsKt.substringAfter(strSubstringAfterLast$default2, AbstractJsonLexerKt.COLON, "")) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(strSubstringAfter);
    }

    private final String validPackage(String raw) {
        Object objM9749constructorimpl;
        String string;
        if (raw == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(URLDecoder.decode(raw, "UTF-8"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || !ToolsKt.getPACKAGE_NAME_RE().matches(string)) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        if (java.lang.Character.isDigit(kotlin.text.StringsKt.first(r9)) != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String scheme(java.lang.String r9) {
        /*
            r8 = this;
            r0 = r9
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r4 = 6
            r5 = 0
            r1 = 58
            r2 = 0
            r3 = 0
            int r8 = kotlin.text.StringsKt.indexOf$default(r0, r1, r2, r3, r4, r5)
            r0 = 0
            if (r8 > 0) goto L11
            return r0
        L11:
            r1 = 0
            java.lang.String r2 = r9.substring(r1, r8)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            kotlin.text.Regex r4 = com.wangzan101.mika.core.cap.web.WebUrlPolicy.SCHEME_RE
            r5 = r2
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r4 = r4.matches(r5)
            if (r4 == 0) goto L99
            r4 = r1
        L27:
            int r6 = r5.length()
            if (r4 >= r6) goto L38
            char r6 = r5.charAt(r4)
            r7 = 128(0x80, float:1.8E-43)
            if (r6 >= r7) goto L99
            int r4 = r4 + 1
            goto L27
        L38:
            int r8 = r8 + 1
            java.lang.String r8 = r9.substring(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r3)
            r9 = 46
            r4 = 2
            boolean r9 = kotlin.text.StringsKt.contains$default(r5, r9, r1, r4, r0)
            if (r9 != 0) goto L99
            r9 = r8
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            int r4 = r9.length()
            if (r4 <= 0) goto L8d
            int r4 = r8.length()
            r5 = r1
        L58:
            if (r5 >= r4) goto L6c
            char r6 = r8.charAt(r5)
            r7 = 47
            if (r6 == r7) goto L65
            int r5 = r5 + 1
            goto L58
        L65:
            java.lang.String r8 = r8.substring(r1, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r3)
        L6c:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
        L6e:
            int r3 = r8.length()
            if (r1 >= r3) goto L82
            char r3 = r8.charAt(r1)
            boolean r3 = java.lang.Character.isDigit(r3)
            if (r3 != 0) goto L7f
            goto L8d
        L7f:
            int r1 = r1 + 1
            goto L6e
        L82:
            char r8 = kotlin.text.StringsKt.first(r9)
            boolean r8 = java.lang.Character.isDigit(r8)
            if (r8 == 0) goto L8d
            goto L99
        L8d:
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r8 = r2.toLowerCase(r8)
            java.lang.String r9 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            return r8
        L99:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.WebUrlPolicy.scheme(java.lang.String):java.lang.String");
    }

    private final String queryParam(String url, String name) {
        Object next;
        String strRemovePrefix;
        Iterator it = StringsKt.split$default((CharSequence) StringsKt.substringAfter(StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null), '?', ""), new char[]{Typography.amp}, false, 0, 6, (Object) null).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.startsWith$default((String) next, name + "=", false, 2, (Object) null));
        String str = (String) next;
        if (str == null || (strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) (name + "="))) == null || StringsKt.isBlank(strRemovePrefix)) {
            return null;
        }
        return strRemovePrefix;
    }
}
