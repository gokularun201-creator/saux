package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: NoticeInbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 52\u00020\u0001:\u000245B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000fJ\u000e\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\u000eJ\u0014\u0010&\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0(J\u001a\u0010)\u001a\u00020!2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020,0+J\u0006\u0010-\u001a\u00020!J\u0006\u0010.\u001a\u00020\u001bJ\u0010\u0010/\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000fH\u0002J\b\u00100\u001a\u00020!H\u0002J\b\u00101\u001a\u00020\u0006H\u0002J\b\u00102\u001a\u00020!H\u0002J\b\u00103\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0011\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012j\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00066"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeInbox;", "", "capacity", "", "clock", "Lkotlin/Function0;", "", "zone", "Ljava/time/ZoneId;", "historyLimit", "<init>", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V", "records", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "Lkotlin/collections/LinkedHashMap;", "history", "Ljava/util/HashMap;", "", "Lcom/wangzan101/mika/core/proactive/NoticeLine;", "Lkotlin/collections/HashMap;", "day", "received", AppsAfterTask.KEY_KEPT, "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/proactive/NoticeInbox$Snapshot;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "noteReceived", "", "add", "record", "remove", "key", "retainKeys", "active", "", "removePackages", "keep", "Lkotlin/Function1;", "", "clear", "snapshot", "remember", "dropOrphanHistory", "today", "rollDay", "publish", "Snapshot", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeInbox {
    public static final int DEFAULT_CAPACITY = 200;
    public static final int HISTORY_LIMIT = 10;
    private final int capacity;
    private final Function0<Long> clock;
    private long day;
    private final HashMap<String, List<NoticeLine>> history;
    private final int historyLimit;
    private int kept;
    private final MutableStateFlow<Snapshot> mutable;
    private int received;
    private final LinkedHashMap<String, NoticeRecord> records;
    private final StateFlow<Snapshot> state;
    private final Function0<ZoneId> zone;

    public NoticeInbox() {
        this(0, null, null, 0, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoticeInbox(int i, Function0<Long> clock, Function0<? extends ZoneId> zone, int i2) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.capacity = i;
        this.clock = clock;
        this.zone = zone;
        this.historyLimit = i2;
        this.records = new LinkedHashMap<>();
        this.history = new HashMap<>();
        this.day = today();
        MutableStateFlow<Snapshot> MutableStateFlow = StateFlowKt.MutableStateFlow(new Snapshot(CollectionsKt.emptyList(), this.day, 0, 0, null, 16, null));
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeInbox$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeInbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeInbox$2, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeInbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<ZoneId> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, ZoneId.class, "systemDefault", "systemDefault()Ljava/time/ZoneId;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ZoneId invoke() {
            return ZoneId.systemDefault();
        }
    }

    public /* synthetic */ NoticeInbox(int i, AnonymousClass1 anonymousClass1, AnonymousClass2 anonymousClass2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 200 : i, (i3 & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i3 & 4) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2, (i3 & 8) != 0 ? 10 : i2);
    }

    /* JADX INFO: compiled from: NoticeInbox.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u001b\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\u000bHÆ\u0003JS\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020\fHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R#\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeInbox$Snapshot;", "", "records", "", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "day", "", "received", "", AppsAfterTask.KEY_KEPT, "history", "", "", "Lcom/wangzan101/mika/core/proactive/NoticeLine;", "<init>", "(Ljava/util/List;JIILjava/util/Map;)V", "getRecords", "()Ljava/util/List;", "getDay", "()J", "getReceived", "()I", "getKept", "getHistory", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        private final long day;
        private final Map<String, List<NoticeLine>> history;
        private final int kept;
        private final int received;
        private final List<NoticeRecord> records;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, List list, long j, int i, int i2, Map map, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = snapshot.records;
            }
            if ((i3 & 2) != 0) {
                j = snapshot.day;
            }
            long j2 = j;
            if ((i3 & 4) != 0) {
                i = snapshot.received;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                i2 = snapshot.kept;
            }
            int i5 = i2;
            if ((i3 & 16) != 0) {
                map = snapshot.history;
            }
            return snapshot.copy(list, j2, i4, i5, map);
        }

        public final List<NoticeRecord> component1() {
            return this.records;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDay() {
            return this.day;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getReceived() {
            return this.received;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getKept() {
            return this.kept;
        }

        public final Map<String, List<NoticeLine>> component5() {
            return this.history;
        }

        public final Snapshot copy(List<NoticeRecord> records, long day, int received, int kept, Map<String, ? extends List<NoticeLine>> history) {
            Intrinsics.checkNotNullParameter(records, "records");
            Intrinsics.checkNotNullParameter(history, "history");
            return new Snapshot(records, day, received, kept, history);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.records, snapshot.records) && this.day == snapshot.day && this.received == snapshot.received && this.kept == snapshot.kept && Intrinsics.areEqual(this.history, snapshot.history);
        }

        public int hashCode() {
            return (((((((this.records.hashCode() * 31) + Long.hashCode(this.day)) * 31) + Integer.hashCode(this.received)) * 31) + Integer.hashCode(this.kept)) * 31) + this.history.hashCode();
        }

        public String toString() {
            return "Snapshot(records=" + this.records + ", day=" + this.day + ", received=" + this.received + ", kept=" + this.kept + ", history=" + this.history + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Snapshot(List<NoticeRecord> records, long j, int i, int i2, Map<String, ? extends List<NoticeLine>> history) {
            Intrinsics.checkNotNullParameter(records, "records");
            Intrinsics.checkNotNullParameter(history, "history");
            this.records = records;
            this.day = j;
            this.received = i;
            this.kept = i2;
            this.history = history;
        }

        public final List<NoticeRecord> getRecords() {
            return this.records;
        }

        public final long getDay() {
            return this.day;
        }

        public final int getReceived() {
            return this.received;
        }

        public final int getKept() {
            return this.kept;
        }

        public /* synthetic */ Snapshot(List list, long j, int i, int i2, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, j, i, i2, (i3 & 16) != 0 ? MapsKt.emptyMap() : map);
        }

        public final Map<String, List<NoticeLine>> getHistory() {
            return this.history;
        }
    }

    public final StateFlow<Snapshot> getState() {
        return this.state;
    }

    public final synchronized void noteReceived() {
        rollDay();
        this.received++;
        publish();
    }

    public final synchronized void add(NoticeRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        rollDay();
        this.kept++;
        this.records.remove(record.getKey());
        this.records.put(record.getKey(), record);
        remember(record);
        while (this.records.size() > this.capacity) {
            LinkedHashMap<String, NoticeRecord> linkedHashMap = this.records;
            Set<String> setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap.remove(CollectionsKt.first(setKeySet));
        }
        dropOrphanHistory();
        publish();
    }

    public final synchronized void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.history.remove(key);
        if (this.records.remove(key) != null) {
            publish();
        }
    }

    public final synchronized int retainKeys(Set<String> active) {
        Intrinsics.checkNotNullParameter(active, "active");
        Set<String> setKeySet = this.records.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!active.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return 0;
        }
        for (String str : arrayList2) {
            this.records.remove(str);
            this.history.remove(str);
        }
        publish();
        return arrayList2.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removePackages$lambda$2(Function1 function1, NoticeRecord it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !((Boolean) function1.invoke(it.getPackageName())).booleanValue();
    }

    public final synchronized void removePackages(final Function1<? super String, Boolean> keep) {
        Intrinsics.checkNotNullParameter(keep, "keep");
        Collection<NoticeRecord> collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (CollectionsKt.removeAll(collectionValues, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeInbox$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NoticeInbox.removePackages$lambda$2(keep, (NoticeRecord) obj));
            }
        })) {
            dropOrphanHistory();
            publish();
        }
    }

    public final synchronized void clear() {
        this.records.clear();
        this.history.clear();
        publish();
    }

    public final synchronized Snapshot snapshot() {
        rollDay();
        publish();
        return this.mutable.getValue();
    }

    private final void remember(NoticeRecord record) {
        if (!record.getMessages().isEmpty()) {
            this.history.remove(record.getKey());
            return;
        }
        List<NoticeLine> listEmptyList = this.history.get(record.getKey());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        NoticeLine noticeLine = (NoticeLine) CollectionsKt.lastOrNull((List) listEmptyList);
        if (noticeLine != null && Intrinsics.areEqual(noticeLine.getTitle(), record.getTitle()) && Intrinsics.areEqual(noticeLine.getText(), record.getSaid())) {
            return;
        }
        this.history.put(record.getKey(), CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends NoticeLine>) listEmptyList, new NoticeLine(record.getTitle(), record.getSaid(), record.getPostedAtMs())), this.historyLimit));
    }

    private final void dropOrphanHistory() {
        Set<String> setKeySet = this.history.keySet();
        Set<String> setKeySet2 = this.records.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        setKeySet.retainAll(setKeySet2);
    }

    private final long today() {
        return Instant.ofEpochMilli(this.clock.invoke().longValue()).atZone(this.zone.invoke()).toLocalDate().toEpochDay();
    }

    private final void rollDay() {
        long j = today();
        if (j != this.day) {
            this.day = j;
            this.received = 0;
            this.kept = 0;
        }
    }

    private final void publish() {
        MutableStateFlow<Snapshot> mutableStateFlow = this.mutable;
        Collection<NoticeRecord> collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mutableStateFlow.setValue(new Snapshot(CollectionsKt.toList(collectionValues), this.day, this.received, this.kept, new HashMap(this.history)));
    }
}
