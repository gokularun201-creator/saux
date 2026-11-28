package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreensScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ScreenRow;", "", "key", "", TerminalActivity.EXTRA_CONVERSATION, TaskService.EXTRA_GOAL, "displayId", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "foreground", "web", "", "acted", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/wangzan101/mika/core/agent/TaskState;Ljava/lang/String;ZI)V", "getKey", "()Ljava/lang/String;", "getConversationId", "getGoal", "getDisplayId", "()I", "getState", "()Lcom/wangzan101/mika/core/agent/TaskState;", "getForeground", "getWeb", "()Z", "getActed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenRow {
    public static final int $stable = 8;
    private final int acted;
    private final String conversationId;
    private final int displayId;
    private final String foreground;
    private final String goal;
    private final String key;
    private final TaskState state;
    private final boolean web;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TaskState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getWeb() {
        return this.web;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getActed() {
        return this.acted;
    }

    public final ScreenRow copy(String key, String conversationId, String goal, int displayId, TaskState state, String foreground, boolean web, int acted) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(state, "state");
        return new ScreenRow(key, conversationId, goal, displayId, state, foreground, web, acted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenRow)) {
            return false;
        }
        ScreenRow screenRow = (ScreenRow) other;
        return Intrinsics.areEqual(this.key, screenRow.key) && Intrinsics.areEqual(this.conversationId, screenRow.conversationId) && Intrinsics.areEqual(this.goal, screenRow.goal) && this.displayId == screenRow.displayId && Intrinsics.areEqual(this.state, screenRow.state) && Intrinsics.areEqual(this.foreground, screenRow.foreground) && this.web == screenRow.web && this.acted == screenRow.acted;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.key.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.goal.hashCode()) * 31) + Integer.hashCode(this.displayId)) * 31) + this.state.hashCode()) * 31;
        String str = this.foreground;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.web)) * 31) + Integer.hashCode(this.acted);
    }

    public String toString() {
        return "ScreenRow(key=" + this.key + ", conversationId=" + this.conversationId + ", goal=" + this.goal + ", displayId=" + this.displayId + ", state=" + this.state + ", foreground=" + this.foreground + ", web=" + this.web + ", acted=" + this.acted + ")";
    }

    public ScreenRow(String key, String conversationId, String goal, int i, TaskState state, String str, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(state, "state");
        this.key = key;
        this.conversationId = conversationId;
        this.goal = goal;
        this.displayId = i;
        this.state = state;
        this.foreground = str;
        this.web = z;
        this.acted = i2;
    }

    public /* synthetic */ ScreenRow(String str, String str2, String str3, int i, TaskState taskState, String str4, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, taskState, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? 0 : i2);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final TaskState getState() {
        return this.state;
    }

    public final String getForeground() {
        return this.foreground;
    }

    public final boolean getWeb() {
        return this.web;
    }

    public final int getActed() {
        return this.acted;
    }
}
