package com.wangzan101.mika.capsule;

import com.wangzan101.mika.chat.ui.Exchange;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u0081\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0001J\u0013\u00105\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\rHÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00069"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleRun;", "", "key", "", TerminalActivity.EXTRA_CONVERSATION, "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "stage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", TaskService.EXTRA_GOAL, "exchange", "Lcom/wangzan101/mika/chat/ui/Exchange;", "queueAhead", "", "queueBehind", "runId", "onScreen", "", "steers", "", "Lcom/wangzan101/mika/task/SteerNote;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/takeover/Takeover$Stage;Ljava/lang/String;Lcom/wangzan101/mika/chat/ui/Exchange;IILjava/lang/String;ZLjava/util/List;)V", "getKey", "()Ljava/lang/String;", "getConversationId", "getState", "()Lcom/wangzan101/mika/core/agent/TaskState;", "getStage", "()Lcom/wangzan101/mika/takeover/Takeover$Stage;", "getGoal", "getExchange", "()Lcom/wangzan101/mika/chat/ui/Exchange;", "getQueueAhead", "()I", "getQueueBehind", "getRunId", "getOnScreen", "()Z", "getSteers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CapsuleRun {
    public static final int $stable = 8;
    private final String conversationId;
    private final Exchange exchange;
    private final String goal;
    private final String key;
    private final boolean onScreen;
    private final int queueAhead;
    private final int queueBehind;
    private final String runId;
    private final Takeover.Stage stage;
    private final TaskState state;
    private final List<SteerNote> steers;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getOnScreen() {
        return this.onScreen;
    }

    public final List<SteerNote> component11() {
        return this.steers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TaskState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Takeover.Stage getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Exchange getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getQueueAhead() {
        return this.queueAhead;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getQueueBehind() {
        return this.queueBehind;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    public final CapsuleRun copy(String key, String conversationId, TaskState state, Takeover.Stage stage, String goal, Exchange exchange, int queueAhead, int queueBehind, String runId, boolean onScreen, List<SteerNote> steers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steers, "steers");
        return new CapsuleRun(key, conversationId, state, stage, goal, exchange, queueAhead, queueBehind, runId, onScreen, steers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapsuleRun)) {
            return false;
        }
        CapsuleRun capsuleRun = (CapsuleRun) other;
        return Intrinsics.areEqual(this.key, capsuleRun.key) && Intrinsics.areEqual(this.conversationId, capsuleRun.conversationId) && Intrinsics.areEqual(this.state, capsuleRun.state) && this.stage == capsuleRun.stage && Intrinsics.areEqual(this.goal, capsuleRun.goal) && Intrinsics.areEqual(this.exchange, capsuleRun.exchange) && this.queueAhead == capsuleRun.queueAhead && this.queueBehind == capsuleRun.queueBehind && Intrinsics.areEqual(this.runId, capsuleRun.runId) && this.onScreen == capsuleRun.onScreen && Intrinsics.areEqual(this.steers, capsuleRun.steers);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.key.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.state.hashCode()) * 31) + this.stage.hashCode()) * 31) + this.goal.hashCode()) * 31;
        Exchange exchange = this.exchange;
        int iHashCode2 = (((((iHashCode + (exchange == null ? 0 : exchange.hashCode())) * 31) + Integer.hashCode(this.queueAhead)) * 31) + Integer.hashCode(this.queueBehind)) * 31;
        String str = this.runId;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.onScreen)) * 31) + this.steers.hashCode();
    }

    public String toString() {
        return "CapsuleRun(key=" + this.key + ", conversationId=" + this.conversationId + ", state=" + this.state + ", stage=" + this.stage + ", goal=" + this.goal + ", exchange=" + this.exchange + ", queueAhead=" + this.queueAhead + ", queueBehind=" + this.queueBehind + ", runId=" + this.runId + ", onScreen=" + this.onScreen + ", steers=" + this.steers + ")";
    }

    public CapsuleRun(String key, String conversationId, TaskState state, Takeover.Stage stage, String goal, Exchange exchange, int i, int i2, String str, boolean z, List<SteerNote> steers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steers, "steers");
        this.key = key;
        this.conversationId = conversationId;
        this.state = state;
        this.stage = stage;
        this.goal = goal;
        this.exchange = exchange;
        this.queueAhead = i;
        this.queueBehind = i2;
        this.runId = str;
        this.onScreen = z;
        this.steers = steers;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final TaskState getState() {
        return this.state;
    }

    public /* synthetic */ CapsuleRun(String str, String str2, TaskState taskState, Takeover.Stage stage, String str3, Exchange exchange, int i, int i2, String str4, boolean z, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, taskState, (i3 & 8) != 0 ? Takeover.Stage.None : stage, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? null : exchange, (i3 & 64) != 0 ? -1 : i, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? null : str4, (i3 & 512) != 0 ? false : z, (i3 & 1024) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final Takeover.Stage getStage() {
        return this.stage;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final Exchange getExchange() {
        return this.exchange;
    }

    public final int getQueueAhead() {
        return this.queueAhead;
    }

    public final int getQueueBehind() {
        return this.queueBehind;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final boolean getOnScreen() {
        return this.onScreen;
    }

    public final List<SteerNote> getSteers() {
        return this.steers;
    }
}
