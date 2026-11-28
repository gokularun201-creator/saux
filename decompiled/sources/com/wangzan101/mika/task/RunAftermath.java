package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\t\u0010@\u001a\u00020\u0010HÆ\u0003J*\u0010A\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010B\u001a\u00020\u0016HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010D\u001a\u00020\u001aHÆ\u0003J\t\u0010E\u001a\u00020\u001cHÆ\u0003JÒ\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102$\b\u0002\u0010\u0011\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cHÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020\u001c2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R/\u0010\u0011\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006M"}, d2 = {"Lcom/wangzan101/mika/task/RunAftermath;", "", TerminalActivity.EXTRA_CONVERSATION, "", "runId", TaskService.EXTRA_GOAL, "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "utterances", "", "saved", "Lcom/wangzan101/mika/core/learn/memory/Change;", "usedMemory", "toolNames", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "events", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "origin", "Lcom/wangzan101/mika/core/run/RunOrigin;", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "noticeTainted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/TaskState;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Set;Lcom/wangzan101/mika/core/tool/ToolIndex;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/run/RunOrigin;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;Lcom/wangzan101/mika/core/agent/RunOutcome;Z)V", "getConversationId", "()Ljava/lang/String;", "getRunId", "getGoal", "getEnd", "()Lcom/wangzan101/mika/core/agent/TaskState;", "getUtterances", "()Ljava/util/List;", "getSaved", "getUsedMemory", "getToolNames", "()Ljava/util/Set;", "getTools", "()Lcom/wangzan101/mika/core/tool/ToolIndex;", "getEvents", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "getOrigin", "()Lcom/wangzan101/mika/core/run/RunOrigin;", "getKnowledge", "()Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "getOutcome", "()Lcom/wangzan101/mika/core/agent/RunOutcome;", "getNoticeTainted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/TaskState;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Set;Lcom/wangzan101/mika/core/tool/ToolIndex;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/run/RunOrigin;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;Lcom/wangzan101/mika/core/agent/RunOutcome;Z)Lcom/wangzan101/mika/task/RunAftermath;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RunAftermath {
    public static final int $stable = 8;
    private final String conversationId;
    private final TaskState end;
    private final Function1<Continuation<? super List<? extends RunEvent>>, Object> events;
    private final String goal;
    private final KnowledgeStore knowledge;
    private final boolean noticeTainted;
    private final RunOrigin origin;
    private final RunOutcome outcome;
    private final String runId;
    private final List<Change> saved;
    private final Set<String> toolNames;
    private final ToolIndex tools;
    private final List<String> usedMemory;
    private final List<String> utterances;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final Function1<Continuation<? super List<? extends RunEvent>>, Object> component10() {
        return this.events;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final RunOrigin getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final KnowledgeStore getKnowledge() {
        return this.knowledge;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final RunOutcome getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getNoticeTainted() {
        return this.noticeTainted;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TaskState getEnd() {
        return this.end;
    }

    public final List<String> component5() {
        return this.utterances;
    }

    public final List<Change> component6() {
        return this.saved;
    }

    public final List<String> component7() {
        return this.usedMemory;
    }

    public final Set<String> component8() {
        return this.toolNames;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ToolIndex getTools() {
        return this.tools;
    }

    public final RunAftermath copy(String conversationId, String runId, String goal, TaskState end, List<String> utterances, List<? extends Change> saved, List<String> usedMemory, Set<String> toolNames, ToolIndex tools, Function1<? super Continuation<? super List<? extends RunEvent>>, ? extends Object> events, RunOrigin origin, KnowledgeStore knowledge, RunOutcome outcome, boolean noticeTainted) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return new RunAftermath(conversationId, runId, goal, end, utterances, saved, usedMemory, toolNames, tools, events, origin, knowledge, outcome, noticeTainted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunAftermath)) {
            return false;
        }
        RunAftermath runAftermath = (RunAftermath) other;
        return Intrinsics.areEqual(this.conversationId, runAftermath.conversationId) && Intrinsics.areEqual(this.runId, runAftermath.runId) && Intrinsics.areEqual(this.goal, runAftermath.goal) && Intrinsics.areEqual(this.end, runAftermath.end) && Intrinsics.areEqual(this.utterances, runAftermath.utterances) && Intrinsics.areEqual(this.saved, runAftermath.saved) && Intrinsics.areEqual(this.usedMemory, runAftermath.usedMemory) && Intrinsics.areEqual(this.toolNames, runAftermath.toolNames) && Intrinsics.areEqual(this.tools, runAftermath.tools) && Intrinsics.areEqual(this.events, runAftermath.events) && this.origin == runAftermath.origin && Intrinsics.areEqual(this.knowledge, runAftermath.knowledge) && this.outcome == runAftermath.outcome && this.noticeTainted == runAftermath.noticeTainted;
    }

    public int hashCode() {
        int iHashCode = this.conversationId.hashCode() * 31;
        String str = this.runId;
        int iHashCode2 = (((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.goal.hashCode()) * 31) + this.end.hashCode()) * 31) + this.utterances.hashCode()) * 31) + this.saved.hashCode()) * 31) + this.usedMemory.hashCode()) * 31) + this.toolNames.hashCode()) * 31) + this.tools.hashCode()) * 31) + this.events.hashCode()) * 31) + this.origin.hashCode()) * 31;
        KnowledgeStore knowledgeStore = this.knowledge;
        return ((((iHashCode2 + (knowledgeStore != null ? knowledgeStore.hashCode() : 0)) * 31) + this.outcome.hashCode()) * 31) + Boolean.hashCode(this.noticeTainted);
    }

    public String toString() {
        return "RunAftermath(conversationId=" + this.conversationId + ", runId=" + this.runId + ", goal=" + this.goal + ", end=" + this.end + ", utterances=" + this.utterances + ", saved=" + this.saved + ", usedMemory=" + this.usedMemory + ", toolNames=" + this.toolNames + ", tools=" + this.tools + ", events=" + this.events + ", origin=" + this.origin + ", knowledge=" + this.knowledge + ", outcome=" + this.outcome + ", noticeTainted=" + this.noticeTainted + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunAftermath(String conversationId, String str, String goal, TaskState end, List<String> utterances, List<? extends Change> saved, List<String> usedMemory, Set<String> toolNames, ToolIndex tools, Function1<? super Continuation<? super List<? extends RunEvent>>, ? extends Object> events, RunOrigin origin, KnowledgeStore knowledgeStore, RunOutcome outcome, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.conversationId = conversationId;
        this.runId = str;
        this.goal = goal;
        this.end = end;
        this.utterances = utterances;
        this.saved = saved;
        this.usedMemory = usedMemory;
        this.toolNames = toolNames;
        this.tools = tools;
        this.events = events;
        this.origin = origin;
        this.knowledge = knowledgeStore;
        this.outcome = outcome;
        this.noticeTainted = z;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final TaskState getEnd() {
        return this.end;
    }

    public final List<String> getUtterances() {
        return this.utterances;
    }

    public final List<Change> getSaved() {
        return this.saved;
    }

    public final List<String> getUsedMemory() {
        return this.usedMemory;
    }

    public final Set<String> getToolNames() {
        return this.toolNames;
    }

    public final ToolIndex getTools() {
        return this.tools;
    }

    public final Function1<Continuation<? super List<? extends RunEvent>>, Object> getEvents() {
        return this.events;
    }

    public /* synthetic */ RunAftermath(String str, String str2, String str3, TaskState taskState, List list, List list2, List list3, Set set, ToolIndex toolIndex, Function1 function1, RunOrigin runOrigin, KnowledgeStore knowledgeStore, RunOutcome runOutcome, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, taskState, list, list2, list3, set, toolIndex, function1, (i & 1024) != 0 ? RunOrigin.Ui : runOrigin, (i & 2048) != 0 ? null : knowledgeStore, (i & 4096) != 0 ? RunOutcome.Unknown : runOutcome, (i & 8192) != 0 ? false : z);
    }

    public final RunOrigin getOrigin() {
        return this.origin;
    }

    public final KnowledgeStore getKnowledge() {
        return this.knowledge;
    }

    public final RunOutcome getOutcome() {
        return this.outcome;
    }

    public final boolean getNoticeTainted() {
        return this.noticeTainted;
    }
}
