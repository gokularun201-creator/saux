package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TurnPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J$\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005J\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0018J\u000e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0018J\u0006\u0010!\u001a\u00020\u000fJ\u001a\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&J0\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00052\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b0+R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/core/agent/TurnPolicy;", "", "<init>", "()V", "PROGRESS_CHECKS", "", "", "PROGRESS_CHECK_MIN_STEPS", "", "FINAL_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "getFINAL_VERBS", "()Ljava/util/Set;", "beforeStep", "Lcom/wangzan101/mika/core/agent/Notice;", "s", "Lcom/wangzan101/mika/core/agent/TurnSnapshot;", "afterEmpty", "already", "", "truncated", "unconfirmed", "gaps", "", "objections", "language", "m", "Lcom/wangzan101/mika/core/agent/ReplyLanguage$Mismatch;", "leakedToolCall", "tool", "followUp", "what", "finalTurn", "closeout", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/core/agent/Closeout;", NotificationCompat.CATEGORY_PROGRESS, "Lcom/wangzan101/mika/core/agent/RunProgress$Task;", "finalTools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "specs", "verbOf", "Lkotlin/Function1;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TurnPolicy {
    private static final int PROGRESS_CHECK_MIN_STEPS = 10;
    public static final TurnPolicy INSTANCE = new TurnPolicy();
    private static final List<Double> PROGRESS_CHECKS = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.5d), Double.valueOf(0.75d)});
    private static final Set<Verb> FINAL_VERBS = SetsKt.setOf(Verb.EndNotDone);

    /* JADX INFO: compiled from: TurnPolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Closeout.values().length];
            try {
                iArr[Closeout.StepLimit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Closeout.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Closeout.NoNewData.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TurnPolicy() {
    }

    public final Set<Verb> getFINAL_VERBS() {
        return FINAL_VERBS;
    }

    public final Notice beforeStep(TurnSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getMaxSteps() < 10) {
            return null;
        }
        int step = s.getStep() - 1;
        List<Double> list = PROGRESS_CHECKS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((int) (((double) s.getMaxSteps()) * ((Number) it.next()).doubleValue())) == step) {
                return new Notice(Feedback.INSTANCE.get("progress_source"), Feedback.INSTANCE.format("progress_check", TuplesKt.to("used", Integer.valueOf(step)), TuplesKt.to("max", Integer.valueOf(s.getMaxSteps())), TuplesKt.to("answer_or_failure", TurnPolicyKt.getANSWER_OR_FAILURE())));
            }
        }
        return null;
    }

    public final Notice afterEmpty(boolean already, boolean truncated) {
        if (already) {
            return null;
        }
        return new Notice(Feedback.INSTANCE.get("nudge_source"), Feedback.INSTANCE.get(truncated ? "truncated_reply" : "empty_reply"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Notice unconfirmed$default(TurnPolicy turnPolicy, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return turnPolicy.unconfirmed(list, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence unconfirmed$lambda$3$lambda$2(String g) {
        Intrinsics.checkNotNullParameter(g, "g");
        return "- " + g;
    }

    public final Notice unconfirmed(List<String> gaps, List<String> objections) {
        List<String> gaps2 = gaps;
        List<String> objections2 = objections;
        Intrinsics.checkNotNullParameter(gaps2, "gaps");
        Intrinsics.checkNotNullParameter(objections2, "objections");
        String[] strArr = new String[2];
        if (gaps2.isEmpty()) {
            gaps2 = null;
        }
        strArr[0] = gaps2 != null ? Feedback.INSTANCE.format("unconfirmed_gaps", TuplesKt.to("items", CollectionsKt.joinToString$default(gaps2, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.TurnPolicy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TurnPolicy.unconfirmed$lambda$3$lambda$2((String) obj);
            }
        }, 30, null))) : null;
        if (objections2.isEmpty()) {
            objections2 = null;
        }
        strArr[1] = objections2 != null ? Feedback.INSTANCE.format("unconfirmed_objection", TuplesKt.to("reasons", CollectionsKt.joinToString$default(objections2, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.TurnPolicy$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TurnPolicy.unconfirmed$lambda$6$lambda$5((String) obj);
            }
        }, 30, null))) : null;
        return new Notice(Feedback.INSTANCE.get("unconfirmed_source"), Feedback.INSTANCE.format("unconfirmed_nudge", TuplesKt.to("findings", CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence unconfirmed$lambda$6$lambda$5(String o) {
        Intrinsics.checkNotNullParameter(o, "o");
        return "- " + o;
    }

    public final Notice language(ReplyLanguage.Mismatch m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return new Notice(Feedback.INSTANCE.get("language_source"), Feedback.INSTANCE.format("language_nudge", TuplesKt.to(TaskService.EXTRA_ANSWER, m.getAnswer().getDisplay()), TuplesKt.to("user", m.getUser().getDisplay())));
    }

    public final Notice leakedToolCall(String tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        return new Notice(Feedback.INSTANCE.get("leaked_call_source"), Feedback.INSTANCE.format("leaked_call_nudge", TuplesKt.to("tool", tool)));
    }

    public final Notice followUp(String what) {
        Intrinsics.checkNotNullParameter(what, "what");
        return new Notice(Feedback.INSTANCE.get("followup_source"), Feedback.INSTANCE.format("followup_nudge", TuplesKt.to("what", what)));
    }

    public final Notice finalTurn() {
        return new Notice(Feedback.INSTANCE.get("final_source"), Feedback.INSTANCE.get("final_turn"));
    }

    public static /* synthetic */ Notice closeout$default(TurnPolicy turnPolicy, Closeout closeout, RunProgress.Task task, int i, Object obj) {
        if ((i & 2) != 0) {
            task = null;
        }
        return turnPolicy.closeout(closeout, task);
    }

    public final Notice closeout(Closeout reason, RunProgress.Task progress) {
        String display;
        Intrinsics.checkNotNullParameter(reason, "reason");
        String str = null;
        if (progress != null && (display = progress.getDisplay()) != null) {
            if (StringsKt.isBlank(display)) {
                display = null;
            }
            if (display != null) {
                str = "\nLatest confirmed progress: " + display;
            }
        }
        if (str == null) {
            str = "";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i == 1) {
            return finalTurn();
        }
        if (i == 2) {
            return new Notice(Feedback.INSTANCE.get("closeout_source"), Feedback.INSTANCE.format("completed_closeout", TuplesKt.to(NotificationCompat.CATEGORY_PROGRESS, str)));
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return new Notice(Feedback.INSTANCE.get("closeout_source"), Feedback.INSTANCE.format("no_new_data_closeout", TuplesKt.to("count", 3), TuplesKt.to(NotificationCompat.CATEGORY_PROGRESS, str)));
    }

    public final List<ToolSpec> finalTools(List<ToolSpec> specs, Function1<? super String, ? extends Verb> verbOf) {
        Intrinsics.checkNotNullParameter(specs, "specs");
        Intrinsics.checkNotNullParameter(verbOf, "verbOf");
        ArrayList arrayList = new ArrayList();
        for (Object obj : specs) {
            if (CollectionsKt.contains(FINAL_VERBS, verbOf.invoke(((ToolSpec) obj).getName()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
