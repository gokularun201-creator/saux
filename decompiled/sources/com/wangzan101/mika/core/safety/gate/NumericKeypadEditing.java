package com.wangzan101.mika.core.safety.gate;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.Hant;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NumericKeypadEditing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000eH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/safety/gate/NumericKeypadEditing;", "", "<init>", "()V", "keyNames", "", "", "backspaceNames", "", "confirmNames", "priceFieldNames", "edits", "", "target", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "validButton", InterfacesKt.DESCRIBED_ELEMENT, "name", "x", "", "y", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NumericKeypadEditing {
    public static final NumericKeypadEditing INSTANCE = new NumericKeypadEditing();
    private static final Set<String> backspaceNames;
    private static final Set<String> confirmNames;
    private static final List<String> keyNames;
    private static final List<String> priceFieldNames;

    private NumericKeypadEditing() {
    }

    static {
        IntRange intRange = new IntRange(0, 9);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((IntIterator) it).nextInt()));
        }
        keyNames = CollectionsKt.plus((Collection<? extends String>) arrayList, ".");
        backspaceNames = SetsKt.setOf((Object[]) new String[]{"删除", "退格", "backspace", "delete"});
        confirmNames = SetsKt.setOf((Object[]) new String[]{"确定", "完成", "ok", PageDialog.CONFIRM});
        priceFieldNames = CollectionsKt.listOf((Object[]) new String[]{"价格设置", "原价设置", "库存设置"});
    }

    /* JADX WARN: Code duplicated, block: B:243:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:245:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:246:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:308:0x06c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x06c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0633 A[SYNTHETIC] */
    public final boolean edits(UiElement target, ScreenSnapshot screen) throws IOException {
        int iY;
        String resourceId;
        IrrevAction irrevActionMatchResource$core;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (!screen.getChangedDuringRead() && !screen.getProtected() && screen.getHasWindow()) {
            String strName = name(target);
            if ((!backspaceNames.contains(strName) && !confirmNames.contains(strName)) || !validButton(target)) {
                return false;
            }
            String resourceId2 = target.getResourceId();
            if ((resourceId2 != null ? IrreversibleDetector.INSTANCE.matchResource$core(resourceId2) : null) != null) {
                return false;
            }
            List<UiElement> elements = screen.getElements();
            ArrayList arrayList = new ArrayList();
            for (Object obj : elements) {
                UiElement uiElement = (UiElement) obj;
                NumericKeypadEditing numericKeypadEditing = INSTANCE;
                if (numericKeypadEditing.validButton(uiElement) && keyNames.contains(numericKeypadEditing.name(uiElement))) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : arrayList) {
                String strName2 = name((UiElement) obj2);
                Object obj3 = linkedHashMap.get(strName2);
                if (obj3 == null) {
                    obj3 = (List) new ArrayList();
                    linkedHashMap.put(strName2, obj3);
                }
                ((List) obj3).add(obj2);
            }
            List<String> list = keyNames;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List list2 = (List) linkedHashMap.get((String) it.next());
                    if (!(list2 != null && list2.size() == 1)) {
                        return false;
                    }
                }
            }
            List<String> list3 = keyNames;
            int i = 10;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
            for (Object obj4 : list3) {
                linkedHashMap2.put(obj4, (UiElement) CollectionsKt.single((List) MapsKt.getValue(linkedHashMap, (String) obj4)));
            }
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            List listListOf = CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new String[]{"1", ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D}), CollectionsKt.listOf((Object[]) new String[]{"4", "5", "6"}), CollectionsKt.listOf((Object[]) new String[]{"7", "8", "9"})});
            Iterable iterable = (Iterable) CollectionsKt.first(listListOf);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(INSTANCE.x((UiElement) MapsKt.getValue(linkedHashMap3, (String) it2.next()))));
            }
            ArrayList arrayList3 = arrayList2;
            List<List> list4 = listListOf;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            for (List list5 : list4) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, i));
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(Integer.valueOf(INSTANCE.y((UiElement) MapsKt.getValue(linkedHashMap3, (String) it3.next()))));
                }
                arrayList4.add(Integer.valueOf((int) CollectionsKt.averageOfInt(arrayList5)));
                i = 10;
            }
            ArrayList arrayList6 = arrayList4;
            List<Pair> listZipWithNext = CollectionsKt.zipWithNext(arrayList3);
            if (!(listZipWithNext instanceof Collection) || !listZipWithNext.isEmpty()) {
                for (Pair pair : listZipWithNext) {
                    if (((Number) pair.component2()).intValue() - ((Number) pair.component1()).intValue() < 60) {
                        return false;
                    }
                }
            }
            List<Pair> listZipWithNext2 = CollectionsKt.zipWithNext(arrayList6);
            if (!(listZipWithNext2 instanceof Collection) || !listZipWithNext2.isEmpty()) {
                for (Pair pair2 : listZipWithNext2) {
                    int iIntValue = ((Number) pair2.component2()).intValue() - ((Number) pair2.component1()).intValue();
                    if (!(30 <= iIntValue && iIntValue < 201)) {
                        return false;
                    }
                }
            }
            Iterator it4 = list4.iterator();
            int i2 = 0;
            while (it4.hasNext()) {
                int i3 = i2 + 1;
                Iterator it5 = ((List) it4.next()).iterator();
                int i4 = 0;
                while (it5.hasNext()) {
                    int i5 = i4 + 1;
                    UiElement uiElement2 = (UiElement) MapsKt.getValue(linkedHashMap3, (String) it5.next());
                    if (Math.abs(x(uiElement2) - ((Number) arrayList3.get(i4)).intValue()) > 30 || Math.abs(y(uiElement2) - ((Number) arrayList6.get(i2)).intValue()) > 30) {
                        return false;
                    }
                    i4 = i5;
                }
                i2 = i3;
            }
            UiElement uiElement3 = (UiElement) MapsKt.getValue(linkedHashMap3, "0");
            UiElement uiElement4 = (UiElement) MapsKt.getValue(linkedHashMap3, ".");
            if (Math.abs(x(uiElement3) - ((Number) arrayList3.get(1)).intValue()) <= 30 && Math.abs(x(uiElement4) - ((Number) arrayList3.get(0)).intValue()) <= 30 && Math.abs(y(uiElement3) - y(uiElement4)) <= 30 && 30 <= (iY = y(uiElement3) - ((Number) CollectionsKt.last((List) arrayList6)).intValue()) && iY < 201) {
                Iterator it6 = linkedHashMap3.values().iterator();
                if (!it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iIntValue2 = ((UiElement) it6.next()).getBounds().get(1).intValue();
                while (it6.hasNext()) {
                    int iIntValue3 = ((UiElement) it6.next()).getBounds().get(1).intValue();
                    if (iIntValue2 > iIntValue3) {
                        iIntValue2 = iIntValue3;
                    }
                }
                if (iIntValue2 >= 500) {
                    Iterator it7 = linkedHashMap3.values().iterator();
                    if (!it7.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i6 = 3;
                    int iIntValue4 = ((UiElement) it7.next()).getBounds().get(3).intValue();
                    while (it7.hasNext()) {
                        int iIntValue5 = ((UiElement) it7.next()).getBounds().get(i6).intValue();
                        if (iIntValue4 < iIntValue5) {
                            iIntValue4 = iIntValue5;
                        }
                        i6 = 3;
                    }
                    if (iIntValue4 - iIntValue2 <= 500) {
                        Iterator it8 = linkedHashMap3.values().iterator();
                        if (!it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        int i7 = 2;
                        int iIntValue6 = ((UiElement) it8.next()).getBounds().get(2).intValue();
                        while (it8.hasNext()) {
                            int iIntValue7 = ((UiElement) it8.next()).getBounds().get(i7).intValue();
                            if (iIntValue6 < iIntValue7) {
                                iIntValue6 = iIntValue7;
                            }
                            i7 = 2;
                        }
                        Iterator it9 = linkedHashMap3.values().iterator();
                        if (!it9.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        UiElement uiElement5 = (UiElement) it9.next();
                        int iIntValue8 = uiElement5.getBounds().get(2).intValue() - uiElement5.getBounds().get(0).intValue();
                        while (it9.hasNext()) {
                            UiElement uiElement6 = (UiElement) it9.next();
                            int iIntValue9 = uiElement6.getBounds().get(2).intValue() - uiElement6.getBounds().get(0).intValue();
                            if (iIntValue8 < iIntValue9) {
                                iIntValue8 = iIntValue9;
                            }
                        }
                        Iterator it10 = linkedHashMap3.values().iterator();
                        if (!it10.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        UiElement uiElement7 = (UiElement) it10.next();
                        int iIntValue10 = uiElement7.getBounds().get(3).intValue() - uiElement7.getBounds().get(1).intValue();
                        while (it10.hasNext()) {
                            UiElement uiElement8 = (UiElement) it10.next();
                            int iIntValue11 = uiElement8.getBounds().get(3).intValue() - uiElement8.getBounds().get(1).intValue();
                            if (iIntValue10 < iIntValue11) {
                                iIntValue10 = iIntValue11;
                            }
                        }
                        if (target.getBounds().get(0).intValue() < iIntValue6 || target.getBounds().get(2).intValue() - target.getBounds().get(0).intValue() > iIntValue8 * 2 || target.getBounds().get(3).intValue() - target.getBounds().get(1).intValue() > iIntValue10 * 3) {
                            return false;
                        }
                        if (backspaceNames.contains(strName)) {
                            int iIntValue12 = ((Number) CollectionsKt.first((List) arrayList6)).intValue() - 30;
                            int iIntValue13 = ((Number) arrayList6.get(1)).intValue() + 30;
                            int iY2 = y(target);
                            return iIntValue12 <= iY2 && iY2 <= iIntValue13;
                        }
                        int iIntValue14 = ((Number) CollectionsKt.last((List) arrayList6)).intValue() - 30;
                        int iY3 = y(uiElement3) + 30;
                        int iY4 = y(target);
                        if (iIntValue14 > iY4 || iY4 > iY3) {
                            return false;
                        }
                        List<String> list6 = priceFieldNames;
                        if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                            for (String str : list6) {
                                List<UiElement> elements2 = screen.getElements();
                                if (!(elements2 instanceof Collection) || !elements2.isEmpty()) {
                                    for (UiElement uiElement9 : elements2) {
                                        if (StringsKt.startsWith$default(INSTANCE.name(uiElement9), str, false, 2, (Object) null) && uiElement9.getBounds().size() == 4) {
                                            if (uiElement9.getBounds().get(3).intValue() < iIntValue2) {
                                            }
                                        }
                                    }
                                }
                                return false;
                            }
                        }
                        if (IrreversibleDetector.INSTANCE.paymentPage(screen) != null) {
                            return false;
                        }
                        List<UiElement> elements3 = screen.getElements();
                        if (!(elements3 instanceof Collection) || !elements3.isEmpty()) {
                            for (UiElement uiElement10 : elements3) {
                                if (uiElement10 != target) {
                                    Set<String> set = backspaceNames;
                                    NumericKeypadEditing numericKeypadEditing2 = INSTANCE;
                                    if (set.contains(numericKeypadEditing2.name(uiElement10)) && numericKeypadEditing2.validButton(uiElement10)) {
                                        String resourceId3 = uiElement10.getResourceId();
                                        if ((resourceId3 != null ? IrreversibleDetector.INSTANCE.matchResource$core(resourceId3) : null) == null && uiElement10.getBounds().get(0).intValue() >= iIntValue6) {
                                            int iIntValue15 = ((Number) CollectionsKt.first((List) arrayList6)).intValue() - 30;
                                            int iIntValue16 = ((Number) arrayList6.get(1)).intValue() + 30;
                                            int iY5 = numericKeypadEditing2.y(uiElement10);
                                            if (iIntValue15 > iY5 || iY5 > iIntValue16) {
                                                if (IrreversibleDetector.matchName$default(IrreversibleDetector.INSTANCE, uiElement10.getName(), null, null, 6, null) == null) {
                                                    return false;
                                                }
                                                resourceId = uiElement10.getResourceId();
                                                if (resourceId != null) {
                                                    irrevActionMatchResource$core = IrreversibleDetector.INSTANCE.matchResource$core(resourceId);
                                                } else {
                                                    irrevActionMatchResource$core = null;
                                                }
                                                if (irrevActionMatchResource$core != null) {
                                                    return false;
                                                }
                                            }
                                        }
                                    }
                                    if (IrreversibleDetector.matchName$default(IrreversibleDetector.INSTANCE, uiElement10.getName(), null, null, 6, null) == null) {
                                        return false;
                                    }
                                    resourceId = uiElement10.getResourceId();
                                    if (resourceId != null) {
                                        irrevActionMatchResource$core = IrreversibleDetector.INSTANCE.matchResource$core(resourceId);
                                    } else {
                                        irrevActionMatchResource$core = null;
                                    }
                                    if (irrevActionMatchResource$core != null) {
                                        return false;
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    private final boolean validButton(UiElement element) {
        int iIntValue;
        int iIntValue2;
        if (!element.getClickable() || element.getEditable() || element.getStates().contains(UiStates.DISABLED) || element.getBounds().size() != 4 || (iIntValue = element.getBounds().get(0).intValue()) < 0 || iIntValue >= 999 || (iIntValue2 = element.getBounds().get(1).intValue()) < 0 || iIntValue2 >= 999) {
            return false;
        }
        int iIntValue3 = element.getBounds().get(0).intValue() + 1;
        int iIntValue4 = element.getBounds().get(2).intValue();
        if (iIntValue3 > iIntValue4 || iIntValue4 >= 1000) {
            return false;
        }
        int iIntValue5 = element.getBounds().get(1).intValue() + 1;
        int iIntValue6 = element.getBounds().get(3).intValue();
        return iIntValue5 <= iIntValue6 && iIntValue6 < 1000;
    }

    private final String name(UiElement element) throws IOException {
        String strFold = Hant.INSTANCE.fold(element.getName());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strFold.length(); i++) {
            char cCharAt = strFold.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final int x(UiElement element) {
        return (element.getBounds().get(0).intValue() + element.getBounds().get(2).intValue()) / 2;
    }

    private final int y(UiElement element) {
        return (element.getBounds().get(1).intValue() + element.getBounds().get(3).intValue()) / 2;
    }
}
