package com.wangzan101.mika.ui;

import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.chat.SharedDraft;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\fHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/ui/SharedDraftRequest;", "", "draft", "Lcom/wangzan101/mika/chat/SharedDraft;", "serial", "", "inCurrentConversation", "", "rejected", "", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "overLimit", "", "<init>", "(Lcom/wangzan101/mika/chat/SharedDraft;JZLjava/util/List;I)V", "getDraft", "()Lcom/wangzan101/mika/chat/SharedDraft;", "getSerial", "()J", "getInCurrentConversation", "()Z", "getRejected", "()Ljava/util/List;", "getOverLimit", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class SharedDraftRequest {
    private final SharedDraft draft;
    private final boolean inCurrentConversation;
    private final int overLimit;
    private final List<AttachmentFailure> rejected;
    private final long serial;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedDraftRequest copy$default(SharedDraftRequest sharedDraftRequest, SharedDraft sharedDraft, long j, boolean z, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sharedDraft = sharedDraftRequest.draft;
        }
        if ((i2 & 2) != 0) {
            j = sharedDraftRequest.serial;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            z = sharedDraftRequest.inCurrentConversation;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            list = sharedDraftRequest.rejected;
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            i = sharedDraftRequest.overLimit;
        }
        return sharedDraftRequest.copy(sharedDraft, j2, z2, list2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SharedDraft getDraft() {
        return this.draft;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSerial() {
        return this.serial;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getInCurrentConversation() {
        return this.inCurrentConversation;
    }

    public final List<AttachmentFailure> component4() {
        return this.rejected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOverLimit() {
        return this.overLimit;
    }

    public final SharedDraftRequest copy(SharedDraft draft, long serial, boolean inCurrentConversation, List<AttachmentFailure> rejected, int overLimit) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        return new SharedDraftRequest(draft, serial, inCurrentConversation, rejected, overLimit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedDraftRequest)) {
            return false;
        }
        SharedDraftRequest sharedDraftRequest = (SharedDraftRequest) other;
        return Intrinsics.areEqual(this.draft, sharedDraftRequest.draft) && this.serial == sharedDraftRequest.serial && this.inCurrentConversation == sharedDraftRequest.inCurrentConversation && Intrinsics.areEqual(this.rejected, sharedDraftRequest.rejected) && this.overLimit == sharedDraftRequest.overLimit;
    }

    public int hashCode() {
        return (((((((this.draft.hashCode() * 31) + Long.hashCode(this.serial)) * 31) + Boolean.hashCode(this.inCurrentConversation)) * 31) + this.rejected.hashCode()) * 31) + Integer.hashCode(this.overLimit);
    }

    public String toString() {
        return "SharedDraftRequest(draft=" + this.draft + ", serial=" + this.serial + ", inCurrentConversation=" + this.inCurrentConversation + ", rejected=" + this.rejected + ", overLimit=" + this.overLimit + ")";
    }

    public SharedDraftRequest(SharedDraft draft, long j, boolean z, List<AttachmentFailure> rejected, int i) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        this.draft = draft;
        this.serial = j;
        this.inCurrentConversation = z;
        this.rejected = rejected;
        this.overLimit = i;
    }

    public final SharedDraft getDraft() {
        return this.draft;
    }

    public final long getSerial() {
        return this.serial;
    }

    public final boolean getInCurrentConversation() {
        return this.inCurrentConversation;
    }

    public /* synthetic */ SharedDraftRequest(SharedDraft sharedDraft, long j, boolean z, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedDraft, j, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? 0 : i);
    }

    public final List<AttachmentFailure> getRejected() {
        return this.rejected;
    }

    public final int getOverLimit() {
        return this.overLimit;
    }
}
