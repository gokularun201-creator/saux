package com.wangzan101.mika.chat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SavedChecklists.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"checklistChanges", "Lcom/wangzan101/mika/chat/ChecklistChanges;", "before", "", "after", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SavedChecklistsKt {
    private static final List<String> checklistChanges$lines(String str) {
        List<String> listLines = StringsKt.lines(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLines) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private static final List<String> checklistChanges$excess(List<String> list, List<String> list2) {
        final List<String> list3 = list2;
        Map mutableMap = MapsKt.toMutableMap(GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.wangzan101.mika.chat.SavedChecklistsKt$checklistChanges$excess$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return list3.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                return element;
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            Integer num = (Integer) mutableMap.get(str);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue > 0) {
                mutableMap.put(str, Integer.valueOf(iIntValue - 1));
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final ChecklistChanges checklistChanges(String before, String after) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        List<String> listChecklistChanges$lines = checklistChanges$lines(before);
        List<String> listChecklistChanges$lines2 = checklistChanges$lines(after);
        List<String> listChecklistChanges$excess = checklistChanges$excess(listChecklistChanges$lines2, listChecklistChanges$lines);
        List<String> listChecklistChanges$excess2 = checklistChanges$excess(listChecklistChanges$lines, listChecklistChanges$lines2);
        return new ChecklistChanges(listChecklistChanges$excess, listChecklistChanges$excess2, !Intrinsics.areEqual(listChecklistChanges$lines, listChecklistChanges$lines2) && listChecklistChanges$excess.isEmpty() && listChecklistChanges$excess2.isEmpty());
    }
}
