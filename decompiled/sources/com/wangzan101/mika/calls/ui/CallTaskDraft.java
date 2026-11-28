package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CallTaskScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0001\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010%\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(J\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050*R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR+\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR+\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\nR/\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\f\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/calls/ui/CallTaskDraft;", "", "<init>", "()V", "<set-?>", "", "number", "getNumber", "()Ljava/lang/String;", "setNumber", "(Ljava/lang/String;)V", "number$delegate", "Landroidx/compose/runtime/MutableState;", TaskService.EXTRA_GOAL, "getGoal", "setGoal", "goal$delegate", "questions", "getQuestions", "setQuestions", "questions$delegate", "context", "getContext", "setContext", "context$delegate", "constraints", "getConstraints", "setConstraints", "constraints$delegate", "simOverride", "getSimOverride", "setSimOverride", "simOverride$delegate", "hasContent", "", "getHasContent", "()Z", "fill", "", TaskService.EXTRA_BRIEF, "Lcom/wangzan101/mika/calls/CallTaskBrief;", "snapshotFields", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallTaskDraft {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<CallTaskDraft, Object> Saver = ListSaverKt.listSaver(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallTaskDraft$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return CallTaskDraft.Saver$lambda$0((SaverScope) obj, (CallTaskDraft) obj2);
        }
    }, new Function1() { // from class: com.wangzan101.mika.calls.ui.CallTaskDraft$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CallTaskDraft.Saver$lambda$4((List) obj);
        }
    });

    /* JADX INFO: renamed from: number$delegate, reason: from kotlin metadata */
    private final MutableState number = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: goal$delegate, reason: from kotlin metadata */
    private final MutableState goal = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: questions$delegate, reason: from kotlin metadata */
    private final MutableState questions = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    private final MutableState context = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: constraints$delegate, reason: from kotlin metadata */
    private final MutableState constraints = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: simOverride$delegate, reason: from kotlin metadata */
    private final MutableState simOverride = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX WARN: Multi-variable type inference failed */
    public final String getNumber() {
        return (String) this.number.getValue();
    }

    public final void setNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.number.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getGoal() {
        return (String) this.goal.getValue();
    }

    public final void setGoal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.goal.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getQuestions() {
        return (String) this.questions.getValue();
    }

    public final void setQuestions(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questions.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getContext() {
        return (String) this.context.getValue();
    }

    public final void setContext(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.context.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getConstraints() {
        return (String) this.constraints.getValue();
    }

    public final void setConstraints(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.constraints.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSimOverride() {
        return (String) this.simOverride.getValue();
    }

    public final void setSimOverride(String str) {
        this.simOverride.setValue(str);
    }

    public final boolean getHasContent() {
        return (StringsKt.isBlank(getNumber()) && StringsKt.isBlank(getGoal()) && StringsKt.isBlank(getQuestions()) && StringsKt.isBlank(getContext()) && StringsKt.isBlank(getConstraints())) ? false : true;
    }

    public final void fill(String number, CallTaskBrief brief) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(brief, "brief");
        setNumber(number);
        setGoal(brief.getGoal());
        setQuestions(CollectionsKt.joinToString$default(brief.getQuestions(), StringUtils.LF, null, null, 0, null, null, 62, null));
        setContext(brief.getContext());
        setConstraints(brief.getConstraints());
        setSimOverride(null);
    }

    public final List<String> snapshotFields() {
        String[] strArr = new String[6];
        strArr[0] = getNumber();
        strArr[1] = getGoal();
        strArr[2] = getQuestions();
        strArr[3] = getContext();
        strArr[4] = getConstraints();
        String simOverride = getSimOverride();
        if (simOverride == null) {
            simOverride = "";
        }
        strArr[5] = simOverride;
        return CollectionsKt.listOf((Object[]) strArr);
    }

    /* JADX INFO: compiled from: CallTaskScreen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/calls/ui/CallTaskDraft$Companion;", "", "<init>", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Lcom/wangzan101/mika/calls/ui/CallTaskDraft;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Saver<CallTaskDraft, Object> getSaver() {
            return CallTaskDraft.Saver;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Saver$lambda$0(SaverScope listSaver, CallTaskDraft draft) {
        Intrinsics.checkNotNullParameter(listSaver, "$this$listSaver");
        Intrinsics.checkNotNullParameter(draft, "draft");
        String[] strArr = new String[6];
        strArr[0] = draft.getNumber();
        strArr[1] = draft.getGoal();
        strArr[2] = draft.getQuestions();
        strArr[3] = draft.getContext();
        strArr[4] = draft.getConstraints();
        String simOverride = draft.getSimOverride();
        if (simOverride == null) {
            simOverride = "";
        }
        strArr[5] = simOverride;
        return CollectionsKt.listOf((Object[]) strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallTaskDraft Saver$lambda$4(List fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        if (fields.size() != 6) {
            fields = null;
        }
        if (fields == null) {
            return null;
        }
        CallTaskDraft callTaskDraft = new CallTaskDraft();
        callTaskDraft.setNumber((String) fields.get(0));
        callTaskDraft.setGoal((String) fields.get(1));
        callTaskDraft.setQuestions((String) fields.get(2));
        callTaskDraft.setContext((String) fields.get(3));
        callTaskDraft.setConstraints((String) fields.get(4));
        Object obj = fields.get(5);
        callTaskDraft.setSimOverride((String) (Boolean.valueOf(((String) obj).length() > 0).booleanValue() ? obj : null));
        return callTaskDraft;
    }
}
