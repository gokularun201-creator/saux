package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DeskLedger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\bJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\bJ\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskLedger;", "", "<init>", "()V", "entries", "", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskEntry;", "", "add", "", "entry", "asked", McpCategory.ALL, "", "get", "taskId", "find", "since", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskLedger {
    private final List<Pair<DeskTaskEntry, String>> entries = new ArrayList();

    public static /* synthetic */ void add$default(DeskLedger deskLedger, DeskTaskEntry deskTaskEntry, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = deskTaskEntry.getWords();
        }
        deskLedger.add(deskTaskEntry, str);
    }

    public final synchronized void add(DeskTaskEntry entry, String asked) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(asked, "asked");
        this.entries.add(TuplesKt.to(entry, StringsKt.trim((CharSequence) asked).toString()));
    }

    public final synchronized List<DeskTaskEntry> all() {
        ArrayList arrayList;
        List<Pair<DeskTaskEntry, String>> list = this.entries;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((DeskTaskEntry) ((Pair) it.next()).getFirst());
        }
        return arrayList;
    }

    public final synchronized DeskTaskEntry get(String taskId) {
        Object next;
        Pair pair;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Iterator<T> it = this.entries.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DeskTaskEntry) ((Pair) next).getFirst()).getTaskId(), taskId));
        pair = (Pair) next;
        return pair != null ? (DeskTaskEntry) pair.getFirst() : null;
    }

    public final synchronized DeskTaskEntry find(String asked, long since) {
        Pair<DeskTaskEntry, String> pairPrevious;
        Pair<DeskTaskEntry, String> pair;
        Intrinsics.checkNotNullParameter(asked, "asked");
        String string = StringsKt.trim((CharSequence) asked).toString();
        List<Pair<DeskTaskEntry, String>> list = this.entries;
        ListIterator<Pair<DeskTaskEntry, String>> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                pairPrevious = null;
                break;
            }
            pairPrevious = listIterator.previous();
            Pair<DeskTaskEntry, String> pair2 = pairPrevious;
            DeskTaskEntry deskTaskEntryComponent1 = pair2.component1();
            String strComponent2 = pair2.component2();
            if (deskTaskEntryComponent1.getAt() >= since && Intrinsics.areEqual(strComponent2, string)) {
                break;
            }
        }
        pair = pairPrevious;
        return pair != null ? pair.getFirst() : null;
    }
}
