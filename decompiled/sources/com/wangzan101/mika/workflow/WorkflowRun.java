package com.wangzan101.mika.workflow;

import java.util.ArrayList;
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

/* JADX INFO: compiled from: WorkflowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002<=BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\f¢\u0006\u0004\b\u000e\u0010\u000fBa\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\fHÆ\u0003JQ\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\fHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0011HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u0016¨\u0006>"}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowRun;", "", "id", "", "template", "Lcom/wangzan101/mika/workflow/WorkflowTemplate;", "input", "createdAt", "", "phase", "Lcom/wangzan101/mika/workflow/WorkflowPhase;", "attempts", "", "Lcom/wangzan101/mika/workflow/StepAttempt;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/workflow/WorkflowTemplate;Ljava/lang/String;JLcom/wangzan101/mika/workflow/WorkflowPhase;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/wangzan101/mika/workflow/WorkflowTemplate;Ljava/lang/String;JLcom/wangzan101/mika/workflow/WorkflowPhase;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTemplate", "()Lcom/wangzan101/mika/workflow/WorkflowTemplate;", "getInput", "getCreatedAt", "()J", "getPhase", "()Lcom/wangzan101/mika/workflow/WorkflowPhase;", "getAttempts", "()Ljava/util/List;", "completed", "getCompleted", "()I", "current", "getCurrent", "()Lcom/wangzan101/mika/workflow/StepAttempt;", "result", "getResult", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WorkflowRun {
    private final List<List<StepAttempt>> attempts;
    private final long createdAt;
    private final String id;
    private final String input;
    private final WorkflowPhase phase;
    private final WorkflowTemplate template;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.workflow.WorkflowRun$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkflowRun._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.workflow.WorkflowRun$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkflowRun._childSerializers$_anonymous_$4();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return WorkflowPhase.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(new ArrayListSerializer(StepAttempt$$serializer.INSTANCE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkflowRun copy$default(WorkflowRun workflowRun, String str, WorkflowTemplate workflowTemplate, String str2, long j, WorkflowPhase workflowPhase, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workflowRun.id;
        }
        if ((i & 2) != 0) {
            workflowTemplate = workflowRun.template;
        }
        WorkflowTemplate workflowTemplate2 = workflowTemplate;
        if ((i & 4) != 0) {
            str2 = workflowRun.input;
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            j = workflowRun.createdAt;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            workflowPhase = workflowRun.phase;
        }
        WorkflowPhase workflowPhase2 = workflowPhase;
        if ((i & 32) != 0) {
            list = workflowRun.attempts;
        }
        return workflowRun.copy(str, workflowTemplate2, str3, j2, workflowPhase2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkflowTemplate getTemplate() {
        return this.template;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WorkflowPhase getPhase() {
        return this.phase;
    }

    public final List<List<StepAttempt>> component6() {
        return this.attempts;
    }

    public final WorkflowRun copy(String id, WorkflowTemplate template, String input, long createdAt, WorkflowPhase phase, List<? extends List<StepAttempt>> attempts) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(attempts, "attempts");
        return new WorkflowRun(id, template, input, createdAt, phase, attempts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkflowRun)) {
            return false;
        }
        WorkflowRun workflowRun = (WorkflowRun) other;
        return Intrinsics.areEqual(this.id, workflowRun.id) && Intrinsics.areEqual(this.template, workflowRun.template) && Intrinsics.areEqual(this.input, workflowRun.input) && this.createdAt == workflowRun.createdAt && this.phase == workflowRun.phase && Intrinsics.areEqual(this.attempts, workflowRun.attempts);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.template.hashCode()) * 31) + this.input.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + this.phase.hashCode()) * 31) + this.attempts.hashCode();
    }

    public String toString() {
        return "WorkflowRun(id=" + this.id + ", template=" + this.template + ", input=" + this.input + ", createdAt=" + this.createdAt + ", phase=" + this.phase + ", attempts=" + this.attempts + ")";
    }

    /* JADX INFO: compiled from: WorkflowStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowRun$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/workflow/WorkflowRun;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WorkflowRun> serializer() {
            return WorkflowRun$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkflowRun(int i, String str, WorkflowTemplate workflowTemplate, String str2, long j, WorkflowPhase workflowPhase, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, WorkflowRun$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.template = workflowTemplate;
        this.input = str2;
        this.createdAt = j;
        if ((i & 16) == 0) {
            this.phase = WorkflowPhase.Active;
        } else {
            this.phase = workflowPhase;
        }
        if ((i & 32) != 0) {
            this.attempts = list;
            return;
        }
        List<WorkflowStep> steps = workflowTemplate.getSteps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
        for (WorkflowStep workflowStep : steps) {
            arrayList.add(CollectionsKt.emptyList());
        }
        this.attempts = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkflowRun(String id, WorkflowTemplate template, String input, long j, WorkflowPhase phase, List<? extends List<StepAttempt>> attempts) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(attempts, "attempts");
        this.id = id;
        this.template = template;
        this.input = input;
        this.createdAt = j;
        this.phase = phase;
        this.attempts = attempts;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(WorkflowRun self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, WorkflowTemplate$$serializer.INSTANCE, self.template);
        output.encodeStringElement(serialDesc, 2, self.input);
        output.encodeLongElement(serialDesc, 3, self.createdAt);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.phase != WorkflowPhase.Active) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.phase);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5)) {
            List<List<StepAttempt>> list = self.attempts;
            List<WorkflowStep> steps = self.template.getSteps();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
            for (WorkflowStep workflowStep : steps) {
                arrayList.add(CollectionsKt.emptyList());
            }
            if (Intrinsics.areEqual(list, arrayList)) {
                return;
            }
        }
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.attempts);
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInput() {
        return this.input;
    }

    public final WorkflowTemplate getTemplate() {
        return this.template;
    }

    public /* synthetic */ WorkflowRun(String str, WorkflowTemplate workflowTemplate, String str2, long j, WorkflowPhase workflowPhase, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        WorkflowPhase workflowPhase2 = (i & 16) != 0 ? WorkflowPhase.Active : workflowPhase;
        if ((i & 32) != 0) {
            List<WorkflowStep> steps = workflowTemplate.getSteps();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
            for (WorkflowStep workflowStep : steps) {
                arrayList.add(CollectionsKt.emptyList());
            }
            list2 = arrayList;
        } else {
            list2 = list;
        }
        this(str, workflowTemplate, str2, j, workflowPhase2, list2);
    }

    public final WorkflowPhase getPhase() {
        return this.phase;
    }

    public final List<List<StepAttempt>> getAttempts() {
        return this.attempts;
    }

    public final int getCompleted() {
        List<List<StepAttempt>> list = this.attempts;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            StepAttempt stepAttempt = (StepAttempt) CollectionsKt.lastOrNull((List) obj);
            if ((stepAttempt != null ? stepAttempt.getPhase() : null) != AttemptPhase.Done) {
                break;
            }
            arrayList.add(obj);
        }
        return arrayList.size();
    }

    public final StepAttempt getCurrent() {
        List list = (List) CollectionsKt.getOrNull(this.attempts, getCompleted());
        if (list != null) {
            return (StepAttempt) CollectionsKt.lastOrNull(list);
        }
        return null;
    }

    public final String getResult() {
        return this.phase == WorkflowPhase.Completed ? ((StepAttempt) CollectionsKt.last((List) CollectionsKt.last((List) this.attempts))).getResult() : "";
    }
}
