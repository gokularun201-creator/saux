package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: NoticeJournal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeJournalData;", "", "version", "", "sinceMs", "", "entries", "", "Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "cutMs", "<init>", "(IJLjava/util/List;J)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIJLjava/util/List;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()I", "getSinceMs", "()J", "getEntries", "()Ljava/util/List;", "getCutMs", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class NoticeJournalData {
    private final long cutMs;
    private final List<NoticeEntry> entries;
    private final long sinceMs;
    private final int version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.NoticeJournalData$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NoticeJournalData._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(NoticeEntry$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoticeJournalData copy$default(NoticeJournalData noticeJournalData, int i, long j, List list, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = noticeJournalData.version;
        }
        if ((i2 & 2) != 0) {
            j = noticeJournalData.sinceMs;
        }
        long j3 = j;
        if ((i2 & 4) != 0) {
            list = noticeJournalData.entries;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            j2 = noticeJournalData.cutMs;
        }
        return noticeJournalData.copy(i, j3, list2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSinceMs() {
        return this.sinceMs;
    }

    public final List<NoticeEntry> component3() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCutMs() {
        return this.cutMs;
    }

    public final NoticeJournalData copy(int version, long sinceMs, List<NoticeEntry> entries, long cutMs) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new NoticeJournalData(version, sinceMs, entries, cutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeJournalData)) {
            return false;
        }
        NoticeJournalData noticeJournalData = (NoticeJournalData) other;
        return this.version == noticeJournalData.version && this.sinceMs == noticeJournalData.sinceMs && Intrinsics.areEqual(this.entries, noticeJournalData.entries) && this.cutMs == noticeJournalData.cutMs;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.version) * 31) + Long.hashCode(this.sinceMs)) * 31) + this.entries.hashCode()) * 31) + Long.hashCode(this.cutMs);
    }

    public String toString() {
        return "NoticeJournalData(version=" + this.version + ", sinceMs=" + this.sinceMs + ", entries=" + this.entries + ", cutMs=" + this.cutMs + ")";
    }

    /* JADX INFO: compiled from: NoticeJournal.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeJournalData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/proactive/NoticeJournalData;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<NoticeJournalData> serializer() {
            return NoticeJournalData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ NoticeJournalData(int i, int i2, long j, List list, long j2, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, NoticeJournalData$$serializer.INSTANCE.getDescriptor());
        }
        this.version = (i & 1) == 0 ? 1 : i2;
        this.sinceMs = j;
        if ((i & 4) == 0) {
            this.entries = CollectionsKt.emptyList();
        } else {
            this.entries = list;
        }
        if ((i & 8) == 0) {
            this.cutMs = 0L;
        } else {
            this.cutMs = j2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(NoticeJournalData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.version != 1) {
            output.encodeIntElement(serialDesc, 0, self.version);
        }
        output.encodeLongElement(serialDesc, 1, self.sinceMs);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.entries, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.entries);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.cutMs == 0) {
            return;
        }
        output.encodeLongElement(serialDesc, 3, self.cutMs);
    }

    public NoticeJournalData(int i, long j, List<NoticeEntry> entries, long j2) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.version = i;
        this.sinceMs = j;
        this.entries = entries;
        this.cutMs = j2;
    }

    public /* synthetic */ NoticeJournalData(int i, long j, List list, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, j, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? 0L : j2);
    }

    public final long getCutMs() {
        return this.cutMs;
    }

    public final List<NoticeEntry> getEntries() {
        return this.entries;
    }

    public final long getSinceMs() {
        return this.sinceMs;
    }

    public final int getVersion() {
        return this.version;
    }
}
