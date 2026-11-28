package com.wangzan101.mika.files.ui;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H\u0000¨\u0006\u0004"}, d2 = {"shareMime", "", "types", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LibraryFileActionsKt {
    public static final String shareMime(List<String> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        if (types.isEmpty()) {
            return "*/*";
        }
        List<String> list = types;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (String str : list) {
                if (str == null || StringsKt.isBlank(str)) {
                    return "*/*";
                }
            }
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(list);
        if (listFilterNotNull.size() == 1) {
            return (String) CollectionsKt.first(listFilterNotNull);
        }
        List list2 = listFilterNotNull;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!StringsKt.startsWith$default((String) it.next(), "image/", false, 2, (Object) null)) {
                    return CollectionsKt.distinct(list2).size() == 1 ? (String) CollectionsKt.first(listFilterNotNull) : "*/*";
                }
            }
        }
        return "image/*";
    }
}
