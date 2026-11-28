package com.wangzan101.mika.task;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceImportStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jl\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/task/DeviceImportRecord;", "", "id", "", TerminalActivity.EXTRA_CONVERSATION, "sourcePath", "workspacePath", "size", "", "importedAt", "sourceModifiedSeconds", "sourceModifiedNanos", "workspaceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getConversationId", "getSourcePath", "getWorkspacePath", "getSize", "()J", "getImportedAt", "getSourceModifiedSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSourceModifiedNanos", "getWorkspaceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/wangzan101/mika/task/DeviceImportRecord;", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceImportRecord {
    public static final int $stable = 0;
    private final String conversationId;
    private final String id;
    private final long importedAt;
    private final long size;
    private final Long sourceModifiedNanos;
    private final Long sourceModifiedSeconds;
    private final String sourcePath;
    private final String workspaceId;
    private final String workspacePath;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourcePath() {
        return this.sourcePath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWorkspacePath() {
        return this.workspacePath;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getImportedAt() {
        return this.importedAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getSourceModifiedSeconds() {
        return this.sourceModifiedSeconds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getSourceModifiedNanos() {
        return this.sourceModifiedNanos;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWorkspaceId() {
        return this.workspaceId;
    }

    public final DeviceImportRecord copy(String id, String conversationId, String sourcePath, String workspacePath, long size, long importedAt, Long sourceModifiedSeconds, Long sourceModifiedNanos, String workspaceId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(workspacePath, "workspacePath");
        Intrinsics.checkNotNullParameter(workspaceId, "workspaceId");
        return new DeviceImportRecord(id, conversationId, sourcePath, workspacePath, size, importedAt, sourceModifiedSeconds, sourceModifiedNanos, workspaceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceImportRecord)) {
            return false;
        }
        DeviceImportRecord deviceImportRecord = (DeviceImportRecord) other;
        return Intrinsics.areEqual(this.id, deviceImportRecord.id) && Intrinsics.areEqual(this.conversationId, deviceImportRecord.conversationId) && Intrinsics.areEqual(this.sourcePath, deviceImportRecord.sourcePath) && Intrinsics.areEqual(this.workspacePath, deviceImportRecord.workspacePath) && this.size == deviceImportRecord.size && this.importedAt == deviceImportRecord.importedAt && Intrinsics.areEqual(this.sourceModifiedSeconds, deviceImportRecord.sourceModifiedSeconds) && Intrinsics.areEqual(this.sourceModifiedNanos, deviceImportRecord.sourceModifiedNanos) && Intrinsics.areEqual(this.workspaceId, deviceImportRecord.workspaceId);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.sourcePath.hashCode()) * 31) + this.workspacePath.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + Long.hashCode(this.importedAt)) * 31;
        Long l = this.sourceModifiedSeconds;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.sourceModifiedNanos;
        return ((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31) + this.workspaceId.hashCode();
    }

    public String toString() {
        return "DeviceImportRecord(id=" + this.id + ", conversationId=" + this.conversationId + ", sourcePath=" + this.sourcePath + ", workspacePath=" + this.workspacePath + ", size=" + this.size + ", importedAt=" + this.importedAt + ", sourceModifiedSeconds=" + this.sourceModifiedSeconds + ", sourceModifiedNanos=" + this.sourceModifiedNanos + ", workspaceId=" + this.workspaceId + ")";
    }

    public DeviceImportRecord(String id, String conversationId, String sourcePath, String workspacePath, long j, long j2, Long l, Long l2, String workspaceId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(workspacePath, "workspacePath");
        Intrinsics.checkNotNullParameter(workspaceId, "workspaceId");
        this.id = id;
        this.conversationId = conversationId;
        this.sourcePath = sourcePath;
        this.workspacePath = workspacePath;
        this.size = j;
        this.importedAt = j2;
        this.sourceModifiedSeconds = l;
        this.sourceModifiedNanos = l2;
        this.workspaceId = workspaceId;
    }

    public /* synthetic */ DeviceImportRecord(String str, String str2, String str3, String str4, long j, long j2, Long l, Long l2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j, j2, l, l2, (i & 256) != 0 ? str2 : str5);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSourcePath() {
        return this.sourcePath;
    }

    public final long getImportedAt() {
        return this.importedAt;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getWorkspacePath() {
        return this.workspacePath;
    }

    public final Long getSourceModifiedNanos() {
        return this.sourceModifiedNanos;
    }

    public final Long getSourceModifiedSeconds() {
        return this.sourceModifiedSeconds;
    }

    public final String getWorkspaceId() {
        return this.workspaceId;
    }
}
