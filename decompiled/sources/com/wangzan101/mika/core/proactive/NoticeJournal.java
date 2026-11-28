package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoticeJournal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 C2\u00020\u0001:\u0001CB7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0!2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007J.\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0!2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007J4\u0010*\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020\u00072\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00170-2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0007J*\u00100\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00170-J\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0!2\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020\u0005J\u0014\u00103\u001a\u00020\u00172\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0!J\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010!2\u0006\u00106\u001a\u00020\u000eH\u0002J\u0006\u00107\u001a\u00020\u0017J\u000e\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020\u0007J\u001a\u0010:\u001a\u00020\u00172\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00170-J \u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010>\u001a\u00020\u0007J\f\u0010?\u001a\b\u0012\u0004\u0012\u00020&0@J\u0006\u0010A\u001a\u00020BR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u001c¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeJournal;", "", McpCategory.DATA, "Lcom/wangzan101/mika/core/proactive/NoticeJournalData;", "capacity", "", "keepMs", "", "clock", "Lkotlin/Function0;", "<init>", "(Lcom/wangzan101/mika/core/proactive/NoticeJournalData;IJLkotlin/jvm/functions/Function0;)V", "entries", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "value", "sinceMs", "getSinceMs", "()J", "cutMs", "completeSinceMs", "getCompleteSinceMs", "expiredOnLoad", "", "getExpiredOnLoad", "()Z", "size", "getSize", "()I", "add", "record", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "between", "", "fromMs", "toMs", "around", "packageName", "", TerminalActivity.EXTRA_TITLE, "pendingCount", "getPendingCount", "due", "nowMs", "eligible", "Lkotlin/Function1;", "dueCount", "dueAgeMs", "hasPending", "pending", "limit", "markNoted", "done", "identity", "e", "expire", "removeBefore", "beforeMs", "removePackages", "keep", "removeKey", "keyId", "untilMs", "packages", "", "clear", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeJournal {
    public static final int CAPACITY = 2000;
    public static final long KEEP_MS = 172800000;
    private final int capacity;
    private final Function0<Long> clock;
    private long cutMs;
    private final ArrayDeque<NoticeEntry> entries;
    private final boolean expiredOnLoad;
    private final long keepMs;
    private long sinceMs;

    public NoticeJournal() {
        this(null, 0, 0L, null, 15, null);
    }

    public NoticeJournal(NoticeJournalData noticeJournalData, int i, long j, Function0<Long> clock) {
        boolean zExpire;
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.capacity = i;
        this.keepMs = j;
        this.clock = clock;
        ArrayDeque<NoticeEntry> arrayDeque = new ArrayDeque<>();
        this.entries = arrayDeque;
        this.sinceMs = noticeJournalData != null ? noticeJournalData.getSinceMs() : clock.invoke().longValue();
        this.cutMs = noticeJournalData != null ? noticeJournalData.getCutMs() : 0L;
        if (noticeJournalData != null) {
            arrayDeque.addAll(noticeJournalData.getEntries());
            zExpire = expire();
        } else {
            zExpire = false;
        }
        this.expiredOnLoad = zExpire;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeJournal$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeJournal.kt */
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

    public /* synthetic */ NoticeJournal(NoticeJournalData noticeJournalData, int i, long j, AnonymousClass1 anonymousClass1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : noticeJournalData, (i2 & 2) != 0 ? 2000 : i, (i2 & 4) != 0 ? KEEP_MS : j, (i2 & 8) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final long getSinceMs() {
        return this.sinceMs;
    }

    public final long getCompleteSinceMs() {
        return Math.max(this.sinceMs, this.cutMs);
    }

    public final boolean getExpiredOnLoad() {
        return this.expiredOnLoad;
    }

    public final int getSize() {
        return this.entries.size();
    }

    public final NoticeJournalData data() {
        return new NoticeJournalData(0, this.sinceMs, CollectionsKt.toList(this.entries), this.cutMs, 1, (DefaultConstructorMarker) null);
    }

    public final int add(NoticeRecord record) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(record, "record");
        String strIdOf = NoticeDedup.INSTANCE.idOf(record.getKey());
        NoticeEntry noticeEntry = null;
        int i = 0;
        if (!record.getMessages().isEmpty()) {
            ArrayDeque<NoticeEntry> arrayDeque = this.entries;
            ArrayList arrayList = new ArrayList();
            for (NoticeEntry noticeEntry2 : arrayDeque) {
                NoticeEntry noticeEntry3 = noticeEntry2;
                if (noticeEntry3.getStyled() && Intrinsics.areEqual(noticeEntry3.getKeyId(), strIdOf)) {
                    arrayList.add(noticeEntry2);
                }
            }
            ArrayList arrayList2 = arrayList;
            int i2 = 0;
            for (NoticeMessage noticeMessage : record.getMessages()) {
                if (!StringsKt.isBlank(noticeMessage.getText())) {
                    int iHashCode = CollectionsKt.listOf(noticeMessage.getSender(), noticeMessage.getText(), Long.valueOf(noticeMessage.getAtMs())).hashCode();
                    ArrayList arrayList3 = arrayList2;
                    if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                        Iterator it = arrayList3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                NoticeEntry noticeEntry4 = (NoticeEntry) it.next();
                                if (noticeEntry4.getSig() != iHashCode || !Intrinsics.areEqual(noticeEntry4.getSender(), noticeMessage.getSender()) || !Intrinsics.areEqual(noticeEntry4.getText(), noticeMessage.getText())) {
                                }
                            }
                        }
                    }
                    ArrayDeque<NoticeEntry> arrayDeque2 = this.entries;
                    String packageName = record.getPackageName();
                    Long lValueOf = Long.valueOf(noticeMessage.getAtMs());
                    if (!NoticeDedup.INSTANCE.trusted(lValueOf.longValue(), record.getPostedAtMs())) {
                        lValueOf = null;
                    }
                    arrayDeque2.add(new NoticeEntry(packageName, lValueOf != null ? RangesKt.coerceAtMost(lValueOf.longValue(), record.getPostedAtMs()) : record.getPostedAtMs(), record.getTitle(), noticeMessage.getSender(), noticeMessage.getText(), strIdOf, iHashCode, true, false, record.getGroup(), 256, (DefaultConstructorMarker) null));
                    arrayList2.add(this.entries.last());
                    i2++;
                }
            }
            i = i2;
        } else if (!StringsKt.isBlank(record.getTitle()) || !StringsKt.isBlank(record.getText())) {
            int iHashCode2 = CollectionsKt.listOf((Object[]) new String[]{record.getTitle(), record.getSender(), record.getText()}).hashCode();
            ArrayDeque<NoticeEntry> arrayDeque3 = this.entries;
            ListIterator<NoticeEntry> listIterator = arrayDeque3.listIterator(arrayDeque3.size());
            while (listIterator.hasPrevious()) {
                NoticeEntry noticeEntryPrevious = listIterator.previous();
                NoticeEntry noticeEntry5 = noticeEntryPrevious;
                if (!noticeEntry5.getStyled() && Intrinsics.areEqual(noticeEntry5.getKeyId(), strIdOf)) {
                    noticeEntry = noticeEntryPrevious;
                    break;
                }
            }
            NoticeEntry noticeEntry6 = noticeEntry;
            if (noticeEntry6 == null || noticeEntry6.getSig() != iHashCode2 || !Intrinsics.areEqual(noticeEntry6.getTitle(), record.getTitle()) || !Intrinsics.areEqual(noticeEntry6.getSender(), record.getSender()) || !Intrinsics.areEqual(noticeEntry6.getText(), record.getText()) || record.getPostedAtMs() - noticeEntry6.getAtMs() >= LearnTuning.REPEAT_WINDOW_MS) {
                this.entries.add(new NoticeEntry(record.getPackageName(), record.getPostedAtMs(), record.getTitle(), record.getSender(), record.getText(), strIdOf, iHashCode2, false, false, record.getGroup(), 384, (DefaultConstructorMarker) null));
                i = 1;
            }
        }
        if (i > 0) {
            expire();
            while (this.entries.size() > this.capacity) {
                this.cutMs = Math.max(this.cutMs, this.entries.removeFirst().getAtMs());
            }
        }
        return i;
    }

    public final List<NoticeEntry> between(long fromMs, long toMs) {
        ArrayDeque<NoticeEntry> arrayDeque = this.entries;
        ArrayList arrayList = new ArrayList();
        for (NoticeEntry noticeEntry : arrayDeque) {
            long atMs = noticeEntry.getAtMs();
            if (fromMs <= atMs && atMs < toMs) {
                arrayList.add(noticeEntry);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.NoticeJournal$between$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoticeEntry) t).getAtMs()), Long.valueOf(((NoticeEntry) t2).getAtMs()));
            }
        });
    }

    public final List<NoticeEntry> around(String packageName, String title, long fromMs, long toMs) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ArrayDeque<NoticeEntry> arrayDeque = this.entries;
        ArrayList arrayList = new ArrayList();
        for (NoticeEntry noticeEntry : arrayDeque) {
            NoticeEntry noticeEntry2 = noticeEntry;
            if (Intrinsics.areEqual(noticeEntry2.getPackageName(), packageName)) {
                long atMs = noticeEntry2.getAtMs();
                if (fromMs <= atMs && atMs <= toMs && (title == null || Intrinsics.areEqual(ContactIdentity.INSTANCE.displayName(noticeEntry2.getTitle()), title))) {
                    arrayList.add(noticeEntry);
                }
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.NoticeJournal$around$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoticeEntry) t).getAtMs()), Long.valueOf(((NoticeEntry) t2).getAtMs()));
            }
        });
    }

    public final int getPendingCount() {
        ArrayDeque<NoticeEntry> arrayDeque = this.entries;
        int i = 0;
        if (!(arrayDeque instanceof Collection) || !arrayDeque.isEmpty()) {
            Iterator<NoticeEntry> it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (!it.next().getNoted() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public final String due(long nowMs, Function1<? super String, Boolean> eligible, int dueCount, long dueAgeMs) {
        Object next;
        Intrinsics.checkNotNullParameter(eligible, "eligible");
        ArrayDeque<NoticeEntry> arrayDeque = this.entries;
        ArrayList arrayList = new ArrayList();
        for (NoticeEntry noticeEntry : arrayDeque) {
            NoticeEntry noticeEntry2 = noticeEntry;
            if (!noticeEntry2.getNoted() && eligible.invoke(noticeEntry2.getPackageName()).booleanValue()) {
                arrayList.add(noticeEntry);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            String packageName = ((NoticeEntry) obj).getPackageName();
            Object obj2 = linkedHashMap.get(packageName);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(packageName, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            List list = (List) entry.getValue();
            if (list.size() < dueCount) {
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                long atMs = ((NoticeEntry) it.next()).getAtMs();
                while (it.hasNext()) {
                    long atMs2 = ((NoticeEntry) it.next()).getAtMs();
                    if (atMs > atMs2) {
                        atMs = atMs2;
                    }
                }
                if (nowMs - atMs >= dueAgeMs) {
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
                long atMs3 = ((NoticeEntry) it3.next()).getAtMs();
                while (it3.hasNext()) {
                    long atMs4 = ((NoticeEntry) it3.next()).getAtMs();
                    if (atMs3 > atMs4) {
                        atMs3 = atMs4;
                    }
                }
                do {
                    Object next2 = it2.next();
                    Iterator it4 = ((List) ((Map.Entry) next2).getValue()).iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    long atMs5 = ((NoticeEntry) it4.next()).getAtMs();
                    while (it4.hasNext()) {
                        long atMs6 = ((NoticeEntry) it4.next()).getAtMs();
                        if (atMs5 > atMs6) {
                            atMs5 = atMs6;
                        }
                    }
                    if (atMs3 > atMs5) {
                        next = next2;
                        atMs3 = atMs5;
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

    public final boolean hasPending(long fromMs, long toMs, Function1<? super String, Boolean> eligible) {
        Intrinsics.checkNotNullParameter(eligible, "eligible");
        ArrayDeque<NoticeEntry> arrayDeque = this.entries;
        if ((arrayDeque instanceof Collection) && arrayDeque.isEmpty()) {
            return false;
        }
        for (NoticeEntry noticeEntry : arrayDeque) {
            if (!noticeEntry.getNoted()) {
                long atMs = noticeEntry.getAtMs();
                if (fromMs <= atMs && atMs < toMs && eligible.invoke(noticeEntry.getPackageName()).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final List<NoticeEntry> pending(String packageName, int limit) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ArrayDeque<NoticeEntry> arrayDeque = this.entries;
        ArrayList arrayList = new ArrayList();
        for (NoticeEntry noticeEntry : arrayDeque) {
            NoticeEntry noticeEntry2 = noticeEntry;
            if (!noticeEntry2.getNoted() && Intrinsics.areEqual(noticeEntry2.getPackageName(), packageName)) {
                arrayList.add(noticeEntry);
            }
        }
        return CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.NoticeJournal$pending$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoticeEntry) t).getAtMs()), Long.valueOf(((NoticeEntry) t2).getAtMs()));
            }
        }), limit);
    }

    public final boolean markNoted(List<NoticeEntry> done) {
        Intrinsics.checkNotNullParameter(done, "done");
        if (done.isEmpty()) {
            return false;
        }
        HashSet hashSet = new HashSet();
        Iterator<T> it = done.iterator();
        while (it.hasNext()) {
            hashSet.add(identity((NoticeEntry) it.next()));
        }
        HashSet hashSet2 = hashSet;
        int size = this.entries.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            NoticeEntry noticeEntry = this.entries.get(i);
            if (!noticeEntry.getNoted() && hashSet2.contains(identity(noticeEntry))) {
                this.entries.set(i, noticeEntry.copy((767 & 1) != 0 ? noticeEntry.packageName : null, (767 & 2) != 0 ? noticeEntry.atMs : 0L, (767 & 4) != 0 ? noticeEntry.title : null, (767 & 8) != 0 ? noticeEntry.sender : null, (767 & 16) != 0 ? noticeEntry.text : null, (767 & 32) != 0 ? noticeEntry.keyId : null, (767 & 64) != 0 ? noticeEntry.sig : 0, (767 & 128) != 0 ? noticeEntry.styled : false, (767 & 256) != 0 ? noticeEntry.noted : true, (767 & 512) != 0 ? noticeEntry.group : null));
                z = true;
            }
        }
        return z;
    }

    private final List<Object> identity(NoticeEntry e) {
        return CollectionsKt.listOf(e.getPackageName(), e.getKeyId(), Integer.valueOf(e.getSig()), Long.valueOf(e.getAtMs()), Boolean.valueOf(e.getStyled()));
    }

    public final boolean expire() {
        return removeBefore(this.clock.invoke().longValue() - this.keepMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeBefore$lambda$19(long j, NoticeEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAtMs() < j;
    }

    public final boolean removeBefore(final long beforeMs) {
        return CollectionsKt.removeAll((List) this.entries, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeJournal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NoticeJournal.removeBefore$lambda$19(beforeMs, (NoticeEntry) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removePackages$lambda$20(Function1 function1, NoticeEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !((Boolean) function1.invoke(it.getPackageName())).booleanValue();
    }

    public final boolean removePackages(final Function1<? super String, Boolean> keep) {
        Intrinsics.checkNotNullParameter(keep, "keep");
        return CollectionsKt.removeAll((List) this.entries, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeJournal$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NoticeJournal.removePackages$lambda$20(keep, (NoticeEntry) obj));
            }
        });
    }

    public static /* synthetic */ boolean removeKey$default(NoticeJournal noticeJournal, String str, long j, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = Long.MAX_VALUE;
        }
        return noticeJournal.removeKey(str, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeKey$lambda$21(String str, long j, long j2, NoticeEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getKeyId(), str) && !it.getNoted()) {
            long atMs = it.getAtMs();
            if (j <= atMs && atMs <= j2) {
                return true;
            }
        }
        return false;
    }

    public final boolean removeKey(final String keyId, final long sinceMs, final long untilMs) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        return CollectionsKt.removeAll((List) this.entries, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeJournal$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NoticeJournal.removeKey$lambda$21(keyId, sinceMs, untilMs, (NoticeEntry) obj));
            }
        });
    }

    public final Set<String> packages() {
        ArrayDeque<NoticeEntry> arrayDeque = this.entries;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<NoticeEntry> it = arrayDeque.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().getPackageName());
        }
        return linkedHashSet;
    }

    public final void clear() {
        this.entries.clear();
        this.sinceMs = this.clock.invoke().longValue();
        this.cutMs = 0L;
    }
}
