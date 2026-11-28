package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.replay.Selector;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ScreenMapBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ>\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u000f0\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002J6\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u00052\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/ScreenMapBuilder;", "", "<init>", "()V", "apply", "", "", "Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", "runId", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "visitOrCreate", "Lcom/wangzan101/mika/core/screen/map/ScreenNode;", "graphs", "", KnowledgeIndex.APP, "texts", "increment", "", "anchors", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenMapBuilder {
    public final Map<String, ScreenGraph> apply(String runId, List<? extends RunEvent> events) {
        LinkedHashMap linkedHashMap;
        ScreenNode screenNodeVisitOrCreate;
        ScreenNode screenNodeVisitOrCreate2;
        TransitionEffect transitionEffect;
        Transition transitionCopy$default;
        String name;
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(events, "events");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (RunEvent runEvent : events) {
            RunEvent.ActionTarget actionTarget = runEvent instanceof RunEvent.ActionTarget ? (RunEvent.ActionTarget) runEvent : null;
            if (actionTarget != null && !actionTarget.getIncomplete()) {
                String packageName = actionTarget.getBefore().getPackageName();
                String packageName2 = actionTarget.getAfter().getPackageName();
                if (packageName != null && (screenNodeVisitOrCreate = visitOrCreate((linkedHashMap = linkedHashMap2), packageName, actionTarget.getBefore().getTexts())) != null && packageName2 != null && (screenNodeVisitOrCreate2 = visitOrCreate(linkedHashMap, packageName2, actionTarget.getAfter().getTexts())) != null) {
                    if (!Intrinsics.areEqual(packageName, packageName2)) {
                        transitionEffect = TransitionEffect.LEFT_APP;
                    } else if (Intrinsics.areEqual(screenNodeVisitOrCreate2.getId(), screenNodeVisitOrCreate.getId())) {
                        transitionEffect = actionTarget.getEffective() ? TransitionEffect.STATE_CHANGED : TransitionEffect.NONE;
                    } else {
                        transitionEffect = TransitionEffect.NAVIGATED;
                    }
                    TransitionEffect transitionEffect2 = transitionEffect;
                    String id = transitionEffect2 == TransitionEffect.LEFT_APP ? null : screenNodeVisitOrCreate2.getId();
                    String tool = actionTarget.getTool();
                    Selector target = actionTarget.getTarget();
                    Transition transition = new Transition(tool, (target == null || (name = target.getName()) == null || name.length() <= 0) ? null : name, transitionEffect2, id, 1, 0, 32, (DefaultConstructorMarker) null);
                    Map map = (Map) MapsKt.getValue(linkedHashMap, packageName);
                    ScreenNode screenNode = (ScreenNode) MapsKt.getValue(map, screenNodeVisitOrCreate.getId());
                    String strKey = transition.key();
                    Transition transition2 = screenNode.getTransitions().get(strKey);
                    String id2 = screenNodeVisitOrCreate.getId();
                    Map<String, Transition> transitions = screenNode.getTransitions();
                    if (transition2 != null && (transitionCopy$default = Transition.copy$default(transition2, null, null, null, null, transition2.getCount() + 1, 0, 47, null)) != null) {
                        transition = transitionCopy$default;
                    }
                    map.put(id2, screenNode.copy((7 & 1) != 0 ? screenNode.id : null, (7 & 2) != 0 ? screenNode.app : null, (7 & 4) != 0 ? screenNode.name : null, (7 & 8) != 0 ? screenNode.anchors : null, (7 & 16) != 0 ? screenNode.levels : null, (7 & 32) != 0 ? screenNode.transitions : MapsKt.plus(transitions, TuplesKt.to(strKey, transition)), (7 & 64) != 0 ? screenNode.visits : 0, (7 & 128) != 0 ? screenNode.status : null));
                }
            }
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap2;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap3.size()));
        Iterator<T> it = linkedHashMap3.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap4.put(entry.getKey(), new ScreenGraph((String) entry.getKey(), MapsKt.toMap((Map) entry.getValue())));
        }
        return linkedHashMap4;
    }

    private final Map<String, Integer> increment(Map<String, Integer> anchors, List<String> texts) {
        Map<String, Integer> mutableMap = MapsKt.toMutableMap(anchors);
        for (String str : texts) {
            Integer num = mutableMap.get(str);
            mutableMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        return mutableMap;
    }

    private final ScreenNode visitOrCreate(Map<String, Map<String, ScreenNode>> graphs, String app, List<String> texts) {
        LinkedHashMap linkedHashMap = graphs.get(app);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            graphs.put(app, linkedHashMap);
        }
        Map<String, ScreenNode> map = linkedHashMap;
        String strOf = ScreenId.INSTANCE.of(app, ScreenId.INSTANCE.signature(texts));
        ScreenNode screenNode = map.get(strOf);
        if (screenNode != null) {
            ScreenNode screenNodeCopy = screenNode.copy((7 & 1) != 0 ? screenNode.id : null, (7 & 2) != 0 ? screenNode.app : null, (7 & 4) != 0 ? screenNode.name : null, (7 & 8) != 0 ? screenNode.anchors : increment(screenNode.getAnchors(), texts), (7 & 16) != 0 ? screenNode.levels : null, (7 & 32) != 0 ? screenNode.transitions : null, (7 & 64) != 0 ? screenNode.visits : screenNode.getVisits() + 1, (7 & 128) != 0 ? screenNode.status : "confirmed");
            map.put(strOf, screenNodeCopy);
            return screenNodeCopy;
        }
        List<String> list = texts;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap2.put(obj, 1);
        }
        ScreenNode screenNode2 = new ScreenNode(strOf, app, (String) null, linkedHashMap2, (Map) null, (Map) null, 1, "provisional", 52, (DefaultConstructorMarker) null);
        map.put(strOf, screenNode2);
        return screenNode2;
    }
}
