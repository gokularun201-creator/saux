package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatJump.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatJump;", "", TerminalActivity.EXTRA_CONVERSATION, "", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "serial", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/chat/ui/ChatTarget;J)V", "getConversationId", "()Ljava/lang/String;", "getTarget", "()Lcom/wangzan101/mika/chat/ui/ChatTarget;", "getSerial", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatJump {
    public static final int $stable = 8;
    private final String conversationId;
    private final long serial;
    private final ChatTarget target;

    public static /* synthetic */ ChatJump copy$default(ChatJump chatJump, String str, ChatTarget chatTarget, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatJump.conversationId;
        }
        if ((i & 2) != 0) {
            chatTarget = chatJump.target;
        }
        if ((i & 4) != 0) {
            j = chatJump.serial;
        }
        return chatJump.copy(str, chatTarget, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChatTarget getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSerial() {
        return this.serial;
    }

    public final ChatJump copy(String conversationId, ChatTarget target, long serial) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(target, "target");
        return new ChatJump(conversationId, target, serial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatJump)) {
            return false;
        }
        ChatJump chatJump = (ChatJump) other;
        return Intrinsics.areEqual(this.conversationId, chatJump.conversationId) && Intrinsics.areEqual(this.target, chatJump.target) && this.serial == chatJump.serial;
    }

    public int hashCode() {
        return (((this.conversationId.hashCode() * 31) + this.target.hashCode()) * 31) + Long.hashCode(this.serial);
    }

    public String toString() {
        return "ChatJump(conversationId=" + this.conversationId + ", target=" + this.target + ", serial=" + this.serial + ")";
    }

    public ChatJump(String conversationId, ChatTarget target, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(target, "target");
        this.conversationId = conversationId;
        this.target = target;
        this.serial = j;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getSerial() {
        return this.serial;
    }

    public final ChatTarget getTarget() {
        return this.target;
    }
}
