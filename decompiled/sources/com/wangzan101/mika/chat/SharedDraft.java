package com.wangzan101.mika.chat;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedDraftStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraft;", "", TerminalActivity.EXTRA_CONVERSATION, "", "text", "attachments", "", "Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "attachment", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/chat/SharedDraftAttachment;)V", "getConversationId", "()Ljava/lang/String;", "getText", "getAttachments", "()Ljava/util/List;", "getAttachment", "()Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SharedDraft {
    public static final int $stable = 8;
    private final List<SharedDraftAttachment> attachments;
    private final String conversationId;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedDraft copy$default(SharedDraft sharedDraft, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedDraft.conversationId;
        }
        if ((i & 2) != 0) {
            str2 = sharedDraft.text;
        }
        if ((i & 4) != 0) {
            list = sharedDraft.attachments;
        }
        return sharedDraft.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<SharedDraftAttachment> component3() {
        return this.attachments;
    }

    public final SharedDraft copy(String conversationId, String text, List<SharedDraftAttachment> attachments) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return new SharedDraft(conversationId, text, attachments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedDraft)) {
            return false;
        }
        SharedDraft sharedDraft = (SharedDraft) other;
        return Intrinsics.areEqual(this.conversationId, sharedDraft.conversationId) && Intrinsics.areEqual(this.text, sharedDraft.text) && Intrinsics.areEqual(this.attachments, sharedDraft.attachments);
    }

    public int hashCode() {
        return (((this.conversationId.hashCode() * 31) + this.text.hashCode()) * 31) + this.attachments.hashCode();
    }

    public String toString() {
        return "SharedDraft(conversationId=" + this.conversationId + ", text=" + this.text + ", attachments=" + this.attachments + ")";
    }

    public SharedDraft(String conversationId, String text, List<SharedDraftAttachment> attachments) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        this.conversationId = conversationId;
        this.text = text;
        this.attachments = attachments;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ SharedDraft(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (List<SharedDraftAttachment>) ((i & 4) != 0 ? CollectionsKt.emptyList() : list));
    }

    public final List<SharedDraftAttachment> getAttachments() {
        return this.attachments;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedDraft(String conversationId, String text, SharedDraftAttachment sharedDraftAttachment) {
        this(conversationId, text, (List<SharedDraftAttachment>) CollectionsKt.listOfNotNull(sharedDraftAttachment));
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final SharedDraftAttachment getAttachment() {
        return (SharedDraftAttachment) CollectionsKt.firstOrNull((List) this.attachments);
    }
}
