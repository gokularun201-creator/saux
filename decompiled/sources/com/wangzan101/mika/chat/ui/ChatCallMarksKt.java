package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.chat.ConversationCall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ChatCallMarks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a$\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000e"}, d2 = {"key", "", "Lcom/wangzan101/mika/chat/ui/CallMark;", "getKey", "(Lcom/wangzan101/mika/chat/ui/CallMark;)Ljava/lang/String;", "callStartKey", "callId", "callMarks", "Lcom/wangzan101/mika/chat/ui/CallMarks;", "exchanges", "", "Lcom/wangzan101/mika/chat/ui/Exchange;", "calls", "Lcom/wangzan101/mika/chat/ConversationCall;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatCallMarksKt {
    public static final String getKey(CallMark callMark) {
        Intrinsics.checkNotNullParameter(callMark, "<this>");
        if (!(callMark instanceof CallMark.End)) {
            return callStartKey(callMark.getCall().getId());
        }
        return "call-end-" + ((CallMark.End) callMark).getCall().getId();
    }

    public static final String callStartKey(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return "call-" + callId;
    }

    public static final CallMarks callMarks(List<Exchange> exchanges, List<ConversationCall> calls) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(calls, "calls");
        if (calls.isEmpty()) {
            List<Exchange> list = exchanges;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((Exchange) it.next()).getCallId() == null);
            }
            return CallMarks.INSTANCE.getNone();
        }
        List<ConversationCall> list2 = calls;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(((ConversationCall) obj).getId(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterable iterableWithIndex = CollectionsKt.withIndex(exchanges);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : iterableWithIndex) {
            if (((Exchange) ((IndexedValue) obj2).getValue()).getCallId() != null) {
                arrayList2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : arrayList2) {
            String callId = ((Exchange) ((IndexedValue) obj3).getValue()).getCallId();
            Intrinsics.checkNotNull(callId);
            Object obj4 = linkedHashMap2.get(callId);
            if (obj4 == null) {
                obj4 = (List) new ArrayList();
                linkedHashMap2.put(callId, obj4);
            }
            ((List) obj4).add(obj3);
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            List list3 = (List) entry.getValue();
            int index = ((IndexedValue) CollectionsKt.first(list3)).getIndex();
            int index2 = ((IndexedValue) CollectionsKt.last(list3)).getIndex();
            ConversationCall conversationCall = (ConversationCall) linkedHashMap.get(str);
            if (conversationCall == null) {
                Long atMs = ((Exchange) ((IndexedValue) CollectionsKt.first(list3)).getValue()).getAtMs();
                conversationCall = new ConversationCall(str, atMs != null ? atMs.longValue() : 0L, (Long) null, (String) null, false, 28, (DefaultConstructorMarker) null);
            }
            ArrayList arrayList3 = arrayList;
            arrayList3.add(new Triple(Integer.valueOf(index), Long.valueOf(conversationCall.getStartMs()), new CallMark.Start(conversationCall)));
            Long endMs = conversationCall.getEndMs();
            if (endMs != null) {
                arrayList3.add(new Triple(Integer.valueOf(index2 + 1), Long.valueOf(endMs.longValue()), new CallMark.End(conversationCall)));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : list2) {
            if (!linkedHashMap2.containsKey(((ConversationCall) obj5).getId())) {
                arrayList4.add(obj5);
            }
        }
        Iterator it2 = arrayList4.iterator();
        while (true) {
            int size = 0;
            if (!it2.hasNext()) {
                break;
            }
            ConversationCall conversationCall2 = (ConversationCall) it2.next();
            Iterator<Exchange> it3 = exchanges.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    size = -1;
                    break;
                }
                Long atMs2 = it3.next().getAtMs();
                if (atMs2 == null || atMs2.longValue() > conversationCall2.getStartMs()) {
                    break;
                }
                size++;
            }
            if (size < 0) {
                size = exchanges.size();
            }
            arrayList.add(new Triple(Integer.valueOf(size), Long.valueOf(conversationCall2.getStartMs()), conversationCall2.getEndMs() == null ? new CallMark.Start(conversationCall2) : new CallMark.Silent(conversationCall2)));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatCallMarksKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj6) {
                return ChatCallMarksKt.callMarks$lambda$11((Triple) obj6);
            }
        }, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatCallMarksKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj6) {
                return ChatCallMarksKt.callMarks$lambda$12((Triple) obj6);
            }
        }));
        ArrayList<Triple> arrayList5 = new ArrayList();
        for (Object obj6 : listSortedWith) {
            if (((Number) ((Triple) obj6).getFirst()).intValue() < exchanges.size()) {
                arrayList5.add(obj6);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Triple triple : arrayList5) {
            Integer numValueOf = Integer.valueOf(((Number) triple.getFirst()).intValue());
            Object obj7 = linkedHashMap3.get(numValueOf);
            if (obj7 == null) {
                obj7 = (List) new ArrayList();
                linkedHashMap3.put(numValueOf, obj7);
            }
            ((List) obj7).add((CallMark) triple.getThird());
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj8 : listSortedWith) {
            if (((Number) ((Triple) obj8).getFirst()).intValue() >= exchanges.size()) {
                arrayList6.add(obj8);
            }
        }
        ArrayList arrayList7 = arrayList6;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        Iterator it4 = arrayList7.iterator();
        while (it4.hasNext()) {
            arrayList8.add((CallMark) ((Triple) it4.next()).getThird());
        }
        return new CallMarks(linkedHashMap3, arrayList8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable callMarks$lambda$11(Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable callMarks$lambda$12(Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getSecond();
    }
}
