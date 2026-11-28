package com.wangzan101.mika.calls;

import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: CallTaskBrief.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002()B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBI\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0006\u0010\u0015\u001a\u00020\u0000J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/calls/CallTaskBrief;", "", TaskService.EXTRA_GOAL, "", "questions", "", "context", "constraints", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGoal", "()Ljava/lang/String;", "getQuestions", "()Ljava/util/List;", "getContext", "getConstraints", "validatedSnapshot", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "Companion", "$serializer", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class CallTaskBrief {
    public static final int MAX_CONSTRAINT_CHARS = 600;
    public static final int MAX_CONTEXT_CHARS = 1000;
    public static final int MAX_GOAL_CHARS = 400;
    public static final int MAX_QUESTIONS = 8;
    public static final int MAX_QUESTION_CHARS = 200;
    private final String constraints;
    private final String context;
    private final String goal;
    private final List<String> questions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallTaskBrief$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallTaskBrief._childSerializers$_anonymous_();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CallTaskBrief copy$default(CallTaskBrief callTaskBrief, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callTaskBrief.goal;
        }
        if ((i & 2) != 0) {
            list = callTaskBrief.questions;
        }
        if ((i & 4) != 0) {
            str2 = callTaskBrief.context;
        }
        if ((i & 8) != 0) {
            str3 = callTaskBrief.constraints;
        }
        return callTaskBrief.copy(str, list, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final List<String> component2() {
        return this.questions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConstraints() {
        return this.constraints;
    }

    public final CallTaskBrief copy(String goal, List<String> questions, String context, String constraints) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return new CallTaskBrief(goal, questions, context, constraints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallTaskBrief)) {
            return false;
        }
        CallTaskBrief callTaskBrief = (CallTaskBrief) other;
        return Intrinsics.areEqual(this.goal, callTaskBrief.goal) && Intrinsics.areEqual(this.questions, callTaskBrief.questions) && Intrinsics.areEqual(this.context, callTaskBrief.context) && Intrinsics.areEqual(this.constraints, callTaskBrief.constraints);
    }

    public int hashCode() {
        return (((((this.goal.hashCode() * 31) + this.questions.hashCode()) * 31) + this.context.hashCode()) * 31) + this.constraints.hashCode();
    }

    public /* synthetic */ CallTaskBrief(int i, String str, List list, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, CallTaskBrief$$serializer.INSTANCE.getDescriptor());
        }
        this.goal = str;
        if ((i & 2) == 0) {
            this.questions = CollectionsKt.emptyList();
        } else {
            this.questions = list;
        }
        if ((i & 4) == 0) {
            this.context = "";
        } else {
            this.context = str2;
        }
        if ((i & 8) == 0) {
            this.constraints = "";
        } else {
            this.constraints = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(CallTaskBrief self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.goal);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.questions, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.questions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.context, "")) {
            output.encodeStringElement(serialDesc, 2, self.context);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.constraints, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 3, self.constraints);
    }

    public CallTaskBrief(String goal, List<String> questions, String context, String constraints) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        this.goal = goal;
        this.questions = questions;
        this.context = context;
        this.constraints = constraints;
    }

    public final String getGoal() {
        return this.goal;
    }

    public /* synthetic */ CallTaskBrief(String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3);
    }

    public final List<String> getQuestions() {
        return this.questions;
    }

    public final String getContext() {
        return this.context;
    }

    public final String getConstraints() {
        return this.constraints;
    }

    public final CallTaskBrief validatedSnapshot() {
        String string = StringsKt.trim((CharSequence) this.goal).toString();
        String string2 = StringsKt.trim((CharSequence) this.context).toString();
        String string3 = StringsKt.trim((CharSequence) this.constraints).toString();
        int length = string.length();
        if (1 > length || length >= 401) {
            throw new IllegalArgumentException("本次目标需为 1–400 字".toString());
        }
        if (this.questions.size() > 8) {
            throw new IllegalArgumentException("本次最多可添加 8 项必问事项".toString());
        }
        List<String> list = this.questions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                int length2 = ((String) it2.next()).length();
                if (1 > length2 || length2 >= 201) {
                    throw new IllegalArgumentException("每项必问事项需为 1–200 字".toString());
                }
            }
        }
        if (string2.length() > 1000) {
            throw new IllegalArgumentException("本次背景最多 1000 字".toString());
        }
        if (string3.length() > 600) {
            throw new IllegalArgumentException("本次边界最多 600 字".toString());
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        return new CallTaskBrief(string, listUnmodifiableList, string2, string3);
    }

    public String toString() {
        return "CallTaskBrief(questions=" + this.questions.size() + ")";
    }

    /* JADX INFO: compiled from: CallTaskBrief.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/calls/CallTaskBrief$Companion;", "", "<init>", "()V", "MAX_GOAL_CHARS", "", "MAX_QUESTIONS", "MAX_QUESTION_CHARS", "MAX_CONTEXT_CHARS", "MAX_CONSTRAINT_CHARS", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CallTaskBrief> serializer() {
            return CallTaskBrief$$serializer.INSTANCE;
        }
    }
}
