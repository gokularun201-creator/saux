package com.wangzan101.mika.ui;

import com.google.android.gms.actions.SearchIntents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextFind.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"FIND_LIMIT", "", "findRanges", "", "Lkotlin/ranges/IntRange;", "text", "", SearchIntents.EXTRA_QUERY, "", "limit", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TextFindKt {
    public static final int FIND_LIMIT = 1000;

    public static /* synthetic */ List findRanges$default(CharSequence charSequence, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return findRanges(charSequence, str, i);
    }

    public static final List<IntRange> findRanges(CharSequence text, String query, int i) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(query, "query");
        if (query.length() == 0 || i <= 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (arrayList.size() < i && (iIndexOf = StringsKt.indexOf(text, query, length, true)) >= 0) {
            arrayList.add(RangesKt.until(iIndexOf, query.length() + iIndexOf));
            length = iIndexOf + query.length();
        }
        return arrayList;
    }
}
