package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.calls.CallPolicy;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenMapRender.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bJ,\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/ScreenMapRender;", "", "<init>", "()V", "renderPosition", "", "graph", "Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", "currentId", "renderMapFor", "skeletonTexts", "", "renderMap", "maxScreens", "", "maxChars", "label", "node", "Lcom/wangzan101/mika/core/screen/map/ScreenNode;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenMapRender {
    public static final ScreenMapRender INSTANCE = new ScreenMapRender();

    private ScreenMapRender() {
    }

    public final String renderPosition(ScreenGraph graph, String currentId) {
        ScreenNode screenNode;
        Intrinsics.checkNotNullParameter(graph, "graph");
        return (currentId == null || (screenNode = graph.getNodes().get(currentId)) == null) ? "" : "你现在在「" + label(screenNode) + "」屏";
    }

    public final String renderMapFor(ScreenGraph graph, Set<String> skeletonTexts) {
        if (graph == null || graph.getNodes().isEmpty() || skeletonTexts == null) {
            return null;
        }
        Recognition recognitionIdentify$default = ScreenRecognizer.identify$default(ScreenRecognizer.INSTANCE, skeletonTexts, graph.nodes(), 0.0d, 4, null);
        return renderMap$default(this, graph, recognitionIdentify$default != null ? recognitionIdentify$default.getId() : null, 0, 0, 12, null);
    }

    public static /* synthetic */ String renderMap$default(ScreenMapRender screenMapRender, ScreenGraph screenGraph, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 12;
        }
        if ((i3 & 8) != 0) {
            i2 = CallPolicy.MAX_PROMPT_CHARS;
        }
        return screenMapRender.renderMap(screenGraph, str, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0117  */
    /* JADX WARN: Code duplicated, block: B:32:0x011d  */
    public final String renderMap(ScreenGraph graph, String currentId, int maxScreens, int maxChars) {
        String to;
        Intrinsics.checkNotNullParameter(graph, "graph");
        if (graph.getNodes().isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        List listSortedWith = CollectionsKt.sortedWith(graph.getNodes().values(), new Comparator() { // from class: com.wangzan101.mika.core.screen.map.ScreenMapRender$renderMap$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(ScreenMapRender.INSTANCE.label((ScreenNode) t), ScreenMapRender.INSTANCE.label((ScreenNode) t2));
            }
        });
        arrayList.add("屏（" + listSortedWith.size() + "）：" + CollectionsKt.joinToString$default(CollectionsKt.take(listSortedWith, maxScreens), LearnBuffer.LINE_BREAK, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.screen.map.ScreenMapRender$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenMapRender.renderMap$lambda$2((ScreenNode) obj);
            }
        }, 30, null));
        ScreenNode screenNode = currentId != null ? graph.getNodes().get(currentId) : null;
        if (screenNode != null) {
            arrayList.add("现在在「" + label(screenNode) + "」屏");
            Collection<Transition> collectionValues = screenNode.getTransitions().values();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : collectionValues) {
                Transition transition = (Transition) obj;
                if (transition.getTo() != null && !Intrinsics.areEqual(transition.getTo(), currentId)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList<Transition> arrayList3 = arrayList2;
            if (!arrayList3.isEmpty()) {
                arrayList.add("从这屏可走：");
                for (Transition transition2 : arrayList3) {
                    String to2 = transition2.getTo();
                    if (to2 == null) {
                        to = transition2.getTo();
                        if (to == null) {
                            to = "";
                        }
                    } else {
                        ScreenNode screenNode2 = graph.getNodes().get(to2);
                        to = screenNode2 != null ? INSTANCE.label(screenNode2) : null;
                        if (to == null) {
                            to = transition2.getTo();
                            if (to == null) {
                                to = "";
                            }
                        }
                    }
                    String target = transition2.getTarget();
                    if (target == null) {
                        target = transition2.getAction();
                    }
                    arrayList.add("  点「" + target + "」→ " + to);
                }
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
        return strJoinToString$default.length() <= maxChars ? strJoinToString$default : StringsKt.take(strJoinToString$default, maxChars);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderMap$lambda$2(ScreenNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.label(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String label(ScreenNode node) {
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.sorted(node.getAnchors().keySet()), "、", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = StringsKt.take(node.getId(), 8);
        }
        return strJoinToString$default;
    }
}
