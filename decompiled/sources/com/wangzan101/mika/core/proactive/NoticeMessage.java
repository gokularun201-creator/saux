package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeRecord.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeMessage;", "", "sender", "", "text", "atMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getSender", "()Ljava/lang/String;", "getText", "getAtMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NoticeMessage {
    private final long atMs;
    private final String sender;
    private final String text;

    public static /* synthetic */ NoticeMessage copy$default(NoticeMessage noticeMessage, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noticeMessage.sender;
        }
        if ((i & 2) != 0) {
            str2 = noticeMessage.text;
        }
        if ((i & 4) != 0) {
            j = noticeMessage.atMs;
        }
        return noticeMessage.copy(str, str2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    public final NoticeMessage copy(String sender, String text, long atMs) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new NoticeMessage(sender, text, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeMessage)) {
            return false;
        }
        NoticeMessage noticeMessage = (NoticeMessage) other;
        return Intrinsics.areEqual(this.sender, noticeMessage.sender) && Intrinsics.areEqual(this.text, noticeMessage.text) && this.atMs == noticeMessage.atMs;
    }

    public int hashCode() {
        String str = this.sender;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.atMs);
    }

    public String toString() {
        return "NoticeMessage(sender=" + this.sender + ", text=" + this.text + ", atMs=" + this.atMs + ")";
    }

    public NoticeMessage(String str, String text, long j) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.sender = str;
        this.text = text;
        this.atMs = j;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getText() {
        return this.text;
    }
}
