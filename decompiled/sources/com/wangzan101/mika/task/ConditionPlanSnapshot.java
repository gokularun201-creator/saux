package com.wangzan101.mika.task;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FileTriggerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 *2\u00020\u0001:\u0002)*B5\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBE\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0017\u001a\u00020\u0004J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\fHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/task/ConditionPlanSnapshot;", "", "states", "", "", "Lcom/wangzan101/mika/task/ConditionPlanState;", "primaryHash", "previous", "Lcom/wangzan101/mika/task/ConditionPlanVersion;", "<init>", "(Ljava/util/Map;Ljava/lang/String;Lcom/wangzan101/mika/task/ConditionPlanVersion;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/Map;Ljava/lang/String;Lcom/wangzan101/mika/task/ConditionPlanVersion;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStates", "()Ljava/util/Map;", "getPrimaryHash", "()Ljava/lang/String;", "getPrevious", "()Lcom/wangzan101/mika/task/ConditionPlanVersion;", "forPrimary", "hash", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
final /* data */ class ConditionPlanSnapshot {
    private final ConditionPlanVersion previous;
    private final String primaryHash;
    private final Map<String, ConditionPlanState> states;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.task.ConditionPlanSnapshot$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConditionPlanSnapshot._childSerializers$_anonymous_();
        }
    }), null, null};

    public ConditionPlanSnapshot() {
        this((Map) null, (String) null, (ConditionPlanVersion) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, ConditionPlanState$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConditionPlanSnapshot copy$default(ConditionPlanSnapshot conditionPlanSnapshot, Map map, String str, ConditionPlanVersion conditionPlanVersion, int i, Object obj) {
        if ((i & 1) != 0) {
            map = conditionPlanSnapshot.states;
        }
        if ((i & 2) != 0) {
            str = conditionPlanSnapshot.primaryHash;
        }
        if ((i & 4) != 0) {
            conditionPlanVersion = conditionPlanSnapshot.previous;
        }
        return conditionPlanSnapshot.copy(map, str, conditionPlanVersion);
    }

    public final Map<String, ConditionPlanState> component1() {
        return this.states;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryHash() {
        return this.primaryHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ConditionPlanVersion getPrevious() {
        return this.previous;
    }

    public final ConditionPlanSnapshot copy(Map<String, ConditionPlanState> states, String primaryHash, ConditionPlanVersion previous) {
        Intrinsics.checkNotNullParameter(states, "states");
        return new ConditionPlanSnapshot(states, primaryHash, previous);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConditionPlanSnapshot)) {
            return false;
        }
        ConditionPlanSnapshot conditionPlanSnapshot = (ConditionPlanSnapshot) other;
        return Intrinsics.areEqual(this.states, conditionPlanSnapshot.states) && Intrinsics.areEqual(this.primaryHash, conditionPlanSnapshot.primaryHash) && Intrinsics.areEqual(this.previous, conditionPlanSnapshot.previous);
    }

    public int hashCode() {
        int iHashCode = this.states.hashCode() * 31;
        String str = this.primaryHash;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ConditionPlanVersion conditionPlanVersion = this.previous;
        return iHashCode2 + (conditionPlanVersion != null ? conditionPlanVersion.hashCode() : 0);
    }

    public String toString() {
        return "ConditionPlanSnapshot(states=" + this.states + ", primaryHash=" + this.primaryHash + ", previous=" + this.previous + ")";
    }

    /* JADX INFO: compiled from: FileTriggerStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/task/ConditionPlanSnapshot$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/task/ConditionPlanSnapshot;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ConditionPlanSnapshot> serializer() {
            return ConditionPlanSnapshot$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ConditionPlanSnapshot(int i, Map map, String str, ConditionPlanVersion conditionPlanVersion, SerializationConstructorMarker serializationConstructorMarker) {
        this.states = (i & 1) == 0 ? MapsKt.emptyMap() : map;
        if ((i & 2) == 0) {
            this.primaryHash = null;
        } else {
            this.primaryHash = str;
        }
        if ((i & 4) == 0) {
            this.previous = null;
        } else {
            this.previous = conditionPlanVersion;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(ConditionPlanSnapshot self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.states, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.states);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.primaryHash != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.primaryHash);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.previous == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, ConditionPlanVersion$$serializer.INSTANCE, self.previous);
    }

    public ConditionPlanSnapshot(Map<String, ConditionPlanState> states, String str, ConditionPlanVersion conditionPlanVersion) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.states = states;
        this.primaryHash = str;
        this.previous = conditionPlanVersion;
    }

    public /* synthetic */ ConditionPlanSnapshot(Map map, String str, ConditionPlanVersion conditionPlanVersion, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : conditionPlanVersion);
    }

    public final Map<String, ConditionPlanState> getStates() {
        return this.states;
    }

    public final String getPrimaryHash() {
        return this.primaryHash;
    }

    public final ConditionPlanVersion getPrevious() {
        return this.previous;
    }

    public final Map<String, ConditionPlanState> forPrimary(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        String str = this.primaryHash;
        if (str == null || Intrinsics.areEqual(str, hash)) {
            return this.states;
        }
        ConditionPlanVersion conditionPlanVersion = this.previous;
        return Intrinsics.areEqual(conditionPlanVersion != null ? conditionPlanVersion.getPrimaryHash() : null, hash) ? this.previous.getStates() : MapsKt.emptyMap();
    }
}
