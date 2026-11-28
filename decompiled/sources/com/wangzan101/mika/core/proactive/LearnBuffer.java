package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: LearnBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\r\u0018\u0000 A2\u00020\u0001:\u0002@AB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0016\u0010\u001e\u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010 \u001a\u00020#J$\u0010$\u001a\u0004\u0018\u00010\f2\u0006\u0010%\u001a\u00020\u000f2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00180'J\u0016\u0010+\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u000fJ\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u001c2\u0006\u0010.\u001a\u00020\fJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u001cJ\u0006\u00100\u001a\u000201J\u0006\u00102\u001a\u00020\u0003J \u00103\u001a\u0002012\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0!05J\u0016\u00106\u001a\u0002012\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fJ\u0014\u00109\u001a\u0002012\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0!J\u001a\u0010;\u001a\u0002012\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00180'J\u0006\u0010=\u001a\u000201J\b\u0010>\u001a\u000201H\u0002J\b\u0010?\u001a\u000201H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnBuffer;", "", "capacity", "", "<init>", "(I)V", "events", "Ljava/util/ArrayList;", "Lcom/wangzan101/mika/core/proactive/LearnEvent;", "Lkotlin/collections/ArrayList;", "withdrawn", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "seq", "", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/proactive/LearnBuffer$Summary;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "capture", "", "record", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "newMessages", "", "Lcom/wangzan101/mika/core/proactive/NoticeMessage;", "lines", "messages", "outcome", "", "key", "Lcom/wangzan101/mika/core/proactive/LearnOutcome;", "due", "nowMs", "eligible", "Lkotlin/Function1;", "pendingCount", "getPendingCount", "()I", "forgetKey", "sinceMs", "begin", "packageName", "sending", "abort", "", "fail", RunFacts.LEGACY_FINISH, "topicsBySeq", "", "remapTopic", MainScreenWatch.KEY_FROM, "into", "forgetTopics", "ids", "purge", "keep", "clear", "evict", "publish", "Summary", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LearnBuffer {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String LINE_BREAK = " / ";
    private final int capacity;
    private final ArrayList<LearnEvent> events;
    private final MutableStateFlow<Summary> mutable;
    private long seq;
    private final StateFlow<Summary> state;
    private final HashSet<String> withdrawn;

    public LearnBuffer() {
        this(0, 1, null);
    }

    public LearnBuffer(int i) {
        this.capacity = i;
        this.events = new ArrayList<>();
        this.withdrawn = new HashSet<>();
        int i2 = 0;
        MutableStateFlow<Summary> MutableStateFlow = StateFlowKt.MutableStateFlow(new Summary(i2, i2, 3, null));
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ LearnBuffer(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 200 : i);
    }

    /* JADX INFO: compiled from: LearnBuffer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnBuffer$Summary;", "", "total", "", "pending", "<init>", "(II)V", "getTotal", "()I", "getPending", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        private final int pending;
        private final int total;

        /* JADX WARN: Illegal instructions before constructor call */
        public Summary() {
            int i = 0;
            this(i, i, 3, null);
        }

        public static /* synthetic */ Summary copy$default(Summary summary, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = summary.total;
            }
            if ((i3 & 2) != 0) {
                i2 = summary.pending;
            }
            return summary.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPending() {
            return this.pending;
        }

        public final Summary copy(int total, int pending) {
            return new Summary(total, pending);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return this.total == summary.total && this.pending == summary.pending;
        }

        public int hashCode() {
            return (Integer.hashCode(this.total) * 31) + Integer.hashCode(this.pending);
        }

        public String toString() {
            return "Summary(total=" + this.total + ", pending=" + this.pending + ")";
        }

        public Summary(int i, int i2) {
            this.total = i;
            this.pending = i2;
        }

        public /* synthetic */ Summary(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
        }

        public final int getPending() {
            return this.pending;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    public final StateFlow<Summary> getState() {
        return this.state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean capture$default(LearnBuffer learnBuffer, NoticeRecord noticeRecord, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return learnBuffer.capture(noticeRecord, list);
    }

    public final boolean capture(NoticeRecord record, List<NoticeMessage> newMessages) throws NoSuchAlgorithmException {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(newMessages, "newMessages");
        String strClean$core = NoticeFilter.INSTANCE.clean$core(record.getTitle(), 120);
        String strClean$core2 = NoticeFilter.INSTANCE.clean$core(newMessages.isEmpty() ? record.getSaid() : lines(newMessages), 200);
        if (strClean$core.length() == 0 && strClean$core2.length() == 0) {
            return false;
        }
        long jFingerprint = Companion.fingerprint(strClean$core + "\u0000" + strClean$core2);
        ArrayList<LearnEvent> arrayList = this.events;
        ListIterator<LearnEvent> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            LearnEvent learnEventPrevious = listIterator.previous();
            if (Intrinsics.areEqual(learnEventPrevious.getKey(), record.getKey()) && learnEventPrevious.getSig() == jFingerprint) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex >= 0 && Math.abs(record.getPostedAtMs() - this.events.get(iNextIndex).getSeenAtMs()) < LearnTuning.REPEAT_WINDOW_MS) {
            ArrayList<LearnEvent> arrayList2 = this.events;
            LearnEvent learnEvent = arrayList2.get(iNextIndex);
            arrayList2.set(iNextIndex, learnEvent.copy((8063 & 1) != 0 ? learnEvent.seq : 0L, (8063 & 2) != 0 ? learnEvent.key : null, (8063 & 4) != 0 ? learnEvent.packageName : null, (8063 & 8) != 0 ? learnEvent.postedAtMs : 0L, (8063 & 16) != 0 ? learnEvent.title : null, (8063 & 32) != 0 ? learnEvent.text : null, (8063 & 64) != 0 ? learnEvent.outcome : null, (8063 & 128) != 0 ? learnEvent.state : null, (8063 & 256) != 0 ? learnEvent.topics : null, (8063 & 512) != 0 ? learnEvent.sig : 0L, (8063 & 1024) != 0 ? learnEvent.group : null, (8063 & 2048) != 0 ? learnEvent.seenAtMs : Math.max(this.events.get(iNextIndex).getSeenAtMs(), record.getPostedAtMs()), (8063 & 4096) != 0 ? learnEvent.titleIsSpeaker : false));
            return false;
        }
        this.withdrawn.remove(record.getKey());
        ArrayList<LearnEvent> arrayList3 = this.events;
        long j = this.seq + 1;
        this.seq = j;
        arrayList3.add(new LearnEvent(j, record.getKey(), record.getPackageName(), record.getPostedAtMs(), strClean$core, strClean$core2, null, null, null, jFingerprint, record.getGroup(), 0L, record.getTitleIsSpeaker(), 2496, null));
        evict();
        publish();
        return true;
    }

    private final String lines(List<NoticeMessage> messages) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (NoticeMessage noticeMessage : CollectionsKt.asReversed(messages)) {
            if (arrayList.size() >= 5) {
                break;
            }
            String strClean$core = NoticeFilter.INSTANCE.clean$core(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{noticeMessage.getSender(), noticeMessage.getText()}), ": ", null, null, 0, null, null, 62, null), 200);
            if (strClean$core.length() != 0) {
                int length = strClean$core.length() + (arrayList.isEmpty() ? 0 : 3);
                ArrayList arrayList2 = arrayList;
                if (!arrayList2.isEmpty() && i + length > 200) {
                    break;
                }
                arrayList2.add(strClean$core);
                i += length;
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.asReversedMutable(arrayList), LINE_BREAK, null, null, 0, null, null, 62, null);
    }

    public final Set<String> outcome(String key, LearnOutcome outcome) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (!this.withdrawn.remove(key) && outcome != LearnOutcome.None) {
            ArrayList<LearnEvent> arrayList = this.events;
            ListIterator<LearnEvent> listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (Intrinsics.areEqual(listIterator.previous().getKey(), key)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            int i = iNextIndex;
            if (i < 0) {
                return SetsKt.emptySet();
            }
            LearnEvent learnEvent = this.events.get(i);
            Intrinsics.checkNotNullExpressionValue(learnEvent, "get(...)");
            LearnEvent learnEvent2 = learnEvent;
            if (learnEvent2.getOutcome() != LearnOutcome.None) {
                return SetsKt.emptySet();
            }
            this.events.set(i, learnEvent2.copy((8063 & 1) != 0 ? learnEvent2.seq : 0L, (8063 & 2) != 0 ? learnEvent2.key : null, (8063 & 4) != 0 ? learnEvent2.packageName : null, (8063 & 8) != 0 ? learnEvent2.postedAtMs : 0L, (8063 & 16) != 0 ? learnEvent2.title : null, (8063 & 32) != 0 ? learnEvent2.text : null, (8063 & 64) != 0 ? learnEvent2.outcome : outcome, (8063 & 128) != 0 ? learnEvent2.state : null, (8063 & 256) != 0 ? learnEvent2.topics : null, (8063 & 512) != 0 ? learnEvent2.sig : 0L, (8063 & 1024) != 0 ? learnEvent2.group : null, (8063 & 2048) != 0 ? learnEvent2.seenAtMs : 0L, (8063 & 4096) != 0 ? learnEvent2.titleIsSpeaker : false));
            return learnEvent2.getState() == LearnEvent.State.Done ? learnEvent2.getTopics() : SetsKt.emptySet();
        }
        return SetsKt.emptySet();
    }

    public final String due(long nowMs, Function1<? super String, Boolean> eligible) {
        Object next;
        Intrinsics.checkNotNullParameter(eligible, "eligible");
        ArrayList<LearnEvent> arrayList = this.events;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            LearnEvent learnEvent = (LearnEvent) obj;
            if (learnEvent.getState() == LearnEvent.State.Pending && eligible.invoke(learnEvent.getPackageName()).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList2) {
            String packageName = ((LearnEvent) obj2).getPackageName();
            Object obj3 = linkedHashMap.get(packageName);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(packageName, obj3);
            }
            ((List) obj3).add(obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            List list = (List) entry.getValue();
            if (list.size() < 12) {
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                long postedAtMs = ((LearnEvent) it.next()).getPostedAtMs();
                while (it.hasNext()) {
                    long postedAtMs2 = ((LearnEvent) it.next()).getPostedAtMs();
                    if (postedAtMs > postedAtMs2) {
                        postedAtMs = postedAtMs2;
                    }
                }
                if (nowMs - postedAtMs >= 1800000) {
                }
            }
            linkedHashMap2.put(entry.getKey(), entry.getValue());
        }
        Iterator it2 = linkedHashMap2.entrySet().iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                Iterator it3 = ((List) ((Map.Entry) next).getValue()).iterator();
                if (!it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                long postedAtMs3 = ((LearnEvent) it3.next()).getPostedAtMs();
                while (it3.hasNext()) {
                    long postedAtMs4 = ((LearnEvent) it3.next()).getPostedAtMs();
                    if (postedAtMs3 > postedAtMs4) {
                        postedAtMs3 = postedAtMs4;
                    }
                }
                do {
                    Object next2 = it2.next();
                    Iterator it4 = ((List) ((Map.Entry) next2).getValue()).iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    long postedAtMs5 = ((LearnEvent) it4.next()).getPostedAtMs();
                    while (it4.hasNext()) {
                        long postedAtMs6 = ((LearnEvent) it4.next()).getPostedAtMs();
                        if (postedAtMs5 > postedAtMs6) {
                            postedAtMs5 = postedAtMs6;
                        }
                    }
                    if (postedAtMs3 > postedAtMs5) {
                        next = next2;
                        postedAtMs3 = postedAtMs5;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return (String) entry2.getKey();
        }
        return null;
    }

    public final int getPendingCount() {
        ArrayList<LearnEvent> arrayList = this.events;
        int i = 0;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                if (((LearnEvent) it.next()).getState() == LearnEvent.State.Pending && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public final boolean forgetKey(final String key, final long sinceMs) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.withdrawn.add(key);
        boolean zRemoveAll = CollectionsKt.removeAll((List) this.events, new Function1() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnBuffer.forgetKey$lambda$9(key, sinceMs, (LearnEvent) obj));
            }
        });
        if (zRemoveAll) {
            publish();
        }
        return zRemoveAll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forgetKey$lambda$9(String str, long j, LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getKey(), str) && it.getState() == LearnEvent.State.Pending && it.getPostedAtMs() >= j;
    }

    public final List<LearnEvent> begin(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ArrayList<LearnEvent> arrayList = this.events;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                if (((LearnEvent) it.next()).getState() == LearnEvent.State.Sending) {
                    throw new IllegalStateException("a batch is already in flight".toString());
                }
            }
        }
        ArrayList<LearnEvent> arrayList2 = this.events;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            LearnEvent learnEvent = (LearnEvent) obj;
            if (learnEvent.getState() == LearnEvent.State.Pending && Intrinsics.areEqual(learnEvent.getPackageName(), packageName)) {
                arrayList3.add(obj);
            }
        }
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList3, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LearnBuffer.begin$lambda$13((LearnEvent) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LearnBuffer.begin$lambda$14((LearnEvent) obj2);
            }
        })), 12);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it2 = listTake.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Long.valueOf(((LearnEvent) it2.next()).getSeq()));
        }
        final Set set = CollectionsKt.toSet(arrayList4);
        this.events.replaceAll(new UnaryOperator() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return LearnBuffer.begin$lambda$16(set, (LearnEvent) obj2);
            }
        });
        publish();
        return sending();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable begin$lambda$13(LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getPostedAtMs());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable begin$lambda$14(LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getSeq());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnEvent begin$lambda$16(Set set, LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(Long.valueOf(it.getSeq())) ? it.copy((8063 & 1) != 0 ? it.seq : 0L, (8063 & 2) != 0 ? it.key : null, (8063 & 4) != 0 ? it.packageName : null, (8063 & 8) != 0 ? it.postedAtMs : 0L, (8063 & 16) != 0 ? it.title : null, (8063 & 32) != 0 ? it.text : null, (8063 & 64) != 0 ? it.outcome : null, (8063 & 128) != 0 ? it.state : LearnEvent.State.Sending, (8063 & 256) != 0 ? it.topics : null, (8063 & 512) != 0 ? it.sig : 0L, (8063 & 1024) != 0 ? it.group : null, (8063 & 2048) != 0 ? it.seenAtMs : 0L, (8063 & 4096) != 0 ? it.titleIsSpeaker : false) : it;
    }

    public final List<LearnEvent> sending() {
        ArrayList<LearnEvent> arrayList = this.events;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((LearnEvent) obj).getState() == LearnEvent.State.Sending) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LearnBuffer.sending$lambda$18((LearnEvent) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LearnBuffer.sending$lambda$19((LearnEvent) obj2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sending$lambda$18(LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getPostedAtMs());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sending$lambda$19(LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getSeq());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnEvent abort$lambda$20(LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getState() == LearnEvent.State.Sending ? it.copy((8063 & 1) != 0 ? it.seq : 0L, (8063 & 2) != 0 ? it.key : null, (8063 & 4) != 0 ? it.packageName : null, (8063 & 8) != 0 ? it.postedAtMs : 0L, (8063 & 16) != 0 ? it.title : null, (8063 & 32) != 0 ? it.text : null, (8063 & 64) != 0 ? it.outcome : null, (8063 & 128) != 0 ? it.state : LearnEvent.State.Pending, (8063 & 256) != 0 ? it.topics : null, (8063 & 512) != 0 ? it.sig : 0L, (8063 & 1024) != 0 ? it.group : null, (8063 & 2048) != 0 ? it.seenAtMs : 0L, (8063 & 4096) != 0 ? it.titleIsSpeaker : false) : it;
    }

    public final void abort() {
        this.events.replaceAll(new UnaryOperator() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return LearnBuffer.abort$lambda$20((LearnEvent) obj);
            }
        });
        publish();
    }

    public final int fail() {
        int size = this.events.size();
        CollectionsKt.removeAll((List) this.events, new Function1() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnBuffer.fail$lambda$21((LearnEvent) obj));
            }
        });
        publish();
        return size - this.events.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fail$lambda$21(LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getState() == LearnEvent.State.Sending;
    }

    public final void finish(final Map<Long, ? extends Set<String>> topicsBySeq) {
        Intrinsics.checkNotNullParameter(topicsBySeq, "topicsBySeq");
        this.events.replaceAll(new UnaryOperator() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return LearnBuffer.finish$lambda$22(topicsBySeq, (LearnEvent) obj);
            }
        });
        publish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnEvent finish$lambda$22(Map map, LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getState() != LearnEvent.State.Sending) {
            return it;
        }
        LearnEvent.State state = LearnEvent.State.Done;
        Set setEmptySet = (Set) map.get(Long.valueOf(it.getSeq()));
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        return it.copy((8063 & 1) != 0 ? it.seq : 0L, (8063 & 2) != 0 ? it.key : null, (8063 & 4) != 0 ? it.packageName : null, (8063 & 8) != 0 ? it.postedAtMs : 0L, (8063 & 16) != 0 ? it.title : "", (8063 & 32) != 0 ? it.text : "", (8063 & 64) != 0 ? it.outcome : null, (8063 & 128) != 0 ? it.state : state, (8063 & 256) != 0 ? it.topics : setEmptySet, (8063 & 512) != 0 ? it.sig : 0L, (8063 & 1024) != 0 ? it.group : null, (8063 & 2048) != 0 ? it.seenAtMs : 0L, (8063 & 4096) != 0 ? it.titleIsSpeaker : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnEvent remapTopic$lambda$23(String str, String str2, LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopics().contains(str) ? it.copy((8063 & 1) != 0 ? it.seq : 0L, (8063 & 2) != 0 ? it.key : null, (8063 & 4) != 0 ? it.packageName : null, (8063 & 8) != 0 ? it.postedAtMs : 0L, (8063 & 16) != 0 ? it.title : null, (8063 & 32) != 0 ? it.text : null, (8063 & 64) != 0 ? it.outcome : null, (8063 & 128) != 0 ? it.state : null, (8063 & 256) != 0 ? it.topics : SetsKt.plus((Set<? extends String>) SetsKt.minus(it.getTopics(), str), str2), (8063 & 512) != 0 ? it.sig : 0L, (8063 & 1024) != 0 ? it.group : null, (8063 & 2048) != 0 ? it.seenAtMs : 0L, (8063 & 4096) != 0 ? it.titleIsSpeaker : false) : it;
    }

    public final void remapTopic(final String from, final String into) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(into, "into");
        this.events.replaceAll(new UnaryOperator() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda8
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return LearnBuffer.remapTopic$lambda$23(from, into, (LearnEvent) obj);
            }
        });
    }

    public final void forgetTopics(final Set<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.isEmpty()) {
            return;
        }
        this.events.replaceAll(new UnaryOperator() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return LearnBuffer.forgetTopics$lambda$24(ids, (LearnEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnEvent forgetTopics$lambda$24(Set set, LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> topics = it.getTopics();
        if (!(topics instanceof Collection) || !topics.isEmpty()) {
            Iterator<T> it2 = topics.iterator();
            while (it2.hasNext()) {
                if (set.contains((String) it2.next())) {
                    return it.copy((8063 & 1) != 0 ? it.seq : 0L, (8063 & 2) != 0 ? it.key : null, (8063 & 4) != 0 ? it.packageName : null, (8063 & 8) != 0 ? it.postedAtMs : 0L, (8063 & 16) != 0 ? it.title : null, (8063 & 32) != 0 ? it.text : null, (8063 & 64) != 0 ? it.outcome : null, (8063 & 128) != 0 ? it.state : null, (8063 & 256) != 0 ? it.topics : SetsKt.minus((Set) it.getTopics(), (Iterable) set), (8063 & 512) != 0 ? it.sig : 0L, (8063 & 1024) != 0 ? it.group : null, (8063 & 2048) != 0 ? it.seenAtMs : 0L, (8063 & 4096) != 0 ? it.titleIsSpeaker : false);
                }
            }
        }
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean purge$lambda$25(Function1 function1, LearnEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it.getState() == LearnEvent.State.Sending || ((Boolean) function1.invoke(it.getPackageName())).booleanValue()) ? false : true;
    }

    public final void purge(final Function1<? super String, Boolean> keep) {
        Intrinsics.checkNotNullParameter(keep, "keep");
        if (CollectionsKt.removeAll((List) this.events, new Function1() { // from class: com.wangzan101.mika.core.proactive.LearnBuffer$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnBuffer.purge$lambda$25(keep, (LearnEvent) obj));
            }
        })) {
            publish();
        }
    }

    public final void clear() {
        this.events.clear();
        publish();
    }

    private final void evict() {
        int iIntValue;
        while (this.events.size() > this.capacity) {
            Iterator<LearnEvent> it = this.events.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                iIntValue = -1;
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (it.next().getState() == LearnEvent.State.Done) {
                    break;
                } else {
                    i2++;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Iterator<LearnEvent> it2 = this.events.iterator();
                while (it2.hasNext()) {
                    if (it2.next().getState() == LearnEvent.State.Pending) {
                        iIntValue = i;
                        break;
                    }
                    i++;
                }
            }
            if (iIntValue < 0) {
                return;
            } else {
                this.events.remove(iIntValue);
            }
        }
    }

    private final void publish() {
        this.mutable.setValue(new Summary(this.events.size(), getPendingCount()));
    }

    /* JADX INFO: compiled from: LearnBuffer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnBuffer$Companion;", "", "<init>", "()V", "LINE_BREAK", "", "fingerprint", "", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long fingerprint(String s) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(s, "s");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = s.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            long j = 0;
            for (int i = 0; i < 8; i++) {
                j = (j << 8) | (((long) bArrDigest[i]) & 255);
            }
            return j;
        }
    }
}
