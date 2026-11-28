package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.task.TaskService;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DigestPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 f2\u00020\u0001:\u0002efB!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0002\u001a\u00020\u0003J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u000fJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000fJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ)\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a0!¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\u0016\u001a\u00020\u000fJF\u0010%\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00152\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u001a2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0006J,\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0013`\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\u0006\u0010\u001c\u001a\u00020\u001dJ\u0018\u0010/\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u000fJ\u001e\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u000fH\u0002J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u000fH\u0002J\u0018\u00104\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u000fH\u0002J\u0010\u00105\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0010\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u000fH\u0002Ja\u00108\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001f\u001a\u00020\u000f26\u00109\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\u001a0:2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a0!¢\u0006\u0002\u0010?Ja\u0010@\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001f\u001a\u00020\u000f26\u0010A\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(7\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\u001a0:2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a0!¢\u0006\u0002\u0010?J\u0016\u0010B\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fJ\u000e\u0010C\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u000fJ$\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020\u001aJN\u0010G\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020E0\u00152\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00152\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u001a2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0006J\u0016\u0010H\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u000fJ\u001a\u0010I\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010J\u001a\u00020\u001aH\u0002J\"\u0010K\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010\u00062\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020MH\u0002J$\u0010O\u001a\u00020\u001a2\u0006\u0010P\u001a\u00020\u001a2\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u001a0!H\u0002J\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\u0016\u001a\u00020\u000fJ<\u0010T\u001a\u00020M2\u0006\u0010U\u001a\u00020\u00062\f\u0010V\u001a\b\u0012\u0004\u0012\u00020W0\u00152\f\u0010X\u001a\b\u0012\u0004\u0012\u00020)0\u00152\u0006\u0010Y\u001a\u00020Z2\b\b\u0002\u0010*\u001a\u00020\u000fJ\u000e\u0010[\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u000fJ\u0010\u0010\\\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\u000fH\u0002J\b\u0010^\u001a\u00020&H\u0002J\u001a\u0010_\u001a\u00020\u001a2\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001a0!J\u000e\u0010a\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000fJ\u000e\u0010b\u001a\u00020\u001a2\u0006\u0010c\u001a\u00020\u0006J\u0006\u0010d\u001a\u00020\u001aR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0013`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0013`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DigestPool;", "", McpCategory.DATA, "Lcom/wangzan101/mika/core/proactive/DigestData;", "newId", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/proactive/DigestData;Lkotlin/jvm/functions/Function0;)V", "notes", "Ljava/util/ArrayList;", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "Lkotlin/collections/ArrayList;", "days", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/core/proactive/DayDigest;", "Lkotlin/collections/LinkedHashMap;", "weeks", "Lcom/wangzan101/mika/core/proactive/SpanDigest;", "months", "", "day", "removedDays", "", "dayRemoved", "", "removedSpans", "kind", "Lcom/wangzan101/mika/core/proactive/SpanKind;", "dueDay", "today", "settled", "Lkotlin/Function1;", "(JLkotlin/jvm/functions/Function1;)Ljava/lang/Long;", "needsDigest", "dayInput", "setDay", "", "input", "lines", "Lcom/wangzan101/mika/core/proactive/NoteSignal;", "nowMs", "partial", TaskService.EXTRA_BRIEF, "store", "spans", "span", RootControl.KEY_START, "lower", "Lcom/wangzan101/mika/core/proactive/DigestPool$Lower;", "settledLower", "needsSpan", "dayOwed", "weekOwed", "week", "dueWeek", "waitForDay", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "owed", "skip", "(JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Ljava/lang/Long;", "dueMonth", "waitForWeek", "todayAutoDue", "todayStale", "spanInput", "Lcom/wangzan101/mika/core/proactive/SpanInput;", "withPartial", "setSpan", "deleteSpan", "clearBriefs", "fromDay", AppsAfterTask.KEY_KEPT, "stored", "", "given", "dropLines", "fromDays", "gone", "Lcom/wangzan101/mika/core/proactive/DigestLine;", McpCategory.ALL, "add", "packageName", "entries", "Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "signals", "zone", "Ljava/time/ZoneId;", "expire", "lastDayOfMonth", "monthStart", "forgetDeadNotes", "removePackages", "keep", "deleteDay", "delete", "id", "clear", "Lower", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DigestPool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LinkedHashMap<Long, DayDigest> days;
    private final LinkedHashMap<Long, SpanDigest> months;
    private final Function0<String> newId;
    private final ArrayList<DigestNote> notes;
    private final LinkedHashMap<Long, SpanDigest> weeks;

    /* JADX INFO: compiled from: DigestPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpanKind.values().length];
            try {
                iArr[SpanKind.Week.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpanKind.Month.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DigestPool() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public DigestPool(DigestData data, Function0<String> newId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(newId, "newId");
        this.newId = newId;
        this.notes = new ArrayList<>(data.getNotes());
        LinkedHashMap<Long, DayDigest> linkedHashMap = new LinkedHashMap<>();
        for (DayDigest dayDigest : data.getDays()) {
            linkedHashMap.put(Long.valueOf(dayDigest.getDay()), dayDigest);
        }
        this.days = linkedHashMap;
        LinkedHashMap<Long, SpanDigest> linkedHashMap2 = new LinkedHashMap<>();
        for (SpanDigest spanDigest : data.getWeeks()) {
            linkedHashMap2.put(Long.valueOf(spanDigest.getStart()), spanDigest);
        }
        this.weeks = linkedHashMap2;
        LinkedHashMap<Long, SpanDigest> linkedHashMap3 = new LinkedHashMap<>();
        for (SpanDigest spanDigest2 : data.getMonths()) {
            linkedHashMap3.put(Long.valueOf(spanDigest2.getStart()), spanDigest2);
        }
        this.months = linkedHashMap3;
    }

    public /* synthetic */ DigestPool(DigestData digestData, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DigestData(0, (List) null, (List) null, (List) null, (List) null, 31, (DefaultConstructorMarker) null) : digestData, (i & 2) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DigestPool._init_$lambda$0();
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "d" + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 12);
    }

    public final DigestData data() {
        List list = CollectionsKt.toList(this.notes);
        Collection<DayDigest> collectionValues = this.days.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List listSortedWith = CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$data$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((DayDigest) t).getDay()), Long.valueOf(((DayDigest) t2).getDay()));
            }
        });
        Collection<SpanDigest> collectionValues2 = this.weeks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        List listSortedWith2 = CollectionsKt.sortedWith(collectionValues2, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$data$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((SpanDigest) t).getStart()), Long.valueOf(((SpanDigest) t2).getStart()));
            }
        });
        Collection<SpanDigest> collectionValues3 = this.months.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
        return new DigestData(0, list, listSortedWith, listSortedWith2, CollectionsKt.sortedWith(collectionValues3, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$data$$inlined$sortedBy$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((SpanDigest) t).getStart()), Long.valueOf(((SpanDigest) t2).getStart()));
            }
        }), 1, (DefaultConstructorMarker) null);
    }

    public final List<DayDigest> days() {
        Collection<DayDigest> collectionValues = this.days.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((DayDigest) obj).getRemoved()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$days$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((DayDigest) t2).getDay()), Long.valueOf(((DayDigest) t).getDay()));
            }
        });
    }

    public final DayDigest day(long day) {
        DayDigest dayDigest = this.days.get(Long.valueOf(day));
        if (dayDigest == null || dayDigest.getRemoved()) {
            return null;
        }
        return dayDigest;
    }

    public final Set<Long> removedDays() {
        Collection<DayDigest> collectionValues = this.days.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((DayDigest) obj).getRemoved()) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((DayDigest) it.next()).getDay()));
        }
        return hashSet;
    }

    public final boolean dayRemoved(long day) {
        DayDigest dayDigest = this.days.get(Long.valueOf(day));
        return dayDigest != null && dayDigest.getRemoved();
    }

    public final Set<Long> removedSpans(SpanKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Collection<SpanDigest> collectionValues = store(kind).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((SpanDigest) obj).getRemoved()) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((SpanDigest) it.next()).getStart()));
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long dueDay$lambda$17(DigestNote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDay();
    }

    public final Long dueDay(long today, Function1<? super Long, Boolean> settled) {
        Object next;
        Intrinsics.checkNotNullParameter(settled, "settled");
        Iterator it = SequencesKt.sorted(SequencesKt.distinct(SequencesKt.map(CollectionsKt.asSequence(this.notes), new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(DigestPool.dueDay$lambda$17((DigestNote) obj));
            }
        }))).iterator();
        while (it.hasNext()) {
            next = it.next();
            long jLongValue = ((Number) next).longValue();
            if (jLongValue < today && needsDigest(jLongValue) && settled.invoke(Long.valueOf(jLongValue)).booleanValue()) {
                return (Long) next;
            }
        }
        next = null;
        return (Long) next;
    }

    private final boolean needsDigest(long day) {
        DayDigest dayDigest = this.days.get(Long.valueOf(day));
        if (dayDigest == null) {
            return true;
        }
        if (dayDigest.getRemoved()) {
            return false;
        }
        if (dayDigest.getPartial()) {
            return true;
        }
        ArrayList<DigestNote> arrayList = this.notes;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            for (DigestNote digestNote : arrayList) {
                if (digestNote.getDay() == day && digestNote.getMadeAtMs() > dayDigest.getMadeAtMs()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final List<DigestNote> dayInput(long day) {
        List<DigestNote> listNotes = notes(day);
        if (listNotes.size() <= 60) {
            return listNotes;
        }
        List<DigestNote> list = listNotes;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String packageName = ((DigestNote) obj).getPackageName();
            Object obj2 = linkedHashMap.get(packageName);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(packageName, obj2);
            }
            ((List) obj2).add(obj);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(CollectionsKt.asReversed((List) it.next()));
        }
        ArrayList<List> arrayList2 = arrayList;
        HashSet hashSet = new HashSet();
        int i = 0;
        loop2: while (hashSet.size() < 60) {
            ArrayList arrayList3 = arrayList2;
            if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                break;
            }
            Iterator it2 = arrayList3.iterator();
            do {
                if (!it2.hasNext()) {
                    break loop2;
                }
            } while (i >= ((List) it2.next()).size());
            for (List list2 : arrayList2) {
                if (hashSet.size() >= 60) {
                    break;
                }
                DigestNote digestNote = (DigestNote) CollectionsKt.getOrNull(list2, i);
                if (digestNote != null) {
                    hashSet.add(digestNote.getId());
                }
            }
            i++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list) {
            if (hashSet.contains(((DigestNote) obj3).getId())) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x010e A[LOOP:4: B:37:0x0108->B:39:0x010e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0134 A[LOOP:5: B:41:0x012e->B:43:0x0134, LOOP_END] */
    public final void setDay(long day, List<DigestNote> input, List<NoteSignal> lines, long nowMs, boolean partial, String brief) {
        Long lValueOf;
        int i;
        String strKept;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(lines, "lines");
        ArrayList<DigestNote> arrayList3 = this.notes;
        HashSet hashSet = new HashSet();
        Iterator<T> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            hashSet.add(((DigestNote) it3.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it4 = lines.iterator();
        while (true) {
            lValueOf = null;
            digestLine = null;
            digestLine = null;
            DigestLine digestLine = null;
            if (!it4.hasNext()) {
                break;
            }
            NoteSignal noteSignal = (NoteSignal) it4.next();
            List listDistinct = CollectionsKt.distinct(noteSignal.getEntries());
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : listDistinct) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0 && iIntValue < input.size()) {
                    arrayList5.add(obj);
                }
            }
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it5 = arrayList6.iterator();
            while (it5.hasNext()) {
                arrayList7.add(input.get(((Number) it5.next()).intValue()));
            }
            ArrayList arrayList8 = arrayList7;
            if (!arrayList8.isEmpty() && !StringsKt.isBlank(noteSignal.getText())) {
                ArrayList arrayList9 = arrayList8;
                if ((arrayList9 instanceof Collection) && arrayList9.isEmpty()) {
                    String text = noteSignal.getText();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                    it = arrayList9.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((DigestNote) it.next()).getId());
                    }
                    ArrayList arrayList10 = arrayList;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                    it2 = arrayList9.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((DigestNote) it2.next()).getPackageName());
                    }
                    digestLine = new DigestLine(text, arrayList10, CollectionsKt.distinct(arrayList2), (List) null, (List) null, 24, (DefaultConstructorMarker) null);
                } else {
                    Iterator it6 = arrayList9.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            String text2 = noteSignal.getText();
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                            it = arrayList9.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((DigestNote) it.next()).getId());
                            }
                            ArrayList arrayList11 = arrayList;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                            it2 = arrayList9.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((DigestNote) it2.next()).getPackageName());
                            }
                            digestLine = new DigestLine(text2, arrayList11, CollectionsKt.distinct(arrayList2), (List) null, (List) null, 24, (DefaultConstructorMarker) null);
                        } else if (!hashSet2.contains(((DigestNote) it6.next()).getId())) {
                        }
                    }
                }
            }
            if (digestLine != null) {
                arrayList4.add(digestLine);
            }
        }
        ArrayList arrayList12 = arrayList4;
        LinkedHashMap<Long, DayDigest> linkedHashMap = this.days;
        Long lValueOf2 = Long.valueOf(day);
        List<DigestNote> list = input;
        Iterator<T> it7 = list.iterator();
        if (it7.hasNext()) {
            lValueOf = Long.valueOf(((DigestNote) it7.next()).getMadeAtMs());
            while (it7.hasNext()) {
                Long lValueOf3 = Long.valueOf(((DigestNote) it7.next()).getMadeAtMs());
                if (lValueOf.compareTo(lValueOf3) < 0) {
                    lValueOf = lValueOf3;
                }
            }
        }
        Long l = lValueOf;
        long jMax = Math.max(nowMs, l != null ? l.longValue() : 0L);
        int size = input.size();
        ArrayList<DigestNote> arrayList13 = this.notes;
        if ((arrayList13 instanceof Collection) && arrayList13.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it8 = arrayList13.iterator();
            i = 0;
            while (it8.hasNext()) {
                if (((DigestNote) it8.next()).getDay() == day && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i - input.size(), 0);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it9 = list.iterator();
            while (true) {
                if (it9.hasNext()) {
                    if (!hashSet2.contains(((DigestNote) it9.next()).getId())) {
                        strKept = "";
                        break;
                    }
                } else {
                    strKept = kept(brief, arrayList12.size(), lines.size());
                    break;
                }
            }
        } else {
            strKept = kept(brief, arrayList12.size(), lines.size());
            break;
        }
        DayDigest dayDigest = new DayDigest(day, jMax, (List) arrayList12, partial, size, iCoerceAtLeast, strKept, (List) null, false, 384, (DefaultConstructorMarker) null);
        if (dayDigest.getBrief().length() != 0) {
            ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it10 = list.iterator();
            while (it10.hasNext()) {
                arrayList14.add(((DigestNote) it10.next()).getPackageName());
            }
            dayDigest = dayDigest.copy((447 & 1) != 0 ? dayDigest.day : 0L, (447 & 2) != 0 ? dayDigest.madeAtMs : 0L, (447 & 4) != 0 ? dayDigest.lines : null, (447 & 8) != 0 ? dayDigest.partial : false, (447 & 16) != 0 ? dayDigest.noteCount : 0, (447 & 32) != 0 ? dayDigest.leftOut : 0, (447 & 64) != 0 ? dayDigest.brief : null, (447 & 128) != 0 ? dayDigest.briefApps : CollectionsKt.distinct(arrayList14), (447 & 256) != 0 ? dayDigest.removed : false);
        }
        linkedHashMap.put(lValueOf2, dayDigest);
    }

    private final LinkedHashMap<Long, SpanDigest> store(SpanKind kind) {
        return kind == SpanKind.Week ? this.weeks : this.months;
    }

    public final List<SpanDigest> spans(SpanKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Collection<SpanDigest> collectionValues = store(kind).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((SpanDigest) obj).getRemoved()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$spans$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((SpanDigest) t2).getStart()), Long.valueOf(((SpanDigest) t).getStart()));
            }
        });
    }

    public final SpanDigest span(SpanKind kind, long start) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        SpanDigest spanDigest = store(kind).get(Long.valueOf(start));
        if (spanDigest == null || spanDigest.getRemoved()) {
            return null;
        }
        return spanDigest;
    }

    /* JADX INFO: compiled from: DigestPool.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DigestPool$Lower;", "", "key", "", "madeAtMs", "partial", "", "lines", "", "Lcom/wangzan101/mika/core/proactive/DigestLine;", "leftOut", "", "<init>", "(JJZLjava/util/List;I)V", "getKey", "()J", "getMadeAtMs", "getPartial", "()Z", "getLines", "()Ljava/util/List;", "getLeftOut", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Lower {
        private final long key;
        private final int leftOut;
        private final List<DigestLine> lines;
        private final long madeAtMs;
        private final boolean partial;

        public Lower(long j, long j2, boolean z, List<DigestLine> lines, int i) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            this.key = j;
            this.madeAtMs = j2;
            this.partial = z;
            this.lines = lines;
            this.leftOut = i;
        }

        public final long getKey() {
            return this.key;
        }

        public final int getLeftOut() {
            return this.leftOut;
        }

        public final List<DigestLine> getLines() {
            return this.lines;
        }

        public final long getMadeAtMs() {
            return this.madeAtMs;
        }

        public final boolean getPartial() {
            return this.partial;
        }
    }

    private final List<Lower> lower(SpanKind kind, long start) {
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            Collection<DayDigest> collectionValues = this.days.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                DayDigest dayDigest = (DayDigest) obj;
                if (!dayDigest.getRemoved() && INSTANCE.weekOf(dayDigest.getDay()) == start) {
                    arrayList.add(obj);
                }
            }
            List<DayDigest> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$lower$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((DayDigest) t).getDay()), Long.valueOf(((DayDigest) t2).getDay()));
                }
            });
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (DayDigest dayDigest2 : listSortedWith) {
                arrayList2.add(new Lower(dayDigest2.getDay(), dayDigest2.getMadeAtMs(), dayDigest2.getPartial(), dayDigest2.getLines(), dayDigest2.getLeftOut()));
            }
            return arrayList2;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Collection<SpanDigest> collectionValues2 = this.weeks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : collectionValues2) {
            SpanDigest spanDigest = (SpanDigest) obj2;
            if (!spanDigest.getRemoved() && INSTANCE.monthOfWeek(spanDigest.getStart()) == start) {
                arrayList3.add(obj2);
            }
        }
        List<SpanDigest> listSortedWith2 = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$lower$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((SpanDigest) t).getStart()), Long.valueOf(((SpanDigest) t2).getStart()));
            }
        });
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
        for (SpanDigest spanDigest2 : listSortedWith2) {
            arrayList4.add(new Lower(spanDigest2.getStart(), spanDigest2.getMadeAtMs(), spanDigest2.getPartial(), spanDigest2.getLines(), spanDigest2.getLeftOut()));
        }
        return arrayList4;
    }

    private final List<Long> settledLower(SpanKind kind, long start) {
        List<Lower> listLower = lower(kind, start);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLower) {
            if (!((Lower) obj).getPartial()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Long.valueOf(((Lower) it.next()).getMadeAtMs()));
        }
        return arrayList3;
    }

    private final boolean needsSpan(SpanKind kind, long start) {
        List<Long> list = settledLower(kind, start);
        if (list.isEmpty()) {
            return false;
        }
        SpanDigest spanDigest = store(kind).get(Long.valueOf(start));
        if (spanDigest == null) {
            return true;
        }
        if (spanDigest.getRemoved()) {
            return false;
        }
        if (!spanDigest.getPartial()) {
            List<Long> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() > spanDigest.getMadeAtMs()) {
                }
            }
            return false;
        }
        return true;
    }

    private final boolean dayOwed(long day) {
        ArrayList<DigestNote> arrayList = this.notes;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                if (((DigestNote) it.next()).getDay() == day) {
                    if (needsDigest(day)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final boolean weekOwed(long week) {
        if (!needsSpan(SpanKind.Week, week)) {
            Iterable longRange = new LongRange(week, ((long) 6) + week);
            if (!(longRange instanceof Collection) || !((Collection) longRange).isEmpty()) {
                Iterator it = longRange.iterator();
                while (it.hasNext()) {
                    if (dayOwed(((LongIterator) it).nextLong())) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.DigestPool$dueWeek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C14161 extends FunctionReferenceImpl implements Function1<Long, Long> {
        C14161(Object obj) {
            super(1, obj, Companion.class, "weekOf", "weekOf(J)J", 0);
        }

        public final Long invoke(long j) {
            return Long.valueOf(((Companion) this.receiver).weekOf(j));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l) {
            return invoke(l.longValue());
        }
    }

    public final Long dueWeek(long today, Function2<? super Long, ? super Boolean, Boolean> waitForDay, Function1<? super Long, Boolean> skip) {
        Object next;
        long jNextLong;
        Intrinsics.checkNotNullParameter(waitForDay, "waitForDay");
        Intrinsics.checkNotNullParameter(skip, "skip");
        Companion companion = INSTANCE;
        long jWeekOf = companion.weekOf(today);
        Set<Long> setKeySet = this.days.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator it = SequencesKt.sorted(SequencesKt.distinct(SequencesKt.map(CollectionsKt.asSequence(setKeySet), new C14161(companion)))).iterator();
        while (it.hasNext()) {
            next = it.next();
            long jLongValue = ((Number) next).longValue();
            if (jLongValue < jWeekOf && needsSpan(SpanKind.Week, jLongValue) && !skip.invoke(Long.valueOf(jLongValue)).booleanValue()) {
                Iterable longRange = new LongRange(jLongValue, ((long) 6) + jLongValue);
                if (!(longRange instanceof Collection) || !((Collection) longRange).isEmpty()) {
                    Iterator it2 = longRange.iterator();
                    do {
                        if (it2.hasNext()) {
                            jNextLong = ((LongIterator) it2).nextLong();
                        }
                    } while (!waitForDay.invoke(Long.valueOf(jNextLong), Boolean.valueOf(dayOwed(jNextLong))).booleanValue());
                }
                return (Long) next;
            }
        }
        next = null;
        return (Long) next;
    }

    public final Long dueMonth(long today, Function2<? super Long, ? super Boolean, Boolean> waitForWeek, Function1<? super Long, Boolean> skip) {
        Object next;
        Intrinsics.checkNotNullParameter(waitForWeek, "waitForWeek");
        Intrinsics.checkNotNullParameter(skip, "skip");
        Companion companion = INSTANCE;
        long jMonthOf = companion.monthOf(today);
        Set<Long> setKeySet = this.days.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.map(SequencesKt.plus(CollectionsKt.asSequence(setKeySet), SequencesKt.map(CollectionsKt.asSequence(this.notes), new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestPool.dueMonth$lambda$52((DigestNote) obj);
            }
        })), new DigestPool$dueMonth$known$2(companion))));
        Set<Long> setKeySet2 = this.weeks.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        Iterator it = SequencesKt.sorted(SequencesKt.distinct(SequencesKt.map(CollectionsKt.asSequence(setKeySet2), new AnonymousClass1(companion)))).iterator();
        while (it.hasNext()) {
            next = it.next();
            long jLongValue = ((Number) next).longValue();
            if (jLongValue < jMonthOf && needsSpan(SpanKind.Month, jLongValue) && !skip.invoke(Long.valueOf(jLongValue)).booleanValue()) {
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            long jLongValue2 = ((Number) it2.next()).longValue();
                            if (INSTANCE.monthOfWeek(jLongValue2) == jLongValue && waitForWeek.invoke(Long.valueOf(jLongValue2), Boolean.valueOf(weekOwed(jLongValue2))).booleanValue()) {
                                break;
                            }
                        }
                    }
                }
                return (Long) next;
            }
        }
        next = null;
        return (Long) next;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.DigestPool$dueMonth$1, reason: invalid class name */
    /* JADX INFO: compiled from: DigestPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Long, Long> {
        AnonymousClass1(Object obj) {
            super(1, obj, Companion.class, "monthOfWeek", "monthOfWeek(J)J", 0);
        }

        public final Long invoke(long j) {
            return Long.valueOf(((Companion) this.receiver).monthOfWeek(j));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l) {
            return invoke(l.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long dueMonth$lambda$52(DigestNote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getDay());
    }

    public final boolean todayAutoDue(long today, long nowMs) {
        DayDigest dayDigest = this.days.get(Long.valueOf(today));
        if (dayDigest != null && dayDigest.getRemoved()) {
            return false;
        }
        if (dayDigest != null && nowMs - dayDigest.getMadeAtMs() < LearnTuning.TODAY_AUTO_INTERVAL_MS) {
            return false;
        }
        ArrayList<DigestNote> arrayList = this.notes;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            DigestNote digestNote = (DigestNote) obj;
            if (digestNote.getDay() == today && (dayDigest == null || digestNote.getMadeAtMs() > dayDigest.getMadeAtMs())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.size() < 2) {
            return false;
        }
        if (arrayList3.size() >= 5) {
            return true;
        }
        Iterator it = arrayList3.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        long madeAtMs = ((DigestNote) it.next()).getMadeAtMs();
        while (it.hasNext()) {
            long madeAtMs2 = ((DigestNote) it.next()).getMadeAtMs();
            if (madeAtMs > madeAtMs2) {
                madeAtMs = madeAtMs2;
            }
        }
        return nowMs - madeAtMs >= 7200000;
    }

    public final boolean todayStale(long today) {
        DayDigest dayDigest = this.days.get(Long.valueOf(today));
        if (dayDigest != null && dayDigest.getRemoved()) {
            return false;
        }
        ArrayList<DigestNote> arrayList = this.notes;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            for (DigestNote digestNote : arrayList) {
                if (digestNote.getDay() == today && (dayDigest == null || digestNote.getMadeAtMs() > dayDigest.getMadeAtMs())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final List<SpanInput> spanInput(SpanKind kind, long start, boolean withPartial) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        List<Lower> listLower = lower(kind, start);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLower) {
            Lower lower = (Lower) obj;
            if (withPartial || !lower.getPartial()) {
                arrayList.add(obj);
            }
        }
        ArrayList<Lower> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Lower lower2 : arrayList2) {
            Long lValueOf = Long.valueOf(lower2.getKey());
            List<DigestLine> lines = lower2.getLines();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : lines) {
                if (!StringsKt.isBlank(((DigestLine) obj2).getText())) {
                    arrayList4.add(obj2);
                }
            }
            arrayList3.add(TuplesKt.to(lValueOf, arrayList4));
        }
        ArrayList arrayList5 = arrayList3;
        int[] iArr = new int[arrayList5.size()];
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int length = 0;
        loop3: while (!z) {
            ArrayList arrayList6 = arrayList5;
            Iterable indices = CollectionsKt.getIndices(arrayList6);
            if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
                break;
            }
            Iterator it = indices.iterator();
            do {
                if (!it.hasNext()) {
                    break loop3;
                }
            } while (i2 >= ((List) ((Pair) arrayList5.get(((IntIterator) it).nextInt())).getSecond()).size());
            int size = arrayList6.size();
            for (int i3 = 0; i3 < size; i3++) {
                DigestLine digestLine = (DigestLine) CollectionsKt.getOrNull((List) ((Pair) arrayList5.get(i3)).getSecond(), i2);
                if (digestLine != null) {
                    if (length > 0 && digestLine.getText().length() + length > 16000) {
                        z = true;
                        break;
                    }
                    iArr[i3] = i2 + 1;
                    length += digestLine.getText().length();
                }
            }
            i2++;
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList5) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj3;
            long jLongValue = ((Number) pair.component1()).longValue();
            List listTake = CollectionsKt.take((List) pair.component2(), iArr[i]);
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
            Iterator it2 = listTake.iterator();
            while (it2.hasNext()) {
                arrayList8.add(new SpanInput(jLongValue, (DigestLine) it2.next()));
            }
            CollectionsKt.addAll(arrayList7, arrayList8);
            i = i4;
        }
        return arrayList7;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x010e A[LOOP:4: B:37:0x0108->B:39:0x010e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0162 A[LOOP:6: B:47:0x015c->B:49:0x0162, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0182  */
    /* JADX WARN: Code duplicated, block: B:55:0x0197 A[LOOP:7: B:53:0x0191->B:55:0x0197, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bf A[LOOP:9: B:58:0x01b9->B:60:0x01bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f6 A[LOOP:8: B:65:0x01f0->B:67:0x01f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0211  */
    public final void setSpan(SpanKind kind, long start, List<SpanInput> input, List<NoteSignal> lines, long nowMs, boolean partial, String brief) {
        Long l;
        String strKept;
        int i;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it2;
        ArrayList arrayList4;
        Iterator it3;
        ArrayList arrayList5;
        List listEmptyList;
        ArrayList arrayList6;
        Iterator it4;
        ArrayList arrayList7;
        Iterator it5;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(lines, "lines");
        ArrayList<DigestNote> arrayList8 = this.notes;
        HashSet hashSet = new HashSet();
        Iterator<T> it6 = arrayList8.iterator();
        while (it6.hasNext()) {
            hashSet.add(((DigestNote) it6.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        ArrayList arrayList9 = new ArrayList();
        Iterator<T> it7 = lines.iterator();
        while (true) {
            l = null;
            digestLine = null;
            digestLine = null;
            DigestLine digestLine = null;
            if (!it7.hasNext()) {
                break;
            }
            NoteSignal noteSignal = (NoteSignal) it7.next();
            List listDistinct = CollectionsKt.distinct(noteSignal.getEntries());
            ArrayList arrayList10 = new ArrayList();
            for (Object obj : listDistinct) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0 && iIntValue < input.size()) {
                    arrayList10.add(obj);
                }
            }
            ArrayList arrayList11 = arrayList10;
            ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList11, 10));
            Iterator it8 = arrayList11.iterator();
            while (it8.hasNext()) {
                arrayList12.add(input.get(((Number) it8.next()).intValue()));
            }
            ArrayList arrayList13 = arrayList12;
            if (!arrayList13.isEmpty() && !StringsKt.isBlank(noteSignal.getText())) {
                ArrayList arrayList14 = arrayList13;
                if ((arrayList14 instanceof Collection) && arrayList14.isEmpty()) {
                    String text = noteSignal.getText();
                    arrayList = new ArrayList();
                    it = arrayList14.iterator();
                    while (it.hasNext()) {
                        CollectionsKt.addAll(arrayList, ((SpanInput) it.next()).getLine().getNotes());
                    }
                    List listDistinct2 = CollectionsKt.distinct(arrayList);
                    arrayList2 = new ArrayList();
                    for (Object obj2 : listDistinct2) {
                        if (hashSet2.contains((String) obj2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList15 = arrayList2;
                    arrayList3 = new ArrayList();
                    it2 = arrayList14.iterator();
                    while (it2.hasNext()) {
                        CollectionsKt.addAll(arrayList3, ((SpanInput) it2.next()).getLine().getApps());
                    }
                    List listDistinct3 = CollectionsKt.distinct(arrayList3);
                    if (kind == SpanKind.Week) {
                        arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                        it5 = arrayList14.iterator();
                        while (it5.hasNext()) {
                            arrayList7.add(Long.valueOf(((SpanInput) it5.next()).getFrom()));
                        }
                        arrayList5 = arrayList7;
                    } else {
                        arrayList4 = new ArrayList();
                        it3 = arrayList14.iterator();
                        while (it3.hasNext()) {
                            CollectionsKt.addAll(arrayList4, ((SpanInput) it3.next()).getLine().getDays());
                        }
                        arrayList5 = arrayList4;
                    }
                    List listDistinct4 = CollectionsKt.distinct(arrayList5);
                    if (kind == SpanKind.Month) {
                        arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                        it4 = arrayList14.iterator();
                        while (it4.hasNext()) {
                            arrayList6.add(Long.valueOf(((SpanInput) it4.next()).getFrom()));
                        }
                        listEmptyList = CollectionsKt.distinct(arrayList6);
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    digestLine = new DigestLine(text, arrayList15, listDistinct3, listDistinct4, listEmptyList);
                } else {
                    Iterator it9 = arrayList14.iterator();
                    while (true) {
                        if (!it9.hasNext()) {
                            String text2 = noteSignal.getText();
                            arrayList = new ArrayList();
                            it = arrayList14.iterator();
                            while (it.hasNext()) {
                                CollectionsKt.addAll(arrayList, ((SpanInput) it.next()).getLine().getNotes());
                            }
                            List listDistinct5 = CollectionsKt.distinct(arrayList);
                            arrayList2 = new ArrayList();
                            while (r7.hasNext()) {
                                if (hashSet2.contains((String) obj2)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList16 = arrayList2;
                            arrayList3 = new ArrayList();
                            it2 = arrayList14.iterator();
                            while (it2.hasNext()) {
                                CollectionsKt.addAll(arrayList3, ((SpanInput) it2.next()).getLine().getApps());
                            }
                            List listDistinct6 = CollectionsKt.distinct(arrayList3);
                            if (kind == SpanKind.Week) {
                                arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                                it5 = arrayList14.iterator();
                                while (it5.hasNext()) {
                                    arrayList7.add(Long.valueOf(((SpanInput) it5.next()).getFrom()));
                                }
                                arrayList5 = arrayList7;
                            } else {
                                arrayList4 = new ArrayList();
                                it3 = arrayList14.iterator();
                                while (it3.hasNext()) {
                                    CollectionsKt.addAll(arrayList4, ((SpanInput) it3.next()).getLine().getDays());
                                }
                                arrayList5 = arrayList4;
                            }
                            List listDistinct7 = CollectionsKt.distinct(arrayList5);
                            if (kind == SpanKind.Month) {
                                arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                                it4 = arrayList14.iterator();
                                while (it4.hasNext()) {
                                    arrayList6.add(Long.valueOf(((SpanInput) it4.next()).getFrom()));
                                }
                                listEmptyList = CollectionsKt.distinct(arrayList6);
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            digestLine = new DigestLine(text2, arrayList16, listDistinct6, listDistinct7, listEmptyList);
                        } else if (!setSpan$there(kind, this, (SpanInput) it9.next())) {
                        }
                    }
                }
            }
            if (digestLine != null) {
                arrayList9.add(digestLine);
            }
        }
        ArrayList arrayList17 = arrayList9;
        Iterator<T> it10 = lower(kind, start).iterator();
        if (it10.hasNext()) {
            Long lValueOf = Long.valueOf(((Lower) it10.next()).getMadeAtMs());
            loop11: while (true) {
                l = lValueOf;
                do {
                    if (!it10.hasNext()) {
                        break loop11;
                    } else {
                        lValueOf = Long.valueOf(((Lower) it10.next()).getMadeAtMs());
                    }
                } while (l.compareTo(lValueOf) >= 0);
            }
        }
        Long l2 = l;
        long jMax = Math.max(nowMs, l2 != null ? l2.longValue() : 0L);
        List<Lower> listLower = lower(kind, start);
        ArrayList arrayList18 = new ArrayList();
        for (Object obj3 : listLower) {
            Lower lower = (Lower) obj3;
            if (partial || !lower.getPartial()) {
                arrayList18.add(obj3);
            }
        }
        ArrayList arrayList19 = arrayList18;
        Iterator it11 = arrayList19.iterator();
        int leftOut = 0;
        int i2 = 0;
        while (it11.hasNext()) {
            List<DigestLine> lines2 = ((Lower) it11.next()).getLines();
            if ((lines2 instanceof Collection) && lines2.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it12 = lines2.iterator();
                i = 0;
                while (it12.hasNext()) {
                    if (!StringsKt.isBlank(((DigestLine) it12.next()).getText()) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
        }
        LinkedHashMap<Long, SpanDigest> linkedHashMapStore = store(kind);
        Long lValueOf2 = Long.valueOf(start);
        int size = input.size();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i2 - input.size(), 0);
        Iterator it13 = arrayList19.iterator();
        while (it13.hasNext()) {
            leftOut += ((Lower) it13.next()).getLeftOut();
        }
        int i3 = iCoerceAtLeast + leftOut;
        List<SpanInput> list = input;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it14 = list.iterator();
            while (true) {
                if (it14.hasNext()) {
                    if (!setSpan$there(kind, this, (SpanInput) it14.next())) {
                        strKept = "";
                        break;
                    }
                } else {
                    strKept = kept(brief, arrayList17.size(), lines.size());
                    break;
                }
            }
        } else {
            strKept = kept(brief, arrayList17.size(), lines.size());
            break;
        }
        SpanDigest spanDigest = new SpanDigest(start, jMax, (List) arrayList17, partial, size, i3, strKept, (List) null, false, 384, (DefaultConstructorMarker) null);
        if (spanDigest.getBrief().length() != 0) {
            ArrayList arrayList20 = new ArrayList();
            Iterator<T> it15 = list.iterator();
            while (it15.hasNext()) {
                CollectionsKt.addAll(arrayList20, ((SpanInput) it15.next()).getLine().getApps());
            }
            spanDigest = spanDigest.copy((447 & 1) != 0 ? spanDigest.start : 0L, (447 & 2) != 0 ? spanDigest.madeAtMs : 0L, (447 & 4) != 0 ? spanDigest.lines : null, (447 & 8) != 0 ? spanDigest.partial : false, (447 & 16) != 0 ? spanDigest.inputCount : 0, (447 & 32) != 0 ? spanDigest.leftOut : 0, (447 & 64) != 0 ? spanDigest.brief : null, (447 & 128) != 0 ? spanDigest.briefApps : CollectionsKt.distinct(arrayList20), (447 & 256) != 0 ? spanDigest.removed : false);
        }
        linkedHashMapStore.put(lValueOf2, spanDigest);
    }

    private static final boolean setSpan$there(SpanKind spanKind, DigestPool digestPool, SpanInput spanInput) {
        int i = WhenMappings.$EnumSwitchMapping$0[spanKind.ordinal()];
        List<DigestLine> lines = null;
        if (i == 1) {
            DayDigest dayDigest = digestPool.days.get(Long.valueOf(spanInput.getFrom()));
            if (dayDigest != null) {
                lines = dayDigest.getLines();
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SpanDigest spanDigest = digestPool.weeks.get(Long.valueOf(spanInput.getFrom()));
            if (spanDigest != null) {
                lines = spanDigest.getLines();
            }
        }
        if (lines != null) {
            List<DigestLine> list = lines;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (DigestLine digestLine : list) {
                    if (Intrinsics.areEqual(digestLine.getText(), spanInput.getLine().getText()) && Intrinsics.areEqual(digestLine.getApps(), spanInput.getLine().getApps())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean deleteSpan(SpanKind kind, final long start) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        SpanDigest spanDigest = store(kind).get(Long.valueOf(start));
        if (spanDigest != null) {
            if (spanDigest.getRemoved()) {
                spanDigest = null;
            }
            if (spanDigest != null) {
                store(kind).put(Long.valueOf(start), new SpanDigest(start, spanDigest.getMadeAtMs(), CollectionsKt.emptyList(), false, 0, 0, (String) null, (List) null, true, 248, (DefaultConstructorMarker) null));
                if (kind != SpanKind.Week) {
                    return true;
                }
                dropLines(false, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DigestPool.deleteSpan$lambda$85(start, (DigestLine) obj));
                    }
                });
                clearBriefs(start, false);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deleteSpan$lambda$85(long j, DigestLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWeeks().contains(Long.valueOf(j));
    }

    static /* synthetic */ boolean clearBriefs$default(DigestPool digestPool, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return digestPool.clearBriefs(j, z);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    private final boolean clearBriefs(long day, boolean fromDay) {
        boolean z;
        DayDigest dayDigest;
        if (!fromDay || (dayDigest = this.days.get(Long.valueOf(day))) == null) {
            z = false;
        } else {
            DayDigest dayDigest2 = dayDigest.getBrief().length() > 0 ? dayDigest : null;
            if (dayDigest2 != null) {
                this.days.put(Long.valueOf(day), dayDigest2.copy((447 & 1) != 0 ? dayDigest2.day : 0L, (447 & 2) != 0 ? dayDigest2.madeAtMs : 0L, (447 & 4) != 0 ? dayDigest2.lines : null, (447 & 8) != 0 ? dayDigest2.partial : false, (447 & 16) != 0 ? dayDigest2.noteCount : 0, (447 & 32) != 0 ? dayDigest2.leftOut : 0, (447 & 64) != 0 ? dayDigest2.brief : "", (447 & 128) != 0 ? dayDigest2.briefApps : null, (447 & 256) != 0 ? dayDigest2.removed : false));
                z = true;
            } else {
                z = false;
            }
        }
        Companion companion = INSTANCE;
        long jWeekOf = companion.weekOf(day);
        SpanDigest spanDigest = this.weeks.get(Long.valueOf(jWeekOf));
        if (spanDigest != null) {
            SpanDigest spanDigest2 = spanDigest.getBrief().length() > 0 ? spanDigest : null;
            if (spanDigest2 != null) {
                this.weeks.put(Long.valueOf(jWeekOf), spanDigest2.copy((447 & 1) != 0 ? spanDigest2.start : 0L, (447 & 2) != 0 ? spanDigest2.madeAtMs : 0L, (447 & 4) != 0 ? spanDigest2.lines : null, (447 & 8) != 0 ? spanDigest2.partial : false, (447 & 16) != 0 ? spanDigest2.inputCount : 0, (447 & 32) != 0 ? spanDigest2.leftOut : 0, (447 & 64) != 0 ? spanDigest2.brief : "", (447 & 128) != 0 ? spanDigest2.briefApps : null, (447 & 256) != 0 ? spanDigest2.removed : false));
                z = true;
            }
        }
        long jMonthOfWeek = companion.monthOfWeek(jWeekOf);
        SpanDigest spanDigest3 = this.months.get(Long.valueOf(jMonthOfWeek));
        if (spanDigest3 != null) {
            SpanDigest spanDigest4 = spanDigest3.getBrief().length() > 0 ? spanDigest3 : null;
            if (spanDigest4 != null) {
                this.months.put(Long.valueOf(jMonthOfWeek), spanDigest4.copy((447 & 1) != 0 ? spanDigest4.start : 0L, (447 & 2) != 0 ? spanDigest4.madeAtMs : 0L, (447 & 4) != 0 ? spanDigest4.lines : null, (447 & 8) != 0 ? spanDigest4.partial : false, (447 & 16) != 0 ? spanDigest4.inputCount : 0, (447 & 32) != 0 ? spanDigest4.leftOut : 0, (447 & 64) != 0 ? spanDigest4.brief : "", (447 & 128) != 0 ? spanDigest4.briefApps : null, (447 & 256) != 0 ? spanDigest4.removed : false));
                return true;
            }
        }
        return z;
    }

    private final String kept(String brief, int stored, int given) {
        return (stored <= 0 || stored != given || brief == null) ? "" : brief;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean dropLines(boolean fromDays, Function1<? super DigestLine, Boolean> gone) {
        boolean z;
        if (fromDays) {
            Set<Map.Entry<Long, DayDigest>> setEntrySet = this.days.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            z = false;
            for (Object obj : CollectionsKt.toList(setEntrySet)) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                Long l = (Long) key;
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                DayDigest dayDigest = (DayDigest) value;
                List<DigestLine> lines = dayDigest.getLines();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : lines) {
                    if (!gone.invoke(obj2).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.size() != dayDigest.getLines().size()) {
                    this.days.put(l, dayDigest.copy((447 & 1) != 0 ? dayDigest.day : 0L, (447 & 2) != 0 ? dayDigest.madeAtMs : 0L, (447 & 4) != 0 ? dayDigest.lines : arrayList2, (447 & 8) != 0 ? dayDigest.partial : false, (447 & 16) != 0 ? dayDigest.noteCount : 0, (447 & 32) != 0 ? dayDigest.leftOut : 0, (447 & 64) != 0 ? dayDigest.brief : "", (447 & 128) != 0 ? dayDigest.briefApps : null, (447 & 256) != 0 ? dayDigest.removed : false));
                    z = true;
                }
            }
        } else {
            z = false;
        }
        for (LinkedHashMap linkedHashMap : CollectionsKt.listOf((Object[]) new LinkedHashMap[]{this.weeks, this.months})) {
            Set setEntrySet2 = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            for (Object obj3 : CollectionsKt.toList(setEntrySet2)) {
                Intrinsics.checkNotNullExpressionValue(obj3, "next(...)");
                Map.Entry entry2 = (Map.Entry) obj3;
                Object key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
                Long l2 = (Long) key2;
                Object value2 = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "component2(...)");
                SpanDigest spanDigest = (SpanDigest) value2;
                List<DigestLine> lines2 = spanDigest.getLines();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : lines2) {
                    if (!gone.invoke(obj4).booleanValue()) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                if (arrayList4.size() != spanDigest.getLines().size()) {
                    linkedHashMap.put(l2, spanDigest.copy((447 & 1) != 0 ? spanDigest.start : 0L, (447 & 2) != 0 ? spanDigest.madeAtMs : 0L, (447 & 4) != 0 ? spanDigest.lines : arrayList4, (447 & 8) != 0 ? spanDigest.partial : false, (447 & 16) != 0 ? spanDigest.inputCount : 0, (447 & 32) != 0 ? spanDigest.leftOut : 0, (447 & 64) != 0 ? spanDigest.brief : "", (447 & 128) != 0 ? spanDigest.briefApps : null, (447 & 256) != 0 ? spanDigest.removed : false));
                    z = true;
                }
            }
        }
        return z;
    }

    public final List<DigestNote> all() {
        return CollectionsKt.toList(this.notes);
    }

    public final List<DigestNote> notes(long day) {
        ArrayList<DigestNote> arrayList = this.notes;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((DigestNote) obj).getDay() == day) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.wangzan101.mika.core.proactive.DigestPool$notes$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((DigestNote) t).getFromMs()), Long.valueOf(((DigestNote) t2).getFromMs()));
            }
        });
    }

    public static /* synthetic */ int add$default(DigestPool digestPool, String str, List list, List list2, ZoneId zoneId, long j, int i, Object obj) {
        if ((i & 16) != 0) {
            j = 0;
        }
        return digestPool.add(str, list, list2, zoneId, j);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x014d  */
    public final int add(String packageName, List<NoticeEntry> entries, List<NoteSignal> signals, ZoneId zone, long nowMs) {
        String strDisplayName;
        List<NoticeEntry> entries2 = entries;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(entries2, "entries");
        Intrinsics.checkNotNullParameter(signals, "signals");
        Intrinsics.checkNotNullParameter(zone, "zone");
        int i = 0;
        for (NoteSignal noteSignal : signals) {
            List listDistinct = CollectionsKt.distinct(noteSignal.getEntries());
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDistinct) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0 && iIntValue < entries2.size()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(entries2.get(((Number) it.next()).intValue()));
            }
            ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty() && !StringsKt.isBlank(noteSignal.getText())) {
                ArrayList arrayList5 = arrayList4;
                Iterator it2 = arrayList5.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                long atMs = ((NoticeEntry) it2.next()).getAtMs();
                while (it2.hasNext()) {
                    long atMs2 = ((NoticeEntry) it2.next()).getAtMs();
                    if (atMs > atMs2) {
                        atMs = atMs2;
                    }
                }
                Iterator it3 = arrayList5.iterator();
                if (!it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                long atMs3 = ((NoticeEntry) it3.next()).getAtMs();
                while (it3.hasNext()) {
                    long atMs4 = ((NoticeEntry) it3.next()).getAtMs();
                    if (atMs3 < atMs4) {
                        atMs3 = atMs4;
                    }
                }
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    arrayList6.add(((NoticeEntry) it4.next()).getTitle());
                }
                String str = (String) CollectionsKt.singleOrNull(CollectionsKt.distinct(arrayList6));
                if (str == null) {
                    strDisplayName = null;
                } else {
                    if (StringsKt.isBlank(str)) {
                        str = null;
                    }
                    if (str != null) {
                        strDisplayName = ContactIdentity.INSTANCE.displayName(str);
                    } else {
                        strDisplayName = null;
                    }
                }
                String strInvoke = this.newId.invoke();
                while (true) {
                    ArrayList<DigestNote> arrayList7 = this.notes;
                    if ((arrayList7 instanceof Collection) && arrayList7.isEmpty()) {
                        break;
                    }
                    Iterator<T> it5 = arrayList7.iterator();
                    do {
                        if (!it5.hasNext()) {
                            break;
                        }
                    } while (!Intrinsics.areEqual(((DigestNote) it5.next()).getId(), strInvoke));
                    strInvoke = this.newId.invoke();
                }
                this.notes.add(new DigestNote(strInvoke, packageName, TopicPool.INSTANCE.dayOf(atMs3, zone), atMs, atMs3, arrayList4.size(), strDisplayName, noteSignal.getText(), nowMs));
                i++;
            }
            entries2 = entries;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean expire$lambda$102(long j, DigestNote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDay() < j - 8;
    }

    public final boolean expire(final long today) {
        boolean zRemoveAll = CollectionsKt.removeAll((List) this.notes, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestPool.expire$lambda$102(today, (DigestNote) obj));
            }
        });
        Set<Long> setKeySet = this.days.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        boolean zRemoveAll2 = CollectionsKt.removeAll(setKeySet, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestPool.expire$lambda$103(today, (Long) obj));
            }
        });
        Set<Long> setKeySet2 = this.weeks.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        boolean zRemoveAll3 = CollectionsKt.removeAll(setKeySet2, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestPool.expire$lambda$104(today, (Long) obj));
            }
        });
        Set<Long> setKeySet3 = this.months.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
        boolean zRemoveAll4 = CollectionsKt.removeAll(setKeySet3, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestPool.expire$lambda$105(this.f$0, today, (Long) obj));
            }
        });
        if (zRemoveAll) {
            forgetDeadNotes();
        }
        return zRemoveAll || zRemoveAll2 || zRemoveAll3 || zRemoveAll4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean expire$lambda$103(long j, Long it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.longValue() < j - 35;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean expire$lambda$104(long j, Long it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.longValue() + ((long) 6) < j - 182;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean expire$lambda$105(DigestPool digestPool, long j, Long it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return digestPool.lastDayOfMonth(it.longValue()) < j - 730;
    }

    private final long lastDayOfMonth(long monthStart) {
        return LocalDate.ofEpochDay(monthStart).plusMonths(1L).toEpochDay() - 1;
    }

    private final void forgetDeadNotes() {
        ArrayList<DigestNote> arrayList = this.notes;
        HashSet hashSet = new HashSet();
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((DigestNote) it.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        Set<Map.Entry<Long, DayDigest>> setEntrySet = this.days.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Object obj : CollectionsKt.toList(setEntrySet)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Long l = (Long) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            DayDigest dayDigest = (DayDigest) value;
            List<DigestLine> listForgetDeadNotes$trim = forgetDeadNotes$trim(hashSet2, dayDigest.getLines());
            if (listForgetDeadNotes$trim != null) {
                this.days.put(l, dayDigest.copy((447 & 1) != 0 ? dayDigest.day : 0L, (447 & 2) != 0 ? dayDigest.madeAtMs : 0L, (447 & 4) != 0 ? dayDigest.lines : listForgetDeadNotes$trim, (447 & 8) != 0 ? dayDigest.partial : false, (447 & 16) != 0 ? dayDigest.noteCount : 0, (447 & 32) != 0 ? dayDigest.leftOut : 0, (447 & 64) != 0 ? dayDigest.brief : null, (447 & 128) != 0 ? dayDigest.briefApps : null, (447 & 256) != 0 ? dayDigest.removed : false));
            }
        }
        for (LinkedHashMap linkedHashMap : CollectionsKt.listOf((Object[]) new LinkedHashMap[]{this.weeks, this.months})) {
            Set setEntrySet2 = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            for (Object obj2 : CollectionsKt.toList(setEntrySet2)) {
                Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                Map.Entry entry2 = (Map.Entry) obj2;
                Object key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
                Long l2 = (Long) key2;
                Object value2 = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "component2(...)");
                SpanDigest spanDigest = (SpanDigest) value2;
                List<DigestLine> listForgetDeadNotes$trim2 = forgetDeadNotes$trim(hashSet2, spanDigest.getLines());
                if (listForgetDeadNotes$trim2 != null) {
                    linkedHashMap.put(l2, spanDigest.copy((447 & 1) != 0 ? spanDigest.start : 0L, (447 & 2) != 0 ? spanDigest.madeAtMs : 0L, (447 & 4) != 0 ? spanDigest.lines : listForgetDeadNotes$trim2, (447 & 8) != 0 ? spanDigest.partial : false, (447 & 16) != 0 ? spanDigest.inputCount : 0, (447 & 32) != 0 ? spanDigest.leftOut : 0, (447 & 64) != 0 ? spanDigest.brief : null, (447 & 128) != 0 ? spanDigest.briefApps : null, (447 & 256) != 0 ? spanDigest.removed : false));
                }
            }
        }
    }

    private static final List<DigestLine> forgetDeadNotes$trim(HashSet<String> hashSet, List<DigestLine> list) {
        List<DigestLine> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                List<String> notes = ((DigestLine) it.next()).getNotes();
                if (!(notes instanceof Collection) || !notes.isEmpty()) {
                    Iterator<T> it2 = notes.iterator();
                    while (it2.hasNext()) {
                        if (!hashSet.contains((String) it2.next())) {
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            for (DigestLine digestLine : list2) {
                                List<String> notes2 = digestLine.getNotes();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : notes2) {
                                    if (hashSet.contains((String) obj)) {
                                        arrayList2.add(obj);
                                    }
                                }
                                arrayList.add(DigestLine.copy$default(digestLine, null, arrayList2, null, null, null, 29, null));
                            }
                            return arrayList;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean removePackages(final Function1<? super String, Boolean> keep) {
        Intrinsics.checkNotNullParameter(keep, "keep");
        ArrayList<DigestNote> arrayList = this.notes;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!keep.invoke(((DigestNote) obj).getPackageName()).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((DigestNote) it.next()).getDay()));
        }
        boolean zRemoveAll = CollectionsKt.removeAll((List) this.notes, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(DigestPool.removePackages$lambda$115(keep, (DigestNote) obj2));
            }
        });
        boolean zDropLines = dropLines(true, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(DigestPool.removePackages$lambda$116(keep, (DigestLine) obj2));
            }
        });
        Iterator it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        boolean z = false;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (clearBriefs$default(this, ((Number) next).longValue(), false, 2, null)) {
                z = true;
            }
        }
        Set<Map.Entry<Long, DayDigest>> setEntrySet = this.days.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Object obj2 : CollectionsKt.toList(setEntrySet)) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            Map.Entry entry = (Map.Entry) obj2;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Long l = (Long) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            DayDigest dayDigest = (DayDigest) value;
            if (removePackages$stale(keep, dayDigest.getBrief(), dayDigest.getBriefApps())) {
                this.days.put(l, dayDigest.copy((447 & 1) != 0 ? dayDigest.day : 0L, (447 & 2) != 0 ? dayDigest.madeAtMs : 0L, (447 & 4) != 0 ? dayDigest.lines : null, (447 & 8) != 0 ? dayDigest.partial : false, (447 & 16) != 0 ? dayDigest.noteCount : 0, (447 & 32) != 0 ? dayDigest.leftOut : 0, (447 & 64) != 0 ? dayDigest.brief : "", (447 & 128) != 0 ? dayDigest.briefApps : CollectionsKt.emptyList(), (447 & 256) != 0 ? dayDigest.removed : false));
                z = true;
            }
        }
        for (LinkedHashMap linkedHashMap : CollectionsKt.listOf((Object[]) new LinkedHashMap[]{this.weeks, this.months})) {
            Set setEntrySet2 = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            for (Object obj3 : CollectionsKt.toList(setEntrySet2)) {
                Intrinsics.checkNotNullExpressionValue(obj3, "next(...)");
                Map.Entry entry2 = (Map.Entry) obj3;
                Object key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
                Long l2 = (Long) key2;
                Object value2 = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "component2(...)");
                SpanDigest spanDigest = (SpanDigest) value2;
                if (removePackages$stale(keep, spanDigest.getBrief(), spanDigest.getBriefApps())) {
                    linkedHashMap.put(l2, spanDigest.copy((447 & 1) != 0 ? spanDigest.start : 0L, (447 & 2) != 0 ? spanDigest.madeAtMs : 0L, (447 & 4) != 0 ? spanDigest.lines : null, (447 & 8) != 0 ? spanDigest.partial : false, (447 & 16) != 0 ? spanDigest.inputCount : 0, (447 & 32) != 0 ? spanDigest.leftOut : 0, (447 & 64) != 0 ? spanDigest.brief : "", (447 & 128) != 0 ? spanDigest.briefApps : CollectionsKt.emptyList(), (447 & 256) != 0 ? spanDigest.removed : false));
                    z = true;
                }
            }
        }
        return zRemoveAll || zDropLines || z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removePackages$lambda$115(Function1 function1, DigestNote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !((Boolean) function1.invoke(it.getPackageName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removePackages$lambda$116(Function1 function1, DigestLine line) {
        boolean z;
        Intrinsics.checkNotNullParameter(line, "line");
        List<String> apps = line.getApps();
        if ((apps instanceof Collection) && apps.isEmpty()) {
            z = true;
        } else {
            Iterator<T> it = apps.iterator();
            while (it.hasNext()) {
                if (!((Boolean) function1.invoke(it.next())).booleanValue()) {
                    z = false;
                }
            }
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final boolean removePackages$stale(Function1<? super String, Boolean> function1, String str, List<String> list) {
        if (str.length() > 0) {
            if (!list.isEmpty()) {
                List<String> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (!function1.invoke(it.next()).booleanValue()) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean deleteDay(final long day) {
        DayDigest dayDigest = this.days.get(Long.valueOf(day));
        if (dayDigest != null) {
            if (dayDigest.getRemoved()) {
                dayDigest = null;
            }
            if (dayDigest != null) {
                this.days.put(Long.valueOf(day), new DayDigest(day, dayDigest.getMadeAtMs(), CollectionsKt.emptyList(), false, 0, 0, (String) null, (List) null, true, 248, (DefaultConstructorMarker) null));
                dropLines(false, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DigestPool.deleteDay$lambda$118(day, (DigestLine) obj));
                    }
                });
                clearBriefs(day, false);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deleteDay$lambda$118(long j, DigestLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDays().contains(Long.valueOf(j));
    }

    public final boolean delete(final String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.notes.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DigestNote) next).getId(), id));
        DigestNote digestNote = (DigestNote) next;
        if (digestNote == null) {
            return false;
        }
        long day = digestNote.getDay();
        CollectionsKt.removeAll((List) this.notes, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestPool.delete$lambda$120(id, (DigestNote) obj));
            }
        });
        dropLines(true, new Function1() { // from class: com.wangzan101.mika.core.proactive.DigestPool$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestPool.delete$lambda$121(id, (DigestLine) obj));
            }
        });
        clearBriefs$default(this, day, false, 2, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean delete$lambda$120(String str, DigestNote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean delete$lambda$121(String str, DigestLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNotes().contains(str);
    }

    public final boolean clear() {
        if (this.notes.isEmpty() && this.days.isEmpty() && this.weeks.isEmpty() && this.months.isEmpty()) {
            return false;
        }
        this.notes.clear();
        this.days.clear();
        this.weeks.clear();
        this.months.clear();
        return true;
    }

    /* JADX INFO: compiled from: DigestPool.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DigestPool$Companion;", "", "<init>", "()V", "weekOf", "", "day", "monthOf", "monthOfWeek", "week", "monthCover", "Lkotlin/ranges/LongRange;", "month", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long weekOf(long day) {
            return day - Math.floorMod(((long) 3) + day, 7L);
        }

        public final long monthOf(long day) {
            return LocalDate.ofEpochDay(day).withDayOfMonth(1).toEpochDay();
        }

        public final long monthOfWeek(long week) {
            return monthOf(week + ((long) 6));
        }

        public final LongRange monthCover(long month) {
            long epochDay = LocalDate.ofEpochDay(month).plusMonths(1L).toEpochDay();
            long jWeekOf = weekOf(epochDay - 1);
            long j = 6;
            if (jWeekOf + j >= epochDay) {
                jWeekOf -= (long) 7;
            }
            return new LongRange(weekOf(month), jWeekOf + j);
        }
    }
}
