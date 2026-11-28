package com.wangzan101.mika.core.net;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: LocalHosts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0002R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/net/LocalHosts;", "", "<init>", "()V", "isLocal", "", "host", "", "privateIpv4", "a", "", "b", "isPrivateOrMesh", "bypassesProxy", "unencryptedRemote", ImagesContract.URL, "PROXY_SUFFIXES", "", "BYPASS_RULES", "getBYPASS_RULES", "()Ljava/util/List;", "NO_PROXY", "normalize", "ipv4", "Lkotlin/Pair;", "h", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalHosts {
    public static final String NO_PROXY = "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal";
    public static final LocalHosts INSTANCE = new LocalHosts();
    private static final List<String> PROXY_SUFFIXES = CollectionsKt.listOf((Object[]) new String[]{".lan", ".home.arpa", ".internal"});
    private static final List<String> BYPASS_RULES = CollectionsKt.listOf((Object[]) new String[]{"localhost", "*.localhost", "*.local", "*.lan", "*.home.arpa", "*.internal", "127.0.0.0/8", "10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "169.254.0.0/16", "100.64.0.0/10", "fc00::/7", "fe80::/10"});

    private final boolean privateIpv4(int a, int b) {
        return a == 127 || a == 10 || (a == 172 && 16 <= b && b < 32) || ((a == 192 && b == 168) || (a == 169 && b == 254));
    }

    private LocalHosts() {
    }

    public final boolean isLocal(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String strNormalize = normalize(host);
        String str = strNormalize;
        if (str.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(strNormalize, "localhost") || StringsKt.endsWith$default(strNormalize, ".localhost", false, 2, (Object) null) || StringsKt.endsWith$default(strNormalize, ".local", false, 2, (Object) null)) {
            return true;
        }
        Pair<Integer, Integer> pairIpv4 = ipv4(strNormalize);
        if (pairIpv4 != null) {
            return INSTANCE.privateIpv4(pairIpv4.component1().intValue(), pairIpv4.component2().intValue());
        }
        if (!StringsKt.contains$default((CharSequence) str, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            return false;
        }
        if (Intrinsics.areEqual(strNormalize, "::1") || Intrinsics.areEqual(strNormalize, "0:0:0:0:0:0:0:1")) {
            return true;
        }
        if (StringsKt.startsWith$default(strNormalize, "::ffff:", false, 2, (Object) null)) {
            Pair<Integer, Integer> pairIpv5 = ipv4(StringsKt.removePrefix(strNormalize, (CharSequence) "::ffff:"));
            if (pairIpv5 == null) {
                return false;
            }
            return privateIpv4(pairIpv5.component1().intValue(), pairIpv5.component2().intValue());
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringBefore$default(strNormalize, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null), 16);
        if (intOrNull == null) {
            return false;
        }
        int iIntValue = intOrNull.intValue();
        return (65024 & iIntValue) == 64512 || (iIntValue & 65472) == 65152;
    }

    public final boolean isPrivateOrMesh(String host) {
        Pair<Integer, Integer> pairIpv4;
        Intrinsics.checkNotNullParameter(host, "host");
        if (isLocal(host)) {
            return true;
        }
        String strNormalize = normalize(host);
        if (strNormalize.length() == 0) {
            return false;
        }
        Pair<Integer, Integer> pairIpv5 = ipv4(strNormalize);
        if (pairIpv5 == null) {
            if (!StringsKt.startsWith$default(strNormalize, "::ffff:", false, 2, (Object) null) || (pairIpv4 = ipv4(StringsKt.removePrefix(strNormalize, (CharSequence) "::ffff:"))) == null) {
                return false;
            }
            int iIntValue = pairIpv4.component1().intValue();
            int iIntValue2 = pairIpv4.component2().intValue();
            return iIntValue == 100 && 64 <= iIntValue2 && iIntValue2 < 128;
        }
        int iIntValue3 = pairIpv5.component1().intValue();
        int iIntValue4 = pairIpv5.component2().intValue();
        return iIntValue3 == 100 && 64 <= iIntValue4 && iIntValue4 < 128;
    }

    public final boolean bypassesProxy(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (isLocal(host)) {
            return true;
        }
        String strNormalize = normalize(host);
        String str = strNormalize;
        if (str.length() == 0) {
            return false;
        }
        List<String> list = PROXY_SUFFIXES;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.endsWith$default(strNormalize, (String) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        Pair<Integer, Integer> pairIpv4 = ipv4(strNormalize);
        if (pairIpv4 == null) {
            if (StringsKt.contains$default((CharSequence) str, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                return false;
            }
            return !StringsKt.contains$default((CharSequence) str, '.', false, 2, (Object) null);
        }
        int iIntValue = pairIpv4.component1().intValue();
        int iIntValue2 = pairIpv4.component2().intValue();
        return iIntValue == 100 && 64 <= iIntValue2 && iIntValue2 < 128;
    }

    public final boolean unencryptedRemote(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) url).toString());
        return (httpUrl == null || httpUrl.getIsHttps() || isLocal(httpUrl.host())) ? false : true;
    }

    public final List<String> getBYPASS_RULES() {
        return BYPASS_RULES;
    }

    private final String normalize(String host) {
        String lowerCase = StringsKt.trimEnd(StringsKt.trimEnd(StringsKt.trimStart(StringsKt.trim((CharSequence) host).toString(), AbstractJsonLexerKt.BEGIN_LIST), AbstractJsonLexerKt.END_LIST), '.').toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final Pair<Integer, Integer> ipv4(String h) {
        List listSplit$default = StringsKt.split$default((CharSequence) h, new char[]{'.'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 4) {
            return null;
        }
        List<String> list = listSplit$default;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            Integer intOrNull = StringsKt.toIntOrNull(str);
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                String str2 = str;
                if (str2.length() <= 0) {
                    intOrNull = null;
                    break;
                }
                int i = 0;
                while (true) {
                    if (i >= str2.length()) {
                        if (iIntValue >= 0 && iIntValue < 256) {
                            break;
                        }
                        break;
                    }
                    if (Character.isDigit(str2.charAt(i))) {
                        i++;
                    }
                    intOrNull = null;
                    break;
                }
                if (intOrNull != null) {
                    arrayList.add(Integer.valueOf(intOrNull.intValue()));
                }
            }
            return null;
        }
        ArrayList arrayList2 = arrayList;
        return TuplesKt.to(arrayList2.get(0), arrayList2.get(1));
    }
}
