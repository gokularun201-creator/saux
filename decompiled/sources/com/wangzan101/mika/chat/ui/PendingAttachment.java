package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "", "uri", "", "name", "size", "", "photo", "", "workspaceConversationId", "workspacePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "getName", "getSize", "()J", "getPhoto", "()Z", "getWorkspaceConversationId", "getWorkspacePath", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingAttachment {
    public static final int $stable = 0;
    private final String name;
    private final boolean photo;
    private final long size;
    private final String uri;
    private final String workspaceConversationId;
    private final String workspacePath;

    public static /* synthetic */ PendingAttachment copy$default(PendingAttachment pendingAttachment, String str, String str2, long j, boolean z, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendingAttachment.uri;
        }
        if ((i & 2) != 0) {
            str2 = pendingAttachment.name;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            j = pendingAttachment.size;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = pendingAttachment.photo;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str3 = pendingAttachment.workspaceConversationId;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            str4 = pendingAttachment.workspacePath;
        }
        return pendingAttachment.copy(str, str5, j2, z2, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPhoto() {
        return this.photo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWorkspaceConversationId() {
        return this.workspaceConversationId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWorkspacePath() {
        return this.workspacePath;
    }

    public final PendingAttachment copy(String uri, String name, long size, boolean photo, String workspaceConversationId, String workspacePath) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        return new PendingAttachment(uri, name, size, photo, workspaceConversationId, workspacePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingAttachment)) {
            return false;
        }
        PendingAttachment pendingAttachment = (PendingAttachment) other;
        return Intrinsics.areEqual(this.uri, pendingAttachment.uri) && Intrinsics.areEqual(this.name, pendingAttachment.name) && this.size == pendingAttachment.size && this.photo == pendingAttachment.photo && Intrinsics.areEqual(this.workspaceConversationId, pendingAttachment.workspaceConversationId) && Intrinsics.areEqual(this.workspacePath, pendingAttachment.workspacePath);
    }

    public int hashCode() {
        int iHashCode = ((((((this.uri.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + Boolean.hashCode(this.photo)) * 31;
        String str = this.workspaceConversationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.workspacePath;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PendingAttachment(uri=" + this.uri + ", name=" + this.name + ", size=" + this.size + ", photo=" + this.photo + ", workspaceConversationId=" + this.workspaceConversationId + ", workspacePath=" + this.workspacePath + ")";
    }

    public PendingAttachment(String uri, String name, long j, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        this.uri = uri;
        this.name = name;
        this.size = j;
        this.photo = z;
        this.workspaceConversationId = str;
        this.workspacePath = str2;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSize() {
        return this.size;
    }

    public /* synthetic */ PendingAttachment(String str, String str2, long j, boolean z, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i & 8) != 0 ? AttachmentMessage.INSTANCE.isPhoto(str2) : z, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }

    public final boolean getPhoto() {
        return this.photo;
    }

    public final String getWorkspaceConversationId() {
        return this.workspaceConversationId;
    }

    public final String getWorkspacePath() {
        return this.workspacePath;
    }
}
