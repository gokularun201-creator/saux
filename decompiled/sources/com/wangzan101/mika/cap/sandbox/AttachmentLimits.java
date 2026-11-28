package com.wangzan101.mika.cap.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Attachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;", "", "maxFileBytes", "", "workspaceMaxBytes", "<init>", "(JJ)V", "getMaxFileBytes", "()J", "getWorkspaceMaxBytes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AttachmentLimits {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AttachmentLimits DEFAULT = new AttachmentLimits(0, 0, 3, null);
    private final long maxFileBytes;
    private final long workspaceMaxBytes;

    public AttachmentLimits() {
        this(0L, 0L, 3, null);
    }

    public static /* synthetic */ AttachmentLimits copy$default(AttachmentLimits attachmentLimits, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = attachmentLimits.maxFileBytes;
        }
        if ((i & 2) != 0) {
            j2 = attachmentLimits.workspaceMaxBytes;
        }
        return attachmentLimits.copy(j, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getMaxFileBytes() {
        return this.maxFileBytes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getWorkspaceMaxBytes() {
        return this.workspaceMaxBytes;
    }

    public final AttachmentLimits copy(long maxFileBytes, long workspaceMaxBytes) {
        return new AttachmentLimits(maxFileBytes, workspaceMaxBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentLimits)) {
            return false;
        }
        AttachmentLimits attachmentLimits = (AttachmentLimits) other;
        return this.maxFileBytes == attachmentLimits.maxFileBytes && this.workspaceMaxBytes == attachmentLimits.workspaceMaxBytes;
    }

    public int hashCode() {
        return (Long.hashCode(this.maxFileBytes) * 31) + Long.hashCode(this.workspaceMaxBytes);
    }

    public String toString() {
        return "AttachmentLimits(maxFileBytes=" + this.maxFileBytes + ", workspaceMaxBytes=" + this.workspaceMaxBytes + ")";
    }

    public AttachmentLimits(long j, long j2) {
        this.maxFileBytes = j;
        this.workspaceMaxBytes = j2;
    }

    public /* synthetic */ AttachmentLimits(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 209715200L : j, (i & 2) != 0 ? 4294967296L : j2);
    }

    public final long getMaxFileBytes() {
        return this.maxFileBytes;
    }

    public final long getWorkspaceMaxBytes() {
        return this.workspaceMaxBytes;
    }

    /* JADX INFO: compiled from: Attachments.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;", "getDEFAULT", "()Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AttachmentLimits getDEFAULT() {
            return AttachmentLimits.DEFAULT;
        }
    }
}
