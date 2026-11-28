package com.wangzan101.mika.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConversationDeleter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/chat/DeleteBatch;", "", "total", "", "done", "failed", "<init>", "(III)V", "getTotal", "()I", "getDone", "getFailed", "finished", "", "getFinished", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeleteBatch {
    public static final int $stable = 0;
    private final int done;
    private final int failed;
    private final int total;

    public static /* synthetic */ DeleteBatch copy$default(DeleteBatch deleteBatch, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = deleteBatch.total;
        }
        if ((i4 & 2) != 0) {
            i2 = deleteBatch.done;
        }
        if ((i4 & 4) != 0) {
            i3 = deleteBatch.failed;
        }
        return deleteBatch.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDone() {
        return this.done;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFailed() {
        return this.failed;
    }

    public final DeleteBatch copy(int total, int done, int failed) {
        return new DeleteBatch(total, done, failed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteBatch)) {
            return false;
        }
        DeleteBatch deleteBatch = (DeleteBatch) other;
        return this.total == deleteBatch.total && this.done == deleteBatch.done && this.failed == deleteBatch.failed;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.total) * 31) + Integer.hashCode(this.done)) * 31) + Integer.hashCode(this.failed);
    }

    public String toString() {
        return "DeleteBatch(total=" + this.total + ", done=" + this.done + ", failed=" + this.failed + ")";
    }

    public DeleteBatch(int i, int i2, int i3) {
        this.total = i;
        this.done = i2;
        this.failed = i3;
    }

    public final int getDone() {
        return this.done;
    }

    public final int getFailed() {
        return this.failed;
    }

    public final int getTotal() {
        return this.total;
    }

    public final boolean getFinished() {
        return this.done >= this.total;
    }
}
