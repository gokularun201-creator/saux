package com.wangzan101.mika.chat;

import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedDraftImporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftImportResult;", "", "draft", "Lcom/wangzan101/mika/chat/SharedDraft;", "failures", "", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "<init>", "(Lcom/wangzan101/mika/chat/SharedDraft;Ljava/util/List;)V", "getDraft", "()Lcom/wangzan101/mika/chat/SharedDraft;", "getFailures", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SharedDraftImportResult {
    public static final int $stable = 8;
    private final SharedDraft draft;
    private final List<AttachmentFailure> failures;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedDraftImportResult copy$default(SharedDraftImportResult sharedDraftImportResult, SharedDraft sharedDraft, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            sharedDraft = sharedDraftImportResult.draft;
        }
        if ((i & 2) != 0) {
            list = sharedDraftImportResult.failures;
        }
        return sharedDraftImportResult.copy(sharedDraft, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SharedDraft getDraft() {
        return this.draft;
    }

    public final List<AttachmentFailure> component2() {
        return this.failures;
    }

    public final SharedDraftImportResult copy(SharedDraft draft, List<AttachmentFailure> failures) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(failures, "failures");
        return new SharedDraftImportResult(draft, failures);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedDraftImportResult)) {
            return false;
        }
        SharedDraftImportResult sharedDraftImportResult = (SharedDraftImportResult) other;
        return Intrinsics.areEqual(this.draft, sharedDraftImportResult.draft) && Intrinsics.areEqual(this.failures, sharedDraftImportResult.failures);
    }

    public int hashCode() {
        return (this.draft.hashCode() * 31) + this.failures.hashCode();
    }

    public String toString() {
        return "SharedDraftImportResult(draft=" + this.draft + ", failures=" + this.failures + ")";
    }

    public SharedDraftImportResult(SharedDraft draft, List<AttachmentFailure> failures) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(failures, "failures");
        this.draft = draft;
        this.failures = failures;
    }

    public final SharedDraft getDraft() {
        return this.draft;
    }

    public /* synthetic */ SharedDraftImportResult(SharedDraft sharedDraft, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedDraft, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<AttachmentFailure> getFailures() {
        return this.failures;
    }
}
