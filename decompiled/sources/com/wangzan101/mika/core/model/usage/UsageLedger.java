package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.io.File;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: UsageLedger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 B2\u00020\u0001:\u0002ABBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\"\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\tH\u0016J\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0017J\u0006\u00102\u001a\u00020\u0006J\u0006\u00103\u001a\u00020\u0006J\u001c\u00104\u001a\u00020\u00062\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001906H\u0002J0\u00108\u001a\u00020\u00062\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0019062\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000606H\u0002J\u0006\u0010:\u001a\u00020(J\b\u0010;\u001a\u00020\u0006H\u0002J\b\u0010<\u001a\u00020(H\u0002J\b\u0010=\u001a\u00020\u0017H\u0002J\b\u0010>\u001a\u00020(H\u0002J\u0010\u0010?\u001a\u00020(2\u0006\u0010@\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0012j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006C"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/UsageLedger;", "Lcom/wangzan101/mika/core/model/usage/UsageSink;", "file", "Ljava/io/File;", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "flushDelayMs", "keepDays", "", "zone", "Ljava/time/ZoneId;", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;JILkotlin/jvm/functions/Function0;)V", "lock", "", "writeLock", "cells", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/core/model/usage/UsageLedger$Cell;", "Lcom/wangzan101/mika/core/model/usage/UsageCounts;", "Lkotlin/collections/HashMap;", "names", "", "dirty", "", "flushQueued", "writer", "Ljava/util/concurrent/ScheduledExecutorService;", "getWriter", "()Ljava/util/concurrent/ScheduledExecutorService;", "writer$delegate", "Lkotlin/Lazy;", "_version", "Lkotlinx/coroutines/flow/MutableStateFlow;", "version", "Lkotlinx/coroutines/flow/StateFlow;", "getVersion", "()Lkotlinx/coroutines/flow/StateFlow;", "record", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/model/usage/UsageSource;", "usage", "Lcom/wangzan101/mika/core/model/Usage;", "httpAttempts", "snapshot", "Lcom/wangzan101/mika/core/model/usage/UsageSnapshot;", "providerTokensToday", "providerId", "proactiveTokensToday", "proactiveCallsToday", "tokensToday", "key", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/usage/UsageKey;", "today", "amount", "flush", "cutoffHour", "prune", "serialize", "load", "writeAtomically", "text", "Cell", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageLedger implements UsageSink {
    private static final int FORMAT = 1;
    public static final long HOUR_MS = 3600000;
    public static final int KEEP_DAYS = 400;
    private final MutableStateFlow<Long> _version;
    private final HashMap<Cell, UsageCounts> cells;
    private boolean dirty;
    private final File file;
    private final long flushDelayMs;
    private boolean flushQueued;
    private final int keepDays;
    private final Object lock;
    private final HashMap<String, String> names;
    private final Function0<Long> now;
    private final StateFlow<Long> version;
    private final Object writeLock;

    /* JADX INFO: renamed from: writer$delegate, reason: from kotlin metadata */
    private final Lazy writer;
    private final Function0<ZoneId> zone;

    /* JADX WARN: Multi-variable type inference failed */
    public UsageLedger(File file, Function0<Long> now, long j, int i, Function0<? extends ZoneId> zone) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.file = file;
        this.now = now;
        this.flushDelayMs = j;
        this.keepDays = i;
        this.zone = zone;
        this.lock = new Object();
        this.writeLock = new Object();
        this.cells = new HashMap<>();
        this.names = new HashMap<>();
        this.writer = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UsageLedger.writer_delegate$lambda$2();
            }
        });
        MutableStateFlow<Long> MutableStateFlow = StateFlowKt.MutableStateFlow(0L);
        this._version = MutableStateFlow;
        this.version = FlowKt.asStateFlow(MutableStateFlow);
        load();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.UsageLedger$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageLedger.kt */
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

    public /* synthetic */ UsageLedger(File file, AnonymousClass1 anonymousClass1, long j, int i, AnonymousClass2 anonymousClass2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i2 & 4) != 0 ? 2000L : j, (i2 & 8) != 0 ? 400 : i, (i2 & 16) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.UsageLedger$2, reason: invalid class name */
    /* JADX INFO: compiled from: UsageLedger.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UsageLedger.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/UsageLedger$Cell;", "", "hour", "", "key", "Lcom/wangzan101/mika/core/model/usage/UsageKey;", "offsetMs", "<init>", "(JLcom/wangzan101/mika/core/model/usage/UsageKey;J)V", "getHour", "()J", "getKey", "()Lcom/wangzan101/mika/core/model/usage/UsageKey;", "getOffsetMs", "startMs", "getStartMs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Cell {
        private final long hour;
        private final UsageKey key;
        private final long offsetMs;

        public static /* synthetic */ Cell copy$default(Cell cell, long j, UsageKey usageKey, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = cell.hour;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                usageKey = cell.key;
            }
            UsageKey usageKey2 = usageKey;
            if ((i & 4) != 0) {
                j2 = cell.offsetMs;
            }
            return cell.copy(j3, usageKey2, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getHour() {
            return this.hour;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UsageKey getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getOffsetMs() {
            return this.offsetMs;
        }

        public final Cell copy(long hour, UsageKey key, long offsetMs) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new Cell(hour, key, offsetMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cell)) {
                return false;
            }
            Cell cell = (Cell) other;
            return this.hour == cell.hour && Intrinsics.areEqual(this.key, cell.key) && this.offsetMs == cell.offsetMs;
        }

        public int hashCode() {
            return (((Long.hashCode(this.hour) * 31) + this.key.hashCode()) * 31) + Long.hashCode(this.offsetMs);
        }

        public String toString() {
            return "Cell(hour=" + this.hour + ", key=" + this.key + ", offsetMs=" + this.offsetMs + ")";
        }

        public Cell(long j, UsageKey key, long j2) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.hour = j;
            this.key = key;
            this.offsetMs = j2;
        }

        public /* synthetic */ Cell(long j, UsageKey usageKey, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, usageKey, (i & 4) != 0 ? 0L : j2);
        }

        public final long getHour() {
            return this.hour;
        }

        public final UsageKey getKey() {
            return this.key;
        }

        public final long getOffsetMs() {
            return this.offsetMs;
        }

        public final long getStartMs() {
            return (this.hour * 3600000) + this.offsetMs;
        }
    }

    private final ScheduledExecutorService getWriter() {
        Object value = this.writer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ScheduledExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledExecutorService writer_delegate$lambda$2() {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return UsageLedger.writer_delegate$lambda$2$lambda$1(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread writer_delegate$lambda$2$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "usage-ledger");
        thread.setDaemon(true);
        return thread;
    }

    public final StateFlow<Long> getVersion() {
        return this.version;
    }

    @Override // com.wangzan101.mika.core.model.usage.UsageSink
    public void record(UsageSource source, Usage usage) {
        Intrinsics.checkNotNullParameter(source, "source");
        record(source, usage, 1);
    }

    @Override // com.wangzan101.mika.core.model.usage.UsageSink
    public void record(UsageSource source, Usage usage, int httpAttempts) {
        boolean z;
        Long value;
        Intrinsics.checkNotNullParameter(source, "source");
        if (httpAttempts > 0 || usage != null) {
            long jLongValue = this.now.invoke().longValue();
            long jFloorDiv = Math.floorDiv(jLongValue, 3600000L);
            ZoneId zoneIdInvoke = this.zone.invoke();
            Cell cell = new Cell(jFloorDiv, new UsageKey(source.getProviderId(), source.getModel(), source.getPurpose()), RangesKt.coerceAtLeast(Instant.ofEpochMilli(jLongValue).atZone(zoneIdInvoke).toLocalDate().atStartOfDay(zoneIdInvoke).toInstant().toEpochMilli() - (3600000 * jFloorDiv), 0L));
            UsageCounts usageCountsOf = UsageCounts.INSTANCE.of(usage, httpAttempts);
            synchronized (this.lock) {
                HashMap<Cell, UsageCounts> map = this.cells;
                HashMap<Cell, UsageCounts> map2 = map;
                UsageCounts usageCounts = map.get(cell);
                if (usageCounts == null) {
                    usageCounts = new UsageCounts(0L, 0L, 0L, 0L, 0L, 31, null);
                }
                map2.put(cell, usageCounts.plus(usageCountsOf));
                if (source.getProviderName().length() > 0) {
                    this.names.put(source.getProviderId(), source.getProviderName());
                }
                this.dirty = true;
                z = this.flushQueued;
                this.flushQueued = true;
            }
            MutableStateFlow<Long> mutableStateFlow = this._version;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, Long.valueOf(value.longValue() + 1)));
            if (z) {
                return;
            }
            getWriter().schedule(new Runnable() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    UsageLedger.record$lambda$7(this.f$0);
                }
            }, this.flushDelayMs, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void record$lambda$7(UsageLedger usageLedger) {
        try {
            Result.Companion companion = Result.INSTANCE;
            usageLedger.flush();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final UsageSnapshot snapshot() {
        UsageSnapshot usageSnapshot;
        synchronized (this.lock) {
            Set<Map.Entry<Cell, UsageCounts>> setEntrySet = this.cells.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            final Set<Map.Entry<Cell, UsageCounts>> set = setEntrySet;
            Grouping<Map.Entry<Cell, UsageCounts>, Cell> grouping = new Grouping<Map.Entry<Cell, UsageCounts>, Cell>() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$snapshot$lambda$11$$inlined$groupingBy$1
                @Override // kotlin.collections.Grouping
                public Iterator<Map.Entry<UsageLedger.Cell, UsageCounts>> sourceIterator() {
                    return set.iterator();
                }

                @Override // kotlin.collections.Grouping
                public UsageLedger.Cell keyOf(Map.Entry<UsageLedger.Cell, UsageCounts> element) {
                    return UsageLedger.Cell.copy$default(element.getKey(), 0L, null, 0L, 3, null);
                }
            };
            UsageCounts usageCounts = new UsageCounts(0L, 0L, 0L, 0L, 0L, 31, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<Cell, UsageCounts>> itSourceIterator = grouping.sourceIterator();
            while (itSourceIterator.hasNext()) {
                Map.Entry<Cell, UsageCounts> next = itSourceIterator.next();
                Cell cellKeyOf = grouping.keyOf(next);
                Object obj = linkedHashMap.get(cellKeyOf);
                if (obj == null && !linkedHashMap.containsKey(cellKeyOf)) {
                    obj = usageCounts;
                }
                UsageCounts value = next.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                linkedHashMap.put(cellKeyOf, ((UsageCounts) obj).plus(value));
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Cell cell = (Cell) entry.getKey();
                arrayList.add(new UsageRow(cell.getHour(), cell.getKey(), (UsageCounts) entry.getValue()));
            }
            usageSnapshot = new UsageSnapshot(arrayList, new HashMap(this.names));
        }
        return usageSnapshot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean providerTokensToday$lambda$12(String str, UsageKey it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getProviderId(), str) && it.getPurpose() != UsagePurpose.Proactive;
    }

    public final long providerTokensToday(final String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        return tokensToday(new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UsageLedger.providerTokensToday$lambda$12(providerId, (UsageKey) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean proactiveTokensToday$lambda$13(UsageKey it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPurpose() == UsagePurpose.Proactive;
    }

    public final long proactiveTokensToday() {
        return tokensToday(new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UsageLedger.proactiveTokensToday$lambda$13((UsageKey) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean proactiveCallsToday$lambda$14(UsageKey it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPurpose() == UsagePurpose.Proactive;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long proactiveCallsToday$lambda$15(UsageCounts it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCalls();
    }

    public final long proactiveCallsToday() {
        return today(new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UsageLedger.proactiveCallsToday$lambda$14((UsageKey) obj));
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(UsageLedger.proactiveCallsToday$lambda$15((UsageCounts) obj));
            }
        });
    }

    private final long tokensToday(Function1<? super UsageKey, Boolean> key) {
        return today(key, new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(UsageLedger.tokensToday$lambda$16((UsageCounts) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long tokensToday$lambda$16(UsageCounts it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInput() + it.getOutput();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a1  */
    private final long today(Function1<? super UsageKey, Boolean> key, Function1<? super UsageCounts, Long> amount) {
        long j;
        long jLongValue;
        ZoneId zoneIdInvoke = this.zone.invoke();
        LocalDate localDate = Instant.ofEpochMilli(this.now.invoke().longValue()).atZone(zoneIdInvoke).toLocalDate();
        long epochMilli = localDate.atStartOfDay(zoneIdInvoke).toInstant().toEpochMilli();
        long epochMilli2 = localDate.plusDays(1L).atStartOfDay(zoneIdInvoke).toInstant().toEpochMilli();
        synchronized (this.lock) {
            Set<Map.Entry<Cell, UsageCounts>> setEntrySet = this.cells.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            j = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Intrinsics.checkNotNull(entry);
                Object key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
                Cell cell = (Cell) key2;
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                UsageCounts usageCounts = (UsageCounts) value;
                if (key.invoke(cell.getKey()).booleanValue()) {
                    long startMs = cell.getStartMs();
                    if (epochMilli > startMs || startMs >= epochMilli2) {
                        jLongValue = 0;
                    } else {
                        jLongValue = amount.invoke(usageCounts).longValue();
                    }
                } else {
                    jLongValue = 0;
                }
                j += jLongValue;
            }
        }
        return j;
    }

    public final void flush() {
        synchronized (this.writeLock) {
            synchronized (this.lock) {
                this.flushQueued = false;
                if (this.dirty) {
                    this.dirty = false;
                    prune();
                    String strSerialize = serialize();
                    try {
                        writeAtomically(strSerialize);
                        Unit unit = Unit.INSTANCE;
                    } catch (Exception e) {
                        synchronized (this.lock) {
                            this.dirty = true;
                            Unit unit2 = Unit.INSTANCE;
                            throw e;
                        }
                    }
                }
            }
        }
    }

    private final long cutoffHour() {
        return Math.floorDiv(this.now.invoke().longValue(), 3600000L) - (((long) this.keepDays) * 24);
    }

    private final void prune() {
        final long jCutoffHour = cutoffHour();
        Set<Cell> setKeySet = this.cells.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        CollectionsKt.removeAll(setKeySet, new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UsageLedger.prune$lambda$22(jCutoffHour, (UsageLedger.Cell) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prune$lambda$22(long j, Cell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHour() < j;
    }

    private final String serialize() {
        Set<Cell> setKeySet = this.cells.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set<Cell> set = setKeySet;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((Cell) it.next()).getKey());
        }
        final List listDistinct = CollectionsKt.distinct(arrayList);
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(listDistinct);
        final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
        for (IndexedValue indexedValue : iterableWithIndex) {
            Pair pair = TuplesKt.to((UsageKey) indexedValue.component2(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", (Number) 1);
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "names", new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UsageLedger.serialize$lambda$34$lambda$26(this.f$0, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "keys", new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UsageLedger.serialize$lambda$34$lambda$29(listDistinct, (JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "rows", new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UsageLedger.serialize$lambda$34$lambda$33(this.f$0, linkedHashMap, (JsonArrayBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$34$lambda$26(UsageLedger usageLedger, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, String> entry : usageLedger.names.entrySet()) {
            JsonElementBuildersKt.put(putJsonObject, entry.getKey(), entry.getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$34$lambda$29(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final UsageKey usageKey = (UsageKey) it.next();
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UsageLedger.serialize$lambda$34$lambda$29$lambda$28$lambda$27(usageKey, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$34$lambda$29$lambda$28$lambda$27(UsageKey usageKey, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "provider", usageKey.getProviderId());
        JsonElementBuildersKt.put(addJsonObject, ProviderStore.USE_MODEL, usageKey.getModel());
        JsonElementBuildersKt.put(addJsonObject, "purpose", usageKey.getPurpose().getKey());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$34$lambda$33(UsageLedger usageLedger, final Map map, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Set<Map.Entry<Cell, UsageCounts>> setEntrySet = usageLedger.cells.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$serialize$lambda$34$lambda$33$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((UsageLedger.Cell) ((Map.Entry) t).getKey()).getHour()), Long.valueOf(((UsageLedger.Cell) ((Map.Entry) t2).getKey()).getHour()));
            }
        })) {
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            final Cell cell = (Cell) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            final UsageCounts usageCounts = (UsageCounts) value;
            JsonElementBuildersKt.addJsonArray(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.model.usage.UsageLedger$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UsageLedger.serialize$lambda$34$lambda$33$lambda$32$lambda$31(cell, map, usageCounts, (JsonArrayBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$34$lambda$33$lambda$32$lambda$31(Cell cell, Map map, UsageCounts usageCounts, JsonArrayBuilder addJsonArray) {
        Intrinsics.checkNotNullParameter(addJsonArray, "$this$addJsonArray");
        addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf(cell.getHour())));
        addJsonArray.add(JsonElementKt.JsonPrimitive((Number) MapsKt.getValue(map, cell.getKey())));
        addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf(usageCounts.getInput())));
        addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf(usageCounts.getOutput())));
        addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf(usageCounts.getCached())));
        addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf(usageCounts.getCalls())));
        addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf(usageCounts.getCallsWithoutUsage())));
        if (cell.getOffsetMs() != 0) {
            addJsonArray.add(JsonElementKt.JsonPrimitive(Long.valueOf(cell.getOffsetMs())));
        }
        return Unit.INSTANCE;
    }

    private final void load() {
        Object objM9749constructorimpl;
        Long longOrNull;
        JsonObject jsonObject;
        if (this.file.isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                UsageLedger usageLedger = this;
                JsonObject jsonObject2 = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null)));
                JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) "names");
                if (jsonElement != null && (jsonObject = JsonElementKt.getJsonObject(jsonElement)) != null) {
                    for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                        this.names.put(entry.getKey(), JsonElementKt.getJsonPrimitive(entry.getValue()).getContent());
                    }
                }
                JsonElement jsonElement2 = (JsonElement) jsonObject2.get((Object) "keys");
                JsonArray jsonArray = jsonElement2 != null ? JsonElementKt.getJsonArray(jsonElement2) : null;
                if (jsonArray == null) {
                    jsonArray = CollectionsKt.emptyList();
                }
                Iterable iterable = jsonArray;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    JsonObject jsonObject3 = JsonElementKt.getJsonObject((JsonElement) it.next());
                    arrayList.add(new UsageKey(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "provider")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, ProviderStore.USE_MODEL)).getContent(), UsagePurpose.INSTANCE.of(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "purpose")).getContent())));
                }
                ArrayList arrayList2 = arrayList;
                long jCutoffHour = cutoffHour();
                JsonElement jsonElement3 = (JsonElement) jsonObject2.get((Object) "rows");
                Iterable<JsonElement> jsonArray2 = jsonElement3 != null ? JsonElementKt.getJsonArray(jsonElement3) : null;
                if (jsonArray2 == null) {
                    jsonArray2 = CollectionsKt.emptyList();
                }
                for (JsonElement jsonElement4 : jsonArray2) {
                    Intrinsics.checkNotNull(jsonElement4, "null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
                    JsonArray jsonArray3 = (JsonArray) jsonElement4;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray3, 10));
                    Iterator<JsonElement> it2 = jsonArray3.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(JsonElementKt.getJsonPrimitive(it2.next()));
                    }
                    ArrayList arrayList4 = arrayList3;
                    long j = JsonElementKt.getLong((JsonPrimitive) arrayList4.get(0));
                    if (j >= jCutoffHour) {
                        JsonPrimitive jsonPrimitive = (JsonPrimitive) CollectionsKt.getOrNull(arrayList4, 7);
                        long jLongValue = 0;
                        if (jsonPrimitive != null && (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) != null) {
                            long jLongValue2 = longOrNull.longValue();
                            if (0 > jLongValue2 || jLongValue2 >= 3600000) {
                                longOrNull = null;
                            }
                            if (longOrNull != null) {
                                jLongValue = longOrNull.longValue();
                            }
                        }
                        Cell cell = new Cell(j, (UsageKey) arrayList2.get(JsonElementKt.getInt((JsonPrimitive) arrayList4.get(1))), jLongValue);
                        UsageCounts usageCounts = new UsageCounts(JsonElementKt.getLong((JsonPrimitive) arrayList4.get(2)), JsonElementKt.getLong((JsonPrimitive) arrayList4.get(3)), JsonElementKt.getLong((JsonPrimitive) arrayList4.get(4)), JsonElementKt.getLong((JsonPrimitive) arrayList4.get(5)), JsonElementKt.getLong((JsonPrimitive) arrayList4.get(6)));
                        HashMap<Cell, UsageCounts> map = this.cells;
                        HashMap<Cell, UsageCounts> map2 = map;
                        UsageCounts usageCounts2 = map.get(cell);
                        if (usageCounts2 == null) {
                            usageCounts2 = new UsageCounts(0L, 0L, 0L, 0L, 0L, 31, null);
                        }
                        map2.put(cell, usageCounts2.plus(usageCounts));
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                this.cells.clear();
                this.names.clear();
            }
        }
    }

    private final void writeAtomically(String text) {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        FilesKt.writeText$default(file, text, null, 2, null);
        if (file.renameTo(this.file)) {
            return;
        }
        this.file.delete();
        if (file.renameTo(this.file)) {
            return;
        }
        throw new IllegalStateException(("cannot write " + this.file.getName()).toString());
    }
}
