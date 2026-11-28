package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/CardFlash;", "", TerminalActivity.EXTRA_CONVERSATION, "", "key", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getConversationId", "()Ljava/lang/String;", "getKey", "getAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class CardFlash {
    private final long at;
    private final String conversationId;
    private final String key;

    public static /* synthetic */ CardFlash copy$default(CardFlash cardFlash, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardFlash.conversationId;
        }
        if ((i & 2) != 0) {
            str2 = cardFlash.key;
        }
        if ((i & 4) != 0) {
            j = cardFlash.at;
        }
        return cardFlash.copy(str, str2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    public final CardFlash copy(String conversationId, String key, long at) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new CardFlash(conversationId, key, at);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardFlash)) {
            return false;
        }
        CardFlash cardFlash = (CardFlash) other;
        return Intrinsics.areEqual(this.conversationId, cardFlash.conversationId) && Intrinsics.areEqual(this.key, cardFlash.key) && this.at == cardFlash.at;
    }

    public int hashCode() {
        String str = this.conversationId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.key.hashCode()) * 31) + Long.hashCode(this.at);
    }

    public String toString() {
        return "CardFlash(conversationId=" + this.conversationId + ", key=" + this.key + ", at=" + this.at + ")";
    }

    public CardFlash(String str, String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.conversationId = str;
        this.key = key;
        this.at = j;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getKey() {
        return this.key;
    }
}
