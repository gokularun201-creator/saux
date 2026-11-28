package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepSeekPricing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u0006\u0010\u0016\u001a\u00020\bJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR&\u0010\u0004\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekRunCost;", "", "<init>", "()V", "calls", "", "Lkotlin/Pair;", "", "", "Lcom/wangzan101/mika/core/model/usage/DeepSeekRunCost$Tokens;", "deepSeekUsed", "partial", "add", "", ProviderStore.USE_MODEL, "time", "Ljava/time/Instant;", "usage", "Lcom/wangzan101/mika/core/model/Usage;", "httpAttempts", "", "add$core", "hasUsage", "estimate", "Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;", "table", "Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceTable;", "Tokens", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepSeekRunCost {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ZoneId china = ZoneId.of("Asia/Shanghai");
    private static final List<Pair<LocalTime, LocalTime>> peakWindows = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(LocalTime.of(9, 0), LocalTime.of(12, 0)), TuplesKt.to(LocalTime.of(14, 0), LocalTime.of(18, 0))});
    private final Map<Pair<String, Boolean>, Tokens> calls = new LinkedHashMap();
    private boolean deepSeekUsed;
    private boolean partial;

    /* JADX INFO: compiled from: DeepSeekPricing.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekRunCost$Tokens;", "", "hit", "", "miss", "output", "<init>", "(JJJ)V", "getHit", "()J", "setHit", "(J)V", "getMiss", "setMiss", "getOutput", "setOutput", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Tokens {
        private long hit;
        private long miss;
        private long output;

        public Tokens() {
            this(0L, 0L, 0L, 7, null);
        }

        public static /* synthetic */ Tokens copy$default(Tokens tokens, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = tokens.hit;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = tokens.miss;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = tokens.output;
            }
            return tokens.copy(j4, j5, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getHit() {
            return this.hit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getMiss() {
            return this.miss;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getOutput() {
            return this.output;
        }

        public final Tokens copy(long hit, long miss, long output) {
            return new Tokens(hit, miss, output);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tokens)) {
                return false;
            }
            Tokens tokens = (Tokens) other;
            return this.hit == tokens.hit && this.miss == tokens.miss && this.output == tokens.output;
        }

        public int hashCode() {
            return (((Long.hashCode(this.hit) * 31) + Long.hashCode(this.miss)) * 31) + Long.hashCode(this.output);
        }

        public String toString() {
            return "Tokens(hit=" + this.hit + ", miss=" + this.miss + ", output=" + this.output + ")";
        }

        public Tokens(long j, long j2, long j3) {
            this.hit = j;
            this.miss = j2;
            this.output = j3;
        }

        public /* synthetic */ Tokens(long j, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3);
        }

        public final long getHit() {
            return this.hit;
        }

        public final long getMiss() {
            return this.miss;
        }

        public final long getOutput() {
            return this.output;
        }

        public final void setHit(long j) {
            this.hit = j;
        }

        public final void setMiss(long j) {
            this.miss = j;
        }

        public final void setOutput(long j) {
            this.output = j;
        }
    }

    public final synchronized void add$core(String model, Instant time, Usage usage, int httpAttempts) {
        Intrinsics.checkNotNullParameter(time, "time");
        if (httpAttempts <= 0) {
            return;
        }
        if (model == null) {
            this.partial = true;
            return;
        }
        this.deepSeekUsed = true;
        if (httpAttempts > 1) {
            this.partial = true;
        }
        if (usage != null && usage.getOutputTokens() >= 0) {
            int inputTokens = usage.getInputTokens();
            int cachedInputTokens = usage.getCachedInputTokens();
            if (cachedInputTokens >= 0 && cachedInputTokens <= inputTokens) {
                Map<Pair<String, Boolean>, Tokens> map = this.calls;
                Pair<String, Boolean> pair = TuplesKt.to(model, Boolean.valueOf(INSTANCE.potentiallyPeak(time)));
                Tokens tokens = map.get(pair);
                if (tokens == null) {
                    tokens = new Tokens(0L, 0L, 0L, 7, null);
                    map.put(pair, tokens);
                }
                Tokens tokens2 = tokens;
                tokens2.setHit(tokens2.getHit() + ((long) usage.getCachedInputTokens()));
                tokens2.setMiss(tokens2.getMiss() + ((long) (usage.getInputTokens() - usage.getCachedInputTokens())));
                tokens2.setOutput(tokens2.getOutput() + ((long) usage.getOutputTokens()));
                return;
            }
        }
        this.partial = true;
    }

    public final synchronized boolean hasUsage() {
        return !this.calls.isEmpty();
    }

    public final synchronized DeepSeekCost estimate(DeepSeekPriceTable table) {
        BigDecimal bigDecimalStripTrailingZeros;
        BigDecimal bigDecimalStripTrailingZeros2;
        String plainString = null;
        if (!this.deepSeekUsed) {
            return null;
        }
        boolean z = this.partial;
        BigDecimal bigDecimalAdd = null;
        BigDecimal bigDecimalAdd2 = null;
        for (Map.Entry<Pair<String, Boolean>, Tokens> entry : this.calls.entrySet()) {
            Pair<String, Boolean> key = entry.getKey();
            Tokens value = entry.getValue();
            Pair<DeepSeekRates, DeepSeekRates> pairRates$core = table != null ? table.rates$core(key.getFirst()) : null;
            if (pairRates$core == null) {
                z = true;
            } else {
                BigDecimal bigDecimalCost = pairRates$core.getFirst().cost(value.getHit(), value.getMiss(), value.getOutput());
                BigDecimal bigDecimalCost2 = key.getSecond().booleanValue() ? pairRates$core.getSecond().cost(value.getHit(), value.getMiss(), value.getOutput()) : bigDecimalCost;
                if (bigDecimalAdd == null) {
                    bigDecimalAdd = BigDecimal.ZERO;
                }
                Intrinsics.checkNotNull(bigDecimalAdd);
                bigDecimalAdd = bigDecimalAdd.add((BigDecimal) ComparisonsKt.minOf(bigDecimalCost, bigDecimalCost2));
                Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
                if (bigDecimalAdd2 == null) {
                    bigDecimalAdd2 = BigDecimal.ZERO;
                }
                Intrinsics.checkNotNull(bigDecimalAdd2);
                bigDecimalAdd2 = bigDecimalAdd2.add((BigDecimal) ComparisonsKt.maxOf(bigDecimalCost, bigDecimalCost2));
                Intrinsics.checkNotNullExpressionValue(bigDecimalAdd2, "add(...)");
            }
        }
        String plainString2 = (bigDecimalAdd == null || (bigDecimalStripTrailingZeros2 = bigDecimalAdd.stripTrailingZeros()) == null) ? null : bigDecimalStripTrailingZeros2.toPlainString();
        if (bigDecimalAdd2 != null && (bigDecimalStripTrailingZeros = bigDecimalAdd2.stripTrailingZeros()) != null) {
            plainString = bigDecimalStripTrailingZeros.toPlainString();
        }
        return new DeepSeekCost(plainString2, plainString, z);
    }

    /* JADX INFO: compiled from: DeepSeekPricing.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u0007\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\n0\n\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\n0\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekRunCost$Companion;", "", "<init>", "()V", "china", "Ljava/time/ZoneId;", "kotlin.jvm.PlatformType", "peakWindows", "", "Lkotlin/Pair;", "Ljava/time/LocalTime;", "potentiallyPeak", "", "time", "Ljava/time/Instant;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean potentiallyPeak(Instant time) {
            ZonedDateTime zonedDateTimeAtZone = time.atZone(DeepSeekRunCost.china);
            if (zonedDateTimeAtZone.getDayOfWeek().getValue() <= 5) {
                List<Pair> list = DeepSeekRunCost.peakWindows;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (Pair pair : list) {
                        LocalTime localTime = (LocalTime) pair.component1();
                        LocalTime localTime2 = (LocalTime) pair.component2();
                        if (zonedDateTimeAtZone.toLocalTime().compareTo(localTime) >= 0 && zonedDateTimeAtZone.toLocalTime().compareTo(localTime2) < 0) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }
}
