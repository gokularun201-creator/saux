package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WheelMath.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u000b\u001a\u00020\nJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\u0015\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\nJ\u001b\u0010\u0018\u001a\u0004\u0018\u00010\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0002\u0010\u001aJ%\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u001dJ+\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010!J\u001b\u0010\"\u001a\u0004\u0018\u00010\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0002\u0010\u001aJ+\u0010$\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u0010'\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u0004\u0018\u00010\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nJ\"\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u0010-\u001a\u00020\rJ+\u0010.\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010'\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010(JA\u0010/\u001a\u0004\u0018\u00010\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\u00162\n\b\u0002\u00101\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u00102J$\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u00104\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u00105\u001a\u00020\rJ$\u00106\u001a\u00020\u00162\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rJ\u001d\u0010:\u001a\u0004\u0018\u00010\r2\u0006\u0010;\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r¢\u0006\u0002\u0010<R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/WheelMath;", "", "<init>", "()V", "ONLY_NUMBER", "Lkotlin/text/Regex;", "LEADING_NUMBER", "DIGITS", "SEPARATORS", "normalize", "", "s", "number", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "segments", "", "clean", "label", "numericTarget", "target", "matches", "", "shown", "modulus", "visible", "(Ljava/util/List;)Ljava/lang/Integer;", "distance", "current", "(IILjava/lang/Integer;)I", "moved", "before", "after", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;", "itemHeight", "centers", "selectedIndex", "items", "Lcom/wangzan101/mika/core/cap/phone/WheelMath$Item;", "centerY", "(Ljava/util/List;ILjava/lang/Integer;)I", "between", "above", "below", "column", "anchor", UiStates.SELECTED, "stepsTo", "increasingForward", "knownModulus", "(Ljava/util/List;ILjava/lang/String;ZLjava/lang/Integer;)Ljava/lang/Integer;", "drags", "steps", "maxDrag", "looksLikeWheel", "left", "right", "MAX_ITEM_CHARS", "calibrated", "dragged", "(II)Ljava/lang/Integer;", "Item", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WheelMath {
    private static final int MAX_ITEM_CHARS = 8;
    public static final WheelMath INSTANCE = new WheelMath();
    private static final Regex ONLY_NUMBER = new Regex("^-?\\d{1,6}$");
    private static final Regex LEADING_NUMBER = new Regex("^\\D{0,3}?(\\d{1,6})(?!\\d)");
    private static final Regex DIGITS = new Regex("(?<!\\d)\\d{1,6}(?!\\d)");
    private static final Regex SEPARATORS = new Regex("[,，、:：;；|/()（）\\[\\]【】<>《》·•]+");

    private static final boolean column$even(int i, int i2) {
        double d = i2;
        double d2 = i;
        return d > 0.4d * d2 && d < d2 * 1.8d;
    }

    private WheelMath() {
    }

    public final String normalize(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = new StringBuilder();
        String string = StringsKt.trim((CharSequence) s).toString();
        int length = string.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            if (CharsKt.isWhitespace(cCharAt)) {
                Unit unit = Unit.INSTANCE;
            } else if (65296 <= cCharAt && cCharAt < 65306) {
                sb.append((char) (cCharAt - 65248));
            } else {
                sb.append(Character.toLowerCase(cCharAt));
            }
        }
        return sb.toString();
    }

    public final Integer number(String s) {
        String strNormalize;
        List<String> groupValues;
        String str;
        if (s == null || (strNormalize = normalize(s)) == null) {
            return null;
        }
        String str2 = strNormalize;
        if (str2.length() == 0) {
            str2 = null;
        }
        String str3 = str2;
        if (str3 == null) {
            return null;
        }
        String str4 = str3;
        if (ONLY_NUMBER.matches(str4)) {
            return StringsKt.toIntOrNull(str3);
        }
        MatchResult matchResult = (MatchResult) CollectionsKt.singleOrNull(SequencesKt.toList(Regex.findAll$default(DIGITS, str4, 0, 2, null)));
        if (matchResult != null) {
            return StringsKt.toIntOrNull(matchResult.getValue());
        }
        MatchResult matchResultFind$default = Regex.find$default(LEADING_NUMBER, str4, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(str);
    }

    public final List<String> segments(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List<String> listSplit = SEPARATORS.split(normalize(s), 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String clean(String label) {
        String string;
        if (label != null && (string = StringsKt.trim((CharSequence) label).toString()) != null) {
            String str = string;
            if (str.length() == 0) {
                str = null;
            }
            String str2 = str;
            if (str2 != null) {
                List<String> listSplit = SEPARATORS.split(str2, 0);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
                Iterator<T> it = listSplit.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                if (arrayList3.size() < 2) {
                    return str2;
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    String str3 = (String) obj2;
                    for (int i = 0; i < str3.length(); i++) {
                        char cCharAt = str3.charAt(i);
                        if (Character.isDigit(cCharAt) || (65296 <= cCharAt && cCharAt < 65306)) {
                            arrayList4.add(obj2);
                            break;
                        }
                    }
                }
                String str4 = (String) CollectionsKt.singleOrNull((List) arrayList4);
                return str4 == null ? str2 : str4;
            }
        }
        return null;
    }

    public final Integer numericTarget(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        String strNormalize = normalize(target);
        if (!ONLY_NUMBER.matches(strNormalize)) {
            strNormalize = null;
        }
        if (strNormalize != null) {
            return StringsKt.toIntOrNull(strNormalize);
        }
        return null;
    }

    public final boolean matches(String shown, String target) {
        String strNormalize;
        Intrinsics.checkNotNullParameter(target, "target");
        if (shown == null || (strNormalize = normalize(shown)) == null) {
            return false;
        }
        String str = strNormalize;
        if (str.length() == 0) {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return false;
        }
        String strNormalize2 = normalize(target);
        if (strNormalize2.length() == 0) {
            return false;
        }
        String str3 = strNormalize2;
        Integer numNumericTarget = numericTarget(target);
        if (numNumericTarget != null) {
            int iIntValue = numNumericTarget.intValue();
            Integer numNumber = INSTANCE.number(str2);
            return numNumber != null && numNumber.intValue() == iIntValue;
        }
        if (!matches$affix(str3, str2)) {
            List<String> listSegments = segments(str2);
            if ((listSegments instanceof Collection) && listSegments.isEmpty()) {
                return false;
            }
            Iterator<T> it = listSegments.iterator();
            while (it.hasNext()) {
                if (matches$affix(str3, (String) it.next())) {
                }
            }
            return false;
        }
        return true;
    }

    private static final boolean matches$affix(String str, String str2) {
        return Intrinsics.areEqual(str2, str) || StringsKt.startsWith$default(str2, str, false, 2, (Object) null) || StringsKt.endsWith$default(str2, str, false, 2, (Object) null);
    }

    public final Integer modulus(List<String> visible) {
        Intrinsics.checkNotNullParameter(visible, "visible");
        List<String> list = visible;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Integer numNumber = INSTANCE.number((String) it.next());
            if (numNumber == null) {
                return null;
            }
            arrayList.add(Integer.valueOf(numNumber.intValue()));
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() < 2) {
            return null;
        }
        IntRange intRangeUntil = RangesKt.until(1, arrayList2.size());
        ArrayList arrayList3 = new ArrayList();
        for (Integer num : intRangeUntil) {
            int iIntValue = num.intValue();
            if (((Number) arrayList2.get(iIntValue)).intValue() < ((Number) arrayList2.get(iIntValue - 1)).intValue()) {
                arrayList3.add(num);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.size() != 1) {
            return null;
        }
        int iIntValue2 = ((Number) CollectionsKt.single((List) arrayList4)).intValue();
        Integer numValueOf = Integer.valueOf((((Number) CollectionsKt.maxOrThrow((Iterable<Double>) arrayList2.subList(0, iIntValue2))).intValue() - ((Number) CollectionsKt.minOrThrow((Iterable<Double>) arrayList2.subList(iIntValue2, arrayList2.size()))).intValue()) + 1);
        if (numValueOf.intValue() >= 2) {
            return numValueOf;
        }
        return null;
    }

    public final int distance(int current, int target, Integer modulus) {
        int i = target - current;
        if (modulus == null || modulus.intValue() < 2) {
            return i;
        }
        int iIntValue = ((i % modulus.intValue()) + modulus.intValue()) % modulus.intValue();
        return iIntValue <= modulus.intValue() / 2 ? iIntValue : iIntValue - modulus.intValue();
    }

    public final Integer moved(String before, String after, Integer modulus) {
        Integer numNumber = number(before);
        if (numNumber != null) {
            int iIntValue = numNumber.intValue();
            Integer numNumber2 = number(after);
            if (numNumber2 != null) {
                return Integer.valueOf(distance(iIntValue, numNumber2.intValue(), modulus));
            }
        }
        return null;
    }

    public final Integer itemHeight(List<Integer> centers) {
        Intrinsics.checkNotNullParameter(centers, "centers");
        List listSorted = CollectionsKt.sorted(centers);
        IntRange intRangeUntil = RangesKt.until(1, listSorted.size());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(Integer.valueOf(((Number) listSorted.get(iNextInt)).intValue() - ((Number) listSorted.get(iNextInt - 1)).intValue()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).intValue() > 2) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            return null;
        }
        return (Integer) CollectionsKt.sorted(arrayList3).get(arrayList3.size() / 2);
    }

    public final int selectedIndex(List<Item> items, int centerY, Integer itemHeight) {
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        List<Item> list = items;
        IntRange indices = CollectionsKt.getIndices(list);
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            if (items.get(num.intValue()).getSelected()) {
                arrayList.add(num);
            }
        }
        Integer num2 = (Integer) CollectionsKt.singleOrNull((List) arrayList);
        if (num2 != null) {
            return num2.intValue();
        }
        if (!list.isEmpty()) {
            List<Item> list2 = items;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Item) it.next()).getHeight() > 0) {
                        }
                    }
                }
            }
            IntRange indices2 = CollectionsKt.getIndices(list);
            ArrayList arrayList2 = new ArrayList();
            for (Integer num3 : indices2) {
                int iIntValue = num3.intValue();
                if (Math.abs(items.get(iIntValue).getCenterY() - centerY) * 2 <= items.get(iIntValue).getHeight()) {
                    arrayList2.add(num3);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iAbs = Math.abs(items.get(((Number) next).intValue()).getCenterY() - centerY);
                    do {
                        Object next2 = it2.next();
                        int iAbs2 = Math.abs(items.get(((Number) next2).intValue()).getCenterY() - centerY);
                        if (iAbs > iAbs2) {
                            next = next2;
                            iAbs = iAbs2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            Integer num4 = (Integer) next;
            if (num4 != null) {
                return num4.intValue();
            }
            return -1;
        }
        List<Item> list3 = items;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Integer.valueOf(((Item) it3.next()).getCenterY()));
        }
        return selected(arrayList3, centerY, itemHeight);
    }

    public final String between(String above, String below) {
        int i;
        String value;
        Intrinsics.checkNotNullParameter(above, "above");
        Intrinsics.checkNotNullParameter(below, "below");
        Integer numNumber = number(above);
        if (numNumber != null) {
            int iIntValue = numNumber.intValue();
            Integer numNumber2 = number(below);
            if (numNumber2 != null) {
                int iIntValue2 = numNumber2.intValue();
                boolean z = true;
                if (Math.abs(iIntValue2 - iIntValue) == 2) {
                    i = (iIntValue + iIntValue2) / 2;
                } else if ((iIntValue == 11 && iIntValue2 == 1) || (iIntValue == 1 && iIntValue2 == 11)) {
                    i = 12;
                } else if (iIntValue2 < iIntValue && iIntValue2 <= 2) {
                    i = iIntValue2 >= 1 ? iIntValue2 - 1 : iIntValue + 1;
                } else if (iIntValue < iIntValue2 && iIntValue <= 2) {
                    i = iIntValue >= 1 ? iIntValue - 1 : iIntValue2 + 1;
                }
                if (i < 0) {
                    return null;
                }
                Regex regex = DIGITS;
                String str = above;
                MatchResult matchResultFind$default = Regex.find$default(regex, StringsKt.trim((CharSequence) str).toString(), 0, 2, null);
                if (matchResultFind$default != null && (value = matchResultFind$default.getValue()) != null) {
                    MatchResult matchResultFind$default2 = Regex.find$default(regex, StringsKt.trim((CharSequence) below).toString(), 0, 2, null);
                    String value2 = matchResultFind$default2 != null ? matchResultFind$default2.getValue() : null;
                    if (value2 == null) {
                        value2 = "";
                    }
                    List listListOf = CollectionsKt.listOf((Object[]) new String[]{value, value2});
                    if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                        Iterator it = listListOf.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            String str2 = (String) it.next();
                            if (str2.length() > 1 && StringsKt.startsWith$default((CharSequence) str2, '0', false, 2, (Object) null)) {
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    String string = StringsKt.trim((CharSequence) str).toString();
                    String strValueOf = String.valueOf(i);
                    if (z) {
                        strValueOf = StringsKt.padStart(strValueOf, value.length(), '0');
                    }
                    return StringsKt.replaceFirst$default(string, value, strValueOf, false, 4, (Object) null);
                }
            }
        }
        return null;
    }

    public final List<Item> column(List<Item> items, int anchor) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.size() >= 3 && anchor >= 0 && anchor < items.size()) {
            Integer[] numArr = new Integer[2];
            Item item = (Item) CollectionsKt.getOrNull(items, anchor - 1);
            numArr[0] = item != null ? Integer.valueOf(items.get(anchor).getCenterY() - item.getCenterY()) : null;
            Item item2 = (Item) CollectionsKt.getOrNull(items, anchor + 1);
            numArr[1] = item2 != null ? Integer.valueOf(item2.getCenterY() - items.get(anchor).getCenterY()) : null;
            List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) numArr);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOfNotNull) {
                if (((Number) obj).intValue() > 2) {
                    arrayList.add(obj);
                }
            }
            Integer num = (Integer) CollectionsKt.minOrNull((Iterable) arrayList);
            if (num != null) {
                int iIntValue = num.intValue();
                int i = anchor;
                while (i > 0 && column$even(iIntValue, items.get(i).getCenterY() - items.get(i - 1).getCenterY())) {
                    i--;
                }
                while (anchor < CollectionsKt.getLastIndex(items)) {
                    int i2 = anchor + 1;
                    if (!column$even(iIntValue, items.get(i2).getCenterY() - items.get(anchor).getCenterY())) {
                        break;
                    }
                    anchor = i2;
                }
                return items.subList(i, anchor + 1);
            }
        }
        return items;
    }

    public final int selected(List<Integer> centers, int centerY, Integer itemHeight) {
        Integer num;
        Intrinsics.checkNotNullParameter(centers, "centers");
        Iterator<Integer> it = CollectionsKt.getIndices(centers).iterator();
        if (it.hasNext()) {
            Integer next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(centers.get(next.intValue()).intValue() - centerY);
                do {
                    Integer next2 = it.next();
                    int iAbs2 = Math.abs(centers.get(next2.intValue()).intValue() - centerY);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
            num = next;
        } else {
            num = null;
        }
        Integer num2 = num;
        if (num2 == null) {
            return -1;
        }
        int iIntValue = num2.intValue();
        if (itemHeight == null || Math.abs(centers.get(iIntValue).intValue() - centerY) <= ((double) itemHeight.intValue()) * 0.75d) {
            return iIntValue;
        }
        return -1;
    }

    public static /* synthetic */ Integer stepsTo$default(WheelMath wheelMath, List list, int i, String str, boolean z, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            num = null;
        }
        return wheelMath.stepsTo(list, i, str, z2, num);
    }

    public final Integer stepsTo(List<String> visible, int selectedIndex, String target, boolean increasingForward, Integer knownModulus) {
        Intrinsics.checkNotNullParameter(visible, "visible");
        Intrinsics.checkNotNullParameter(target, "target");
        if (selectedIndex >= 0 && selectedIndex < visible.size()) {
            Iterator<String> it = visible.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (INSTANCE.matches(it.next(), target)) {
                    break;
                }
                i++;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return Integer.valueOf(numValueOf.intValue() - selectedIndex);
            }
            Integer numNumericTarget = numericTarget(target);
            if (numNumericTarget != null) {
                int iIntValue = numNumericTarget.intValue();
                Integer numNumber = number(visible.get(selectedIndex));
                if (numNumber != null) {
                    int iIntValue2 = numNumber.intValue();
                    Integer numModulus = modulus(visible);
                    if (numModulus != null) {
                        knownModulus = numModulus;
                    }
                    int iDistance = distance(iIntValue2, iIntValue, knownModulus);
                    if (!increasingForward) {
                        iDistance = -iDistance;
                    }
                    return Integer.valueOf(iDistance);
                }
            }
        }
        return null;
    }

    public final List<Integer> drags(int steps, int itemHeight, int maxDrag) {
        if (steps == 0 || itemHeight <= 0) {
            return CollectionsKt.emptyList();
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(maxDrag / itemHeight, 1);
        int i = steps <= 0 ? -1 : 1;
        ArrayList arrayList = new ArrayList();
        int iAbs = Math.abs(steps);
        while (iAbs > 0) {
            int iMin = Math.min(iAbs, iCoerceAtLeast);
            arrayList.add(Integer.valueOf(i * iMin * itemHeight));
            iAbs -= iMin;
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: WheelMath.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/WheelMath$Item;", "", "text", "", "centerX", "", "centerY", UiStates.SELECTED, "", "height", "<init>", "(Ljava/lang/String;IIZI)V", "getText", "()Ljava/lang/String;", "getCenterX", "()I", "getCenterY", "getSelected", "()Z", "getHeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        private final int centerX;
        private final int centerY;
        private final int height;
        private final boolean selected;
        private final String text;

        public static /* synthetic */ Item copy$default(Item item, String str, int i, int i2, boolean z, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = item.text;
            }
            if ((i4 & 2) != 0) {
                i = item.centerX;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = item.centerY;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                z = item.selected;
            }
            boolean z2 = z;
            if ((i4 & 16) != 0) {
                i3 = item.height;
            }
            return item.copy(str, i5, i6, z2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCenterX() {
            return this.centerX;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCenterY() {
            return this.centerY;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final Item copy(String text, int centerX, int centerY, boolean selected, int height) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Item(text, centerX, centerY, selected, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.text, item.text) && this.centerX == item.centerX && this.centerY == item.centerY && this.selected == item.selected && this.height == item.height;
        }

        public int hashCode() {
            return (((((((this.text.hashCode() * 31) + Integer.hashCode(this.centerX)) * 31) + Integer.hashCode(this.centerY)) * 31) + Boolean.hashCode(this.selected)) * 31) + Integer.hashCode(this.height);
        }

        public String toString() {
            return "Item(text=" + this.text + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ", selected=" + this.selected + ", height=" + this.height + ")";
        }

        public Item(String text, int i, int i2, boolean z, int i3) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.centerX = i;
            this.centerY = i2;
            this.selected = z;
            this.height = i3;
        }

        public /* synthetic */ Item(String str, int i, int i2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? 0 : i3);
        }

        public final int getCenterX() {
            return this.centerX;
        }

        public final int getCenterY() {
            return this.centerY;
        }

        public final int getHeight() {
            return this.height;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6 A[LOOP:1: B:41:0x00d0->B:43:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0131  */
    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Code duplicated, block: B:61:0x0147 A[LOOP:2: B:59:0x0141->B:61:0x0147, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x0181 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[LOOP:3: B:50:0x0104->B:72:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:4: B:35:0x009d->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public final boolean looksLikeWheel(List<Item> items, int left, int right) {
        double d;
        Iterator<T> it;
        ArrayList arrayList;
        Iterator<T> it2;
        List<Pair> listZipWithNext;
        Iterator it3;
        ArrayList arrayList2;
        Object next;
        List listEmptyList;
        List list;
        Intrinsics.checkNotNullParameter(items, "items");
        int size = items.size();
        if (3 > size || size >= 10 || right <= left) {
            return false;
        }
        List<Item> list2 = items;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(INSTANCE.normalize(((Item) it4.next()).getText()));
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList<String> arrayList5 = arrayList4;
        if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
            for (String str : arrayList5) {
                if (str.length() != 0 && str.length() <= 8) {
                }
            }
            if (CollectionsKt.toSet(arrayList5).size() == arrayList4.size()) {
                d = ((double) (left + right)) / 2.0d;
                if ((list2 instanceof Collection) || !list2.isEmpty()) {
                    it = list2.iterator();
                    while (it.hasNext()) {
                        if (Math.abs(((double) ((Item) it.next()).getCenterX()) - d) > ((double) (right - left)) * 0.15d) {
                            return false;
                        }
                    }
                }
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((Item) it2.next()).getCenterY()));
                }
                ArrayList arrayList6 = arrayList;
                listZipWithNext = CollectionsKt.zipWithNext(arrayList6);
                if ((listZipWithNext instanceof Collection) || !listZipWithNext.isEmpty()) {
                    for (Pair pair : listZipWithNext) {
                        if (((Number) pair.component2()).intValue() <= ((Number) pair.component1()).intValue()) {
                            return false;
                        }
                    }
                }
                it3 = arrayList6.iterator();
                if (it3.hasNext()) {
                    arrayList2 = new ArrayList();
                    next = it3.next();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        arrayList2.add(Integer.valueOf(((Number) next2).intValue() - ((Number) next).intValue()));
                        next = next2;
                    }
                    listEmptyList = arrayList2;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                list = listEmptyList;
                if (((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list)).intValue() < ((Number) CollectionsKt.minOrThrow((Iterable<Double>) list)).doubleValue() * 1.5d) {
                    return true;
                }
                return false;
            }
        } else if (CollectionsKt.toSet(arrayList5).size() == arrayList4.size()) {
            d = ((double) (left + right)) / 2.0d;
            if (list2 instanceof Collection) {
                it = list2.iterator();
                while (it.hasNext()) {
                    if (Math.abs(((double) ((Item) it.next()).getCenterX()) - d) > ((double) (right - left)) * 0.15d) {
                        return false;
                    }
                }
            } else {
                it = list2.iterator();
                while (it.hasNext()) {
                    if (Math.abs(((double) ((Item) it.next()).getCenterX()) - d) > ((double) (right - left)) * 0.15d) {
                        return false;
                    }
                }
            }
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((Item) it2.next()).getCenterY()));
            }
            ArrayList arrayList7 = arrayList;
            listZipWithNext = CollectionsKt.zipWithNext(arrayList7);
            if (listZipWithNext instanceof Collection) {
                while (r11.hasNext()) {
                    if (((Number) pair.component2()).intValue() <= ((Number) pair.component1()).intValue()) {
                        return false;
                    }
                }
            } else {
                while (r11.hasNext()) {
                    if (((Number) pair.component2()).intValue() <= ((Number) pair.component1()).intValue()) {
                        return false;
                    }
                }
            }
            it3 = arrayList7.iterator();
            if (it3.hasNext()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                arrayList2 = new ArrayList();
                next = it3.next();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    arrayList2.add(Integer.valueOf(((Number) next3).intValue() - ((Number) next).intValue()));
                    next = next3;
                }
                listEmptyList = arrayList2;
            }
            list = listEmptyList;
            if (((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list)).intValue() < ((Number) CollectionsKt.minOrThrow((Iterable<Double>) list)).doubleValue() * 1.5d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Integer calibrated(int dragged, int moved) {
        if (moved == 0) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(Math.abs(MathKt.roundToInt(((double) dragged) / ((double) moved))));
        if (numValueOf.intValue() > 2) {
            return numValueOf;
        }
        return null;
    }
}
