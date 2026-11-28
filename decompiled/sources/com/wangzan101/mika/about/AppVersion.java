package com.wangzan101.mika.about;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: AppVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J$\u0010\u000f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/about/AppVersion;", "", "<init>", "()V", "normalize", "", "v", "compare", "", "a", "b", "isNewer", "", "candidate", "current", "split", "Lkotlin/Pair;", "", "comparePre", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppVersion {
    public static final int $stable = 0;
    public static final AppVersion INSTANCE = new AppVersion();

    private AppVersion() {
    }

    public final String normalize(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) v).toString(), (CharSequence) "v"), (CharSequence) ExifInterface.GPS_MEASUREMENT_INTERRUPTED)).toString();
    }

    public final int compare(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Pair<List<Integer>, String> pairSplit = split(a);
        List<Integer> listComponent1 = pairSplit.component1();
        String strComponent2 = pairSplit.component2();
        Pair<List<Integer>, String> pairSplit2 = split(b);
        List<Integer> listComponent2 = pairSplit2.component1();
        String strComponent3 = pairSplit2.component2();
        int iMax = Math.max(listComponent1.size(), listComponent2.size());
        int i = 0;
        while (i < iMax) {
            int iCompare = Intrinsics.compare(((i < 0 || i >= listComponent1.size()) ? 0 : listComponent1.get(i)).intValue(), ((i < 0 || i >= listComponent2.size()) ? 0 : listComponent2.get(i)).intValue());
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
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
        return comparePre(strComponent2, strComponent3);
    }

    public final boolean isNewer(String candidate, String current) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(current, "current");
        return compare(candidate, current) > 0;
    }

    private final Pair<List<Integer>, String> split(String v) {
        String str = null;
        String strSubstringBefore$default = StringsKt.substringBefore$default(normalize(v), '+', (String) null, 2, (Object) null);
        String strSubstringBefore$default2 = StringsKt.substringBefore$default(strSubstringBefore$default, Soundex.SILENT_MARKER, (String) null, 2, (Object) null);
        if (StringsKt.contains$default((CharSequence) strSubstringBefore$default, Soundex.SILENT_MARKER, false, 2, (Object) null)) {
            String strSubstringAfter$default = StringsKt.substringAfter$default(strSubstringBefore$default, Soundex.SILENT_MARKER, (String) null, 2, (Object) null);
            if (strSubstringAfter$default.length() > 0) {
                str = strSubstringAfter$default;
            }
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) strSubstringBefore$default2, new char[]{'.'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        for (String strSubstring : listSplit$default) {
            int length = strSubstring.length();
            for (int i = 0; i < length; i++) {
                if (!Character.isDigit(strSubstring.charAt(i))) {
                    strSubstring = strSubstring.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    break;
                }
            }
            Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
            arrayList.add(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
        }
        return TuplesKt.to(arrayList, str);
    }

    private final int comparePre(String a, String b) {
        int iCompareTo;
        String str = a;
        List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) b, new char[]{'.'}, false, 0, 6, (Object) null);
        int iMin = Math.min(listSplit$default.size(), listSplit$default2.size());
        for (int i = 0; i < iMin; i++) {
            Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(i));
            Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default2.get(i));
            if (intOrNull != null && intOrNull2 != null) {
                iCompareTo = Intrinsics.compare(intOrNull.intValue(), intOrNull2.intValue());
            } else if (intOrNull != null) {
                iCompareTo = -1;
            } else {
                iCompareTo = intOrNull2 != null ? 1 : ((String) listSplit$default.get(i)).compareTo((String) listSplit$default2.get(i));
            }
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Intrinsics.compare(listSplit$default.size(), listSplit$default2.size());
    }
}
