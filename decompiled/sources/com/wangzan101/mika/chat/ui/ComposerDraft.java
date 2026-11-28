package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.core.agent.QuoteMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jk\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0010HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\"\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001d¨\u00064"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "", "input", "", "attachments", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "quote", "Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "sharedDraft", "Lcom/wangzan101/mika/chat/SharedDraft;", "importing", "", "rejected", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "overLimit", "", "projectId", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;Lcom/wangzan101/mika/chat/SharedDraft;ZLjava/util/List;ILjava/lang/String;)V", "getInput", "()Ljava/lang/String;", "getAttachments", "()Ljava/util/List;", "getQuote", "()Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "getSharedDraft", "()Lcom/wangzan101/mika/chat/SharedDraft;", "getImporting", "()Z", "getRejected", "getOverLimit", "()I", "getProjectId", "hasContent", "getHasContent", "applyTo", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "ui", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ComposerDraft {
    public static final int $stable = 8;
    private final List<PendingAttachment> attachments;
    private final boolean importing;
    private final String input;
    private final int overLimit;
    private final String projectId;
    private final QuoteMessage.Quote quote;
    private final List<AttachmentFailure> rejected;
    private final SharedDraft sharedDraft;

    public ComposerDraft() {
        this(null, null, null, null, false, null, 0, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    public final List<PendingAttachment> component2() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuoteMessage.Quote getQuote() {
        return this.quote;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SharedDraft getSharedDraft() {
        return this.sharedDraft;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getImporting() {
        return this.importing;
    }

    public final List<AttachmentFailure> component6() {
        return this.rejected;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getOverLimit() {
        return this.overLimit;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    public final ComposerDraft copy(String input, List<PendingAttachment> attachments, QuoteMessage.Quote quote, SharedDraft sharedDraft, boolean importing, List<AttachmentFailure> rejected, int overLimit, String projectId) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        return new ComposerDraft(input, attachments, quote, sharedDraft, importing, rejected, overLimit, projectId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComposerDraft)) {
            return false;
        }
        ComposerDraft composerDraft = (ComposerDraft) other;
        return Intrinsics.areEqual(this.input, composerDraft.input) && Intrinsics.areEqual(this.attachments, composerDraft.attachments) && Intrinsics.areEqual(this.quote, composerDraft.quote) && Intrinsics.areEqual(this.sharedDraft, composerDraft.sharedDraft) && this.importing == composerDraft.importing && Intrinsics.areEqual(this.rejected, composerDraft.rejected) && this.overLimit == composerDraft.overLimit && Intrinsics.areEqual(this.projectId, composerDraft.projectId);
    }

    public int hashCode() {
        int iHashCode = ((this.input.hashCode() * 31) + this.attachments.hashCode()) * 31;
        QuoteMessage.Quote quote = this.quote;
        int iHashCode2 = (iHashCode + (quote == null ? 0 : quote.hashCode())) * 31;
        SharedDraft sharedDraft = this.sharedDraft;
        int iHashCode3 = (((((((iHashCode2 + (sharedDraft == null ? 0 : sharedDraft.hashCode())) * 31) + Boolean.hashCode(this.importing)) * 31) + this.rejected.hashCode()) * 31) + Integer.hashCode(this.overLimit)) * 31;
        String str = this.projectId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ComposerDraft(input=" + this.input + ", attachments=" + this.attachments + ", quote=" + this.quote + ", sharedDraft=" + this.sharedDraft + ", importing=" + this.importing + ", rejected=" + this.rejected + ", overLimit=" + this.overLimit + ", projectId=" + this.projectId + ")";
    }

    public ComposerDraft(String input, List<PendingAttachment> attachments, QuoteMessage.Quote quote, SharedDraft sharedDraft, boolean z, List<AttachmentFailure> rejected, int i, String str) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        this.input = input;
        this.attachments = attachments;
        this.quote = quote;
        this.sharedDraft = sharedDraft;
        this.importing = z;
        this.rejected = rejected;
        this.overLimit = i;
        this.projectId = str;
    }

    public /* synthetic */ ComposerDraft(String str, List list, QuoteMessage.Quote quote, SharedDraft sharedDraft, boolean z, List list2, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? null : quote, (i2 & 8) != 0 ? null : sharedDraft, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 64) == 0 ? i : 0, (i2 & 128) == 0 ? str2 : null);
    }

    public final String getInput() {
        return this.input;
    }

    public final List<PendingAttachment> getAttachments() {
        return this.attachments;
    }

    public final QuoteMessage.Quote getQuote() {
        return this.quote;
    }

    public final SharedDraft getSharedDraft() {
        return this.sharedDraft;
    }

    public final boolean getImporting() {
        return this.importing;
    }

    public final List<AttachmentFailure> getRejected() {
        return this.rejected;
    }

    public final int getOverLimit() {
        return this.overLimit;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final boolean getHasContent() {
        return (this.input.length() <= 0 && this.attachments.isEmpty() && this.quote == null && !this.importing && this.rejected.isEmpty()) ? false : true;
    }

    public final ChatUi applyTo(ChatUi ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        String str = this.input;
        List<PendingAttachment> list = this.attachments;
        QuoteMessage.Quote quote = this.quote;
        SharedDraft sharedDraft = this.sharedDraft;
        boolean z = this.importing;
        List<AttachmentFailure> list2 = this.rejected;
        int i = this.overLimit;
        String projectId = this.projectId;
        if (projectId == null) {
            projectId = ui.getProjectId();
        }
        return ui.copy((512 & 1) != 0 ? ui.conversationId : null, (512 & 2) != 0 ? ui.exchanges : null, (512 & 4) != 0 ? ui.projectId : projectId, (512 & 8) != 0 ? ui.blocked : null, (512 & 16) != 0 ? ui.pip : null, (512 & 32) != 0 ? ui.composer : null, (512 & 64) != 0 ? ui.queued : null, (512 & 128) != 0 ? ui.deskTasks : null, (512 & 256) != 0 ? ui.takeoverStage : null, (512 & 512) != 0 ? ui.attachEnabled : false, (512 & 1024) != 0 ? ui.input : str, (512 & 2048) != 0 ? ui.attachments : list, (512 & 4096) != 0 ? ui.importing : z, (512 & 8192) != 0 ? ui.rejectedAttachments : list2, (512 & 16384) != 0 ? ui.overLimit : i, (512 & 32768) != 0 ? ui.sharedDraft : sharedDraft, (512 & 65536) != 0 ? ui.pendingSharedDraft : null, (512 & 131072) != 0 ? ui.quote : quote);
    }
}
