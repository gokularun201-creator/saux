package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGptSignIns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/settings/ChatGptSignInFailureRecord;", "", "atMs", "", "kind", "", "code", "detail", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAtMs", "()J", "getKind", "()Ljava/lang/String;", "getCode", "getDetail", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatGptSignInFailureRecord {
    public static final int $stable = 0;
    private final long atMs;
    private final String code;
    private final String detail;
    private final String kind;

    public static /* synthetic */ ChatGptSignInFailureRecord copy$default(ChatGptSignInFailureRecord chatGptSignInFailureRecord, long j, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = chatGptSignInFailureRecord.atMs;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = chatGptSignInFailureRecord.kind;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = chatGptSignInFailureRecord.code;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = chatGptSignInFailureRecord.detail;
        }
        return chatGptSignInFailureRecord.copy(j2, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final ChatGptSignInFailureRecord copy(long atMs, String kind, String code, String detail) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new ChatGptSignInFailureRecord(atMs, kind, code, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatGptSignInFailureRecord)) {
            return false;
        }
        ChatGptSignInFailureRecord chatGptSignInFailureRecord = (ChatGptSignInFailureRecord) other;
        return this.atMs == chatGptSignInFailureRecord.atMs && Intrinsics.areEqual(this.kind, chatGptSignInFailureRecord.kind) && Intrinsics.areEqual(this.code, chatGptSignInFailureRecord.code) && Intrinsics.areEqual(this.detail, chatGptSignInFailureRecord.detail);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.atMs) * 31) + this.kind.hashCode()) * 31;
        String str = this.code;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "ChatGptSignInFailureRecord(atMs=" + this.atMs + ", kind=" + this.kind + ", code=" + this.code + ", detail=" + this.detail + ")";
    }

    public ChatGptSignInFailureRecord(long j, String kind, String str, String detail) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.atMs = j;
        this.kind = kind;
        this.code = str;
        this.detail = detail;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getKind() {
        return this.kind;
    }
}
