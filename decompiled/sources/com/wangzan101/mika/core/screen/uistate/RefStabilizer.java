package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: RefStabilizer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020#0&2\u0006\u0010'\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000fX\u0082\u000e¢\u0006\u0002\n\u0000RZ\u0010\u0010\u001aN\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00120\u000f0\u0011j&\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00120\u000f`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006(²\u0006\n\u0010)\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/RefStabilizer;", "", "prefix", "", "<init>", "(Ljava/lang/String;)V", "nextRef", "", "count", "value", "Lcom/wangzan101/mika/core/screen/uistate/ModelSnapshot;", Pack200.Packer.LATEST, "getLatest", "()Lcom/wangzan101/mika/core/screen/uistate/ModelSnapshot;", "born", "", "centers", "Ljava/util/LinkedHashMap;", "Lkotlin/Pair;", "Lkotlin/collections/LinkedHashMap;", HelperHandoff.KEY_NEXT, "port", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "resolve", "Lcom/wangzan101/mika/core/screen/uistate/Resolved;", "ref", "snapshotId", "identifiable", "", "e", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "key", "shift", "", "a", "Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;", "b", "locators", "", "s", ObservationKt.CORE_SOURCE, "still"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefStabilizer {
    private Map<String, Integer> born;
    private final LinkedHashMap<Integer, Map<String, Pair<Integer, Integer>>> centers;
    private int count;
    private ModelSnapshot latest;
    private int nextRef;
    private final String prefix;

    /* JADX WARN: Multi-variable type inference failed */
    public RefStabilizer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public RefStabilizer(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.prefix = prefix;
        this.nextRef = 1;
        this.born = MapsKt.emptyMap();
        this.centers = new LinkedHashMap<>();
    }

    public /* synthetic */ RefStabilizer(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "s" : str);
    }

    public final ModelSnapshot getLatest() {
        return this.latest;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:70:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b6  */
    public final ModelSnapshot next(ScreenSnapshot port) {
        LinkedHashMap linkedHashMapEmptyMap;
        Map map;
        Iterator it;
        List<ElementLocator> list;
        List<ElementLocator> list2;
        UiElement uiElement;
        String ref;
        Integer num;
        int iIntValue;
        IndexedValue indexedValue;
        Integer num2;
        List<UiElement> elements;
        Iterable iterableWithIndex;
        Intrinsics.checkNotNullParameter(port, "port");
        int i = this.count + 1;
        this.count = i;
        ModelSnapshot modelSnapshot = this.latest;
        if (modelSnapshot == null || !Intrinsics.areEqual(modelSnapshot.getPort().getPackageName(), port.getPackageName())) {
            modelSnapshot = null;
        }
        final int iMin = Math.min(port.getWidth(), port.getHeight());
        final List<ElementLocator> listLocators = modelSnapshot != null ? locators(modelSnapshot.getScreen()) : null;
        if (listLocators == null) {
            listLocators = CollectionsKt.emptyList();
        }
        final List<ElementLocator> listLocators2 = locators(port);
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.RefStabilizer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RefStabilizer.next$lambda$2(listLocators, listLocators2, iMin));
            }
        });
        if (modelSnapshot == null || (elements = modelSnapshot.getElements()) == null || (iterableWithIndex = CollectionsKt.withIndex(elements)) == null) {
            linkedHashMapEmptyMap = null;
        } else {
            linkedHashMapEmptyMap = new LinkedHashMap();
            for (Object obj : iterableWithIndex) {
                String strKey = key((UiElement) ((IndexedValue) obj).getValue());
                Object obj2 = linkedHashMapEmptyMap.get(strKey);
                if (obj2 == null) {
                    obj2 = (List) new ArrayList();
                    linkedHashMapEmptyMap.put(strKey, obj2);
                }
                ((List) obj2).add(obj);
            }
        }
        if (linkedHashMapEmptyMap == null) {
            linkedHashMapEmptyMap = MapsKt.emptyMap();
        }
        final List<UiElement> elements2 = port.getElements();
        Map mapEachCount = GroupingKt.eachCount(new Grouping<UiElement, String>() { // from class: com.wangzan101.mika.core.screen.uistate.RefStabilizer$next$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<UiElement> sourceIterator() {
                return elements2.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(UiElement element) {
                return this.key(element);
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map2 = new HashMap();
        List<UiElement> elements3 = port.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements3, 10));
        Iterator it2 = elements3.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiElement uiElement2 = (UiElement) next;
            String strKey2 = key(uiElement2);
            List list3 = (List) linkedHashMapEmptyMap.get(strKey2);
            if (list3 == null || (indexedValue = (IndexedValue) CollectionsKt.singleOrNull(list3)) == null) {
                map = mapEachCount;
                it = it2;
                list = listLocators;
                list2 = listLocators2;
            } else {
                it = it2;
                int index = indexedValue.getIndex();
                if (!identifiable(uiElement2) || (num2 = (Integer) mapEachCount.get(strKey2)) == null) {
                    map = mapEachCount;
                } else {
                    map = mapEachCount;
                    if (num2.intValue() == 1 && Intrinsics.areEqual(AccuracyKt.relocate(listLocators.get(index), listLocators, listLocators2, iMin), new Relocation.Found(i2))) {
                        if (listLocators.get(index).getInList() || listLocators2.get(i2).getInList()) {
                            if (next$lambda$3(lazy)) {
                                double dShift = shift(listLocators.get(index), listLocators2.get(i2));
                                list = listLocators;
                                list2 = listLocators2;
                                if (dShift > ((double) iMin) * 0.02d) {
                                }
                            }
                            indexedValue = null;
                        } else {
                            list = listLocators;
                            list2 = listLocators2;
                        }
                    }
                    uiElement = indexedValue != null ? (UiElement) indexedValue.getValue() : null;
                    if (uiElement != null || (ref = uiElement.getRef()) == null) {
                        int i4 = this.nextRef;
                        this.nextRef = i4 + 1;
                        ref = "@e" + i4;
                    }
                    HashMap map3 = map2;
                    num = this.born.get(ref);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = i;
                    }
                    map3.put(ref, Integer.valueOf(iIntValue));
                    linkedHashMap.put(ref, uiElement2.getRef());
                    arrayList.add(uiElement2.copy((130941 & 1) != 0 ? uiElement2.ref : ref, (130941 & 2) != 0 ? uiElement2.role : null, (130941 & 4) != 0 ? uiElement2.name : null, (130941 & 8) != 0 ? uiElement2.centerX : 0, (130941 & 16) != 0 ? uiElement2.centerY : 0, (130941 & 32) != 0 ? uiElement2.bounds : null, (130941 & 64) != 0 ? uiElement2.resourceId : null, (130941 & 128) != 0 ? uiElement2.clickable : false, (130941 & 256) != 0 ? uiElement2.editable : false, (130941 & 512) != 0 ? uiElement2.scrollable : false, (130941 & 1024) != 0 ? uiElement2.hint : false, (130941 & 2048) != 0 ? uiElement2.focused : false, (130941 & 4096) != 0 ? uiElement2.keyShortcuts : null, (130941 & 8192) != 0 ? uiElement2.secret : false, (130941 & 16384) != 0 ? uiElement2.placeholder : null, (130941 & 32768) != 0 ? uiElement2.searchField : false, (130941 & 65536) != 0 ? uiElement2.states : null));
                    listLocators = list;
                    listLocators2 = list2;
                    i2 = i3;
                    it2 = it;
                    mapEachCount = map;
                }
                list = listLocators;
                list2 = listLocators2;
                indexedValue = null;
                if (indexedValue != null) {
                }
                if (uiElement != null) {
                    int i5 = this.nextRef;
                    this.nextRef = i5 + 1;
                    ref = "@e" + i5;
                } else {
                    int i6 = this.nextRef;
                    this.nextRef = i6 + 1;
                    ref = "@e" + i6;
                }
                HashMap map4 = map2;
                num = this.born.get(ref);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = i;
                }
                map4.put(ref, Integer.valueOf(iIntValue));
                linkedHashMap.put(ref, uiElement2.getRef());
                arrayList.add(uiElement2.copy((130941 & 1) != 0 ? uiElement2.ref : ref, (130941 & 2) != 0 ? uiElement2.role : null, (130941 & 4) != 0 ? uiElement2.name : null, (130941 & 8) != 0 ? uiElement2.centerX : 0, (130941 & 16) != 0 ? uiElement2.centerY : 0, (130941 & 32) != 0 ? uiElement2.bounds : null, (130941 & 64) != 0 ? uiElement2.resourceId : null, (130941 & 128) != 0 ? uiElement2.clickable : false, (130941 & 256) != 0 ? uiElement2.editable : false, (130941 & 512) != 0 ? uiElement2.scrollable : false, (130941 & 1024) != 0 ? uiElement2.hint : false, (130941 & 2048) != 0 ? uiElement2.focused : false, (130941 & 4096) != 0 ? uiElement2.keyShortcuts : null, (130941 & 8192) != 0 ? uiElement2.secret : false, (130941 & 16384) != 0 ? uiElement2.placeholder : null, (130941 & 32768) != 0 ? uiElement2.searchField : false, (130941 & 65536) != 0 ? uiElement2.states : null));
                listLocators = list;
                listLocators2 = list2;
                i2 = i3;
                it2 = it;
                mapEachCount = map;
            }
            if (uiElement != null) {
                int i7 = this.nextRef;
                this.nextRef = i7 + 1;
                ref = "@e" + i7;
            } else {
                int i8 = this.nextRef;
                this.nextRef = i8 + 1;
                ref = "@e" + i8;
            }
            HashMap map5 = map2;
            num = this.born.get(ref);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = i;
            }
            map5.put(ref, Integer.valueOf(iIntValue));
            linkedHashMap.put(ref, uiElement2.getRef());
            arrayList.add(uiElement2.copy((130941 & 1) != 0 ? uiElement2.ref : ref, (130941 & 2) != 0 ? uiElement2.role : null, (130941 & 4) != 0 ? uiElement2.name : null, (130941 & 8) != 0 ? uiElement2.centerX : 0, (130941 & 16) != 0 ? uiElement2.centerY : 0, (130941 & 32) != 0 ? uiElement2.bounds : null, (130941 & 64) != 0 ? uiElement2.resourceId : null, (130941 & 128) != 0 ? uiElement2.clickable : false, (130941 & 256) != 0 ? uiElement2.editable : false, (130941 & 512) != 0 ? uiElement2.scrollable : false, (130941 & 1024) != 0 ? uiElement2.hint : false, (130941 & 2048) != 0 ? uiElement2.focused : false, (130941 & 4096) != 0 ? uiElement2.keyShortcuts : null, (130941 & 8192) != 0 ? uiElement2.secret : false, (130941 & 16384) != 0 ? uiElement2.placeholder : null, (130941 & 32768) != 0 ? uiElement2.searchField : false, (130941 & 65536) != 0 ? uiElement2.states : null));
            listLocators = list;
            listLocators2 = list2;
            i2 = i3;
            it2 = it;
            mapEachCount = map;
        }
        ArrayList arrayList2 = arrayList;
        this.born = map2;
        LinkedHashMap<Integer, Map<String, Pair<Integer, Integer>>> linkedHashMap2 = this.centers;
        Integer numValueOf = Integer.valueOf(i);
        ArrayList<UiElement> arrayList3 = arrayList2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        for (UiElement uiElement3 : arrayList3) {
            Pair pair = TuplesKt.to(uiElement3.getRef(), TuplesKt.to(Integer.valueOf(uiElement3.getCenterX()), Integer.valueOf(uiElement3.getCenterY())));
            linkedHashMap3.put(pair.getFirst(), pair.getSecond());
        }
        linkedHashMap2.put(numValueOf, linkedHashMap3);
        while (this.centers.size() > 20) {
            LinkedHashMap<Integer, Map<String, Pair<Integer, Integer>>> linkedHashMap4 = this.centers;
            Set<Integer> setKeySet = linkedHashMap4.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap4.remove(CollectionsKt.first(setKeySet));
        }
        ModelSnapshot modelSnapshot2 = new ModelSnapshot(this.prefix + i, port, arrayList2, linkedHashMap);
        this.latest = modelSnapshot2;
        return modelSnapshot2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean next$lambda$2(List list, List list2, int i) {
        return AccuracyKt.stationary(list, list2, ((double) i) * 0.02d);
    }

    private static final boolean next$lambda$3(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    public final Resolved resolve(String ref, String snapshotId) {
        Integer intOrNull;
        int i;
        Pair<Integer, Integer> pair;
        Pair<Integer, Integer> pair2;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        ModelSnapshot modelSnapshot = this.latest;
        if (modelSnapshot == null) {
            return new Resolved.Stale(StaleCause.SnapshotUnknown);
        }
        String strRemovePrefix = StringsKt.removePrefix(snapshotId, (CharSequence) this.prefix);
        if (!StringsKt.startsWith$default(snapshotId, this.prefix, false, 2, (Object) null)) {
            strRemovePrefix = null;
        }
        if (strRemovePrefix == null || (intOrNull = StringsKt.toIntOrNull(strRemovePrefix)) == null) {
            return new Resolved.Stale(StaleCause.SnapshotUnknown);
        }
        int iIntValue = intOrNull.intValue();
        if (iIntValue < 1 || iIntValue > (i = this.count)) {
            return new Resolved.Stale(StaleCause.SnapshotUnknown);
        }
        if (iIntValue != i) {
            if (!this.centers.containsKey(Integer.valueOf(iIntValue))) {
                return new Resolved.Stale(StaleCause.SnapshotUnknown);
            }
        }
        Integer num = this.born.get(ref);
        if (num == null) {
            return new Resolved.Stale(StaleCause.RefRetired);
        }
        if (num.intValue() > iIntValue) {
            return new Resolved.Stale(StaleCause.RefNotInSnapshot);
        }
        String str = modelSnapshot.getToPort().get(ref);
        if (str == null) {
            return new Resolved.Stale(StaleCause.RefRetired);
        }
        if (iIntValue != this.count) {
            Map<String, Pair<Integer, Integer>> map = this.centers.get(Integer.valueOf(iIntValue));
            if (map == null || (pair = map.get(ref)) == null) {
                return new Resolved.Stale(StaleCause.SnapshotUnknown);
            }
            Map<String, Pair<Integer, Integer>> map2 = this.centers.get(Integer.valueOf(this.count));
            if (map2 == null || (pair2 = map2.get(ref)) == null) {
                return new Resolved.Stale(StaleCause.SnapshotUnknown);
            }
            if (Math.hypot(pair.getFirst().intValue() - pair2.getFirst().intValue(), pair.getSecond().intValue() - pair2.getSecond().intValue()) > ((double) Math.min(modelSnapshot.getPort().getWidth(), modelSnapshot.getPort().getHeight())) * 0.15d) {
                return new Resolved.Stale(StaleCause.ElementMoved);
            }
        }
        return new Resolved.Current(str, modelSnapshot.getPort().getSnapshotId(), iIntValue != this.count);
    }

    private final boolean identifiable(UiElement e) {
        String resourceId;
        return (StringsKt.isBlank(e.getName()) && ((resourceId = e.getResourceId()) == null || StringsKt.isBlank(resourceId))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String key(UiElement e) {
        String role = e.getRole();
        String name = e.getName();
        String resourceId = e.getResourceId();
        if (resourceId == null) {
            resourceId = "";
        }
        return role + "\u0000" + name + "\u0000" + resourceId;
    }

    private final double shift(ElementLocator a, ElementLocator b) {
        return Math.hypot(a.getCenterX() - b.getCenterX(), a.getCenterY() - b.getCenterY());
    }

    private final List<ElementLocator> locators(ScreenSnapshot s) {
        boolean z;
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement.getScrollable() && uiElement.getBounds().size() == 4) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<UiElement> elements2 = s.getElements();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements2, 10));
        String name = null;
        for (UiElement uiElement2 : elements2) {
            int iNormalize = ScreenPortKt.normalize(uiElement2.getCenterX(), s.getWidth());
            int iNormalize2 = ScreenPortKt.normalize(uiElement2.getCenterY(), s.getHeight());
            ArrayList arrayList4 = arrayList2;
            if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                z = false;
                break;
            }
            Iterator it = arrayList4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                UiElement uiElement3 = (UiElement) it.next();
                if (uiElement3 != uiElement2) {
                    int iIntValue = uiElement3.getBounds().get(0).intValue();
                    if (iNormalize <= uiElement3.getBounds().get(2).intValue() && iIntValue <= iNormalize) {
                        int iIntValue2 = uiElement3.getBounds().get(1).intValue();
                        if (iNormalize2 <= uiElement3.getBounds().get(3).intValue() && iIntValue2 <= iNormalize2) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            ElementLocator elementLocator = new ElementLocator(uiElement2.getRole(), uiElement2.getName(), uiElement2.getResourceId(), uiElement2.getCenterX(), uiElement2.getCenterY(), name, uiElement2.getHint(), z);
            if (!StringsKt.isBlank(uiElement2.getName())) {
                name = uiElement2.getName();
            }
            arrayList3.add(elementLocator);
        }
        return arrayList3;
    }
}
