package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: TriagePlanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 Y2\u00020\u0001:\u0002XYB5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020\u0006J\u0010\u0010,\u001a\u0004\u0018\u00010\u00132\u0006\u0010-\u001a\u00020\u001bJ\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u001dJ\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002010\u001dJ\u0006\u00102\u001a\u000203J&\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u0002052\u0006\u0010>\u001a\u0002052\u0006\u0010?\u001a\u0002052\u0006\u0010\u0017\u001a\u00020\u0006J\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u001a2\u0006\u0010B\u001a\u00020\u0012J\"\u0010C\u001a\u00020)2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020E0\u001d2\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010F\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010G\u001a\u00020)J\u000e\u0010H\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010I\u001a\u00020)J\u000e\u0010J\u001a\u0002052\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010K\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010L\u001a\u00020)J\u0010\u0010M\u001a\u00020)2\u0006\u0010N\u001a\u00020\u0006H\u0002J\u0010\u0010O\u001a\u0002052\u0006\u0010P\u001a\u00020\u001bH\u0002J\u0010\u0010/\u001a\u0002052\u0006\u0010P\u001a\u00020\u001bH\u0002J\u001c\u0010Q\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060 \u0018\u00010\u001aH\u0002J\u0010\u0010R\u001a\u0002052\u0006\u0010P\u001a\u00020\u001bH\u0002J\u0010\u0010S\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u0006H\u0002J\u0010\u0010U\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u0012H\u0002J\u0010\u0010W\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00160\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0016`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0006`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001a0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060 \u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000RJ\u0010\"\u001a>\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060#j\b\u0012\u0004\u0012\u00020\u0006`$0\u0011j\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060#j\b\u0012\u0004\u0012\u00020\u0006`$`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010'R\u0011\u00104\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006Z"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlanner;", "", "zone", "Lkotlin/Function0;", "Ljava/time/ZoneId;", "windowMs", "", "batchMax", "", "surfaceCap", "<init>", "(Lkotlin/jvm/functions/Function0;JII)V", "getSurfaceCap", "()I", "setSurfaceCap", "(I)V", "marks", "Ljava/util/HashMap;", "", "Lcom/wangzan101/mika/core/proactive/TriageMark;", "Lkotlin/collections/HashMap;", "cools", "Lcom/wangzan101/mika/core/proactive/TriagePlanner$Cool;", "nowMs", "firstAt", "records", "", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "history", "", "Lcom/wangzan101/mika/core/proactive/NoticeLine;", "inFlight", "Lkotlin/Pair;", "inFlightPackage", "surfaced", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "surfacedDay", "budgetOutDay", "Ljava/lang/Long;", "sync", "", "snapshot", "Lcom/wangzan101/mika/core/proactive/NoticeInbox$Snapshot;", "mark", "record", "pending", "cooling", "pendingApps", "Lcom/wangzan101/mika/core/proactive/PendingApp;", "counts", "Lcom/wangzan101/mika/core/proactive/TriageCounts;", "inFlightNow", "", "getInFlightNow", "()Z", "inFlightApp", "getInFlightApp", "()Ljava/lang/String;", "plan", "Lcom/wangzan101/mika/core/proactive/TriagePlan;", "unlocked", "busy", "budgetLeft", "begin", "Lcom/wangzan101/mika/core/proactive/TriageItem;", "packageName", RunFacts.LEGACY_FINISH, "verdicts", "Lcom/wangzan101/mika/core/proactive/TriageVerdict;", "fail", "abort", "budgetExhausted", "clearBudgetLatch", "budgetLatched", "retryFailed", "clear", "refresh", MainScreenWatch.KEY_NOW, "unjudged", "r", "takeBatch", "sending", "dayOf", "ms", "fingerprint", "key", "rollDay", "Cool", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TriagePlanner {
    private static final long MINUTE_MS = 60000;
    public static final int SURFACE_CAP_PER_APP = 10;
    public static final long SURFACE_COOLDOWN_MS = 1800000;
    public static final long WINDOW_MS = 20000;
    private final int batchMax;
    private Long budgetOutDay;
    private final HashMap<String, Cool> cools;
    private final HashMap<String, Long> firstAt;
    private Map<String, ? extends List<NoticeLine>> history;
    private List<Pair<String, Long>> inFlight;
    private String inFlightPackage;
    private final HashMap<String, TriageMark> marks;
    private long nowMs;
    private List<NoticeRecord> records;
    private int surfaceCap;
    private final HashMap<String, HashSet<Long>> surfaced;
    private long surfacedDay;
    private final long windowMs;
    private final Function0<ZoneId> zone;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Long> BACKOFF_MS = CollectionsKt.listOf((Object[]) new Long[]{120000L, 300000L, 900000L, 1800000L});

    public TriagePlanner() {
        this(null, 0L, 0, 0, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.TriagePlanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<ZoneId> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ZoneId.class, "systemDefault", "systemDefault()Ljava/time/ZoneId;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ZoneId invoke() {
            return ZoneId.systemDefault();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TriagePlanner(Function0<? extends ZoneId> zone, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.zone = zone;
        this.windowMs = j;
        this.batchMax = i;
        this.surfaceCap = i2;
        this.marks = new HashMap<>();
        this.cools = new HashMap<>();
        this.nowMs = Long.MIN_VALUE;
        this.firstAt = new HashMap<>();
        this.records = CollectionsKt.emptyList();
        this.history = MapsKt.emptyMap();
        this.surfaced = new HashMap<>();
        this.surfacedDay = Long.MIN_VALUE;
    }

    public /* synthetic */ TriagePlanner(AnonymousClass1 anonymousClass1, long j, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i3 & 2) != 0 ? 20000L : j, (i3 & 4) != 0 ? 8 : i, (i3 & 8) != 0 ? 10 : i2);
    }

    public final int getSurfaceCap() {
        return this.surfaceCap;
    }

    public final void setSurfaceCap(int i) {
        this.surfaceCap = i;
    }

    public final void sync(NoticeInbox.Snapshot snapshot, long nowMs) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.records = snapshot.getRecords();
        this.history = snapshot.getHistory();
        List<NoticeRecord> list = this.records;
        HashSet hashSet = new HashSet();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((NoticeRecord) it.next()).getKey());
        }
        HashSet hashSet2 = hashSet;
        HashSet hashSet3 = hashSet2;
        this.marks.keySet().retainAll(hashSet3);
        this.cools.keySet().retainAll(hashSet3);
        List<Pair<String, Long>> list2 = this.inFlight;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (hashSet2.contains(((Pair) obj).getFirst())) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        this.inFlight = arrayList;
        for (NoticeRecord noticeRecord : this.records) {
            Cool cool = this.cools.get(noticeRecord.getKey());
            if (cool != null && cool.getNewerAtMs() == null && mark(noticeRecord) == null && !sending(noticeRecord)) {
                this.cools.put(noticeRecord.getKey(), Cool.copy$default(cool, 0L, 0, Long.valueOf(nowMs), 0, 11, null));
            }
        }
        refresh(nowMs);
    }

    public final TriageMark mark(NoticeRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        TriageMark triageMark = this.marks.get(record.getKey());
        if (triageMark == null || triageMark.getPostedAtMs() != record.getPostedAtMs()) {
            return null;
        }
        return triageMark;
    }

    public final Map<String, TriageMark> marks() {
        return new HashMap(this.marks);
    }

    public final List<NoticeRecord> pending() {
        List<NoticeRecord> list = this.records;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NoticeRecord noticeRecord = (NoticeRecord) obj;
            if (unjudged(noticeRecord) && !cooling(noticeRecord)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<NoticeRecord> cooling() {
        List<NoticeRecord> list = this.records;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NoticeRecord noticeRecord = (NoticeRecord) obj;
            if (unjudged(noticeRecord) && cooling(noticeRecord)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Map<String, PendingApp> pendingApps() {
        List<NoticeRecord> listPending = pending();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listPending) {
            String packageName = ((NoticeRecord) obj).getPackageName();
            Object obj2 = linkedHashMap.get(packageName);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(packageName, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            Long l = this.firstAt.get(str);
            linkedHashMap2.put(key, new PendingApp(l != null ? l.longValue() : Long.MAX_VALUE, list.size()));
        }
        return linkedHashMap2;
    }

    public final TriageCounts counts() {
        Iterator<NoticeRecord> it = this.records.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            TriageMark triageMarkMark = mark(it.next());
            if (triageMarkMark instanceof TriageMark.Done) {
                i2++;
            } else if (triageMarkMark instanceof TriageMark.Failed) {
                i++;
            } else if (triageMarkMark != null) {
                throw new NoWhenBranchMatchedException();
            }
        }
        List<NoticeRecord> listCooling = cooling();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listCooling) {
            if (this.marks.get(((NoticeRecord) obj).getKey()) instanceof TriageMark.Failed) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        int size = pending().size();
        int size2 = i + list.size();
        List<Pair<String, Long>> list3 = this.inFlight;
        return new TriageCounts(size, i2, size2, list3 != null ? list3.size() : 0, list2.size());
    }

    public final boolean getInFlightNow() {
        return this.inFlight != null;
    }

    /* JADX INFO: renamed from: getInFlightApp, reason: from getter */
    public final String getInFlightPackage() {
        return this.inFlightPackage;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    public final TriagePlan plan(boolean unlocked, boolean busy, boolean budgetLeft, long nowMs) {
        boolean z;
        refresh(nowMs);
        if (unlocked && this.inFlight != null) {
            return new TriagePlan.Idle(TriagePlan.Why.InFlight);
        }
        if (budgetLeft) {
            Long l = this.budgetOutDay;
            long jDayOf = dayOf(nowMs);
            if (l != null && l.longValue() == jDayOf) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        boolean z2 = z;
        List<NoticeRecord> listCooling = cooling();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listCooling.iterator();
        while (it.hasNext()) {
            Cool cool = this.cools.get(((NoticeRecord) it.next()).getKey());
            Long lValueOf = cool != null ? Long.valueOf(cool.getUntilMs()) : null;
            if (lValueOf != null) {
                arrayList.add(lValueOf);
            }
        }
        return INSTANCE.decide(unlocked, busy, z2, pendingApps(), nowMs, this.windowMs, this.batchMax, (Long) CollectionsKt.minOrNull((Iterable) arrayList));
    }

    public final List<TriageItem> begin(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (this.inFlight != null) {
            throw new IllegalStateException("one batch at a time".toString());
        }
        List<NoticeRecord> listPending = pending();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPending) {
            if (Intrinsics.areEqual(((NoticeRecord) obj).getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.TriagePlanner$begin$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoticeRecord) t).getPostedAtMs()), Long.valueOf(((NoticeRecord) t2).getPostedAtMs()));
            }
        }), this.batchMax);
        if (listTake.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<NoticeRecord> list = listTake;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (NoticeRecord noticeRecord : list) {
            arrayList2.add(TuplesKt.to(noticeRecord.getKey(), Long.valueOf(noticeRecord.getPostedAtMs())));
        }
        this.inFlight = arrayList2;
        this.inFlightPackage = packageName;
        for (NoticeRecord noticeRecord2 : list) {
            Cool cool = this.cools.get(noticeRecord2.getKey());
            if (cool != null) {
                this.cools.put(noticeRecord2.getKey(), Cool.copy$default(cool, 0L, 0, null, 0, 11, null));
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (NoticeRecord noticeRecord3 : list) {
            List<NoticeLine> listEmptyList = this.history.get(noticeRecord3.getKey());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList3.add(new TriageItem(noticeRecord3, listEmptyList));
        }
        return arrayList3;
    }

    public final void finish(Map<String, TriageVerdict> verdicts, long nowMs) throws NoSuchAlgorithmException {
        Object next;
        Intrinsics.checkNotNullParameter(verdicts, "verdicts");
        List<Pair<String, Long>> listTakeBatch = takeBatch();
        if (listTakeBatch == null) {
            return;
        }
        String str = this.inFlightPackage;
        Object obj = null;
        this.inFlightPackage = null;
        if (str == null) {
            return;
        }
        rollDay(nowMs);
        for (Pair<String, Long> pair : listTakeBatch) {
            String strComponent1 = pair.component1();
            long jLongValue = pair.component2().longValue();
            Iterator<T> it = this.records.iterator();
            do {
                if (!it.hasNext()) {
                    next = obj;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((NoticeRecord) next).getKey(), strComponent1));
            NoticeRecord noticeRecord = (NoticeRecord) next;
            if (noticeRecord != null) {
                TriageVerdict triageVerdict = verdicts.get(strComponent1);
                if (triageVerdict == null) {
                    triageVerdict = new TriageVerdict(TriageDecision.Ignore, null, TriageNote.NoVerdict, 2, null);
                }
                if (triageVerdict.getDecision() == TriageDecision.Surface) {
                    HashMap<String, HashSet<Long>> map = this.surfaced;
                    HashSet<Long> hashSet = map.get(str);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map.put(str, hashSet);
                    }
                    HashSet<Long> hashSet2 = hashSet;
                    long jFingerprint = fingerprint(strComponent1);
                    if (!hashSet2.contains(Long.valueOf(jFingerprint))) {
                        if (hashSet2.size() >= this.surfaceCap) {
                            triageVerdict = new TriageVerdict(TriageDecision.Ignore, null, TriageNote.SurfaceCapped, 2, null);
                        } else {
                            hashSet2.add(Long.valueOf(jFingerprint));
                        }
                    }
                }
                this.marks.put(strComponent1, new TriageMark.Done(jLongValue, triageVerdict));
                Cool cool = this.cools.get(strComponent1);
                int verdicts2 = (cool != null ? cool.getVerdicts() : 0) + 1;
                boolean z = noticeRecord.getPostedAtMs() != jLongValue;
                long jCooldownMs = (z && triageVerdict.getDecision() == TriageDecision.Surface) ? INSTANCE.cooldownMs(TriageDecision.Ignore, verdicts2) : INSTANCE.cooldownMs(triageVerdict.getDecision(), verdicts2);
                HashMap<String, Cool> map2 = this.cools;
                long j = nowMs + jCooldownMs;
                Long lValueOf = Long.valueOf(nowMs);
                lValueOf.longValue();
                map2.put(strComponent1, new Cool(j, verdicts2, z ? lValueOf : null, 0, 8, null));
                obj = null;
            }
        }
    }

    public final void fail(long nowMs) {
        Object next;
        List<Pair<String, Long>> listTakeBatch = takeBatch();
        if (listTakeBatch == null) {
            return;
        }
        this.inFlightPackage = null;
        for (Pair<String, Long> pair : listTakeBatch) {
            String strComponent1 = pair.component1();
            long jLongValue = pair.component2().longValue();
            Iterator<T> it = this.records.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((NoticeRecord) next).getKey(), strComponent1));
            NoticeRecord noticeRecord = (NoticeRecord) next;
            if (noticeRecord != null) {
                this.marks.put(strComponent1, new TriageMark.Failed(jLongValue));
                Cool cool = this.cools.get(strComponent1);
                int failures = (cool != null ? cool.getFailures() : 0) + 1;
                HashMap<String, Cool> map = this.cools;
                long jFailureHoldMs = nowMs + INSTANCE.failureHoldMs(failures);
                int verdicts = cool != null ? cool.getVerdicts() : 0;
                Long lValueOf = Long.valueOf(nowMs);
                lValueOf.longValue();
                map.put(strComponent1, new Cool(jFailureHoldMs, verdicts, noticeRecord.getPostedAtMs() != jLongValue ? lValueOf : null, failures));
            }
        }
    }

    public final void abort() {
        this.inFlight = null;
        this.inFlightPackage = null;
    }

    public final void budgetExhausted(long nowMs) {
        abort();
        this.budgetOutDay = Long.valueOf(dayOf(nowMs));
    }

    public final void clearBudgetLatch() {
        this.budgetOutDay = null;
    }

    public final boolean budgetLatched(long nowMs) {
        Long l = this.budgetOutDay;
        return l != null && l.longValue() == dayOf(nowMs);
    }

    public final int retryFailed(long nowMs) {
        List<NoticeRecord> list = this.records;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.marks.get(((NoticeRecord) obj).getKey()) instanceof TriageMark.Failed) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList<NoticeRecord> arrayList3 = arrayList2;
        for (NoticeRecord noticeRecord : arrayList3) {
            this.marks.remove(noticeRecord.getKey());
            Cool cool = this.cools.get(noticeRecord.getKey());
            if (cool != null) {
                this.cools.put(noticeRecord.getKey(), Cool.copy$default(cool, Math.min(cool.getUntilMs(), nowMs), 0, null, 0, 14, null));
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((NoticeRecord) it.next()).getPackageName());
        }
        for (String str : CollectionsKt.toSet(arrayList4)) {
            HashMap<String, Long> map = this.firstAt;
            HashMap<String, Long> map2 = map;
            Long l = map.get(str);
            map2.put(str, Long.valueOf(Math.min(l != null ? l.longValue() : Long.MAX_VALUE, nowMs - this.windowMs)));
        }
        return arrayList2.size();
    }

    public final void clear() {
        this.marks.clear();
        this.cools.clear();
        this.firstAt.clear();
        this.records = CollectionsKt.emptyList();
        this.history = MapsKt.emptyMap();
        abort();
    }

    private final void refresh(long now) {
        long jMax;
        this.nowMs = now;
        List<NoticeRecord> listPending = pending();
        HashSet hashSet = new HashSet();
        Iterator<T> it = listPending.iterator();
        while (it.hasNext()) {
            hashSet.add(((NoticeRecord) it.next()).getPackageName());
        }
        this.firstAt.keySet().retainAll(SetsKt.plus((Set) hashSet, (Iterable) CollectionsKt.listOfNotNull(this.inFlightPackage)));
        for (NoticeRecord noticeRecord : listPending) {
            Cool cool = this.cools.get(noticeRecord.getKey());
            if (cool != null) {
                long untilMs = cool.getUntilMs();
                Long newerAtMs = cool.getNewerAtMs();
                jMax = Math.max(untilMs, newerAtMs != null ? newerAtMs.longValue() : now);
            } else {
                jMax = now;
            }
            HashMap<String, Long> map = this.firstAt;
            String packageName = noticeRecord.getPackageName();
            Long l = this.firstAt.get(noticeRecord.getPackageName());
            map.put(packageName, Long.valueOf(Math.min(l != null ? l.longValue() : Long.MAX_VALUE, jMax)));
        }
        String str = this.inFlightPackage;
        if (str != null) {
            this.firstAt.putIfAbsent(str, Long.valueOf(now));
        }
    }

    private final boolean unjudged(NoticeRecord r) {
        return mark(r) == null && !sending(r);
    }

    private final boolean cooling(NoticeRecord r) {
        Cool cool = this.cools.get(r.getKey());
        return (cool != null ? cool.getUntilMs() : Long.MIN_VALUE) > this.nowMs;
    }

    private final List<Pair<String, Long>> takeBatch() {
        List<Pair<String, Long>> list = this.inFlight;
        this.inFlight = null;
        return list;
    }

    private final boolean sending(NoticeRecord r) {
        List<Pair<String, Long>> list = this.inFlight;
        if (list == null) {
            return false;
        }
        List<Pair<String, Long>> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (Intrinsics.areEqual(pair.getFirst(), r.getKey()) && ((Number) pair.getSecond()).longValue() == r.getPostedAtMs()) {
                return true;
            }
        }
        return false;
    }

    private final long dayOf(long ms) {
        return Instant.ofEpochMilli(ms).atZone(this.zone.invoke()).toLocalDate().toEpochDay();
    }

    private final long fingerprint(String key) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = key.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        long j = 0;
        for (int i = 0; i < 8; i++) {
            j = (j << 8) | (((long) bArrDigest[i]) & 255);
        }
        return j;
    }

    private final void rollDay(long nowMs) {
        long jDayOf = dayOf(nowMs);
        if (jDayOf != this.surfacedDay) {
            this.surfacedDay = jDayOf;
            this.surfaced.clear();
        }
    }

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlanner$Cool;", "", "untilMs", "", "verdicts", "", "newerAtMs", "failures", "<init>", "(JILjava/lang/Long;I)V", "getUntilMs", "()J", "getVerdicts", "()I", "getNewerAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFailures", "component1", "component2", "component3", "component4", "copy", "(JILjava/lang/Long;I)Lcom/wangzan101/mika/core/proactive/TriagePlanner$Cool;", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Cool {
        private final int failures;
        private final Long newerAtMs;
        private final long untilMs;
        private final int verdicts;

        public static /* synthetic */ Cool copy$default(Cool cool, long j, int i, Long l, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j = cool.untilMs;
            }
            long j2 = j;
            if ((i3 & 2) != 0) {
                i = cool.verdicts;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                l = cool.newerAtMs;
            }
            Long l2 = l;
            if ((i3 & 8) != 0) {
                i2 = cool.failures;
            }
            return cool.copy(j2, i4, l2, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getUntilMs() {
            return this.untilMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getVerdicts() {
            return this.verdicts;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getNewerAtMs() {
            return this.newerAtMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getFailures() {
            return this.failures;
        }

        public final Cool copy(long untilMs, int verdicts, Long newerAtMs, int failures) {
            return new Cool(untilMs, verdicts, newerAtMs, failures);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cool)) {
                return false;
            }
            Cool cool = (Cool) other;
            return this.untilMs == cool.untilMs && this.verdicts == cool.verdicts && Intrinsics.areEqual(this.newerAtMs, cool.newerAtMs) && this.failures == cool.failures;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.untilMs) * 31) + Integer.hashCode(this.verdicts)) * 31;
            Long l = this.newerAtMs;
            return ((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Integer.hashCode(this.failures);
        }

        public String toString() {
            return "Cool(untilMs=" + this.untilMs + ", verdicts=" + this.verdicts + ", newerAtMs=" + this.newerAtMs + ", failures=" + this.failures + ")";
        }

        public Cool(long j, int i, Long l, int i2) {
            this.untilMs = j;
            this.verdicts = i;
            this.newerAtMs = l;
            this.failures = i2;
        }

        public /* synthetic */ Cool(long j, int i, Long l, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, (i3 & 4) != 0 ? null : l, (i3 & 8) != 0 ? 0 : i2);
        }

        public final int getFailures() {
            return this.failures;
        }

        public final Long getNewerAtMs() {
            return this.newerAtMs;
        }

        public final long getUntilMs() {
            return this.untilMs;
        }

        public final int getVerdicts() {
            return this.verdicts;
        }
    }

    /* JADX INFO: compiled from: TriagePlanner.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0007J_\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriagePlanner$Companion;", "", "<init>", "()V", "WINDOW_MS", "", "SURFACE_CAP_PER_APP", "", "MINUTE_MS", "SURFACE_COOLDOWN_MS", "BACKOFF_MS", "", "getBACKOFF_MS", "()Ljava/util/List;", "cooldownMs", "decision", "Lcom/wangzan101/mika/core/proactive/TriageDecision;", "verdicts", "failureHoldMs", "failures", "decide", "Lcom/wangzan101/mika/core/proactive/TriagePlan;", "unlocked", "", "busy", "budgetLeft", "pending", "", "", "Lcom/wangzan101/mika/core/proactive/PendingApp;", "nowMs", "windowMs", "batchMax", "coolingUntilMs", "(ZZZLjava/util/Map;JJILjava/lang/Long;)Lcom/wangzan101/mika/core/proactive/TriagePlan;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Long> getBACKOFF_MS() {
            return TriagePlanner.BACKOFF_MS;
        }

        public final long cooldownMs(TriageDecision decision, int verdicts) {
            Intrinsics.checkNotNullParameter(decision, "decision");
            if (decision == TriageDecision.Surface) {
                return 1800000L;
            }
            return getBACKOFF_MS().get(RangesKt.coerceIn(verdicts - 1, 0, CollectionsKt.getLastIndex(getBACKOFF_MS()))).longValue();
        }

        public final long failureHoldMs(int failures) {
            return getBACKOFF_MS().get(RangesKt.coerceIn(failures - 1, 0, CollectionsKt.getLastIndex(getBACKOFF_MS()))).longValue();
        }

        public final TriagePlan decide(boolean unlocked, boolean busy, boolean budgetLeft, Map<String, PendingApp> pending, long nowMs, long windowMs, int batchMax, Long coolingUntilMs) {
            Object next;
            Intrinsics.checkNotNullParameter(pending, "pending");
            if (!unlocked) {
                return new TriagePlan.Idle(TriagePlan.Why.Locked);
            }
            if (pending.isEmpty() && coolingUntilMs == null) {
                return new TriagePlan.Idle(TriagePlan.Why.Nothing);
            }
            if (!budgetLeft) {
                return new TriagePlan.Idle(TriagePlan.Why.BudgetUsedUp);
            }
            if (busy) {
                return new TriagePlan.Idle(TriagePlan.Why.Busy);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, PendingApp> entry : pending.entrySet()) {
                PendingApp value = entry.getValue();
                if (value.getCount() >= batchMax || nowMs - value.getFirstAtMs() >= windowMs) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            Long l = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long firstAtMs = ((PendingApp) ((Map.Entry) next).getValue()).getFirstAtMs();
                    do {
                        Object next2 = it.next();
                        long firstAtMs2 = ((PendingApp) ((Map.Entry) next2).getValue()).getFirstAtMs();
                        if (firstAtMs > firstAtMs2) {
                            next = next2;
                            firstAtMs = firstAtMs2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null) {
                return new TriagePlan.Send((String) entry2.getKey());
            }
            Iterator<T> it2 = pending.values().iterator();
            if (it2.hasNext()) {
                Long lValueOf = Long.valueOf(((PendingApp) it2.next()).getFirstAtMs() + windowMs);
                loop1: while (true) {
                    l = lValueOf;
                    do {
                        if (!it2.hasNext()) {
                            break loop1;
                        }
                        lValueOf = Long.valueOf(((PendingApp) it2.next()).getFirstAtMs() + windowMs);
                    } while (l.compareTo(lValueOf) <= 0);
                }
            }
            return new TriagePlan.WaitUntil(((Number) CollectionsKt.minOrThrow((Iterable<Double>) CollectionsKt.listOfNotNull((Object[]) new Long[]{l, coolingUntilMs}))).longValue());
        }
    }
}
