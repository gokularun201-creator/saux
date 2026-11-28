package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: KeyPoolManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 (2\u00020\u0001:\u0004%&'(B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nJ\u001c\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\nJ'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nJ/\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\nJ\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\nJ\u0012\u0010$\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/model/KeyPoolManager;", "", "clock", "Lkotlin/Function0;", "", "defaultCooldownMs", "<init>", "(Lkotlin/jvm/functions/Function0;J)V", "providerPools", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/wangzan101/mika/core/model/KeyPoolManager$ProviderPool;", "parseKeys", "", "raw", "register", "", "providerId", "rawKeys", "keys", "getActiveKey", "markRateLimited", "key", "retryAfterMs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "markExhausted", "markRejected", NotificationCompat.CATEGORY_STATUS, "", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;)V", "recordSuccess", "hasAvailableKey", "", "allKeys", "keyCount", "activeKeyCount", "reset", "KeyStatus", "KeyEntry", "ProviderPool", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyPoolManager {
    public static final long DEFAULT_COOLDOWN_MS = 60000;
    public static final long MIN_COOLDOWN_MS = 2000;
    private final Function0<Long> clock;
    private final long defaultCooldownMs;
    private final ConcurrentHashMap<String, ProviderPool> providerPools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex DELIMITER_REGEX = new Regex("[,;\n\r]+");
    private static final Lazy<KeyPoolManager> shared$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.model.KeyPoolManager$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KeyPoolManager.shared_delegate$lambda$16();
        }
    });

    /* JADX INFO: compiled from: KeyPoolManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/KeyPoolManager$KeyStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Active", "RateLimited", "Exhausted", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum KeyStatus {
        Active,
        RateLimited,
        Exhausted;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<KeyStatus> getEntries() {
            return $ENTRIES;
        }
    }

    public KeyPoolManager() {
        this(null, 0L, 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.KeyPoolManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: KeyPoolManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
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

    public KeyPoolManager(Function0<Long> clock, long j) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.defaultCooldownMs = j;
        this.providerPools = new ConcurrentHashMap<>();
    }

    public /* synthetic */ KeyPoolManager(AnonymousClass1 anonymousClass1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 2) != 0 ? 60000L : j);
    }

    /* JADX INFO: compiled from: KeyPoolManager.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J;\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\tHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001f¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/model/KeyPoolManager$KeyEntry;", "", "key", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/model/KeyPoolManager$KeyStatus;", "resetAtMillis", "", "failureCount", "", "lastUsedMillis", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/KeyPoolManager$KeyStatus;JIJ)V", "getKey", "()Ljava/lang/String;", "getStatus", "()Lcom/wangzan101/mika/core/model/KeyPoolManager$KeyStatus;", "setStatus", "(Lcom/wangzan101/mika/core/model/KeyPoolManager$KeyStatus;)V", "getResetAtMillis", "()J", "setResetAtMillis", "(J)V", "getFailureCount", "()I", "setFailureCount", "(I)V", "getLastUsedMillis", "setLastUsedMillis", "isUsable", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KeyEntry {
        private volatile int failureCount;
        private final String key;
        private volatile long lastUsedMillis;
        private volatile long resetAtMillis;
        private volatile KeyStatus status;

        public static /* synthetic */ KeyEntry copy$default(KeyEntry keyEntry, String str, KeyStatus keyStatus, long j, int i, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = keyEntry.key;
            }
            if ((i2 & 2) != 0) {
                keyStatus = keyEntry.status;
            }
            KeyStatus keyStatus2 = keyStatus;
            if ((i2 & 4) != 0) {
                j = keyEntry.resetAtMillis;
            }
            long j3 = j;
            if ((i2 & 8) != 0) {
                i = keyEntry.failureCount;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                j2 = keyEntry.lastUsedMillis;
            }
            return keyEntry.copy(str, keyStatus2, j3, i3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final KeyStatus getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getResetAtMillis() {
            return this.resetAtMillis;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getFailureCount() {
            return this.failureCount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getLastUsedMillis() {
            return this.lastUsedMillis;
        }

        public final KeyEntry copy(String key, KeyStatus status, long resetAtMillis, int failureCount, long lastUsedMillis) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(status, "status");
            return new KeyEntry(key, status, resetAtMillis, failureCount, lastUsedMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyEntry)) {
                return false;
            }
            KeyEntry keyEntry = (KeyEntry) other;
            return Intrinsics.areEqual(this.key, keyEntry.key) && this.status == keyEntry.status && this.resetAtMillis == keyEntry.resetAtMillis && this.failureCount == keyEntry.failureCount && this.lastUsedMillis == keyEntry.lastUsedMillis;
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.status.hashCode()) * 31) + Long.hashCode(this.resetAtMillis)) * 31) + Integer.hashCode(this.failureCount)) * 31) + Long.hashCode(this.lastUsedMillis);
        }

        public String toString() {
            return "KeyEntry(key=" + this.key + ", status=" + this.status + ", resetAtMillis=" + this.resetAtMillis + ", failureCount=" + this.failureCount + ", lastUsedMillis=" + this.lastUsedMillis + ")";
        }

        public KeyEntry(String key, KeyStatus status, long j, int i, long j2) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(status, "status");
            this.key = key;
            this.status = status;
            this.resetAtMillis = j;
            this.failureCount = i;
            this.lastUsedMillis = j2;
        }

        public final String getKey() {
            return this.key;
        }

        public /* synthetic */ KeyEntry(String str, KeyStatus keyStatus, long j, int i, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? KeyStatus.Active : keyStatus, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? 0 : i, (i2 & 16) == 0 ? j2 : 0L);
        }

        public final KeyStatus getStatus() {
            return this.status;
        }

        public final void setStatus(KeyStatus keyStatus) {
            Intrinsics.checkNotNullParameter(keyStatus, "<set-?>");
            this.status = keyStatus;
        }

        public final long getResetAtMillis() {
            return this.resetAtMillis;
        }

        public final void setResetAtMillis(long j) {
            this.resetAtMillis = j;
        }

        public final int getFailureCount() {
            return this.failureCount;
        }

        public final void setFailureCount(int i) {
            this.failureCount = i;
        }

        public final long getLastUsedMillis() {
            return this.lastUsedMillis;
        }

        public final void setLastUsedMillis(long j) {
            this.lastUsedMillis = j;
        }

        public final boolean isUsable() {
            return this.status == KeyStatus.Active;
        }
    }

    /* JADX INFO: compiled from: KeyPoolManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/model/KeyPoolManager$ProviderPool;", "", "keys", "", "Lcom/wangzan101/mika/core/model/KeyPoolManager$KeyEntry;", "counter", "Ljava/util/concurrent/atomic/AtomicInteger;", "<init>", "(Ljava/util/List;Ljava/util/concurrent/atomic/AtomicInteger;)V", "getKeys", "()Ljava/util/List;", "getCounter", "()Ljava/util/concurrent/atomic/AtomicInteger;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ProviderPool {
        private final AtomicInteger counter;
        private final List<KeyEntry> keys;

        public ProviderPool(List<KeyEntry> keys, AtomicInteger counter) {
            Intrinsics.checkNotNullParameter(keys, "keys");
            Intrinsics.checkNotNullParameter(counter, "counter");
            this.keys = keys;
            this.counter = counter;
        }

        public final List<KeyEntry> getKeys() {
            return this.keys;
        }

        public /* synthetic */ ProviderPool(List list, AtomicInteger atomicInteger, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? new AtomicInteger(0) : atomicInteger);
        }

        public final AtomicInteger getCounter() {
            return this.counter;
        }
    }

    public final List<String> parseKeys(String raw) {
        String str = raw;
        if (str == null || StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        List<String> listSplit = DELIMITER_REGEX.split(StringsKt.trimEnd(StringsKt.trimStart(StringsKt.trim((CharSequence) str).toString(), AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.BEGIN_OBJ, '('), AbstractJsonLexerKt.END_LIST, AbstractJsonLexerKt.END_OBJ, ')'), 0);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
        Iterator<T> it = listSplit.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim(StringsKt.trim((CharSequence) it.next()).toString(), '\"', '\''));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(StringsKt.trim((CharSequence) ApiKeyText.INSTANCE.accept((String) it2.next()).getText()).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            String str2 = (String) obj;
            if (!StringsKt.isBlank(str2) && ApiKeyText.INSTANCE.isHeaderLegal(str2)) {
                arrayList4.add(obj);
            }
        }
        return CollectionsKt.distinct(arrayList4);
    }

    public final synchronized void register(String providerId, String rawKeys) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(rawKeys, "rawKeys");
        register(providerId, parseKeys(rawKeys));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void register(String providerId, List<String> keys) {
        ArrayList arrayList;
        LinkedHashMap linkedHashMapEmptyMap;
        KeyEntry keyEntry;
        List<KeyEntry> keys2;
        List<KeyEntry> keys3;
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(keys, "keys");
        if (keys.isEmpty()) {
            this.providerPools.remove(providerId);
            return;
        }
        ProviderPool providerPool = this.providerPools.get(providerId);
        AtomicInteger atomicInteger = null;
        Object[] objArr = 0;
        if (providerPool == null || (keys3 = providerPool.getKeys()) == null) {
            arrayList = null;
        } else {
            List<KeyEntry> list = keys3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((KeyEntry) it.next()).getKey());
            }
            arrayList = arrayList2;
        }
        if (Intrinsics.areEqual(arrayList, keys)) {
            return;
        }
        if (providerPool == null || (keys2 = providerPool.getKeys()) == null) {
            linkedHashMapEmptyMap = null;
        } else {
            List<KeyEntry> list2 = keys2;
            linkedHashMapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (Object obj : list2) {
                linkedHashMapEmptyMap.put(((KeyEntry) obj).getKey(), obj);
            }
        }
        if (linkedHashMapEmptyMap == null) {
            linkedHashMapEmptyMap = MapsKt.emptyMap();
        }
        List<String> list3 = keys;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (String str : list3) {
            KeyEntry keyEntry2 = (KeyEntry) linkedHashMapEmptyMap.get(str);
            if (keyEntry2 == null || (keyEntry = KeyEntry.copy$default(keyEntry2, null, null, 0L, 0, 0L, 31, null)) == null) {
                keyEntry = new KeyEntry(str, null, 0L, 0, 0L, 30, null);
            }
            arrayList3.add(keyEntry);
        }
        this.providerPools.put(providerId, new ProviderPool(arrayList3, atomicInteger, 2, objArr == true ? 1 : 0));
    }

    public final synchronized String getActiveKey(String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        ProviderPool providerPool = this.providerPools.get(providerId);
        if (providerPool == null) {
            return null;
        }
        long jLongValue = this.clock.invoke().longValue();
        for (KeyEntry keyEntry : providerPool.getKeys()) {
            if (keyEntry.getStatus() == KeyStatus.RateLimited && jLongValue >= keyEntry.getResetAtMillis()) {
                keyEntry.setStatus(KeyStatus.Active);
                keyEntry.setResetAtMillis(0L);
                keyEntry.setFailureCount(0);
            }
        }
        List<KeyEntry> keys = providerPool.getKeys();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keys) {
            if (((KeyEntry) obj).isUsable()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        KeyEntry keyEntry2 = (KeyEntry) arrayList2.get((providerPool.getCounter().getAndIncrement() & Integer.MAX_VALUE) % arrayList2.size());
        keyEntry2.setLastUsedMillis(jLongValue);
        return keyEntry2.getKey();
    }

    public static /* synthetic */ void markRateLimited$default(KeyPoolManager keyPoolManager, String str, String str2, Long l, int i, Object obj) {
        if ((i & 4) != 0) {
            l = null;
        }
        keyPoolManager.markRateLimited(str, str2, l);
    }

    public final synchronized void markRateLimited(String providerId, String key, Long retryAfterMs) {
        Object next;
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(key, "key");
        ProviderPool providerPool = this.providerPools.get(providerId);
        if (providerPool == null) {
            return;
        }
        Iterator<T> it = providerPool.getKeys().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((KeyEntry) next).getKey(), key));
        KeyEntry keyEntry = (KeyEntry) next;
        if (keyEntry == null) {
            return;
        }
        long jLongValue = this.clock.invoke().longValue();
        long jCoerceAtLeast = RangesKt.coerceAtLeast(retryAfterMs != null ? retryAfterMs.longValue() : this.defaultCooldownMs, 2000L);
        keyEntry.setStatus(KeyStatus.RateLimited);
        keyEntry.setResetAtMillis(jLongValue + jCoerceAtLeast);
        keyEntry.setFailureCount(keyEntry.getFailureCount() + 1);
    }

    public final synchronized void markExhausted(String providerId, String key) {
        Object next;
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(key, "key");
        ProviderPool providerPool = this.providerPools.get(providerId);
        if (providerPool == null) {
            return;
        }
        Iterator<T> it = providerPool.getKeys().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((KeyEntry) next).getKey(), key));
        KeyEntry keyEntry = (KeyEntry) next;
        if (keyEntry == null) {
            return;
        }
        keyEntry.setStatus(KeyStatus.Exhausted);
        keyEntry.setFailureCount(keyEntry.getFailureCount() + 1);
    }

    public static /* synthetic */ void markRejected$default(KeyPoolManager keyPoolManager, String str, String str2, int i, Long l, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            l = null;
        }
        keyPoolManager.markRejected(str, str2, i, l);
    }

    public final synchronized void markRejected(String providerId, String key, int status, Long retryAfterMs) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(key, "key");
        if (status == 429) {
            markRateLimited(providerId, key, retryAfterMs);
        } else {
            markExhausted(providerId, key);
        }
    }

    public final synchronized void recordSuccess(String providerId, String key) {
        Object next;
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(key, "key");
        ProviderPool providerPool = this.providerPools.get(providerId);
        if (providerPool == null) {
            return;
        }
        Iterator<T> it = providerPool.getKeys().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((KeyEntry) next).getKey(), key));
        KeyEntry keyEntry = (KeyEntry) next;
        if (keyEntry == null) {
            return;
        }
        keyEntry.setFailureCount(0);
        keyEntry.setLastUsedMillis(this.clock.invoke().longValue());
    }

    public final synchronized boolean hasAvailableKey(String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        ProviderPool providerPool = this.providerPools.get(providerId);
        boolean z = false;
        if (providerPool == null) {
            return false;
        }
        long jLongValue = this.clock.invoke().longValue();
        List<KeyEntry> keys = providerPool.getKeys();
        if (!(keys instanceof Collection) || !keys.isEmpty()) {
            for (KeyEntry keyEntry : keys) {
                if (keyEntry.isUsable() || (keyEntry.getStatus() == KeyStatus.RateLimited && jLongValue >= keyEntry.getResetAtMillis())) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    public final List<String> allKeys(String providerId) {
        ArrayList arrayList;
        List<KeyEntry> keys;
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        ProviderPool providerPool = this.providerPools.get(providerId);
        if (providerPool == null || (keys = providerPool.getKeys()) == null) {
            arrayList = null;
        } else {
            List<KeyEntry> list = keys;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((KeyEntry) it.next()).getKey());
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public final int keyCount(String providerId) {
        List<KeyEntry> keys;
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        ProviderPool providerPool = this.providerPools.get(providerId);
        if (providerPool == null || (keys = providerPool.getKeys()) == null) {
            return 0;
        }
        return keys.size();
    }

    public final synchronized int activeKeyCount(String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        ProviderPool providerPool = this.providerPools.get(providerId);
        int i = 0;
        if (providerPool == null) {
            return 0;
        }
        long jLongValue = this.clock.invoke().longValue();
        List<KeyEntry> keys = providerPool.getKeys();
        if (!(keys instanceof Collection) || !keys.isEmpty()) {
            for (KeyEntry keyEntry : keys) {
                if (keyEntry.isUsable() || (keyEntry.getStatus() == KeyStatus.RateLimited && jLongValue >= keyEntry.getResetAtMillis())) {
                    i++;
                    if (i < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    public static /* synthetic */ void reset$default(KeyPoolManager keyPoolManager, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        keyPoolManager.reset(str);
    }

    public final synchronized void reset(String providerId) {
        List<KeyEntry> keys;
        try {
            if (providerId != null) {
                ProviderPool providerPool = this.providerPools.get(providerId);
                if (providerPool != null && (keys = providerPool.getKeys()) != null) {
                    for (KeyEntry keyEntry : keys) {
                        keyEntry.setStatus(KeyStatus.Active);
                        keyEntry.setResetAtMillis(0L);
                        keyEntry.setFailureCount(0);
                    }
                }
            } else {
                Collection<ProviderPool> collectionValues = this.providerPools.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    for (KeyEntry keyEntry2 : ((ProviderPool) it.next()).getKeys()) {
                        keyEntry2.setStatus(KeyStatus.Active);
                        keyEntry2.setResetAtMillis(0L);
                        keyEntry2.setFailureCount(0);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: compiled from: KeyPoolManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/KeyPoolManager$Companion;", "", "<init>", "()V", "DEFAULT_COOLDOWN_MS", "", "MIN_COOLDOWN_MS", "DELIMITER_REGEX", "Lkotlin/text/Regex;", "shared", "Lcom/wangzan101/mika/core/model/KeyPoolManager;", "getShared", "()Lcom/wangzan101/mika/core/model/KeyPoolManager;", "shared$delegate", "Lkotlin/Lazy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KeyPoolManager getShared() {
            return (KeyPoolManager) KeyPoolManager.shared$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KeyPoolManager shared_delegate$lambda$16() {
        return new KeyPoolManager(null, 0L, 3, null);
    }
}
