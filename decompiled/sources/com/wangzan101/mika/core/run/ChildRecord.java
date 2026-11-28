package com.wangzan101.mika.core.run;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JG\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u000eHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/run/ChildRecord;", "", "id", "", "parentId", "phase", "Lcom/wangzan101/mika/core/run/ChildPhase;", "result", "atMs", "", TaskService.EXTRA_GOAL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/run/ChildPhase;Ljava/lang/String;JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/run/ChildPhase;Ljava/lang/String;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getParentId", "getPhase", "()Lcom/wangzan101/mika/core/run/ChildPhase;", "getResult", "getAtMs", "()J", "getGoal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ChildRecord {
    private final long atMs;
    private final String goal;
    private final String id;
    private final String parentId;
    private final ChildPhase phase;
    private final String result;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.run.ChildRecord$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChildRecord._childSerializers$_anonymous_();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ChildPhase.INSTANCE.serializer();
    }

    public static /* synthetic */ ChildRecord copy$default(ChildRecord childRecord, String str, String str2, ChildPhase childPhase, String str3, long j, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = childRecord.id;
        }
        if ((i & 2) != 0) {
            str2 = childRecord.parentId;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            childPhase = childRecord.phase;
        }
        ChildPhase childPhase2 = childPhase;
        if ((i & 8) != 0) {
            str3 = childRecord.result;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            j = childRecord.atMs;
        }
        long j2 = j;
        if ((i & 32) != 0) {
            str4 = childRecord.goal;
        }
        return childRecord.copy(str, str5, childPhase2, str6, j2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChildPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final ChildRecord copy(String id, String parentId, ChildPhase phase, String result, long atMs, String goal) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(goal, "goal");
        return new ChildRecord(id, parentId, phase, result, atMs, goal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildRecord)) {
            return false;
        }
        ChildRecord childRecord = (ChildRecord) other;
        return Intrinsics.areEqual(this.id, childRecord.id) && Intrinsics.areEqual(this.parentId, childRecord.parentId) && this.phase == childRecord.phase && Intrinsics.areEqual(this.result, childRecord.result) && this.atMs == childRecord.atMs && Intrinsics.areEqual(this.goal, childRecord.goal);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.parentId.hashCode()) * 31) + this.phase.hashCode()) * 31;
        String str = this.result;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.atMs)) * 31) + this.goal.hashCode();
    }

    public String toString() {
        return "ChildRecord(id=" + this.id + ", parentId=" + this.parentId + ", phase=" + this.phase + ", result=" + this.result + ", atMs=" + this.atMs + ", goal=" + this.goal + ")";
    }

    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/run/ChildRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/run/ChildRecord;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ChildRecord> serializer() {
            return ChildRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ChildRecord(int i, String str, String str2, ChildPhase childPhase, String str3, long j, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (23 != (i & 23)) {
            PluginExceptionsKt.throwMissingFieldException(i, 23, ChildRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.parentId = str2;
        this.phase = childPhase;
        if ((i & 8) == 0) {
            this.result = null;
        } else {
            this.result = str3;
        }
        this.atMs = j;
        if ((i & 32) == 0) {
            this.goal = "";
        } else {
            this.goal = str4;
        }
    }

    public ChildRecord(String id, String parentId, ChildPhase phase, String str, long j, String goal) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(goal, "goal");
        this.id = id;
        this.parentId = parentId;
        this.phase = phase;
        this.result = str;
        this.atMs = j;
        this.goal = goal;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ChildRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.parentId);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.phase);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.result != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.result);
        }
        output.encodeLongElement(serialDesc, 4, self.atMs);
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && Intrinsics.areEqual(self.goal, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 5, self.goal);
    }

    public final String getId() {
        return this.id;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final ChildPhase getPhase() {
        return this.phase;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getResult() {
        return this.result;
    }

    public /* synthetic */ ChildRecord(String str, String str2, ChildPhase childPhase, String str3, long j, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, childPhase, (i & 8) != 0 ? null : str3, j, (i & 32) != 0 ? "" : str4);
    }

    public final String getGoal() {
        return this.goal;
    }
}
