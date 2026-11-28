package com.wangzan101.mika.core.learn.memory;

import com.wangzan101.mika.core.agent.TokenEstimate;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MemoryContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ,\u0010\u001c\u001a\u0004\u0018\u00010\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0019H\u0002J,\u0010\u001e\u001a\u0004\u0018\u00010\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0019H\u0002J8\u0010\u001f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010!\u001a\u00020\u0005H\u0002J<\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00140 2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/MemoryContext;", "", "<init>", "()V", "MAX_TOKENS", "", "FULL_MAX_TOKENS", "MAX_PINNED", "MAX_RELEVANT", "MAX_PROCEDURES", "MIN_SCORE", "", "FACTS_HEADER", "", "INFERRED", "INFERRED_MARK", "PROCEDURES_HEADER", "build", "Lcom/wangzan101/mika/core/learn/memory/MemoryBlock;", "items", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", TaskService.EXTRA_GOAL, "lastUserTurn", "rewrite", "Lkotlin/Function1;", "mode", "Lcom/wangzan101/mika/core/learn/memory/MemoryContext$Mode;", "full", "active", "fullIfFits", "ordered", "Lkotlin/Pair;", "maxProcedures", "render", "Mode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryContext {
    private static final String FACTS_HEADER = "Memories about the user (things the user told you; may be out of date; when they conflict with what the user says now, follow what they say now):";
    public static final int FULL_MAX_TOKENS = 4000;
    public static final String INFERRED = "inferred";
    private static final String INFERRED_MARK = " (your own earlier inference, saved at the user's request; the user did not say this)";
    public static final MemoryContext INSTANCE = new MemoryContext();
    public static final int MAX_PINNED = 5;
    public static final int MAX_PROCEDURES = 3;
    public static final int MAX_RELEVANT = 8;
    public static final int MAX_TOKENS = 800;
    public static final double MIN_SCORE = 0.5d;
    private static final String PROCEDURES_HEADER = "Ways of doing things the user approved (when they conflict with what the user says now, follow what they say now):";

    /* JADX INFO: compiled from: MemoryContext.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/MemoryContext$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "Relevant", "Full", "Auto", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        Relevant,
        Full,
        Auto;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String build$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private MemoryContext() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MemoryBlock build$default(MemoryContext memoryContext, List list, String str, String str2, Function1 function1, Mode mode, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.learn.memory.MemoryContext$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MemoryContext.build$lambda$0((String) obj2);
                }
            };
        }
        Function1 function2 = function1;
        if ((i & 16) != 0) {
            mode = Mode.Relevant;
        }
        return memoryContext.build(list, str, str2, function2, mode);
    }

    public final MemoryBlock build(List<MemoryItem> items, String goal, String lastUserTurn, Function1<? super String, String> rewrite, Mode mode) {
        MemoryBlock memoryBlockFullIfFits;
        MemoryBlock memoryBlockFull;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(rewrite, "rewrite");
        Intrinsics.checkNotNullParameter(mode, "mode");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (((MemoryItem) obj).getStatus() == MemoryStatus.active) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return new MemoryBlock(null, CollectionsKt.emptyList());
        }
        if (mode == Mode.Full && (memoryBlockFull = full(arrayList2, rewrite)) != null) {
            return memoryBlockFull;
        }
        if (mode == Mode.Auto && (memoryBlockFullIfFits = fullIfFits(arrayList2, rewrite)) != null) {
            return memoryBlockFullIfFits;
        }
        List<Pair> listSearch$default = MemoryIndex.search$default(new MemoryIndex(arrayList2), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{goal, lastUserTurn}), StringUtils.LF, null, null, 0, null, null, 62, null), arrayList2.size(), false, 4, null);
        List<Pair> list = listSearch$default;
        final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Pair pair : list) {
            Pair pair2 = TuplesKt.to(((MemoryItem) pair.getFirst()).getId(), pair.getSecond());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        Ref.IntRef intRef = new Ref.IntRef();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((MemoryItem) obj2).getPinned()) {
                arrayList4.add(obj2);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.MemoryContext$build$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Double d = (Double) linkedHashMap.get(((MemoryItem) t2).getId());
                Double dValueOf = Double.valueOf(0.0d);
                Double d2 = d != null ? d : dValueOf;
                Double d3 = (Double) linkedHashMap.get(((MemoryItem) t).getId());
                return ComparisonsKt.compareValues(d2, d3 != null ? d3 : dValueOf);
            }
        };
        for (MemoryItem memoryItem : CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.MemoryContext$build$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((MemoryItem) t2).getUpdatedAt()), Long.valueOf(((MemoryItem) t).getUpdatedAt()));
            }
        })) {
            if (arrayList3.size() == 5) {
                break;
            }
            if (build$procedureFits(intRef, memoryItem)) {
                if (memoryItem.getKind() == MemoryKind.procedure) {
                    intRef.element++;
                }
                arrayList3.add(memoryItem);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Pair pair3 : listSearch$default) {
            MemoryItem memoryItem2 = (MemoryItem) pair3.component1();
            if (((Number) pair3.component2()).doubleValue() < 0.5d || arrayList5.size() == 8) {
                break;
            }
            if (!memoryItem2.getPinned() && build$procedureFits(intRef, memoryItem2)) {
                if (memoryItem2.getKind() == MemoryKind.procedure) {
                    intRef.element++;
                }
                arrayList5.add(memoryItem2);
            }
        }
        List<MemoryItem> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList5));
        while (!mutableList.isEmpty()) {
            Pair<String, List<String>> pairRender = render(mutableList, rewrite);
            String strComponent1 = pairRender.component1();
            List<String> listComponent2 = pairRender.component2();
            if (TokenEstimate.INSTANCE.of(strComponent1) <= 800) {
                return new MemoryBlock(strComponent1, listComponent2);
            }
            mutableList.remove(CollectionsKt.getLastIndex(mutableList));
        }
        return new MemoryBlock(null, CollectionsKt.emptyList());
    }

    private static final boolean build$procedureFits(Ref.IntRef intRef, MemoryItem memoryItem) {
        return memoryItem.getKind() != MemoryKind.procedure || intRef.element < 3;
    }

    private final MemoryBlock full(List<MemoryItem> active, Function1<? super String, String> rewrite) {
        Pair pairOrdered$default = ordered$default(this, active, 0, 2, null);
        List list = (List) pairOrdered$default.component1();
        List list2 = (List) pairOrdered$default.component2();
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        List mutableList2 = CollectionsKt.toMutableList((Collection) list2);
        while (true) {
            List list3 = mutableList;
            if (list3.isEmpty() && mutableList2.isEmpty()) {
                return null;
            }
            Pair<String, List<String>> pairRender = render(CollectionsKt.plus((Collection) list3, (Iterable) mutableList2), rewrite);
            String strComponent1 = pairRender.component1();
            List<String> listComponent2 = pairRender.component2();
            if (TokenEstimate.INSTANCE.of(strComponent1) <= 4000) {
                return new MemoryBlock(strComponent1, listComponent2);
            }
        }
    }

    private final MemoryBlock fullIfFits(List<MemoryItem> active, Function1<? super String, String> rewrite) {
        Pair<List<MemoryItem>, List<MemoryItem>> pairOrdered = ordered(active, Integer.MAX_VALUE);
        Pair<String, List<String>> pairRender = render(CollectionsKt.plus((Collection) pairOrdered.component1(), (Iterable) pairOrdered.component2()), rewrite);
        String strComponent1 = pairRender.component1();
        List<String> listComponent2 = pairRender.component2();
        if (TokenEstimate.INSTANCE.of(strComponent1) <= 4000) {
            return new MemoryBlock(strComponent1, listComponent2);
        }
        return null;
    }

    static /* synthetic */ Pair ordered$default(MemoryContext memoryContext, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        return memoryContext.ordered(list, i);
    }

    private final Pair<List<MemoryItem>, List<MemoryItem>> ordered(List<MemoryItem> active, int maxProcedures) {
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.MemoryContext$ordered$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((MemoryItem) t2).getPinned()), Boolean.valueOf(((MemoryItem) t).getPinned()));
            }
        };
        List listSortedWith = CollectionsKt.sortedWith(active, new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.MemoryContext$ordered$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((MemoryItem) t2).getUpdatedAt()), Long.valueOf(((MemoryItem) t).getUpdatedAt()));
            }
        });
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            if (((MemoryItem) obj).getKind() != MemoryKind.procedure) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listSortedWith) {
            if (((MemoryItem) obj2).getKind() == MemoryKind.procedure) {
                arrayList3.add(obj2);
            }
        }
        return TuplesKt.to(arrayList2, CollectionsKt.take(arrayList3, maxProcedures));
    }

    private final Pair<String, List<String>> render(List<MemoryItem> items, final Function1<? super String, String> rewrite) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : items) {
            if (((MemoryItem) obj).getKind() == MemoryKind.procedure) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(FACTS_HEADER, list2), TuplesKt.to(PROCEDURES_HEADER, list)});
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listListOf) {
            if (!((Collection) ((Pair) obj2).getSecond()).isEmpty()) {
                arrayList3.add(obj2);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, "\n\n", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.memory.MemoryContext$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return MemoryContext.render$lambda$15(rewrite, (Pair) obj3);
            }
        }, 30, null);
        List listPlus = CollectionsKt.plus((Collection) list2, (Iterable) list);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            arrayList4.add(((MemoryItem) it.next()).getId());
        }
        return TuplesKt.to(strJoinToString$default, arrayList4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$15(final Function1 function1, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return ((String) pair.component1()) + StringUtils.LF + CollectionsKt.joinToString$default(CollectionsKt.withIndex((List) pair.component2()), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.memory.MemoryContext$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MemoryContext.render$lambda$15$lambda$14(function1, (IndexedValue) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$15$lambda$14(Function1 function1, IndexedValue indexedValue) {
        Intrinsics.checkNotNullParameter(indexedValue, "<destruct>");
        int index = indexedValue.getIndex();
        MemoryItem memoryItem = (MemoryItem) indexedValue.component2();
        return (index + 1) + ". " + (memoryItem.getKind() == MemoryKind.procedure ? (String) function1.invoke(memoryItem.getContent()) : memoryItem.getContent()) + (Intrinsics.areEqual(memoryItem.getSource().getType(), INFERRED) ? INFERRED_MARK : "");
    }
}
