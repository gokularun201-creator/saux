package com.wangzan101.mika.files.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryBatchResult;", "", "outcome", "Lcom/wangzan101/mika/files/ui/LibraryBatchOutcome;", "targetId", "", "<init>", "(Lcom/wangzan101/mika/files/ui/LibraryBatchOutcome;Ljava/lang/String;)V", "getOutcome", "()Lcom/wangzan101/mika/files/ui/LibraryBatchOutcome;", "getTargetId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class LibraryBatchResult {
    private final LibraryBatchOutcome outcome;
    private final String targetId;

    public static /* synthetic */ LibraryBatchResult copy$default(LibraryBatchResult libraryBatchResult, LibraryBatchOutcome libraryBatchOutcome, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            libraryBatchOutcome = libraryBatchResult.outcome;
        }
        if ((i & 2) != 0) {
            str = libraryBatchResult.targetId;
        }
        return libraryBatchResult.copy(libraryBatchOutcome, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LibraryBatchOutcome getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetId() {
        return this.targetId;
    }

    public final LibraryBatchResult copy(LibraryBatchOutcome outcome, String targetId) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        return new LibraryBatchResult(outcome, targetId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryBatchResult)) {
            return false;
        }
        LibraryBatchResult libraryBatchResult = (LibraryBatchResult) other;
        return Intrinsics.areEqual(this.outcome, libraryBatchResult.outcome) && Intrinsics.areEqual(this.targetId, libraryBatchResult.targetId);
    }

    public int hashCode() {
        return (this.outcome.hashCode() * 31) + this.targetId.hashCode();
    }

    public String toString() {
        return "LibraryBatchResult(outcome=" + this.outcome + ", targetId=" + this.targetId + ")";
    }

    public LibraryBatchResult(LibraryBatchOutcome outcome, String targetId) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        this.outcome = outcome;
        this.targetId = targetId;
    }

    public final LibraryBatchOutcome getOutcome() {
        return this.outcome;
    }

    public final String getTargetId() {
        return this.targetId;
    }
}
