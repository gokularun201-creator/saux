package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenRecognizer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/ScreenRecognizer;", "", "<init>", "()V", "identify", "Lcom/wangzan101/mika/core/screen/map/Recognition;", "texts", "", "", "nodes", "", "Lcom/wangzan101/mika/core/screen/map/ScreenNode;", "confidenceMin", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenRecognizer {
    public static final ScreenRecognizer INSTANCE = new ScreenRecognizer();

    private ScreenRecognizer() {
    }

    public static /* synthetic */ Recognition identify$default(ScreenRecognizer screenRecognizer, Set set, List list, double d, int i, Object obj) {
        if ((i & 4) != 0) {
            d = 0.5d;
        }
        return screenRecognizer.identify(set, list, d);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0112  */
    public final Recognition identify(Set<String> texts, List<ScreenNode> nodes, double confidenceMin) {
        Iterator<ScreenNode> it;
        Set<String> texts2 = texts;
        Intrinsics.checkNotNullParameter(texts2, "texts");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        if (nodes.isEmpty() || texts.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = nodes.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((ScreenNode) it2.next()).getAnchors().keySet());
        }
        final ArrayList arrayList2 = arrayList;
        Map mapEachCount = GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.wangzan101.mika.core.screen.map.ScreenRecognizer$identify$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return arrayList2.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                return element;
            }
        });
        LinkedHashSet linkedHashSetEmptySet = SetsKt.emptySet();
        Iterator<ScreenNode> it3 = nodes.iterator();
        double d = -1.0d;
        int size = 0;
        ScreenNode screenNode = null;
        while (it3.hasNext()) {
            ScreenNode next = it3.next();
            if (next.getAnchors().isEmpty()) {
                it = it3;
            } else {
                Set<String> setKeySet = next.getAnchors().keySet();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj : setKeySet) {
                    if (texts2.contains((String) obj)) {
                        linkedHashSet.add(obj);
                    }
                }
                LinkedHashSet linkedHashSet2 = linkedHashSet;
                if (linkedHashSet2.isEmpty()) {
                    it = it3;
                } else {
                    double size2 = ((double) linkedHashSet2.size()) / ((double) next.getAnchors().size());
                    Iterator it4 = linkedHashSet2.iterator();
                    double dMax = 0.0d;
                    while (it4.hasNext()) {
                        Integer num = (Integer) mapEachCount.get((String) it4.next());
                        dMax += 1.0d / ((double) Math.max(1, num != null ? num.intValue() : 1));
                        it3 = it3;
                    }
                    it = it3;
                    double size3 = size2 * (dMax / ((double) linkedHashSet2.size()));
                    if (size3 > d || (size3 == d && linkedHashSet2.size() > size)) {
                        linkedHashSetEmptySet = linkedHashSet2;
                        size = linkedHashSet2.size();
                        d = size3;
                        screenNode = next;
                    }
                }
            }
            texts2 = texts;
            it3 = it;
        }
        if (screenNode != null && d >= confidenceMin) {
            return new Recognition(screenNode.getId(), d, linkedHashSetEmptySet);
        }
        return null;
    }
}
