package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxUsage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/WorkspaceUsage;", "", "dirName", "", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "bytes", "", "busy", "", "projectId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;)V", "getDirName", "()Ljava/lang/String;", "getConversationId", "getTitle", "getBytes", "()J", "getBusy", "()Z", "getProjectId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WorkspaceUsage {
    public static final int $stable = 0;
    private final boolean busy;
    private final long bytes;
    private final String conversationId;
    private final String dirName;
    private final String projectId;
    private final String title;

    public static /* synthetic */ WorkspaceUsage copy$default(WorkspaceUsage workspaceUsage, String str, String str2, String str3, long j, boolean z, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workspaceUsage.dirName;
        }
        if ((i & 2) != 0) {
            str2 = workspaceUsage.conversationId;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = workspaceUsage.title;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            j = workspaceUsage.bytes;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            z = workspaceUsage.busy;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            str4 = workspaceUsage.projectId;
        }
        return workspaceUsage.copy(str, str5, str6, j2, z2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDirName() {
        return this.dirName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getBytes() {
        return this.bytes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getBusy() {
        return this.busy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    public final WorkspaceUsage copy(String dirName, String conversationId, String title, long bytes, boolean busy, String projectId) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        return new WorkspaceUsage(dirName, conversationId, title, bytes, busy, projectId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkspaceUsage)) {
            return false;
        }
        WorkspaceUsage workspaceUsage = (WorkspaceUsage) other;
        return Intrinsics.areEqual(this.dirName, workspaceUsage.dirName) && Intrinsics.areEqual(this.conversationId, workspaceUsage.conversationId) && Intrinsics.areEqual(this.title, workspaceUsage.title) && this.bytes == workspaceUsage.bytes && this.busy == workspaceUsage.busy && Intrinsics.areEqual(this.projectId, workspaceUsage.projectId);
    }

    public int hashCode() {
        int iHashCode = this.dirName.hashCode() * 31;
        String str = this.conversationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.bytes)) * 31) + Boolean.hashCode(this.busy)) * 31;
        String str3 = this.projectId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WorkspaceUsage(dirName=" + this.dirName + ", conversationId=" + this.conversationId + ", title=" + this.title + ", bytes=" + this.bytes + ", busy=" + this.busy + ", projectId=" + this.projectId + ")";
    }

    public WorkspaceUsage(String dirName, String str, String str2, long j, boolean z, String str3) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        this.dirName = dirName;
        this.conversationId = str;
        this.title = str2;
        this.bytes = j;
        this.busy = z;
        this.projectId = str3;
    }

    public /* synthetic */ WorkspaceUsage(String str, String str2, String str3, long j, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, z, (i & 32) != 0 ? null : str4);
    }

    public final String getDirName() {
        return this.dirName;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getBytes() {
        return this.bytes;
    }

    public final boolean getBusy() {
        return this.busy;
    }

    public final String getProjectId() {
        return this.projectId;
    }
}
