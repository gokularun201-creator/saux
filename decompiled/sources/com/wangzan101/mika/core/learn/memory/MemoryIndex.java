package com.wangzan101.mika.core.learn.memory;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MemoryIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J2\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f0\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/MemoryIndex;", "", "items", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "<init>", "(Ljava/util/List;)V", "docs", "", "", "", "lengths", "keywordTerms", "", "search", "Lkotlin/Pair;", "", SearchIntents.EXTRA_QUERY, "limit", "includePending", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryIndex {

    @Deprecated
    public static final double B = 0.75d;

    @Deprecated
    public static final double K1 = 1.2d;

    @Deprecated
    public static final int KEYWORD_TF = 2;

    @Deprecated
    public static final int MIN_CORPUS = 50;
    private final List<Map<String, Integer>> docs;
    private final List<MemoryItem> items;
    private final List<Set<String>> keywordTerms;
    private final List<Integer> lengths;
    private static final Companion Companion = new Companion(null);
    private static final Set<String> STOP_TERMS = SetsKt.setOf((Object[]) new String[]{"帮我", "给我", "一下", "我的", "不要", "这个", "那个", "可以", "一个", "用户", "今天", "这次", "现在", "什么", "怎么", "我们", "一些", "看看"});

    public MemoryIndex(List<MemoryItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        List<MemoryItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MemoryItem memoryItem : list) {
            HashMap map = new HashMap();
            for (String str : Tokenize.terms$default(Tokenize.INSTANCE, memoryItem.getContent(), false, 2, null)) {
                final MemoryIndex$docs$1$1$1 memoryIndex$docs$1$1$1 = MemoryIndex$docs$1$1$1.INSTANCE;
                map.merge(str, 1, new BiFunction() { // from class: com.wangzan101.mika.core.learn.memory.MemoryIndex$$ExternalSyntheticLambda0
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return MemoryIndex.docs$lambda$5$lambda$1$lambda$0(memoryIndex$docs$1$1$1, obj, obj2);
                    }
                });
            }
            List<String> keywords = memoryItem.getKeywords();
            ArrayList<String> arrayList2 = new ArrayList();
            Iterator<T> it = keywords.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList2, Tokenize.terms$default(Tokenize.INSTANCE, (String) it.next(), false, 2, null));
            }
            for (String str2 : arrayList2) {
                final MemoryIndex$docs$1$3$1 memoryIndex$docs$1$3$1 = MemoryIndex$docs$1$3$1.INSTANCE;
                map.merge(str2, 2, new BiFunction() { // from class: com.wangzan101.mika.core.learn.memory.MemoryIndex$$ExternalSyntheticLambda1
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return MemoryIndex.docs$lambda$5$lambda$4$lambda$3(memoryIndex$docs$1$3$1, obj, obj2);
                    }
                });
            }
            arrayList.add(map);
        }
        ArrayList arrayList3 = arrayList;
        this.docs = arrayList3;
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(Integer.valueOf(CollectionsKt.sumOfInt(((Map) it2.next()).values())));
        }
        this.lengths = arrayList5;
        List<MemoryItem> list2 = this.items;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            List<String> keywords2 = ((MemoryItem) it3.next()).getKeywords();
            ArrayList arrayList7 = new ArrayList();
            for (String str3 : keywords2) {
                Tokenize tokenize = Tokenize.INSTANCE;
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                CollectionsKt.addAll(arrayList7, Tokenize.terms$default(tokenize, lowerCase, false, 2, null));
            }
            arrayList6.add(CollectionsKt.toSet(arrayList7));
        }
        this.keywordTerms = arrayList6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer docs$lambda$5$lambda$1$lambda$0(Function2 function2, Object obj, Object obj2) {
        return (Integer) function2.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer docs$lambda$5$lambda$4$lambda$3(Function2 function2, Object obj, Object obj2) {
        return (Integer) function2.invoke(obj, obj2);
    }

    public static /* synthetic */ List search$default(MemoryIndex memoryIndex, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return memoryIndex.search(str, i, z);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x032f A[LOOP:9: B:104:0x0329->B:106:0x032f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x02cd  */
    public final List<Pair<MemoryItem, Double>> search(String query, int limit, boolean includePending) {
        Iterator it;
        String str;
        ArrayList arrayList;
        double d;
        double dDoubleValue;
        double dDoubleValue2;
        String str2;
        LinkedHashMap linkedHashMap;
        Pair pair;
        int i;
        Intrinsics.checkNotNullParameter(query, "query");
        IntRange indices = CollectionsKt.getIndices(this.items);
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : indices) {
            int iIntValue = num.intValue();
            if (includePending || this.items.get(iIntValue).getStatus() == MemoryStatus.active) {
                arrayList2.add(num);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty() || limit <= 0) {
            return CollectionsKt.emptyList();
        }
        double dMax = Math.max(arrayList3.size(), 50);
        ArrayList arrayList4 = arrayList3;
        Iterator it2 = arrayList4.iterator();
        int iIntValue2 = 0;
        while (it2.hasNext()) {
            iIntValue2 += this.lengths.get(((Number) it2.next()).intValue()).intValue();
        }
        double size = ((double) iIntValue2) / ((double) arrayList3.size());
        String lowerCase = query.toLowerCase(Locale.ROOT);
        String str3 = "toLowerCase(...)";
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listDistinct = CollectionsKt.distinct(Tokenize.INSTANCE.terms(lowerCase, true));
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : listDistinct) {
            if (!STOP_TERMS.contains((String) obj)) {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList6 = arrayList5;
        if (arrayList6.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList7 = arrayList6;
        Set set = CollectionsKt.toSet(arrayList7);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList7, 10)), 16));
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            String str4 = (String) next;
            Iterator it4 = it3;
            if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                i = 0;
            } else {
                Iterator it5 = arrayList4.iterator();
                i = 0;
                while (it5.hasNext()) {
                    Iterator it6 = it5;
                    if (this.docs.get(((Number) it5.next()).intValue()).containsKey(str4) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                    it5 = it6;
                }
            }
            linkedHashMap3.put(next, Integer.valueOf(i));
            it3 = it4;
        }
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap4.size()));
        Iterator it7 = linkedHashMap4.entrySet().iterator();
        while (it7.hasNext()) {
            Map.Entry entry = (Map.Entry) it7.next();
            Object key = entry.getKey();
            double dIntValue = ((Number) entry.getValue()).intValue();
            linkedHashMap5.put(key, Double.valueOf(Math.log(((double) 1) + (((dMax - dIntValue) + 0.5d) / (dIntValue + 0.5d)))));
            it7 = it7;
            size = size;
        }
        double d2 = size;
        ArrayList arrayList8 = new ArrayList();
        Iterator it8 = arrayList4.iterator();
        while (it8.hasNext()) {
            int iIntValue3 = ((Number) it8.next()).intValue();
            Map<String, Integer> map = this.docs.get(iIntValue3);
            ArrayList arrayList9 = new ArrayList();
            for (Object obj2 : arrayList7) {
                if (map.containsKey((String) obj2)) {
                    arrayList9.add(obj2);
                }
            }
            ArrayList arrayList10 = arrayList9;
            if (arrayList10.isEmpty()) {
                str2 = lowerCase;
                linkedHashMap = linkedHashMap5;
                it = it8;
                str = str3;
                arrayList = arrayList7;
                d = d2;
                pair = null;
            } else {
                ArrayList<String> arrayList11 = arrayList10;
                Tokenize tokenize = Tokenize.INSTANCE;
                ArrayList arrayList12 = new ArrayList();
                for (Object obj3 : arrayList11) {
                    Iterator it9 = it8;
                    if (!tokenize.isUnigram$core((String) obj3)) {
                        arrayList12.add(obj3);
                    }
                    it8 = it9;
                }
                it = it8;
                ArrayList arrayList13 = arrayList12;
                List<String> keywords = this.items.get(iIntValue3).getKeywords();
                if ((keywords instanceof Collection) && keywords.isEmpty()) {
                    str = str3;
                    arrayList = arrayList7;
                    if (arrayList13.size() < 2) {
                        if (arrayList13.size() == 1) {
                        }
                        str2 = lowerCase;
                        linkedHashMap = linkedHashMap5;
                        pair = null;
                        d = d2;
                    }
                    d = d2;
                    dDoubleValue = (((this.lengths.get(iIntValue3).doubleValue() * 0.75d) / RangesKt.coerceAtLeast(d, 1.0d)) + 0.25d) * 1.2d;
                    dDoubleValue2 = 0.0d;
                    for (String str5 : arrayList11) {
                        String str6 = lowerCase;
                        double dIntValue2 = ((Number) MapsKt.getValue(map, str5)).intValue();
                        dDoubleValue2 += ((((Number) MapsKt.getValue(linkedHashMap5, str5)).doubleValue() * dIntValue2) * 2.2d) / (dIntValue2 + dDoubleValue);
                        linkedHashMap5 = linkedHashMap5;
                        lowerCase = str6;
                    }
                    str2 = lowerCase;
                    linkedHashMap = linkedHashMap5;
                    pair = TuplesKt.to(this.items.get(iIntValue3), Double.valueOf(dDoubleValue2));
                } else {
                    Iterator it10 = keywords.iterator();
                    while (true) {
                        if (it10.hasNext()) {
                            String lowerCase2 = ((String) it10.next()).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, str3);
                            Iterator it11 = it10;
                            str = str3;
                            List listTerms$default = Tokenize.terms$default(Tokenize.INSTANCE, lowerCase2, false, 2, null);
                            arrayList = arrayList7;
                            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                                if (!listTerms$default.isEmpty()) {
                                    List list = listTerms$default;
                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                        Iterator it12 = list.iterator();
                                        while (true) {
                                            if (it12.hasNext()) {
                                                if (!set.contains((String) it12.next())) {
                                                }
                                            }
                                        }
                                    }
                                }
                                str3 = str;
                                arrayList7 = arrayList;
                                it10 = it11;
                            }
                        } else {
                            str = str3;
                            arrayList = arrayList7;
                            if (arrayList13.size() < 2) {
                                if (arrayList13.size() == 1 || ((Number) MapsKt.getValue(linkedHashMap4, CollectionsKt.single((List) arrayList13))).intValue() != 1 || !this.keywordTerms.get(iIntValue3).contains(CollectionsKt.single((List) arrayList13))) {
                                    str2 = lowerCase;
                                    linkedHashMap = linkedHashMap5;
                                    pair = null;
                                    d = d2;
                                }
                            }
                            d = d2;
                            dDoubleValue = (((this.lengths.get(iIntValue3).doubleValue() * 0.75d) / RangesKt.coerceAtLeast(d, 1.0d)) + 0.25d) * 1.2d;
                            dDoubleValue2 = 0.0d;
                            while (r9.hasNext()) {
                                String str7 = lowerCase;
                                double dIntValue3 = ((Number) MapsKt.getValue(map, str5)).intValue();
                                dDoubleValue2 += ((((Number) MapsKt.getValue(linkedHashMap5, str5)).doubleValue() * dIntValue3) * 2.2d) / (dIntValue3 + dDoubleValue);
                                linkedHashMap5 = linkedHashMap5;
                                lowerCase = str7;
                            }
                            str2 = lowerCase;
                            linkedHashMap = linkedHashMap5;
                            pair = TuplesKt.to(this.items.get(iIntValue3), Double.valueOf(dDoubleValue2));
                        }
                        d = d2;
                        dDoubleValue = (((this.lengths.get(iIntValue3).doubleValue() * 0.75d) / RangesKt.coerceAtLeast(d, 1.0d)) + 0.25d) * 1.2d;
                        dDoubleValue2 = 0.0d;
                        while (r9.hasNext()) {
                            String str8 = lowerCase;
                            double dIntValue4 = ((Number) MapsKt.getValue(map, str5)).intValue();
                            dDoubleValue2 += ((((Number) MapsKt.getValue(linkedHashMap5, str5)).doubleValue() * dIntValue4) * 2.2d) / (dIntValue4 + dDoubleValue);
                            linkedHashMap5 = linkedHashMap5;
                            lowerCase = str8;
                        }
                        str2 = lowerCase;
                        linkedHashMap = linkedHashMap5;
                        pair = TuplesKt.to(this.items.get(iIntValue3), Double.valueOf(dDoubleValue2));
                    }
                }
            }
            if (pair != null) {
                arrayList8.add(pair);
            }
            d2 = d;
            linkedHashMap5 = linkedHashMap;
            arrayList7 = arrayList;
            lowerCase = str2;
            str3 = str;
            arrayList8 = arrayList8;
            it8 = it;
        }
        return CollectionsKt.take(CollectionsKt.sortedWith(arrayList8, new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.MemoryIndex$search$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) ((Pair) t2).getSecond(), (Double) ((Pair) t).getSecond());
            }
        }), limit);
    }

    /* JADX INFO: compiled from: MemoryIndex.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/MemoryIndex$Companion;", "", "<init>", "()V", "K1", "", "B", "KEYWORD_TF", "", "MIN_CORPUS", "STOP_TERMS", "", "", "getSTOP_TERMS", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getSTOP_TERMS() {
            return MemoryIndex.STOP_TERMS;
        }
    }
}
