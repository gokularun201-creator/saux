package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.ToolInfo;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RouteRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0019\u001a\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteRecorder;", "", "<init>", "()V", "NO_ROUTE_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "WAITING_STATES", "", "PROTECTED", "Lkotlin/text/Regex;", "NOT_SECRET", "MIN_SLOT", "", "record", "Lcom/wangzan101/mika/core/learn/replay/Route;", TaskService.EXTRA_GOAL, "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "nowMs", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "occurrences", "s", "v", "spoils", "", "e", "barred", "tool", "parse", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteRecorder {
    private static final int MIN_SLOT = 2;
    public static final RouteRecorder INSTANCE = new RouteRecorder();
    private static final Set<Verb> NO_ROUTE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser});
    private static final Set<String> WAITING_STATES = SetsKt.setOf((Object[]) new String[]{"waiting_input", "waiting_takeover", "no_answer"});
    private static final Regex PROTECTED = new Regex("\"protected\"\\s*:\\s*true|\"state\"\\s*:\\s*\"protected\"");
    private static final Regex NOT_SECRET = new Regex("\"secret\"\\s*:\\s*false");

    private RouteRecorder() {
    }

    private static final boolean record$bind(List<String> list, String str, String str2) {
        if (list.contains(str2)) {
            return true;
        }
        if (StringsKt.trim((CharSequence) str2).toString().length() < 2 || INSTANCE.occurrences(str, str2) != 1) {
            return false;
        }
        list.add(str2);
        return true;
    }

    private static final Anchors record$anchors(List<String> list, Anchors anchors, Selector selector) {
        String name;
        String packageName = anchors.getPackageName();
        List<String> texts = anchors.getTexts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(texts, 10));
        Iterator<T> it = texts.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (RouteAnchors.INSTANCE.stable(str)) {
                if (!Intrinsics.areEqual(str, (selector == null || (name = selector.getName()) == null) ? null : StringsKt.trim((CharSequence) name).toString())) {
                    List<String> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (!StringsKt.contains$default((CharSequence) str, (CharSequence) StringsKt.trim((CharSequence) it2.next()).toString(), false, 2, (Object) null));
                    }
                    arrayList2.add(obj);
                    break;
                }
            }
        }
        return new Anchors(packageName, CollectionsKt.take(CollectionsKt.distinct(arrayList2), 3));
    }

    private final int occurrences(String s, String v) {
        String str = s;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, v, 0, false, 6, (Object) null);
        int i = 0;
        while (iIndexOf$default >= 0) {
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, v, iIndexOf$default + 1, false, 4, (Object) null);
            i++;
        }
        return i;
    }

    private final boolean spoils(RunEvent e, ToolIndex tools) {
        if ((e instanceof RunEvent.Takeover) || (e instanceof RunEvent.Confirmation)) {
            return true;
        }
        if (e instanceof RunEvent.State) {
            return WAITING_STATES.contains(((RunEvent.State) e).getName());
        }
        if (e instanceof RunEvent.Barrier) {
            return Intrinsics.areEqual(((RunEvent.Barrier) e).getKind(), AgentLoop.PAYMENT);
        }
        if (e instanceof RunEvent.ModelReply) {
            String tool = ((RunEvent.ModelReply) e).getTool();
            if (tool != null && INSTANCE.barred(tool, tools)) {
                return true;
            }
        } else if (e instanceof RunEvent.ToolResult) {
            RunEvent.ToolResult toolResult = (RunEvent.ToolResult) e;
            if (barred(toolResult.getTool(), tools) || PROTECTED.containsMatchIn(toolResult.getResultJson())) {
                return true;
            }
        } else if (e instanceof RunEvent.ActionTarget) {
            return barred(((RunEvent.ActionTarget) e).getTool(), tools);
        }
        return false;
    }

    private final boolean barred(String tool, ToolIndex tools) {
        ToolInfo toolInfo = tools.get(tool);
        if (toolInfo == null) {
            return false;
        }
        if (NO_ROUTE_VERBS.contains(toolInfo.getVerb())) {
            return true;
        }
        Set<String> names = tools.getNames();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = names.iterator();
        while (it.hasNext()) {
            ToolInfo toolInfo2 = tools.get((String) it.next());
            String capability = null;
            if (toolInfo2 != null) {
                if (!toolInfo2.getRoutable()) {
                    toolInfo2 = null;
                }
                if (toolInfo2 != null) {
                    capability = toolInfo2.getCapability();
                }
            }
            if (capability != null) {
                arrayList.add(capability);
            }
        }
        return (toolInfo.getCapability() == null || CollectionsKt.contains(CollectionsKt.toSet(arrayList), toolInfo.getCapability())) ? false : true;
    }

    private final JsonObject parse(String s) {
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(s);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:215:0x04e2  */
    public final Route record(String goal, List<? extends RunEvent> events, long nowMs, ToolIndex tools) {
        Route route;
        RunEvent runEventPrevious;
        String contentOrNull;
        JsonObject jsonObject;
        JsonElement jsonElement;
        ArrayList arrayList;
        Selector selectorCopy$default;
        String contentOrNull2;
        String callId;
        Object objPrevious;
        ToolInfo toolInfo;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        ListIterator<? extends RunEvent> listIterator = events.listIterator(events.size());
        do {
            route = null;
            if (!listIterator.hasPrevious()) {
                runEventPrevious = null;
                break;
            }
            runEventPrevious = listIterator.previous();
        } while (!(runEventPrevious instanceof RunEvent.TaskEnded));
        RunEvent runEvent = runEventPrevious;
        if (!Intrinsics.areEqual(runEvent != null ? ((RunEvent.TaskEnded) runEvent).getOutcome() : null, "succeeded")) {
            return null;
        }
        List<? extends RunEvent> list = events;
        boolean z = list instanceof Collection;
        if (!z || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (INSTANCE.spoils((RunEvent) it.next(), tools)) {
                    return null;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            for (RunEvent runEvent2 : list) {
                if ((runEvent2 instanceof RunEvent.ActionTarget) && ((RunEvent.ActionTarget) runEvent2).getIncomplete()) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof RunEvent.ActionTarget) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            RunEvent.ActionTarget actionTarget = (RunEvent.ActionTarget) obj2;
            if (actionTarget.getEffective() && (toolInfo = tools.get(actionTarget.getTool())) != null && toolInfo.getRoutable()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty() && arrayList4.size() <= 60) {
            ArrayList<RunEvent.ActionTarget> arrayList5 = arrayList4;
            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    if (((RunEvent.ActionTarget) it2.next()).getProtected()) {
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof RunEvent.ToolResult) {
                    arrayList6.add(obj3);
                }
            }
            ArrayList arrayList7 = arrayList6;
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                RunEvent.ActionTarget actionTarget2 = (RunEvent.ActionTarget) it3.next();
                JsonObject jsonObject2 = parse(actionTarget2.getArgsJson());
                if (jsonObject2 == null) {
                    return route;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                    String key = entry.getKey();
                    if (!Intrinsics.areEqual(key, "ref") && !Intrinsics.areEqual(key, "snapshotId") && !Intrinsics.areEqual(key, "target")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMapPlus = linkedHashMap;
                if (tools.verb(actionTarget2.getTool()) == Verb.TypeText) {
                    Object obj4 = jsonObject2.get("text");
                    JsonPrimitive jsonPrimitive = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    if (jsonPrimitive == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || Intrinsics.areEqual(contentOrNull2, "***") || (callId = actionTarget2.getCallId()) == null) {
                        return null;
                    }
                    ListIterator listIterator2 = arrayList7.listIterator(arrayList7.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator2.previous();
                        ListIterator listIterator3 = listIterator2;
                        if (Intrinsics.areEqual(((RunEvent.ToolResult) objPrevious).getCallId(), callId)) {
                            break;
                        }
                        listIterator2 = listIterator3;
                    }
                    RunEvent.ToolResult toolResult = (RunEvent.ToolResult) objPrevious;
                    if (toolResult == null || !NOT_SECRET.containsMatchIn(toolResult.getResultJson()) || !record$bind(arrayList8, goal, contentOrNull2)) {
                        return null;
                    }
                    linkedHashMapPlus = MapsKt.plus(linkedHashMapPlus, TuplesKt.to("text", JsonElementKt.JsonPrimitive("{" + (arrayList8.indexOf(contentOrNull2) + 1) + "}")));
                }
                arrayList9.add(new JsonObject(linkedHashMapPlus));
                ArrayList arrayList11 = arrayList10;
                Selector target = actionTarget2.getTarget();
                if (target != null) {
                    String name = target.getName();
                    String str = name;
                    if (str.length() == 0) {
                        arrayList = arrayList7;
                    } else {
                        arrayList = arrayList7;
                        if (!StringsKt.contains$default((CharSequence) goal, (CharSequence) str, false, 2, (Object) null)) {
                            ArrayList arrayList12 = arrayList8;
                            if (!(arrayList12 instanceof Collection) || !arrayList12.isEmpty()) {
                                Iterator it4 = arrayList12.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        if (StringsKt.contains$default((CharSequence) str, (CharSequence) it4.next(), false, 2, (Object) null)) {
                                            selectorCopy$default = Selector.copy$default(target, null, "", null, null, 0, false, 29, null);
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (!record$bind(arrayList8, goal, name)) {
                                return null;
                            }
                            selectorCopy$default = Selector.copy$default(target, null, "{" + (arrayList8.indexOf(name) + 1) + "}", null, null, 0, false, 61, null);
                        }
                    }
                    selectorCopy$default = target;
                    break;
                }
                arrayList = arrayList7;
                selectorCopy$default = null;
                arrayList11.add(selectorCopy$default);
                it3 = it3;
                arrayList7 = arrayList;
                route = null;
            }
            ArrayList<String> arrayList13 = arrayList8;
            ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList13, 10));
            for (String str2 : arrayList13) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) goal, str2, 0, false, 6, (Object) null);
                arrayList14.add(RangesKt.until(iIndexOf$default, str2.length() + iIndexOf$default));
            }
            ArrayList arrayList15 = arrayList14;
            ArrayList arrayList16 = arrayList15;
            Iterable indices = CollectionsKt.getIndices(arrayList16);
            if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
                Iterator it5 = indices.iterator();
                while (it5.hasNext()) {
                    int iNextInt = ((IntIterator) it5).nextInt();
                    Iterable indices2 = CollectionsKt.getIndices(arrayList16);
                    if (!(indices2 instanceof Collection) || !((Collection) indices2).isEmpty()) {
                        Iterator it6 = indices2.iterator();
                        while (it6.hasNext()) {
                            int iNextInt2 = ((IntIterator) it6).nextInt();
                            if (iNextInt < iNextInt2 && ((IntRange) arrayList15.get(iNextInt)).getFirst() <= ((IntRange) arrayList15.get(iNextInt2)).getLast() && ((IntRange) arrayList15.get(iNextInt2)).getFirst() <= ((IntRange) arrayList15.get(iNextInt)).getLast()) {
                                return null;
                            }
                        }
                    }
                }
            }
            String string = goal;
            for (IndexedValue indexedValue : CollectionsKt.sortedWith(CollectionsKt.withIndex(arrayList15), new Comparator() { // from class: com.wangzan101.mika.core.learn.replay.RouteRecorder$record$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((IntRange) ((IndexedValue) t2).getValue()).getFirst()), Integer.valueOf(((IntRange) ((IndexedValue) t).getValue()).getFirst()));
                }
            })) {
                string = StringsKt.replaceRange((CharSequence) string, (IntRange) indexedValue.component2(), (CharSequence) ("{" + (indexedValue.getIndex() + 1) + "}")).toString();
            }
            ArrayList arrayList17 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            int i = 0;
            for (Object obj5 : arrayList5) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RunEvent.ActionTarget actionTarget3 = (RunEvent.ActionTarget) obj5;
                arrayList17.add(new RouteStep(actionTarget3.getTool(), ((JsonObject) arrayList9.get(i)).toString(), (Selector) arrayList10.get(i), record$anchors(arrayList8, actionTarget3.getBefore(), actionTarget3.getTarget()), record$anchors(arrayList8, actionTarget3.getAfter(), null)));
                i = i2;
            }
            ArrayList arrayList18 = arrayList17;
            ArrayList arrayList19 = new ArrayList();
            for (RunEvent.ActionTarget actionTarget4 : arrayList5) {
                if (tools.verb(actionTarget4.getTool()) != Verb.LaunchApp || (jsonObject = INSTANCE.parse(actionTarget4.getArgsJson())) == null || (jsonElement = (JsonElement) jsonObject.get((Object) MainScreenWatch.KEY_PACKAGE)) == null) {
                    contentOrNull = null;
                } else {
                    JsonPrimitive jsonPrimitive2 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    if (jsonPrimitive2 != null) {
                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                    } else {
                        contentOrNull = null;
                    }
                }
                if (contentOrNull != null) {
                    arrayList19.add(contentOrNull);
                }
            }
            ArrayList arrayList20 = arrayList19;
            ArrayList arrayList21 = new ArrayList();
            for (RunEvent.ActionTarget actionTarget5 : arrayList5) {
                CollectionsKt.addAll(arrayList21, CollectionsKt.listOfNotNull((Object[]) new String[]{actionTarget5.getBefore().getPackageName(), actionTarget5.getAfter().getPackageName()}));
            }
            List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList20, (Iterable) arrayList21));
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Route route2 = new Route(string2, string, arrayList8.size(), listDistinct, MapsKt.emptyMap(), (List) arrayList18, 0, 0, (Integer) null, false, nowMs, 960, (DefaultConstructorMarker) null);
            byte[] bytes = RouteCodec.INSTANCE.encode(route2).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length <= 65536) {
                return route2;
            }
            return null;
        }
        return null;
    }
}
