package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.text.Normalizer;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TopicPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u0001:\u0002BCB!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0002\u001a\u00020\u0003J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aJ\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0086\u0002J4\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00162\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006JD\u0010$\u001a\u00020%2\u0006\u0010#\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\"J&\u0010-\u001a\u00020\"2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060/2\u0006\u00100\u001a\u0002012\b\b\u0002\u0010,\u001a\u00020\"J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060/2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u00103\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0006J\u0016\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006J\u0006\u00107\u001a\u00020\"J\u0006\u00108\u001a\u000209J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060/J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060/2\u0006\u0010#\u001a\u00020\u0006J\u001a\u0010<\u001a\u0004\u0018\u00010\u000b2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0006H\u0002J(\u0010@\u001a\u00020\u00062\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\r\u001a\"\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00060\u00060\u000ej\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00060\u0006`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010\u0011\u001a>\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00060\u00060\nj\u001e\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00060\u0006`\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TopicPool;", "", McpCategory.DATA, "Lcom/wangzan101/mika/core/proactive/TopicPoolData;", "newId", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/proactive/TopicPoolData;Lkotlin/jvm/functions/Function0;)V", "topics", "Ljava/util/LinkedHashMap;", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "Lkotlin/collections/LinkedHashMap;", "blocked", "Ljava/util/LinkedHashSet;", "kotlin.jvm.PlatformType", "Lkotlin/collections/LinkedHashSet;", "aliases", "moved", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "blockedCount", "", "getBlockedCount", "()I", McpCategory.ALL, "", "get", "id", "strongest", "nowMs", "", "limit", "includeSensitive", "", "packageName", "apply", "Lcom/wangzan101/mika/core/proactive/TopicPool$Applied;", "events", "Lcom/wangzan101/mika/core/proactive/LearnEvent;", "signals", "Lcom/wangzan101/mika/core/proactive/LearnSignal;", "zone", "Ljava/time/ZoneId;", "allowSensitive", "addOutcome", "ids", "", "outcome", "Lcom/wangzan101/mika/core/proactive/LearnOutcome;", "maintain", "delete", "merge", "fromId", "intoId", "allowAgain", "clear", "", "deleteSensitive", "clearApp", "findSame", "kind", "Lcom/wangzan101/mika/core/proactive/TopicKind;", "label", "create", "sensitive", "Applied", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopicPool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex SPACES = new Regex("[\\s\\p{Z}\\u200B\\uFEFF]+");
    private final LinkedHashMap<String, String> aliases;
    private final LinkedHashSet<String> blocked;
    private final HashMap<String, String> moved;
    private final Function0<String> newId;
    private final LinkedHashMap<String, ObservedTopic> topics;

    /* JADX INFO: compiled from: TopicPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LearnOutcome.values().length];
            try {
                iArr[LearnOutcome.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LearnOutcome.Dismissed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LearnOutcome.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TopicPool() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.TopicPool$1, reason: invalid class name */
    /* JADX INFO: compiled from: TopicPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<String> {
        AnonymousClass1(Object obj) {
            super(0, obj, Companion.class, "randomId", "randomId()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((Companion) this.receiver).randomId();
        }
    }

    public TopicPool(TopicPoolData data, Function0<String> newId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(newId, "newId");
        this.newId = newId;
        LinkedHashMap<String, ObservedTopic> linkedHashMap = new LinkedHashMap<>();
        for (ObservedTopic observedTopic : data.getTopics()) {
            linkedHashMap.put(observedTopic.getId(), observedTopic);
        }
        this.topics = linkedHashMap;
        this.blocked = new LinkedHashSet<>(data.getBlocked());
        this.aliases = new LinkedHashMap<>(data.getMerged());
        this.moved = new HashMap<>();
    }

    public /* synthetic */ TopicPool(TopicPoolData topicPoolData, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TopicPoolData(0, (List) null, (List) null, (Map) null, 15, (DefaultConstructorMarker) null) : topicPoolData, (i & 2) != 0 ? new AnonymousClass1(INSTANCE) : anonymousClass1);
    }

    public final TopicPoolData data() {
        Collection<ObservedTopic> collectionValues = this.topics.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = CollectionsKt.toList(collectionValues);
        List list2 = CollectionsKt.toList(this.blocked);
        LinkedHashMap<String, String> linkedHashMap = this.aliases;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
            if (this.topics.containsKey(entry.getValue())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return new TopicPoolData(0, list, list2, linkedHashMap2, 1, (DefaultConstructorMarker) null);
    }

    public final int getBlockedCount() {
        return this.blocked.size();
    }

    public final List<ObservedTopic> all() {
        Collection<ObservedTopic> collectionValues = this.topics.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    public final ObservedTopic get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.topics.get(id);
    }

    public static /* synthetic */ List strongest$default(TopicPool topicPool, long j, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 30;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            str = null;
        }
        return topicPool.strongest(j, i3, z2, str);
    }

    public final List<ObservedTopic> strongest(final long nowMs, int limit, boolean includeSensitive, String packageName) {
        List listTake;
        Collection<ObservedTopic> collectionValues = this.topics.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            ObservedTopic observedTopic = (ObservedTopic) obj;
            if (includeSensitive || !observedTopic.getSensitive()) {
                arrayList.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.TopicPool$strongest$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((ObservedTopic) t2).score(nowMs)), Double.valueOf(((ObservedTopic) t).score(nowMs)));
            }
        });
        if (packageName == null) {
            listTake = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listSortedWith) {
                if (((ObservedTopic) obj2).getEvidence().containsKey(packageName)) {
                    arrayList2.add(obj2);
                }
            }
            listTake = CollectionsKt.take(arrayList2, (limit * 2) / 3);
        }
        HashSet hashSet = new HashSet();
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            hashSet.add(((ObservedTopic) it.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        List list = listTake;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listSortedWith) {
            if (!hashSet2.contains(((ObservedTopic) obj3).getId())) {
                arrayList3.add(obj3);
            }
        }
        return CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.take(arrayList3, limit - listTake.size()));
    }

    /* JADX INFO: compiled from: TopicPool.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TopicPool$Applied;", "", "byEvent", "", "", "", "", "applied", "missing", "blocked", "<init>", "(Ljava/util/Map;III)V", "getByEvent", "()Ljava/util/Map;", "getApplied", "()I", "getMissing", "getBlocked", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Applied {
        private final int applied;
        private final int blocked;
        private final Map<Integer, Set<String>> byEvent;
        private final int missing;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Applied copy$default(Applied applied, Map map, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                map = applied.byEvent;
            }
            if ((i4 & 2) != 0) {
                i = applied.applied;
            }
            if ((i4 & 4) != 0) {
                i2 = applied.missing;
            }
            if ((i4 & 8) != 0) {
                i3 = applied.blocked;
            }
            return applied.copy(map, i, i2, i3);
        }

        public final Map<Integer, Set<String>> component1() {
            return this.byEvent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getApplied() {
            return this.applied;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMissing() {
            return this.missing;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBlocked() {
            return this.blocked;
        }

        public final Applied copy(Map<Integer, ? extends Set<String>> byEvent, int applied, int missing, int blocked) {
            Intrinsics.checkNotNullParameter(byEvent, "byEvent");
            return new Applied(byEvent, applied, missing, blocked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Applied)) {
                return false;
            }
            Applied applied = (Applied) other;
            return Intrinsics.areEqual(this.byEvent, applied.byEvent) && this.applied == applied.applied && this.missing == applied.missing && this.blocked == applied.blocked;
        }

        public int hashCode() {
            return (((((this.byEvent.hashCode() * 31) + Integer.hashCode(this.applied)) * 31) + Integer.hashCode(this.missing)) * 31) + Integer.hashCode(this.blocked);
        }

        public String toString() {
            return "Applied(byEvent=" + this.byEvent + ", applied=" + this.applied + ", missing=" + this.missing + ", blocked=" + this.blocked + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Applied(Map<Integer, ? extends Set<String>> byEvent, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(byEvent, "byEvent");
            this.byEvent = byEvent;
            this.applied = i;
            this.missing = i2;
            this.blocked = i3;
        }

        public /* synthetic */ Applied(Map map, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(map, i, i2, (i4 & 8) != 0 ? 0 : i3);
        }

        public final int getApplied() {
            return this.applied;
        }

        public final int getBlocked() {
            return this.blocked;
        }

        public final Map<Integer, Set<String>> getByEvent() {
            return this.byEvent;
        }

        public final int getMissing() {
            return this.missing;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0185 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0143 A[ADDED_TO_REGION] */
    public final Applied apply(String packageName, List<LearnEvent> events, List<LearnSignal> signals, long nowMs, ZoneId zone, boolean allowSensitive) {
        int i;
        int i2;
        String topicId;
        String strCreate;
        Iterator it;
        ZoneId zone2 = zone;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(signals, "signals");
        Intrinsics.checkNotNullParameter(zone2, "zone");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet();
        Iterator<LearnSignal> it2 = signals.iterator();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (it2.hasNext()) {
            LearnSignal next = it2.next();
            List listDistinct = CollectionsKt.distinct(next.getEvents());
            ArrayList arrayList = new ArrayList();
            Iterator it3 = listDistinct.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int iIntValue = ((Number) next2).intValue();
                if (iIntValue >= 0) {
                    it = it3;
                    if (iIntValue < events.size()) {
                        arrayList.add(next2);
                    }
                } else {
                    it = it3;
                }
                it3 = it;
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                it2 = it2;
            } else if (allowSensitive || !next.getSensitive()) {
                if (next.getTopicId() != null) {
                    topicId = this.moved.get(next.getTopicId());
                    if (topicId == null) {
                        topicId = next.getTopicId();
                    }
                    if (!this.topics.containsKey(topicId)) {
                        strCreate = null;
                    }
                    if (strCreate != null || (!allowSensitive && ((ObservedTopic) MapsKt.getValue(this.topics, strCreate)).getSensitive())) {
                        i4++;
                        i5 = i5;
                        it2 = it2;
                        i3 = i3;
                    } else {
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        Object linkedHashSet = linkedHashMap2.get(strCreate);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet();
                            linkedHashMap2.put(strCreate, linkedHashSet);
                        }
                        CollectionsKt.addAll((Collection) linkedHashSet, arrayList2);
                        if (next.getSensitive()) {
                            hashSet.add(strCreate);
                        }
                        i5++;
                        i4 = i4;
                        it2 = it2;
                        i3 = i3;
                    }
                } else if (next.getNewKind() == null || next.getNewLabel() == null) {
                    i3 = i3;
                    i5 = i5;
                    it2 = it2;
                    strCreate = null;
                    if (strCreate != null) {
                    }
                    i4++;
                    i5 = i5;
                    it2 = it2;
                    i3 = i3;
                } else {
                    ObservedTopic observedTopicFindSame = findSame(next.getNewKind(), next.getNewLabel());
                    if (observedTopicFindSame == null || (topicId = observedTopicFindSame.getId()) == null) {
                        LinkedHashMap<String, String> linkedHashMap3 = this.aliases;
                        Companion companion = INSTANCE;
                        String str = linkedHashMap3.get(companion.fingerprint(next.getNewLabel()));
                        strCreate = (str == null || !this.topics.containsKey(str)) ? null : str;
                        if (strCreate != null) {
                            if (strCreate != null) {
                            }
                            i4++;
                            i5 = i5;
                            it2 = it2;
                            i3 = i3;
                        } else if (this.blocked.contains(companion.fingerprint(next.getNewLabel()))) {
                            i3++;
                        } else {
                            it2 = it2;
                            i5 = i5;
                            i3 = i3;
                            strCreate = create(next.getNewKind(), next.getNewLabel(), next.getSensitive(), nowMs);
                            if (strCreate != null) {
                            }
                            i4++;
                            i5 = i5;
                            it2 = it2;
                            i3 = i3;
                        }
                    }
                }
                strCreate = topicId;
                if (strCreate != null) {
                }
                i4++;
                i5 = i5;
                it2 = it2;
                i3 = i3;
            } else {
                i4++;
            }
        }
        int i6 = i3;
        int i7 = i4;
        int i8 = i5;
        HashMap map = new HashMap();
        Iterator it4 = linkedHashMap.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry = (Map.Entry) it4.next();
            String str2 = (String) entry.getKey();
            LinkedHashSet linkedHashSet2 = (LinkedHashSet) entry.getValue();
            ObservedTopic observedTopic = (ObservedTopic) MapsKt.getValue(this.topics, str2);
            LinkedHashSet linkedHashSet3 = linkedHashSet2;
            Iterator it5 = linkedHashSet3.iterator();
            if (!it5.hasNext()) {
                throw new NoSuchElementException();
            }
            int i9 = i7;
            long postedAtMs = events.get(((Number) it5.next()).intValue()).getPostedAtMs();
            while (it5.hasNext()) {
                long postedAtMs2 = events.get(((Number) it5.next()).intValue()).getPostedAtMs();
                if (postedAtMs < postedAtMs2) {
                    postedAtMs = postedAtMs2;
                }
            }
            long jCoerceAtMost = RangesKt.coerceAtMost(postedAtMs, nowMs);
            LinkedHashMap<String, ObservedTopic> linkedHashMap4 = this.topics;
            Companion companion2 = INSTANCE;
            Iterator it6 = it4;
            int i10 = i8;
            Map<String, List<Long>> mapAddDays$core = companion2.addDays$core(observedTopic.getEvidence(), packageName, CollectionsKt.listOf(Long.valueOf(companion2.dayOf(jCoerceAtMost, zone2))));
            long jMax = Math.max(observedTopic.getLastSeenMs(), jCoerceAtMost);
            int opened = observedTopic.getOpened();
            boolean z = linkedHashSet3 instanceof Collection;
            if (z && linkedHashSet3.isEmpty()) {
                i = 0;
            } else {
                Iterator it7 = linkedHashSet3.iterator();
                i = 0;
                while (it7.hasNext()) {
                    if (events.get(((Number) it7.next()).intValue()).getOutcome() == LearnOutcome.Opened && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int i11 = opened + i;
            int dismissed = observedTopic.getDismissed();
            if (z && linkedHashSet3.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it8 = linkedHashSet3.iterator();
                i2 = 0;
                while (it8.hasNext()) {
                    if (events.get(((Number) it8.next()).intValue()).getOutcome() == LearnOutcome.Dismissed && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            linkedHashMap4.put(str2, observedTopic.copy((383 & 1) != 0 ? observedTopic.id : null, (383 & 2) != 0 ? observedTopic.kind : null, (383 & 4) != 0 ? observedTopic.label : null, (383 & 8) != 0 ? observedTopic.firstSeenMs : 0L, (383 & 16) != 0 ? observedTopic.lastSeenMs : jMax, (383 & 32) != 0 ? observedTopic.evidence : mapAddDays$core, (383 & 64) != 0 ? observedTopic.opened : i11, (383 & 128) != 0 ? observedTopic.dismissed : dismissed + i2, (383 & 256) != 0 ? observedTopic.sensitive : observedTopic.getSensitive() || hashSet.contains(str2)));
            Iterator it9 = linkedHashSet3.iterator();
            while (it9.hasNext()) {
                HashMap map2 = map;
                Integer numValueOf = Integer.valueOf(((Number) it9.next()).intValue());
                Object obj = map2.get(numValueOf);
                if (obj == null) {
                    obj = (Set) new HashSet();
                    map2.put(numValueOf, obj);
                }
                ((Collection) obj).add(str2);
            }
            zone2 = zone;
            it4 = it6;
            i7 = i9;
            i8 = i10;
        }
        int i12 = i8;
        int i13 = i7;
        maintain(nowMs);
        HashMap map3 = map;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(MapsKt.mapCapacity(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            Set set = (Set) entry2.getValue();
            HashSet hashSet2 = new HashSet();
            for (Object obj2 : set) {
                if (this.topics.containsKey((String) obj2)) {
                    hashSet2.add(obj2);
                }
            }
            linkedHashMap5.put(key, hashSet2);
        }
        return new Applied(linkedHashMap5, i12, i13, i6);
    }

    public static /* synthetic */ boolean addOutcome$default(TopicPool topicPool, Set set, LearnOutcome learnOutcome, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return topicPool.addOutcome(set, learnOutcome, z);
    }

    public final boolean addOutcome(Set<String> ids, LearnOutcome outcome, boolean allowSensitive) {
        ObservedTopic observedTopicCopy;
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        boolean z = false;
        for (String str : ids) {
            ObservedTopic observedTopic = this.topics.get(str);
            if (observedTopic != null && (!observedTopic.getSensitive() || allowSensitive)) {
                LinkedHashMap<String, ObservedTopic> linkedHashMap = this.topics;
                int i = WhenMappings.$EnumSwitchMapping$0[outcome.ordinal()];
                if (i == 1) {
                    observedTopicCopy = observedTopic.copy((383 & 1) != 0 ? observedTopic.id : null, (383 & 2) != 0 ? observedTopic.kind : null, (383 & 4) != 0 ? observedTopic.label : null, (383 & 8) != 0 ? observedTopic.firstSeenMs : 0L, (383 & 16) != 0 ? observedTopic.lastSeenMs : 0L, (383 & 32) != 0 ? observedTopic.evidence : null, (383 & 64) != 0 ? observedTopic.opened : observedTopic.getOpened() + 1, (383 & 128) != 0 ? observedTopic.dismissed : 0, (383 & 256) != 0 ? observedTopic.sensitive : false);
                } else if (i == 2) {
                    observedTopicCopy = observedTopic.copy((383 & 1) != 0 ? observedTopic.id : null, (383 & 2) != 0 ? observedTopic.kind : null, (383 & 4) != 0 ? observedTopic.label : null, (383 & 8) != 0 ? observedTopic.firstSeenMs : 0L, (383 & 16) != 0 ? observedTopic.lastSeenMs : 0L, (383 & 32) != 0 ? observedTopic.evidence : null, (383 & 64) != 0 ? observedTopic.opened : 0, (383 & 128) != 0 ? observedTopic.dismissed : observedTopic.getDismissed() + 1, (383 & 256) != 0 ? observedTopic.sensitive : false);
                } else if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedHashMap.put(str, observedTopicCopy);
                z = true;
            }
        }
        return z;
    }

    public final Set<String> maintain(final long nowMs) {
        HashSet hashSet = new HashSet();
        Collection<ObservedTopic> collectionValues = this.topics.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((ObservedTopic) obj).retention(nowMs) < 0.1d) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((ObservedTopic) it.next()).getId());
        }
        LinkedHashMap<String, ObservedTopic> linkedHashMap = this.topics;
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            linkedHashMap.remove((String) it2.next());
        }
        if (this.topics.size() > 300) {
            Collection<ObservedTopic> collectionValues2 = this.topics.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            for (ObservedTopic observedTopic : CollectionsKt.take(CollectionsKt.sortedWith(collectionValues2, new Comparator() { // from class: com.wangzan101.mika.core.proactive.TopicPool$maintain$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((ObservedTopic) t).score(nowMs)), Double.valueOf(((ObservedTopic) t2).score(nowMs)));
                }
            }), this.topics.size() - 300)) {
                hashSet.add(observedTopic.getId());
                this.topics.remove(observedTopic.getId());
            }
        }
        return hashSet;
    }

    public final boolean delete(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ObservedTopic observedTopicRemove = this.topics.remove(id);
        if (observedTopicRemove == null) {
            return false;
        }
        LinkedHashMap<String, String> linkedHashMap = this.aliases;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), id)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str : SetsKt.plus((Set<? extends String>) linkedHashMap2.keySet(), INSTANCE.fingerprint(observedTopicRemove.getLabel()))) {
            this.aliases.remove(str);
            this.blocked.remove(str);
            this.blocked.add(str);
        }
        while (this.blocked.size() > 500) {
            LinkedHashSet<String> linkedHashSet = this.blocked;
            linkedHashSet.remove(CollectionsKt.first(linkedHashSet));
        }
        return true;
    }

    public final boolean merge(final String fromId, final String intoId) {
        ObservedTopic observedTopic;
        ObservedTopic observedTopic2;
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        Intrinsics.checkNotNullParameter(intoId, "intoId");
        if (Intrinsics.areEqual(fromId, intoId) || (observedTopic = this.topics.get(fromId)) == null || (observedTopic2 = this.topics.get(intoId)) == null) {
            return false;
        }
        this.topics.remove(fromId);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : SetsKt.plus((Set) observedTopic2.getEvidence().keySet(), (Iterable) observedTopic.getEvidence().keySet())) {
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            List<Long> listEmptyList = observedTopic2.getEvidence().get(str);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<Long> list = listEmptyList;
            List<Long> listEmptyList2 = observedTopic.getEvidence().get(str);
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            linkedHashMap2.put(str, CollectionsKt.takeLast(CollectionsKt.toList(CollectionsKt.toSortedSet(CollectionsKt.plus((Collection) list, (Iterable) listEmptyList2))), 60));
        }
        Set setEntrySet = linkedHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: com.wangzan101.mika.core.proactive.TopicPool$merge$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Object value = ((Map.Entry) t2).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                Long l = (Long) CollectionsKt.lastOrNull((List) value);
                Long lValueOf = Long.valueOf(l != null ? l.longValue() : Long.MIN_VALUE);
                Object value2 = ((Map.Entry) t).getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                Long l2 = (Long) CollectionsKt.lastOrNull((List) value2);
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(l2 != null ? l2.longValue() : Long.MIN_VALUE));
            }
        }), 20);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        Set set = CollectionsKt.toSet(arrayList);
        LinkedHashMap<String, ObservedTopic> linkedHashMap3 = this.topics;
        long jMin = Math.min(observedTopic2.getFirstSeenMs(), observedTopic.getFirstSeenMs());
        long jMax = Math.max(observedTopic2.getLastSeenMs(), observedTopic.getLastSeenMs());
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (set.contains((String) entry.getKey())) {
                linkedHashMap4.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap3.put(intoId, observedTopic2.copy((383 & 1) != 0 ? observedTopic2.id : null, (383 & 2) != 0 ? observedTopic2.kind : null, (383 & 4) != 0 ? observedTopic2.label : null, (383 & 8) != 0 ? observedTopic2.firstSeenMs : jMin, (383 & 16) != 0 ? observedTopic2.lastSeenMs : jMax, (383 & 32) != 0 ? observedTopic2.evidence : linkedHashMap4, (383 & 64) != 0 ? observedTopic2.opened : observedTopic2.getOpened() + observedTopic.getOpened(), (383 & 128) != 0 ? observedTopic2.dismissed : observedTopic2.getDismissed() + observedTopic.getDismissed(), (383 & 256) != 0 ? observedTopic2.sensitive : observedTopic2.getSensitive() || observedTopic.getSensitive()));
        Collection<String> collectionValues = this.aliases.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        CollectionsKt.removeAll(collectionValues, new Function1() { // from class: com.wangzan101.mika.core.proactive.TopicPool$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TopicPool.merge$lambda$27(fromId, this, (String) obj));
            }
        });
        LinkedHashMap<String, String> linkedHashMap5 = this.aliases;
        final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.core.proactive.TopicPool$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TopicPool.merge$lambda$28(fromId, intoId, (String) obj, (String) obj2);
            }
        };
        linkedHashMap5.replaceAll(new BiFunction() { // from class: com.wangzan101.mika.core.proactive.TopicPool$$ExternalSyntheticLambda2
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return TopicPool.merge$lambda$29(function2, obj, obj2);
            }
        });
        String strFingerprint = INSTANCE.fingerprint(observedTopic.getLabel());
        this.aliases.remove(strFingerprint);
        this.aliases.put(strFingerprint, intoId);
        this.blocked.remove(strFingerprint);
        while (this.aliases.size() > 500) {
            LinkedHashMap<String, String> linkedHashMap6 = this.aliases;
            Set<String> setKeySet = linkedHashMap6.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap6.remove(CollectionsKt.first(setKeySet));
        }
        HashMap<String, String> map = this.moved;
        final Function2 function3 = new Function2() { // from class: com.wangzan101.mika.core.proactive.TopicPool$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TopicPool.merge$lambda$30(fromId, intoId, (String) obj, (String) obj2);
            }
        };
        map.replaceAll(new BiFunction() { // from class: com.wangzan101.mika.core.proactive.TopicPool$$ExternalSyntheticLambda4
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return TopicPool.merge$lambda$31(function3, obj, obj2);
            }
        });
        this.moved.put(fromId, intoId);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean merge$lambda$27(String str, TopicPool topicPool, String str2) {
        return (Intrinsics.areEqual(str2, str) || topicPool.topics.containsKey(str2)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String merge$lambda$28(String str, String str2, String str3, String str4) {
        return Intrinsics.areEqual(str4, str) ? str2 : str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String merge$lambda$29(Function2 function2, Object obj, Object obj2) {
        return (String) function2.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String merge$lambda$30(String str, String str2, String str3, String id) {
        Intrinsics.checkNotNullParameter(str3, "<unused var>");
        Intrinsics.checkNotNullParameter(id, "id");
        return Intrinsics.areEqual(id, str) ? str2 : id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String merge$lambda$31(Function2 function2, Object obj, Object obj2) {
        return (String) function2.invoke(obj, obj2);
    }

    public final boolean allowAgain() {
        if (this.blocked.isEmpty()) {
            return false;
        }
        this.blocked.clear();
        return true;
    }

    public final void clear() {
        this.topics.clear();
        this.aliases.clear();
        this.moved.clear();
    }

    public final Set<String> deleteSensitive() {
        Collection<ObservedTopic> collectionValues = this.topics.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((ObservedTopic) obj).getSensitive()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ObservedTopic) it.next()).getId());
        }
        Set<String> set = CollectionsKt.toSet(arrayList3);
        LinkedHashMap<String, ObservedTopic> linkedHashMap = this.topics;
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            linkedHashMap.remove((String) it2.next());
        }
        return set;
    }

    public final Set<String> clearApp(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        HashSet hashSet = new HashSet();
        Collection<ObservedTopic> collectionValues = this.topics.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (ObservedTopic observedTopic : CollectionsKt.toList(collectionValues)) {
            if (observedTopic.getEvidence().containsKey(packageName)) {
                Map mapMinus = MapsKt.minus(observedTopic.getEvidence(), packageName);
                if (mapMinus.isEmpty()) {
                    this.topics.remove(observedTopic.getId());
                    hashSet.add(observedTopic.getId());
                } else {
                    this.topics.put(observedTopic.getId(), observedTopic.copy((383 & 1) != 0 ? observedTopic.id : null, (383 & 2) != 0 ? observedTopic.kind : null, (383 & 4) != 0 ? observedTopic.label : null, (383 & 8) != 0 ? observedTopic.firstSeenMs : 0L, (383 & 16) != 0 ? observedTopic.lastSeenMs : 0L, (383 & 32) != 0 ? observedTopic.evidence : mapMinus, (383 & 64) != 0 ? observedTopic.opened : 0, (383 & 128) != 0 ? observedTopic.dismissed : 0, (383 & 256) != 0 ? observedTopic.sensitive : false));
                }
            }
        }
        return hashSet;
    }

    private final ObservedTopic findSame(TopicKind kind, String label) {
        Object next;
        String strNormalize = INSTANCE.normalize(label);
        Collection<ObservedTopic> collectionValues = this.topics.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            next = it.next();
            ObservedTopic observedTopic = (ObservedTopic) next;
            if (observedTopic.getKind() == kind && Intrinsics.areEqual(INSTANCE.normalize(observedTopic.getLabel()), strNormalize)) {
                return (ObservedTopic) next;
            }
        }
        next = null;
        return (ObservedTopic) next;
    }

    private final String create(TopicKind kind, String label, boolean sensitive, long nowMs) {
        String strInvoke = this.newId.invoke();
        while (true) {
            String str = strInvoke;
            if (!this.topics.containsKey(str)) {
                this.topics.put(str, new ObservedTopic(str, kind, label, nowMs, nowMs, (Map) null, 0, 0, sensitive, 224, (DefaultConstructorMarker) null));
                return str;
            }
            strInvoke = this.newId.invoke();
        }
    }

    /* JADX INFO: compiled from: TopicPool.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J*\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017JO\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000b0\u00192\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000b0\u00192\u0006\u0010\u001b\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0000¢\u0006\u0002\b\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TopicPool$Companion;", "", "<init>", "()V", "randomId", "", "SPACES", "Lkotlin/text/Regex;", "fingerprint", "label", "mergeCandidates", "", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "of", McpCategory.ALL, "nowMs", "", "pairsOf", "", "normalize", "dayOf", "ms", "zone", "Ljava/time/ZoneId;", "addDays", "", "evidence", "packageName", "days", "addDays$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String randomId() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "k" + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 12);
        }

        public final String fingerprint(String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return NoticeDedup.INSTANCE.idOf("topic:" + normalize(label));
        }

        public final List<ObservedTopic> mergeCandidates(ObservedTopic of, List<ObservedTopic> all, final long nowMs) {
            Intrinsics.checkNotNullParameter(of, "of");
            Intrinsics.checkNotNullParameter(all, "all");
            final Set<String> setPairsOf = pairsOf(of.getLabel());
            ArrayList arrayList = new ArrayList();
            for (Object obj : all) {
                if (!Intrinsics.areEqual(((ObservedTopic) obj).getId(), of.getId())) {
                    arrayList.add(obj);
                }
            }
            final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.proactive.TopicPool$Companion$mergeCandidates$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int i;
                    Set setPairsOf2 = TopicPool.INSTANCE.pairsOf(((ObservedTopic) t2).getLabel());
                    int i2 = 0;
                    if ((setPairsOf2 instanceof Collection) && setPairsOf2.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator<T> it = setPairsOf2.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (setPairsOf.contains((String) it.next()) && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    Set setPairsOf3 = TopicPool.INSTANCE.pairsOf(((ObservedTopic) t).getLabel());
                    if (!(setPairsOf3 instanceof Collection) || !setPairsOf3.isEmpty()) {
                        Iterator<T> it2 = setPairsOf3.iterator();
                        while (it2.hasNext()) {
                            if (setPairsOf.contains((String) it2.next()) && (i2 = i2 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
                }
            };
            return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.TopicPool$Companion$mergeCandidates$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Double.valueOf(((ObservedTopic) t2).score(nowMs)), Double.valueOf(((ObservedTopic) t).score(nowMs)));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set<String> pairsOf(String label) {
            return CollectionsKt.toSet(StringsKt.windowed$default(normalize(label), 2, 0, false, 6, null));
        }

        public final String normalize(String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            Regex regex = TopicPool.SPACES;
            String strNormalize = Normalizer.normalize(label, Normalizer.Form.NFKC);
            Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strNormalize.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return regex.replace(lowerCase, "");
        }

        public final long dayOf(long ms, ZoneId zone) {
            Intrinsics.checkNotNullParameter(zone, "zone");
            return Instant.ofEpochMilli(ms).atZone(zone).toLocalDate().toEpochDay();
        }

        public final Map<String, List<Long>> addDays$core(Map<String, ? extends List<Long>> evidence, String packageName, List<Long> days) {
            Object obj;
            Intrinsics.checkNotNullParameter(evidence, "evidence");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(days, "days");
            List<Long> listEmptyList = evidence.get(packageName);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List listTakeLast = CollectionsKt.takeLast(CollectionsKt.toList(CollectionsKt.toSortedSet(CollectionsKt.plus((Collection) listEmptyList, (Iterable) days))), 60);
            LinkedHashMap linkedHashMap = new LinkedHashMap(evidence);
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            linkedHashMap2.put(packageName, listTakeLast);
            while (linkedHashMap.size() > 20) {
                Set setEntrySet = linkedHashMap.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : setEntrySet) {
                    if (!Intrinsics.areEqual(((Map.Entry) obj2).getKey(), packageName)) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        Object value = ((Map.Entry) next).getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        Long l = (Long) CollectionsKt.lastOrNull((List) value);
                        long jLongValue = l != null ? l.longValue() : Long.MIN_VALUE;
                        do {
                            Object next2 = it.next();
                            Object value2 = ((Map.Entry) next2).getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                            Long l2 = (Long) CollectionsKt.lastOrNull((List) value2);
                            long jLongValue2 = l2 != null ? l2.longValue() : Long.MIN_VALUE;
                            if (jLongValue > jLongValue2) {
                                next = next2;
                                jLongValue = jLongValue2;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry == null) {
                    break;
                }
                linkedHashMap.remove(entry.getKey());
            }
            return linkedHashMap2;
        }
    }
}
