package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.core.agent.StopSummary;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PlacePace;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PagePacing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 22\u00020\u0001:\u0003012B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0011J\u0015\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020 ¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020 J\u000e\u0010%\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u0011J\u0006\u0010'\u001a\u00020&J\u0018\u0010(\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u001cJ\u000e\u0010)\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u0011J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0010\u0010.\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002J\u0012\u0010/\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0015j\b\u0012\u0004\u0012\u00020\u0011`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PagePacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", "careful", "<init>", "(Lkotlin/random/Random;Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;)V", "getLimits", "()Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", "getCareful", "loads", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/core/cap/web/PagePacing$Load;", "pages", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "outward", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "paced", "", "getPaced", "()Z", "noteLoad", "", KnowledgeIndex.SITE, "nowMs", "pace", "Lcom/wangzan101/mika/core/screen/uistate/PlacePace;", "pagesOn", "capFor", "(Lcom/wangzan101/mika/core/screen/uistate/PlacePace;)Ljava/lang/Integer;", "capReached", "outwardDone", "", "userAnswered", "waitBefore", "served", "limitsFor", "dwellFor", "n", "l", "prune", "key", "Limits", "Load", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PagePacing {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PagePacing Off = new PagePacing(null, null, null, 6, null);
    private final Limits careful;
    private final Limits limits;
    private final ArrayDeque<Load> loads;
    private final HashSet<String> outward;
    private final HashMap<String, Integer> pages;
    private final Random random;

    public PagePacing(Random random, Limits limits, Limits careful) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        Intrinsics.checkNotNullParameter(careful, "careful");
        this.random = random;
        this.limits = limits;
        this.careful = careful;
        this.loads = new ArrayDeque<>();
        this.pages = new HashMap<>();
        this.outward = new HashSet<>();
    }

    public /* synthetic */ PagePacing(Random random, Limits limits, Limits limits2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            limits = new Limits(null, null, 0L, 0L, null, 31, null);
        }
        this(random, limits, (i & 4) != 0 ? Limits.INSTANCE.getCAREFUL() : limits2);
    }

    public final Limits getCareful() {
        return this.careful;
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: PagePacing.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JN\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", "", "firstDwellMs", "Lkotlin/ranges/LongRange;", "perPageMs", "Lkotlin/Pair;", "", "maxDwellMs", "windowMs", "pageCap", "", "<init>", "(Lkotlin/ranges/LongRange;Lkotlin/Pair;JJLjava/lang/Integer;)V", "getFirstDwellMs", "()Lkotlin/ranges/LongRange;", "getPerPageMs", "()Lkotlin/Pair;", "getMaxDwellMs", "()J", "getWindowMs", "getPageCap", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lkotlin/ranges/LongRange;Lkotlin/Pair;JJLjava/lang/Integer;)Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", "equals", "", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final LongRange firstDwellMs;
        private final long maxDwellMs;
        private final Integer pageCap;
        private final Pair<Long, Long> perPageMs;
        private final long windowMs;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Limits CAREFUL = new Limits(new LongRange(10000, 16000), TuplesKt.to(600L, 1000L), 30000, 0, null, 24, null);

        public Limits() {
            this(null, null, 0L, 0L, null, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Limits copy$default(Limits limits, LongRange longRange, Pair pair, long j, long j2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                longRange = limits.firstDwellMs;
            }
            if ((i & 2) != 0) {
                pair = limits.perPageMs;
            }
            Pair pair2 = pair;
            if ((i & 4) != 0) {
                j = limits.maxDwellMs;
            }
            long j3 = j;
            if ((i & 8) != 0) {
                j2 = limits.windowMs;
            }
            long j4 = j2;
            if ((i & 16) != 0) {
                num = limits.pageCap;
            }
            return limits.copy(longRange, pair2, j3, j4, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LongRange getFirstDwellMs() {
            return this.firstDwellMs;
        }

        public final Pair<Long, Long> component2() {
            return this.perPageMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getMaxDwellMs() {
            return this.maxDwellMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getWindowMs() {
            return this.windowMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getPageCap() {
            return this.pageCap;
        }

        public final Limits copy(LongRange firstDwellMs, Pair<Long, Long> perPageMs, long maxDwellMs, long windowMs, Integer pageCap) {
            Intrinsics.checkNotNullParameter(firstDwellMs, "firstDwellMs");
            Intrinsics.checkNotNullParameter(perPageMs, "perPageMs");
            return new Limits(firstDwellMs, perPageMs, maxDwellMs, windowMs, pageCap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.firstDwellMs, limits.firstDwellMs) && Intrinsics.areEqual(this.perPageMs, limits.perPageMs) && this.maxDwellMs == limits.maxDwellMs && this.windowMs == limits.windowMs && Intrinsics.areEqual(this.pageCap, limits.pageCap);
        }

        public int hashCode() {
            int iHashCode = ((((((this.firstDwellMs.hashCode() * 31) + this.perPageMs.hashCode()) * 31) + Long.hashCode(this.maxDwellMs)) * 31) + Long.hashCode(this.windowMs)) * 31;
            Integer num = this.pageCap;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Limits(firstDwellMs=" + this.firstDwellMs + ", perPageMs=" + this.perPageMs + ", maxDwellMs=" + this.maxDwellMs + ", windowMs=" + this.windowMs + ", pageCap=" + this.pageCap + ")";
        }

        public Limits(LongRange firstDwellMs, Pair<Long, Long> perPageMs, long j, long j2, Integer num) {
            Intrinsics.checkNotNullParameter(firstDwellMs, "firstDwellMs");
            Intrinsics.checkNotNullParameter(perPageMs, "perPageMs");
            this.firstDwellMs = firstDwellMs;
            this.perPageMs = perPageMs;
            this.maxDwellMs = j;
            this.windowMs = j2;
            this.pageCap = num;
        }

        public /* synthetic */ Limits(LongRange longRange, Pair pair, long j, long j2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LongRange(4000L, 7000L) : longRange, (i & 2) != 0 ? TuplesKt.to(600L, 1000L) : pair, (i & 4) != 0 ? StopSummary.DEFAULT_TIMEOUT_MS : j, (i & 8) != 0 ? 600000L : j2, (i & 16) != 0 ? null : num);
        }

        public final LongRange getFirstDwellMs() {
            return this.firstDwellMs;
        }

        public final Pair<Long, Long> getPerPageMs() {
            return this.perPageMs;
        }

        public final long getMaxDwellMs() {
            return this.maxDwellMs;
        }

        public final long getWindowMs() {
            return this.windowMs;
        }

        public final Integer getPageCap() {
            return this.pageCap;
        }

        /* JADX INFO: compiled from: PagePacing.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits$Companion;", "", "<init>", "()V", "CAREFUL", "Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", "getCAREFUL", "()Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Limits getCAREFUL() {
                return Limits.CAREFUL;
            }
        }
    }

    /* JADX INFO: compiled from: PagePacing.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PagePacing$Load;", "", KnowledgeIndex.SITE, "", "atMs", "", "dwellMs", "limits", "Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", "<init>", "(Ljava/lang/String;JJLcom/wangzan101/mika/core/cap/web/PagePacing$Limits;)V", "getSite", "()Ljava/lang/String;", "getAtMs", "()J", "getDwellMs", "setDwellMs", "(J)V", "getLimits", "()Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Load {
        private final long atMs;
        private long dwellMs;
        private final Limits limits;
        private final String site;

        public Load(String site, long j, long j2, Limits limits) {
            Intrinsics.checkNotNullParameter(site, "site");
            Intrinsics.checkNotNullParameter(limits, "limits");
            this.site = site;
            this.atMs = j;
            this.dwellMs = j2;
            this.limits = limits;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final long getDwellMs() {
            return this.dwellMs;
        }

        public final Limits getLimits() {
            return this.limits;
        }

        public final String getSite() {
            return this.site;
        }

        public final void setDwellMs(long j) {
            this.dwellMs = j;
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public static /* synthetic */ long noteLoad$default(PagePacing pagePacing, String str, long j, PlacePace placePace, int i, Object obj) {
        if ((i & 4) != 0) {
            placePace = PlacePace.NORMAL;
        }
        return pagePacing.noteLoad(str, j, placePace);
    }

    public final synchronized long noteLoad(String site, long nowMs, PlacePace pace) {
        int i;
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(pace, "pace");
        long jDwellFor = 0;
        if (this.random == null) {
            return 0L;
        }
        String strKey = key(site);
        if (strKey == null) {
            return 0L;
        }
        prune(nowMs);
        Limits limitsLimitsFor = limitsFor(pace);
        ArrayDeque<Load> arrayDeque = this.loads;
        if ((arrayDeque instanceof Collection) && arrayDeque.isEmpty()) {
            i = 0;
        } else {
            Iterator<Load> it = arrayDeque.iterator();
            i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getSite(), strKey) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i != 0) {
            jDwellFor = dwellFor(i + 1, limitsLimitsFor);
        }
        this.loads.addLast(new Load(strKey, nowMs, jDwellFor, limitsLimitsFor));
        HashMap<String, Integer> map = this.pages;
        HashMap<String, Integer> map2 = map;
        Integer num = map.get(strKey);
        map2.put(strKey, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        return jDwellFor;
    }

    public final synchronized int pagesOn(String site) {
        String strKey;
        Integer num;
        Intrinsics.checkNotNullParameter(site, "site");
        strKey = key(site);
        return (strKey == null || (num = this.pages.get(strKey)) == null) ? 0 : num.intValue();
    }

    public final Integer capFor(PlacePace pace) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        return limitsFor(pace).getPageCap();
    }

    public static /* synthetic */ boolean capReached$default(PagePacing pagePacing, String str, PlacePace placePace, int i, Object obj) {
        if ((i & 2) != 0) {
            placePace = PlacePace.NORMAL;
        }
        return pagePacing.capReached(str, placePace);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    public final synchronized boolean capReached(String site, PlacePace pace) {
        boolean z;
        Integer numCapFor;
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(pace, "pace");
        if (this.random != null) {
            String strKey = key(site);
            if ((strKey == null || !this.outward.contains(strKey)) && (numCapFor = capFor(pace)) != null) {
                z = pagesOn(site) >= numCapFor.intValue();
            }
        }
        return z;
    }

    public final synchronized void outwardDone(String site) {
        Intrinsics.checkNotNullParameter(site, "site");
        String strKey = key(site);
        if (strKey != null) {
            this.outward.add(strKey);
        }
    }

    public final synchronized void userAnswered() {
        this.pages.clear();
    }

    public final synchronized long waitBefore(String site, long nowMs) {
        String strKey;
        if (this.random == null) {
            return 0L;
        }
        if (site != null && (strKey = key(site)) != null) {
            Load loadLastOrNull = this.loads.lastOrNull();
            if (loadLastOrNull == null) {
                return 0L;
            }
            if (Intrinsics.areEqual(loadLastOrNull.getSite(), strKey)) {
                return RangesKt.coerceIn(loadLastOrNull.getDwellMs() - (nowMs - loadLastOrNull.getAtMs()), 0L, loadLastOrNull.getLimits().getMaxDwellMs());
            }
            return 0L;
        }
        return 0L;
    }

    public final synchronized void served(String site) {
        Intrinsics.checkNotNullParameter(site, "site");
        String strKey = key(site);
        if (strKey == null) {
            return;
        }
        Load loadLastOrNull = this.loads.lastOrNull();
        if (loadLastOrNull != null) {
            if (!Intrinsics.areEqual(loadLastOrNull.getSite(), strKey)) {
                loadLastOrNull = null;
            }
            if (loadLastOrNull != null) {
                loadLastOrNull.setDwellMs(0L);
            }
        }
    }

    private final Limits limitsFor(PlacePace pace) {
        return pace == PlacePace.CAREFUL ? this.careful : this.limits;
    }

    private final long dwellFor(int n, Limits l) {
        Random random = this.random;
        if (random == null) {
            return 0L;
        }
        long j = n - 2;
        long jCoerceAtMost = RangesKt.coerceAtMost(l.getFirstDwellMs().getFirst() + (l.getPerPageMs().getFirst().longValue() * j), l.getMaxDwellMs());
        long jCoerceAtMost2 = RangesKt.coerceAtMost(l.getFirstDwellMs().getLast() + (j * l.getPerPageMs().getSecond().longValue()), l.getMaxDwellMs());
        return jCoerceAtMost >= jCoerceAtMost2 ? jCoerceAtMost2 : random.nextLong(jCoerceAtMost, jCoerceAtMost2 + 1);
    }

    private final void prune(long nowMs) {
        while (!this.loads.isEmpty() && nowMs - this.loads.first().getAtMs() > this.limits.getWindowMs()) {
            this.loads.removeFirst();
        }
    }

    private final String key(String site) {
        UrlHost urlHost = UrlHost.INSTANCE;
        if (!StringsKt.contains$default((CharSequence) site, (CharSequence) "://", false, 2, (Object) null)) {
            site = "https://" + site;
        }
        String strOf = urlHost.of(site);
        if (strOf == null) {
            return null;
        }
        String strRegistrable = UrlHost.INSTANCE.registrable(strOf);
        return strRegistrable == null ? strOf : strRegistrable;
    }

    /* JADX INFO: compiled from: PagePacing.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PagePacing$Companion;", "", "<init>", "()V", "Off", "Lcom/wangzan101/mika/core/cap/web/PagePacing;", "getOff", "()Lcom/wangzan101/mika/core/cap/web/PagePacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/wangzan101/mika/core/cap/web/PagePacing$Limits;", "careful", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PagePacing getOff() {
            return PagePacing.Off;
        }

        public static /* synthetic */ PagePacing human$default(Companion companion, Random random, Limits limits, Limits limits2, int i, Object obj) {
            if ((i & 1) != 0) {
                random = Random.INSTANCE;
            }
            if ((i & 2) != 0) {
                limits = new Limits(null, null, 0L, 0L, null, 31, null);
            }
            if ((i & 4) != 0) {
                limits2 = Limits.INSTANCE.getCAREFUL();
            }
            return companion.human(random, limits, limits2);
        }

        public final PagePacing human(Random random, Limits limits, Limits careful) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            Intrinsics.checkNotNullParameter(careful, "careful");
            return new PagePacing(random, limits, careful);
        }
    }
}
