package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.chat.RetryAttachmentResult;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatBranch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/chat/ui/BranchRetry;", "", TerminalActivity.EXTRA_CONVERSATION, "", "prefill", "needsReattach", "", "failures", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "screenNeedsReattach", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V", "getConversationId", "()Ljava/lang/String;", "getPrefill", "getNeedsReattach", "()Z", "getFailures", "()Ljava/util/List;", "getScreenNeedsReattach", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BranchRetry {
    public static final int $stable = 8;
    private final String conversationId;
    private final List<RetryAttachmentResult> failures;
    private final boolean needsReattach;
    private final String prefill;
    private final boolean screenNeedsReattach;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BranchRetry copy$default(BranchRetry branchRetry, String str, String str2, boolean z, List list, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = branchRetry.conversationId;
        }
        if ((i & 2) != 0) {
            str2 = branchRetry.prefill;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            z = branchRetry.needsReattach;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            list = branchRetry.failures;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            z2 = branchRetry.screenNeedsReattach;
        }
        return branchRetry.copy(str, str3, z3, list2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrefill() {
        return this.prefill;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNeedsReattach() {
        return this.needsReattach;
    }

    public final List<RetryAttachmentResult> component4() {
        return this.failures;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getScreenNeedsReattach() {
        return this.screenNeedsReattach;
    }

    public final BranchRetry copy(String conversationId, String prefill, boolean needsReattach, List<RetryAttachmentResult> failures, boolean screenNeedsReattach) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(prefill, "prefill");
        Intrinsics.checkNotNullParameter(failures, "failures");
        return new BranchRetry(conversationId, prefill, needsReattach, failures, screenNeedsReattach);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BranchRetry)) {
            return false;
        }
        BranchRetry branchRetry = (BranchRetry) other;
        return Intrinsics.areEqual(this.conversationId, branchRetry.conversationId) && Intrinsics.areEqual(this.prefill, branchRetry.prefill) && this.needsReattach == branchRetry.needsReattach && Intrinsics.areEqual(this.failures, branchRetry.failures) && this.screenNeedsReattach == branchRetry.screenNeedsReattach;
    }

    public int hashCode() {
        return (((((((this.conversationId.hashCode() * 31) + this.prefill.hashCode()) * 31) + Boolean.hashCode(this.needsReattach)) * 31) + this.failures.hashCode()) * 31) + Boolean.hashCode(this.screenNeedsReattach);
    }

    public String toString() {
        return "BranchRetry(conversationId=" + this.conversationId + ", prefill=" + this.prefill + ", needsReattach=" + this.needsReattach + ", failures=" + this.failures + ", screenNeedsReattach=" + this.screenNeedsReattach + ")";
    }

    public BranchRetry(String conversationId, String prefill, boolean z, List<RetryAttachmentResult> failures, boolean z2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(prefill, "prefill");
        Intrinsics.checkNotNullParameter(failures, "failures");
        this.conversationId = conversationId;
        this.prefill = prefill;
        this.needsReattach = z;
        this.failures = failures;
        this.screenNeedsReattach = z2;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getPrefill() {
        return this.prefill;
    }

    public final boolean getNeedsReattach() {
        return this.needsReattach;
    }

    public /* synthetic */ BranchRetry(String str, String str2, boolean z, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? false : z2);
    }

    public final List<RetryAttachmentResult> getFailures() {
        return this.failures;
    }

    public final boolean getScreenNeedsReattach() {
        return this.screenNeedsReattach;
    }
}
