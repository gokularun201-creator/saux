package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ContextRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J,\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002J \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextRecovery;", "", "<init>", "()V", "ensure", "", "Lcom/wangzan101/mika/core/model/Message;", "full", "compressed", "origins", "", "ids", "", "m", "userKey", "ruleKey", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/agent/ContextKind;", "message", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextRecovery {
    public static final ContextRecovery INSTANCE = new ContextRecovery();

    private ContextRecovery() {
    }

    public final List<Message> ensure(List<Message> full, List<Message> compressed) {
        Intrinsics.checkNotNullParameter(full, "full");
        Intrinsics.checkNotNullParameter(compressed, "compressed");
        List<Message> list = compressed;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Message) obj).getAuthor() == Author.User) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        Map mutableMap = MapsKt.toMutableMap(GroupingKt.eachCount(new Grouping<Message, Message>() { // from class: com.wangzan101.mika.core.agent.ContextRecovery$ensure$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<Message> sourceIterator() {
                return arrayList2.iterator();
            }

            @Override // kotlin.collections.Grouping
            public Message keyOf(Message element) {
                return this.userKey(element);
            }
        }));
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair<ContextKind, String> pairRuleKey = ruleKey((Message) it.next());
            if (pairRuleKey != null) {
                arrayList3.add(pairRuleKey);
            }
        }
        final ArrayList arrayList4 = arrayList3;
        Map mutableMap2 = MapsKt.toMutableMap(GroupingKt.eachCount(new Grouping<Pair<? extends ContextKind, ? extends String>, Pair<? extends ContextKind, ? extends String>>() { // from class: com.wangzan101.mika.core.agent.ContextRecovery$ensure$$inlined$groupingBy$2
            @Override // kotlin.collections.Grouping
            public Iterator<Pair<? extends ContextKind, ? extends String>> sourceIterator() {
                return arrayList4.iterator();
            }

            @Override // kotlin.collections.Grouping
            public Pair<? extends ContextKind, ? extends String> keyOf(Pair<? extends ContextKind, ? extends String> element) {
                return element;
            }
        }));
        IntRange indices = CollectionsKt.getIndices(full);
        ArrayList arrayList5 = new ArrayList();
        Iterator<Integer> it2 = indices.iterator();
        while (true) {
            boolean z = false;
            if (!it2.hasNext()) {
                break;
            }
            Integer next = it2.next();
            Message message = full.get(next.intValue());
            if (message.getAuthor() != Author.User) {
                Pair<ContextKind, String> pairRuleKey2 = INSTANCE.ruleKey(message);
                if (pairRuleKey2 != null) {
                    z = !ensure$take(mutableMap2, pairRuleKey2);
                }
            } else if (!ensure$take(mutableMap, INSTANCE.userKey(message))) {
                z = true;
            }
            if (z) {
                arrayList5.add(next);
            }
        }
        ArrayList arrayList6 = arrayList5;
        if (arrayList6.isEmpty()) {
            return compressed;
        }
        List<Integer> listOrigins = origins(full, compressed);
        List<Message> mutableList = CollectionsKt.toMutableList((Collection) compressed);
        List mutableList2 = CollectionsKt.toMutableList((Collection) listOrigins);
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            int iIntValue = ((Number) it3.next()).intValue();
            Iterator it4 = mutableList2.iterator();
            int i = 0;
            while (true) {
                if (!it4.hasNext()) {
                    i = -1;
                    break;
                }
                Integer num = (Integer) it4.next();
                if (num != null && num.intValue() > iIntValue) {
                    break;
                }
                i++;
            }
            int iIntValue2 = Integer.valueOf(i).intValue();
            if (iIntValue2 < 0) {
                iIntValue2 = mutableList.size();
            }
            while (iIntValue2 < mutableList.size() && mutableList.get(iIntValue2).getRole() == Role.Tool) {
                iIntValue2++;
            }
            mutableList.add(iIntValue2, ContextBuilder.INSTANCE.withoutRuntimeState(full.get(iIntValue)));
            mutableList2.add(iIntValue2, Integer.valueOf(iIntValue));
        }
        return mutableList;
    }

    private static final <K> boolean ensure$take(Map<K, Integer> map, K k) {
        Integer num = map.get(k);
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue > 0) {
            map.put(k, Integer.valueOf(iIntValue - 1));
        }
        return iIntValue > 0;
    }

    private final List<Integer> origins(List<Message> full, List<Message> compressed) {
        Integer num;
        Integer num2;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i = 0;
        for (Object obj : full) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Message message = (Message) obj;
            Iterator<T> it = INSTANCE.ids(message).iterator();
            while (it.hasNext()) {
                map.putIfAbsent((String) it.next(), Integer.valueOf(i));
            }
            HashMap map3 = map2;
            Message messageUserKey = INSTANCE.userKey(message);
            Object arrayDeque = map3.get(messageUserKey);
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                map3.put(messageUserKey, arrayDeque);
            }
            ((ArrayDeque) arrayDeque).addLast(Integer.valueOf(i));
            i = i2;
        }
        List<Message> list = compressed;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Message message2 : list) {
            Iterator<T> it2 = INSTANCE.ids(message2).iterator();
            do {
                num = null;
                if (!it2.hasNext()) {
                    num2 = null;
                    break;
                }
                num2 = (Integer) map.get((String) it2.next());
            } while (num2 == null);
            if (num2 == null) {
                ArrayDeque arrayDeque2 = (ArrayDeque) map2.get(INSTANCE.userKey(message2));
                if (arrayDeque2 != null) {
                    num = (Integer) arrayDeque2.removeFirstOrNull();
                }
            } else {
                num = num2;
            }
            arrayList.add(num);
        }
        return arrayList;
    }

    private final List<String> ids(Message m) {
        String callId;
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Part part : parts) {
            if (part instanceof Part.ToolCall) {
                callId = ((Part.ToolCall) part).getId();
            } else {
                callId = part instanceof Part.ToolResult ? ((Part.ToolResult) part).getCallId() : null;
            }
            if (callId != null) {
                arrayList.add(callId);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Message userKey(Message m) {
        return ContextBuilder.INSTANCE.withoutRuntimeState(m);
    }

    private final Pair<ContextKind, String> ruleKey(Message message) {
        ContextKind contextKindKindOf = ContextBuilder.INSTANCE.kindOf(message);
        if (contextKindKindOf == null) {
            return null;
        }
        if (!contextKindKindOf.getPinned()) {
            contextKindKindOf = null;
        }
        if (contextKindKindOf != null) {
            return TuplesKt.to(contextKindKindOf, ContextBuilder.INSTANCE.sourceOf(message));
        }
        return null;
    }
}
