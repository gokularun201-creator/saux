package com.wangzan101.mika.core.learn.skills;

import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/Eligibility;", "", "<init>", "()V", "MIN_ACTIONS", "", "check", "", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "followedPersonalSkill", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "done", "", "interrupted", "DECLINED", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Eligibility {
    public static final int MIN_ACTIONS = 5;
    public static final Eligibility INSTANCE = new Eligibility();
    private static final Set<String> DECLINED = SetsKt.setOf((Object[]) new String[]{"declined", "declined_before"});

    private Eligibility() {
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    public final String check(List<? extends RunEvent> events, String followedPersonalSkill, ToolIndex tools, boolean done) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        List<? extends RunEvent> list = events;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof RunEvent.TaskEnded) {
                arrayList.add(obj);
            }
        }
        RunEvent.TaskEnded taskEnded = (RunEvent.TaskEnded) CollectionsKt.lastOrNull((List) arrayList);
        if (!Intrinsics.areEqual(taskEnded != null ? taskEnded.getOutcome() : null, "succeeded")) {
            return "not_succeeded";
        }
        if (!done) {
            return "not_done";
        }
        boolean z2 = list instanceof Collection;
        if (!z2 || !list.isEmpty()) {
            for (RunEvent runEvent : list) {
                if (runEvent instanceof RunEvent.ToolResult) {
                    RunEvent.ToolResult toolResult = (RunEvent.ToolResult) runEvent;
                    if (tools.verb(toolResult.getTool()) == Verb.SkillSave && StringsKt.contains$default((CharSequence) toolResult.getResultJson(), (CharSequence) "\"ok\":true", false, 2, (Object) null)) {
                        return "skill_saved";
                    }
                }
            }
        }
        if (z2 && list.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (RunEvent runEvent2 : list) {
                if (runEvent2 instanceof RunEvent.ToolResult) {
                    RunEvent.ToolResult toolResult2 = (RunEvent.ToolResult) runEvent2;
                    if (!CollectionsKt.contains(SkillDrafterKt.getACTION_VERBS(), tools.verb(toolResult2.getTool())) || StringsKt.contains$default((CharSequence) toolResult2.getResultJson(), (CharSequence) "\"ok\":false", false, 2, (Object) null)) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (z && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i < 5) {
            return "too_few_actions";
        }
        String strInterrupted = interrupted(events);
        if (strInterrupted != null) {
            return strInterrupted;
        }
        if (followedPersonalSkill != null) {
            return "followed_personal_skill";
        }
        return null;
    }

    public final String interrupted(List<? extends RunEvent> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        List<? extends RunEvent> list = events;
        boolean z = list instanceof Collection;
        if (!z || !list.isEmpty()) {
            for (RunEvent runEvent : list) {
                if ((runEvent instanceof RunEvent.Takeover) && Intrinsics.areEqual(((RunEvent.Takeover) runEvent).getOutcome(), "skipped")) {
                    return "takeover_skipped";
                }
            }
        }
        if (!z || !list.isEmpty()) {
            for (RunEvent runEvent2 : list) {
                if ((runEvent2 instanceof RunEvent.Takeover) && Intrinsics.areEqual(((RunEvent.Takeover) runEvent2).getOutcome(), "user_finished")) {
                    return "takeover_user_finished";
                }
            }
        }
        if (!z || !list.isEmpty()) {
            for (RunEvent runEvent3 : list) {
                if ((runEvent3 instanceof RunEvent.Confirmation) && CollectionsKt.contains(DECLINED, ((RunEvent.Confirmation) runEvent3).getDecision())) {
                    return "confirmation_declined";
                }
            }
        }
        return null;
    }
}
