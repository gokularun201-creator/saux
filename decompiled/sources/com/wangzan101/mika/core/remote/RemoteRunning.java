package com.wangzan101.mika.core.remote;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteCompanion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u0080\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\bHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteRunning;", "", TerminalActivity.EXTRA_CONVERSATION, "", TaskService.EXTRA_GOAL, NotificationCompat.CATEGORY_STATUS, "runId", "step", "", NotificationCompat.CATEGORY_PROGRESS, "question", "options", "", "needsYou", "", "truncated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZ)V", "getConversationId", "()Ljava/lang/String;", "getGoal", "getStatus", "getRunId", "getStep", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProgress", "getQuestion", "getOptions", "()Ljava/util/List;", "getNeedsYou", "()Z", "getTruncated", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZ)Lcom/wangzan101/mika/core/remote/RemoteRunning;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteRunning {
    private final String conversationId;
    private final String goal;
    private final boolean needsYou;
    private final List<String> options;
    private final String progress;
    private final String question;
    private final String runId;
    private final String status;
    private final Integer step;
    private final boolean truncated;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    public final List<String> component8() {
        return this.options;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getNeedsYou() {
        return this.needsYou;
    }

    public final RemoteRunning copy(String conversationId, String goal, String status, String runId, Integer step, String progress, String question, List<String> options, boolean needsYou, boolean truncated) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(options, "options");
        return new RemoteRunning(conversationId, goal, status, runId, step, progress, question, options, needsYou, truncated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteRunning)) {
            return false;
        }
        RemoteRunning remoteRunning = (RemoteRunning) other;
        return Intrinsics.areEqual(this.conversationId, remoteRunning.conversationId) && Intrinsics.areEqual(this.goal, remoteRunning.goal) && Intrinsics.areEqual(this.status, remoteRunning.status) && Intrinsics.areEqual(this.runId, remoteRunning.runId) && Intrinsics.areEqual(this.step, remoteRunning.step) && Intrinsics.areEqual(this.progress, remoteRunning.progress) && Intrinsics.areEqual(this.question, remoteRunning.question) && Intrinsics.areEqual(this.options, remoteRunning.options) && this.needsYou == remoteRunning.needsYou && this.truncated == remoteRunning.truncated;
    }

    public int hashCode() {
        int iHashCode = ((((this.conversationId.hashCode() * 31) + this.goal.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.runId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.step;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.progress;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.question;
        return ((((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.options.hashCode()) * 31) + Boolean.hashCode(this.needsYou)) * 31) + Boolean.hashCode(this.truncated);
    }

    public String toString() {
        return "RemoteRunning(conversationId=" + this.conversationId + ", goal=" + this.goal + ", status=" + this.status + ", runId=" + this.runId + ", step=" + this.step + ", progress=" + this.progress + ", question=" + this.question + ", options=" + this.options + ", needsYou=" + this.needsYou + ", truncated=" + this.truncated + ")";
    }

    public RemoteRunning(String conversationId, String goal, String status, String str, Integer num, String str2, String str3, List<String> options, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(options, "options");
        this.conversationId = conversationId;
        this.goal = goal;
        this.status = status;
        this.runId = str;
        this.step = num;
        this.progress = str2;
        this.question = str3;
        this.options = options;
        this.needsYou = z;
        this.truncated = z2;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final Integer getStep() {
        return this.step;
    }

    public final String getProgress() {
        return this.progress;
    }

    public final String getQuestion() {
        return this.question;
    }

    public /* synthetic */ RemoteRunning(String str, String str2, String str3, String str4, Integer num, String str5, String str6, List list, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? false : z, (i & 512) != 0 ? false : z2);
    }

    public final List<String> getOptions() {
        return this.options;
    }

    public final boolean getNeedsYou() {
        return this.needsYou;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }
}
