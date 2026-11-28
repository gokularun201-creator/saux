package com.wangzan101.mika.memory;

import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryRuntime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/memory/RunNotes;", "", TerminalActivity.EXTRA_CONVERSATION, "", "runId", "memoryNotes", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryNote;", "usedMemory", "skillNotes", "Lcom/wangzan101/mika/core/learn/skills/SkillNote;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getConversationId", "()Ljava/lang/String;", "getRunId", "getMemoryNotes", "()Ljava/util/List;", "getUsedMemory", "getSkillNotes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RunNotes {
    public static final int $stable = 8;
    private final String conversationId;
    private final List<MemoryNote> memoryNotes;
    private final String runId;
    private final List<SkillNote> skillNotes;
    private final List<String> usedMemory;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunNotes copy$default(RunNotes runNotes, String str, String str2, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = runNotes.conversationId;
        }
        if ((i & 2) != 0) {
            str2 = runNotes.runId;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            list = runNotes.memoryNotes;
        }
        List list4 = list;
        if ((i & 8) != 0) {
            list2 = runNotes.usedMemory;
        }
        List list5 = list2;
        if ((i & 16) != 0) {
            list3 = runNotes.skillNotes;
        }
        return runNotes.copy(str, str3, list4, list5, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    public final List<MemoryNote> component3() {
        return this.memoryNotes;
    }

    public final List<String> component4() {
        return this.usedMemory;
    }

    public final List<SkillNote> component5() {
        return this.skillNotes;
    }

    public final RunNotes copy(String conversationId, String runId, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        return new RunNotes(conversationId, runId, memoryNotes, usedMemory, skillNotes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunNotes)) {
            return false;
        }
        RunNotes runNotes = (RunNotes) other;
        return Intrinsics.areEqual(this.conversationId, runNotes.conversationId) && Intrinsics.areEqual(this.runId, runNotes.runId) && Intrinsics.areEqual(this.memoryNotes, runNotes.memoryNotes) && Intrinsics.areEqual(this.usedMemory, runNotes.usedMemory) && Intrinsics.areEqual(this.skillNotes, runNotes.skillNotes);
    }

    public int hashCode() {
        return (((((((this.conversationId.hashCode() * 31) + this.runId.hashCode()) * 31) + this.memoryNotes.hashCode()) * 31) + this.usedMemory.hashCode()) * 31) + this.skillNotes.hashCode();
    }

    public String toString() {
        return "RunNotes(conversationId=" + this.conversationId + ", runId=" + this.runId + ", memoryNotes=" + this.memoryNotes + ", usedMemory=" + this.usedMemory + ", skillNotes=" + this.skillNotes + ")";
    }

    public RunNotes(String conversationId, String runId, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        this.conversationId = conversationId;
        this.runId = runId;
        this.memoryNotes = memoryNotes;
        this.usedMemory = usedMemory;
        this.skillNotes = skillNotes;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getRunId() {
        return this.runId;
    }

    public /* synthetic */ RunNotes(String str, String str2, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final List<MemoryNote> getMemoryNotes() {
        return this.memoryNotes;
    }

    public final List<String> getUsedMemory() {
        return this.usedMemory;
    }

    public final List<SkillNote> getSkillNotes() {
        return this.skillNotes;
    }
}
