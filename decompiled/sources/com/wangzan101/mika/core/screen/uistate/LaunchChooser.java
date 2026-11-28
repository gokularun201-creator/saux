package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LaunchChooser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/LaunchChooser;", "", "<init>", "()V", "options", "", "Lcom/wangzan101/mika/core/screen/uistate/ChoiceOption;", "appLabel", "", "elements", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "profiles", "optionIndices", "", "key", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LaunchChooser {
    public static final LaunchChooser INSTANCE = new LaunchChooser();

    private LaunchChooser() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010a  */
    public final List<ChoiceOption> options(String appLabel, List<UiElement> elements, List<String> profiles) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        String strKey = key(appLabel);
        List<Integer> listOptionIndices = optionIndices(appLabel, elements);
        if (listOptionIndices == null) {
            return null;
        }
        List<Integer> list = listOptionIndices;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(elements.get(((Number) it.next()).intValue()));
        }
        ArrayList arrayList2 = arrayList;
        List<String> list2 = profiles;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(key((String) it2.next()));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = arrayList4;
        final ArrayList<UiElement> arrayList6 = arrayList2;
        Map mapEachCount = GroupingKt.eachCount(new Grouping<UiElement, String>() { // from class: com.wangzan101.mika.core.screen.uistate.LaunchChooser$options$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<UiElement> sourceIterator() {
                return arrayList6.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(UiElement element) {
                return LaunchChooser.INSTANCE.key(element.getName());
            }
        });
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        for (UiElement uiElement : arrayList6) {
            String strKey2 = INSTANCE.key(uiElement.getName());
            ArrayList arrayList8 = arrayList5;
            if ((arrayList8 instanceof Collection) && arrayList8.isEmpty()) {
                if (((Number) MapsKt.getValue(mapEachCount, strKey2)).intValue() > 1) {
                    bool = null;
                } else {
                    bool = false;
                }
            } else {
                Iterator it3 = arrayList8.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) strKey2, (CharSequence) it3.next(), false, 2, (Object) null)) {
                            bool = true;
                        }
                    } else if (((Number) MapsKt.getValue(mapEachCount, strKey2)).intValue() > 1 && Intrinsics.areEqual(strKey2, strKey)) {
                        bool = false;
                    } else {
                        bool = null;
                    }
                }
            }
            arrayList7.add(new ChoiceOption(StringsKt.trim((CharSequence) StringsKt.replace$default(uiElement.getName(), '\n', ' ', false, 4, (Object) null)).toString(), bool));
        }
        return arrayList7;
    }

    public final List<Integer> optionIndices(String appLabel, List<UiElement> elements) {
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(elements, "elements");
        String strKey = key(appLabel);
        if (strKey.length() == 0) {
            return null;
        }
        IntRange indices = CollectionsKt.getIndices(elements);
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            UiElement uiElement = elements.get(num.intValue());
            if (uiElement.getClickable() && !StringsKt.isBlank(uiElement.getName()) && StringsKt.contains$default((CharSequence) INSTANCE.key(uiElement.getName()), (CharSequence) strKey, false, 2, (Object) null)) {
                arrayList.add(num);
            }
        }
        ArrayList arrayList2 = arrayList;
        return arrayList2.isEmpty() ? null : arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String key(String s) throws IOException {
        String str = s;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
