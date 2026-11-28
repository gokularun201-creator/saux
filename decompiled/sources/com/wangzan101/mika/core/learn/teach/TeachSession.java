package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Iterator;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@ABg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012Bw\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u0010\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0014J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010&Jt\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0014HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "", "id", "", TaskService.EXTRA_GOAL, "phase", "Lcom/wangzan101/mika/core/learn/teach/TeachPhase;", "steps", "", "Lcom/wangzan101/mika/core/learn/teach/TeachStep;", "truncated", "", "draftId", "updatedAt", "", "acceptedName", "byModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/teach/TeachPhase;Ljava/util/List;ZLjava/lang/String;JLjava/lang/String;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/teach/TeachPhase;Ljava/util/List;ZLjava/lang/String;JLjava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getGoal", "getPhase", "()Lcom/wangzan101/mika/core/learn/teach/TeachPhase;", "getSteps", "()Ljava/util/List;", "getTruncated", "()Z", "getDraftId", "getUpdatedAt", "()J", "getAcceptedName", "getByModel", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "step", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/teach/TeachPhase;Ljava/util/List;ZLjava/lang/String;JLjava/lang/String;Ljava/lang/Boolean;)Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class TeachSession {
    private final String acceptedName;
    private final Boolean byModel;
    private final String draftId;
    private final String goal;
    private final String id;
    private final TeachPhase phase;
    private final List<TeachStep> steps;
    private final boolean truncated;
    private final long updatedAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.learn.teach.TeachSession$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TeachSession._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.learn.teach.TeachSession$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TeachSession._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TeachPhase.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(TeachStep$$serializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TeachPhase getPhase() {
        return this.phase;
    }

    public final List<TeachStep> component4() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDraftId() {
        return this.draftId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAcceptedName() {
        return this.acceptedName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getByModel() {
        return this.byModel;
    }

    public final TeachSession copy(String id, String goal, TeachPhase phase, List<TeachStep> steps, boolean truncated, String draftId, long updatedAt, String acceptedName, Boolean byModel) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(steps, "steps");
        return new TeachSession(id, goal, phase, steps, truncated, draftId, updatedAt, acceptedName, byModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachSession)) {
            return false;
        }
        TeachSession teachSession = (TeachSession) other;
        return Intrinsics.areEqual(this.id, teachSession.id) && Intrinsics.areEqual(this.goal, teachSession.goal) && this.phase == teachSession.phase && Intrinsics.areEqual(this.steps, teachSession.steps) && this.truncated == teachSession.truncated && Intrinsics.areEqual(this.draftId, teachSession.draftId) && this.updatedAt == teachSession.updatedAt && Intrinsics.areEqual(this.acceptedName, teachSession.acceptedName) && Intrinsics.areEqual(this.byModel, teachSession.byModel);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.phase.hashCode()) * 31) + this.steps.hashCode()) * 31) + Boolean.hashCode(this.truncated)) * 31;
        String str = this.draftId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str2 = this.acceptedName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.byModel;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "TeachSession(id=" + this.id + ", goal=" + this.goal + ", phase=" + this.phase + ", steps=" + this.steps + ", truncated=" + this.truncated + ", draftId=" + this.draftId + ", updatedAt=" + this.updatedAt + ", acceptedName=" + this.acceptedName + ", byModel=" + this.byModel + ")";
    }

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachSession$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TeachSession> serializer() {
            return TeachSession$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TeachSession(int i, String str, String str2, TeachPhase teachPhase, List list, boolean z, String str3, long j, String str4, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, TeachSession$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.goal = str2;
        this.phase = teachPhase;
        if ((i & 8) == 0) {
            this.steps = CollectionsKt.emptyList();
        } else {
            this.steps = list;
        }
        if ((i & 16) == 0) {
            this.truncated = false;
        } else {
            this.truncated = z;
        }
        if ((i & 32) == 0) {
            this.draftId = null;
        } else {
            this.draftId = str3;
        }
        if ((i & 64) == 0) {
            this.updatedAt = 0L;
        } else {
            this.updatedAt = j;
        }
        if ((i & 128) == 0) {
            this.acceptedName = null;
        } else {
            this.acceptedName = str4;
        }
        if ((i & 256) == 0) {
            this.byModel = null;
        } else {
            this.byModel = bool;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(TeachSession self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.goal);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.phase);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.steps, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.steps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.truncated) {
            output.encodeBooleanElement(serialDesc, 4, self.truncated);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.draftId != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.draftId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.updatedAt != 0) {
            output.encodeLongElement(serialDesc, 6, self.updatedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.acceptedName != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.acceptedName);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.byModel == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, BooleanSerializer.INSTANCE, self.byModel);
    }

    public TeachSession(String id, String goal, TeachPhase phase, List<TeachStep> steps, boolean z, String str, long j, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(steps, "steps");
        this.id = id;
        this.goal = goal;
        this.phase = phase;
        this.steps = steps;
        this.truncated = z;
        this.draftId = str;
        this.updatedAt = j;
        this.acceptedName = str2;
        this.byModel = bool;
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final TeachPhase getPhase() {
        return this.phase;
    }

    public /* synthetic */ TeachSession(String str, String str2, TeachPhase teachPhase, List list, boolean z, String str3, long j, String str4, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, teachPhase, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? 0L : j, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : bool);
    }

    public final List<TeachStep> getSteps() {
        return this.steps;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    public final String getDraftId() {
        return this.draftId;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getAcceptedName() {
        return this.acceptedName;
    }

    public final Boolean getByModel() {
        return this.byModel;
    }

    public final TeachStep step(int id) {
        Object next;
        Iterator<T> it = this.steps.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((TeachStep) next).getId() == id) {
                return (TeachStep) next;
            }
        }
        next = null;
        return (TeachStep) next;
    }
}
