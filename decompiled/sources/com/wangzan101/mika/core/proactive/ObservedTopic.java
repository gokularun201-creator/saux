package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TopicPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 M2\u00020\u0001:\u0002LMBi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013B}\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u000e\u00103\u001a\u0002002\u0006\u00104\u001a\u00020\bJ\u000e\u00105\u001a\u0002002\u0006\u00104\u001a\u00020\bJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\u001b\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000bHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\t\u0010>\u001a\u00020\u0011HÆ\u0003Ju\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010@\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u000eHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR#\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b(\u0010#R\u0011\u0010)\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b*\u0010#R\u0011\u0010+\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b,\u0010#R\u0011\u0010-\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b.\u0010&R\u0011\u0010/\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "", "id", "", "kind", "Lcom/wangzan101/mika/core/proactive/TopicKind;", "label", "firstSeenMs", "", "lastSeenMs", "evidence", "", "", "opened", "", "dismissed", "sensitive", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/TopicKind;Ljava/lang/String;JJLjava/util/Map;IIZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/wangzan101/mika/core/proactive/TopicKind;Ljava/lang/String;JJLjava/util/Map;IIZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/core/proactive/TopicKind;", "getLabel", "getFirstSeenMs", "()J", "getLastSeenMs", "getEvidence", "()Ljava/util/Map;", "getOpened", "()I", "getDismissed", "getSensitive", "()Z", "evidenceCount", "getEvidenceCount", "days", "getDays", "apps", "getApps", "established", "getEstablished", "strength", "", "getStrength", "()D", "retention", "nowMs", "score", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ObservedTopic {
    private final int dismissed;
    private final Map<String, List<Long>> evidence;
    private final long firstSeenMs;
    private final String id;
    private final TopicKind kind;
    private final String label;
    private final long lastSeenMs;
    private final int opened;
    private final boolean sensitive;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.ObservedTopic$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ObservedTopic._childSerializers$_anonymous_();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.ObservedTopic$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ObservedTopic._childSerializers$_anonymous_$1();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TopicKind.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, new ArrayListSerializer(LongSerializer.INSTANCE));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TopicKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getFirstSeenMs() {
        return this.firstSeenMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLastSeenMs() {
        return this.lastSeenMs;
    }

    public final Map<String, List<Long>> component6() {
        return this.evidence;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getOpened() {
        return this.opened;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDismissed() {
        return this.dismissed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getSensitive() {
        return this.sensitive;
    }

    public final ObservedTopic copy(String id, TopicKind kind, String label, long firstSeenMs, long lastSeenMs, Map<String, ? extends List<Long>> evidence, int opened, int dismissed, boolean sensitive) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        return new ObservedTopic(id, kind, label, firstSeenMs, lastSeenMs, evidence, opened, dismissed, sensitive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObservedTopic)) {
            return false;
        }
        ObservedTopic observedTopic = (ObservedTopic) other;
        return Intrinsics.areEqual(this.id, observedTopic.id) && this.kind == observedTopic.kind && Intrinsics.areEqual(this.label, observedTopic.label) && this.firstSeenMs == observedTopic.firstSeenMs && this.lastSeenMs == observedTopic.lastSeenMs && Intrinsics.areEqual(this.evidence, observedTopic.evidence) && this.opened == observedTopic.opened && this.dismissed == observedTopic.dismissed && this.sensitive == observedTopic.sensitive;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + this.label.hashCode()) * 31) + Long.hashCode(this.firstSeenMs)) * 31) + Long.hashCode(this.lastSeenMs)) * 31) + this.evidence.hashCode()) * 31) + Integer.hashCode(this.opened)) * 31) + Integer.hashCode(this.dismissed)) * 31) + Boolean.hashCode(this.sensitive);
    }

    public String toString() {
        return "ObservedTopic(id=" + this.id + ", kind=" + this.kind + ", label=" + this.label + ", firstSeenMs=" + this.firstSeenMs + ", lastSeenMs=" + this.lastSeenMs + ", evidence=" + this.evidence + ", opened=" + this.opened + ", dismissed=" + this.dismissed + ", sensitive=" + this.sensitive + ")";
    }

    /* JADX INFO: compiled from: TopicPool.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ObservedTopic$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ObservedTopic> serializer() {
            return ObservedTopic$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ObservedTopic(int i, String str, TopicKind topicKind, String str2, long j, long j2, Map map, int i2, int i3, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, ObservedTopic$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.kind = topicKind;
        this.label = str2;
        this.firstSeenMs = j;
        this.lastSeenMs = j2;
        if ((i & 32) == 0) {
            this.evidence = MapsKt.emptyMap();
        } else {
            this.evidence = map;
        }
        if ((i & 64) == 0) {
            this.opened = 0;
        } else {
            this.opened = i2;
        }
        if ((i & 128) == 0) {
            this.dismissed = 0;
        } else {
            this.dismissed = i3;
        }
        if ((i & 256) == 0) {
            this.sensitive = false;
        } else {
            this.sensitive = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ObservedTopic self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.kind);
        output.encodeStringElement(serialDesc, 2, self.label);
        output.encodeLongElement(serialDesc, 3, self.firstSeenMs);
        output.encodeLongElement(serialDesc, 4, self.lastSeenMs);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.evidence, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.evidence);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.opened != 0) {
            output.encodeIntElement(serialDesc, 6, self.opened);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.dismissed != 0) {
            output.encodeIntElement(serialDesc, 7, self.dismissed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.sensitive) {
            output.encodeBooleanElement(serialDesc, 8, self.sensitive);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ObservedTopic(String id, TopicKind kind, String label, long j, long j2, Map<String, ? extends List<Long>> evidence, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        this.id = id;
        this.kind = kind;
        this.label = label;
        this.firstSeenMs = j;
        this.lastSeenMs = j2;
        this.evidence = evidence;
        this.opened = i;
        this.dismissed = i2;
        this.sensitive = z;
    }

    public final String getId() {
        return this.id;
    }

    public final TopicKind getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }

    public final long getFirstSeenMs() {
        return this.firstSeenMs;
    }

    public final long getLastSeenMs() {
        return this.lastSeenMs;
    }

    public /* synthetic */ ObservedTopic(String str, TopicKind topicKind, String str2, long j, long j2, Map map, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, topicKind, str2, j, j2, (i3 & 32) != 0 ? MapsKt.emptyMap() : map, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? false : z);
    }

    public final Map<String, List<Long>> getEvidence() {
        return this.evidence;
    }

    public final int getOpened() {
        return this.opened;
    }

    public final int getDismissed() {
        return this.dismissed;
    }

    public final boolean getSensitive() {
        return this.sensitive;
    }

    public final int getEvidenceCount() {
        Iterator<T> it = this.evidence.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) it.next()).size();
        }
        return size;
    }

    public final int getDays() {
        return CollectionsKt.toSet(CollectionsKt.flatten(this.evidence.values())).size();
    }

    public final int getApps() {
        return this.evidence.size();
    }

    public final boolean getEstablished() {
        return getDays() >= 2;
    }

    public final double getStrength() {
        return RangesKt.coerceAtLeast((((double) getEvidenceCount()) + (((double) this.opened) * 0.5d)) - (((double) this.dismissed) * 0.25d), 0.0d);
    }

    public final double retention(long nowMs) {
        return Math.exp((-(RangesKt.coerceAtLeast(nowMs - this.lastSeenMs, 0L) / 86400000)) / ((((double) 1) + getStrength()) * 7.0d));
    }

    public final double score(long nowMs) {
        return getStrength() * retention(nowMs);
    }
}
