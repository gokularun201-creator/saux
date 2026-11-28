package com.wangzan101.mika.chat;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationBrancher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "", "path", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/chat/RetryAttachmentStatus;", "sizeBytes", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/chat/RetryAttachmentStatus;Ljava/lang/Long;)V", "getPath", "()Ljava/lang/String;", "getStatus", "()Lcom/wangzan101/mika/chat/RetryAttachmentStatus;", "getSizeBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/wangzan101/mika/chat/RetryAttachmentStatus;Ljava/lang/Long;)Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RetryAttachmentResult {
    public static final int $stable = 0;
    private final String path;
    private final Long sizeBytes;
    private final RetryAttachmentStatus status;

    public static /* synthetic */ RetryAttachmentResult copy$default(RetryAttachmentResult retryAttachmentResult, String str, RetryAttachmentStatus retryAttachmentStatus, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = retryAttachmentResult.path;
        }
        if ((i & 2) != 0) {
            retryAttachmentStatus = retryAttachmentResult.status;
        }
        if ((i & 4) != 0) {
            l = retryAttachmentResult.sizeBytes;
        }
        return retryAttachmentResult.copy(str, retryAttachmentStatus, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RetryAttachmentStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getSizeBytes() {
        return this.sizeBytes;
    }

    public final RetryAttachmentResult copy(String path, RetryAttachmentStatus status, Long sizeBytes) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(status, "status");
        return new RetryAttachmentResult(path, status, sizeBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryAttachmentResult)) {
            return false;
        }
        RetryAttachmentResult retryAttachmentResult = (RetryAttachmentResult) other;
        return Intrinsics.areEqual(this.path, retryAttachmentResult.path) && this.status == retryAttachmentResult.status && Intrinsics.areEqual(this.sizeBytes, retryAttachmentResult.sizeBytes);
    }

    public int hashCode() {
        int iHashCode = ((this.path.hashCode() * 31) + this.status.hashCode()) * 31;
        Long l = this.sizeBytes;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "RetryAttachmentResult(path=" + this.path + ", status=" + this.status + ", sizeBytes=" + this.sizeBytes + ")";
    }

    public RetryAttachmentResult(String path, RetryAttachmentStatus status, Long l) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(status, "status");
        this.path = path;
        this.status = status;
        this.sizeBytes = l;
    }

    public /* synthetic */ RetryAttachmentResult(String str, RetryAttachmentStatus retryAttachmentStatus, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, retryAttachmentStatus, (i & 4) != 0 ? null : l);
    }

    public final String getPath() {
        return this.path;
    }

    public final Long getSizeBytes() {
        return this.sizeBytes;
    }

    public final RetryAttachmentStatus getStatus() {
        return this.status;
    }
}
