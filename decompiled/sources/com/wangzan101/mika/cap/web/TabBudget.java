package com.wangzan101.mika.cap.web;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabBudget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/cap/web/TabBudget;", "", "max", "", "<init>", "(I)V", "getMax", "()I", "members", "", "Lcom/wangzan101/mika/cap/web/TabBudget$Member;", "clock", "", "tick", "join", "", "m", "leave", "total", "full", "", "evictOldest", "except", "", "snapshot", "", "Member", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TabBudget {
    public static final int DEFAULT_MAX = 8;
    private long clock;
    private final int max;
    private final List<Member> members;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TabBudget.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0006H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H&¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/web/TabBudget$Member;", "", "tabCount", "", "oldestSpare", "Lkotlin/Pair;", "", "", "except", "evictForBudget", "", "tabId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Member {
        void evictForBudget(String tabId);

        Pair<String, Long> oldestSpare(String except);

        int tabCount();
    }

    public TabBudget() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean leave$lambda$1(Member member, Member it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it == member;
    }

    public TabBudget(int i) {
        this.max = i;
        this.members = new ArrayList();
    }

    public /* synthetic */ TabBudget(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 8 : i);
    }

    public final int getMax() {
        return this.max;
    }

    public final synchronized long tick() {
        long j;
        j = this.clock + 1;
        this.clock = j;
        return j;
    }

    public final synchronized void join(Member m) {
        Intrinsics.checkNotNullParameter(m, "m");
        List<Member> list = this.members;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Member) it.next()) == m) {
                }
            }
        }
        this.members.add(m);
    }

    public final synchronized void leave(final Member m) {
        Intrinsics.checkNotNullParameter(m, "m");
        CollectionsKt.removeAll((List) this.members, new Function1() { // from class: com.wangzan101.mika.cap.web.TabBudget$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TabBudget.leave$lambda$1(m, (TabBudget.Member) obj));
            }
        });
    }

    public final int total() {
        Iterator<T> it = snapshot().iterator();
        int iTabCount = 0;
        while (it.hasNext()) {
            iTabCount += ((Member) it.next()).tabCount();
        }
        return iTabCount;
    }

    public final boolean full() {
        return total() >= this.max;
    }

    public final boolean evictOldest(String except) {
        Object next;
        List<Member> listSnapshot = snapshot();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listSnapshot.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            Member member = (Member) it.next();
            Pair<String, Long> pairOldestSpare = member.oldestSpare(except);
            next = pairOldestSpare != null ? TuplesKt.to(member, pairOldestSpare) : null;
            if (next != null) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                long jLongValue = ((Number) ((Pair) ((Pair) next).getSecond()).getSecond()).longValue();
                do {
                    Object next2 = it2.next();
                    long jLongValue2 = ((Number) ((Pair) ((Pair) next2).getSecond()).getSecond()).longValue();
                    if (jLongValue > jLongValue2) {
                        next = next2;
                        jLongValue = jLongValue2;
                    }
                } while (it2.hasNext());
            }
        }
        Pair pair = (Pair) next;
        if (pair == null) {
            return false;
        }
        ((Member) pair.getFirst()).evictForBudget((String) ((Pair) pair.getSecond()).getFirst());
        return true;
    }

    private final synchronized List<Member> snapshot() {
        return CollectionsKt.toList(this.members);
    }
}
