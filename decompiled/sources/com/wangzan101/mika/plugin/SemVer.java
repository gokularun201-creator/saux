package com.wangzan101.mika.plugin;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PluginManifest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tJ&\u0010\u000e\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\f\u0010\u0011\u001a\u00020\u000b*\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/plugin/SemVer;", "", "<init>", "()V", "RE", "Lkotlin/text/Regex;", "isValid", "", "version", "", "compare", "", "a", "b", "parts", "Lkotlin/Pair;", "", "sign", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SemVer {
    public static final SemVer INSTANCE = new SemVer();
    private static final Regex RE = new Regex("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[A-Za-z-][0-9A-Za-z-]*)(?:\\.(?:0|[1-9]\\d*|\\d*[A-Za-z-][0-9A-Za-z-]*))*))?(?:\\+[0-9A-Za-z-]+(?:\\.[0-9A-Za-z-]+)*)?$");
    public static final int $stable = 8;

    private final int sign(int i) {
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    private SemVer() {
    }

    public final boolean isValid(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return RE.matches(version);
    }

    public final int compare(String a, String b) {
        int iCompareTo;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Pair<List<Integer>, String> pairParts = parts(a);
        if (pairParts == null) {
            return a.compareTo(b);
        }
        List<Integer> listComponent1 = pairParts.component1();
        String strComponent2 = pairParts.component2();
        Pair<List<Integer>, String> pairParts2 = parts(b);
        if (pairParts2 == null) {
            return a.compareTo(b);
        }
        List<Integer> listComponent2 = pairParts2.component1();
        String strComponent3 = pairParts2.component2();
        for (int i = 0; i < 3; i++) {
            int iCompare = Intrinsics.compare(listComponent1.get(i).intValue(), listComponent2.get(i).intValue());
            if (iCompare != 0) {
                return INSTANCE.sign(iCompare);
            }
        }
        if (strComponent2 == null && strComponent3 == null) {
            return 0;
        }
        if (strComponent2 == null) {
            return 1;
        }
        if (strComponent3 == null) {
            return -1;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strComponent2, new char[]{'.'}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) strComponent3, new char[]{'.'}, false, 0, 6, (Object) null);
        int iMin = Math.min(listSplit$default.size(), listSplit$default2.size());
        for (int i2 = 0; i2 < iMin; i2++) {
            String str = (String) listSplit$default.get(i2);
            String str2 = (String) listSplit$default2.get(i2);
            Integer intOrNull = StringsKt.toIntOrNull(str);
            Integer intOrNull2 = StringsKt.toIntOrNull(str2);
            if (intOrNull != null && intOrNull2 != null) {
                iCompareTo = Intrinsics.compare(intOrNull.intValue(), intOrNull2.intValue());
            } else if (intOrNull != null) {
                iCompareTo = -1;
            } else {
                iCompareTo = intOrNull2 != null ? 1 : str.compareTo(str2);
            }
            if (iCompareTo != 0) {
                return sign(iCompareTo);
            }
        }
        return sign(Intrinsics.compare(listSplit$default.size(), listSplit$default2.size()));
    }

    private final Pair<List<Integer>, String> parts(String version) {
        MatchResult matchResultMatchEntire = RE.matchEntire(version);
        if (matchResultMatchEntire == null) {
            return null;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Integer.parseInt(matchResultMatchEntire.getGroupValues().get(1))), Integer.valueOf(Integer.parseInt(matchResultMatchEntire.getGroupValues().get(2))), Integer.valueOf(Integer.parseInt(matchResultMatchEntire.getGroupValues().get(3)))});
        String str = matchResultMatchEntire.getGroupValues().get(4);
        return TuplesKt.to(listListOf, str.length() > 0 ? str : null);
    }
}
