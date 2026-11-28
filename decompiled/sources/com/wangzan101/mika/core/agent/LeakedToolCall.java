package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LeakedToolCall.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/agent/LeakedToolCall;", "", "<init>", "()V", "MARKERS", "", "", "find", "text", "toolNames", "", "wholeWord", "Lkotlin/text/Regex;", "name", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeakedToolCall {
    public static final LeakedToolCall INSTANCE = new LeakedToolCall();
    private static final List<String> MARKERS = CollectionsKt.listOf((Object[]) new String[]{"<tool_call>", "<function=", "<|python_tag|>", "[TOOL_CALLS]", "<｜tool▁calls▁begin｜>", "<｜tool▁call▁begin｜>", "<|tool_calls_section_begin|>", "<|tool_call_begin|>"});

    private LeakedToolCall() {
    }

    public final String find(String text, Collection<String> toolNames) {
        Object next;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        List<String> list = MARKERS;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) text, (String) it.next(), 0, false, 6, (Object) null));
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            if (num != null) {
                arrayList.add(num);
            }
        }
        Integer num2 = (Integer) CollectionsKt.minOrNull((Iterable) arrayList);
        if (num2 == null) {
            return null;
        }
        int iIntValue = num2.intValue();
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : toolNames) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (String str : arrayList2) {
            MatchResult matchResultFind = INSTANCE.wholeWord(str).find(text, iIntValue);
            Pair pair = matchResultFind != null ? TuplesKt.to(str, Integer.valueOf(matchResultFind.getRange().getFirst())) : null;
            if (pair != null) {
                arrayList3.add(pair);
            }
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int iIntValue2 = ((Number) ((Pair) next).getSecond()).intValue();
                do {
                    Object next2 = it2.next();
                    int iIntValue3 = ((Number) ((Pair) next2).getSecond()).intValue();
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Pair pair2 = (Pair) next;
        if (pair2 != null) {
            return (String) pair2.getFirst();
        }
        return null;
    }

    private final Regex wholeWord(String name) {
        return new Regex("(?<![A-Za-z0-9_])" + Regex.INSTANCE.escape(name) + "(?![A-Za-z0-9_])");
    }
}
