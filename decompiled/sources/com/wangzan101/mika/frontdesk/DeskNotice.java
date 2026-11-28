package com.wangzan101.mika.frontdesk;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskNotifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/frontdesk/DeskNotice;", "", TerminalActivity.EXTRA_CONVERSATION, "", TerminalActivity.EXTRA_TITLE, "text", "needsYou", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getConversationId", "()Ljava/lang/String;", "getTitle", "getText", "getNeedsYou", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeskNotice {
    public static final int $stable = 0;
    private final String conversationId;
    private final boolean needsYou;
    private final String text;
    private final String title;

    public static /* synthetic */ DeskNotice copy$default(DeskNotice deskNotice, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deskNotice.conversationId;
        }
        if ((i & 2) != 0) {
            str2 = deskNotice.title;
        }
        if ((i & 4) != 0) {
            str3 = deskNotice.text;
        }
        if ((i & 8) != 0) {
            z = deskNotice.needsYou;
        }
        return deskNotice.copy(str, str2, str3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNeedsYou() {
        return this.needsYou;
    }

    public final DeskNotice copy(String conversationId, String title, String text, boolean needsYou) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        return new DeskNotice(conversationId, title, text, needsYou);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeskNotice)) {
            return false;
        }
        DeskNotice deskNotice = (DeskNotice) other;
        return Intrinsics.areEqual(this.conversationId, deskNotice.conversationId) && Intrinsics.areEqual(this.title, deskNotice.title) && Intrinsics.areEqual(this.text, deskNotice.text) && this.needsYou == deskNotice.needsYou;
    }

    public int hashCode() {
        return (((((this.conversationId.hashCode() * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.needsYou);
    }

    public String toString() {
        return "DeskNotice(conversationId=" + this.conversationId + ", title=" + this.title + ", text=" + this.text + ", needsYou=" + this.needsYou + ")";
    }

    public DeskNotice(String conversationId, String title, String text, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        this.conversationId = conversationId;
        this.title = title;
        this.text = text;
        this.needsYou = z;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final boolean getNeedsYou() {
        return this.needsYou;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }
}
