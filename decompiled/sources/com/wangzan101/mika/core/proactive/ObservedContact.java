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
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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

/* JADX INFO: compiled from: ContactPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 T2\u00020\u0001:\u0002STB\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\n\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013B«\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0018\u00010\n\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0018\u00010\n\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\u000e\u00109\u001a\u0002062\u0006\u0010:\u001a\u00020\u0007J\u000e\u0010;\u001a\u0002062\u0006\u0010:\u001a\u00020\u0007J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\t\u0010@\u001a\u00020\u0007HÆ\u0003J\u001b\u0010A\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\nHÆ\u0003J\u001b\u0010B\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\nHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070\fHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u009f\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\n2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010G\u001a\u00020)2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020\u0015HÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001J%\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020QH\u0001¢\u0006\u0002\bRR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR#\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R#\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b0\u0010'R\u0011\u00101\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b2\u0010+R\u0011\u00103\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b4\u0010+R\u0011\u00105\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006U"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ObservedContact;", "", "id", "", "packageName", "name", "firstSeenMs", "", "lastSeenMs", "typeVotes", "", "Lcom/wangzan101/mika/core/proactive/ContactType;", "", "relationVotes", "Lcom/wangzan101/mika/core/proactive/ContactRelation;", "days", "topics", "userRelation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/proactive/ContactRelation;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/proactive/ContactRelation;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getPackageName", "getName", "getFirstSeenMs", "()J", "getLastSeenMs", "getTypeVotes", "()Ljava/util/Map;", "getRelationVotes", "getDays", "()Ljava/util/List;", "getTopics", "getUserRelation", "()Lcom/wangzan101/mika/core/proactive/ContactRelation;", "sensitive", "", "getSensitive", "()Z", "type", "getType", "()Lcom/wangzan101/mika/core/proactive/ContactType;", "relation", "getRelation", "userSet", "getUserSet", "established", "getEstablished", "strength", "", "getStrength", "()D", "retention", "nowMs", "score", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ObservedContact {
    private final List<Long> days;
    private final long firstSeenMs;
    private final String id;
    private final long lastSeenMs;
    private final String name;
    private final String packageName;
    private final Map<ContactRelation, List<Long>> relationVotes;
    private final List<String> topics;
    private final Map<ContactType, List<Long>> typeVotes;
    private final ContactRelation userRelation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.ObservedContact$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ObservedContact._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.ObservedContact$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ObservedContact._childSerializers$_anonymous_$5();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.ObservedContact$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ObservedContact._childSerializers$_anonymous_$6();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.ObservedContact$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ObservedContact._childSerializers$_anonymous_$7();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.ObservedContact$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ObservedContact._childSerializers$_anonymous_$8();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(ContactType.INSTANCE.serializer(), new ArrayListSerializer(LongSerializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new LinkedHashMapSerializer(ContactRelation.INSTANCE.serializer(), new ArrayListSerializer(LongSerializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ArrayListSerializer(LongSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
        return ContactRelation.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ContactRelation getUserRelation() {
        return this.userRelation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getFirstSeenMs() {
        return this.firstSeenMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLastSeenMs() {
        return this.lastSeenMs;
    }

    public final Map<ContactType, List<Long>> component6() {
        return this.typeVotes;
    }

    public final Map<ContactRelation, List<Long>> component7() {
        return this.relationVotes;
    }

    public final List<Long> component8() {
        return this.days;
    }

    public final List<String> component9() {
        return this.topics;
    }

    public final ObservedContact copy(String id, String packageName, String name, long firstSeenMs, long lastSeenMs, Map<ContactType, ? extends List<Long>> typeVotes, Map<ContactRelation, ? extends List<Long>> relationVotes, List<Long> days, List<String> topics, ContactRelation userRelation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(typeVotes, "typeVotes");
        Intrinsics.checkNotNullParameter(relationVotes, "relationVotes");
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(topics, "topics");
        return new ObservedContact(id, packageName, name, firstSeenMs, lastSeenMs, typeVotes, relationVotes, days, topics, userRelation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObservedContact)) {
            return false;
        }
        ObservedContact observedContact = (ObservedContact) other;
        return Intrinsics.areEqual(this.id, observedContact.id) && Intrinsics.areEqual(this.packageName, observedContact.packageName) && Intrinsics.areEqual(this.name, observedContact.name) && this.firstSeenMs == observedContact.firstSeenMs && this.lastSeenMs == observedContact.lastSeenMs && Intrinsics.areEqual(this.typeVotes, observedContact.typeVotes) && Intrinsics.areEqual(this.relationVotes, observedContact.relationVotes) && Intrinsics.areEqual(this.days, observedContact.days) && Intrinsics.areEqual(this.topics, observedContact.topics) && this.userRelation == observedContact.userRelation;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.firstSeenMs)) * 31) + Long.hashCode(this.lastSeenMs)) * 31) + this.typeVotes.hashCode()) * 31) + this.relationVotes.hashCode()) * 31) + this.days.hashCode()) * 31) + this.topics.hashCode()) * 31;
        ContactRelation contactRelation = this.userRelation;
        return iHashCode + (contactRelation == null ? 0 : contactRelation.hashCode());
    }

    public String toString() {
        return "ObservedContact(id=" + this.id + ", packageName=" + this.packageName + ", name=" + this.name + ", firstSeenMs=" + this.firstSeenMs + ", lastSeenMs=" + this.lastSeenMs + ", typeVotes=" + this.typeVotes + ", relationVotes=" + this.relationVotes + ", days=" + this.days + ", topics=" + this.topics + ", userRelation=" + this.userRelation + ")";
    }

    /* JADX INFO: compiled from: ContactPool.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ObservedContact$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/proactive/ObservedContact;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ObservedContact> serializer() {
            return ObservedContact$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ObservedContact(int i, String str, String str2, String str3, long j, long j2, Map map, Map map2, List list, List list2, ContactRelation contactRelation, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, ObservedContact$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.packageName = str2;
        this.name = str3;
        this.firstSeenMs = j;
        this.lastSeenMs = j2;
        if ((i & 32) == 0) {
            this.typeVotes = MapsKt.emptyMap();
        } else {
            this.typeVotes = map;
        }
        if ((i & 64) == 0) {
            this.relationVotes = MapsKt.emptyMap();
        } else {
            this.relationVotes = map2;
        }
        if ((i & 128) == 0) {
            this.days = CollectionsKt.emptyList();
        } else {
            this.days = list;
        }
        if ((i & 256) == 0) {
            this.topics = CollectionsKt.emptyList();
        } else {
            this.topics = list2;
        }
        if ((i & 512) == 0) {
            this.userRelation = null;
        } else {
            this.userRelation = contactRelation;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ObservedContact self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.packageName);
        output.encodeStringElement(serialDesc, 2, self.name);
        output.encodeLongElement(serialDesc, 3, self.firstSeenMs);
        output.encodeLongElement(serialDesc, 4, self.lastSeenMs);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.typeVotes, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.typeVotes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.relationVotes, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.relationVotes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.days, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.days);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.topics, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.topics);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.userRelation == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.userRelation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ObservedContact(String id, String packageName, String name, long j, long j2, Map<ContactType, ? extends List<Long>> typeVotes, Map<ContactRelation, ? extends List<Long>> relationVotes, List<Long> days, List<String> topics, ContactRelation contactRelation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(typeVotes, "typeVotes");
        Intrinsics.checkNotNullParameter(relationVotes, "relationVotes");
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(topics, "topics");
        this.id = id;
        this.packageName = packageName;
        this.name = name;
        this.firstSeenMs = j;
        this.lastSeenMs = j2;
        this.typeVotes = typeVotes;
        this.relationVotes = relationVotes;
        this.days = days;
        this.topics = topics;
        this.userRelation = contactRelation;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getName() {
        return this.name;
    }

    public final long getFirstSeenMs() {
        return this.firstSeenMs;
    }

    public final long getLastSeenMs() {
        return this.lastSeenMs;
    }

    public /* synthetic */ ObservedContact(String str, String str2, String str3, long j, long j2, Map map, Map map2, List list, List list2, ContactRelation contactRelation, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, j2, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? MapsKt.emptyMap() : map2, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? CollectionsKt.emptyList() : list2, (i & 512) != 0 ? null : contactRelation);
    }

    public final Map<ContactType, List<Long>> getTypeVotes() {
        return this.typeVotes;
    }

    public final Map<ContactRelation, List<Long>> getRelationVotes() {
        return this.relationVotes;
    }

    public final List<Long> getDays() {
        return this.days;
    }

    public final List<String> getTopics() {
        return this.topics;
    }

    public final ContactRelation getUserRelation() {
        return this.userRelation;
    }

    public final boolean getSensitive() {
        return this.userRelation == ContactRelation.Partner || this.relationVotes.containsKey(ContactRelation.Partner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable _get_type_$lambda$0(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(((List) it.getValue()).size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable _get_type_$lambda$1(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long j = (Long) CollectionsKt.lastOrNull((List) it.getValue());
        if (j == null) {
            j = Long.MIN_VALUE;
        }
        return j;
    }

    public final ContactType getType() {
        ContactType contactType;
        Map.Entry entry = (Map.Entry) CollectionsKt.maxWithOrNull(this.typeVotes.entrySet(), ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.proactive.ObservedContact$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ObservedContact._get_type_$lambda$0((Map.Entry) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.proactive.ObservedContact$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ObservedContact._get_type_$lambda$1((Map.Entry) obj);
            }
        }));
        return (entry == null || (contactType = (ContactType) entry.getKey()) == null) ? ContactType.Person : contactType;
    }

    public final ContactRelation getRelation() {
        Object obj;
        ContactRelation contactRelation = this.userRelation;
        if (contactRelation != null) {
            return contactRelation;
        }
        Iterator<T> it = this.relationVotes.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) it.next()).size();
        }
        Iterator<T> it2 = this.relationVotes.entrySet().iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                int size2 = ((List) ((Map.Entry) next).getValue()).size();
                do {
                    Object next2 = it2.next();
                    int size3 = ((List) ((Map.Entry) next2).getValue()).size();
                    if (size2 < size3) {
                        next = next2;
                        size2 = size3;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null) {
            return ContactRelation.Unknown;
        }
        return (((List) entry.getValue()).size() < 2 || ((List) entry.getValue()).size() * 2 <= size) ? ContactRelation.Unknown : (ContactRelation) entry.getKey();
    }

    public final boolean getUserSet() {
        return this.userRelation != null;
    }

    public final boolean getEstablished() {
        return this.days.size() >= 3;
    }

    public final double getStrength() {
        return this.days.size();
    }

    public final double retention(long nowMs) {
        return Math.exp((-(RangesKt.coerceAtLeast(nowMs - this.lastSeenMs, 0L) / 86400000)) / ((((double) 1) + getStrength()) * 7.0d));
    }

    public final double score(long nowMs) {
        return getStrength() * retention(nowMs);
    }
}
