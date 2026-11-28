package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RouteSlots.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteSlots;", "", "<init>", "()V", "SLOT", "Lkotlin/text/Regex;", "MAX_CHARS", "", "MAX_SLOTS", "MAX_SEARCH", "extract", "", "", "route", "Lcom/wangzan101/mika/core/learn/replay/Route;", TaskService.EXTRA_GOAL, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteSlots {
    private static final int MAX_CHARS = 8000;
    private static final int MAX_SEARCH = 128;
    private static final int MAX_SLOTS = 8;
    public static final RouteSlots INSTANCE = new RouteSlots();
    private static final Regex SLOT = new Regex("\\{(\\d+)\\}");

    private RouteSlots() {
    }

    public final List<String> extract(Route route, String goal) {
        int slots;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(goal, "goal");
        if (goal.length() > 8000 || route.getTemplate().length() > 8000 || (slots = route.getSlots()) < 0 || slots >= 9) {
            return null;
        }
        int i = 0;
        List list = SequencesKt.toList(Regex.findAll$default(SLOT, route.getTemplate(), 0, 2, null));
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull(((MatchResult) it.next()).getGroupValues().get(1));
            if (intOrNull == null) {
                return null;
            }
            arrayList.add(Integer.valueOf(intOrNull.intValue()));
        }
        ArrayList arrayList2 = arrayList;
        if (!Intrinsics.areEqual(CollectionsKt.sorted(arrayList2), CollectionsKt.toList(new IntRange(1, route.getSlots())))) {
            return null;
        }
        List listSplit$default = Regex.split$default(SLOT, route.getTemplate(), 0, 2, null);
        if (list.isEmpty()) {
            List<String> listEmptyList = CollectionsKt.emptyList();
            String str = goal;
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            String str2 = (String) CollectionsKt.single(listSplit$default);
            StringBuilder sb2 = new StringBuilder();
            while (i < str2.length()) {
                char cCharAt2 = str2.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt2)) {
                    sb2.append(cCharAt2);
                }
                i++;
            }
            if (Intrinsics.areEqual(string, sb2.toString())) {
                return listEmptyList;
            }
            return null;
        }
        if (!StringsKt.startsWith$default(goal, (String) CollectionsKt.first(listSplit$default), false, 2, (Object) null)) {
            return null;
        }
        List listDropLast = CollectionsKt.dropLast(CollectionsKt.drop(listSplit$default, 1), 1);
        if (!(listDropLast instanceof Collection) || !listDropLast.isEmpty()) {
            Iterator it2 = listDropLast.iterator();
            while (it2.hasNext()) {
                if (StringsKt.isBlank((String) it2.next())) {
                    return null;
                }
            }
        }
        int slots2 = route.getSlots();
        ArrayList arrayList3 = new ArrayList(slots2);
        while (i < slots2) {
            arrayList3.add("");
            i++;
        }
        ArrayList arrayList4 = new ArrayList();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        extract$visit(arrayList4, booleanRef, intRef, list, goal, route, arrayList3, listSplit$default, arrayList2, 0, ((String) CollectionsKt.first(listSplit$default)).length());
        Object objSingleOrNull = CollectionsKt.singleOrNull((List<? extends Object>) arrayList4);
        return (List) (booleanRef.element ? null : objSingleOrNull);
    }

    private static final void extract$visit(List<List<String>> list, Ref.BooleanRef booleanRef, Ref.IntRef intRef, List<? extends MatchResult> list2, String str, Route route, List<String> list3, List<String> list4, List<Integer> list5, int i, int i2) {
        int i3 = i2;
        if (list.size() > 1 || booleanRef.element) {
            return;
        }
        intRef.element++;
        if (intRef.element > 128) {
            booleanRef.element = true;
            return;
        }
        if (i == list2.size()) {
            if (i3 != str.length() || RouteMatcher.INSTANCE.validated$core(route, list3, str) == null) {
                return;
            }
            list.add(CollectionsKt.toList(list3));
            return;
        }
        int i4 = i + 1;
        String str2 = list4.get(i4);
        if (str2.length() == 0) {
            if (i3 < str.length()) {
                int iIntValue = list5.get(i).intValue() - 1;
                String strSubstring = str.substring(i3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                list3.set(iIntValue, strSubstring);
                extract$visit(list, booleanRef, intRef, list2, str, route, list3, list4, list5, i4, str.length());
                return;
            }
            return;
        }
        String str3 = str;
        String str4 = "substring(...)";
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, str2, i3 + 1, false, 4, (Object) null);
        for (int i5 = 1; iIndexOf$default >= 0 && list.size() <= i5 && !booleanRef.element; i5 = i5) {
            int iIntValue2 = list5.get(i).intValue() - i5;
            String strSubstring2 = str.substring(i3, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, str4);
            list3.set(iIntValue2, strSubstring2);
            extract$visit(list, booleanRef, intRef, list2, str, route, list3, list4, list5, i4, iIndexOf$default + str2.length());
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, str2, iIndexOf$default + 1, false, 4, (Object) null);
            i3 = i2;
            str4 = str4;
        }
    }
}
