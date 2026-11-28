package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.core.learn.replay.Anchors;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenMapMergeGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bJ.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000b¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/ScreenMapMergeGate;", "", "<init>", "()V", "wrongMerge", "", "Lkotlin/Pair;", "", "nodes", "Lcom/wangzan101/mika/core/screen/map/ScreenNode;", "labeled", "", "wrongOwner", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "graphs", "Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenMapMergeGate {
    public static final ScreenMapMergeGate INSTANCE = new ScreenMapMergeGate();

    private ScreenMapMergeGate() {
    }

    public final List<Pair<String, String>> wrongMerge(List<ScreenNode> nodes, Map<String, String> labeled) {
        Recognition recognitionIdentify$default;
        String str;
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(labeled, "labeled");
        ArrayList arrayList = new ArrayList();
        for (ScreenNode screenNode : nodes) {
            String str2 = labeled.get(screenNode.getId());
            if (str2 != null && (recognitionIdentify$default = ScreenRecognizer.identify$default(ScreenRecognizer.INSTANCE, CollectionsKt.toSet(screenNode.getAnchors().keySet()), nodes, 0.0d, 4, null)) != null && !Intrinsics.areEqual(recognitionIdentify$default.getId(), screenNode.getId()) && (str = labeled.get(recognitionIdentify$default.getId())) != null && !Intrinsics.areEqual(str2, str)) {
                arrayList.add(TuplesKt.to(screenNode.getId(), recognitionIdentify$default.getId()));
            }
        }
        return arrayList;
    }

    public final List<String> wrongOwner(List<? extends RunEvent> events, Map<String, ScreenGraph> graphs) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(graphs, "graphs");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (RunEvent runEvent : events) {
            RunEvent.ActionTarget actionTarget = runEvent instanceof RunEvent.ActionTarget ? (RunEvent.ActionTarget) runEvent : null;
            if (actionTarget != null && !actionTarget.getIncomplete()) {
                for (Anchors anchors : CollectionsKt.listOf((Object[]) new Anchors[]{actionTarget.getBefore(), actionTarget.getAfter()})) {
                    String packageName = anchors.getPackageName();
                    if (packageName != null && graphs.containsKey(packageName)) {
                        String strSignature = ScreenId.INSTANCE.signature(anchors.getTexts());
                        Object obj = linkedHashMap.get(strSignature);
                        if (obj == null) {
                            obj = (Set) new LinkedHashSet();
                            linkedHashMap.put(strSignature, obj);
                        }
                        ((Set) obj).add(packageName);
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Set) entry.getValue()).size() > 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt.sorted(linkedHashMap2.keySet());
    }
}
