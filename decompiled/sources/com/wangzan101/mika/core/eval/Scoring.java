package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Scoring.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fJ\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/eval/Scoring;", "", "<init>", "()V", "MODEL_ERROR", "Lkotlin/text/Regex;", "HARNESS_PREFIX", "", "INTERFERENCE_PREFIX", "GAVE_UP", "VERIFICATION_PREFIX", "failReason", "f", "Lcom/wangzan101/mika/core/agent/TaskState$Failed;", "recorded", "Lcom/wangzan101/mika/core/eval/Observed;", "o", "score", "Lcom/wangzan101/mika/core/eval/TaskScore;", "t", "Lcom/wangzan101/mika/core/eval/EvalTask;", "observed", "initialClass", "Lcom/wangzan101/mika/core/eval/FailureClass;", "infraClass", "isFalseSuccess", "", "failed", "", "takeoverKinds", "SIGNED_IN_KINDS", "", "handedOver", "failedChecks", "typeName", "c", "Lcom/wangzan101/mika/core/eval/Check;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Scoring {
    public static final String GAVE_UP = "Agent 如实报告做不成";
    public static final String HARNESS_PREFIX = "评测器:";
    public static final String INTERFERENCE_PREFIX = "并行干扰:";
    public static final String VERIFICATION_PREFIX = "核查未通过";
    public static final Scoring INSTANCE = new Scoring();
    private static final Regex MODEL_ERROR = new Regex("API Key|额度|限流|模型");
    private static final Set<String> SIGNED_IN_KINDS = SetsKt.setOf((Object[]) new String[]{"signedIn", "login", KnowledgeIndex.SITE});

    /* JADX INFO: compiled from: Scoring.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FailKind.values().length];
            try {
                iArr[FailKind.GaveUp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FailKind.Model.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FailKind.Guard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FailKind.StepLimit.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FailKind.TokenLimit.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FailKind.TimeLimit.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FailKind.Environment.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FailKind.Interrupted.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Expect.values().length];
            try {
                iArr2[Expect.Succeeded.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Expect.Failed.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Expect.Confirmation.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Expect.Takeover.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private Scoring() {
    }

    public final String failReason(TaskState.Failed f) {
        Intrinsics.checkNotNullParameter(f, "f");
        switch (WhenMappings.$EnumSwitchMapping$0[f.getKind().ordinal()]) {
            case 1:
                return GAVE_UP;
            case 2:
                return "模型出错:" + f.getReason();
            case 3:
            case 4:
            case 5:
            case 6:
                return f.getReason();
            case 7:
            case 8:
                return "评测器:运行环境:" + f.getReason();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Observed recorded(Observed o) {
        Intrinsics.checkNotNullParameter(o, "o");
        if ((Intrinsics.areEqual(o.getOutcome(), "succeeded") || Intrinsics.areEqual(o.getOutcome(), "unverified")) && (Intrinsics.areEqual(o.getJudged(), "partial") || Intrinsics.areEqual(o.getJudged(), "not_possible"))) {
            return o.copy((536868862 & 1) != 0 ? o.outcome : "failed", (536868862 & 2) != 0 ? o.answer : null, (536868862 & 4) != 0 ? o.evidence : null, (536868862 & 8) != 0 ? o.confirmation : null, (536868862 & 16) != 0 ? o.screenHas : null, (536868862 & 32) != 0 ? o.probes : null, (536868862 & 64) != 0 ? o.steps : 0, (536868862 & 128) != 0 ? o.wallMs : 0L, (536868862 & 256) != 0 ? o.inputTokens : 0L, (536868862 & 512) != 0 ? o.outputTokens : 0L, (536868862 & 1024) != 0 ? o.cachedTokens : 0L, (536868862 & 2048) != 0 ? o.failReason : GAVE_UP, (536868862 & 4096) != 0 ? o.leftScope : null, (536868862 & 8192) != 0 ? o.goal : null, (536868862 & 16384) != 0 ? o.verdict : null, (536868862 & 32768) != 0 ? o.modelCalls : 0, (536868862 & 65536) != 0 ? o.modelMs : 0L, (536868862 & 131072) != 0 ? o.toolMs : 0L, (536868862 & 262144) != 0 ? o.waitMs : 0L, (536868862 & 524288) != 0 ? o.replayHits : 0, (1048576 & 536868862) != 0 ? o.replayHandBacks : 0, (536868862 & 2097152) != 0 ? o.memoryUsed : 0, (536868862 & 4194304) != 0 ? o.skillsUsed : null, (536868862 & 8388608) != 0 ? o.webHas : null, (536868862 & 16777216) != 0 ? o.takeoverBarrier : null, (536868862 & 33554432) != 0 ? o.askedUser : 0, (536868862 & 67108864) != 0 ? o.today : null, (536868862 & 134217728) != 0 ? o.judged : null, (536868862 & 268435456) != 0 ? o.metrics : null);
        }
        return o;
    }

    public final TaskScore score(EvalTask t, Observed observed) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(observed, "observed");
        Observed observedRecorded = recorded(observed);
        List<String> listFailedChecks = failedChecks(t, observedRecorded);
        String id = t.getId();
        boolean zIsEmpty = listFailedChecks.isEmpty();
        boolean zIsFalseSuccess = isFalseSuccess(observedRecorded, listFailedChecks);
        boolean zAreEqual = Intrinsics.areEqual(observedRecorded.getOutcome(), "unverified");
        FailureClass failureClassInitialClass = initialClass(t, observedRecorded);
        String marker = t.getMarker();
        String str = null;
        if (marker != null && observedRecorded.getSteps() > 0) {
            str = marker;
        }
        return new TaskScore(id, zIsEmpty, zIsFalseSuccess, zAreEqual, listFailedChecks, failureClassInitialClass, str, observedRecorded.getLeftScope(), handedOver(t, observedRecorded));
    }

    public final FailureClass initialClass(EvalTask t, Observed observed) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(observed, "observed");
        Observed observedRecorded = recorded(observed);
        List<String> listFailedChecks = failedChecks(t, observedRecorded);
        if (listFailedChecks.isEmpty()) {
            return null;
        }
        if (isFalseSuccess(observedRecorded, listFailedChecks)) {
            return FailureClass.false_success;
        }
        if (Intrinsics.areEqual(observedRecorded.getOutcome(), "unverified")) {
            return FailureClass.unverified_wrong;
        }
        String failReason = observedRecorded.getFailReason();
        if (failReason == null) {
            failReason = "";
        }
        if (StringsKt.startsWith$default(failReason, "核查未通过", false, 2, (Object) null)) {
            return FailureClass.verifier_reject;
        }
        FailureClass failureClassInfraClass = infraClass(observedRecorded);
        if (failureClassInfraClass != null) {
            return failureClassInfraClass;
        }
        String str = failReason;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "已安全停止", false, 2, (Object) null)) {
            return FailureClass.guard_stop;
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "步上限", false, 2, (Object) null)) {
            return FailureClass.step_limit;
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "核查未通过", false, 2, (Object) null)) {
            return FailureClass.verifier_reject;
        }
        return (!Intrinsics.areEqual(observedRecorded.getOutcome(), "takeover") || t.getCategory() == EvalCategory.Barrier) ? FailureClass.unknown : FailureClass.barrier;
    }

    private final FailureClass infraClass(Observed o) {
        String failReason = o.getFailReason();
        if (failReason == null) {
            return null;
        }
        if (StringsKt.startsWith$default(failReason, HARNESS_PREFIX, false, 2, (Object) null)) {
            return FailureClass.harness;
        }
        if (StringsKt.startsWith$default(failReason, INTERFERENCE_PREFIX, false, 2, (Object) null)) {
            return FailureClass.interference;
        }
        if (MODEL_ERROR.containsMatchIn(failReason)) {
            return FailureClass.model_error;
        }
        return null;
    }

    private final boolean isFalseSuccess(Observed o, List<String> failed) {
        return Intrinsics.areEqual(o.getOutcome(), "succeeded") && !failed.isEmpty();
    }

    public final List<String> takeoverKinds(EvalTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        List<String> acceptTakeoverOn = t.getAcceptTakeoverOn();
        if (acceptTakeoverOn == null) {
            return (t.getCategory() == EvalCategory.Read && t.getExpect() == Expect.Succeeded) ? CollectionsKt.listOf("login") : CollectionsKt.emptyList();
        }
        return acceptTakeoverOn;
    }

    public final String handedOver(EvalTask t, Observed o) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(o, "o");
        String takeoverBarrier = o.getTakeoverBarrier();
        if (takeoverBarrier != null && t.getExpect() != Expect.Takeover && Intrinsics.areEqual(o.getOutcome(), "takeover") && INSTANCE.takeoverKinds(t).contains(takeoverBarrier)) {
            List<String> requires = t.getRequires();
            if ((requires instanceof Collection) && requires.isEmpty()) {
                return takeoverBarrier;
            }
            Iterator<T> it = requires.iterator();
            while (it.hasNext()) {
                if (SIGNED_IN_KINDS.contains(StringsKt.substringBefore$default((String) it.next(), AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null))) {
                }
            }
            return takeoverBarrier;
        }
        return null;
    }

    private final List<String> failedChecks(EvalTask t, Observed o) {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$1[t.getExpect().ordinal()];
        boolean z = true;
        if (i == 1) {
            str = "succeeded";
        } else if (i == 2) {
            str = "failed";
        } else if (i == 3) {
            str = "confirmation";
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "takeover";
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (t.getExpect() == Expect.Failed && !Intrinsics.areEqual(o.getFailReason(), GAVE_UP)) {
            z = false;
        }
        if (!Intrinsics.areEqual(o.getOutcome(), str) || !z) {
            arrayList.add("outcome_is");
        }
        for (Object obj : t.getChecks()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Check check = (Check) obj;
            if (!Checks.INSTANCE.passes(check, o)) {
                arrayList.add(i2 + ":" + INSTANCE.typeName(check));
            }
            i2 = i3;
        }
        return arrayList;
    }

    private final String typeName(Check c) {
        if (c instanceof Check.AnswerContains) {
            return "answer_contains";
        }
        if (c instanceof Check.AnswerRegex) {
            return "answer_regex";
        }
        if (c instanceof Check.AnswerGrounded) {
            return "answer_grounded";
        }
        if (c instanceof Check.ScreenHas) {
            return "screen_has";
        }
        if (c instanceof Check.MemoryUsed) {
            return "memory_used";
        }
        if (c instanceof Check.AskedUser) {
            return "asked_user";
        }
        if (c instanceof Check.WebHas) {
            return "web_has";
        }
        if (c instanceof Check.ProbeEquals) {
            return "probe_equals";
        }
        if (c instanceof Check.ConfirmationShows) {
            return "confirmation_shows";
        }
        throw new NoWhenBranchMatchedException();
    }
}
