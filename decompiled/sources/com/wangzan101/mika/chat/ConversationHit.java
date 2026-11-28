package com.wangzan101.mika.chat;

import com.wangzan101.mika.chat.ui.ChatTarget;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/chat/ConversationHit;", "", "id", "", "inTitle", "", "snippet", "score", "", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ILcom/wangzan101/mika/chat/ui/ChatTarget;)V", "getId", "()Ljava/lang/String;", "getInTitle", "()Z", "getSnippet", "getScore", "()I", "getTarget", "()Lcom/wangzan101/mika/chat/ui/ChatTarget;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConversationHit {
    public static final int $stable = 8;
    private final String id;
    private final boolean inTitle;
    private final int score;
    private final String snippet;
    private final ChatTarget target;

    public static /* synthetic */ ConversationHit copy$default(ConversationHit conversationHit, String str, boolean z, String str2, int i, ChatTarget chatTarget, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = conversationHit.id;
        }
        if ((i2 & 2) != 0) {
            z = conversationHit.inTitle;
        }
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            str2 = conversationHit.snippet;
        }
        String str3 = str2;
        if ((i2 & 8) != 0) {
            i = conversationHit.score;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            chatTarget = conversationHit.target;
        }
        return conversationHit.copy(str, z2, str3, i3, chatTarget);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getInTitle() {
        return this.inTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSnippet() {
        return this.snippet;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ChatTarget getTarget() {
        return this.target;
    }

    public final ConversationHit copy(String id, boolean inTitle, String snippet, int score, ChatTarget target) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ConversationHit(id, inTitle, snippet, score, target);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationHit)) {
            return false;
        }
        ConversationHit conversationHit = (ConversationHit) other;
        return Intrinsics.areEqual(this.id, conversationHit.id) && this.inTitle == conversationHit.inTitle && Intrinsics.areEqual(this.snippet, conversationHit.snippet) && this.score == conversationHit.score && Intrinsics.areEqual(this.target, conversationHit.target);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.inTitle)) * 31;
        String str = this.snippet;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.score)) * 31;
        ChatTarget chatTarget = this.target;
        return iHashCode2 + (chatTarget != null ? chatTarget.hashCode() : 0);
    }

    public String toString() {
        return "ConversationHit(id=" + this.id + ", inTitle=" + this.inTitle + ", snippet=" + this.snippet + ", score=" + this.score + ", target=" + this.target + ")";
    }

    public ConversationHit(String id, boolean z, String str, int i, ChatTarget chatTarget) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.inTitle = z;
        this.snippet = str;
        this.score = i;
        this.target = chatTarget;
    }

    public /* synthetic */ ConversationHit(String str, boolean z, String str2, int i, ChatTarget chatTarget, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, i, (i2 & 16) != 0 ? null : chatTarget);
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getInTitle() {
        return this.inTitle;
    }

    public final String getSnippet() {
        return this.snippet;
    }

    public final int getScore() {
        return this.score;
    }

    public final ChatTarget getTarget() {
        return this.target;
    }
}
