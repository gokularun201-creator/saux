package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: EachCursor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/agent/ScrollCursor;", "", InterfacesKt.DESCRIBED_ROLE, "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "each", "Lcom/wangzan101/mika/core/agent/EachCursor;", "seen", "", "getSeen", "()Ljava/util/Set;", "done", "getDone", "advance", "Lcom/wangzan101/mika/core/agent/ScrollCursor$Step;", "elements", "", "Lkotlinx/serialization/json/JsonObject;", "justScrolled", "", RunFacts.LEGACY_FINISH, "", "item", "Lcom/wangzan101/mika/core/agent/EachCursor$Item;", "Step", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollCursor {
    private final String role;
    private final String text;
    private final EachCursor each = new EachCursor();
    private final Set<String> seen = new LinkedHashSet();
    private final Set<String> done = new LinkedHashSet();

    public ScrollCursor(String str, String str2) {
        this.role = str;
        this.text = str2;
    }

    public final Set<String> getSeen() {
        return this.seen;
    }

    public final Set<String> getDone() {
        return this.done;
    }

    /* JADX INFO: compiled from: EachCursor.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/agent/ScrollCursor$Step;", "", "<init>", "()V", "DoNext", "Scroll", "End", "Lcom/wangzan101/mika/core/agent/ScrollCursor$Step$DoNext;", "Lcom/wangzan101/mika/core/agent/ScrollCursor$Step$End;", "Lcom/wangzan101/mika/core/agent/ScrollCursor$Step$Scroll;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Step {
        public /* synthetic */ Step(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: EachCursor.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/agent/ScrollCursor$Step$DoNext;", "Lcom/wangzan101/mika/core/agent/ScrollCursor$Step;", "item", "Lcom/wangzan101/mika/core/agent/EachCursor$Item;", "<init>", "(Lcom/wangzan101/mika/core/agent/EachCursor$Item;)V", "getItem", "()Lcom/wangzan101/mika/core/agent/EachCursor$Item;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class DoNext extends Step {
            private final EachCursor.Item item;

            public static /* synthetic */ DoNext copy$default(DoNext doNext, EachCursor.Item item, int i, Object obj) {
                if ((i & 1) != 0) {
                    item = doNext.item;
                }
                return doNext.copy(item);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final EachCursor.Item getItem() {
                return this.item;
            }

            public final DoNext copy(EachCursor.Item item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return new DoNext(item);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DoNext) && Intrinsics.areEqual(this.item, ((DoNext) other).item);
            }

            public int hashCode() {
                return this.item.hashCode();
            }

            public String toString() {
                return "DoNext(item=" + this.item + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DoNext(EachCursor.Item item) {
                super(null);
                Intrinsics.checkNotNullParameter(item, "item");
                this.item = item;
            }

            public final EachCursor.Item getItem() {
                return this.item;
            }
        }

        private Step() {
        }

        /* JADX INFO: compiled from: EachCursor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/agent/ScrollCursor$Step$Scroll;", "Lcom/wangzan101/mika/core/agent/ScrollCursor$Step;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Scroll extends Step {
            public static final Scroll INSTANCE = new Scroll();

            private Scroll() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: EachCursor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/agent/ScrollCursor$Step$End;", "Lcom/wangzan101/mika/core/agent/ScrollCursor$Step;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class End extends Step {
            public static final End INSTANCE = new End();

            private End() {
                super(null);
            }
        }
    }

    public final Step advance(List<JsonObject> elements, boolean justScrolled) {
        Object next;
        Intrinsics.checkNotNullParameter(elements, "elements");
        List<EachCursor.Item> listMatch = this.each.match(elements, this.role, this.text);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMatch) {
            if (!this.seen.contains(((EachCursor.Item) obj).getContentKey())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((EachCursor.Item) it.next()).getContentKey());
        }
        ArrayList arrayList4 = arrayList3;
        Set<String> set = this.seen;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMatch, 10));
        Iterator<T> it2 = listMatch.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((EachCursor.Item) it2.next()).getContentKey());
        }
        CollectionsKt.addAll(set, arrayList5);
        Iterator<T> it3 = listMatch.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (this.done.contains(((EachCursor.Item) next).getContentKey()));
        EachCursor.Item item = (EachCursor.Item) next;
        if (item != null) {
            return new Step.DoNext(item);
        }
        return (justScrolled && arrayList4.isEmpty()) ? Step.End.INSTANCE : Step.Scroll.INSTANCE;
    }

    public final void finish(EachCursor.Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.done.add(item.getContentKey());
    }
}
