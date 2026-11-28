package com.wangzan101.mika.export;

import com.wangzan101.mika.core.export.ToolStep;
import com.wangzan101.mika.core.run.record.RunEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RunEventToolSteps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/export/RunEventToolSteps;", "", "<init>", "()V", "of", "", "Lcom/wangzan101/mika/core/export/ToolStep;", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunEventToolSteps {
    public static final int $stable = 0;
    public static final RunEventToolSteps INSTANCE = new RunEventToolSteps();

    private RunEventToolSteps() {
    }

    public final List<ToolStep> of(List<? extends RunEvent> events) {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(events, "events");
        List<? extends RunEvent> list = events;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof RunEvent.ModelReply) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            RunEvent.ModelReply modelReply = (RunEvent.ModelReply) obj2;
            if (modelReply.getActed() && modelReply.getTool() != null) {
                arrayList2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : arrayList2) {
            Integer numValueOf = Integer.valueOf(((RunEvent.ModelReply) obj3).getStep());
            Object obj4 = linkedHashMap.get(numValueOf);
            if (obj4 == null) {
                obj4 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj4);
            }
            ((List) obj4).add(obj3);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : list) {
            if (obj5 instanceof RunEvent.ToolResult) {
                arrayList3.add(obj5);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj6 : arrayList3) {
            Integer numValueOf2 = Integer.valueOf(((RunEvent.ToolResult) obj6).getStep());
            Object obj7 = linkedHashMap2.get(numValueOf2);
            if (obj7 == null) {
                obj7 = (List) new ArrayList();
                linkedHashMap2.put(numValueOf2, obj7);
            }
            ((List) obj7).add(obj6);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj8 : list) {
            if (obj8 instanceof RunEvent.Activity) {
                arrayList4.add(obj8);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj9 : arrayList4) {
            Integer numValueOf3 = Integer.valueOf(((RunEvent.Activity) obj9).getStep());
            Object obj10 = linkedHashMap3.get(numValueOf3);
            if (obj10 == null) {
                obj10 = (List) new ArrayList();
                linkedHashMap3.put(numValueOf3, obj10);
            }
            ((List) obj10).add(obj9);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it = CollectionsKt.sorted(SetsKt.plus(linkedHashMap.keySet(), (Iterable) linkedHashMap2.keySet())).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List<RunEvent.ModelReply> listEmptyList = (List) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List listEmptyList2 = (List) linkedHashMap2.get(Integer.valueOf(iIntValue));
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List<RunEvent.ToolResult> mutableList = CollectionsKt.toMutableList((Collection) listEmptyList2);
            List listEmptyList3 = (List) linkedHashMap3.get(Integer.valueOf(iIntValue));
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            List list2 = listEmptyList3;
            boolean z = true;
            if (listEmptyList.isEmpty()) {
                for (RunEvent.ToolResult toolResult : mutableList) {
                    Iterator it2 = list2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((RunEvent.Activity) next).getCallId(), toolResult.getCallId()));
                    RunEvent.Activity activity = (RunEvent.Activity) next;
                    if (activity == null) {
                        activity = (RunEvent.Activity) CollectionsKt.firstOrNull(list2);
                    }
                    arrayList5.add(new ToolStep(iIntValue, null, toolResult.getTool(), null, toolResult.getResultJson(), (activity == null || activity.getFailed() != z) ? false : z, toolResult.getDurationMs(), null));
                    z = z;
                    linkedHashMap3 = linkedHashMap3;
                }
            } else {
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                boolean z2 = true;
                for (RunEvent.ModelReply modelReply2 : listEmptyList) {
                    Iterator it3 = mutableList.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                    } while (!Intrinsics.areEqual(((RunEvent.ToolResult) next2).getTool(), modelReply2.getTool()));
                    RunEvent.ToolResult toolResult2 = (RunEvent.ToolResult) next2;
                    if (toolResult2 == null) {
                        toolResult2 = (RunEvent.ToolResult) CollectionsKt.removeFirstOrNull(mutableList);
                    }
                    Iterator it4 = list2.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                    } while (!Intrinsics.areEqual(((RunEvent.Activity) next3).getCallId(), toolResult2 != null ? toolResult2.getCallId() : null));
                    RunEvent.Activity activity2 = (RunEvent.Activity) next3;
                    if (activity2 == null) {
                        activity2 = (RunEvent.Activity) CollectionsKt.firstOrNull(list2);
                    }
                    ArrayList arrayList6 = arrayList5;
                    String text = modelReply2.getText();
                    arrayList6.add(new ToolStep(iIntValue, !StringsKt.isBlank(text) ? text : null, modelReply2.getTool(), modelReply2.getArgsJson(), toolResult2 != null ? toolResult2.getResultJson() : null, (activity2 == null || activity2.getFailed() != z2) ? false : z2, toolResult2 != null ? toolResult2.getDurationMs() : 0L, modelReply2.getModel()));
                    linkedHashMap = linkedHashMap;
                    z2 = true;
                }
                linkedHashMap3 = linkedHashMap4;
            }
        }
        return arrayList5;
    }
}
