package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: NoticeHints.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\bJ\u000e\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\bJ\u0014\u0010#\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u0019J\b\u0010%\u001a\u00020\u0017H\u0002J%\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0)H\u0082\bJ\b\u0010*\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeHints;", "", "limit", "", "<init>", "(I)V", "items", "Ljava/util/HashMap;", "", "Lcom/wangzan101/mika/core/proactive/NoticeHint;", "Lkotlin/collections/HashMap;", "acked", "", "feedback", "Lcom/wangzan101/mika/core/proactive/HintFeedback;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/proactive/NoticeHints$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "sync", "", "records", "", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "marks", "", "Lcom/wangzan101/mika/core/proactive/TriageMark;", "triageOn", "", "dismissed", "key", "withdraw", "markSeen", "shown", "trim", "bump", "pkg", "f", "Lkotlin/Function1;", "publish", "State", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeHints {
    public static final int LIMIT = 50;
    private final HashMap<String, Long> acked;
    private final HashMap<String, HintFeedback> feedback;
    private final HashMap<String, NoticeHint> items;
    private final int limit;
    private final MutableStateFlow<State> mutable;
    private final StateFlow<State> state;

    public NoticeHints() {
        this(0, 1, null);
    }

    /* JADX INFO: compiled from: NoticeHints.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J/\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0010HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeHints$State;", "", "list", "", "Lcom/wangzan101/mika/core/proactive/NoticeHint;", "feedback", "", "", "Lcom/wangzan101/mika/core/proactive/HintFeedback;", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getList", "()Ljava/util/List;", "getFeedback", "()Ljava/util/Map;", "unseen", "", "getUnseen", "()I", "seenTotal", "getSeenTotal", "dismissedUnseenTotal", "getDismissedUnseenTotal", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {
        private final Map<String, HintFeedback> feedback;
        private final List<NoticeHint> list;

        /* JADX WARN: Multi-variable type inference failed */
        public State() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, List list, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                list = state.list;
            }
            if ((i & 2) != 0) {
                map = state.feedback;
            }
            return state.copy(list, map);
        }

        public final List<NoticeHint> component1() {
            return this.list;
        }

        public final Map<String, HintFeedback> component2() {
            return this.feedback;
        }

        public final State copy(List<NoticeHint> list, Map<String, HintFeedback> feedback) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            return new State(list, feedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.list, state.list) && Intrinsics.areEqual(this.feedback, state.feedback);
        }

        public int hashCode() {
            return (this.list.hashCode() * 31) + this.feedback.hashCode();
        }

        public String toString() {
            return "State(list=" + this.list + ", feedback=" + this.feedback + ")";
        }

        public State(List<NoticeHint> list, Map<String, HintFeedback> feedback) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            this.list = list;
            this.feedback = feedback;
        }

        public /* synthetic */ State(List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? MapsKt.emptyMap() : map);
        }

        public final Map<String, HintFeedback> getFeedback() {
            return this.feedback;
        }

        public final List<NoticeHint> getList() {
            return this.list;
        }

        public final int getUnseen() {
            List<NoticeHint> list = this.list;
            int i = 0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!((NoticeHint) it.next()).getSeen() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            return i;
        }

        public final int getSeenTotal() {
            Iterator<T> it = this.feedback.values().iterator();
            int seen = 0;
            while (it.hasNext()) {
                seen += ((HintFeedback) it.next()).getSeen();
            }
            return seen;
        }

        public final int getDismissedUnseenTotal() {
            Iterator<T> it = this.feedback.values().iterator();
            int dismissedUnseen = 0;
            while (it.hasNext()) {
                dismissedUnseen += ((HintFeedback) it.next()).getDismissedUnseen();
            }
            return dismissedUnseen;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoticeHints(int i) {
        this.limit = i;
        this.items = new HashMap<>();
        this.acked = new HashMap<>();
        this.feedback = new HashMap<>();
        MutableStateFlow<State> MutableStateFlow = StateFlowKt.MutableStateFlow(new State(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ NoticeHints(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 50 : i);
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    public final synchronized void sync(List<NoticeRecord> records, Map<String, ? extends TriageMark> marks, boolean triageOn) {
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(marks, "marks");
        List<NoticeRecord> list = records;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((NoticeRecord) obj).getKey(), obj);
        }
        this.items.keySet().retainAll(linkedHashMap.keySet());
        this.acked.keySet().retainAll(linkedHashMap.keySet());
        if (!triageOn) {
            this.items.clear();
            publish();
            return;
        }
        for (NoticeRecord noticeRecord : records) {
            TriageMark triageMark = marks.get(noticeRecord.getKey());
            if (triageMark == null || triageMark.getPostedAtMs() != noticeRecord.getPostedAtMs()) {
                triageMark = null;
            }
            TriageMark.Done done = triageMark instanceof TriageMark.Done ? (TriageMark.Done) triageMark : null;
            TriageVerdict verdict = done != null ? done.getVerdict() : null;
            NoticeHint noticeHint = this.items.get(noticeRecord.getKey());
            if (verdict != null) {
                if (verdict.getDecision() != TriageDecision.Surface) {
                    this.items.remove(noticeRecord.getKey());
                } else if (noticeHint == null || noticeHint.getPostedAtMs() < noticeRecord.getPostedAtMs()) {
                    Long l = this.acked.get(noticeRecord.getKey());
                    if ((l != null ? l.longValue() : Long.MIN_VALUE) < noticeRecord.getPostedAtMs()) {
                        this.items.put(noticeRecord.getKey(), new NoticeHint(noticeRecord.getKey(), noticeRecord.getPackageName(), noticeRecord.getPostedAtMs(), noticeRecord.getTitle(), noticeRecord.getSaid(), verdict.getReason(), false, 64, null));
                    }
                }
            }
        }
        trim();
        publish();
    }

    public final synchronized void dismissed(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        NoticeHint noticeHintRemove = this.items.remove(key);
        if (noticeHintRemove == null) {
            return;
        }
        if (!noticeHintRemove.getSeen()) {
            String packageName = noticeHintRemove.getPackageName();
            HashMap<String, HintFeedback> map = this.feedback;
            HashMap<String, HintFeedback> map2 = map;
            HintFeedback hintFeedback = map.get(packageName);
            if (hintFeedback == null) {
                hintFeedback = new HintFeedback(0, 0, 3, null);
            }
            map2.put(packageName, HintFeedback.copy$default(hintFeedback, 0, hintFeedback.getDismissedUnseen() + 1, 1, null));
        }
        this.acked.remove(key);
        publish();
    }

    public final synchronized void withdraw(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.items.remove(key) == null) {
            return;
        }
        this.acked.remove(key);
        publish();
    }

    public final synchronized void markSeen(List<NoticeHint> shown) {
        Intrinsics.checkNotNullParameter(shown, "shown");
        boolean z = false;
        for (NoticeHint noticeHint : shown) {
            NoticeHint noticeHint2 = this.items.get(noticeHint.getKey());
            if (noticeHint2 != null && !noticeHint2.getSeen() && noticeHint2.getPostedAtMs() == noticeHint.getPostedAtMs()) {
                this.items.put(noticeHint.getKey(), noticeHint2.copy((63 & 1) != 0 ? noticeHint2.key : null, (63 & 2) != 0 ? noticeHint2.packageName : null, (63 & 4) != 0 ? noticeHint2.postedAtMs : 0L, (63 & 8) != 0 ? noticeHint2.title : null, (63 & 16) != 0 ? noticeHint2.text : null, (63 & 32) != 0 ? noticeHint2.reason : null, (63 & 64) != 0 ? noticeHint2.seen : true));
                HashMap<String, Long> map = this.acked;
                String key = noticeHint.getKey();
                Long l = this.acked.get(noticeHint.getKey());
                map.put(key, Long.valueOf(Math.max(l != null ? l.longValue() : Long.MIN_VALUE, noticeHint2.getPostedAtMs())));
                String packageName = noticeHint2.getPackageName();
                HashMap<String, HintFeedback> map2 = this.feedback;
                HashMap<String, HintFeedback> map3 = map2;
                HintFeedback hintFeedback = map2.get(packageName);
                if (hintFeedback == null) {
                    hintFeedback = new HintFeedback(0, 0, 3, null);
                }
                map3.put(packageName, HintFeedback.copy$default(hintFeedback, hintFeedback.getSeen() + 1, 0, 2, null));
                z = true;
            }
        }
        if (z) {
            publish();
        }
    }

    private final void trim() {
        if (this.items.size() <= this.limit) {
            return;
        }
        Collection<NoticeHint> collectionValues = this.items.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (NoticeHint noticeHint : CollectionsKt.drop(CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.wangzan101.mika.core.proactive.NoticeHints$trim$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoticeHint) t2).getPostedAtMs()), Long.valueOf(((NoticeHint) t).getPostedAtMs()));
            }
        }), this.limit)) {
            this.items.remove(noticeHint.getKey());
            HashMap<String, Long> map = this.acked;
            String key = noticeHint.getKey();
            Long l = this.acked.get(noticeHint.getKey());
            map.put(key, Long.valueOf(Math.max(l != null ? l.longValue() : Long.MIN_VALUE, noticeHint.getPostedAtMs())));
        }
    }

    private final void bump(String pkg, Function1<? super HintFeedback, HintFeedback> f) {
        HashMap<String, HintFeedback> map = this.feedback;
        HashMap<String, HintFeedback> map2 = map;
        HintFeedback hintFeedback = map.get(pkg);
        if (hintFeedback == null) {
            hintFeedback = new HintFeedback(0, 0, 3, null);
        }
        map2.put(pkg, f.invoke(hintFeedback));
    }

    private final void publish() {
        MutableStateFlow<State> mutableStateFlow = this.mutable;
        Collection<NoticeHint> collectionValues = this.items.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mutableStateFlow.setValue(new State(CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.wangzan101.mika.core.proactive.NoticeHints$publish$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoticeHint) t2).getPostedAtMs()), Long.valueOf(((NoticeHint) t).getPostedAtMs()));
            }
        }), new HashMap(this.feedback)));
    }
}
