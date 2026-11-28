package com.wangzan101.mika.workflow;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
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

/* JADX INFO: compiled from: WorkflowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000eHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/wangzan101/mika/workflow/StepAttempt;", "", "id", "", TerminalActivity.EXTRA_CONVERSATION, "phase", "Lcom/wangzan101/mika/workflow/AttemptPhase;", "result", "problem", "manual", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/workflow/AttemptPhase;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/workflow/AttemptPhase;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getConversationId", "getPhase", "()Lcom/wangzan101/mika/workflow/AttemptPhase;", "getResult", "getProblem", "getManual", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class StepAttempt {
    public static final int $stable = 0;
    private final String conversationId;
    private final String id;
    private final boolean manual;
    private final AttemptPhase phase;
    private final String problem;
    private final String result;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.workflow.StepAttempt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepAttempt._childSerializers$_anonymous_();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AttemptPhase.INSTANCE.serializer();
    }

    public static /* synthetic */ StepAttempt copy$default(StepAttempt stepAttempt, String str, String str2, AttemptPhase attemptPhase, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stepAttempt.id;
        }
        if ((i & 2) != 0) {
            str2 = stepAttempt.conversationId;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            attemptPhase = stepAttempt.phase;
        }
        AttemptPhase attemptPhase2 = attemptPhase;
        if ((i & 8) != 0) {
            str3 = stepAttempt.result;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = stepAttempt.problem;
        }
        String str7 = str4;
        if ((i & 32) != 0) {
            z = stepAttempt.manual;
        }
        return stepAttempt.copy(str, str5, attemptPhase2, str6, str7, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AttemptPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProblem() {
        return this.problem;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getManual() {
        return this.manual;
    }

    public final StepAttempt copy(String id, String conversationId, AttemptPhase phase, String result, String problem, boolean manual) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(problem, "problem");
        return new StepAttempt(id, conversationId, phase, result, problem, manual);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepAttempt)) {
            return false;
        }
        StepAttempt stepAttempt = (StepAttempt) other;
        return Intrinsics.areEqual(this.id, stepAttempt.id) && Intrinsics.areEqual(this.conversationId, stepAttempt.conversationId) && this.phase == stepAttempt.phase && Intrinsics.areEqual(this.result, stepAttempt.result) && Intrinsics.areEqual(this.problem, stepAttempt.problem) && this.manual == stepAttempt.manual;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.phase.hashCode()) * 31) + this.result.hashCode()) * 31) + this.problem.hashCode()) * 31) + Boolean.hashCode(this.manual);
    }

    public String toString() {
        return "StepAttempt(id=" + this.id + ", conversationId=" + this.conversationId + ", phase=" + this.phase + ", result=" + this.result + ", problem=" + this.problem + ", manual=" + this.manual + ")";
    }

    /* JADX INFO: compiled from: WorkflowStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/workflow/StepAttempt$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/workflow/StepAttempt;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<StepAttempt> serializer() {
            return StepAttempt$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ StepAttempt(int i, String str, String str2, AttemptPhase attemptPhase, String str3, String str4, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, StepAttempt$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.conversationId = str2;
        this.phase = attemptPhase;
        if ((i & 8) == 0) {
            this.result = "";
        } else {
            this.result = str3;
        }
        if ((i & 16) == 0) {
            this.problem = "";
        } else {
            this.problem = str4;
        }
        if ((i & 32) == 0) {
            this.manual = false;
        } else {
            this.manual = z;
        }
    }

    public StepAttempt(String id, String conversationId, AttemptPhase phase, String result, String problem, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(problem, "problem");
        this.id = id;
        this.conversationId = conversationId;
        this.phase = phase;
        this.result = result;
        this.problem = problem;
        this.manual = z;
    }

    public /* synthetic */ StepAttempt(String str, String str2, AttemptPhase attemptPhase, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, attemptPhase, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? false : z);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(StepAttempt self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.conversationId);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.phase);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.result, "")) {
            output.encodeStringElement(serialDesc, 3, self.result);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.problem, "")) {
            output.encodeStringElement(serialDesc, 4, self.problem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.manual) {
            output.encodeBooleanElement(serialDesc, 5, self.manual);
        }
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getId() {
        return this.id;
    }

    public final AttemptPhase getPhase() {
        return this.phase;
    }

    public final boolean getManual() {
        return this.manual;
    }

    public final String getProblem() {
        return this.problem;
    }

    public final String getResult() {
        return this.result;
    }
}
