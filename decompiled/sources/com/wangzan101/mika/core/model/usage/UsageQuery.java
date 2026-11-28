package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013J\"\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017J\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/model/usage/UsageQuery;", "", "<init>", "()V", "HOUR_MS", "", "MAX_DAILY_BARS", "", "report", "Lcom/wangzan101/mika/core/model/usage/UsageReport;", "snapshot", "Lcom/wangzan101/mika/core/model/usage/UsageSnapshot;", "range", "Lcom/wangzan101/mika/core/model/usage/UsageRange;", MainScreenWatch.KEY_NOW, "Ljava/time/Instant;", "zone", "Ljava/time/ZoneId;", "live", "", "", "days", "Lkotlin/Pair;", "Ljava/time/LocalDate;", "today", "add", "Lcom/wangzan101/mika/core/model/usage/UsageTotals;", "o", "share", "", "part", "whole", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageQuery {
    private static final long HOUR_MS = 3600000;
    public static final UsageQuery INSTANCE = new UsageQuery();
    public static final int MAX_DAILY_BARS = 45;

    private UsageQuery() {
    }

    public final UsageReport report(UsageSnapshot snapshot, UsageRange range, Instant now, final ZoneId zone, Map<String, String> live) {
        ArrayList arrayList;
        ArrayList arrayList2;
        UsageStep usageStep;
        Function1 function1;
        LocalDate localDate;
        int iIntValue;
        Iterator it;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(live, "live");
        long jFloorDiv = Math.floorDiv(now.toEpochMilli(), 3600000L);
        LocalDate localDate2 = now.atZone(zone).toLocalDate();
        if (Intrinsics.areEqual(range, UsageRange.Last24Hours.INSTANCE)) {
            final long j = jFloorDiv - ((long) 23);
            usageStep = UsageStep.Hour;
            IntRange intRangeUntil = RangesKt.until(0, 24);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                arrayList3.add(LocalDateTime.ofInstant(Instant.ofEpochMilli((((long) ((IntIterator) it2).nextInt()) + j) * 3600000), zone));
            }
            arrayList = arrayList3;
            ArrayList<LocalDateTime> arrayList4 = arrayList;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            for (LocalDateTime localDateTime : arrayList4) {
                arrayList5.add(null);
            }
            arrayList2 = arrayList5;
            function1 = new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UsageQuery.report$lambda$3(j, ((Long) obj).longValue());
                }
            };
        } else {
            if (!(range instanceof UsageRange.LastDays) && !(range instanceof UsageRange.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNull(localDate2);
            Pair<LocalDate, LocalDate> pairDays = days(range, localDate2);
            final LocalDate localDateComponent1 = pairDays.component1();
            final LocalDate localDateComponent2 = pairDays.component2();
            int iBetween = ((int) ChronoUnit.DAYS.between(localDateComponent1, localDateComponent2)) + 1;
            final int i = iBetween > 45 ? 7 : 1;
            UsageStep usageStep2 = i == 7 ? UsageStep.Week : UsageStep.Day;
            int i2 = ((iBetween + i) - 1) / i;
            IntRange intRangeUntil2 = RangesKt.until(0, i2);
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
            for (Iterator<Integer> it3 = intRangeUntil2.iterator(); it3.hasNext(); it3 = it3) {
                arrayList6.add(localDateComponent1.plusDays(((long) ((IntIterator) it3).nextInt()) * ((long) i)).atStartOfDay());
            }
            arrayList = arrayList6;
            IntRange intRangeUntil3 = RangesKt.until(0, i2);
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
            Iterator<Integer> it4 = intRangeUntil3.iterator();
            while (it4.hasNext()) {
                int iNextInt = ((IntIterator) it4).nextInt();
                if (i == 1) {
                    localDate = null;
                } else {
                    LocalDate localDatePlusDays = localDateComponent1.plusDays((((long) iNextInt) * 7) + ((long) 6));
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                    localDate = (LocalDate) ComparisonsKt.minOf(localDatePlusDays, localDateComponent2);
                    arrayList7 = arrayList7;
                }
                arrayList7.add(localDate);
            }
            Function1 function2 = new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UsageQuery.report$lambda$6(zone, localDateComponent1, localDateComponent2, i, ((Long) obj).longValue());
                }
            };
            arrayList2 = arrayList7;
            usageStep = usageStep2;
            function1 = function2;
        }
        long[] jArr = new long[arrayList.size()];
        int size = arrayList.size();
        ArrayList arrayList8 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList8.add(new HashMap());
        }
        ArrayList arrayList9 = arrayList8;
        HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        UsageTotals usageTotals = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
        for (UsageRow usageRow : snapshot.getRows()) {
            String providerId = usageRow.getKey().getProviderId();
            Long lValueOf = Long.valueOf(usageRow.getHour());
            final AnonymousClass7 anonymousClass7 = AnonymousClass7.INSTANCE;
            map2.merge(providerId, lValueOf, new BiFunction() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$$ExternalSyntheticLambda2
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return UsageQuery.report$lambda$8(anonymousClass7, obj, obj2);
                }
            });
            Integer num = (Integer) function1.invoke(Long.valueOf(usageRow.getHour()));
            if (num != null) {
                int iIntValue2 = num.intValue();
                long input = usageRow.getCounts().getInput() + usageRow.getCounts().getOutput();
                jArr[iIntValue2] = jArr[iIntValue2] + input;
                if (input > 0) {
                    HashMap map3 = (HashMap) arrayList9.get(iIntValue2);
                    String providerId2 = usageRow.getKey().getProviderId();
                    Long lValueOf2 = Long.valueOf(input);
                    final AnonymousClass8 anonymousClass8 = AnonymousClass8.INSTANCE;
                    map3.merge(providerId2, lValueOf2, new BiFunction() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$$ExternalSyntheticLambda3
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            return UsageQuery.report$lambda$9(anonymousClass8, obj, obj2);
                        }
                    });
                }
                HashMap map4 = map;
                UsageKey key = usageRow.getKey();
                UsageTotals usageTotals2 = (UsageTotals) map.get(usageRow.getKey());
                if (usageTotals2 == null) {
                    usageTotals2 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
                }
                map4.put(key, usageTotals2.plus(usageRow.getCounts()));
                usageTotals = usageTotals.plus(usageRow.getCounts());
                function1 = function1;
            }
        }
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(live.keySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
        for (IndexedValue indexedValue : iterableWithIndex) {
            Pair pair = TuplesKt.to((String) indexedValue.component2(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Set setKeySet = map2.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList10 = new ArrayList();
        for (Object obj : setKeySet) {
            if (!live.containsKey((String) obj)) {
                arrayList10.add(obj);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) MapsKt.getValue(map2, (String) t), (Comparable) MapsKt.getValue(map2, (String) t2));
            }
        };
        Iterable<IndexedValue> iterableWithIndex2 = CollectionsKt.withIndex(CollectionsKt.sortedWith(arrayList10, new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues((String) t, (String) t2);
            }
        }));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex2, 10)), 16));
        for (IndexedValue indexedValue2 : iterableWithIndex2) {
            Pair pair2 = TuplesKt.to((String) indexedValue2.component2(), Integer.valueOf(live.size() + indexedValue2.getIndex()));
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
        }
        Set setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj2 : setEntrySet) {
            String providerId3 = ((UsageKey) ((Map.Entry) obj2).getKey()).getProviderId();
            Object obj3 = linkedHashMap3.get(providerId3);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap3.put(providerId3, obj3);
            }
            ((List) obj3).add(obj2);
        }
        ArrayList arrayList11 = new ArrayList(linkedHashMap3.size());
        Iterator it5 = linkedHashMap3.entrySet().iterator();
        while (it5.hasNext()) {
            Map.Entry entry = (Map.Entry) it5.next();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Object obj4 : list) {
                String model = ((UsageKey) ((Map.Entry) obj4).getKey()).getModel();
                Object obj5 = linkedHashMap4.get(model);
                if (obj5 == null) {
                    ArrayList arrayList12 = new ArrayList();
                    linkedHashMap4.put(model, arrayList12);
                    obj5 = arrayList12;
                }
                ((List) obj5).add(obj4);
                it5 = it5;
            }
            Iterator it6 = it5;
            ArrayList arrayList13 = new ArrayList(linkedHashMap4.size());
            Iterator it7 = linkedHashMap4.entrySet().iterator();
            while (it7.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it7.next();
                String str2 = (String) entry2.getKey();
                List list2 = (List) entry2.getValue();
                UsageTotals usageTotals3 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
                Iterator it8 = list2.iterator();
                while (true) {
                    it = it7;
                    if (!it8.hasNext()) {
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it8.next();
                    UsageStep usageStep3 = usageStep;
                    UsageQuery usageQuery = INSTANCE;
                    ArrayList arrayList14 = arrayList2;
                    Object value = entry3.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    usageTotals3 = usageQuery.add(usageTotals3, (UsageTotals) value);
                    it7 = it;
                    usageStep = usageStep3;
                    arrayList2 = arrayList14;
                }
                UsageStep usageStep4 = usageStep;
                ArrayList arrayList15 = arrayList2;
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                Iterator it9 = list2.iterator();
                while (it9.hasNext()) {
                    Object next = it9.next();
                    Iterator it10 = it9;
                    UsagePurpose purpose = ((UsageKey) ((Map.Entry) next).getKey()).getPurpose();
                    Object obj6 = linkedHashMap5.get(purpose);
                    if (obj6 == null) {
                        ArrayList arrayList16 = new ArrayList();
                        linkedHashMap5.put(purpose, arrayList16);
                        obj6 = arrayList16;
                    }
                    ((List) obj6).add(next);
                    it9 = it10;
                    arrayList9 = arrayList9;
                }
                ArrayList arrayList17 = arrayList9;
                ArrayList arrayList18 = new ArrayList(linkedHashMap5.size());
                Iterator it11 = linkedHashMap5.entrySet().iterator();
                while (it11.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it11.next();
                    UsagePurpose usagePurpose = (UsagePurpose) entry4.getKey();
                    List list3 = (List) entry4.getValue();
                    UsageTotals usageTotals4 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
                    Iterator it12 = list3.iterator();
                    Iterator it13 = it11;
                    UsageTotals usageTotalsAdd = usageTotals4;
                    while (it12.hasNext()) {
                        Map.Entry entry5 = (Map.Entry) it12.next();
                        Iterator it14 = it12;
                        UsageQuery usageQuery2 = INSTANCE;
                        long[] jArr2 = jArr;
                        Object value2 = entry5.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                        usageTotalsAdd = usageQuery2.add(usageTotalsAdd, (UsageTotals) value2);
                        it12 = it14;
                        jArr = jArr2;
                    }
                    arrayList18.add(TuplesKt.to(usagePurpose, usageTotalsAdd));
                    it11 = it13;
                }
                long[] jArr3 = jArr;
                final Comparator comparator2 = new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$lambda$31$lambda$25$$inlined$compareByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((UsageTotals) ((Pair) t2).getSecond()).getTokens()), Long.valueOf(((UsageTotals) ((Pair) t).getSecond()).getTokens()));
                    }
                };
                final Comparator comparator3 = new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$lambda$31$lambda$25$$inlined$thenByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int iCompare = comparator2.compare(t, t2);
                        return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((UsageTotals) ((Pair) t2).getSecond()).getCalls()), Long.valueOf(((UsageTotals) ((Pair) t).getSecond()).getCalls()));
                    }
                };
                List listSortedWith = CollectionsKt.sortedWith(arrayList18, new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$lambda$31$lambda$25$$inlined$thenBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int iCompare = comparator3.compare(t, t2);
                        return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((UsagePurpose) ((Pair) t).getFirst()).ordinal()), Integer.valueOf(((UsagePurpose) ((Pair) t2).getFirst()).ordinal()));
                    }
                });
                ArrayList arrayList19 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it15 = listSortedWith.iterator();
                while (it15.hasNext()) {
                    Pair pair3 = (Pair) it15.next();
                    UsagePurpose usagePurpose2 = (UsagePurpose) pair3.component1();
                    UsageTotals usageTotals5 = (UsageTotals) pair3.component2();
                    arrayList19.add(new PurposeUsage(usagePurpose2, usageTotals5, INSTANCE.share(usageTotals5, usageTotals3)));
                    it15 = it15;
                    linkedHashMap2 = linkedHashMap2;
                }
                arrayList13.add(new Triple(str2, usageTotals3, arrayList19));
                it7 = it;
                usageStep = usageStep4;
                arrayList2 = arrayList15;
                arrayList9 = arrayList17;
                jArr = jArr3;
            }
            UsageStep usageStep5 = usageStep;
            LinkedHashMap linkedHashMap6 = linkedHashMap2;
            ArrayList arrayList20 = arrayList2;
            long[] jArr4 = jArr;
            ArrayList arrayList21 = arrayList9;
            ArrayList arrayList22 = arrayList13;
            UsageTotals usageTotals6 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
            Iterator it16 = arrayList22.iterator();
            while (it16.hasNext()) {
                usageTotals6 = INSTANCE.add(usageTotals6, (UsageTotals) ((Triple) it16.next()).getSecond());
            }
            final Comparator comparator4 = new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$lambda$31$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((UsageTotals) ((Triple) t2).getSecond()).getTokens()), Long.valueOf(((UsageTotals) ((Triple) t).getSecond()).getTokens()));
                }
            };
            final Comparator comparator5 = new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$lambda$31$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator4.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((UsageTotals) ((Triple) t2).getSecond()).getCalls()), Long.valueOf(((UsageTotals) ((Triple) t).getSecond()).getCalls()));
                }
            };
            List<Triple> listSortedWith2 = CollectionsKt.sortedWith(arrayList22, new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$lambda$31$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator5.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues((Comparable) ((Triple) t).getFirst(), (Comparable) ((Triple) t2).getFirst());
                }
            });
            ArrayList arrayList23 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
            for (Triple triple : listSortedWith2) {
                String str3 = (String) triple.component1();
                UsageTotals usageTotals7 = (UsageTotals) triple.component2();
                arrayList23.add(new ModelUsage(str3, usageTotals7, INSTANCE.share(usageTotals7, usageTotals6), (List) triple.component3()));
            }
            ArrayList arrayList24 = arrayList23;
            String str4 = live.get(str);
            String str5 = (str4 == null && (str4 = snapshot.getProviderNames().get(str)) == null) ? str : str4;
            boolean z = !live.containsKey(str);
            double dShare = INSTANCE.share(usageTotals6, usageTotals);
            Integer num2 = (Integer) linkedHashMap.get(str);
            if (num2 != null) {
                iIntValue = num2.intValue();
                linkedHashMap2 = linkedHashMap6;
            } else {
                linkedHashMap2 = linkedHashMap6;
                iIntValue = ((Number) MapsKt.getValue(linkedHashMap2, str)).intValue();
            }
            arrayList11.add(new ProviderUsage(str, str5, z, usageTotals6, dShare, arrayList24, iIntValue));
            it5 = it6;
            usageStep = usageStep5;
            arrayList2 = arrayList20;
            arrayList9 = arrayList21;
            jArr = jArr4;
        }
        UsageStep usageStep6 = usageStep;
        ArrayList arrayList25 = arrayList2;
        long[] jArr5 = jArr;
        ArrayList arrayList26 = arrayList9;
        final Comparator comparator6 = new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((ProviderUsage) t2).getTotals().getTokens()), Long.valueOf(((ProviderUsage) t).getTotals().getTokens()));
            }
        };
        final Comparator comparator7 = new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator6.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((ProviderUsage) t2).getTotals().getCalls()), Long.valueOf(((ProviderUsage) t).getTotals().getCalls()));
            }
        };
        List listSortedWith3 = CollectionsKt.sortedWith(arrayList11, new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageQuery$report$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator7.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((ProviderUsage) t).getOrder()), Integer.valueOf(((ProviderUsage) t2).getOrder()));
            }
        });
        IntRange indices = CollectionsKt.getIndices(arrayList);
        ArrayList arrayList27 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it17 = indices.iterator();
        while (it17.hasNext()) {
            int iNextInt2 = ((IntIterator) it17).nextInt();
            arrayList27.add(new UsageBucket((LocalDateTime) arrayList.get(iNextInt2), jArr5[iNextInt2], (Map) arrayList26.get(iNextInt2), (LocalDate) arrayList25.get(iNextInt2)));
        }
        return new UsageReport(range, usageStep6, usageTotals, arrayList27, listSortedWith3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer report$lambda$3(long j, long j2) {
        Long lValueOf = Long.valueOf(j2 - j);
        long jLongValue = lValueOf.longValue();
        if (0 > jLongValue || jLongValue >= 24) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return Integer.valueOf((int) lValueOf.longValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer report$lambda$6(ZoneId zoneId, LocalDate localDate, LocalDate localDate2, int i, long j) {
        LocalDate localDate3 = Instant.ofEpochMilli(j * 3600000).atZone(zoneId).toLocalDate();
        if (localDate3.compareTo((ChronoLocalDate) localDate) < 0 || localDate3.compareTo((ChronoLocalDate) localDate2) > 0) {
            return null;
        }
        return Integer.valueOf(((int) ChronoUnit.DAYS.between(localDate, localDate3)) / i);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.UsageQuery$report$7, reason: invalid class name */
    /* JADX INFO: compiled from: UsageQuery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function2<Long, Long, Long> {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        AnonymousClass7() {
            super(2, ComparisonsKt.class, "minOf", "minOf(JJ)J", 1);
        }

        public final Long invoke(long j, long j2) {
            return Long.valueOf(Math.min(j, j2));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Long invoke(Long l, Long l2) {
            return invoke(l.longValue(), l2.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long report$lambda$8(Function2 function2, Object obj, Object obj2) {
        return (Long) function2.invoke(obj, obj2);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.UsageQuery$report$8, reason: invalid class name */
    /* JADX INFO: compiled from: UsageQuery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements Function2<Long, Long, Long> {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        AnonymousClass8() {
            super(2, Long.TYPE, "plus", "plus(J)J", 0);
        }

        public final Long invoke(long j, long j2) {
            return Long.valueOf(j + j2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Long invoke(Long l, Long l2) {
            return invoke(l.longValue(), l2.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long report$lambda$9(Function2 function2, Object obj, Object obj2) {
        return (Long) function2.invoke(obj, obj2);
    }

    public final Pair<LocalDate, LocalDate> days(UsageRange range, LocalDate today) {
        LocalDate to;
        LocalDate from;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(today, "today");
        if (range instanceof UsageRange.LastDays) {
            return TuplesKt.to(today.minusDays(((long) RangesKt.coerceAtLeast(((UsageRange.LastDays) range).getDays(), 1)) - 1), today);
        }
        if (!(range instanceof UsageRange.Custom)) {
            if (Intrinsics.areEqual(range, UsageRange.Last24Hours.INSTANCE)) {
                return TuplesKt.to(today.minusDays(1L), today);
            }
            throw new NoWhenBranchMatchedException();
        }
        UsageRange.Custom custom = (UsageRange.Custom) range;
        if (custom.getFrom().compareTo((ChronoLocalDate) custom.getTo()) <= 0) {
            to = custom.getFrom();
            from = custom.getTo();
        } else {
            to = custom.getTo();
            from = custom.getFrom();
        }
        return TuplesKt.to(to, from);
    }

    private final UsageTotals add(UsageTotals usageTotals, UsageTotals usageTotals2) {
        return new UsageTotals(usageTotals.getInput() + usageTotals2.getInput(), usageTotals.getOutput() + usageTotals2.getOutput(), usageTotals.getCached() + usageTotals2.getCached(), usageTotals.getCalls() + usageTotals2.getCalls(), usageTotals.getCallsWithoutUsage() + usageTotals2.getCallsWithoutUsage());
    }

    private final double share(UsageTotals part, UsageTotals whole) {
        if (whole.getTokens() <= 0) {
            return 0.0d;
        }
        return part.getTokens() / whole.getTokens();
    }
}
