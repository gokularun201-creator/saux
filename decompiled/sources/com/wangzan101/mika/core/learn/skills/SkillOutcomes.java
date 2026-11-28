package com.wangzan101.mika.core.learn.skills;

import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.LearnGate;
import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SkillOutcomes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0014\u001a\u00020\u0010J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillOutcomes;", "", "<init>", "()V", "KEEP", "", "WINDOW", "BAD_IN_WINDOW", "VERIFIER_REJECTED_MARK", "", "record", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "s", "r", "Lcom/wangzan101/mika/core/learn/skills/SkillResult;", "followed", "", "shouldSuspend", McpCategory.ALL, "", "lastFollowedRejected", "resultOf", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillOutcomes {
    private static final int BAD_IN_WINDOW = 2;
    public static final SkillOutcomes INSTANCE = new SkillOutcomes();
    public static final int KEEP = 5;
    public static final String VERIFIER_REJECTED_MARK = "核查未通过";
    private static final int WINDOW = 3;

    private SkillOutcomes() {
    }

    public final PersonalSkill record(PersonalSkill s, SkillResult r, boolean followed) {
        SkillStatus status;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(r, "r");
        List<String> listTakeLast = CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends String>) s.getOutcomes(), r.name()), 5);
        boolean zShouldSuspend = shouldSuspend(listTakeLast, followed && r == SkillResult.verifier_rejected);
        if (s.getStatus() == SkillStatus.trial && r == SkillResult.verified) {
            status = SkillStatus.active;
        } else if (zShouldSuspend) {
            status = SkillStatus.suspended;
        } else {
            status = s.getStatus();
        }
        return s.copy((507 & 1) != 0 ? s.name : null, (507 & 2) != 0 ? s.markdown : null, (507 & 4) != 0 ? s.status : status, (507 & 8) != 0 ? s.learnedFrom : null, (507 & 16) != 0 ? s.replacesDraftOf : null, (507 & 32) != 0 ? s.createdAt : 0L, (507 & 64) != 0 ? s.outcomes : listTakeLast, (507 & 128) != 0 ? s.baseHash : null, (507 & 256) != 0 ? s.source : null);
    }

    public final boolean shouldSuspend(List<String> all, boolean lastFollowedRejected) {
        int i;
        Intrinsics.checkNotNullParameter(all, "all");
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            if (!Intrinsics.areEqual((String) obj, "unreviewed")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!lastFollowedRejected) {
            List listTakeLast = CollectionsKt.takeLast(arrayList2, 3);
            if ((listTakeLast instanceof Collection) && listTakeLast.isEmpty()) {
                i = 0;
            } else {
                Iterator it = listTakeLast.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!Intrinsics.areEqual((String) it.next(), "verified") && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i < 2) {
                return false;
            }
        }
        return true;
    }

    public final SkillResult resultOf(TaskState end, RunOutcome outcome) {
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (end instanceof TaskState.Succeeded) {
            if (outcome == RunOutcome.Partial || outcome == RunOutcome.NotPossible) {
                return SkillResult.failed;
            }
            if (!((TaskState.Succeeded) end).getUnconfirmed().isEmpty()) {
                return SkillResult.verifier_rejected;
            }
            if (outcome == RunOutcome.Unknown) {
                return SkillResult.unreviewed;
            }
            return LearnGate.INSTANCE.done(end, outcome) ? SkillResult.verified : SkillResult.unverified;
        }
        if (!(end instanceof TaskState.Failed)) {
            return null;
        }
        TaskState.Failed failed = (TaskState.Failed) end;
        if (StringsKt.contains$default((CharSequence) failed.getReason(), (CharSequence) "核查未通过", false, 2, (Object) null)) {
            return SkillResult.verifier_rejected;
        }
        if (failed.getKind() == FailKind.GaveUp || failed.getKind() == FailKind.StepLimit) {
            return SkillResult.failed;
        }
        return SkillResult.unreviewed;
    }
}
